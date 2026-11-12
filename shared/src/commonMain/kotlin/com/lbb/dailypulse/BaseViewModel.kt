package com.lbb.dailypulse

import kotlinx.coroutines.CoroutineScope

//définir ce dont un ViewModel partagé a besoin, sans dépendre d’Android ou iOS.
expect open class BaseViewModel() {
    val scope: CoroutineScope
}
/* Coroutine et struture concurrentielle
Coroutine : est une tache legere
qui peut etre suspendue puis reprise sans bloquer inutilement un thread.
Une coroutine est beaucoup plus legere qu'un thread

// Thread : est une ressource systeme relativement lourde
// Une fonction suspend doit etre appeler dans un autre fonction suspend ou dans une coroutine

Le CoroutineScope definit le cycle de vie des coroutines
Un job definit le cycle de vie d'une coroutinew, Il peut etre :
- New
- Active
- Completing
- Completed
- Cancelled

Launch : faire une tache sans resultat direct
Async : Faire une tache et recuperer le resultat
jhone5k@gen
*/
