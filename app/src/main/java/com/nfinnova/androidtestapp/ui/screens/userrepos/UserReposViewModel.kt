package com.nfinnova.androidtestapp.ui.screens.userrepos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nfinnova.androidtestapp.data.repository.github.GithubRepositoryInterface
import com.nfinnova.androidtestapp.domain.errors.AppError
import com.nfinnova.androidtestapp.domain.models.GithubRepo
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

sealed class UserReposEvent {

    data class NavigateToRepoDetails(
        val userName: String,
        val repoName: String
    ) : UserReposEvent()
}

@HiltViewModel
class UserReposViewModel @Inject constructor(
    private val githubRepository: GithubRepositoryInterface
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserReposUiState())
    val uiState: StateFlow<UserReposUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<UserReposEvent?>(replay = 0)
    val events: SharedFlow<UserReposEvent?> = _events.asSharedFlow()

    init {

        loadUserRepos("octocat")
    }

    private fun loadUserRepos(userName: String) {

        _uiState.update { it.copy(userName = userName) }

        viewModelScope.launch {
            githubRepository.getUserRepos(userName).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                repos = resource.data,
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                error = resource.error,
                                repos = emptyList()
                            )
                        }
                    }
                }
            }
        }
    }

    fun onUserRepoClicked(repo: GithubRepo) {

        _uiState.update { it.copy(selectedRepo = repo) }

        viewModelScope.launch {

            _events.emit(
                UserReposEvent.NavigateToRepoDetails(
                    userName = _uiState.value.userName,
                    repoName = repo.name
                )
            )
        }
    }

    fun onRefreshReposClicked() {
        val currentUserName = _uiState.value.userName
        if (currentUserName.isNotEmpty()) {
            loadUserRepos(currentUserName)
        }
    }

    fun onRetryClicked() {
        val currentUserName = _uiState.value.userName
        if (currentUserName.isNotEmpty()) {
            loadUserRepos(currentUserName)
        }
    }

    fun onUserChanged(userName: String) {

        if (userName != _uiState.value.userName) {

            _uiState.update {

                it.copy(
                    userName = userName,
                    repos = emptyList(),
                    error = null,
                    selectedRepo = null
                )
            }
        }
    }
}

data class UserReposUiState(
    val isLoading: Boolean = false,
    val repos: List<GithubRepo> = emptyList(),
    val error: AppError? = null,
    val userName: String = "",
    val selectedRepo: GithubRepo? = null
) {
    val hasRepos: Boolean
        get() = repos.isNotEmpty()

    val isEmpty: Boolean
        get() = !isLoading && repos.isEmpty() && error == null

    val hasError: Boolean
        get() = error != null

    val hasSelection: Boolean
        get() = selectedRepo != null
}
