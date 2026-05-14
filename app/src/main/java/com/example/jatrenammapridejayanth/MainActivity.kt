package com.example.jatrenammapridejayanth

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.jatrenammapridejayanth.ui.theme.*
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            JatreTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {

    var selectedTab by remember {
        mutableStateOf(0)
    }

    Scaffold(

        containerColor = BackgroundColor,

        bottomBar = {

            NavigationBar(

                containerColor = CardWhite,

                tonalElevation = 10.dp

            ) {

                val items = listOf(
                    "Home",
                    "Map",
                    "Lost",
                    "AI",
                    "Safety"
                )

                val icons = listOf(
                    Icons.Default.Home,
                    Icons.Default.LocationOn,
                    Icons.Default.Warning,
                    Icons.Default.SmartToy,
                    Icons.Default.Security
                )

                items.forEachIndexed { index, item ->

                    NavigationBarItem(

                        selected = selectedTab == index,

                        onClick = {
                            selectedTab = index
                        },

                        icon = {

                            Icon(
                                imageVector = icons[index],
                                contentDescription = item
                            )
                        },

                        label = {
                            Text(item)
                        },

                        colors = NavigationBarItemDefaults.colors(

                            selectedIconColor = CardWhite,

                            selectedTextColor = PrimaryPurple,

                            indicatorColor = PrimaryPurple,

                            unselectedIconColor = GrayText,

                            unselectedTextColor = GrayText
                        )
                    )
                }
            }
        }

    ) { padding ->

        Box(

            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(padding)

        ) {

            when (selectedTab) {

                0 -> HomeScreen(
                    onNavigate = {
                        selectedTab = it
                    }
                )

                1 -> MapScreen()

                2 -> LostFoundScreen()

                3 -> AIScreen()

                4 -> SafetyScreen()
            }
        }
    }
}

@Composable
fun HomeScreen(
    onNavigate: (Int) -> Unit
) {

    val coroutineScope = rememberCoroutineScope()

    val listState = rememberLazyListState()

    val events = listOf(

        Triple(
            "Rathotsava",
            "4:00 PM",
            "Temple Celebration"
        ),

        Triple(
            "Music Festival",
            "6:00 PM",
            "Village Music Event"
        ),

        Triple(
            "Traditional Dance",
            "7:30 PM",
            "Cultural Programs"
        )
    )

    LazyColumn(

        state = listState,

        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)

    ) {

        item {

            Text(
                text = "Jatre – Namma Pride",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "AI Powered Festival Management",
                color = GrayText,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                PrimaryPurple,
                                PurpleSecondary
                            )
                        )
                    )

            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "LIVE NOW",
                        color = RoyalGold,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Rathotsava Celebration",
                        color = CardWhite,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Experience Karnataka Culture",
                        color = CardWhite
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(

                        onClick = {},

                        colors = ButtonDefaults.buttonColors(
                            containerColor = RoyalGold
                        ),

                        shape = RoundedCornerShape(16.dp)

                    ) {

                        Text(
                            text = "Explore Festival",
                            color = DarkText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Quick Access",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                QuickCard(
                    "📍",
                    "Festival Map"
                ) {
                    onNavigate(1)
                }

                QuickCard(
                    "🎉",
                    "Events"
                ) {

                    coroutineScope.launch {

                        listState.animateScrollToItem(1)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                QuickCard(
                    "🔍",
                    "Lost & Found"
                ) {
                    onNavigate(2)
                }

                QuickCard(
                    "🛡",
                    "Safety"
                ) {
                    onNavigate(4)
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Today's Events",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        items(events) { event ->

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),

                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor = CardWhite
                )

            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = event.first,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = DarkText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = event.second,
                        color = PrimaryPurple,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = event.third,
                        color = GrayText
                    )
                }
            }
        }
    }
}
@Composable
fun MapScreen() {

    val templeLocation = LatLng(12.7209, 77.2810)

    val cameraPositionState = rememberCameraPositionState {

        position = CameraPosition.fromLatLngZoom(
            templeLocation,
            15f
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {

        GoogleMap(

            modifier = Modifier.fillMaxSize(),

            cameraPositionState = cameraPositionState

        ) {

            Marker(
                state = MarkerState(
                    position = LatLng(12.7209, 77.2810)
                ),
                title = "Chamundeshwari Temple",
                snippet = "Main Rathotsava Area",
                icon = BitmapDescriptorFactory.defaultMarker(
                    BitmapDescriptorFactory.HUE_ORANGE
                )
            )

            Marker(
                state = MarkerState(
                    position = LatLng(12.7215, 77.2820)
                ),
                title = "Parking Area",
                snippet = "Near Government Hospital",
                icon = BitmapDescriptorFactory.defaultMarker(
                    BitmapDescriptorFactory.HUE_BLUE
                )
            )

            Marker(
                state = MarkerState(
                    position = LatLng(12.7220, 77.2805)
                ),
                title = "Food Stalls",
                snippet = "Outside High School Ground",
                icon = BitmapDescriptorFactory.defaultMarker(
                    BitmapDescriptorFactory.HUE_GREEN
                )
            )

            Marker(
                state = MarkerState(
                    position = LatLng(12.7200, 77.2795)
                ),
                title = "Police Station",
                snippet = "Festival Entrance",
                icon = BitmapDescriptorFactory.defaultMarker(
                    BitmapDescriptorFactory.HUE_RED
                )
            )

            Marker(
                state = MarkerState(
                    position = LatLng(12.7228, 77.2818)
                ),
                title = "Games Area",
                snippet = "High School Ground",
                icon = BitmapDescriptorFactory.defaultMarker(
                    BitmapDescriptorFactory.HUE_VIOLET
                )
            )
        }

        Card(

            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.TopEnd),

            colors = CardDefaults.cardColors(
                containerColor = CardWhite
            ),

            shape = RoundedCornerShape(16.dp)

        ) {

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = "Festival Guide",
                    color = DarkText,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("🟠 Temple", color = DarkText)
                Text("🔵 Parking", color = DarkText)
                Text("🟢 Food Stalls", color = DarkText)
                Text("🔴 Police", color = DarkText)
                Text("🟣 Games", color = DarkText)
            }
        }
    }
}

