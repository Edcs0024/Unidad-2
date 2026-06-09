package com.example.demo

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {

    private var currentLang = "es"

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(updateBaseContextLocale(newBase, currentLang))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.v(TAG, "onCreate Called")
        Toast.makeText(this, "onCreate Called", Toast.LENGTH_LONG).show()

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = colorResource(id = R.color.blue)
                ) {
                    ContentView(
                        onChangeLanguage = {
                            currentLang = if (currentLang == "es") "en" else "es"
                            setLocale(this@MainActivity, currentLang)
                            recreate()
                        },
                        onCloseApp = {
                            finishAffinity()
                        }
                    )
                }
            }
        }
    }
}

fun setLocale(context: Context, language: String) {
    val locale = when (language) {
        "es" -> Locale("es", "MX")
        "en" -> Locale("en", "GB")
        else -> Locale(language)
    }

    Locale.setDefault(locale)
    val config = Configuration(context.resources.configuration)
    config.setLocale(locale)

    @Suppress("DEPRECATION")
    context.resources.updateConfiguration(config, context.resources.displayMetrics)
}

fun updateBaseContextLocale(context: Context, language: String): Context {
    val locale = when (language) {
        "es" -> Locale("es", "MX")
        "en" -> Locale("en", "GB")
        else -> Locale(language)
    }

    Locale.setDefault(locale)
    val configuration = Configuration(context.resources.configuration)
    configuration.setLocale(locale)
    return context.createConfigurationContext(configuration)
}

@Composable
fun ContentView(
    onChangeLanguage: () -> Unit,
    onCloseApp: () -> Unit
) {
    val context = LocalContext.current

    var counter by rememberSaveable { mutableIntStateOf(0) }
    var searchText by remember { mutableStateOf("") }
    var selectedItem by rememberSaveable { mutableIntStateOf(0) }
    var menuExpanded by rememberSaveable { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.blue))
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, top = 20.dp, end = 16.dp, bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = { menuExpanded = true },
                        modifier = Modifier
                            .background(
                                color = Color.White.copy(alpha = 0.15f),
                                shape = MaterialTheme.shapes.medium
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Abrir menú",
                            tint = Color.White
                        )
                    }

                    TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        placeholder = {
                            Text(stringResource(R.string.app_name))
                        },
                        modifier = Modifier.weight(1f)
                    )

                    Button(onClick = { onChangeLanguage() }) {
                        Text("🌎")
                    }

                    IconButton(onClick = {
                        val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                        context.startActivity(intent)
                    }) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = "Idioma",
                            tint = Color.White
                        )
                    }
                }
            }

            item {
                Image(
                    painter = painterResource(id = R.drawable.imagen1),
                    contentDescription = "Imagen principal",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )
            }

            item {
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.botonp),
                        contentDescription = "Like",
                        modifier = Modifier.clickable { counter++ }
                    )
                }
            }

            item {
                Text(
                    text = "Likes: $counter",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }

            item {
                Image(
                    painter = painterResource(id = R.drawable.merrit),
                    contentDescription = "marca 1",
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(55.dp)
                )
            }

            item {
                Image(
                    painter = painterResource(id = R.drawable.subrosa),
                    contentDescription = "marca 2",
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(55.dp)
                )
            }

            item {
                Image(
                    painter = painterResource(id = R.drawable.eclat),
                    contentDescription = "marca 3",
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(55.dp)
                )
            }

            item {
                Text(
                    text = stringResource(R.string.titulo),
                    color = colorResource(id = R.color.orange),
                    fontSize = 22.sp
                )
            }

            item {
                Text(
                    text = stringResource(R.string.texto),
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        if (menuExpanded) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.35f))
                    .clickable { menuExpanded = false }
            )
        }

        Card(
            modifier = Modifier
                .fillMaxHeight()
                .width(260.dp)
                .align(Alignment.CenterStart)
                .offset(x = if (menuExpanded) 0.dp else (-270).dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Menú",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Black
                    )

                    IconButton(onClick = { menuExpanded = false }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar menú",
                            tint = Color.Black
                        )
                    }
                }

                MenuButton(
                    label = "WhatsApp",
                    icon = Icons.AutoMirrored.Filled.Send,
                    selected = selectedItem == 0,
                    onClick = {
                        selectedItem = 0
                        menuExpanded = false
                        val phone = "524490000000"
                        val url = "https://wa.me/$phone"
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    }
                )

                MenuButton(
                    label = "Instagram",
                    icon = Icons.Default.Share,
                    selected = selectedItem == 1,
                    onClick = {
                        selectedItem = 1
                        menuExpanded = false
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.instagram.com/")
                        )
                        context.startActivity(intent)
                    }
                )

                MenuButton(
                    label = "Sitio web",
                    icon = Icons.AutoMirrored.Filled.OpenInNew,
                    selected = selectedItem == 2,
                    onClick = {
                        selectedItem = 2
                        menuExpanded = false
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://developer.android.com/")
                        )
                        context.startActivity(intent)
                    }
                )

                MenuButton(
                    label = "Log out",
                    icon = Icons.Default.Close,
                    selected = selectedItem == 3,
                    onClick = {
                        selectedItem = 3
                        menuExpanded = false
                        onCloseApp()
                    }
                )
            }
        }

                MenuButton(
                    label = "WhatsApp",
                    icon = Icons.AutoMirrored.Filled.Send,
                    selected = selectedItem == 0,
                    onClick = {
                        selectedItem = 0
                        menuExpanded = false
                        val phone = "524490000000"
                        val url = "https://wa.me/$phone"
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    }
                )

                MenuButton(
                    label = "Instagram",
                    icon = Icons.Default.Share,
                    selected = selectedItem == 1,
                    onClick = {
                        selectedItem = 1
                        menuExpanded = false
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.instagram.com/")
                        )
                        context.startActivity(intent)
                    }
                )

                MenuButton(
                    label = "Sitio web",
                    icon = Icons.AutoMirrored.Filled.OpenInNew,
                    selected = selectedItem == 2,
                    onClick = {
                        selectedItem = 2
                        menuExpanded = false
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://developer.android.com/")
                        )
                        context.startActivity(intent)
                    }
                )
            }
        }

@Composable
fun MenuButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (selected) {
        Color(0xFFE8F0FE)
    } else {
        Color.Transparent
    }

    val contentColor = if (selected) {
        Color(0xFF1967D2)
    } else {
        Color.Black
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = backgroundColor,
                shape = MaterialTheme.shapes.large
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = contentColor,
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = label,
            color = contentColor,
            fontSize = 16.sp
        )
    }
}