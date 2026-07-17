package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.BookingMessage
import com.example.ui.PortfolioViewModel
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.CardBackground
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DividerGold
import com.example.ui.theme.Espresso
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.Obsidian
import com.example.ui.theme.OffWhite
import com.example.ui.theme.WarmGray
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                PortfolioApp()
            }
        }
    }
}

enum class PortfolioTab(val label: String, val icon: ImageVector) {
    HOME("HOME", Icons.Default.Star),
    BIO("BIO", Icons.Default.Info),
    SOUNDS("SOUNDS", Icons.Default.MusicNote),
    RELEASES("RELEASES", Icons.Default.Album),
    BOOKING("BOOKING", Icons.Default.Book)
}

@Composable
fun PortfolioApp(viewModel: PortfolioViewModel = viewModel()) {
    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(PortfolioTab.HOME) }

    // Bottom and Top Safe area handling
    val statusBarPadding = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
    val navBarPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Obsidian,
        bottomBar = {
            // High-end custom gold-themed navigation bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Obsidian)
                    .padding(bottom = navBarPadding)
            ) {
                HorizontalDivider(color = DividerGold, thickness = 1.dp)
                TabRow(
                    selectedTabIndex = selectedTab.ordinal,
                    containerColor = Obsidian,
                    contentColor = ChampagneGold,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab.ordinal]),
                            color = ChampagneGold,
                            height = 3.dp
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    PortfolioTab.values().forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label,
                                    tint = if (selectedTab == tab) ChampagneGold else WarmGray,
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                            text = {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selectedTab == tab) OffWhite else WarmGray,
                                    fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.Normal,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("nav_tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = statusBarPadding,
                    bottom = innerPadding.calculateBottomPadding()
                )
        ) {
            // Elegant Branded Top Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "OFFICIAL PORTAL",
                        style = MaterialTheme.typography.labelMedium,
                        color = ChampagneGold,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 4.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Juwoon A.S",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 24.sp
                        ),
                        color = OffWhite,
                        letterSpacing = (-0.5).sp
                    )
                }
                
                // Top Action Shortcut
                OutlinedButton(
                    onClick = { selectedTab = PortfolioTab.BOOKING },
                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ChampagneGold),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Text(
                        text = "BOOK NOW",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            HorizontalDivider(color = Color(0x1AFFFFFF), thickness = 1.dp)

            // Responsive Screen Swapping Viewport
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Obsidian)
            ) {
                when (selectedTab) {
                    PortfolioTab.HOME -> HomeScreen(viewModel, onNavigateToBooking = { selectedTab = PortfolioTab.BOOKING })
                    PortfolioTab.BIO -> BiographyScreen()
                    PortfolioTab.SOUNDS -> InstrumentSynthScreen(viewModel)
                    PortfolioTab.RELEASES -> DiscographyScreen(viewModel)
                    PortfolioTab.BOOKING -> BookingScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(viewModel: PortfolioViewModel, onNavigateToBooking: () -> Unit) {
    val context = LocalContext.current
    var isSimulatedPlaying by remember { mutableStateOf(false) }
    var mockAudioProgress by remember { mutableStateOf(0.35f) }
    
    // Simple mock heights list for audio bars
    val visualizerBars = remember { mutableStateListOf(0.2f, 0.4f, 0.8f, 0.3f, 0.6f, 0.9f, 0.5f, 0.7f, 0.4f, 0.2f) }

    LaunchedEffect(isSimulatedPlaying) {
        if (isSimulatedPlaying) {
            while (isSimulatedPlaying) {
                delay(120)
                mockAudioProgress += 0.005f
                if (mockAudioProgress >= 1f) {
                    mockAudioProgress = 0f
                    isSimulatedPlaying = false
                }
                for (i in visualizerBars.indices) {
                    visualizerBars[i] = (0.15f + Math.random().toFloat() * 0.8f)
                }
            }
        } else {
            // Settle down bars to short flat state
            for (i in visualizerBars.indices) {
                visualizerBars[i] = 0.15f
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Hero Image Card Banner (Editorial Aesthetic)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(40.dp))
            ) {
                // Background image loaded locally from generated assets
                Image(
                    painter = painterResource(id = R.drawable.img_hero_banner_1784266822523),
                    contentDescription = "Juwoon Stage Lights Banner",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                // Linear dark overlay gradient
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Obsidian.copy(alpha = 0.3f),
                                    Color.Transparent,
                                    Obsidian.copy(alpha = 0.95f)
                                )
                            )
                        )
                )
                // Overlay text content in bottom-left
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    verticalArrangement = Arrangement.Bottom
                ) {
                    // Gold accent line
                    Box(
                        modifier = Modifier
                            .width(48.dp)
                            .height(1.dp)
                            .background(ChampagneGold)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Music Never",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 38.sp,
                            lineHeight = 42.sp
                        ),
                        color = OffWhite
                    )
                    Text(
                        text = "Die.",
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Bold,
                            fontSize = 38.sp,
                            lineHeight = 42.sp
                        ),
                        color = ChampagneGold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Folk-modern fusion with the soulful echo of the Dootara.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmGray,
                        modifier = Modifier.widthIn(max = 240.dp),
                        lineHeight = 18.sp
                    )
                }
            }
        }

        // Stats Milestone Row (Editorial Grid Layout)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val stats = listOf(
                    Triple("Shows", "100+", "shows"),
                    Triple("Awards", "05", "awards"),
                    Triple("Tracks", "12", "tracks")
                )
                stats.forEach { (label, value, tag) ->
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(Espresso, RoundedCornerShape(24.dp))
                            .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp))
                            .padding(horizontal = 14.dp, vertical = 16.dp)
                    ) {
                        Text(
                            text = label.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmGray,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = value,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                fontSize = 20.sp
                            ),
                            color = ChampagneGold
                        )
                    }
                }
            }
        }

        // Immersive Player Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = Espresso),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(CardBackground)
                                .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Album,
                                contentDescription = "Song Album Cover",
                                tint = ChampagneGold,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Ako Abar Ubhoti Sua",
                                style = MaterialTheme.typography.titleMedium,
                                color = OffWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Juwoon A.S. • Single Release",
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmGray,
                                maxLines = 1
                            )
                        }
                        IconButton(
                            onClick = { isSimulatedPlaying = !isSimulatedPlaying }
                        ) {
                            Icon(
                                imageVector = if (isSimulatedPlaying) Icons.Filled.VolumeUp else Icons.Default.PlayArrow,
                                contentDescription = if (isSimulatedPlaying) "Pause Preview" else "Play Preview",
                                tint = ChampagneGold,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Audio visualizer bars
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(28.dp)
                            .padding(horizontal = 4.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        visualizerBars.forEach { heightMultiplier ->
                            val barHeight by animateFloatAsState(
                                targetValue = heightMultiplier,
                                animationSpec = tween(120)
                            )
                            Box(
                                modifier = Modifier
                                    .width(6.dp)
                                    .fillMaxHeight(barHeight)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(ChampagneGold.copy(alpha = 0.5f), ChampagneGold)
                                        )
                                    )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Lyrics preview snippet
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Obsidian.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                            .border(BorderStroke(1.dp, Color(0x08FFFFFF)), RoundedCornerShape(12.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "PREVIEW LYRICS",
                            style = MaterialTheme.typography.labelMedium,
                            color = ChampagneGold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isSimulatedPlaying) {
                                "Ako abar ubhoti sua... moromobor ubohi jua...\nHeuuj herua ei baator duli, tumiye amak thoba akuli..."
                            } else {
                                "Tap play button to start audio visualization loop & preview phonetic lyrics."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = OffWhite,
                            fontStyle = FontStyle.Italic,
                            lineHeight = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Action trigger rows
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://open.spotify.com"))
                                context.startActivity(intent)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ChampagneGold),
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("LISTEN ON SPOTIFY", color = Obsidian, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        }
                        OutlinedButton(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=_HQCRcCinaU"))
                                context.startActivity(intent)
                            },
                            border = BorderStroke(1.dp, ChampagneGold),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = ChampagneGold),
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("WATCH YOUTUBE", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        }
                    }
                }
            }
        }

        // Milestones Title
        item {
            Text(
                text = "CAREER MILESTONES",
                style = MaterialTheme.typography.titleMedium,
                color = ChampagneGold,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Interactive Milestones
        items(
            listOf(
                MilestoneItem("01", "Indian Idol & India's Got Talent", "Selected participant representing the acoustic spirit of Assam on grand national reality stages."),
                MilestoneItem("02", "All Assam Awards Winner", "Recognized with official titles for outstanding achievements in traditional folk and modern vocal excellence."),
                MilestoneItem("03", "100+ Live Concerts Headlined", "Major headline acts across Durga Puja, Spring Festival Bihu, and multi-state cultural events.")
            )
        ) { milestone ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CardBackground, RoundedCornerShape(24.dp))
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp))
                    .padding(20.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = milestone.id,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic
                    ),
                    color = ChampagneGold,
                    modifier = Modifier.width(44.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = milestone.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = OffWhite,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = milestone.desc,
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmGray
                    )
                }
            }
        }

        // As Featured On
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "AS FEATURED ON",
                    style = MaterialTheme.typography.labelMedium,
                    color = ChampagneGold,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("News Live", "Prag News", "DY365", "ND24", "NE Live").forEach { brand ->
                        Box(
                            modifier = Modifier
                                .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(16.dp))
                                .background(Espresso)
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = brand,
                                style = MaterialTheme.typography.labelMedium,
                                color = OffWhite.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Editorial Footer
        item {
            EditorialFooter()
        }
    }
}

