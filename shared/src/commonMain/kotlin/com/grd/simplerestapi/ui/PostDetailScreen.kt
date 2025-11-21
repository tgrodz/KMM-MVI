package com.grd.simplerestapi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.grd.simplerestapi.data.model.Post

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailScreen(post: Post) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Post #${post.id}",
                            style = typography.labelLarge,
                            color = colors.onPrimaryContainer
                        )
                        Text(
                            text = post.title,
                            style = typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            color = colors.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = colors.primaryContainer,
                    scrolledContainerColor = colors.surface
                )
            )
        },
        containerColor = colors.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            ElevatedCard(
                colors = CardDefaults.elevatedCardColors(
                    containerColor = colors.surface,
                    contentColor = colors.onSurface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = colors.secondaryContainer.copy(alpha = 0.5f),
                        contentColor = colors.secondary,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = "Author #${post.userId}",
                            style = typography.labelLarge,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = post.title,
                        style = typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    HorizontalDivider(color = colors.outlineVariant)
                    Text(
                        text = post.body,
                        style = typography.bodyLarge,
                        color = colors.onSurfaceVariant
                    )
                }
            }
            Surface(
                tonalElevation = 3.dp,
                shape = MaterialTheme.shapes.large,
                modifier = Modifier.fillMaxWidth(),
                color = colors.primaryContainer
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Context",
                        style = typography.titleMedium,
                        color = colors.onPrimaryContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Post ${post.id} was shared by user ${post.userId}. Use this view to keep readers aligned on the story context and narrative tone.",
                        style = typography.bodyMedium,
                        color = colors.onPrimaryContainer
                    )
                }
            }
        }
    }
}
