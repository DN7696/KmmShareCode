package com.datnguyen.a76.mealideal.feature.auth.domain.di

import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILogoutUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignUpWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LogoutUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignUpWithEmailUseCase
import org.koin.dsl.module

val provideAuthFeatureDomainModule = module {
    factory<ILoginFlowUseCase> {
        LoginFlowUseCase(get())
    }
    factory<ILoginSuspendUseCase> {
        LoginSuspendUseCase(get())
    }
    factory<ISignInWithEmailUseCase> {
        SignInWithEmailUseCase(get(), get())
    }
    factory<ISignUpWithEmailUseCase> {
        SignUpWithEmailUseCase(get())
    }
    factory<ISendPasswordResetUseCase> {
        SendPasswordResetUseCase(get())
    }
    factory<ISignInWithGoogleUseCase> {
        SignInWithGoogleUseCase(get(), get())
    }
    factory<ILogoutUseCase> {
        LogoutUseCase(get())
    }
}