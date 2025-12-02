package com.example.flags

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.flags.ui.theme.FlagsTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val currentLanguageCode = Locale.getDefault().language
        val flagUrl = getFlagUrlForLanguage(currentLanguageCode)

        setContent {
            FlagsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FlagScreen(flagUrl)
                }
            }
        }
    }
}

fun getFlagUrlForLanguage(languageCode: String): String {
    return when (languageCode) {
        "uk" -> "https://flagcdn.com/w1280/ua.png"
        "en" -> "https://flagcdn.com/w1280/gb.png"
        "es" -> "https://flagcdn.com/w1280/es.png"
        else -> "https://flagcdn.com/w1280/un.png"
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun FlagScreen(imageUrl: String) {
    GlideImage(
        model = imageUrl,
        contentDescription = "Flag for current language",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Fit,
    )
}

object FlagsTheme {
    @Composable
    operator fun invoke(content: @Composable () -> Unit) {
        MaterialTheme(content = content)
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    FlagsTheme {
        FlagScreen(getFlagUrlForLanguage("uk"))
    }
}