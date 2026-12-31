package com.zwstudio.lolly.viewmodels.misc

import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zwstudio.lolly.common.applyIO
import com.zwstudio.lolly.common.tts
import com.zwstudio.lolly.models.misc.MAutoCorrect
import com.zwstudio.lolly.models.misc.MDictionary
import com.zwstudio.lolly.models.misc.MLanguage
import com.zwstudio.lolly.models.misc.MOnlineTextbook
import com.zwstudio.lolly.models.misc.MSelectItem
import com.zwstudio.lolly.models.misc.MTextbook
import com.zwstudio.lolly.models.misc.MUSMapping
import com.zwstudio.lolly.models.misc.MUserSetting
import com.zwstudio.lolly.models.misc.MUserSettingInfo
import com.zwstudio.lolly.models.misc.MVoice
import com.zwstudio.lolly.models.misc.ReviewMode
import com.zwstudio.lolly.models.misc.autoCorrect
import com.zwstudio.lolly.models.misc.extractTextFrom
import com.zwstudio.lolly.services.blogs.UnitBlogPostService
import com.zwstudio.lolly.services.misc.AutoCorrectService
import com.zwstudio.lolly.services.misc.DictionaryService
import com.zwstudio.lolly.services.misc.HtmlService
import com.zwstudio.lolly.services.misc.LanguageService
import com.zwstudio.lolly.services.misc.TextbookService
import com.zwstudio.lolly.services.misc.USMappingService
import com.zwstudio.lolly.services.misc.UserSettingService
import com.zwstudio.lolly.services.misc.VoiceService
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.disposables.Disposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.util.Locale
import java.util.concurrent.TimeUnit

enum class UnitPartToType {
    Unit, Part, To
}

class SettingsViewModel : ViewModel(), KoinComponent {

    var lstUSMappings = listOf<MUSMapping>()
    var lstUserSettings = listOf<MUserSetting>()
    private fun getUSValue(info: MUserSettingInfo): String? {
        val o = lstUserSettings.find { it.id == info.usersettingid }!!
        return when (info.valueid) {
            1 -> o.value1
            2 -> o.value2
            3 -> o.value3
            4 -> o.value4
            else -> null
        }
    }
    private fun setUSValue(info: MUserSettingInfo, value: String) {
        val o = lstUserSettings.find { it.id == info.usersettingid }!!
        when (info.valueid) {
            1 -> o.value1 = value
            2 -> o.value2 = value
            3 -> o.value3 = value
            4 -> o.value4 = value
            else -> {}
        }
    }
    private var info_uslang = MUserSettingInfo()
    var uslang: Int
        get() = getUSValue(info_uslang)!!.toInt()
        set(value) = setUSValue(info_uslang, value.toString())
    private var info_ustextbook = MUserSettingInfo()
    var ustextbook: Int
        get() = getUSValue(info_ustextbook)!!.toInt()
        set(value) = setUSValue(info_ustextbook, value.toString())
    private var info_usdictreference = MUserSettingInfo()
    var usdictreference: String
        get() = getUSValue(info_usdictreference)!!
        set(value) = setUSValue(info_usdictreference, value)
    private var info_usdictnote = MUserSettingInfo()
    var usdictnote: Int
        get() = (getUSValue(info_usdictnote) ?: "0").toInt()
        set(value) = setUSValue(info_usdictnote, value.toString())
    private var info_usdicttranslation = MUserSettingInfo()
    var usdicttranslation: Int
        get() = (getUSValue(info_usdicttranslation) ?: "0").toInt()
        set(value) = setUSValue(info_usdicttranslation, value.toString())
    private var info_usvoice = MUserSettingInfo()
    var usvoice: Int
        get() = (getUSValue(info_usvoice) ?: "0").toInt()
        set(value) = setUSValue(info_usvoice, value.toString())
    private var info_usunitfrom = MUserSettingInfo()
    var usunitfrom: Int
        get() = getUSValue(info_usunitfrom)!!.toInt()
        set(value) = setUSValue(info_usunitfrom, value.toString())
    private var info_uspartfrom = MUserSettingInfo()
    var uspartfrom: Int
        get() = getUSValue(info_uspartfrom)!!.toInt()
        set(value) = setUSValue(info_uspartfrom, value.toString())
    private var info_usunitto = MUserSettingInfo()
    var usunitto: Int
        get() = getUSValue(info_usunitto)!!.toInt()
        set(value) = setUSValue(info_usunitto, value.toString())
    private var info_uspartto = MUserSettingInfo()
    var uspartto: Int
        get() = getUSValue(info_uspartto)!!.toInt()
        set(value) = setUSValue(info_uspartto, value.toString())
    val usunitpartfrom: Int
        get() = usunitfrom * 10 + uspartfrom
    val usunitpartto: Int
        get() = usunitto * 10 + uspartto
    val isSingleUnitPart: Boolean
        get() = usunitpartfrom == usunitpartto
    val isSingleUnit: Boolean
        get() = usunitfrom == usunitto && uspartfrom == 1 && uspartto == partCount
    val isInvalidUnitPart: Boolean
        get() = usunitpartfrom > usunitpartto

