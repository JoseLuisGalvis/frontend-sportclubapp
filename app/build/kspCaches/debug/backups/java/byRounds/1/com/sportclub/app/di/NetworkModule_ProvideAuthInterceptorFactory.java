package com.sportclub.app.di;

import com.sportclub.app.data.remote.interceptor.AuthInterceptor;
import com.sportclub.app.domain.repository.ISessionRepository;
import dagger.Lazy;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideAuthInterceptorFactory implements Factory<AuthInterceptor> {
  private final Provider<ISessionRepository> sessionRepoProvider;

  public NetworkModule_ProvideAuthInterceptorFactory(
      Provider<ISessionRepository> sessionRepoProvider) {
    this.sessionRepoProvider = sessionRepoProvider;
  }

  @Override
  public AuthInterceptor get() {
    return provideAuthInterceptor(DoubleCheck.lazy(sessionRepoProvider));
  }

  public static NetworkModule_ProvideAuthInterceptorFactory create(
      Provider<ISessionRepository> sessionRepoProvider) {
    return new NetworkModule_ProvideAuthInterceptorFactory(sessionRepoProvider);
  }

  public static AuthInterceptor provideAuthInterceptor(Lazy<ISessionRepository> sessionRepo) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideAuthInterceptor(sessionRepo));
  }
}
