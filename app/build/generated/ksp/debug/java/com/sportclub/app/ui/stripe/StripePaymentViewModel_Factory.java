package com.sportclub.app.ui.stripe;

import com.sportclub.app.domain.usecase.VerificarPagoUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class StripePaymentViewModel_Factory implements Factory<StripePaymentViewModel> {
  private final Provider<VerificarPagoUseCase> verificarPagoUseCaseProvider;

  public StripePaymentViewModel_Factory(
      Provider<VerificarPagoUseCase> verificarPagoUseCaseProvider) {
    this.verificarPagoUseCaseProvider = verificarPagoUseCaseProvider;
  }

  @Override
  public StripePaymentViewModel get() {
    return newInstance(verificarPagoUseCaseProvider.get());
  }

  public static StripePaymentViewModel_Factory create(
      Provider<VerificarPagoUseCase> verificarPagoUseCaseProvider) {
    return new StripePaymentViewModel_Factory(verificarPagoUseCaseProvider);
  }

  public static StripePaymentViewModel newInstance(VerificarPagoUseCase verificarPagoUseCase) {
    return new StripePaymentViewModel(verificarPagoUseCase);
  }
}
