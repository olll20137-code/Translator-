package com.example.screentranslator.translate

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.TranslateRemoteModel
import java.util.Locale

/**
 * Wraps ML Kit's remote-model manager. Each language's translation model is downloaded once
 * (needs INTERNET) and then used fully offline.
 */
object ModelManager {

    private val modelManager = RemoteModelManager.getInstance()

    /** Normalizes a BCP-47 tag to an ML Kit [TranslateLanguage] constant, defaulting to English. */
    fun toTranslateLanguage(tag: String): String =
        TranslateLanguage.fromLanguageTag(tag) ?: TranslateLanguage.ENGLISH

    /** All language tags ML Kit can translate to/from. */
    fun allLanguageTags(): Set<String> = TranslateLanguage.getAllLanguages().toSet()

    /** Ensures the model for [tag] is downloaded. Returns a GMS Task. */
    fun downloadModel(tag: String) = modelManager.download(
        TranslateRemoteModel.Builder(toTranslateLanguage(tag)).build(),
        DownloadConditions.Builder().build()
    )

    /** Models currently on the device. Returns a GMS Task<Set<TranslateRemoteModel>>. */
    fun downloadedModels() = modelManager.getDownloadedModels(TranslateRemoteModel::class.java)

    /** Human-readable language name for a tag, e.g. "es" -> "Spanish". */
    fun displayName(tag: String): String = Locale.forLanguageTag(tag).displayLanguage
}
