package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MUnitWords
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestUnitWord {
    @GET("vunitwords?order=unitpart&order=seqnum")
    suspend fun getDataByTextbookUnitPart(@Query("filter") vararg filters: String): MUnitWords

    @GET("vunitwords?order=wordid")
    suspend fun getDataByTextbook(@Query("filter") filter: String): MUnitWords

    @GET("vunitwords?order=textbookid&order=unit&order=part&order=seqnum")
    suspend fun getDataByLang(@Query("filter") filter: String): MUnitWords

    @GET("vunitwords")
    suspend fun getDataByLangWord(@Query("filter") vararg filters: String): MUnitWords

    @FormUrlEncoded
    @PUT("unitwords/{id}")
    suspend fun updateSeqNum(@Path("id") id: Int, @Field("seqnum") seqnum: Int): Int

    @FormUrlEncoded
    @POST("unitwords_update")
    suspend fun update(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): List<List<MSPResult>>

    @FormUrlEncoded
    @POST("unitwords_create")
    suspend fun create(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): List<List<MSPResult>>

    @FormUrlEncoded
    @POST("unitwords_delete")
    suspend fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_WORDID") wordid: Int,
               @Field("P_WORD") word: String, @Field("P_NOTE") note: String?,
               @Field("P_FAMIID") famiid: Int,
               @Field("P_CORRECT") correct: Int, @Field("P_TOTAL") total: Int): List<List<MSPResult>>

}
