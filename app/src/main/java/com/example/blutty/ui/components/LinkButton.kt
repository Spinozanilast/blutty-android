package com.example.blutty.ui.components

import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import com.example.blutty.ui.theme.Sizes

@Composable
fun LinkButton(
    link: String,
    text: String,
    shape: Shape = RoundedCornerShape(
        Sizes.radius.sm
    ),
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit?,
) {
    val uriHandler = LocalUriHandler.current

    Button(
        onClick = { uriHandler.openUri(link) },
        shape = shape,
        modifier = modifier
    ) {
        content()
        Text(text)
    }
}