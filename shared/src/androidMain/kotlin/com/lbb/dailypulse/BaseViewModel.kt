package com.lbb.dailypulse

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

// adaptation Android
actual open class BaseViewModel: ViewModel(){
    actual val scope = viewModelScope
}