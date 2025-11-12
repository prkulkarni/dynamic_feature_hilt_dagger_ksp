package com.example.myapp;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class AppModule_ProvideUserRepositoryFactory implements Factory<UserRepository> {
  @Override
  public UserRepository get() {
    return provideUserRepository();
  }

  public static AppModule_ProvideUserRepositoryFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static UserRepository provideUserRepository() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideUserRepository());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideUserRepositoryFactory INSTANCE = new AppModule_ProvideUserRepositoryFactory();
  }
}
