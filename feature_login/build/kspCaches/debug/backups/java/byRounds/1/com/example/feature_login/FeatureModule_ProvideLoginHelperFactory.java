package com.example.feature_login;

import com.example.myapp.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class FeatureModule_ProvideLoginHelperFactory implements Factory<LoginHelper> {
  private final Provider<UserRepository> repoProvider;

  public FeatureModule_ProvideLoginHelperFactory(Provider<UserRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public LoginHelper get() {
    return provideLoginHelper(repoProvider.get());
  }

  public static FeatureModule_ProvideLoginHelperFactory create(
      Provider<UserRepository> repoProvider) {
    return new FeatureModule_ProvideLoginHelperFactory(repoProvider);
  }

  public static LoginHelper provideLoginHelper(UserRepository repo) {
    return Preconditions.checkNotNullFromProvides(FeatureModule.INSTANCE.provideLoginHelper(repo));
  }
}
