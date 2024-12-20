package pdm.chimp.ui.screens.about

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
//import pdm.chimp.ChimpApplication.Companion.TAG
import pdm.chimp.ui.screens.ChimpsActivity

class AboutActivity :ChimpsActivity(){
    val TAG = "ChimpApplication"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AboutScreen(
                onOpenUrl = { openURL(it) },
                onSendEmail = { sendEmail(it) },
                onGoBack = { finish() }
            )
        }
    }

    private fun openURL(url: Uri) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, url)
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Log.e(TAG, "Failed to open URL", e)
            Toast.makeText(
                /* context = */ this,
                /* text = */ "Failed to open URL",
                /* duration = */ Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun sendEmail(email: String) {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
                putExtra(Intent.EXTRA_SUBJECT, EMAIL_SUBJECT)
            }
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Log.e(TAG, "Failed to send email", e)
            Toast.makeText(
                /* context = */ this,
                /* text = */ "Failed to send email",
                /* duration = */ Toast.LENGTH_LONG
            ).show()
        }
    }

    companion object {
        private const val EMAIL_SUBJECT = "about chIMP Application"

        fun navigateTo(origin: Activity) {
            val intent = Intent(origin, AboutActivity::class.java)
            origin.startActivity(intent)
        }
    }

}