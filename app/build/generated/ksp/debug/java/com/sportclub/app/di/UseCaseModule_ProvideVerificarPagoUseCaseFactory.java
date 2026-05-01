package com.sportclub.app.di;

import com.sportclub.app.domain.repository.IPaymentRepository;
import com.sportclub.app.domain.usecase.VerificarPagoUseCase;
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
public final class UseCaseModule_ProvideVerificarPagoUseCaseFactory implements Factory<VerificarPagoUseCase> {
  private final Provider<IPaymentRepository> paymentRepoProvider;

  public UseCaseModule_ProvideVerificarPagoUseCaseFactory(
      Provider<IPaymentRepository> paymentRepoProvider) {
    this.paymentRepoProvider = paymentRepoProvider;
  }

  @Override
  public VerificarPagoUseCase get() {
    return provideVerificarPagoUseCase(paymentRepoProvider.get());
  }

  public static UseCaseModule_ProvideVerificarPagoUseCaseFactory create(
      Provider<IPaymentRepository> paymentRepoProvider) {
    return new UseCaseModule_ProvideVerificarPagoUseCaseFactory(paymentRepoProvider);
  }

  public static VerificarPagoUseCase provideVerificarPagoUseCase(IPaymentRepository paymentRepo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideVerificarPagoUseCase(paymentRepo));
  }
}
