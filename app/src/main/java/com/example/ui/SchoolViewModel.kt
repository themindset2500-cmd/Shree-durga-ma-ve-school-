package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CampusGalleryItem
import com.example.data.InquiryFormState
import com.example.data.SchoolContentCatalog
import com.example.data.SchoolProfile
import com.example.data.SchoolProfileRepository
import com.example.data.SchoolTab
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SchoolUiState(
    val selectedTab: SchoolTab = SchoolTab.HOME,
    val selectedProgramId: String = SchoolContentCatalog.programs.first().id,
    val isEditorOpen: Boolean = false,
    val selectedGalleryItem: CampusGalleryItem? = null,
    val expandedFaqIndex: Int? = 0,
    val inquiryForm: InquiryFormState = InquiryFormState()
)

class SchoolViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SchoolProfileRepository(application.applicationContext)

    val profile: StateFlow<SchoolProfile> = repository.profile

    private val _uiState = MutableStateFlow(SchoolUiState())
    val uiState: StateFlow<SchoolUiState> = _uiState.asStateFlow()

    fun selectTab(tab: SchoolTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectProgram(programId: String) {
        _uiState.update { it.copy(selectedProgramId = programId) }
    }

    fun openEditor() {
        _uiState.update { it.copy(isEditorOpen = true) }
    }

    fun closeEditor() {
        _uiState.update { it.copy(isEditorOpen = false) }
    }

    fun openGalleryItem(item: CampusGalleryItem) {
        _uiState.update { it.copy(selectedGalleryItem = item) }
    }

    fun closeGalleryItem() {
        _uiState.update { it.copy(selectedGalleryItem = null) }
    }

    fun toggleFaq(index: Int) {
        _uiState.update { state ->
            state.copy(expandedFaqIndex = if (state.expandedFaqIndex == index) null else index)
        }
    }

    fun saveProfile(updated: SchoolProfile, onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            repository.saveProfile(updated)
            _uiState.update { it.copy(isEditorOpen = false) }
            onComplete()
        }
    }

    fun resetProfile(onComplete: () -> Unit = {}) {
        viewModelScope.launch {
            repository.resetToDefaults()
            _uiState.update { it.copy(isEditorOpen = false) }
            onComplete()
        }
    }

    fun updateParentName(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(parentName = value, nameError = null))
        }
    }

    fun updateContactInfo(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(contactInfo = value, contactError = null))
        }
    }

    fun updateInquiryType(type: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(inquiryType = type))
        }
    }

    fun updateGradeLevel(level: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(gradeLevel = level))
        }
    }

    fun updateMessage(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(message = value, messageError = null))
        }
    }

    fun validateInquiryForm(): Boolean {
        val form = _uiState.value.inquiryForm
        val nameErr = if (form.parentName.trim().length < 2) "Please enter your full name." else null
        val contactErr = if (form.contactInfo.trim().length < 5) "Enter a valid phone number or email." else null
        val msgErr = if (form.message.trim().length < 10) "Please write a short inquiry (min. 10 characters)." else null

        _uiState.update {
            it.copy(
                inquiryForm = form.copy(
                    nameError = nameErr,
                    contactError = contactErr,
                    messageError = msgErr
                )
            )
        }
        return nameErr == null && contactErr == null && msgErr == null
    }

    fun clearInquiryForm() {
        _uiState.update { it.copy(inquiryForm = InquiryFormState()) }
    }
}
