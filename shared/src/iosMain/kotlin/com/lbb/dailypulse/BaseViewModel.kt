package com.lbb.dailypulse

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.cancel

//adaptation Ios
actual open class BaseViewModel {
    //viewModel inutilisable par ios on cree manuellement un coroutineScope
    actual val scope: CoroutineScope = CoroutineScope(Dispatchers.IO)
    /* On l'annule */
    fun clear(){
        scope.cancel()
    }
}