package com.zwstudio.lolly.restapi.misc

import com.zwstudio.lolly.models.misc.MDictionaries
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Query

interface RestDictionary {
    @GET("vdictionaries?order=seqnum&order=dictname")
    fun getDictsByLang(@Query("filter") filter: String): Single<MDictionaries>
    @GET("vdictsreference?order=seqnum&order=dictname")
    fun getDictsReferenceByLang(@Query("filter") filter: String): Single<MDictionaries>
    @GET("vdictsnote")
    fun getDictsNoteByLang(@Query("filter") filter: String): Single<MDictionaries>
    @GET("vdictstranslation")
    fun getDictsTranslationByLang(@Query("filter") filter: String): Single<MDictionaries>
}