data class MilestoneItem(val id: String, val title: String, val desc: String)

@Composable
fun BiographyScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "THE JOURNEY OF AVISHRUTI",
                style = MaterialTheme.typography.titleMedium,
                color = ChampagneGold,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }

        // Portrait Image Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(40.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_artist_profile_1784266809878),
                    contentDescription = "Juwoon Portrait",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Obsidian.copy(alpha = 0.95f))
                            )
                        )
                )
                Text(
                    text = "A V I S H R U T I   S A R M A",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = ChampagneGold,
                        letterSpacing = 4.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(24.dp)
                )
            }
        }

        // Narrative
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Espresso),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Rooted Folk, Soaring Vocals",
                        style = MaterialTheme.typography.titleMedium,
                        color = ChampagneGold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Beginning her journey at the tender age of 5 in 2012, Avishruti Sarma (professionally known as Juwoon A.S.) was guided and shaped by her childhood music teacher. Based in Golaghat, Assam, she represents a rising generation of Indian musicians fusing deep tribal roots with modern synth, cajon, and piano orchestration.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = OffWhite,
                        lineHeight = 22.sp
                    )
                }
            }
        }

        // Highlight signature skill
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MusicNote,
                            contentDescription = "Signature Sound Icon",
                            tint = ChampagneGold,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "SIGNATURE FEAT",
                            style = MaterialTheme.typography.labelLarge,
                            color = ChampagneGold,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "\" The rare and powerful ability to play the traditional Assamese folk Dootara lute and sing simultaneously, weaving ancestral roots into a global melodic tapestry. \"",
                        style = MaterialTheme.typography.bodyLarge,
                        fontStyle = FontStyle.Italic,
                        color = OffWhite,
                        lineHeight = 22.sp
                    )
                }
            }
        }

        // Editorial Footer
        item {
            EditorialFooter()
        }
    }
}

