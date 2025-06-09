package com.datnguyen.a76.mealideal.core.navigation

import android.util.Log
import androidx.lifecycle.ViewModel

class MyViewModel: ViewModel() {

    init {
        Log.d("asdas", " Vm init $this ")
    }

    override fun onCleared() {
        Log.d("asdas", " Vm DEL $this ")
        super.onCleared()
    }
}