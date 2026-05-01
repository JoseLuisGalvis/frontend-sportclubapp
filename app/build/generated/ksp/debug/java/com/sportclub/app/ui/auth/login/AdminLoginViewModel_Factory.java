package com.sportclub.app.ui.auth.login;

import com.sportclub.app.domain.usecase.LoginUseCase;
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
public final class AdminLoginViewModel_Factory implements Factory<AdminLoginViewModel> {
  private final Provider<LoginUseCase> loginUseCaseProvider;

  public AdminLoginViewModel_Factory(Provider<LoginUseCase> loginUseCaseProvider) {
    this.loginUseCaseProvider = loginUseCaseProvider;
  }

  @Override
  public AdminLoginViewModel get() {
    return newInstance(loginUseCaseProvider.get());
  }

  public static AdminLoginViewModel_Factory create(Provider<LoginUseCase> loginUseCaseProvider) {
    return new AdminLoginViewModel_Factory(loginUseCaseProvider);
  }

  public static AdminLoginViewModel newInstance(LoginUseCase loginUseCase) {
    return new AdminLoginViewModel(loginUseCase);
  }
}
