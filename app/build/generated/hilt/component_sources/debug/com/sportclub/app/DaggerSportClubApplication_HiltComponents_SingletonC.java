package com.sportclub.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.sportclub.app.data.db.SportClubDatabase;
import com.sportclub.app.data.db.dao.CuotaDao;
import com.sportclub.app.data.db.dao.PagoDao;
import com.sportclub.app.data.db.dao.PersonaDao;
import com.sportclub.app.data.db.dao.SocioDao;
import com.sportclub.app.data.db.dao.UsuarioDao;
import com.sportclub.app.data.remote.api.SportClubApi;
import com.sportclub.app.data.remote.interceptor.AuthInterceptor;
import com.sportclub.app.data.repository.AdminRepository;
import com.sportclub.app.data.repository.CuotaRepository;
import com.sportclub.app.di.DatabaseModule_ProvideCuotaDaoFactory;
import com.sportclub.app.di.DatabaseModule_ProvideDatabaseFactory;
import com.sportclub.app.di.DatabaseModule_ProvidePagoDaoFactory;
import com.sportclub.app.di.DatabaseModule_ProvidePersonaDaoFactory;
import com.sportclub.app.di.DatabaseModule_ProvideSocioDaoFactory;
import com.sportclub.app.di.DatabaseModule_ProvideUsuarioDaoFactory;
import com.sportclub.app.di.NetworkModule_ProvideApiFactory;
import com.sportclub.app.di.NetworkModule_ProvideAuthInterceptorFactory;
import com.sportclub.app.di.NetworkModule_ProvideOkHttpClientFactory;
import com.sportclub.app.di.NetworkModule_ProvideRetrofitFactory;
import com.sportclub.app.di.RepositoryModule_ProvideAuthRepositoryFactory;
import com.sportclub.app.di.RepositoryModule_ProvidePaymentRepositoryFactory;
import com.sportclub.app.di.RepositoryModule_ProvidePersonaRepositoryFactory;
import com.sportclub.app.di.RepositoryModule_ProvideSessionRepositoryFactory;
import com.sportclub.app.di.ServicesModule_ProvideCarnetPDFServiceFactory;
import com.sportclub.app.di.UseCaseModule_ProvideLoginUseCaseFactory;
import com.sportclub.app.di.UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory;
import com.sportclub.app.di.UseCaseModule_ProvideRegistrarSocioUseCaseFactory;
import com.sportclub.app.di.UseCaseModule_ProvideVerificarPagoUseCaseFactory;
import com.sportclub.app.domain.repository.IAuthRepository;
import com.sportclub.app.domain.repository.IPaymentRepository;
import com.sportclub.app.domain.repository.IPersonaRepository;
import com.sportclub.app.domain.repository.ISessionRepository;
import com.sportclub.app.domain.usecase.LoginUseCase;
import com.sportclub.app.domain.usecase.RegistrarNoSocioUseCase;
import com.sportclub.app.domain.usecase.RegistrarSocioUseCase;
import com.sportclub.app.domain.usecase.VerificarPagoUseCase;
import com.sportclub.app.services.CarnetPDFService;
import com.sportclub.app.ui.admin.carnets.GestionCarnetsActivity;
import com.sportclub.app.ui.admin.carnets.GestionCarnetsViewModel;
import com.sportclub.app.ui.admin.carnets.GestionCarnetsViewModel_HiltModules;
import com.sportclub.app.ui.admin.crud.CrudAdminActivity;
import com.sportclub.app.ui.admin.crud.CrudAdminViewModel;
import com.sportclub.app.ui.admin.crud.CrudAdminViewModel_HiltModules;
import com.sportclub.app.ui.admin.cuotas.CobroCuotasActivity;
import com.sportclub.app.ui.admin.cuotas.CobroCuotasViewModel;
import com.sportclub.app.ui.admin.cuotas.CobroCuotasViewModel_HiltModules;
import com.sportclub.app.ui.admin.reportes.ReportesActivity;
import com.sportclub.app.ui.admin.reportes.ReportesViewModel;
import com.sportclub.app.ui.admin.reportes.ReportesViewModel_HiltModules;
import com.sportclub.app.ui.auth.login.AdminLoginActivity;
import com.sportclub.app.ui.auth.login.AdminLoginViewModel;
import com.sportclub.app.ui.auth.login.AdminLoginViewModel_HiltModules;
import com.sportclub.app.ui.auth.register_admin.RegisterAdminActivity;
import com.sportclub.app.ui.auth.register_admin.RegisterAdminViewModel;
import com.sportclub.app.ui.auth.register_admin.RegisterAdminViewModel_HiltModules;
import com.sportclub.app.ui.nosocio.RegisterNoSocioActivity;
import com.sportclub.app.ui.nosocio.RegisterNoSocioViewModel;
import com.sportclub.app.ui.nosocio.RegisterNoSocioViewModel_HiltModules;
import com.sportclub.app.ui.socio.RegisterSocioActivity;
import com.sportclub.app.ui.socio.RegisterSocioViewModel;
import com.sportclub.app.ui.socio.RegisterSocioViewModel_HiltModules;
import com.sportclub.app.ui.stripe.StripePaymentActivity;
import com.sportclub.app.ui.stripe.StripePaymentViewModel;
import com.sportclub.app.ui.stripe.StripePaymentViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DelegateFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerSportClubApplication_HiltComponents_SingletonC {
  private DaggerSportClubApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public SportClubApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SportClubApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SportClubApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SportClubApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SportClubApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SportClubApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SportClubApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SportClubApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public SportClubApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SportClubApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends SportClubApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends SportClubApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends SportClubApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectGestionCarnetsActivity(GestionCarnetsActivity gestionCarnetsActivity) {
    }

    @Override
    public void injectCrudAdminActivity(CrudAdminActivity crudAdminActivity) {
    }

    @Override
    public void injectCobroCuotasActivity(CobroCuotasActivity cobroCuotasActivity) {
    }

    @Override
    public void injectReportesActivity(ReportesActivity reportesActivity) {
    }

    @Override
    public void injectAdminLoginActivity(AdminLoginActivity adminLoginActivity) {
    }

    @Override
    public void injectRegisterAdminActivity(RegisterAdminActivity registerAdminActivity) {
    }

    @Override
    public void injectRegisterNoSocioActivity(RegisterNoSocioActivity registerNoSocioActivity) {
    }

    @Override
    public void injectRegisterSocioActivity(RegisterSocioActivity registerSocioActivity) {
    }

    @Override
    public void injectStripePaymentActivity(StripePaymentActivity stripePaymentActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(9).put(LazyClassKeyProvider.com_sportclub_app_ui_auth_login_AdminLoginViewModel, AdminLoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel, CobroCuotasViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_crud_CrudAdminViewModel, CrudAdminViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel, GestionCarnetsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel, RegisterAdminViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel, RegisterNoSocioViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_socio_RegisterSocioViewModel, RegisterSocioViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_reportes_ReportesViewModel, ReportesViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sportclub_app_ui_stripe_StripePaymentViewModel, StripePaymentViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_sportclub_app_ui_socio_RegisterSocioViewModel = "com.sportclub.app.ui.socio.RegisterSocioViewModel";

      static String com_sportclub_app_ui_admin_crud_CrudAdminViewModel = "com.sportclub.app.ui.admin.crud.CrudAdminViewModel";

      static String com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel = "com.sportclub.app.ui.admin.carnets.GestionCarnetsViewModel";

      static String com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel = "com.sportclub.app.ui.admin.cuotas.CobroCuotasViewModel";

      static String com_sportclub_app_ui_admin_reportes_ReportesViewModel = "com.sportclub.app.ui.admin.reportes.ReportesViewModel";

      static String com_sportclub_app_ui_stripe_StripePaymentViewModel = "com.sportclub.app.ui.stripe.StripePaymentViewModel";

      static String com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel = "com.sportclub.app.ui.auth.register_admin.RegisterAdminViewModel";

      static String com_sportclub_app_ui_auth_login_AdminLoginViewModel = "com.sportclub.app.ui.auth.login.AdminLoginViewModel";

      static String com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel = "com.sportclub.app.ui.nosocio.RegisterNoSocioViewModel";

      @KeepFieldType
      RegisterSocioViewModel com_sportclub_app_ui_socio_RegisterSocioViewModel2;

      @KeepFieldType
      CrudAdminViewModel com_sportclub_app_ui_admin_crud_CrudAdminViewModel2;

      @KeepFieldType
      GestionCarnetsViewModel com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel2;

      @KeepFieldType
      CobroCuotasViewModel com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel2;

      @KeepFieldType
      ReportesViewModel com_sportclub_app_ui_admin_reportes_ReportesViewModel2;

      @KeepFieldType
      StripePaymentViewModel com_sportclub_app_ui_stripe_StripePaymentViewModel2;

      @KeepFieldType
      RegisterAdminViewModel com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel2;

      @KeepFieldType
      AdminLoginViewModel com_sportclub_app_ui_auth_login_AdminLoginViewModel2;

      @KeepFieldType
      RegisterNoSocioViewModel com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel2;
    }
  }

  private static final class ViewModelCImpl extends SportClubApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AdminLoginViewModel> adminLoginViewModelProvider;

    private Provider<CobroCuotasViewModel> cobroCuotasViewModelProvider;

    private Provider<CrudAdminViewModel> crudAdminViewModelProvider;

    private Provider<GestionCarnetsViewModel> gestionCarnetsViewModelProvider;

    private Provider<RegisterAdminViewModel> registerAdminViewModelProvider;

    private Provider<RegisterNoSocioViewModel> registerNoSocioViewModelProvider;

    private Provider<RegisterSocioViewModel> registerSocioViewModelProvider;

    private Provider<ReportesViewModel> reportesViewModelProvider;

    private Provider<StripePaymentViewModel> stripePaymentViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private CuotaRepository cuotaRepository() {
      return new CuotaRepository(singletonCImpl.cuotaDao(), singletonCImpl.pagoDao());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.adminLoginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.cobroCuotasViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.crudAdminViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.gestionCarnetsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.registerAdminViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.registerNoSocioViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.registerSocioViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.reportesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.stripePaymentViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(9).put(LazyClassKeyProvider.com_sportclub_app_ui_auth_login_AdminLoginViewModel, ((Provider) adminLoginViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel, ((Provider) cobroCuotasViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_crud_CrudAdminViewModel, ((Provider) crudAdminViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel, ((Provider) gestionCarnetsViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel, ((Provider) registerAdminViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel, ((Provider) registerNoSocioViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_socio_RegisterSocioViewModel, ((Provider) registerSocioViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_admin_reportes_ReportesViewModel, ((Provider) reportesViewModelProvider)).put(LazyClassKeyProvider.com_sportclub_app_ui_stripe_StripePaymentViewModel, ((Provider) stripePaymentViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel = "com.sportclub.app.ui.nosocio.RegisterNoSocioViewModel";

      static String com_sportclub_app_ui_auth_login_AdminLoginViewModel = "com.sportclub.app.ui.auth.login.AdminLoginViewModel";

      static String com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel = "com.sportclub.app.ui.auth.register_admin.RegisterAdminViewModel";

      static String com_sportclub_app_ui_socio_RegisterSocioViewModel = "com.sportclub.app.ui.socio.RegisterSocioViewModel";

      static String com_sportclub_app_ui_admin_reportes_ReportesViewModel = "com.sportclub.app.ui.admin.reportes.ReportesViewModel";

      static String com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel = "com.sportclub.app.ui.admin.cuotas.CobroCuotasViewModel";

      static String com_sportclub_app_ui_admin_crud_CrudAdminViewModel = "com.sportclub.app.ui.admin.crud.CrudAdminViewModel";

      static String com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel = "com.sportclub.app.ui.admin.carnets.GestionCarnetsViewModel";

      static String com_sportclub_app_ui_stripe_StripePaymentViewModel = "com.sportclub.app.ui.stripe.StripePaymentViewModel";

      @KeepFieldType
      RegisterNoSocioViewModel com_sportclub_app_ui_nosocio_RegisterNoSocioViewModel2;

      @KeepFieldType
      AdminLoginViewModel com_sportclub_app_ui_auth_login_AdminLoginViewModel2;

      @KeepFieldType
      RegisterAdminViewModel com_sportclub_app_ui_auth_register_admin_RegisterAdminViewModel2;

      @KeepFieldType
      RegisterSocioViewModel com_sportclub_app_ui_socio_RegisterSocioViewModel2;

      @KeepFieldType
      ReportesViewModel com_sportclub_app_ui_admin_reportes_ReportesViewModel2;

      @KeepFieldType
      CobroCuotasViewModel com_sportclub_app_ui_admin_cuotas_CobroCuotasViewModel2;

      @KeepFieldType
      CrudAdminViewModel com_sportclub_app_ui_admin_crud_CrudAdminViewModel2;

      @KeepFieldType
      GestionCarnetsViewModel com_sportclub_app_ui_admin_carnets_GestionCarnetsViewModel2;

      @KeepFieldType
      StripePaymentViewModel com_sportclub_app_ui_stripe_StripePaymentViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.sportclub.app.ui.auth.login.AdminLoginViewModel 
          return (T) new AdminLoginViewModel(singletonCImpl.loginUseCase());

          case 1: // com.sportclub.app.ui.admin.cuotas.CobroCuotasViewModel 
          return (T) new CobroCuotasViewModel(viewModelCImpl.cuotaRepository());

          case 2: // com.sportclub.app.ui.admin.crud.CrudAdminViewModel 
          return (T) new CrudAdminViewModel(singletonCImpl.adminRepositoryProvider.get(), singletonCImpl.provideAuthRepositoryProvider.get());

          case 3: // com.sportclub.app.ui.admin.carnets.GestionCarnetsViewModel 
          return (T) new GestionCarnetsViewModel(singletonCImpl.adminRepositoryProvider.get(), singletonCImpl.provideCarnetPDFServiceProvider.get());

          case 4: // com.sportclub.app.ui.auth.register_admin.RegisterAdminViewModel 
          return (T) new RegisterAdminViewModel(singletonCImpl.provideAuthRepositoryProvider.get());

          case 5: // com.sportclub.app.ui.nosocio.RegisterNoSocioViewModel 
          return (T) new RegisterNoSocioViewModel(singletonCImpl.registrarNoSocioUseCase());

          case 6: // com.sportclub.app.ui.socio.RegisterSocioViewModel 
          return (T) new RegisterSocioViewModel(singletonCImpl.registrarSocioUseCase());

          case 7: // com.sportclub.app.ui.admin.reportes.ReportesViewModel 
          return (T) new ReportesViewModel(singletonCImpl.adminRepositoryProvider.get(), viewModelCImpl.cuotaRepository());

          case 8: // com.sportclub.app.ui.stripe.StripePaymentViewModel 
          return (T) new StripePaymentViewModel(singletonCImpl.verificarPagoUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SportClubApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends SportClubApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends SportClubApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SportClubDatabase> provideDatabaseProvider;

    private Provider<IAuthRepository> provideAuthRepositoryProvider;

    private Provider<ISessionRepository> provideSessionRepositoryProvider;

    private Provider<AuthInterceptor> provideAuthInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<SportClubApi> provideApiProvider;

    private Provider<AdminRepository> adminRepositoryProvider;

    private Provider<CarnetPDFService> provideCarnetPDFServiceProvider;

    private Provider<IPersonaRepository> providePersonaRepositoryProvider;

    private Provider<IPaymentRepository> providePaymentRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private LoginUseCase loginUseCase() {
      return UseCaseModule_ProvideLoginUseCaseFactory.provideLoginUseCase(provideAuthRepositoryProvider.get(), provideSessionRepositoryProvider.get());
    }

    private CuotaDao cuotaDao() {
      return DatabaseModule_ProvideCuotaDaoFactory.provideCuotaDao(provideDatabaseProvider.get());
    }

    private PagoDao pagoDao() {
      return DatabaseModule_ProvidePagoDaoFactory.providePagoDao(provideDatabaseProvider.get());
    }

    private UsuarioDao usuarioDao() {
      return DatabaseModule_ProvideUsuarioDaoFactory.provideUsuarioDao(provideDatabaseProvider.get());
    }

    private SocioDao socioDao() {
      return DatabaseModule_ProvideSocioDaoFactory.provideSocioDao(provideDatabaseProvider.get());
    }

    private PersonaDao personaDao() {
      return DatabaseModule_ProvidePersonaDaoFactory.providePersonaDao(provideDatabaseProvider.get());
    }

    private RegistrarNoSocioUseCase registrarNoSocioUseCase() {
      return UseCaseModule_ProvideRegistrarNoSocioUseCaseFactory.provideRegistrarNoSocioUseCase(providePersonaRepositoryProvider.get(), provideAuthRepositoryProvider.get(), providePaymentRepositoryProvider.get());
    }

    private RegistrarSocioUseCase registrarSocioUseCase() {
      return UseCaseModule_ProvideRegistrarSocioUseCaseFactory.provideRegistrarSocioUseCase(providePersonaRepositoryProvider.get(), provideAuthRepositoryProvider.get(), providePaymentRepositoryProvider.get());
    }

    private VerificarPagoUseCase verificarPagoUseCase() {
      return UseCaseModule_ProvideVerificarPagoUseCaseFactory.provideVerificarPagoUseCase(providePaymentRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<SportClubDatabase>(singletonCImpl, 1));
      this.provideAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<IAuthRepository>(singletonCImpl, 0));
      this.provideSessionRepositoryProvider = new DelegateFactory<>();
      this.provideAuthInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<AuthInterceptor>(singletonCImpl, 6));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 5));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 4));
      this.provideApiProvider = DoubleCheck.provider(new SwitchingProvider<SportClubApi>(singletonCImpl, 3));
      DelegateFactory.setDelegate(provideSessionRepositoryProvider, DoubleCheck.provider(new SwitchingProvider<ISessionRepository>(singletonCImpl, 2)));
      this.adminRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AdminRepository>(singletonCImpl, 7));
      this.provideCarnetPDFServiceProvider = DoubleCheck.provider(new SwitchingProvider<CarnetPDFService>(singletonCImpl, 8));
      this.providePersonaRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<IPersonaRepository>(singletonCImpl, 9));
      this.providePaymentRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<IPaymentRepository>(singletonCImpl, 10));
    }

    @Override
    public void injectSportClubApplication(SportClubApplication sportClubApplication) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.sportclub.app.domain.repository.IAuthRepository 
          return (T) RepositoryModule_ProvideAuthRepositoryFactory.provideAuthRepository(singletonCImpl.provideDatabaseProvider.get());

          case 1: // com.sportclub.app.data.db.SportClubDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.sportclub.app.domain.repository.ISessionRepository 
          return (T) RepositoryModule_ProvideSessionRepositoryFactory.provideSessionRepository(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideApiProvider.get());

          case 3: // com.sportclub.app.data.remote.api.SportClubApi 
          return (T) NetworkModule_ProvideApiFactory.provideApi(singletonCImpl.provideRetrofitProvider.get());

          case 4: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 5: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.provideAuthInterceptorProvider.get());

          case 6: // com.sportclub.app.data.remote.interceptor.AuthInterceptor 
          return (T) NetworkModule_ProvideAuthInterceptorFactory.provideAuthInterceptor(DoubleCheck.lazy(singletonCImpl.provideSessionRepositoryProvider));

          case 7: // com.sportclub.app.data.repository.AdminRepository 
          return (T) new AdminRepository(singletonCImpl.usuarioDao(), singletonCImpl.socioDao(), singletonCImpl.personaDao());

          case 8: // com.sportclub.app.services.CarnetPDFService 
          return (T) ServicesModule_ProvideCarnetPDFServiceFactory.provideCarnetPDFService(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.sportclub.app.domain.repository.IPersonaRepository 
          return (T) RepositoryModule_ProvidePersonaRepositoryFactory.providePersonaRepository(singletonCImpl.provideDatabaseProvider.get());

          case 10: // com.sportclub.app.domain.repository.IPaymentRepository 
          return (T) RepositoryModule_ProvidePaymentRepositoryFactory.providePaymentRepository(singletonCImpl.provideApiProvider.get(), singletonCImpl.provideDatabaseProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