    var lstLanguages_ = MutableStateFlow(listOf<MLanguage>())
    var lstLanguages get() = lstLanguages_.value; set(v) { lstLanguages_.value = v }
    val selectedLangIndex_ = MutableStateFlow(-1)
    var selectedLangIndex get() = selectedLangIndex_.value; set(v) { selectedLangIndex_.value = v }
    val selectedLang get() = lstLanguages.getOrNull(selectedLangIndex) ?: MLanguage()

    var lstVoices_ = MutableStateFlow(listOf<MVoice>())
    var lstVoices get() = lstVoices_.value; set(v) { lstVoices_.value = v }
    val selectedVoiceIndex_ = MutableStateFlow(-1)
    var selectedVoiceIndex get() = selectedVoiceIndex_.value; set(v) { selectedVoiceIndex_.value = v }
    val selectedVoice get() = lstVoices.getOrNull(selectedVoiceIndex) ?: MVoice()

    var lstTextbooks_ = MutableStateFlow(listOf<MTextbook>())
    var lstTextbooks get() = lstTextbooks_.value; set(v) { lstTextbooks_.value = v }
    val selectedTextbookIndex_ = MutableStateFlow(-1)
    var selectedTextbookIndex get() = selectedTextbookIndex_.value; set(v) { selectedTextbookIndex_.value = v }
    val selectedTextbook get() = lstTextbooks.getOrNull(selectedTextbookIndex) ?: MTextbook()
    val lstTextbookFilters_ = MutableStateFlow(listOf<MSelectItem>())
    var lstTextbookFilters get() = lstTextbookFilters_.value; set(v) { lstTextbookFilters_.value = v }

    var lstOnlineTextbooks_ = MutableStateFlow(listOf<MOnlineTextbook>())
    var lstOnlineTextbooks get() = lstOnlineTextbooks_.value; set(v) { lstOnlineTextbooks_.value = v }
    val selectedOnlineTextbookIndex_ = MutableStateFlow(-1)
    var selectedOnlineTextbookIndex get() = selectedOnlineTextbookIndex_.value; set(v) { selectedOnlineTextbookIndex_.value = v }
    val selectedOnlineTextbook get() = lstOnlineTextbooks.getOrElse(selectedOnlineTextbookIndex) { MOnlineTextbook() }
    val lstOnlineTextbookFilters_ = MutableStateFlow(listOf<MSelectItem>())
    var lstOnlineTextbookFilters get() = lstOnlineTextbookFilters_.value; set(v) { lstOnlineTextbookFilters_.value = v }

    var lstDictsReference_ = MutableStateFlow(listOf<MDictionary>())
    var lstDictsReference get() = lstDictsReference_.value; set(v) { lstDictsReference_.value = v }
    val selectedDictReferenceIndex_ = MutableStateFlow(-1)
    var selectedDictReferenceIndex get() = selectedDictReferenceIndex_.value; set(v) { selectedDictReferenceIndex_.value = v }
    val selectedDictReference get() = lstDictsReference.getOrNull(selectedDictReferenceIndex) ?: MDictionary()

    var lstDictsNote_ = MutableStateFlow(listOf<MDictionary>())
    var lstDictsNote get() = lstDictsNote_.value; set(v) { lstDictsNote_.value = v }
    val selectedDictNoteIndex_ = MutableStateFlow(-1)
    var selectedDictNoteIndex get() = selectedDictNoteIndex_.value; set(v) { selectedDictNoteIndex_.value = v }
    val selectedDictNote get() = lstDictsNote.getOrNull(selectedDictNoteIndex) ?: MDictionary()

