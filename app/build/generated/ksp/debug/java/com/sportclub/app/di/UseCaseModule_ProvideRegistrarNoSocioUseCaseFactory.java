package com.sportclub.app.di;

import com.sportclub.app.domain.repository.IAuthRepository;
import com.sportclub.app.domain.repository.IPaymentRepository;
import com.sportclub.app.domain.repository.IPersonaRepository;
import com.sportclub.app.domain.usecase.RegistrarNoSocioUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory implements Factory<RegistrarNoSocioUseCase> {
  private final Provider<IPersonaRepository> personaRepoProvider;

  private final Provider<IAuthRepository> authRepoProvider;

  private final Provider<IPaymentRepository> paymentRepoProvider;

  public UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory(
      Provider<IPersonaRepository> personaRepoProvider, Provider<IAuthRepository> authRepoProvider,
      Provider<IPaymentRepository> paymentRepoProvider) {
    this.personaRepoProvider = personaRepoProvider;
    this.authRepoProvider = authRepoProvider;
    this.paymentRepoProvider = paymentRepoProvider;
  }

  @Override
  public RegistrarNoSocioUseCase get() {
    return provideRegistrarNoSocioUseCase(personaRepoProvider.get(), authRepoProvider.get(), paymentRepoProvider.get());
  }

  public static UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory create(
      Provider<IPersonaRepository> personaRepoProvider, Provider<IAuthRepository> authRepoProvider,
      Provider<IPaymentRepository> paymentRepoProvider) {
    return new UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory(personaRepoProvider, authRepoProvider, paymentRepoProvider);
  }

  public static RegistrarNoSocioUseCase provideRegistrarNoSocioUseCase(
      IPersonaRepository personaRepo, IAuthRepository authRepo, IPaymentRepository paymentRepo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideRegistrarNoSocioUseCase(personaRepo, authRepo, paymentRepo));
  }
}
