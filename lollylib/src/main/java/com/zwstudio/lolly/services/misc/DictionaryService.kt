package com.zwstudio.lolly.services.misc

import com.zwstudio.lolly.common.retrofitJson
import com.zwstudio.lolly.models.misc.MDictionary
import com.zwstudio.lolly.restapi.misc.RestDictionary
import io.reactivex.rxjava3.core.Single

class DictionaryService {
    private val api = retrofitJson.create(RestDictionary::class.java)

    fun getDictsByLang(langid: Int): Single<List<MDictionary>> =
        api.getDictsByLang("langidfrom,eq,$langid")
            .map { it.records }

    fun getDictsReferenceByLang(langid: Int): Single<List<MDictionary>> =
        api.getDictsReferenceByLang("langidfrom,eq,$langid")
            .map { it.records }

    fun getDictsNoteByLang(langid: Int): Single<List<MDictionary>> =
        api.getDictsNoteByLang("langidfrom,eq,$langid")
            .map { it.records }

    fun getDictsTranslationByLang(langid: Int): Single<List<MDictionary>> =
        api.getDictsTranslationByLang("langidfrom,eq,$langid")
            .map { it.records }
}