    var lstDictsTranslation_ = MutableStateFlow(listOf<MDictionary>())
    var lstDictsTranslation get() = lstDictsTranslation_.value; set(v) { lstDictsTranslation_.value = v }
    val selectedDictTranslationIndex_ = MutableStateFlow(-1)
    var selectedDictTranslationIndex get() = selectedDictTranslationIndex_.value; set(v) { selectedDictTranslationIndex_.value = v }
    val selectedDictTranslation get() = lstDictsTranslation.getOrNull(selectedDictTranslationIndex) ?: MDictionary()

    var lstUnits_ = MutableStateFlow(listOf<MSelectItem>())
    var lstUnits get() = lstUnits_.value; set(v) { lstUnits_.value = v }
    val unitCount: Int
        get() = lstUnits.size
    var lstParts_ = MutableStateFlow(listOf<MSelectItem>())
    var lstParts get() = lstParts_.value; set(v) { lstParts_.value = v }
    val partCount: Int
        get() = lstParts.size
    val isSinglePart: Boolean
        get() = partCount == 1

    var lstAutoCorrect = listOf<MAutoCorrect>()

    val selectedUnitFromIndex_ = MutableStateFlow(-1)
    var selectedUnitFromIndex get() = selectedUnitFromIndex_.value; set(v) { selectedUnitFromIndex_.value = v }
    val selectedPartFromIndex_ = MutableStateFlow(-1)
    var selectedPartFromIndex get() = selectedPartFromIndex_.value; set(v) { selectedPartFromIndex_.value = v }
    val selectedUnitToIndex_ = MutableStateFlow(-1)
    var selectedUnitToIndex get() = selectedUnitToIndex_.value; set(v) { selectedUnitToIndex_.value = v }
    val selectedUnitTo get() = if (lstUnits.indices.contains(selectedUnitToIndex)) lstUnits[selectedUnitToIndex].value else 0
    val selectedPartToIndex_ = MutableStateFlow(-1)
    var selectedPartToIndex get() = selectedPartToIndex_.value; set(v) { selectedPartToIndex_.value = v }
    val toTypeIndex_ = MutableStateFlow(UnitPartToType.To.ordinal)
    var toType get() = UnitPartToType.values()[toTypeIndex_.value]; set(v) { toTypeIndex_.value = v.ordinal }

    companion object {
        val lstToTypes = UnitPartToType.values().map { v -> MSelectItem(v.ordinal, v.toString()) }
        val lstScopeWordFilters = listOf("Word", "Note").mapIndexed { index, s -> MSelectItem(index, s) }
        val lstScopePhraseFilters = listOf("Phrase", "Translation").mapIndexed { index, s -> MSelectItem(index, s) }
        val lstScopePatternFilters = listOf("Pattern", "Tags").mapIndexed { index, s -> MSelectItem(index, s) }
        val lstReviewModes = ReviewMode.values().mapIndexed { index, s -> MSelectItem(index, s.toString()) }
        const val zeroNote = "O"
    }

    private val languageService by inject<LanguageService>()
    private val usMappingService by inject<USMappingService>()
    private val userSettingService by inject<UserSettingService>()
    private val dictionaryService by inject<DictionaryService>()
    private val textbookService by inject<TextbookService>()
    private val autoCorrectService by inject<AutoCorrectService>()
    private val voiceService by inject<VoiceService>()
    private val htmlService by inject<HtmlService>()
    private val unitBlogPostService by inject<UnitBlogPostService>()
    private val compositeDisposable = CompositeDisposable()

    private fun getUSInfo(name: String): MUserSettingInfo {
        val o = lstUSMappings.find { it.name == name }!!
        val entityid = when {
            o.entityid != -1 -> o.entityid
            o.level == 1 -> selectedLang.id
            o.level == 2 -> selectedTextbook.id
            else -> 0
        }
        val o2 = lstUserSettings.find { it.kind == o.kind && it.entityid == entityid }!!
        return MUserSettingInfo(o2.id, o.valueid)
    }

    var initialized = MutableStateFlow(false)

    val unitToEnabled = MutableStateFlow(false)
    val partToEnabled = MutableStateFlow(false)
    val previousEnabled = MutableStateFlow(false)
    val nextEnabled = MutableStateFlow(false)
    val partFromEnabled = MutableStateFlow(false)

