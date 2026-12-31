package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MUnitWords
import io.reactivex.rxjava3.core.Single
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestUnitWord {
    @GET("vunitwords?order=unitpart&order=seqnum")
    fun getDataByTextbookUnitPart(@Query("filter") vararg filters: String): Single<MUnitWords>

    @GET("vunitwords?order=wordid")
    fun getDataByTextbook(@Query("filter") filter: String): Single<MUnitWords>

    @GET("vunitwords?order=textbookid&order=unit&order=part&order=seqnum")
    fun getDataByLang(@Query("filter") filter: String): Single<MUnitWords>

    @GET("vunitwords")
    fun getDataByLangWord(@Query("filter") vararg filters: String): Single<MUnitWords>

    @FormUrlEncoded
    @PUT("unitwords/{id}")
    fun updateSeqNum(@Path("id") id: Int, @Field("seqnum") seqnum: Int): Single<Int>

    @FormUrlEncoded
    @POST("unitwords_update")
    fun update(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): Single<List<List<MSPResult>>>

    @FormUrlEncoded
    @POST("unitwords_create")
    fun create(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): Single<List<List<MSPResult>>>

    @FormUrlEncoded
    @POST("unitwords_delete")
    fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): Single<List<List<MSPResult>>>

}
