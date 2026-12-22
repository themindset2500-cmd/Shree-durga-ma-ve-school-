package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.SchoolTab
import com.example.ui.components.EditProfileSheet
import com.example.ui.components.GalleryPreviewDialog
import com.example.ui.components.SchoolCrestBadge
import com.example.ui.screens.AcademicsScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.util.SchoolActions
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolApp(
    viewModel: SchoolViewModel = viewModel()
) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun showFeedback(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    // Back gesture returns secondary tabs to Home gracefully
    BackHandler(enabled = uiState.selectedTab != SchoolTab.HOME && !uiState.isEditorOpen && uiState.selectedGalleryItem == null) {
        viewModel.selectTab(SchoolTab.HOME)
    }

    val handleCall: () -> Unit = {
        if (profile.phone.isBlank()) {
            showFeedback("Add the school phone number in Edit Profile first.")
            viewModel.openEditor()
        } else if (!SchoolActions.dialPhone(context, profile.phone)) {
            showFeedback("No dialer app available on this device.")
        }
    }

    val handleEmail: () -> Unit = {
        if (profile.email.isBlank()) {
            showFeedback("Add the school email address in Edit Profile first.")
            viewModel.openEditor()
        } else if (!SchoolActions.sendEmail(
                context = context,
                recipient = profile.email,
                subject = "Inquiry — ${profile.schoolName}",
                body = ""
            )
        ) {
            showFeedback("No email app available on this device.")
        }
    }

    val handleDirections: () -> Unit = {
        if (profile.address.isBlank()) {
            showFeedback("Add the campus address in Edit Profile first.")
            viewModel.openEditor()
        } else if (!SchoolActions.openMapsForAddress(context, profile.address, profile.schoolName)) {
            showFeedback("No maps app available to open directions.")
        }
    }

    val handleFacebook: () -> Unit = {
        if (!SchoolActions.openExternalUrl(context, profile.facebookUrl)) {
            showFeedback("Could not open the Facebook link.")
        }
    }

    val handleShareProfile: () -> Unit = {
        SchoolActions.shareText(
            context = context,
            title = profile.schoolName,
            text = SchoolActions.buildShareProfileText(profile)
        )
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useNavigationRail = maxWidth >= 600.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (useNavigationRail) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.statusBars),
                    header = {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(top = 12.dp, bottom = 16.dp)
                        ) {
                            SchoolCrestBadge(size = 44.dp)
                        }
                    }
                ) {
                    SchoolTab.entries.forEach { tab ->
                        val selected = uiState.selectedTab == tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(tab) },
                            icon = {
                                Icon(
                                    imageVector = tab.iconFor(selected),
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(tab.label) },
                            colors = NavigationRailItemDefaults.colors(
                                indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("nav_rail_${tab.route}")
                        )
                    }
                }
            }

            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = MaterialTheme.colorScheme.background,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    CenterAlignedTopAppBar(
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background,
                            titleContentColor = MaterialTheme.colorScheme.onBackground
                        ),
                        title = {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = if (uiState.selectedTab == SchoolTab.HOME) {
                                        profile.schoolName
                                    } else {
                                        uiState.selectedTab.label
                                    },
                                    style = MaterialTheme.typography.titleLarge,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = profile.schoolCode,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = { viewModel.openEditor() },
                                modifier = Modifier.testTag("topbar_edit_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Edit,
                                    contentDescription = stringResource(id = R.string.cd_edit_profile),
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = handleShareProfile,
                                modifier = Modifier.testTag("topbar_share_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Share,
                                    contentDescription = stringResource(id = R.string.cd_share_school),
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    )
                },
                bottomBar = {
                    if (!useNavigationRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 2.dp
                        ) {
                            SchoolTab.entries.forEach { tab ->
                                val selected = uiState.selectedTab == tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(tab) },
                                    icon = {
                                        Icon(
                                            imageVector = tab.iconFor(selected),
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label) },
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("nav_bar_${tab.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Crossfade(
                        targetState = uiState.selectedTab,
                        label = "tab_crossfade",
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = 760.dp)
                    ) { tab ->
                        when (tab) {
                            SchoolTab.HOME -> HomeScreen(
                                profile = profile,
                                onNavigate = viewModel::selectTab,
                                onOpenEditor = viewModel::openEditor,
                                onCallClick = handleCall,
                                onEmailClick = handleEmail,
                                onDirectionsClick = handleDirections,
                                onFacebookClick = handleFacebook,
                                onGalleryItemClick = viewModel::openGalleryItem
                            )

                            SchoolTab.PROFILE -> ProfileScreen(
                                profile = profile,
                                onOpenEditor = viewModel::openEditor
                            )

                            SchoolTab.ACADEMICS -> AcademicsScreen(
                                selectedProgramId = uiState.selectedProgramId,
                                onSelectProgram = viewModel::selectProgram,
                                onGalleryItemClick = viewModel::openGalleryItem
                            )

                            SchoolTab.CONTACT -> ContactScreen(
                                profile = profile,
                                inquiryForm = uiState.inquiryForm,
                                expandedFaqIndex = uiState.expandedFaqIndex,
                                onOpenEditor = viewModel::openEditor,
                                onCallClick = handleCall,
                                onEmailClick = handleEmail,
                                onDirectionsClick = handleDirections,
                                onFacebookClick = handleFacebook,
                                onCopyFacebookClick = {
                                    if (SchoolActions.copyToClipboard(context, "Facebook Page", profile.facebookUrl)) {
                                        showFeedback("Facebook page link copied.")
                                    }
                                },
                                onParentNameChange = viewModel::updateParentName,
                                onContactInfoChange = viewModel::updateContactInfo,
                                onInquiryTypeChange = viewModel::updateInquiryType,
                                onGradeLevelChange = viewModel::updateGradeLevel,
                                onMessageChange = viewModel::updateMessage,
                                onSendInquiryEmail = {
                                    if (viewModel.validateInquiryForm()) {
                                        val body = uiState.inquiryForm.buildFormattedSummary(profile)
                                        val ok = SchoolActions.sendEmail(
                                            context = context,
                                            recipient = profile.email,
                                            subject = "${uiState.inquiryForm.inquiryType} Inquiry — ${profile.schoolName}",
                                            body = body
                                        )
                                        if (ok) {
                                            showFeedback("Opening email app with your inquiry.")
                                        } else {
                                            showFeedback("No email app found. Try Copy or Share.")
                                        }
                                    }
                                },
                                onShareInquiry = {
                                    if (viewModel.validateInquiryForm()) {
                                        val body = uiState.inquiryForm.buildFormattedSummary(profile)
                                        SchoolActions.shareText(
                                            context = context,
                                            title = "Inquiry for ${profile.schoolName}",
                                            text = body
                                        )
                                    }
                                },
                                onCopyInquiry = {
                                    if (viewModel.validateInquiryForm()) {
                                        val body = uiState.inquiryForm.buildFormattedSummary(profile)
                                        if (SchoolActions.copyToClipboard(context, "School Inquiry", body)) {
                                            showFeedback("Inquiry copied — paste it into Facebook Messenger or SMS.")
                                        }
                                    }
                                },
                                onClearInquiry = {
                                    viewModel.clearInquiryForm()
                                    showFeedback("Inquiry form cleared.")
                                },
                                onToggleFaq = viewModel::toggleFaq
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.isEditorOpen) {
        EditProfileSheet(
            currentProfile = profile,
            onDismiss = viewModel::closeEditor,
            onSave = { updated ->
                viewModel.saveProfile(updated) {
                    showFeedback("School profile saved on this device.")
                }
            },
            onReset = {
                viewModel.resetProfile {
                    showFeedback("Profile reset to defaults.")
                }
            }
        )
    }

    uiState.selectedGalleryItem?.let { item ->
        GalleryPreviewDialog(
            item = item,
            onDismiss = viewModel::closeGalleryItem
        )
    }
}

private fun SchoolTab.iconFor(selected: Boolean): ImageVector = when (this) {
    SchoolTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
    SchoolTab.PROFILE -> if (selected) Icons.Filled.School else Icons.Outlined.School
    SchoolTab.ACADEMICS -> if (selected) Icons.Filled.MenuBook else Icons.Outlined.MenuBook
    SchoolTab.CONTACT -> if (selected) Icons.Filled.Call else Icons.Outlined.Call
}
