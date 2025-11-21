package com.grd.simplerestapi.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ScreenStateLayout(
    loading: Boolean,
    error: String?,
    isEmpty: Boolean,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val showContent = !loading && error == null && !isEmpty
    Box(modifier = modifier.fillMaxSize()) {
        when {
            loading -> {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    androidx.compose.material3.CircularProgressIndicator()
                    Text(
                        text = "Loading fresh data…",
                        style = typography.bodyMedium,
                        color = colors.primary
                    )
                }
            }
            error != null -> {
                Surface(
                    tonalElevation = 6.dp,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Something went wrong",
                            style = typography.titleMedium,
                            color = colors.error
                        )
                        Text(
                            text = error,
                            textAlign = TextAlign.Center,
                            style = typography.bodyMedium,
                            color = colors.onSurfaceVariant
                        )
                        if (onRetry != null) {
                            Button(onClick = onRetry) {
                                Text("Try again")
                            }
                        }
                    }
                }
            }
            isEmpty -> {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Nothing to see yet",
                        style = typography.titleMedium,
                        color = colors.onSurfaceVariant
                    )
                    Text(
                        text = "Pull new data to populate this screen.",
                        textAlign = TextAlign.Center,
                        style = typography.bodyMedium,
                        color = colors.onSurfaceVariant
                    )
                    if (onRetry != null) {
                        Button(onClick = onRetry, contentPadding = PaddingValues(horizontal = 24.dp)) {
                            Text("Refresh now")
                        }
                    }
                }
            }
            else -> content()
        }
    }
}
