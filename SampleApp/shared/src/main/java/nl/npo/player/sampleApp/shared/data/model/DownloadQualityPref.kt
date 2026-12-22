package nl.npo.player.sampleApp.shared.data.model

import nl.npo.player.library.presentation.model.NPOOfflineContentConfig
import nl.npo.player.library.presentation.model.OfflineContentQuality
import nl.npo.player.sampleApp.shared.presentation.settings.model.SettingsPickerOption

enum class DownloadQualityPref(
    override val key: String,
) : SettingsPickerOption {
    HIGHEST("0"),
    LOWEST("1"),
    MAX_720P("2"),
    ;

    fun toDomain() =
        when (this) {
            HIGHEST -> NPOOfflineContentConfig(OfflineContentQuality.HIGHEST)
            LOWEST -> NPOOfflineContentConfig(OfflineContentQuality.LOWEST)
            MAX_720P -> NPOOfflineContentConfig(OfflineContentQuality.HIGHEST, maxVideoHeight = 720)
        }

    companion object {
        fun String.keyToPrefs(): DownloadQualityPref =
            when (this) {
                HIGHEST.key -> HIGHEST
                LOWEST.key -> LOWEST
                MAX_720P.key -> MAX_720P
                else -> HIGHEST
            }
    }
}
