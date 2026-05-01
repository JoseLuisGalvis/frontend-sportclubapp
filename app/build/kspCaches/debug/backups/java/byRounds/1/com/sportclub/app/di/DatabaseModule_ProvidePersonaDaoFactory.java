package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.PersonaDao;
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
public final class DatabaseModule_ProvidePersonaDaoFactory implements Factory<PersonaDao> {
  private final Provider<SportClubDatabase> dbProvider;

  public DatabaseModule_ProvidePersonaDaoFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PersonaDao get() {
    return providePersonaDao(dbProvider.get());
  }

  public static DatabaseModule_ProvidePersonaDaoFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new DatabaseModule_ProvidePersonaDaoFactory(dbProvider);
  }

  public static PersonaDao providePersonaDao(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePersonaDao(db));
  }
}