data class InstrumentItem(val name: String, val iconRes: Int, val description: String)

@Composable
fun InstrumentSynthScreen(viewModel: PortfolioViewModel) {
    val playingInstrument by viewModel.playingInstrument.collectAsStateWithLifecycle()

    val instruments = listOf(
        InstrumentItem("Dootara", R.drawable.ic_launcher_foreground, "A traditional Assamese plucked string lute. Rich woody acoustic tone."),
        InstrumentItem("Guitar", R.drawable.ic_launcher_foreground, "Modern acoustic 6-string chordal accompany."),
        InstrumentItem("Piano", R.drawable.ic_launcher_foreground, "Grand keyboard keys with ambient harmonic decay."),
        InstrumentItem("Cajon", R.drawable.ic_launcher_foreground, "Wooden box percussion representing the earthy low-end beat."),
        InstrumentItem("Ukulele", R.drawable.ic_launcher_foreground, "Small, bright, soprano plucked acoustic vibes."),
        InstrumentItem("Tanpura", R.drawable.ic_launcher_foreground, "Ancient classical Indian continuous chord drone wrapper."),
        InstrumentItem("Harmonium", R.drawable.ic_launcher_foreground, "Warm bellows-driven brass reed keyboard organ sound."),
        InstrumentItem("Percussion", R.drawable.ic_launcher_foreground, "High crisp accent snaps and block hits.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "INTERACTIVE INSTRUMENT BOARD",
            style = MaterialTheme.typography.titleMedium,
            color = ChampagneGold,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Text(
            text = "Tap on any instrument to synthesize its acoustically engineered sound frequency live in real-time.",
            style = MaterialTheme.typography.bodyMedium,
            color = WarmGray,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(instruments) { instrument ->
                val isPlaying = playingInstrument == instrument.name
                val borderCol by animateColorAsState(
                    targetValue = if (isPlaying) ChampagneGold else Color(0x0DFFFFFF),
                    animationSpec = tween(150)
                )
                val scaleGlow by animateFloatAsState(
                    targetValue = if (isPlaying) 1.04f else 1.0f
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .offset(y = if (isPlaying) (-2).dp else 0.dp)
                        .border(BorderStroke(1.dp, borderCol), RoundedCornerShape(24.dp))
                        .clickable { viewModel.playInstrumentSound(instrument.name) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isPlaying) Espresso else CardBackground
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(if (isPlaying) ChampagneGold else Espresso)
                                .border(BorderStroke(1.dp, Color(0x1AFFFFFF)), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.VolumeUp else Icons.Filled.MusicNote,
                                contentDescription = instrument.name,
                                tint = if (isPlaying) Obsidian else ChampagneGold,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = instrument.name,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic
                            ),
                            color = if (isPlaying) ChampagneGold else OffWhite,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = instrument.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmGray,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (isPlaying) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "NOW SOUNDING",
                                style = MaterialTheme.typography.labelMedium,
                                color = AntiqueGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Editorial Footer below the grid
        EditorialFooter()
    }
}

data class ReleaseItem(
    val title: String,
    val year: String,
    val type: String,
    val youtubeUrl: String,
    val lyrics: String,
    val translation: String
)

@Composable
fun DiscographyScreen(viewModel: PortfolioViewModel) {
    val context = LocalContext.current
    var expandedLyricsTitle by remember { mutableStateOf<String?>(null) }

    val releases = listOf(
        ReleaseItem(
            "Ako Abar Ubhoti Sua",
            "2025",
            "Romantic Single",
            "https://www.youtube.com/watch?v=_HQCRcCinaU",
            "Ako abar ubhoti sua...\nMoromobor ubohi jua...\nHeuuj herua ei baator duli,\nTumiye amak thoba akuli.\nJonakor pohorot hahi jola,\nBukur majot morom baha...",
            "Turn back and look at me once more...\nLet our love overflow and soar...\nThis dust of green lost paths,\nYou will cradle me warm in your embrace.\nUnder moonlight, smiles kindle,\nIn my heart, love makes its nest..."
        ),
        ReleaseItem(
            "Hyaline Jiyali",
            "2023",
            "Romantic Fusion",
            "https://www.youtube.com/watch?v=mRC0n6NU8F8",
            "Hyaline jiyali borokhunor din...\nAkaxor bukut nilaboron kshin...\nTumar suwonit goli pore mon,\nSuboli khujat kamona bikhon...",
            "Hyaline daughter, rainy days...\nA thin shade of blue in the sky's chest...\nWith your touch, my mind dissolves,\nIn wanting to grasp, desire unfolds..."
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "LATEST MUSIC RELEASES",
            style = MaterialTheme.typography.titleMedium,
            color = ChampagneGold,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {
            items(releases) { release ->
                val isExpanded = expandedLyricsTitle == release.title

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = release.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic
                                    ),
                                    color = ChampagneGold,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${release.type} • ${release.year}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = WarmGray
                                )
                            }
                            IconButton(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(release.youtubeUrl))
                                    context.startActivity(intent)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Watch Video on YouTube",
                                    tint = ChampagneGold,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    expandedLyricsTitle = if (isExpanded) null else release.title
                                },
                                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = ChampagneGold),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.weight(1f).height(44.dp)
                            ) {
                                Text(
                                    text = if (isExpanded) "HIDE LYRICS" else "SHOW LYRICS",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                            }
                            Button(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(release.youtubeUrl))
                                    context.startActivity(intent)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Espresso),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.weight(1f).height(44.dp)
                            ) {
                                Text("WATCH VIDEO", color = ChampagneGold, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                            }
                        }

                        // Collapsible Lyrics segment
                        AnimatedVisibility(
                            visible = isExpanded,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 12.dp)
                                    .background(Obsidian, RoundedCornerShape(12.dp))
                                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = "ASSAMESE ROMANIZED LYRICS",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ChampagneGold,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = release.lyrics,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OffWhite,
                                    fontStyle = FontStyle.Italic,
                                    lineHeight = 20.sp
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "ENGLISH TRANSLATION",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ChampagneGold,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = release.translation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OffWhite,
                                    lineHeight = 20.sp
                                )
                            }
                        }
                    }
                }
            }

            // Editorial Footer
            item {
                EditorialFooter()
            }
        }
    }
}

