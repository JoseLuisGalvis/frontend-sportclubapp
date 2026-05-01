package com.sportclub.app.ui.nosocio;

import com.sportclub.app.domain.usecase.RegistrarNoSocioUseCase;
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
public final class RegisterNoSocioViewModel_Factory implements Factory<RegisterNoSocioViewModel> {
  private final Provider<RegistrarNoSocioUseCase> registrarNoSocioUseCaseProvider;

  public RegisterNoSocioViewModel_Factory(
      Provider<RegistrarNoSocioUseCase> registrarNoSocioUseCaseProvider) {
    this.registrarNoSocioUseCaseProvider = registrarNoSocioUseCaseProvider;
  }

  @Override
  public RegisterNoSocioViewModel get() {
    return newInstance(registrarNoSocioUseCaseProvider.get());
  }

  public static RegisterNoSocioViewModel_Factory create(
      Provider<RegistrarNoSocioUseCase> registrarNoSocioUseCaseProvider) {
    return new RegisterNoSocioViewModel_Factory(registrarNoSocioUseCaseProvider);
  }

  public static RegisterNoSocioViewModel newInstance(
      RegistrarNoSocioUseCase registrarNoSocioUseCase) {
    return new RegisterNoSocioViewModel(registrarNoSocioUseCase);
  }
}
