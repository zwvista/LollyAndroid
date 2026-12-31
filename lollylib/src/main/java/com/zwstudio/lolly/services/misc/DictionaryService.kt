package com.zwstudio.lolly.services.misc

import com.zwstudio.lolly.common.retrofitJson
import com.zwstudio.lolly.models.misc.MDictionary
import com.zwstudio.lolly.restapi.misc.RestDictionary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DictionaryService {
    private val api = retrofitJson.create(RestDictionary::class.java)

    suspend fun getDictsByLang(langid: Int): List<MDictionary> = withContext(Dispatchers.IO) {
        api.getDictsByLang("langidfrom,eq,$langid").records
    }

    suspend fun getDictsReferenceByLang(langid: Int): List<MDictionary> = withContext(Dispatchers.IO) {
        api.getDictsReferenceByLang("langidfrom,eq,$langid").records
    }

    suspend fun getDictsNoteByLang(langid: Int): List<MDictionary> = withContext(Dispatchers.IO) {
        api.getDictsNoteByLang("langidfrom,eq,$langid").records
    }

    suspend fun getDictsTranslationByLang(langid: Int): List<MDictionary> = withContext(Dispatchers.IO) {
        api.getDictsTranslationByLang("langidfrom,eq,$langid").records
    }
}