@Composable
fun BookingScreen(viewModel: PortfolioViewModel) {
    val context = LocalContext.current
    val name by viewModel.contactName.collectAsStateWithLifecycle()
    val email by viewModel.contactEmail.collectAsStateWithLifecycle()
    val message by viewModel.contactMessage.collectAsStateWithLifecycle()
    val isSubmitting by viewModel.isSubmitting.collectAsStateWithLifecycle()
    val success by viewModel.submissionSuccess.collectAsStateWithLifecycle()
    val errorMsg by viewModel.errorMessage.collectAsStateWithLifecycle()

    val logs by viewModel.sentMessages.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "START A PROJECT / INQUIRY",
                style = MaterialTheme.typography.titleMedium,
                color = ChampagneGold,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Text(
                text = "Get in touch for professional concerts, festivals, commercial collaborations, and vocal recordings.",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmGray,
                modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
            )
        }

        // Action icons for Call / Email / WhatsApp
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Email button
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp))
                        .clickable {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:avishrutisarmamusic@gmail.com")
                                putExtra(Intent.EXTRA_SUBJECT, "Booking Inquiry for Juwoon A.S.")
                            }
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast
                                    .makeText(context, "No email client found", Toast.LENGTH_SHORT)
                                    .show()
                            }
                        },
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email",
                            tint = ChampagneGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Email Booking",
                            style = MaterialTheme.typography.labelLarge,
                            color = OffWhite,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Click to write",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmGray
                        )
                    }
                }

                // WhatsApp button
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp))
                        .clickable {
                            val msg = "Hello Juwoon, I would like to inquire about booking your musical performance."
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://api.whatsapp.com/send?phone=918638540765&text=${Uri.encode(msg)}")
                            )
                            context.startActivity(intent)
                        },
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.Send,
                            contentDescription = "WhatsApp",
                            tint = ChampagneGold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "WhatsApp Direct",
                            style = MaterialTheme.typography.labelLarge,
                            color = OffWhite,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "+91 86385 40765",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmGray
                        )
                    }
                }
            }
        }

        // Form Title
        item {
            Text(
                text = "SEND A SECURE INQUIRY FORM",
                style = MaterialTheme.typography.labelLarge,
                color = ChampagneGold,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        // Error Banner
        if (errorMsg != null) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF421D1D)),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = errorMsg ?: "",
                        color = Color.Red,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        // Success Banner
        if (success) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Espresso),
                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Success",
                            tint = ChampagneGold,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Booking inquiry saved locally!",
                                color = OffWhite,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "A permanent client copy is saved below for review.",
                                color = WarmGray,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                        IconButton(onClick = { viewModel.dismissSuccess() }) {
                            Text("OK", color = ChampagneGold, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Form Fields
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Espresso),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // Name Field
                    OutlinedTextField(
                        value = name,
                        onValueChange = { viewModel.updateName(it) },
                        label = { Text("Your Name") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ChampagneGold,
                            unfocusedBorderColor = Color(0x1AFFFFFF),
                            focusedTextColor = OffWhite,
                            unfocusedTextColor = OffWhite,
                            focusedLabelColor = ChampagneGold,
                            unfocusedLabelColor = WarmGray
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("booking_name_input")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Email Field
                    OutlinedTextField(
                        value = email,
                        onValueChange = { viewModel.updateEmail(it) },
                        label = { Text("Email Address") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ChampagneGold,
                            unfocusedBorderColor = Color(0x1AFFFFFF),
                            focusedTextColor = OffWhite,
                            unfocusedTextColor = OffWhite,
                            focusedLabelColor = ChampagneGold,
                            unfocusedLabelColor = WarmGray
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth().testTag("booking_email_input")
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Message Field
                    OutlinedTextField(
                        value = message,
                        onValueChange = { viewModel.updateMessage(it) },
                        label = { Text("Performance & Date Details") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ChampagneGold,
                            unfocusedBorderColor = Color(0x1AFFFFFF),
                            focusedTextColor = OffWhite,
                            unfocusedTextColor = OffWhite,
                            focusedLabelColor = ChampagneGold,
                            unfocusedLabelColor = WarmGray
                        ),
                        shape = RoundedCornerShape(16.dp),
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("booking_message_input")
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = { viewModel.sendBooking() },
                        enabled = !isSubmitting,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ChampagneGold,
                            disabledContainerColor = ChampagneGold.copy(alpha = 0.4f)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("booking_submit")
                    ) {
                        Text(
                            text = if (isSubmitting) "SAVING INQUIRY..." else "SUBMIT LOCAL SECURE COPY",
                            color = Obsidian,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                    }
                }
            }
        }

        // Local Persistence log section
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SENT BOOKINGS LOG (${logs.size})",
                    style = MaterialTheme.typography.labelLarge,
                    color = ChampagneGold,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                if (logs.isNotEmpty()) {
                    Text(
                        text = "CLEAR LOGS",
                        color = Color.Red,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { viewModel.clearAllBookingLogs() }
                    )
                }
            }
        }

        if (logs.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp))
                        .background(CardBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No booking requests made yet. Complete the form above to save your first permanent entry.",
                        color = WarmGray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } else {
            items(logs) { log ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(BorderStroke(1.dp, Color(0x0DFFFFFF)), RoundedCornerShape(24.dp)),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = log.name,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = FontFamily.Serif,
                                        fontStyle = FontStyle.Italic
                                    ),
                                    color = OffWhite,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .background(ChampagneGold.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = log.status,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = ChampagneGold,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = log.email,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmGray
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = log.message,
                                style = MaterialTheme.typography.bodyLarge,
                                color = OffWhite
                             )
                            Spacer(modifier = Modifier.height(6.dp))
                            val dateString = java.text.DateFormat.getDateTimeInstance()
                                .format(java.util.Date(log.timestamp))
                            Text(
                                text = "Saved: $dateString",
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmGray
                            )
                        }
                        IconButton(
                            onClick = { viewModel.deleteBookingLog(log.id) }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete log entry",
                                tint = Color.Red.copy(alpha = 0.7f),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        // Editorial Footer
        item {
            EditorialFooter()
        }
    }
}

@Composable
fun EditorialFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 28.dp, bottom = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color(0x0DFFFFFF))
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "GOLAGHAT, ASSAM",
                style = MaterialTheme.typography.labelMedium,
                color = WarmGray,
                letterSpacing = 2.sp
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "IG",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmGray,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "YT",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmGray,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "SP",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmGray,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
