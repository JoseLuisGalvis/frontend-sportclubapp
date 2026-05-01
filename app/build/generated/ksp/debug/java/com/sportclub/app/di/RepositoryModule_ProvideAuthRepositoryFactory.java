package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.domain.repository.IAuthRepository;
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
public final class RepositoryModule_ProvideAuthRepositoryFactory implements Factory<IAuthRepository> {
  private final Provider<SportClubDatabase> dbProvider;

  public RepositoryModule_ProvideAuthRepositoryFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public IAuthRepository get() {
    return provideAuthRepository(dbProvider.get());
  }

  public static RepositoryModule_ProvideAuthRepositoryFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new RepositoryModule_ProvideAuthRepositoryFactory(dbProvider);
  }

  public static IAuthRepository provideAuthRepository(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideAuthRepository(db));
  }
}
