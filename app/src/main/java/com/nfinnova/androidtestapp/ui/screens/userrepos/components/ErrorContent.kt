package com.nfinnova.androidtestapp.ui.screens.userrepos.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nfinnova.androidtestapp.R
import com.nfinnova.androidtestapp.domain.errors.AppError
import com.nfinnova.androidtestapp.ui.theme.AndroidTestAppTheme

@Composable
fun ErrorContent(
    error: AppError,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = stringResource(R.string.error_occurred),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.error
        )

        Text(
            text = error.message,
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(
            onClick = onRetryClick
        ) {

            Text(text = stringResource(R.string.retry))
        }
    }
}

@Preview(showBackground = true, name = "Network Error")
@Composable
private fun ErrorContentNetworkPreview() {
    AndroidTestAppTheme {
        ErrorContent(
            error = AppError.ConnectivityError("No network connection"),
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "404 Error")
@Composable
private fun ErrorContent404Preview() {
    AndroidTestAppTheme {
        ErrorContent(
            error = AppError.HttpError(404, "Not Found"),
            onRetryClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Timeout Error")
@Composable
private fun ErrorContentTimeoutPreview() {
    AndroidTestAppTheme {
        ErrorContent(
            error = AppError.TimeoutError("Request timed out"),
            onRetryClick = {}
        )
    }
}
