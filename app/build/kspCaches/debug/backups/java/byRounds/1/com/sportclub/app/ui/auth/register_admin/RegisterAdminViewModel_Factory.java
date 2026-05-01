package com.sportclub.app.ui.auth.register_admin;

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
public final class RegisterAdminViewModel_Factory implements Factory<RegisterAdminViewModel> {
  private final Provider<IAuthRepository> repoProvider;

  public RegisterAdminViewModel_Factory(Provider<IAuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public RegisterAdminViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static RegisterAdminViewModel_Factory create(Provider<IAuthRepository> repoProvider) {
    return new RegisterAdminViewModel_Factory(repoProvider);
  }

  public static RegisterAdminViewModel newInstance(IAuthRepository repo) {
    return new RegisterAdminViewModel(repo);
  }
}
