package io.github.qmusic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import io.github.qmusic.ui.PolicyViewerScreen
import io.github.qmusic.ui.ProfileScreen
import io.github.qmusic.ui.theme.QMusicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QMusicTheme {
                QMusicApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun QMusicApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
    var showPrivacyPolicy by rememberSaveable { mutableStateOf(false) }
    var showUserAgreement by rememberSaveable { mutableStateOf(false) }

    when {
        showPrivacyPolicy -> {
            PolicyViewerScreen(
                title = stringResource(R.string.privacy_policy),
                assetFileName = "privacy_policy.html",
                onBackClick = { showPrivacyPolicy = false }
            )
        }
        showUserAgreement -> {
            PolicyViewerScreen(
                title = stringResource(R.string.user_agreement),
                assetFileName = "user_agreement.html",
                onBackClick = { showUserAgreement = false }
            )
        }
        else -> {
            NavigationSuiteScaffold(
                navigationSuiteItems = {
                    AppDestinations.entries.forEach {
                        item(
                            icon = {
                                Icon(
                                    it.icon,
                                    contentDescription = it.getLabel()
                                )
                            },
                            label = { Text(it.getLabel()) },
                            selected = it == currentDestination,
                            onClick = { currentDestination = it }
                        )
                    }
                }
            ) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    when (currentDestination) {
                        AppDestinations.HOME -> {
                            Greeting(
                                name = "Android",
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        AppDestinations.FAVORITES -> {
                            Greeting(
                                name = "Favorites",
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                        AppDestinations.PROFILE -> {
                            ProfileScreen(
                                onPrivacyPolicyClick = { showPrivacyPolicy = true },
                                onUserAgreementClick = { showUserAgreement = true },
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class AppDestinations(
    val labelResId: Int,
    val icon: ImageVector,
) {
    HOME(R.string.nav_home, Icons.Default.Home),
    FAVORITES(R.string.nav_favorites, Icons.Default.Favorite),
    PROFILE(R.string.nav_profile, Icons.Default.AccountBox);

    @Composable
    fun getLabel(): String = stringResource(labelResId)
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QMusicTheme {
        Greeting("Android")
    }
}