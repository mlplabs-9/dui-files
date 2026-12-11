package com.dui.files

import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

object DocumentsUiLauncher {

    private const val PKG_GOOGLE = "com.google.android.documentsui"
    private const val PKG_AOSP = "com.android.documentsui"
    private const val CLS_FILES = "com.android.documentsui.files.FilesActivity"
    private const val CLS_LAUNCHER = "com.android.documentsui.LauncherActivity"
    private const val MIME_DOCUMENT_ROOT = "vnd.android.document/root"
    private val PRIMARY_ROOT_URI: Uri =
        Uri.parse("content://com.android.externalstorage.documents/root/primary")

    fun launch(context: Context): Boolean {
        val candidates = listOf(
            // 1. Direct native DocumentsUI FilesActivity (Google package)
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(PKG_GOOGLE, CLS_FILES)
            },
            // 2. Direct native DocumentsUI FilesActivity (AOSP package)
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(PKG_AOSP, CLS_FILES)
            },
            // 3. Alternate LauncherActivity (Google package)
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(PKG_GOOGLE, CLS_LAUNCHER)
            },
            // 4. Alternate LauncherActivity (AOSP package)
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(PKG_AOSP, CLS_LAUNCHER)
            },
            // 5. Standard SAF root URI scoped to Google DocumentsUI
            Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(PRIMARY_ROOT_URI, MIME_DOCUMENT_ROOT)
                setPackage(PKG_GOOGLE)
            },
            // 6. Standard SAF root URI scoped to AOSP DocumentsUI
            Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(PRIMARY_ROOT_URI, MIME_DOCUMENT_ROOT)
                setPackage(PKG_AOSP)
            },
            // 7. Generic SAF document root fallback (for custom OEM package names)
            Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(PRIMARY_ROOT_URI, MIME_DOCUMENT_ROOT)
            }
        )

        for (intent in candidates) {
            intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
            )
            if (tryStart(context, intent)) {
                return true
            }
        }
        return false
    }

    fun openStorageSettings(context: Context): Boolean {
        val settingsIntents = listOf(
            Intent(Settings.ACTION_INTERNAL_STORAGE_SETTINGS),
            Intent(Settings.ACTION_MEMORY_CARD_SETTINGS),
            Intent(Settings.ACTION_SETTINGS)
        )
        for (intent in settingsIntents) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            if (tryStart(context, intent)) {
                return true
            }
        }
        return false
    }

    private fun tryStart(context: Context, intent: Intent): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        } catch (_: SecurityException) {
            false
        } catch (_: Exception) {
            false
        }
    }
}
