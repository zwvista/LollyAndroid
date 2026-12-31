package com.zwstudio.lolly.services.misc

import com.zwstudio.lolly.common.retrofitJson
import com.zwstudio.lolly.models.misc.MSelectItem
import com.zwstudio.lolly.models.misc.MTextbook
import com.zwstudio.lolly.restapi.misc.RestTextbook
import io.reactivex.rxjava3.core.Single

class TextbookService {
    private val api = retrofitJson.create(RestTextbook::class.java)

    fun getDataByLang(langid: Int): Single<List<MTextbook>> {
        fun f(unitsString: String): List<String> {
            var m = Regex("""units,(\d+)""").find(unitsString)
            if (m != null) {
                val units = m.groupValues[1].toInt()
                return (1..units).map { it.toString() }
            }
            m = Regex("""pages,(\d+),(\d+)""").find(unitsString)
            if (m != null) {
                val n1 = m.groupValues[1].toInt()
                val n2 = m.groupValues[2].toInt()
                val units = (n1 + n2 - 1) / n2
                return (1..units).map { "${it * n2 - n2 + 1}~${it * n2}" }
            }
            m = Regex("custom,(.+)").find(unitsString)
            if (m != null)
                return m.groupValues[1].split(",")
            return listOf()
        }
        return api.getDataByLang("langid,eq,$langid")
            .map {
                val lst = it.records
                for (o in lst) {
                    o.lstUnits = f(o.units).mapIndexed { index, s -> MSelectItem(index + 1, s) }
                    o.lstParts = o.parts.split(",").mapIndexed { index, s -> MSelectItem(index + 1, s) }
                }
                lst
            }
    }

}
