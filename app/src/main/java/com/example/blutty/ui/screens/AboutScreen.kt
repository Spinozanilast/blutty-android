package com.example.blutty.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.blutty.R
import com.example.blutty.ui.components.LinkButton
import com.example.blutty.ui.theme.Sizes
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.toShape


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AboutScreen() {

    val scrollState = rememberScrollState()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Sizes.paddings.md, Sizes.paddings.xs)
            .verticalScroll(scrollState)
    ) {
        Image(
            painter = painterResource(R.drawable.poster),
            contentDescription = stringResource(R.string.poster_content_description),
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .clip(MaterialShapes.Slanted.toShape())
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(Sizes.gap.md))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(Sizes.radius.sm))
                .background(color = MaterialTheme.colorScheme.secondary)
        ) {
            Column(
                modifier = Modifier.padding(
                    top = Sizes.paddings.sm,
                    start = Sizes.paddings.sm,
                    end = Sizes.paddings.sm,
                    bottom = 0.dp
                )
            ) {
                Text(
                    text = stringResource(R.string.about_blutty_label),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSecondary,
                    textAlign = TextAlign.Center,
                )

                Text(
                    text = stringResource(R.string.about_blutty_description) + ":",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSecondary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(Sizes.paddings.xs)
                )
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Sizes.paddings.sm),
            ) {
                Icon(
                    painter = painterResource(R.drawable.headphones_icon),
                    contentDescription = stringResource(R.string.headphones_icon_content_description),
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = MaterialTheme.colorScheme.background,
                            shape = MaterialShapes.Cookie6Sided.toShape()
                        )
                        .padding(Sizes.paddings.sm)
                )

                Spacer(modifier = Modifier.width(Sizes.paddings.xs))

                Icon(
                    painter = painterResource(R.drawable.watch_icon),
                    contentDescription = stringResource(R.string.watch_icon_content_description),
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = MaterialTheme.colorScheme.background,
                            shape = MaterialShapes.Cookie6Sided.toShape()
                        )
                        .padding(Sizes.paddings.sm)
                )

                Spacer(modifier = Modifier.width(Sizes.paddings.xs))

                Icon(
                    painter = painterResource(R.drawable.fitness_trackers_icon),
                    contentDescription = stringResource(R.string.fitness_trackers_icon_content_description),
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = MaterialTheme.colorScheme.background,
                            shape = MaterialShapes.Cookie6Sided.toShape()
                        )
                        .padding(Sizes.paddings.sm)
                )
            }
        }

        Spacer(modifier = Modifier.height(Sizes.gap.md))

        Column {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Sizes.gap.sm),
                modifier = Modifier
                    .border(
                        width = Sizes.border.thin,
                        color = MaterialTheme.colorScheme.secondary,
                        shape = RoundedCornerShape(Sizes.radius.sm)
                    )
                    .fillMaxWidth()
                    .padding(Sizes.paddings.sm)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Sizes.gap.sm),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painterResource(R.drawable.android_icon),
                        contentDescription = stringResource(R.string.android_icon_content_description)
                    )
                    Text(
                        text = stringResource(R.string.app_references_label) + ": ",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                    )
                }

                LinkButton(
                    link = "https://github.com/spinozanilast/wikie",
                    text = "Github",
                ) {
                    Icon(
                        painter = painterResource(R.drawable.github_icon),
                        contentDescription = stringResource(R.string.github_icon_content_description)
                    )
                }

                LinkButton(
                    link = "https://blutty.vercel.app",
                    text = "Website",
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.browser_icon),
                        contentDescription = stringResource(R.string.browser_icon_content_description)
                    )
                }
            }

            Spacer(modifier = Modifier.height(Sizes.gap.md))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Sizes.gap.sm),
                modifier = Modifier
                    .border(
                        width = Sizes.border.thin,
                        color = MaterialTheme.colorScheme.secondary,
                        shape = RoundedCornerShape(Sizes.radius.sm)
                    )
                    .fillMaxWidth()
                    .padding(Sizes.paddings.sm)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(Sizes.gap.sm)) {
                    Icon(
                        painterResource(R.drawable.user_icon),
                        contentDescription = stringResource(R.string.user_icon_content_description)
                    )
                    Text(
                        text = stringResource(R.string.creator_info_label) + ": ",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                    )
                }

                LinkButton(
                    link = "https://github.com/spinozanilast",
                    text = "Github",
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.github_icon),
                        contentDescription = stringResource(R.string.github_icon_content_description)
                    )
                }

                LinkButton(
                    link = "https://t.me/spinozanilast",
                    text = "Telegram",
                ) {
                    Icon(
                        painter = painterResource(R.drawable.telegram_icon),
                        contentDescription = stringResource(R.string.telegram_icon_content_description)
                    )
                }

                LinkButton(
                    link = "https://spinozanilast.vercel.app",
                    text = "Website",
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.browser_icon),
                        contentDescription = stringResource(R.string.browser_icon_content_description)
                    )
                }
            }
        }
    }
}
