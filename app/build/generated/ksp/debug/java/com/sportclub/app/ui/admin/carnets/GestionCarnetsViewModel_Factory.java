package com.sportclub.app.ui.admin.carnets;

import com.sportclub.app.data.repository.AdminRepository;
import com.sportclub.app.services.CarnetPDFService;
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
public final class GestionCarnetsViewModel_Factory implements Factory<GestionCarnetsViewModel> {
  private final Provider<AdminRepository> adminRepoProvider;

  private final Provider<CarnetPDFService> pdfServiceProvider;

  public GestionCarnetsViewModel_Factory(Provider<AdminRepository> adminRepoProvider,
      Provider<CarnetPDFService> pdfServiceProvider) {
    this.adminRepoProvider = adminRepoProvider;
    this.pdfServiceProvider = pdfServiceProvider;
  }

  @Override
  public GestionCarnetsViewModel get() {
    return newInstance(adminRepoProvider.get(), pdfServiceProvider.get());
  }

  public static GestionCarnetsViewModel_Factory create(Provider<AdminRepository> adminRepoProvider,
      Provider<CarnetPDFService> pdfServiceProvider) {
    return new GestionCarnetsViewModel_Factory(adminRepoProvider, pdfServiceProvider);
  }

  public static GestionCarnetsViewModel newInstance(AdminRepository adminRepo,
      CarnetPDFService pdfService) {
    return new GestionCarnetsViewModel(adminRepo, pdfService);
  }
}
