package pdm.chimp.ui.screens.about

import android.net.Uri
import pdm.chimp.R
import pdm.chimp.ui.screens.about.components.AuthorInfo

val authors = listOf(
    AuthorInfo(
        number = "50546",
        name = "Rafael Nicolau",
        githubLink = Uri.parse("https://github.com/Rxfa"),
        email = "A50546@alunos.isel.pt",
        imageId = R.drawable.author_rafael_nicolau
    ),
    AuthorInfo(
        number = "50561",
        name = "Mário Carvalho",
        githubLink = Uri.parse("https://github.com/MarioRj16"),
        email = "A50561@alunos.isel.pt",
        imageId = R.drawable.author_mario_carvalho
    )
)