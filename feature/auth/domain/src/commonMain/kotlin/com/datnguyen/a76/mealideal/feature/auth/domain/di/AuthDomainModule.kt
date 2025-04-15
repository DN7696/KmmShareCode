package com.datnguyen.a76.mealideal.feature.auth.domain.di

import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.GetCurrentUserUseCaseUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.IGetCurrentUserUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ILoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignOutUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.ISignUpWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginFlowUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.LoginSuspendUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SendPasswordResetUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignInWithEmailUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignInWithGoogleUseCase
import com.datnguyen.a76.mealideal.feature.auth.domain.usecases.SignOutUseCase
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
        SignInWithEmailUseCase(get())
    }
    factory<ISignUpWithEmailUseCase> {
        SignUpWithEmailUseCase(get())
    }
    factory<ISignOutUseCase> {
        SignOutUseCase(get())
    }
    factory<ISendPasswordResetUseCase> {
        SendPasswordResetUseCase(get())
    }
    factory<IGetCurrentUserUseCase> {
        GetCurrentUserUseCaseUseCase(get())
    }
    factory<ISignInWithGoogleUseCase> {
        SignInWithGoogleUseCase(get())
    }
}