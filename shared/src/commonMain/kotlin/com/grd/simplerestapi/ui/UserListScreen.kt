package com.grd.simplerestapi.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.grd.simplerestapi.data.model.User
import com.grd.simplerestapi.ui.components.ScreenStateLayout
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(
    users: List<User>,
    loading: Boolean,
    error: String?,
    onSelect: (User) -> Unit,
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
                            text = "Team directory",
                            style = typography.labelLarge,
                            color = colors.onPrimaryContainer
                        )
                        Text(
                            text = "Meet the makers",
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
            isEmpty = users.isEmpty(),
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
                    DirectoryHeader(
                        count = users.size,
                        onRefresh = onRefresh
                    )
                }
                items(users, key = { it.id }) { user ->
                    UserCard(
                        user = user,
                        onSelect = onSelect
                    )
                }
            }
        }
    }
}

@Composable
private fun DirectoryHeader(
    count: Int,
    onRefresh: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = colors.tertiaryContainer,
            contentColor = colors.onTertiaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "$count collaborators",
                    style = typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Tap any card to view full details.",
                    style = typography.bodyMedium,
                    color = colors.onTertiaryContainer.copy(alpha = 0.8f)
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
private fun UserCard(
    user: User,
    onSelect: (User) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    val initials = remember(user.id) {
        user.name
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
    }
    val avatarColor = remember(user.id) {
        val palette = listOf(
            colors.secondaryContainer,
            colors.tertiaryContainer,
            colors.primaryContainer
        )
        palette[user.id.absoluteValue % palette.size]
    }

    ElevatedCard(
        onClick = { onSelect(user) },
        colors = CardDefaults.elevatedCardColors(
            containerColor = colors.surface,
            contentColor = colors.onSurface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Surface(
                    color = avatarColor,
                    contentColor = colors.onPrimaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = initials,
                            style = typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = user.name,
                        style = typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "@${user.username}",
                        style = typography.bodyMedium,
                        color = colors.onSurfaceVariant
                    )
                }
            }
            HorizontalDivider(color = colors.outlineVariant)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                UserMetaRow(label = "Email", value = user.email)
                UserMetaRow(label = "Phone", value = user.phone)
                UserMetaRow(label = "Website", value = user.website)
            }
        }
    }
}

@Composable
private fun UserMetaRow(
    label: String,
    value: String
) {
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label.uppercase(),
            style = typography.labelSmall,
            color = colors.onSurfaceVariant
        )
        Text(
            text = value,
            style = typography.bodyMedium,
            color = colors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
