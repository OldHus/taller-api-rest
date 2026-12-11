package co.edu.unal.rickandmorty.data

import android.util.Log
import java.io.IOException
import java.util.concurrent.atomic.AtomicLong
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import okhttp3.Interceptor
import okhttp3.Response

data class LoggedRequest(
    val id: Long,
    val method: String,
    val url: String,
    val code: Int?, // null si no hubo respuesta
    val millis: Long
)

// Lista de peticiones que observa la pantalla
object RequestLog {
    private val counter = AtomicLong(0)
    private val _items = MutableStateFlow<List<LoggedRequest>>(emptyList())
    val items: StateFlow<List<LoggedRequest>> = _items.asStateFlow()

    fun add(method: String, url: String, code: Int?, millis: Long) {
        val request = LoggedRequest(counter.incrementAndGet(), method, url, code, millis)
        _items.update { listOf(request) + it } // la más reciente primero
    }
}

// Intercepta cada petición, mide el tiempo y la registra
class RequestLogInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val start = System.nanoTime()
        try {
            val response = chain.proceed(request)
            val millis = (System.nanoTime() - start) / 1_000_000
            Log.d("API", "${response.code} ${request.method} ${request.url} (${millis} ms)")
            RequestLog.add(request.method, request.url.toString(), response.code, millis)
            return response
        } catch (e: IOException) {
            // Sin conexión o tiempo agotado
            val millis = (System.nanoTime() - start) / 1_000_000
            Log.e("API", "ERROR ${request.method} ${request.url}: ${e.message}")
            RequestLog.add(request.method, request.url.toString(), null, millis)
            throw e
        }
    }
}