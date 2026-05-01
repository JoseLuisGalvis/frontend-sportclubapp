package com.sportclub.app.ui.socio;

import com.sportclub.app.domain.usecase.RegistrarSocioUseCase;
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
public final class RegisterSocioViewModel_Factory implements Factory<RegisterSocioViewModel> {
  private final Provider<RegistrarSocioUseCase> registrarSocioUseCaseProvider;

  public RegisterSocioViewModel_Factory(
      Provider<RegistrarSocioUseCase> registrarSocioUseCaseProvider) {
    this.registrarSocioUseCaseProvider = registrarSocioUseCaseProvider;
  }

  @Override
  public RegisterSocioViewModel get() {
    return newInstance(registrarSocioUseCaseProvider.get());
  }

  public static RegisterSocioViewModel_Factory create(
      Provider<RegistrarSocioUseCase> registrarSocioUseCaseProvider) {
    return new RegisterSocioViewModel_Factory(registrarSocioUseCaseProvider);
  }

  public static RegisterSocioViewModel newInstance(RegistrarSocioUseCase registrarSocioUseCase) {
    return new RegisterSocioViewModel(registrarSocioUseCase);
  }
}
