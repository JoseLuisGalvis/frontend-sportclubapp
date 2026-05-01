package com.sportclub.app.data.repository;

import com.sportclub.app.data.db.dao.PersonaDao;
import com.sportclub.app.data.db.dao.SocioDao;
import com.sportclub.app.data.db.dao.UsuarioDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class AdminRepository_Factory implements Factory<AdminRepository> {
  private final Provider<UsuarioDao> usuarioDaoProvider;

  private final Provider<SocioDao> socioDaoProvider;

  private final Provider<PersonaDao> personaDaoProvider;

  public AdminRepository_Factory(Provider<UsuarioDao> usuarioDaoProvider,
      Provider<SocioDao> socioDaoProvider, Provider<PersonaDao> personaDaoProvider) {
    this.usuarioDaoProvider = usuarioDaoProvider;
    this.socioDaoProvider = socioDaoProvider;
    this.personaDaoProvider = personaDaoProvider;
  }

  @Override
  public AdminRepository get() {
    return newInstance(usuarioDaoProvider.get(), socioDaoProvider.get(), personaDaoProvider.get());
  }

  public static AdminRepository_Factory create(Provider<UsuarioDao> usuarioDaoProvider,
      Provider<SocioDao> socioDaoProvider, Provider<PersonaDao> personaDaoProvider) {
    return new AdminRepository_Factory(usuarioDaoProvider, socioDaoProvider, personaDaoProvider);
  }

  public static AdminRepository newInstance(UsuarioDao usuarioDao, SocioDao socioDao,
      PersonaDao personaDao) {
    return new AdminRepository(usuarioDao, socioDao, personaDao);
  }
}
