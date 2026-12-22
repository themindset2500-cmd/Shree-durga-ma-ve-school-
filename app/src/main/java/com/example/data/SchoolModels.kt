package com.example.data

import androidx.annotation.DrawableRes
import com.example.R

enum class SchoolTab(val label: String, val route: String) {
    HOME("Home", "home"),
    PROFILE("Profile", "profile"),
    ACADEMICS("Academics", "academics"),
    CONTACT("Contact", "contact")
}

data class SchoolProfile(
    val schoolCode: String = "DSASS 1335",
    val schoolName: String = "DSASS 1335",
    val tagline: String = "Dedicated to Academic Excellence, Integrity & Holistic Growth",
    val establishedYear: String = "",
    val affiliationBoard: String = "",
    val mediumOfInstruction: String = "",
    val principalName: String = "",
    val phone: String = "",
    val email: String = "",
    val address: String = "",
    val officeHours: String = "Mon – Sat • Update exact timings in Edit Profile",
    val facebookUrl: String = OFFICIAL_FACEBOOK_URL,
    val facebookHandle: String = "facebook.com/DSASS1335",
    val aboutText: String = "Welcome to the official digital profile for DSASS 1335. Because public web access to the school's Facebook page is restricted, contact details, board affiliation, and leadership info are kept blank rather than guessed. Tap \"Edit Profile\" to enter the exact verified details from the official Facebook page and save them directly on this device.",
    val missionText: String = "To nurture curious, confident, and compassionate learners through strong foundational academics, character building, and an encouraging school community.",
    val visionText: String = "To empower every student with the knowledge, discipline, creativity, and life skills needed to thrive in higher education and serve society with integrity."
) {
    val hasVerifiedContactDetails: Boolean
        get() = phone.isNotBlank() || email.isNotBlank() || address.isNotBlank()

    val isFullyConfigured: Boolean
        get() = establishedYear.isNotBlank() &&
            affiliationBoard.isNotBlank() &&
            principalName.isNotBlank() &&
            phone.isNotBlank() &&
            email.isNotBlank() &&
            address.isNotBlank()

    companion object {
        const val OFFICIAL_FACEBOOK_URL = "https://www.facebook.com/DSASS1335?mibextid=ZbWKwLm"
    }
}

data class AcademicProgram(
    val id: String,
    val stageTitle: String,
    val gradeRange: String,
    val summary: String,
    val focusAreas: List<String>
)

data class CampusGalleryItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

data class SchoolFacility(
    val id: String,
    val name: String,
    val category: String,
    val description: String
)

data class SchoolHighlight(
    val title: String,
    val subtitle: String
)

data class SchoolFaq(
    val question: String,
    val answer: String
)

data class CalendarMilestone(
    val period: String,
    val title: String,
    val detail: String
)

data class InquiryFormState(
    val parentName: String = "",
    val contactInfo: String = "",
    val inquiryType: String = "Admissions",
    val gradeLevel: String = "Primary",
    val message: String = "",
    val nameError: String? = null,
    val contactError: String? = null,
    val messageError: String? = null
) {
    fun buildFormattedSummary(school: SchoolProfile): String = buildString {
        appendLine("Inquiry for ${school.schoolName} (${school.schoolCode})")
        appendLine("--------------------------------")
        appendLine("Type: $inquiryType")
        appendLine("Grade / Wing: $gradeLevel")
        appendLine("Name: ${parentName.trim()}")
        appendLine("Contact: ${contactInfo.trim()}")
        appendLine()
        appendLine("Message:")
        appendLine(message.trim())
    }
}

object SchoolContentCatalog {
    val programs: List<AcademicProgram> = listOf(
        AcademicProgram(
            id = "primary",
            stageTitle = "Primary Wing",
            gradeRange = "Grades 1 – 5",
            summary = "Builds strong literacy, numeracy, observation skills, and joy for learning in a supportive classroom setting.",
            focusAreas = listOf("Languages", "Foundational Math", "Environmental Studies", "Art & Craft", "Reading Circle")
        ),
        AcademicProgram(
            id = "middle",
            stageTitle = "Middle Wing",
            gradeRange = "Grades 6 – 8",
            summary = "Encourages analytical thinking, collaborative projects, digital fluency, and guided exploration across disciplines.",
            focusAreas = listOf("Core Sciences", "Mathematics", "Social Studies", "Computer Basics", "Debate & Speech")
        ),
        AcademicProgram(
            id = "secondary",
            stageTitle = "Secondary Wing",
            gradeRange = "Grades 9 – 10",
            summary = "Structured board-oriented preparation balanced with practical laboratory sessions, mentorship, and exam readiness.",
            focusAreas = listOf("Physics & Chemistry", "Biology", "Advanced Math", "ICT / Computing", "Career Guidance")
        ),
        AcademicProgram(
            id = "senior",
            stageTitle = "Senior Secondary",
            gradeRange = "Grades 11 – 12",
            summary = "Focused academic pathways designed to prepare graduates for university programs, competitive exams, and leadership.",
            focusAreas = listOf("Science Stream", "Commerce Stream", "Humanities Stream", "Lab Practicals", "Mock Assessments")
        )
    )

