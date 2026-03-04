package com.example.coroutinesapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class CounterViewModel : ViewModel() {

    private var counterJob: Job? = null

    private val _count = MutableLiveData(0)
    val count: LiveData<Int> = _count

    fun startCounter() {
        if (counterJob?.isActive == true) return

        counterJob = viewModelScope.launch {
            while (isActive) {
                delay(1000)
                _count.value = (_count.value ?: 0) + 1
            }
        }
    }

    fun stopCounter() {
        counterJob?.cancel()
        counterJob = null
    }
}

