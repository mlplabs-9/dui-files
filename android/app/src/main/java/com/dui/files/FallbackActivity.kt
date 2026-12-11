package com.dui.files

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowInsets
import android.widget.Toast

class FallbackActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fallback)

        applySystemBarInsets()

        val openStorageAction = View.OnClickListener {
            if (!DocumentsUiLauncher.openStorageSettings(this)) {
                Toast.makeText(
                    this,
                    getString(R.string.fallback_storage_open_error),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val retryAction = View.OnClickListener {
            if (DocumentsUiLauncher.launch(this)) {
                finish()
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.fallback_retry_failed),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        findViewById<View>(R.id.tileStorageSettings).setOnClickListener(openStorageAction)
        findViewById<View>(R.id.btnOpenStorage).setOnClickListener(openStorageAction)
        findViewById<View>(R.id.tileRetryLaunch).setOnClickListener(retryAction)
        findViewById<View>(R.id.btnTryAgain).setOnClickListener(retryAction)
    }

    private fun applySystemBarInsets() {
        val root = findViewById<View>(R.id.fallbackRoot)
        root.setOnApplyWindowInsetsListener { view, insets ->
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val sysBars = insets.getInsets(WindowInsets.Type.systemBars())
                view.setPadding(sysBars.left, sysBars.top, sysBars.right, sysBars.bottom)
            } else {
                @Suppress("DEPRECATION")
                view.setPadding(
                    insets.systemWindowInsetLeft,
                    insets.systemWindowInsetTop,
                    insets.systemWindowInsetRight,
                    insets.systemWindowInsetBottom
                )
            }
            insets
        }
        root.requestApplyInsets()
    }
}