    init {
        fun MutableStateFlow<Int>.onChange(action: (Int) -> Unit) =
            this.filter { it != -1 }.onEach(action).launchIn(viewModelScope)

        selectedLangIndex_.onChange {
            val newVal = selectedLang.id
            val dirty = uslang != newVal
            uslang = newVal
            selectedDictReferenceIndex = -1
            selectedDictNoteIndex = -1
            selectedDictTranslationIndex = -1
            selectedTextbookIndex = -1
            selectedVoiceIndex = -1
            toType = UnitPartToType.To
            info_ustextbook = getUSInfo(MUSMapping.name_ustextbook)
            info_usdictreference = getUSInfo(MUSMapping.name_usdictreference)
            info_usdictnote = getUSInfo(MUSMapping.name_usdictnote)
            info_usdicttranslation = getUSInfo(MUSMapping.name_usdicttranslation)
            info_usvoice = getUSInfo(MUSMapping.name_usvoice)
            compositeDisposable.add(Single.zip(dictionaryService.getDictsReferenceByLang(uslang),
                dictionaryService.getDictsNoteByLang(uslang),
                dictionaryService.getDictsTranslationByLang(uslang),
                textbookService.getDataByLang(uslang),
                autoCorrectService.getDataByLang(uslang),
                voiceService.getDataByLang(uslang),
                if (dirty) userSettingService.update(info_uslang, uslang).toSingle { 0 } else Single.just(0)) { lst1, lst2, lst3, lst4, lst5, lst6, _ ->
                selectedDictReferenceIndex = lst1.indexOfFirst { it.dictid.toString() == usdictreference }
                lstDictsReference = lst1
                selectedDictNoteIndex = lst2.indexOfFirst { it.dictid == usdictnote }
                lstDictsNote = lst2
                selectedDictTranslationIndex = lst3.indexOfFirst { it.dictid == usdicttranslation }
                lstDictsTranslation = lst3
                selectedTextbookIndex = lst4.indexOfFirst { it.id == ustextbook }
                lstTextbookFilters = listOf(MSelectItem(0, "All Textbooks")) + lst4.map { MSelectItem(it.id, it.textbookname) }
                lstOnlineTextbookFilters = listOf(MSelectItem(0, "All Textbooks")) + lst4.filter { it.isonline }.map { MSelectItem(it.id, it.textbookname) }
                lstTextbooks = lst4
                lstAutoCorrect = lst5
                selectedVoiceIndex = lst6.indexOfFirst { it.id == usvoice }
                lstVoices = lst6
            }.applyIO().subscribe())
        }

        selectedVoiceIndex_.onChange {
            val newVal = selectedVoice.id
            val dirty = usvoice != newVal
            usvoice = newVal
            val locale = Locale.getAvailableLocales().find {
                "${it.language}_${it.country}" == selectedVoice.voicelang
            }
            if (tts.isLanguageAvailable(locale) < TextToSpeech.LANG_AVAILABLE) return@onChange
            tts.language = locale
            if (dirty)
                compositeDisposable.add(userSettingService.update(info_usvoice, usvoice).applyIO().subscribe())
        }

        selectedDictReferenceIndex_.onChange {
            val newVal = selectedDictReference.dictid.toString()
            val dirty = usdictreference != newVal
            usdictreference = newVal
            if (dirty)
                compositeDisposable.add(userSettingService.update(info_usdictreference, usdictreference).subscribe())
        }

        selectedDictNoteIndex_.onChange {
            val newVal = selectedDictNote.dictid
            val dirty = usdictnote != newVal
            usdictnote = newVal
            if (dirty)
                compositeDisposable.add(userSettingService.update(info_usdictnote, usdictnote).applyIO().subscribe())
        }

        selectedDictTranslationIndex_.onChange {
            val newVal = selectedDictTranslation.dictid
            val dirty = usdicttranslation != newVal
            usdicttranslation = newVal
            if (dirty)
                compositeDisposable.add(userSettingService.update(info_usdicttranslation, usdicttranslation).applyIO().subscribe())
        }

        selectedTextbookIndex_.onChange {
            val newVal = selectedTextbook.id
            val dirty = ustextbook != newVal
            ustextbook = newVal
            selectedUnitFromIndex = -1
            selectedPartFromIndex = -1
            selectedUnitToIndex = -1
            selectedPartToIndex = -1
            info_usunitfrom = getUSInfo(MUSMapping.name_usunitfrom)
            info_uspartfrom = getUSInfo(MUSMapping.name_uspartfrom)
            info_usunitto = getUSInfo(MUSMapping.name_usunitto)
            info_uspartto = getUSInfo(MUSMapping.name_uspartto)
            lstUnits = selectedTextbook.lstUnits
            lstParts = selectedTextbook.lstParts
            selectedUnitFromIndex = lstUnits.indexOfFirst { it.value == usunitfrom }
            selectedPartFromIndex = lstParts.indexOfFirst { it.value == uspartfrom }
            selectedUnitToIndex = lstUnits.indexOfFirst { it.value == usunitto }
            selectedPartToIndex = lstParts.indexOfFirst { it.value == uspartto }
            toType = if (isSingleUnit) UnitPartToType.Unit else if (isSingleUnitPart) UnitPartToType.Part else UnitPartToType.To
            if (dirty)
                compositeDisposable.add(userSettingService.update(info_ustextbook, ustextbook).subscribe())
        }

        selectedUnitFromIndex_.onChange {
            compositeDisposable.add(doUpdateUnitFrom(lstUnits[it].value).andThen {
                if (toType == UnitPartToType.Unit)
                    doUpdateSingleUnit()
                else if (toType == UnitPartToType.Part || isInvalidUnitPart)
                    doUpdateUnitPartTo()
            }.subscribe())
        }

        selectedPartFromIndex_.onChange {
            compositeDisposable.add(doUpdatePartFrom(lstParts[it].value).andThen {
                if (toType == UnitPartToType.Part || isInvalidUnitPart)
                    doUpdateUnitPartTo()
            }.subscribe())
        }

        toTypeIndex_.onEach {
            val b = it == UnitPartToType.To.ordinal
            unitToEnabled.value = b
            partToEnabled.value = b && !isSinglePart
            previousEnabled.value = !b
            nextEnabled.value = !b
            partFromEnabled.value = it != UnitPartToType.Unit.ordinal && !isSinglePart
            compositeDisposable.add((
                if (toType == UnitPartToType.Unit)
                    doUpdateSingleUnit()
                else if (toType == UnitPartToType.Part)
                    doUpdateUnitPartTo()
                else
                    Completable.complete()
            ).subscribe())
        }.launchIn(viewModelScope)

        selectedUnitToIndex_.onChange {
            compositeDisposable.add(doUpdateUnitTo(lstUnits[it].value).andThen {
                if (isInvalidUnitPart)
                    doUpdateUnitPartFrom()
            }.subscribe())
        }

        selectedPartToIndex_.onChange {
            compositeDisposable.add(doUpdatePartTo(lstParts[it].value).andThen {
                if (isInvalidUnitPart)
                    doUpdateUnitPartFrom()
            }.subscribe())
        }
    }

