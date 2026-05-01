package com.sportclub.app.ui.admin.crud;

import com.sportclub.app.data.repository.AdminRepository;
import com.sportclub.app.domain.repository.IAuthRepository;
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
public final class CrudAdminViewModel_Factory implements Factory<CrudAdminViewModel> {
  private final Provider<AdminRepository> adminRepoProvider;

  private final Provider<IAuthRepository> authRepoProvider;

  public CrudAdminViewModel_Factory(Provider<AdminRepository> adminRepoProvider,
      Provider<IAuthRepository> authRepoProvider) {
    this.adminRepoProvider = adminRepoProvider;
    this.authRepoProvider = authRepoProvider;
  }

  @Override
  public CrudAdminViewModel get() {
    return newInstance(adminRepoProvider.get(), authRepoProvider.get());
  }

  public static CrudAdminViewModel_Factory create(Provider<AdminRepository> adminRepoProvider,
      Provider<IAuthRepository> authRepoProvider) {
    return new CrudAdminViewModel_Factory(adminRepoProvider, authRepoProvider);
  }

  public static CrudAdminViewModel newInstance(AdminRepository adminRepo,
      IAuthRepository authRepo) {
    return new CrudAdminViewModel(adminRepo, authRepo);
  }
}
