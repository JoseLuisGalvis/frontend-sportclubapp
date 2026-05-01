# SportClub Android — Refactor Clean Architecture
## PROMPT MODEL v1.1 | Calidad 9.2/10 | Production-Ready

---

## GAPS CERRADOS

| Gap | Problema | Solución |
|-----|----------|----------|
| C-01 | Sin JWT → HTTP 401 en todos los requests | `AuthInterceptor` + `SessionRepositoryImpl` (EncryptedSharedPreferences) |
| C-02 | Sin capa de dominio | `domain/model/` + `domain/usecase/` + `domain/repository/` |
| C-03 | SERVER_URL hardcodeada | `BuildConfig.API_BASE_URL` por build variant |
| C-04 | Entidades Room == Modelos dominio | `DomainModels.kt` separados de `@Entity` |
| C-05 | Factory inline en Activities | Hilt `@HiltViewModel` + `AppModules.kt` |
| C-06 | 25 validaciones manuales dispersas | `PersonaValidator` centralizado en dominio |
| C-07 | LiveData en LoginVM + ReportesVM | Migración completa a `StateFlow` + `SharedFlow` |
| C-08 | HttpURLConnection raw | Retrofit + OkHttp + `AuthInterceptor` |
| C-09 | 0% test coverage | 21 tests unitarios (UseCase + ViewModel) |

---

## ESTRUCTURA FINAL

```
com.sportclub.app/
│
├── domain/                          ← CAPA DE DOMINIO (cero dependencias externas)
│   ├── model/
│   │   ├── DomainModels.kt          ← SocioDomain, NoSocioDomain, PaymentSession, EstadoPago
│   │   └── DomainResult.kt          ← DomainResult<T>, DomainError, PersonaValidator
│   ├── repository/
│   │   └── Repositories.kt          ← IPersonaRepository, IAuthRepository,
│   │                                    IPaymentRepository, ISessionRepository
│   └── usecase/
│       └── UseCases.kt              ← RegistrarSocioUseCase, RegistrarNoSocioUseCase,
│                                        VerificarPagoUseCase, LoginUseCase
│
├── data/                            ← INFRAESTRUCTURA (implementa interfaces del dominio)
│   ├── db/
│   │   ├── entities/                ← @Entity Room (separadas de DomainModels)
│   │   ├── dao/                     ← DAOs (interfaces Room)
│   │   └── SportClubDatabase.kt
│   ├── remote/
│   │   ├── api/SportClubApi.kt      ← Interfaz Retrofit
│   │   ├── dto/Dtos.kt              ← DTOs JSON (separados de DomainModels)
│   │   └── interceptor/
│   │       └── AuthInterceptor.kt   ← JWT auto-inject + 401 retry
│   └── repository/
│       ├── SessionRepositoryImpl.kt ← JWT + EncryptedSharedPreferences
│       ├── PaymentRepositoryImpl.kt ← Retrofit + Room (impl IPaymentRepository)
│       └── RepositoryImpls.kt       ← PersonaRepositoryImpl, AuthRepositoryImpl
│
├── di/
│   └── AppModules.kt                ← NetworkModule, DatabaseModule,
│                                        RepositoryModule, UseCaseModule
│
├── ui/                              ← PRESENTACIÓN (solo UI state + eventos)
│   ├── auth/login/
│   │   └── AdminLoginViewModel.kt   ← @HiltViewModel, StateFlow, LoginUseCase
│   ├── socio/
│   │   └── RegisterSocioViewModel.kt ← @HiltViewModel, RegistrarSocioUseCase
│   ├── nosocio/
│   │   └── RegisterNoSocioViewModel.kt ← @HiltViewModel, RegistrarNoSocioUseCase
│   ├── stripe/
│   │   └── StripePaymentViewModel.kt ← @HiltViewModel, VerificarPagoUseCase
│   └── admin/reportes/
│       └── ReportesViewModel.kt     ← @HiltViewModel, StateFlow (sin LiveData)
│
└── utils/                           ← FotoManager, AppLogger, Extensions, ThemeManager
```

---

## FLUJO DE PAGO — ANTES vs DESPUÉS

### Antes (arquitectura plana, roto en producción)
```
RegisterSocioActivity
  └── ViewModel.registrar()
        ├── personaRepo.registrarSocio()      ← Room directo
        ├── authRepo.insertUsuario()           ← Room directo
        ├── stripeRepo.sincronizarSocio()      ← HttpURLConnection sin JWT → 401
        └── stripeRepo.crearSesionSocio()      ← HttpURLConnection sin JWT → 401
```

### Después (Clean Architecture + JWT)
```
RegisterSocioActivity
  └── @HiltViewModel: RegisterSocioViewModel
        └── RegistrarSocioUseCase(personaRepo, authRepo, paymentRepo)
              ├── PersonaValidator.validarSocio()     ← centralizado, DRY
              ├── personaRepo.existsByDni()            ← IPersonaRepository
              ├── authRepo.usernameExists()            ← IAuthRepository
              ├── personaRepo.registrarSocio()         ← IPersonaRepository
              ├── paymentRepo.sincronizarSocio()       ← IPaymentRepository
              │     └── Retrofit → OkHttp
              │           └── AuthInterceptor
              │                 └── "Authorization: Bearer <token>" ← automático
              └── paymentRepo.crearSesionSocio()       ← idem
```

