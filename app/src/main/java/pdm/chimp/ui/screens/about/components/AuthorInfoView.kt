package pdm.chimp.ui.screens.about.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import pdm.chimp.R
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import pdm.chimp.ui.screens.about.IMAGE_PADDING

private const val DEV_INFO_PADDING = 16
private const val DEV_INFO_MAX_WIDTH_FACTOR = 0.8f
private const val DEV_INFO_CORNER_RADIUS = 8
private const val IMAGE_SIZE = 110
private const val DEV_INFO_HEIGHT = 140

const val ABOUT_AUTHOR_TAG = "author"

@Composable
fun AuthorInfoView(
    author: AuthorInfo,
    onSendEmail: (String) -> Unit,
    onOpenUrl: (Uri) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(DEV_INFO_MAX_WIDTH_FACTOR).testTag(ABOUT_AUTHOR_TAG),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(author.imageId),
            contentDescription = stringResource(R.string.about_authorImage_contentDescription),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(CircleShape)
                .size(IMAGE_SIZE.dp)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(DEV_INFO_PADDING.dp)
                .fillMaxWidth()
                .height(DEV_INFO_HEIGHT.dp)
                .clip(RoundedCornerShape(DEV_INFO_CORNER_RADIUS.dp))
                .background(Color.DarkGray)
        ) {
            Text(
                text = "Nº" + author.number,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center
            )

            Text(
                text = author.name,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center
            )

            Row {
                Image(
                    painter = painterResource(R.drawable.icon_github_dark),
                    contentDescription = stringResource(R.string.about_githubLogo_contentDescription),
                    modifier = Modifier
                        .clickable { onOpenUrl(author.githubLink) }
                        .padding(IMAGE_PADDING.dp)
                )

                Image(
                    painter = painterResource(R.drawable.icon_email),
                    contentDescription = stringResource(R.string.about_emailIcon_contentDescription),
                    modifier = Modifier
                        .clickable { onSendEmail(author.email) }
                        .padding(IMAGE_PADDING.dp)
                )
            }
        }
    }
}