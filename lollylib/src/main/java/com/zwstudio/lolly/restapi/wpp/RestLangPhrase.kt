package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MLangPhrase
import com.zwstudio.lolly.models.wpp.MLangPhrases
import io.reactivex.rxjava3.core.Single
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
    fun getDataByLang(@Query("filter") filter: String): Single<MLangPhrases>

    @GET("langphrases")
    fun getDataByLangPhrase(@Query("filter") vararg filters: String): Single<MLangPhrases>

    @GET("langphrases")
    fun getDataById(@Query("filter") filter: String): Single<MLangPhrases>

    @FormUrlEncoded
    @PUT("langphrases/{id}")
    fun updateTranslation(@Path("id") id: Int, @Field("translation") translation: String?): Single<Int>

    @PUT("langphrases/{id}")
    fun update(@Path("id") id: Int, @Body item: MLangPhrase): Single<Int>

    @POST("langphrases")
    fun create(@Body item: MLangPhrase): Single<Int>

    @FormUrlEncoded
    @POST("langphrases_delete")
    fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_PHRASE") phrase: String,
               @Field("P_TRANSLATION") translation: String?): Single<List<List<MSPResult>>>
}
