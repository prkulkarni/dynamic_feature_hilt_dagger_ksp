package com.example.feature_login;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class LoginActivity_MembersInjector implements MembersInjector<LoginActivity> {
  private final Provider<LoginHelper> loginHelperProvider;

  public LoginActivity_MembersInjector(Provider<LoginHelper> loginHelperProvider) {
    this.loginHelperProvider = loginHelperProvider;
  }

  public static MembersInjector<LoginActivity> create(Provider<LoginHelper> loginHelperProvider) {
    return new LoginActivity_MembersInjector(loginHelperProvider);
  }

  @Override
  public void injectMembers(LoginActivity instance) {
    injectLoginHelper(instance, loginHelperProvider.get());
  }

  @InjectedFieldSignature("com.example.feature_login.LoginActivity.loginHelper")
  public static void injectLoginHelper(LoginActivity instance, LoginHelper loginHelper) {
    instance.loginHelper = loginHelper;
  }
}
