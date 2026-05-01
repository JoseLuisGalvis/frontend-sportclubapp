package com.sportclub.app.data.repository;

import com.sportclub.app.data.db.dao.CuotaDao;
import com.sportclub.app.data.db.dao.PagoDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class CuotaRepository_Factory implements Factory<CuotaRepository> {
  private final Provider<CuotaDao> cuotaDaoProvider;

  private final Provider<PagoDao> pagoDaoProvider;

  public CuotaRepository_Factory(Provider<CuotaDao> cuotaDaoProvider,
      Provider<PagoDao> pagoDaoProvider) {
    this.cuotaDaoProvider = cuotaDaoProvider;
    this.pagoDaoProvider = pagoDaoProvider;
  }

  @Override
  public CuotaRepository get() {
    return newInstance(cuotaDaoProvider.get(), pagoDaoProvider.get());
  }

  public static CuotaRepository_Factory create(Provider<CuotaDao> cuotaDaoProvider,
      Provider<PagoDao> pagoDaoProvider) {
    return new CuotaRepository_Factory(cuotaDaoProvider, pagoDaoProvider);
  }

  public static CuotaRepository newInstance(CuotaDao cuotaDao, PagoDao pagoDao) {
    return new CuotaRepository(cuotaDao, pagoDao);
  }
}