    fun getData(): Completable {
        return Single.zip(languageService.getData(),
            usMappingService.getData(),
            userSettingService.getData()) { lst1, lst2, lst3 ->
            lstUSMappings = lst2
            lstUserSettings = lst3
            info_uslang = getUSInfo(MUSMapping.name_uslang)
            selectedLangIndex = lst1.indexOfFirst { it.id == uslang }
            lstLanguages = lst1
        }.applyIO().flatMapCompletable { Completable.complete() }
    }

    fun autoCorrectInput(text: String): String =
        autoCorrect(text, lstAutoCorrect, { it.input }, { it.extended })

    fun toggleUnitPart(part: Int): Completable =
        if (toType == UnitPartToType.Unit) {
            toType = UnitPartToType.Part
            Completable.mergeArray(doUpdatePartFrom(part), doUpdateUnitPartTo())
        } else if (toType == UnitPartToType.Part) {
            toType = UnitPartToType.Unit
            doUpdateSingleUnit()
        } else
            Completable.complete()

    fun previousUnitPart(): Completable =
        if (toType == UnitPartToType.Unit)
            if (usunitfrom > 1)
                Completable.mergeArray(doUpdateUnitFrom(usunitfrom - 1), doUpdateUnitTo(usunitfrom))
            else
                Completable.complete()
        else if (uspartfrom > 1)
            Completable.mergeArray(doUpdatePartFrom(uspartfrom - 1), doUpdateUnitPartTo())
        else if (usunitfrom > 1)
            Completable.mergeArray(doUpdateUnitFrom(usunitfrom - 1), doUpdatePartFrom(partCount), doUpdateUnitPartTo())
        else
            Completable.complete()