    val galleryItems: List<CampusGalleryItem> = listOf(
        CampusGalleryItem(
            id = "campus",
            title = "Main Campus Courtyard",
            subtitle = "Representative Illustration",
            description = "Architectural concept photo representing a welcoming school campus. Replace with real school photos when available.",
            imageRes = R.drawable.img_campus_hero_1797951649718
        ),
        CampusGalleryItem(
            id = "science",
            title = "Science Laboratory",
            subtitle = "Representative Illustration",
            description = "Bright, well-equipped laboratory environment supporting hands-on experiments and inquiry-based learning.",
            imageRes = R.drawable.img_science_lab_1797951650321
        ),
        CampusGalleryItem(
            id = "library",
            title = "School Library",
            subtitle = "Representative Illustration",
            description = "Quiet reading hall designed to inspire independent study, research habits, and a lifelong love of reading.",
            imageRes = R.drawable.img_school_library_1797951651554
        ),
        CampusGalleryItem(
            id = "sports",
            title = "Sports & Athletics Ground",
            subtitle = "Representative Illustration",
            description = "Open playing field and running track promoting teamwork, resilience, fitness, and healthy competition.",
            imageRes = R.drawable.img_sports_campus_1797951650949
        )
    )

    val facilities: List<SchoolFacility> = listOf(
        SchoolFacility("classrooms", "Classrooms", "Academics", "Ventilated, student-friendly classrooms organized for focused daily learning."),
        SchoolFacility("science_labs", "Science Labs", "Academics", "Dedicated lab spaces for guided Physics, Chemistry, and Biology practicals."),
        SchoolFacility("library", "Library & Reading", "Resources", "Curated collection of textbooks, reference volumes, periodicals, and storybooks."),
        SchoolFacility("computer", "Computer Lab", "Technology", "Supervised digital literacy, office tools, and foundational computing practice."),
        SchoolFacility("sports", "Sports & Games", "Wellness", "Structured physical education, track events, and inter-house tournaments."),
        SchoolFacility("safety", "Campus Care", "Community", "Attentive staff supervision, drinking water stations, and first-aid support.")
    )

    val clubsAndActivities: List<String> = listOf(
        "Science & Eco Club",
        "Debate & Literary Society",
        "Cultural & Arts Forum",
        "Sports & Athletics Squad",
        "Quiz & Knowledge Circle",
        "Community Service Wing"
    )

    val highlights: List<SchoolHighlight> = listOf(
        SchoolHighlight("DSASS 1335", "School Code"),
        SchoolHighlight("4 Wings", "Program Structure"),
        SchoolHighlight("Facebook", "Official Page")
    )

    val calendarMilestones: List<CalendarMilestone> = listOf(
        CalendarMilestone("Term I", "Admissions & Orientation", "New academic session welcome, parent briefing, and baseline assessments."),
        CalendarMilestone("Mid-Term", "Parent-Teacher Review", "Progress consultations, project exhibitions, and co-curricular showcases."),
        CalendarMilestone("Annual", "Sports & Cultural Day", "Track competitions, stage performances, and student achievement awards."),
        CalendarMilestone("Term II", "Final Assessments", "Comprehensive revision workshops, practical exams, and annual results.")
    )

    val faqs: List<SchoolFaq> = listOf(
        SchoolFaq(
            question = "Why are phone, email, and address blank right now?",
            answer = "Facebook limits automated access to private or login-walled pages, so we never invent fake contact details. Tap \"Edit Profile\" in the top bar or Contact screen to paste the real details directly from facebook.com/DSASS1335."
        ),
        SchoolFaq(
            question = "How do I send an admission inquiry without an email set?",
            answer = "Use the Inquiry Form on the Contact tab. Once validated, you can copy the formatted message with one tap or share it directly to Facebook Messenger or any messaging app."
        ),
        SchoolFaq(
            question = "Are changes I make in Edit Profile saved permanently?",
            answer = "Yes. Any school name, address, phone, email, principal name, affiliation, and office hours you enter are saved locally on your Android device and remain available after restarting the app."
        ),
        SchoolFaq(
            question = "Are the campus photos real photos of DSASS 1335?",
            answer = "No. The hero, lab, library, and sports images are clearly labeled representative editorial artwork bundled for visual polish."
        )
    )

    val inquiryTypes: List<String> = listOf("Admissions", "General Info", "Transfer", "Fees & Schedule")
    val gradeLevels: List<String> = listOf("Primary", "Middle", "Secondary", "Senior Sec.")
}
