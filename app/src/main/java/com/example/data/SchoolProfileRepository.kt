package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

class SchoolProfileRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _profile = MutableStateFlow(loadProfileFromPrefs())
    val profile: StateFlow<SchoolProfile> = _profile.asStateFlow()

    private fun loadProfileFromPrefs(): SchoolProfile {
        val defaults = SchoolProfile()
        return SchoolProfile(
            schoolCode = prefs.getString(KEY_CODE, defaults.schoolCode).orEmpty().ifBlank { defaults.schoolCode },
            schoolName = prefs.getString(KEY_NAME, defaults.schoolName).orEmpty().ifBlank { defaults.schoolName },
            tagline = prefs.getString(KEY_TAGLINE, defaults.tagline).orEmpty().ifBlank { defaults.tagline },
            establishedYear = prefs.getString(KEY_EST_YEAR, defaults.establishedYear).orEmpty(),
            affiliationBoard = prefs.getString(KEY_BOARD, defaults.affiliationBoard).orEmpty(),
            mediumOfInstruction = prefs.getString(KEY_MEDIUM, defaults.mediumOfInstruction).orEmpty(),
            principalName = prefs.getString(KEY_PRINCIPAL, defaults.principalName).orEmpty(),
            phone = prefs.getString(KEY_PHONE, defaults.phone).orEmpty(),
            email = prefs.getString(KEY_EMAIL, defaults.email).orEmpty(),
            address = prefs.getString(KEY_ADDRESS, defaults.address).orEmpty(),
            officeHours = prefs.getString(KEY_HOURS, defaults.officeHours).orEmpty().ifBlank { defaults.officeHours },
            facebookUrl = prefs.getString(KEY_FB_URL, defaults.facebookUrl).orEmpty().ifBlank { defaults.facebookUrl },
            facebookHandle = prefs.getString(KEY_FB_HANDLE, defaults.facebookHandle).orEmpty().ifBlank { defaults.facebookHandle },
            aboutText = prefs.getString(KEY_ABOUT, defaults.aboutText).orEmpty().ifBlank { defaults.aboutText },
            missionText = prefs.getString(KEY_MISSION, defaults.missionText).orEmpty().ifBlank { defaults.missionText },
            visionText = prefs.getString(KEY_VISION, defaults.visionText).orEmpty().ifBlank { defaults.visionText }
        )
    }

    suspend fun saveProfile(updated: SchoolProfile) = withContext(Dispatchers.IO) {
        val cleaned = updated.copy(
            schoolCode = updated.schoolCode.trim().ifBlank { "DSASS 1335" },
            schoolName = updated.schoolName.trim().ifBlank { "DSASS 1335" },
            tagline = updated.tagline.trim(),
            establishedYear = updated.establishedYear.trim(),
            affiliationBoard = updated.affiliationBoard.trim(),
            mediumOfInstruction = updated.mediumOfInstruction.trim(),
            principalName = updated.principalName.trim(),
            phone = updated.phone.trim(),
            email = updated.email.trim(),
            address = updated.address.trim(),
            officeHours = updated.officeHours.trim(),
            facebookUrl = sanitizeUrl(updated.facebookUrl.trim()),
            facebookHandle = deriveFacebookHandle(sanitizeUrl(updated.facebookUrl.trim())),
            aboutText = updated.aboutText.trim(),
            missionText = updated.missionText.trim(),
            visionText = updated.visionText.trim()
        )
        prefs.edit()
            .putString(KEY_CODE, cleaned.schoolCode)
            .putString(KEY_NAME, cleaned.schoolName)
            .putString(KEY_TAGLINE, cleaned.tagline)
            .putString(KEY_EST_YEAR, cleaned.establishedYear)
            .putString(KEY_BOARD, cleaned.affiliationBoard)
            .putString(KEY_MEDIUM, cleaned.mediumOfInstruction)
            .putString(KEY_PRINCIPAL, cleaned.principalName)
            .putString(KEY_PHONE, cleaned.phone)
            .putString(KEY_EMAIL, cleaned.email)
            .putString(KEY_ADDRESS, cleaned.address)
            .putString(KEY_HOURS, cleaned.officeHours)
            .putString(KEY_FB_URL, cleaned.facebookUrl)
            .putString(KEY_FB_HANDLE, cleaned.facebookHandle)
            .putString(KEY_ABOUT, cleaned.aboutText)
            .putString(KEY_MISSION, cleaned.missionText)
            .putString(KEY_VISION, cleaned.visionText)
            .apply()
        _profile.value = cleaned
    }

    suspend fun resetToDefaults() = withContext(Dispatchers.IO) {
        prefs.edit().clear().apply()
        _profile.value = SchoolProfile()
    }

    private fun sanitizeUrl(raw: String): String {
        if (raw.isBlank()) return SchoolProfile.OFFICIAL_FACEBOOK_URL
        return when {
            raw.startsWith("https://", ignoreCase = true) || raw.startsWith("http://", ignoreCase = true) -> raw
            else -> "https://$raw"
        }
    }

    private fun deriveFacebookHandle(url: String): String {
        val noQuery = url.substringBefore("?")
        return noQuery
            .removePrefix("https://")
            .removePrefix("http://")
            .removePrefix("www.")
            .trimEnd('/')
            .ifBlank { "facebook.com/DSASS1335" }
    }

    companion object {
        private const val PREFS_NAME = "dsass_school_profile_prefs"
        private const val KEY_CODE = "school_code"
        private const val KEY_NAME = "school_name"
        private const val KEY_TAGLINE = "tagline"
        private const val KEY_EST_YEAR = "established_year"
        private const val KEY_BOARD = "affiliation_board"
        private const val KEY_MEDIUM = "medium_of_instruction"
        private const val KEY_PRINCIPAL = "principal_name"
        private const val KEY_PHONE = "phone"
        private const val KEY_EMAIL = "email"
        private const val KEY_ADDRESS = "address"
        private const val KEY_HOURS = "office_hours"
        private const val KEY_FB_URL = "facebook_url"
        private const val KEY_FB_HANDLE = "facebook_handle"
        private const val KEY_ABOUT = "about_text"
        private const val KEY_MISSION = "mission_text"
        private const val KEY_VISION = "vision_text"
    }
}
