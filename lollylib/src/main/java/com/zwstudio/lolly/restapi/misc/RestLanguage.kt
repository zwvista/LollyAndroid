package com.zwstudio.lolly.restapi.misc

import com.zwstudio.lolly.models.misc.MLanguages
import retrofit2.http.GET

interface RestLanguage {
    @GET("languages?filter=id,neq,0")
    suspend fun getData(): MLanguages
}
