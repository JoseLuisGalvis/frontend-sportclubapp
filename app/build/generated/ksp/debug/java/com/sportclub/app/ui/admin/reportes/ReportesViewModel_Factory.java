package com.sportclub.app.ui.admin.reportes;

import com.sportclub.app.data.repository.AdminRepository;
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
public final class ReportesViewModel_Factory implements Factory<ReportesViewModel> {
  private final Provider<AdminRepository> adminRepoProvider;

  private final Provider<CuotaRepository> cuotaRepoProvider;

  public ReportesViewModel_Factory(Provider<AdminRepository> adminRepoProvider,
      Provider<CuotaRepository> cuotaRepoProvider) {
    this.adminRepoProvider = adminRepoProvider;
    this.cuotaRepoProvider = cuotaRepoProvider;
  }

  @Override
  public ReportesViewModel get() {
    return newInstance(adminRepoProvider.get(), cuotaRepoProvider.get());
  }

  public static ReportesViewModel_Factory create(Provider<AdminRepository> adminRepoProvider,
      Provider<CuotaRepository> cuotaRepoProvider) {
    return new ReportesViewModel_Factory(adminRepoProvider, cuotaRepoProvider);
  }

  public static ReportesViewModel newInstance(AdminRepository adminRepo,
      CuotaRepository cuotaRepo) {
    return new ReportesViewModel(adminRepo, cuotaRepo);
  }
}