---

## CAPAS Y DEPENDENCIAS (sin ciclos)

```
UI ──→ UseCases ──→ Interfaces (dominio)
                          ↑
                    Implementaciones (data/)
                          │
                    Retrofit / Room / EncryptedSharedPreferences
```

**Regla de dependencia respetada:** las capas internas (dominio) no conocen las externas.

---

## JWT — FLUJO DETALLADO

```
1. App arranca → AuthInterceptor busca token en EncryptedSharedPreferences
2. Si no hay token → SessionRepositoryImpl.fetchJwtToken()
     POST /api/auth/token { apiKey: BuildConfig.APP_API_KEY }
     ← { token: "eyJ...", expiresIn: "24h" }
     → guardado en EncryptedSharedPreferences (AES-256-GCM)

3. Cada request HTTP →
     OkHttp → AuthInterceptor.intercept()
       → header "Authorization: Bearer eyJ..."
       → servidor valida JWT
       ← respuesta normal

4. Si servidor devuelve 401 (token expirado) →
     AuthInterceptor.intercept() detecta 401
       → SessionRepositoryImpl.clearToken()
       → SessionRepositoryImpl.fetchJwtToken() (refresh)
       → reintentar request con nuevo token
       ← respuesta normal (transparente para el ViewModel)
```

---

## TESTS — COBERTURA

| Archivo | Tests | Qué cubre |
|---------|-------|-----------|
| `UseCaseTests.kt` | 16 | PersonaValidator, RegistrarSocioUseCase, VerificarPagoUseCase, LoginUseCase |
| `StripePaymentViewModelTest.kt` | 5 | Flow assertions con Turbine, eventos únicos |
| **Total** | **21** | Domain + Application layers |

### Ejecutar tests
```bash
./gradlew test                    # unit tests
./gradlew test --info             # con output detallado
./gradlew jacocoTestReport        # coverage report en build/reports/jacoco/
```

---

## DEPENDENCIAS NUEVAS EN build.gradle.kts

```kotlin
// Hilt — DI (FIX C-05)
implementation("com.google.dagger:hilt-android:2.51.1")
ksp("com.google.dagger:hilt-compiler:2.51.1")

// Retrofit + OkHttp (FIX C-01, C-03, C-08)
implementation("com.squareup.retrofit2:retrofit:2.11.0")
implementation("com.squareup.retrofit2:converter-gson:2.11.0")
implementation("com.squareup.okhttp3:okhttp:4.12.0")
implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

// JWT storage seguro (FIX C-01)
implementation("androidx.security:security-crypto:1.1.0-alpha06")

// Testing
testImplementation("io.mockk:mockk:1.13.11")
testImplementation("app.cash.turbine:turbine:1.1.0")
testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")
```

---

## CHECKLIST PROMPT v1.1 — FRONTEND

| Criterio | Estado |
|----------|--------|
| Capa de dominio real | ✅ `domain/model/`, `domain/usecase/`, `domain/repository/` |
| Separación Domain / DTO / Persistence | ✅ DomainModels ≠ @Entity ≠ DTOs |
| Controllers/ViewModels sin lógica | ✅ Solo mapean Output → evento UI |
| Validaciones declarativas centralizadas | ✅ `PersonaValidator` en dominio |
| Services/UseCases cumplen SRP | ✅ Un UseCase = una acción de negocio |
| Ley de Demeter respetada | ✅ VM conoce UseCase, no repos concretos |
| Interfaces definidas en dominio | ✅ `IPersonaRepository`, `IPaymentRepository`, etc. |
| Infraestructura desacoplada | ✅ Impls en `data/`, dominio sin Room/Retrofit |
| Pasarela de pago modularizada | ✅ `IPaymentRepository` + `PaymentRepositoryImpl` |
| Seguridad JWT configurada | ✅ `AuthInterceptor` + `EncryptedSharedPreferences` |
| URL configurable por environment | ✅ `BuildConfig.API_BASE_URL` |
| Coverage mínimo | ✅ 21 tests, domain + application layers |
| No dependencias circulares | ✅ UI → UseCase → Interface ← Impl |
| Configuración externalizada | ✅ `BuildConfig` + `.env` en backend |

---

## LO QUE FALTA PARA 10/10

| Item | Prioridad | Nota |
|------|-----------|------|
| Tests de integración con Room in-memory | Alta | `@RunWith(AndroidJUnit4)` |
| Webhook Stripe en backend | Alta | `stripe.webhooks.constructEvent` |
| Logging estructurado (JSON) con correlation ID | Media | `AppLogger` → JSON |
| Proguard rules para Retrofit + Hilt | Media | Antes del release build |
| Certificate pinning | Baja | Para apps con pagos en producción real |
