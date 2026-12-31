package com.zwstudio.lolly.restapi.misc

import com.zwstudio.lolly.models.misc.MDictionaries
import retrofit2.http.GET
import retrofit2.http.Query

interface RestDictionary {
    @GET("vdictionaries?order=seqnum&order=dictname")
    suspend fun getDictsByLang(@Query("filter") filter: String): MDictionaries
    @GET("vdictsreference?order=seqnum&order=dictname")
    suspend fun getDictsReferenceByLang(@Query("filter") filter: String): MDictionaries
    @GET("vdictsnote")
    suspend fun getDictsNoteByLang(@Query("filter") filter: String): MDictionaries
    @GET("vdictstranslation")
    suspend fun getDictsTranslationByLang(@Query("filter") filter: String): MDictionaries
}
