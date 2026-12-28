package vn.edu.yersin.ghichu

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import java.util.concurrent.TimeUnit

interface GhiChuApi {
    @GET("posts?_limit=3")
    suspend fun tatCa(): List<BaiVietJson>
}

object GhiChuMang {
    // TODO: Mục E1 — dựng Retrofit (baseUrl, timeout, converter)
}
