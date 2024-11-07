package pdm.chimp.ui.screens.about.components

import android.net.Uri

data class AuthorInfo(
    val number: String,
    val name: String,
    val githubLink: Uri,
    val email: String,
    val imageId: Int
)