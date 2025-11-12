package com.example.feature_login;

import com.example.myapp.FeatureDependencies;
import dagger.internal.DaggerGenerated;
import dagger.internal.Preconditions;
import javax.annotation.processing.Generated;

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
public final class DaggerFeatureComponent {
  private DaggerFeatureComponent() {
  }

  public static FeatureComponent.Builder builder() {
    return new Builder();
  }

  private static final class Builder implements FeatureComponent.Builder {
    private FeatureDependencies featureDependencies;

    @Override
    public Builder dependencies(FeatureDependencies deps) {
      this.featureDependencies = Preconditions.checkNotNull(deps);
      return this;
    }

    @Override
    public FeatureComponent build() {
      Preconditions.checkBuilderRequirement(featureDependencies, FeatureDependencies.class);
      return new FeatureComponentImpl(featureDependencies);
    }
  }

  private static final class FeatureComponentImpl implements FeatureComponent {
    private final FeatureDependencies featureDependencies;

    private final FeatureComponentImpl featureComponentImpl = this;

    private FeatureComponentImpl(FeatureDependencies featureDependenciesParam) {
      this.featureDependencies = featureDependenciesParam;

    }

    private LoginHelper loginHelper() {
      return FeatureModule_ProvideLoginHelperFactory.provideLoginHelper(Preconditions.checkNotNullFromComponent(featureDependencies.userRepository()));
    }

    @Override
    public void inject(LoginActivity activity) {
      injectLoginActivity(activity);
    }

    private LoginActivity injectLoginActivity(LoginActivity instance) {
      LoginActivity_MembersInjector.injectLoginHelper(instance, loginHelper());
      return instance;
    }
  }
}
