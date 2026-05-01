package com.sportclub.app.di;

import com.sportclub.app.domain.repository.IAuthRepository;
import com.sportclub.app.domain.repository.ISessionRepository;
import com.sportclub.app.domain.usecase.LoginUseCase;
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
public final class UseCaseModule_ProvideLoginUseCaseFactory implements Factory<LoginUseCase> {
  private final Provider<IAuthRepository> authRepoProvider;

  private final Provider<ISessionRepository> sessionRepoProvider;

  public UseCaseModule_ProvideLoginUseCaseFactory(Provider<IAuthRepository> authRepoProvider,
      Provider<ISessionRepository> sessionRepoProvider) {
    this.authRepoProvider = authRepoProvider;
    this.sessionRepoProvider = sessionRepoProvider;
  }

  @Override
  public LoginUseCase get() {
    return provideLoginUseCase(authRepoProvider.get(), sessionRepoProvider.get());
  }

  public static UseCaseModule_ProvideLoginUseCaseFactory create(
      Provider<IAuthRepository> authRepoProvider,
      Provider<ISessionRepository> sessionRepoProvider) {
    return new UseCaseModule_ProvideLoginUseCaseFactory(authRepoProvider, sessionRepoProvider);
  }

  public static LoginUseCase provideLoginUseCase(IAuthRepository authRepo,
      ISessionRepository sessionRepo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideLoginUseCase(authRepo, sessionRepo));
  }
}
