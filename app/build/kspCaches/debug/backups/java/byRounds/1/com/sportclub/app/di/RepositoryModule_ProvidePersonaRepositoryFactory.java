package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.domain.repository.IPersonaRepository;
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
public final class RepositoryModule_ProvidePersonaRepositoryFactory implements Factory<IPersonaRepository> {
  private final Provider<SportClubDatabase> dbProvider;

  public RepositoryModule_ProvidePersonaRepositoryFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public IPersonaRepository get() {
    return providePersonaRepository(dbProvider.get());
  }

  public static RepositoryModule_ProvidePersonaRepositoryFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new RepositoryModule_ProvidePersonaRepositoryFactory(dbProvider);
  }

  public static IPersonaRepository providePersonaRepository(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.providePersonaRepository(db));
  }
}
