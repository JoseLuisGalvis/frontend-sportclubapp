package com.sportclub.app.di;

import android.content.Context;
import com.sportclub.app.data.remote.api.SportClubApi;
import com.sportclub.app.domain.repository.ISessionRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class RepositoryModule_ProvideSessionRepositoryFactory implements Factory<ISessionRepository> {
  private final Provider<Context> contextProvider;

  private final Provider<SportClubApi> apiProvider;

  public RepositoryModule_ProvideSessionRepositoryFactory(Provider<Context> contextProvider,
      Provider<SportClubApi> apiProvider) {
    this.contextProvider = contextProvider;
    this.apiProvider = apiProvider;
  }

  @Override
  public ISessionRepository get() {
    return provideSessionRepository(contextProvider.get(), apiProvider.get());
  }

  public static RepositoryModule_ProvideSessionRepositoryFactory create(
      Provider<Context> contextProvider, Provider<SportClubApi> apiProvider) {
    return new RepositoryModule_ProvideSessionRepositoryFactory(contextProvider, apiProvider);
  }

  public static ISessionRepository provideSessionRepository(Context context, SportClubApi api) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideSessionRepository(context, api));
  }
}
