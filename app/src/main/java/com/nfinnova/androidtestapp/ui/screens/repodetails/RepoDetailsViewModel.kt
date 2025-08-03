package com.nfinnova.androidtestapp.ui.screens.repodetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nfinnova.androidtestapp.data.repository.github.GithubRepositoryInterface
import com.nfinnova.androidtestapp.domain.errors.AppError
import com.nfinnova.androidtestapp.domain.models.GithubRepoDetails
import com.nfinnova.androidtestapp.domain.models.GithubTag
import com.nfinnova.androidtestapp.domain.models.GithubUser
import com.nfinnova.androidtestapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class RepoDetailsEvent {
    object OnBackClicked : RepoDetailsEvent()
}

@HiltViewModel
class RepoDetailsViewModel @Inject constructor(
    private val githubRepository: GithubRepositoryInterface
) : ViewModel() {

    companion object {
        private const val MAXIMUM_TAGS_COUNT = 100
    }

    private val _uiState = MutableStateFlow(RepoDetailsUiState())
    val uiState: StateFlow<RepoDetailsUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<RepoDetailsEvent?>(replay = 0)
    val events: SharedFlow<RepoDetailsEvent?> = _events.asSharedFlow()

    fun loadRepoDetails(userName: String, repoName: String) {

        _uiState.update {
            it.copy(
                userName = userName,
                repoName = repoName,
                isLoading = true,
                error = null
            )
        }

        viewModelScope.launch {

            githubRepository.getUserDetails(userName).collect { userResource ->

                when (userResource) {

                    is Resource.Loading -> {
                        _uiState.update { currentState ->
                            currentState.copy(isLoading = true, error = null)
                        }
                    }

                    is Resource.Success -> {
                        _uiState.update { currentState ->
                            currentState.copy(user = userResource.data)
                        }
                        loadRepositoryDetails(userName, repoName)
                    }

                    is Resource.Error -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                error = userResource.error
                            )
                        }
                    }
                }
            }
        }
    }

    private fun loadRepositoryDetails(userName: String, repoName: String) {

        viewModelScope.launch {

            githubRepository.getRepoDetails(userName, repoName).collect { repoResource ->

                when (repoResource) {

                    is Resource.Loading -> {
                        // Keep the loading state
                    }

                    is Resource.Success -> {
                        _uiState.update { currentState ->
                            currentState.copy(repoDetails = repoResource.data)
                        }
                        loadRepositoryTags(userName, repoName)
                    }

                    is Resource.Error -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                error = repoResource.error
                            )
                        }
                    }
                }
            }
        }
    }

    private fun loadRepositoryTags(userName: String, repoName: String) {

        viewModelScope.launch {

            githubRepository.getRepoTags(userName, repoName, MAXIMUM_TAGS_COUNT).collect { tagsResource ->

                when (tagsResource) {

                    is Resource.Loading -> {
                        // Keep the loading state
                    }

                    is Resource.Success -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                tags = tagsResource.data,
                                error = null
                            )
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                error = tagsResource.error
                            )
                        }
                    }
                }
            }
        }
    }

    fun onRetryClicked() {
        val currentState = _uiState.value
        if (currentState.userName.isNotEmpty() && currentState.repoName.isNotEmpty()) {
            loadRepoDetails(currentState.userName, currentState.repoName)
        }
    }

    fun onBackClicked() {
        viewModelScope.launch {
            _events.emit(RepoDetailsEvent.OnBackClicked)
        }
    }
}

data class RepoDetailsUiState(
    val userName: String = "",
    val repoName: String = "",
    val isLoading: Boolean = false,
    val user: GithubUser? = null,
    val repoDetails: GithubRepoDetails? = null,
    val tags: List<GithubTag> = emptyList(),
    val error: AppError? = null
) {

    val hasError: Boolean
        get() = error != null

    val hasData: Boolean
        get() = user != null && repoDetails != null

    val hasTags: Boolean
        get() = tags.isNotEmpty()
}
