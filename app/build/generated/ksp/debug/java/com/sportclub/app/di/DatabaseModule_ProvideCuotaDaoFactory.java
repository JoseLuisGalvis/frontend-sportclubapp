package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.CuotaDao;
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
public final class DatabaseModule_ProvideCuotaDaoFactory implements Factory<CuotaDao> {
  private final Provider<SportClubDatabase> dbProvider;

  public DatabaseModule_ProvideCuotaDaoFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CuotaDao get() {
    return provideCuotaDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideCuotaDaoFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new DatabaseModule_ProvideCuotaDaoFactory(dbProvider);
  }

  public static CuotaDao provideCuotaDao(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCuotaDao(db));
  }
}
