package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.NoSocioDao;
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
public final class DatabaseModule_ProvideNoSocioDaoFactory implements Factory<NoSocioDao> {
  private final Provider<SportClubDatabase> dbProvider;

  public DatabaseModule_ProvideNoSocioDaoFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public NoSocioDao get() {
    return provideNoSocioDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideNoSocioDaoFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new DatabaseModule_ProvideNoSocioDaoFactory(dbProvider);
  }

  public static NoSocioDao provideNoSocioDao(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideNoSocioDao(db));
  }
}