@Composable
fun LostFoundScreen() {

    var reports by remember {

        mutableStateOf(

            mutableListOf(
                "Missing Wallet - Near Temple"
            )
        )
    }

    var text by remember {
        mutableStateOf("")
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        Text(
            text = "Lost & Found",
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = text,

            onValueChange = {
                text = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {
                Text("Report Lost Item")
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(

            onClick = {

                if (text.isNotEmpty()) {

                    reports.add(text)

                    text = ""
                }
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryPurple
            )

        ) {

            Text(
                "Submit Report",
                color = CardWhite
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        reports.forEach { item ->

            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),

                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor = CardWhite
                )

            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = item,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(

                        onClick = {},

                        colors = ButtonDefaults.buttonColors(
                            containerColor = SuccessGreen
                        )

                    ) {

                        Text(
                            "Pending",
                            color = CardWhite
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AIScreen() {

    var question by remember {
        mutableStateOf("")
    }

    var answer by remember {
        mutableStateOf(
            "Ask anything about the festival..."
        )
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)

    ) {

        Text(
            text = "AI Cultural Guide",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Smart festival assistant powered by AI",
            color = GrayText
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(

            value = question,

            onValueChange = {
                question = it
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(20.dp),

            label = {
                Text("Ask about festival")
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                answer = when {

                    question.contains("karaga", true) -> {
                        "Karaga is one of Karnataka's oldest cultural festivals celebrated with traditional rituals and processions."
                    }

                    question.contains("parking", true) -> {
                        "Parking is available near Government Hospital and High School Ground."
                    }

                    question.contains("temple", true) -> {
                        "Chamundeshwari Temple hosts the main Rathotsava celebration at 4 PM."
                    }

                    question.contains("food", true) -> {
                        "Food stalls are available outside the High School Ground."
                    }

                    question.contains("games", true) -> {
                        "Festival games and activities are conducted in the High School Ground."
                    }

                    question.contains("police", true) -> {
                        "Police help center is near the festival entrance."
                    }

                    question.contains("events", true) -> {
                        "Today's main events are Rathotsava, Music Festival, and Traditional Dance."
                    }

                    question.contains("hello", true) -> {
                        "Hello! Welcome to Jatre – Namma Pride Festival."
                    }

                    else -> {
                        "Sorry, I couldn't understand. Please ask about parking, temple, food, games, police, or events."
                    }
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryPurple
            )

        ) {

            Text(
                text = "Ask AI",
                color = CardWhite,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardWhite
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )

        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "AI Response",
                    fontWeight = FontWeight.Bold,
                    color = PrimaryPurple,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = answer,
                    color = DarkText,
                    fontSize = 16.sp
                )
            }
        }
    }
}
@Composable
fun SafetyScreen() {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        Text(
            text = "Safety & Emergency",
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = PrimaryPurple
            )

        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    "Emergency Number: 112",
                    color = CardWhite
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Medical Camp: Temple North Gate",
                    color = CardWhite
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Police Booth: Main Entrance",
                    color = CardWhite
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Parking Area: School Ground",
                    color = CardWhite
                )
            }
        }
    }
}

@Composable
fun QuickCard(
    icon: String,
    title: String,
    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .width(160.dp)
            .height(120.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(26.dp),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = CardWhite
        )

    ) {

        Box(

            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            CardWhite,
                            BackgroundColor
                        )
                    )
                )

        ) {

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),

                verticalArrangement = Arrangement.Center,

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Card(

                    shape = RoundedCornerShape(18.dp),

                    colors = CardDefaults.cardColors(
                        containerColor = PrimaryPurple
                    )

                ) {

                    Box(
                        modifier = Modifier.size(50.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = icon,
                            fontSize = 24.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    color = DarkText,
                    fontSize = 16.sp
                )
            }
        }
    }
}
