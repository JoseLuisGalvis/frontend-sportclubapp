package com.sportclub.app.di;

import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.UsuarioDao;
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
public final class DatabaseModule_ProvideUsuarioDaoFactory implements Factory<UsuarioDao> {
  private final Provider<SportClubDatabase> dbProvider;

  public DatabaseModule_ProvideUsuarioDaoFactory(Provider<SportClubDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public UsuarioDao get() {
    return provideUsuarioDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideUsuarioDaoFactory create(
      Provider<SportClubDatabase> dbProvider) {
    return new DatabaseModule_ProvideUsuarioDaoFactory(dbProvider);
  }

  public static UsuarioDao provideUsuarioDao(SportClubDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideUsuarioDao(db));
  }
}
