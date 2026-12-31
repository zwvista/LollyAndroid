package com.zwstudio.lolly.restapi.wpp

import com.zwstudio.lolly.models.misc.MSPResult
import com.zwstudio.lolly.models.wpp.MUnitPhrases
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface RestUnitPhrase {
    @GET("vunitphrases?order=unitpart&order=seqnum")
    suspend fun getDataByTextbookUnitPart(@Query("filter") vararg filters: String): MUnitPhrases

    @GET("vunitphrases?order=phraseid")
    suspend fun getDataByTextbook(@Query("filter") vararg filters: String): MUnitPhrases

    @GET("vunitphrases?order=textbookid&order=unit&order=part&order=seqnum")
    suspend fun getDataByLang(@Query("filter") filter: String): MUnitPhrases

    @GET("vunitphrases")
    suspend fun getDataByLangPhrase(@Query("filter") vararg filters: String): MUnitPhrases

    @FormUrlEncoded
    @PUT("vunitphrases/{id}")
    suspend fun updateSeqNum(@Path("id") id: Int, @Field("seqnum") seqnum: Int): Int

    @FormUrlEncoded
    @POST("VUNITPHRASES_UPDATE")
    suspend fun update(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_PHRASEID") phraseid: Int,
               @Field("P_PHRASE") phrase: String,
               @Field("P_TRANSLATION") translation: String?): List<List<MSPResult>>

    @FormUrlEncoded
    @POST("VUNITPHRASES_CREATE")
    suspend fun create(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_PHRASEID") phraseid: Int,
               @Field("P_PHRASE") phrase: String,
               @Field("P_TRANSLATION") translation: String?): List<List<MSPResult>>

    @FormUrlEncoded
    @POST("VUNITPHRASES_DELETE")
    suspend fun delete(@Field("P_ID") id: Int, @Field("P_LANGID") langid: Int,
               @Field("P_TEXTBOOKID") textbookid: Int,
               @Field("P_UNIT") unit: Int, @Field("P_PART") part: Int,
               @Field("P_SEQNUM") seqnum: Int, @Field("P_PHRASEID") phraseid: Int,
               @Field("P_PHRASE") phrase: String,
               @Field("P_TRANSLATION") translation: String?): List<List<MSPResult>>

}
