package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MLangWord
import com.zwstudio.lolly.models.wpp.MLangWords
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestLangWord {
    @GET("vlangwords?order=word")
    fun getDataByLang(@Query("filter") filter: String): Single<MLangWords>

    @GET("vlangwords")
    fun getDataByLangWord(@Query("filter") vararg filters: String): Single<MLangWords>

    @GET("vlangwords")
    fun getDataById(@Query("filter") filter: String): Single<MLangWords>

    @FormUrlEncoded
    @PUT("langwords/{id}")
    fun updateNote(@Path("id") id: Int, @Field("note") note: String?): Single<Int>

    @PUT("langwords/{id}")
    fun update(@Path("id") id: Int, @Body item: MLangWord): Single<Int>

    @POST("langwords")
    fun create(@Body item: MLangWord): Single<Int>

    @FormUrlEncoded
    @POST("langwords_delete")
    fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): Single<List<List<MSPResult>>>

}
