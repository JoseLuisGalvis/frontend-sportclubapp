package com.sportclub.app.domain.usecase

import com.sportclub.app.domain.model.DomainError
import com.sportclub.app.domain.model.PaymentSession
import com.sportclub.app.domain.model.RegistroSocioResult
import com.sportclub.app.domain.repository.IAuthRepository
import com.sportclub.app.domain.repository.IPaymentRepository
import com.sportclub.app.domain.repository.IPersonaRepository
import com.sportclub.app.domain.repository.ISessionRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Tests unitarios para los UseCases del dominio.
 *
 * PROMPT v1.1 §12 Nivel 2: "Unit + integración, ≥80% coverage en Domain + Application."
 *
 * Ventaja de Clean Architecture:
 *   Los UseCases dependen de interfaces → MockK puede simular cualquier
 *   comportamiento sin Room, sin Retrofit, sin Android framework.
 */

// ─────────────────────────────────────────────────────────────────────────────
// PersonaValidator tests
// ─────────────────────────────────────────────────────────────────────────────

class PersonaValidatorTest {

    @Test
    fun `validarSocio - nombre en blanco retorna error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "", apellido = "Perez", dni = "12345678",
            username = "user", password = "pass123", confirmPassword = "pass123"
        )
        assertTrue(error is DomainError.ValidationError)
        assertEquals("El nombre es obligatorio", error?.message)
    }

    @Test
    fun `validarSocio - dni de 6 digitos retorna error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "Juan", apellido = "Perez", dni = "123456",
            username = "user", password = "pass123", confirmPassword = "pass123"
        )
        assertTrue(error is DomainError.ValidationError)
    }

    @Test
    fun `validarSocio - dni con letras retorna error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "Juan", apellido = "Perez", dni = "1234AB78",
            username = "user", password = "pass123", confirmPassword = "pass123"
        )
        assertTrue(error is DomainError.ValidationError)
    }

    @Test
    fun `validarSocio - passwords distintas retorna error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "Juan", apellido = "Perez", dni = "12345678",
            username = "user", password = "pass123", confirmPassword = "pass456"
        )
        assertTrue(error is DomainError.ValidationError)
        assertEquals("Las contraseñas no coinciden", error?.message)
    }

    @Test
    fun `validarSocio - password menor a 6 chars retorna error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "Juan", apellido = "Perez", dni = "12345678",
            username = "user", password = "abc", confirmPassword = "abc"
        )
        assertTrue(error is DomainError.ValidationError)
        assertEquals("Mínimo 6 caracteres", error?.message)
    }

    @Test
    fun `validarSocio - datos validos retorna null`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarSocio(
            nombre = "Juan", apellido = "Perez", dni = "12345678",
            username = "juanp", password = "pass123", confirmPassword = "pass123"
        )
        assertEquals(null, error)
    }

    @Test
    fun `validarLogin - campos vacios retornan error`() {
        val error = com.sportclub.app.domain.model.PersonaValidator.validarLogin("", "")
        assertTrue(error is DomainError.ValidationError)
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// RegistrarSocioUseCase tests
// ─────────────────────────────────────────────────────────────────────────────

class RegistrarSocioUseCaseTest {

    private val personaRepo: IPersonaRepository = mockk()
    private val authRepo:    IAuthRepository    = mockk()
    private val paymentRepo: IPaymentRepository = mockk()

    private lateinit var sut: RegistrarSocioUseCase

    private val validArgs = arrayOf(
        "Juan", "Perez", "12345678",
        null, null,
        "juanp", "pass123", "pass123",
        true, false, System.currentTimeMillis(), null
    )

    @Before
    fun setUp() {
        sut = RegistrarSocioUseCase(personaRepo, authRepo, paymentRepo)
    }

    @Test
    fun `retorna Failure cuando DNI ya existe`() = runTest {
        coEvery { personaRepo.existsByDni("12345678") } returns true

        val output = sut(
            "Juan", "Perez", "12345678", null, null,
            "juanp", "pass123", "pass123", true, false,
            System.currentTimeMillis(), null
        )

        assertTrue(output is RegistrarSocioUseCase.Output.Failure)
        assertTrue((output as RegistrarSocioUseCase.Output.Failure).error is DomainError.DniDuplicado)
    }

    @Test
    fun `retorna Failure cuando username ya existe`() = runTest {
        coEvery { personaRepo.existsByDni(any()) } returns false
        coEvery { authRepo.usernameExists("juanp") } returns true

        val output = sut(
            "Juan", "Perez", "12345678", null, null,
            "juanp", "pass123", "pass123", true, false,
            System.currentTimeMillis(), null
        )

        assertTrue(output is RegistrarSocioUseCase.Output.Failure)
        assertTrue((output as RegistrarSocioUseCase.Output.Failure).error is DomainError.UsernameDuplicado)
    }

    @Test
    fun `retorna ReadyForPayment cuando Stripe responde exitosamente`() = runTest {
        val mockSession = PaymentSession("cs_test_abc", "https://checkout.stripe.com/pay/abc")
        val mockResult  = RegistroSocioResult(nroSocio = 1, carnet = "SOC-00001", personaId = 1)

        coEvery { personaRepo.existsByDni(any()) } returns false
        coEvery { authRepo.usernameExists(any()) } returns false
        coEvery { personaRepo.registrarSocio(any(), any(), any(), any(), any(), any(), any(), any(), any()) } returns mockResult
        coEvery { authRepo.insertUsuarioConPersona(any(), any(), any(), any()) } returns 1L
        coEvery { paymentRepo.sincronizarSocio(any(), any(), any(), any(), any(), any()) } returns Result.success(Unit)
        coEvery { paymentRepo.crearSesionSocio(any(), any(), any()) } returns Result.success(mockSession)

        val output = sut(
            "Juan", "Perez", "12345678", null, null,
            "juanp", "pass123", "pass123", true, false,
            System.currentTimeMillis(), null
        )

        assertTrue(output is RegistrarSocioUseCase.Output.ReadyForPayment)
        val success = output as RegistrarSocioUseCase.Output.ReadyForPayment
        assertEquals("cs_test_abc", success.session.sessionId)
        assertEquals(1, success.nroSocio)
    }

    @Test
    fun `retorna RegistradoOffline cuando Stripe falla`() = runTest {
        val mockResult = RegistroSocioResult(nroSocio = 1, carnet = "SOC-00001", personaId = 1)

        coEvery { personaRepo.existsByDni(any()) } returns false
        coEvery { authRepo.usernameExists(any()) } returns false
        coEvery { personaRepo.registrarSocio(any(), any(), any(), any(), any(), any(), any(), any(), any()) } returns mockResult
        coEvery { authRepo.insertUsuarioConPersona(any(), any(), any(), any()) } returns 1L
        coEvery { paymentRepo.sincronizarSocio(any(), any(), any(), any(), any(), any()) } returns Result.success(Unit)
        coEvery { paymentRepo.crearSesionSocio(any(), any(), any()) } returns Result.failure(Exception("Sin red"))
        coEvery { paymentRepo.marcarPagoLocal(any()) } returns Unit

        val output = sut(
            "Juan", "Perez", "12345678", null, null,
            "juanp", "pass123", "pass123", true, false,
            System.currentTimeMillis(), null
        )

        assertTrue(output is RegistrarSocioUseCase.Output.RegistradoOffline)
        coVerify(exactly = 1) { paymentRepo.marcarPagoLocal(1) }
    }

    @Test
    fun `retorna Failure con ValidationError para datos invalidos`() = runTest {
        val output = sut(
            "", "Perez", "12345678", null, null,
            "juanp", "pass123", "pass123", true, false,
            System.currentTimeMillis(), null
        )
        assertTrue(output is RegistrarSocioUseCase.Output.Failure)
        assertTrue((output as RegistrarSocioUseCase.Output.Failure).error is DomainError.ValidationError)
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// VerificarPagoUseCase tests
// ─────────────────────────────────────────────────────────────────────────────

class VerificarPagoUseCaseTest {

    private val paymentRepo: IPaymentRepository = mockk()
    private lateinit var sut: VerificarPagoUseCase

    @Before
    fun setUp() {
        sut = VerificarPagoUseCase(paymentRepo)
    }

    @Test
    fun `retorna Confirmado y persiste en Room cuando pago completado`() = runTest {
        coEvery { paymentRepo.verificarPago("cs_test") } returns Result.success("pi_test_123")
        coEvery { paymentRepo.marcarPagoSocioCompletado(42, "pi_test_123") } returns Unit

        val output = sut("cs_test", "socio", 42)

        assertTrue(output is VerificarPagoUseCase.Output.Confirmado)
        assertEquals("pi_test_123", (output as VerificarPagoUseCase.Output.Confirmado).paymentIntentId)
        coVerify(exactly = 1) { paymentRepo.marcarPagoSocioCompletado(42, "pi_test_123") }
    }

    @Test
    fun `retorna Pendiente cuando pago aun no completado`() = runTest {
        coEvery { paymentRepo.verificarPago("cs_test") } returns Result.success(null)

        val output = sut("cs_test", "socio", 42)

        assertTrue(output is VerificarPagoUseCase.Output.Pendiente)
    }

    @Test
    fun `retorna Fallido cuando hay error de red`() = runTest {
        coEvery { paymentRepo.verificarPago("cs_test") } returns Result.failure(Exception("Timeout"))

        val output = sut("cs_test", "socio", 42)

        assertTrue(output is VerificarPagoUseCase.Output.Fallido)
    }

    @Test
    fun `persiste nosocio cuando entityType es nosocio`() = runTest {
        coEvery { paymentRepo.verificarPago("cs_test") } returns Result.success("pi_test_456")
        coEvery { paymentRepo.marcarPagoNoSocioCompletado(10, "pi_test_456") } returns Unit

        sut("cs_test", "nosocio", 10)

        coVerify(exactly = 1) { paymentRepo.marcarPagoNoSocioCompletado(10, "pi_test_456") }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// LoginUseCase tests
// ─────────────────────────────────────────────────────────────────────────────

class LoginUseCaseTest {

    private val authRepo:    IAuthRepository    = mockk()
    private val sessionRepo: ISessionRepository = mockk()
    private lateinit var sut: LoginUseCase

    @Before
    fun setUp() {
        sut = LoginUseCase(authRepo, sessionRepo)
    }

    @Test
    fun `retorna Success con rol correcto`() = runTest {
        coEvery { authRepo.validateUser("admin", "admin123") } returns true
        coEvery { authRepo.getUserRol("admin") } returns "Administrador"

        val output = sut("admin", "admin123")

        assertTrue(output is LoginUseCase.Output.Success)
        assertEquals("Administrador", (output as LoginUseCase.Output.Success).rol)
    }

    @Test
    fun `retorna Failure con credenciales invalidas`() = runTest {
        coEvery { authRepo.validateUser("admin", "wrong") } returns false

        val output = sut("admin", "wrong")

        assertTrue(output is LoginUseCase.Output.Failure)
    }

    @Test
    fun `retorna Failure si username en blanco`() = runTest {
        val output = sut("", "pass123")

        assertTrue(output is LoginUseCase.Output.Failure)
        assertTrue((output as LoginUseCase.Output.Failure).error is DomainError.ValidationError)
    }

    @Test
    fun `retorna Failure si rol no es Administrador`() = runTest {
        coEvery { authRepo.validateUser("socio1", "pass123") } returns true
        coEvery { authRepo.getUserRol("socio1") } returns "Socio"

        val output = sut("socio1", "pass123")

        assertTrue(output is LoginUseCase.Output.Failure)
    }
}
