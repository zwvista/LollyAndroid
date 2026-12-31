package com.zwstudio.lolly.services.misc

import com.zwstudio.lolly.common.retrofitJson
import com.zwstudio.lolly.models.misc.MVoice
import com.zwstudio.lolly.restapi.misc.RestVoice
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class VoiceService {
    private val api = retrofitJson.create(RestVoice::class.java)

    suspend fun getDataByLang(langid: Int): List<MVoice> = withContext(Dispatchers.IO) {
        api.getDataByLang("langid,eq,$langid", "voicetypeid,eq,4").records
    }
}
