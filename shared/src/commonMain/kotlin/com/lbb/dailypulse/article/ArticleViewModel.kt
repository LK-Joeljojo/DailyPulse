package com.lbb.dailypulse.article

import com.lbb.dailypulse.BaseViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

//gére l’état et la logique de l’écran Article.
class ArticleViewModel (
    private val useCase : ArticleUseCase
) : BaseViewModel() {
    //stocker l’état courant de l’écran Article.
    private val _articleState: MutableStateFlow<ArticleState> =
        MutableStateFlow(ArticleState(loading = true))

    //exposer l’état à l’extérieur en lecture seule.
    val articleState: StateFlow<ArticleState> get() = _articleState
    //initialise getArticle()
    init {
        getArticle()
    }

    //déclencher le chargement des articles.
    private fun getArticle() {
        //lancer du travail asynchrone
        scope.launch {            // coroutine creee
//            delay(1500) // suspend la coroutine pendant 1500ms
            try {
                _articleState.value = _articleState.value.copy(
                    loading = true,
                    error = null,
                )
                val fetchedArticles = useCase.getArticle()
                _articleState.value = _articleState.value.copy(
                    loading = false,
                    articles = fetchedArticles
                )
            }catch (e: Exception){
                _articleState.value = _articleState.value.copy(
                    loading = false,
                    error = e.message ?: "Unable to load Article"
                )
            }
//            _articleState.emit(ArticleState(error = "Something went wrong")) // la coroutine reprend
//
//            delay(1500) // suspend la coroutine pendant 500ms

//            val fetchedArticles = useCase.getArticle()
//
//            _articleState.emit(ArticleState(articles = fetchedArticles)) // la coroutine reprend
            //ArticleState est actualiser avec mockArticles
        }
    }

//    suspend fun fetchArticles(): List<Article> = mockAArticles

//    private val mockAArticles = listOf(
//        Article(
//            "https://image.cnbcfm.com/api/v1/image/107410169-17147508471714750843-34375819947-1080pnbcnews.jpg?v=1714750846&w=750&h=422&vtcrop=y",
//            "Stock market today: Live updates - CNBC",
//            "Futures were higher in premarket trading as Wall Street tried to regain its footing.",
//            "2025-11-09",
//        ),
//        Article(
//            "https://images.macrumors.com/t/ATSCaXc9FzbHTr6NbP5RJ8vbD54=/1600x/article-new/2020/05/iphone-carrier-deals-16x9.jpg",
//            "Best iPhone Deals (2023): Carrier Deals, Unlocked iPhones",
//            "Futures were higher in premarket trading as Wall Street tried to regain its footing.",
//            "2024-10-05",
//        ),
//        Article(
//            "https://atlasiko.com/assets/news/samsung-galaxy-ai-live-translate-phone-call.jpg",
//            "Samsung details ‘Galaxy AI’ and a feature that can translate phone calls in real time",
//            "Futures were higher in premarket trading as Wall Street tried to regain its footing.",
//            "2025-09-09",
//        ),
//    )

}