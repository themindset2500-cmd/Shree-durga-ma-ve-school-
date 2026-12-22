package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Computer
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MeetingRoom
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.SportsSoccer
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.SchoolContentCatalog
import com.example.data.SchoolFacility
import com.example.data.SchoolProfile
import com.example.ui.components.AcademicPillBadge
import com.example.ui.components.AcademicSectionHeader
import com.example.ui.components.EditorialCard
import com.example.ui.components.EditorialInfoRow
import com.example.ui.components.ProfileSetupNoticeCard
import com.example.ui.components.SchoolCrestBadge

@Composable
fun ProfileScreen(
    profile: SchoolProfile,
    onOpenEditor: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Profile Header Identity Card
        item {
            EditorialCard {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    SchoolCrestBadge(size = 76.dp)
                    Spacer(modifier = Modifier.height(14.dp))
                    AcademicPillBadge(text = profile.schoolCode)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = profile.schoolName,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (profile.tagline.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = profile.tagline,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedButton(
                        onClick = onOpenEditor,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("profile_edit_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Edit Profile Details")
                    }
                }
            }
        }

        if (!profile.isFullyConfigured) {
            item {
                ProfileSetupNoticeCard(onEditClick = onOpenEditor)
            }
        }

        // Institutional Fact Sheet
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Institutional Fact Sheet",
                    title = "School Details"
                )
                EditorialCard {
                    Column {
                        EditorialInfoRow(
                            icon = Icons.Outlined.Badge,
                            label = "School Code / ID",
                            value = profile.schoolCode,
                            placeholder = "DSASS 1335",
                            onClick = onOpenEditor
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.CalendarMonth,
                            label = "Year Established",
                            value = profile.establishedYear,
                            placeholder = "Tap to add year from Facebook page",
                            onClick = onOpenEditor
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.Verified,
                            label = "Board / Affiliation",
                            value = profile.affiliationBoard,
                            placeholder = "Tap to add board or affiliation",
                            onClick = onOpenEditor
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.Translate,
                            label = "Medium of Instruction",
                            value = profile.mediumOfInstruction,
                            placeholder = "Tap to add language medium (e.g. English / Hindi)",
                            onClick = onOpenEditor
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.Person,
                            label = "Principal / Head of School",
                            value = profile.principalName,
                            placeholder = "Tap to add principal's name",
                            onClick = onOpenEditor
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
                        EditorialInfoRow(
                            icon = Icons.Outlined.LocationOn,
                            label = "Campus Location",
                            value = profile.address,
                            placeholder = "Tap to add verified street address & city",
                            onClick = onOpenEditor
                        )
                    }
                }
            }
        }

        // About & Heritage
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Overview",
                    title = "About & Heritage"
                )
                EditorialCard {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = profile.aboutText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Mission & Vision Pair
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Guiding Purpose",
                    title = "Mission & Vision"
                )
                StatementCard(
                    icon = Icons.Outlined.Flag,
                    title = "Our Mission",
                    body = profile.missionText,
                    accentBadge = "Purpose"
                )
                StatementCard(
                    icon = Icons.Outlined.Visibility,
                    title = "Our Vision",
                    body = profile.visionText,
                    accentBadge = "Future"
                )
            }
        }

        // Facilities Directory
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                AcademicSectionHeader(
                    eyebrow = "Infrastructure",
                    title = "Campus Facilities"
                )
                val facilities = SchoolContentCatalog.facilities
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    facilities.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { facility ->
                                FacilityTile(
                                    facility = facility,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun StatementCard(
    icon: ImageVector,
    title: String,
    body: String,
    accentBadge: String
) {
    EditorialCard {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(38.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                AcademicPillBadge(text = accentBadge)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FacilityTile(
    facility: SchoolFacility,
    modifier: Modifier = Modifier
) {
    val icon = when (facility.id) {
        "classrooms" -> Icons.Outlined.MeetingRoom
        "science_labs" -> Icons.Outlined.Science
        "library" -> Icons.Outlined.LocalLibrary
        "computer" -> Icons.Outlined.Computer
        "sports" -> Icons.Outlined.SportsSoccer
        else -> Icons.Outlined.HealthAndSafety
    }
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = facility.name,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = facility.category,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = facility.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
