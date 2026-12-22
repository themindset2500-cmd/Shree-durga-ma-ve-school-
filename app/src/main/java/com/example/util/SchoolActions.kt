package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.data.SchoolProfile

object SchoolActions {

    fun openExternalUrl(context: Context, url: String): Boolean {
        val safeUrl = if (url.startsWith("http://", true) || url.startsWith("https://", true)) {
            url
        } else {
            "https://$url"
        }
        return runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(safeUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.isSuccess
    }

    fun dialPhone(context: Context, phone: String): Boolean {
        val sanitized = phone.filter { it.isDigit() || it == '+' }
        if (sanitized.isBlank()) return false
        return runCatching {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$sanitized")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.isSuccess
    }

    fun sendEmail(context: Context, recipient: String, subject: String, body: String): Boolean {
        if (recipient.isBlank()) return false
        return runCatching {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(recipient.trim()))
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, body)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.isSuccess
    }

    fun openMapsForAddress(context: Context, address: String, label: String): Boolean {
        if (address.isBlank()) return false
        return runCatching {
            val query = Uri.encode("$label, $address")
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }.isSuccess
    }

    fun shareText(context: Context, title: String, text: String): Boolean {
        return runCatching {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, title)
                putExtra(Intent.EXTRA_TEXT, text)
            }
            val chooser = Intent.createChooser(sendIntent, title).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
        }.isSuccess
    }

    fun copyToClipboard(context: Context, label: String, text: String): Boolean {
        return runCatching {
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
        }.isSuccess
    }

    fun buildShareProfileText(profile: SchoolProfile): String = buildString {
        appendLine(profile.schoolName)
        if (profile.tagline.isNotBlank()) appendLine(profile.tagline)
        appendLine("Code: ${profile.schoolCode}")
        if (profile.establishedYear.isNotBlank()) appendLine("Established: ${profile.establishedYear}")
        if (profile.affiliationBoard.isNotBlank()) appendLine("Board: ${profile.affiliationBoard}")
        if (profile.phone.isNotBlank()) appendLine("Phone: ${profile.phone}")
        if (profile.email.isNotBlank()) appendLine("Email: ${profile.email}")
        if (profile.address.isNotBlank()) appendLine("Address: ${profile.address}")
        appendLine("Facebook: ${profile.facebookUrl}")
    }
}
