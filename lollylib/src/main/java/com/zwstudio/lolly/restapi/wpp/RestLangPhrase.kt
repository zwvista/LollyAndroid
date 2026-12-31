package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MLangPhrase
import com.zwstudio.lolly.models.wpp.MLangPhrases
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestLangPhrase {
    @GET("langphrases?order=phrase")
    suspend fun getDataByLang(@Query("filter") filter: String): MLangPhrases

    @GET("langphrases")
    suspend fun getDataByLangPhrase(@Query("filter") vararg filters: String): MLangPhrases

    @GET("langphrases")
    suspend fun getDataById(@Query("filter") filter: String): MLangPhrases

    @FormUrlEncoded
    @PUT("langphrases/{id}")
    suspend fun updateTranslation(@Path("id") id: Int, @Field("translation") translation: String?): Int

    @PUT("langphrases/{id}")
    suspend fun update(@Path("id") id: Int, @Body item: MLangPhrase): Int

    @POST("langphrases")
    suspend fun create(@Body item: MLangPhrase): Int

    @FormUrlEncoded
    @POST("langphrases_delete")
    suspend fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_PHRASE") phrase: String,
               @Field("P_TRANSLATION") translation: String?): List<List<MSPResult>>
}
