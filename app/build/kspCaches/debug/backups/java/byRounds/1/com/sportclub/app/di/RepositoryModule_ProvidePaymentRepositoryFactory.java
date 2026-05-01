package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.remote.api.SportClubApi;
import com.sportclub.app.domain.repository.IPaymentRepository;
import dagger.internal.DaggerGenerated;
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
public final class RepositoryModule_ProvidePaymentRepositoryFactory implements Factory<IPaymentRepository> {
  private final Provider<SportClubApi> apiProvider;

  private final Provider<SportClubDatabase> dbProvider;

  public RepositoryModule_ProvidePaymentRepositoryFactory(Provider<SportClubApi> apiProvider,
      Provider<SportClubDatabase> dbProvider) {
    this.apiProvider = apiProvider;
    this.dbProvider = dbProvider;
  }

  @Override
  public IPaymentRepository get() {
    return providePaymentRepository(apiProvider.get(), dbProvider.get());
  }

  public static RepositoryModule_ProvidePaymentRepositoryFactory create(
      Provider<SportClubApi> apiProvider, Provider<SportClubDatabase> dbProvider) {
    return new RepositoryModule_ProvidePaymentRepositoryFactory(apiProvider, dbProvider);
  }

  public static IPaymentRepository providePaymentRepository(SportClubApi api,
      SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.providePaymentRepository(api, db));
  }
}
