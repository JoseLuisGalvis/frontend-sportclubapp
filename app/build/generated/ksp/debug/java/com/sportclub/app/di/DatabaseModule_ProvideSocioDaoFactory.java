package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.SocioDao;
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
public final class DatabaseModule_ProvideSocioDaoFactory implements Factory<SocioDao> {
  private final Provider<SportClubDatabase> dbProvider;

  public DatabaseModule_ProvideSocioDaoFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public SocioDao get() {
    return provideSocioDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideSocioDaoFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new DatabaseModule_ProvideSocioDaoFactory(dbProvider);
  }

  public static SocioDao provideSocioDao(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideSocioDao(db));
  }
}
