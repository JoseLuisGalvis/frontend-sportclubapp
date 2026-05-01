package com.sportclub.app.di;

import android.content.Context;
import com.sportclub.app.services.CarnetPDFService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class ServicesModule_ProvideCarnetPDFServiceFactory implements Factory<CarnetPDFService> {
  private final Provider<Context> contextProvider;

  public ServicesModule_ProvideCarnetPDFServiceFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public CarnetPDFService get() {
    return provideCarnetPDFService(contextProvider.get());
  }

  public static ServicesModule_ProvideCarnetPDFServiceFactory create(
      Provider<Context> contextProvider) {
    return new ServicesModule_ProvideCarnetPDFServiceFactory(contextProvider);
  }

  public static CarnetPDFService provideCarnetPDFService(Context context) {
    return Preconditions.checkNotNullFromProvides(ServicesModule.INSTANCE.provideCarnetPDFService(context));
  }
}
