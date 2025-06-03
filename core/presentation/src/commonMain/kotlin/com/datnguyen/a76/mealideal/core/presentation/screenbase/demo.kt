package com.datnguyen.a76.mealideal.core.presentation.screenbase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material3.SuggestionChip
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.SimpleOutlinedTextField
import com.datnguyen.a76.mealideal.core.domain.result.AppResult
import com.datnguyen.a76.mealideal.core.domain.result.ErrorEntity
import com.datnguyen.a76.mealideal.core.presentation.viewmodel.ViewModelHandler
import kotlinx.datetime.Clock.System
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.lazy.items
import com.datnguyen.a76.mealideal.core.appdesign.extensions.widgets.AppOutlinedTextField
import com.datnguyen.a76.mealideal.core.domain.extensions.replaceBy

data class FeedItem(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val imageUrl: String? = null,
    val tags: List<String> = emptyList(),
    val createdAt: Long = System.now().toEpochMilliseconds()
)

class FeedRepository {

    val items = mutableListOf<FeedItem>().apply {
        add(FeedItem(
            id = "1",
            title = "feed 1",
            content = "content feed 1"
        ))
    }

    fun getFeed(id: String): FeedItem? {
        return items.firstOrNull { it.id == id }
    }

    fun updateFeed(item: FeedItem): FeedItem {
        items.replaceBy(item, {
            it.id == item.id
        })
        return item
    }

    fun createFeed(item: FeedItem): FeedItem {
        items.add(item)
        return item
    }
}

class FeedDetailViewModel(
    private val feedRepository: FeedRepository,
    viewModelHandler: ViewModelHandler<DetailScreenData<FeedItem>>
) : BaseDetailViewModel<FeedItem, FeedItem>(viewModelHandler) {

    override suspend fun loadItem(id: String): AppResult<FeedItem> {
        return try {
            val feed = feedRepository.getFeed(id)
            if (feed != null) {
                AppResult.Success(feed)
            } else {
                AppResult.Error(ErrorEntity.CommonError(message = "error"))
            }
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = "error"))
        }
    }

    override suspend fun saveItem(item: FeedItem): AppResult<FeedItem> {
        return try {
            val updatedFeed = feedRepository.updateFeed(item)
            AppResult.Success(updatedFeed)
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = "error"))
        }
    }

    override suspend fun createItem(item: FeedItem): AppResult<FeedItem> {
        return try {
            val createdFeed = feedRepository.createFeed(item)
            AppResult.Success(createdFeed)
        } catch (e: Exception) {
            AppResult.Error(ErrorEntity.CommonError(message = "error"))
        }
    }

    override fun validateItem(item: FeedItem): Map<String, String> {
        val errors = mutableMapOf<String, String>()

        if (item.title.isBlank()) {
            errors["title"] = "Title is required"
        }
        if (item.content.isBlank()) {
            errors["content"] = "Content is required"
        }
        if (item.title.length > 100) {
            errors["title"] = "Title too long"
        }

        return errors
    }

    override fun createEmptyItem(): FeedItem {
        return FeedItem()
    }
}

@Composable
fun FeedDetailScreen(
    feedId: String?,
    mode: DetailScreenMode = DetailScreenMode.View,
    onNavigateBack: () -> Unit,
    viewModel: FeedDetailViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(feedId, mode) {
        viewModel.initialize(feedId, mode)
    }

    DetailScreen(
        state = state,
        onModeChange = { newMode ->
            when (newMode) {
                DetailScreenMode.Edit -> viewModel.switchToEditMode()
                else -> { /* Handle other modes */
                }
            }
        },
        onDataChange = viewModel::updateData,
        onSave = viewModel::save,
        onCancel = viewModel::cancelEdit,
        onNavigateBack = onNavigateBack,
        loadingMessage = "Loading feed..."
    ) { feedItem, currentMode, validationErrors ->

        FeedDetailContent(
            feedItem = feedItem,
            mode = currentMode,
            validationErrors = validationErrors,
            onFeedChange = viewModel::updateData
        )
    }
}

@Composable
fun FeedDetailContent(feedItem: FeedItem,
                      mode: DetailScreenMode,
                      validationErrors: Map<String, String>,
                      onFeedChange: (FeedItem) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Title
            if (mode == DetailScreenMode.View) {
                Text(
                    text = feedItem.title,
                    style = MaterialTheme.typography.h3,
                    fontWeight = FontWeight.Bold
                )
            } else {
                SimpleOutlinedTextField(
                    value = feedItem.title,
                    onValueChange = { onFeedChange(feedItem.copy(title = it)) },
                    label = "Title",
                    modifier = Modifier.fillMaxWidth(),
                    isError = validationErrors.containsKey("title"),
                    errorMessage = validationErrors["title"]
                )
            }
        }

        item {
            // Content
            if (mode == DetailScreenMode.View) {
                Text(
                    text = feedItem.content,
                    style = MaterialTheme.typography.body1
                )
            } else {
                AppOutlinedTextField(
                    value = feedItem.content,
                    onValueChange = { onFeedChange(feedItem.copy(content = it)) },
                    label = "Content",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    maxLines = 10,
                    isError = validationErrors.containsKey("content"),
                    errorMessage = validationErrors["content"],
                )
            }
        }

        item {
            // Image
            feedItem.imageUrl?.let { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Feed image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            if (mode != DetailScreenMode.View) {
                Button(
                    onClick = { /* Handle image selection */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (feedItem.imageUrl != null) "Change Image" else "Add Image")
                }
            }
        }

        item {
            // Tags
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(feedItem.tags) { tag ->
                    SuggestionChip(
                        onClick = { },
                        label = { Text(tag) }
                    )
                }
            }
        }

        if (mode == DetailScreenMode.View) {
            item {
                // Metadata
                Text(
                    text = "Created: ${feedItem.createdAt}",
                    style = MaterialTheme.typography.h3,
                    color = MaterialTheme.colors.onSurface
                )
            }
        }
    }
}