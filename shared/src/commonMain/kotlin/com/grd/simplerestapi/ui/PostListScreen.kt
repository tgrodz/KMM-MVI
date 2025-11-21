package com.grd.simplerestapi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.grd.simplerestapi.data.model.Post
import com.grd.simplerestapi.ui.components.ScreenStateLayout

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostListScreen(
    posts: List<Post>,
    loading: Boolean,
    error: String?,
    onSelect: (Post) -> Unit,
    onRefresh: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Post feed",
                            style = typography.labelLarge,
                            color = colors.onPrimaryContainer
                        )
                        Text(
                            text = "Stories selected for you",
                            style = typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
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
        ScreenStateLayout(
            loading = loading,
            error = error,
            isEmpty = posts.isEmpty(),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            onRetry = onRefresh
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    FeedSummaryCard(
                        totalPosts = posts.size,
                        onRefresh = onRefresh
                    )
                }
                items(posts, key = { it.id }) { post ->
                    PostCard(
                        post = post,
                        onSelect = onSelect
                    )
                }
            }
        }
    }
}

@Composable
private fun FeedSummaryCard(
    totalPosts: Int,
    onRefresh: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = colors.secondaryContainer,
            contentColor = colors.onSecondaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Today",
                    style = typography.labelLarge,
                    color = colors.onSecondaryContainer.copy(alpha = 0.8f)
                )
                Text(
                    text = "$totalPosts posts ready",
                    style = typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSecondaryContainer
                )
                Text(
                    text = "Stay in sync with the latest content.",
                    style = typography.bodyMedium,
                    color = colors.onSecondaryContainer.copy(alpha = 0.8f)
                )
            }
            FilledTonalButton(
                onClick = onRefresh,
                modifier = Modifier.padding(start = 12.dp)
            ) {
                Text("Refresh")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PostCard(
    post: Post,
    onSelect: (Post) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    ElevatedCard(
        onClick = { onSelect(post) },
        colors = CardDefaults.elevatedCardColors(
            containerColor = colors.surface,
            contentColor = colors.onSurface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = colors.primaryContainer.copy(alpha = 0.4f),
                tonalElevation = 0.dp
            ) {
                Text(
                    text = "Author #${post.userId}",
                    style = typography.labelLarge,
                    color = colors.primary,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            Text(
                text = post.title,
                style = typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = colors.onSurface
            )
            HorizontalDivider(color = colors.outlineVariant)
            Text(
                text = post.body,
                style = typography.bodyMedium,
                color = colors.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
