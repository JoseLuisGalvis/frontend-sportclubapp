package com.sportclub.app.ui.admin.cuotas;

import com.sportclub.app.data.repository.CuotaRepository;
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
public final class CobroCuotasViewModel_Factory implements Factory<CobroCuotasViewModel> {
  private final Provider<CuotaRepository> repoProvider;

  public CobroCuotasViewModel_Factory(Provider<CuotaRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public CobroCuotasViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static CobroCuotasViewModel_Factory create(Provider<CuotaRepository> repoProvider) {
    return new CobroCuotasViewModel_Factory(repoProvider);
  }

  public static CobroCuotasViewModel newInstance(CuotaRepository repo) {
    return new CobroCuotasViewModel(repo);
  }
}
