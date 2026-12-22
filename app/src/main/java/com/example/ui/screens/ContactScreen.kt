package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.InquiryFormState
import com.example.data.SchoolContentCatalog
import com.example.data.SchoolProfile
import com.example.ui.components.AcademicSectionHeader
import com.example.ui.components.EditorialCard
import com.example.ui.components.EditorialInfoRow
import com.example.ui.components.ProfileSetupNoticeCard
import com.example.ui.theme.FacebookBlue

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ContactScreen(
    profile: SchoolProfile,
    inquiryForm: InquiryFormState,
    expandedFaqIndex: Int?,
    onOpenEditor: () -> Unit,
    onCallClick: () -> Unit,
    onEmailClick: () -> Unit,
    onDirectionsClick: () -> Unit,
    onFacebookClick: () -> Unit,
    onCopyFacebookClick: () -> Unit,
    onParentNameChange: (String) -> Unit,
    onContactInfoChange: (String) -> Unit,
    onInquiryTypeChange: (String) -> Unit,
    onGradeLevelChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSendInquiryEmail: () -> Unit,
    onShareInquiry: () -> Unit,
    onCopyInquiry: () -> Unit,
    onClearInquiry: () -> Unit,
    onToggleFaq: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Official Facebook Connect Highlight
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, FacebookBlue.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(46.dp),
                            shape = CircleShape,
                            color = FacebookBlue.copy(alpha = 0.14f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.Public,
                                    contentDescription = null,
                                    tint = FacebookBlue,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Official Facebook Page",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = profile.facebookHandle,
                                style = MaterialTheme.typography.bodySmall,
                                color = FacebookBlue,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Connect directly with ${profile.schoolName} for official notices, school announcements, event galleries, and Messenger inquiries.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onFacebookClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = FacebookBlue,
                                contentColor = androidx.compose.ui.graphics.Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("contact_open_facebook_button")
                        ) {
                            Text("Open Page")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        OutlinedButton(
                            onClick = onCopyFacebookClick,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("contact_copy_facebook_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Copy")
                        }
                    }
                }
            }
        }

        if (!profile.hasVerifiedContactDetails) {
            item {
                ProfileSetupNoticeCard(onEditClick = onOpenEditor)
            }
        }

        // Direct Contact Directory
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Direct Reach",
                    title = "School Contact Directory",
                    actionLabel = "Edit",
                    onActionClick = onOpenEditor
                )
                EditorialCard {
                    Column {
                        EditorialInfoRow(
                            icon = Icons.Outlined.Call,
                            label = "Phone Number",
                            value = profile.phone,
                            placeholder = "Not added yet — tap to enter phone",
                            onClick = if (profile.phone.isNotBlank()) onCallClick else onOpenEditor,
                            modifier = Modifier.testTag("contact_row_phone")
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.Email,
                            label = "Email Address",
                            value = profile.email,
                            placeholder = "Not added yet — tap to enter email",
                            onClick = if (profile.email.isNotBlank()) onEmailClick else onOpenEditor,
                            modifier = Modifier.testTag("contact_row_email")
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.LocationOn,
                            label = "Campus Address",
                            value = profile.address,
                            placeholder = "Not added yet — tap to enter address",
                            onClick = if (profile.address.isNotBlank()) onDirectionsClick else onOpenEditor,
                            modifier = Modifier.testTag("contact_row_address")
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.AccessTime,
                            label = "Office Hours",
                            value = profile.officeHours,
                            placeholder = "Tap to set visiting hours",
                            onClick = onOpenEditor,
                            modifier = Modifier.testTag("contact_row_hours")
                        )
                    }
                }
            }
        }

        // Interactive Admission & Inquiry Form
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Admissions & Queries",
                    title = "Send an Inquiry"
                )
                EditorialCard {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Fill out your details below. Send directly via Email, share to Facebook Messenger, or copy the formatted message.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        OutlinedTextField(
                            value = inquiryForm.parentName,
                            onValueChange = onParentNameChange,
                            label = { Text("Parent / Student Name") },
                            singleLine = true,
                            isError = inquiryForm.nameError != null,
                            supportingText = inquiryForm.nameError?.let { msg -> { Text(msg) } },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_name_input")
                        )

                        OutlinedTextField(
                            value = inquiryForm.contactInfo,
                            onValueChange = onContactInfoChange,
                            label = { Text("Phone Number or Email") },
                            singleLine = true,
                            isError = inquiryForm.contactError != null,
                            supportingText = inquiryForm.contactError?.let { msg -> { Text(msg) } },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_contact_input")
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Inquiry Topic",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SchoolContentCatalog.inquiryTypes.forEach { type ->
                                    FilterChip(
                                        selected = inquiryForm.inquiryType == type,
                                        onClick = { onInquiryTypeChange(type) },
                                        label = { Text(type) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("inquiry_type_${type.lowercase().replace(" ", "_")}")
                                    )
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Class / Wing",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                SchoolContentCatalog.gradeLevels.forEach { level ->
                                    FilterChip(
                                        selected = inquiryForm.gradeLevel == level,
                                        onClick = { onGradeLevelChange(level) },
                                        label = { Text(level) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("inquiry_grade_${level.lowercase().replace(" ", "_")}")
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = inquiryForm.message,
                            onValueChange = onMessageChange,
                            label = { Text("Your Question or Message") },
                            minLines = 3,
                            maxLines = 5,
                            isError = inquiryForm.messageError != null,
                            supportingText = inquiryForm.messageError?.let { msg -> { Text(msg) } },
                            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("inquiry_message_input")
                        )

                        // Primary action switches cleanly depending on whether email is configured
                        if (profile.email.isNotBlank()) {
                            Button(
                                onClick = onSendInquiryEmail,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("inquiry_send_email_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Email,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Send via Email App")
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (profile.email.isBlank()) {
                                Button(
                                    onClick = onShareInquiry,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("inquiry_share_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Share,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Share Message")
                                }
                            } else {
                                OutlinedButton(
                                    onClick = onShareInquiry,
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("inquiry_share_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Share,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Share")
                                }
                            }

                            OutlinedButton(
                                onClick = onCopyInquiry,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("inquiry_copy_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ContentCopy,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Copy Text")
                            }
                        }

                        if (inquiryForm.parentName.isNotBlank() ||
                            inquiryForm.contactInfo.isNotBlank() ||
                            inquiryForm.message.isNotBlank()
                        ) {
                            TextButton(
                                onClick = onClearInquiry,
                                modifier = Modifier
                                    .align(Alignment.End)
                                    .heightIn(min = 48.dp)
                                    .testTag("inquiry_clear_button")
                            ) {
                                Text("Clear Form")
                            }
                        }
                    }
                }
            }
        }

        // FAQ Accordion
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Help & Transparency",
                    title = "Frequently Asked Questions"
                )
                EditorialCard {
                    Column {
                        SchoolContentCatalog.faqs.forEachIndexed { index, faq ->
                            val isExpanded = expandedFaqIndex == index
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onToggleFaq(index) }
                                    .padding(horizontal = 16.dp, vertical = 14.dp)
                                    .testTag("faq_item_$index")
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = faq.question,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = if (isExpanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                        contentDescription = stringResource(id = R.string.cd_expand_section),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                AnimatedVisibility(visible = isExpanded) {
                                    Text(
                                        text = faq.answer,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                }
                            }
                            if (index < SchoolContentCatalog.faqs.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}