    fun nextUnitPart(): Completable =
        if (toType == UnitPartToType.Unit)
            if (usunitfrom < unitCount)
                Completable.mergeArray(doUpdateUnitFrom(usunitfrom + 1), doUpdateUnitTo(usunitfrom))
            else
                Completable.complete()
        else if (uspartfrom < partCount)
            Completable.mergeArray(doUpdatePartFrom(uspartfrom + 1), doUpdateUnitPartTo())
        else if (usunitfrom < unitCount)
            Completable.mergeArray(doUpdateUnitFrom(usunitfrom + 1), doUpdatePartFrom(1), doUpdateUnitPartTo())
        else
            Completable.complete()

    private fun doUpdateUnitPartFrom(): Completable =
        Completable.mergeArray(doUpdateUnitFrom(usunitto), doUpdatePartFrom(uspartto))

    private fun doUpdateUnitPartTo(): Completable =
        Completable.mergeArray(doUpdateUnitTo(usunitfrom), doUpdatePartTo(uspartfrom))

    private fun doUpdateSingleUnit(): Completable =
        Completable.mergeArray(doUpdateUnitTo(usunitfrom), doUpdatePartFrom(1), doUpdatePartTo(partCount))

    private fun doUpdateUnitFrom(v: Int): Completable {
        val dirty = usunitfrom != v
        usunitfrom = v
        return (if (dirty) userSettingService.update(info_usunitfrom, usunitfrom) else Completable.complete())
            .applyIO().doAfterTerminate {
                selectedUnitFromIndex = lstUnits.indexOfFirst { it.value == usunitfrom }
            }
    }

    private fun doUpdatePartFrom(v: Int): Completable {
        val dirty = uspartfrom != v
        uspartfrom = v
        return (if (dirty) userSettingService.update(info_uspartfrom, uspartfrom) else Completable.complete())
            .applyIO().doAfterTerminate {
                selectedPartFromIndex = lstParts.indexOfFirst { it.value == uspartfrom }
            }
    }

    private fun doUpdateUnitTo(v: Int): Completable {
        val dirty = usunitto != v
        usunitto = v
        return (if (dirty) userSettingService.update(info_usunitto, usunitto) else Completable.complete())
            .applyIO().doAfterTerminate {
                selectedUnitToIndex = lstUnits.indexOfFirst { it.value == usunitto }
            }
    }

    private fun doUpdatePartTo(v: Int): Completable {
        val dirty = uspartto != v
        uspartto = v
        return (if (dirty) userSettingService.update(info_uspartto, uspartto) else Completable.complete())
            .applyIO().doAfterTerminate {
                selectedPartToIndex = lstParts.indexOfFirst { it.value == uspartto }
            }
    }

    fun getHtml(url: String): Single<String> =
        htmlService.getHtml(url)

    fun getNote(word: String): Single<String> {
        val dictNote = selectedDictNote
        val url = dictNote.urlString(word, lstAutoCorrect)
        return getHtml(url).map {
            Log.d("API Result", it)
            extractTextFrom(it, dictNote.transform, "") { text, _ -> text }
        }
    }

    fun getNotes(
        wordCount: Int,
        isNoteEmpty: (Int) -> Boolean,
        getOne: (Int) -> Unit,
        allComplete: () -> Unit
    ) {
        val dictNote = selectedDictNote
        var i = 0
        var subscription: Disposable? = null
        subscription = Observable.interval(dictNote.wait.toLong(), TimeUnit.MILLISECONDS, Schedulers.io()).subscribe {
            while (i < wordCount && !isNoteEmpty(i))
                i++
            if (i > wordCount) {
                allComplete()
                subscription?.dispose()
            } else {
                if (i < wordCount)
                    getOne(i)
                i++
            }
        }
        compositeDisposable.add(subscription)
    }

    fun clearNotes(
        wordCount: Int,
        isNoteEmpty: (Int) -> Boolean,
        getOne: (Int) -> Unit,
        allComplete: () -> Unit
    ) {
        var i = 0
        while (i < wordCount) {
            while (i < wordCount && !isNoteEmpty(i))
                i++
            if (i < wordCount)
                getOne(i)
            i++
        }
        allComplete()
    }

    fun getBlogContent(unit: Int): Single<String> =
        unitBlogPostService.getDataByTextbook(selectedTextbook.id, unit).map { it.map { it.content }.orElse("") }
    fun getBlogContent(): Single<String> =
        getBlogContent(selectedUnitTo)
    fun saveBlogContent(content: String): Completable =
        unitBlogPostService.update(selectedTextbook.id, selectedUnitTo, content)
}
