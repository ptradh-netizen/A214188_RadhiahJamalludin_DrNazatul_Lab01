package com.example.a214188_radhiahjamalludin_drnazatul_lab01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a214188_radhiahjamalludin_drnazatul_lab01.ui.theme.A214188_RadhiahJamalludin_DrNazatul_Lab01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A214188_RadhiahJamalludin_DrNazatul_Lab01Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EduScreenSDG4(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun EduScreenSDG4(modifier: Modifier = Modifier) {
    // Menambah scrollState supaya skrin boleh di-scroll (terutamanya dalam landscape)
    val scrollState = rememberScrollState()
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4F8)) // KOD ASAL (BIRU CAIR)
            //.background(Color.Yellow) // KOD PERCUBAAN (KUNING)
            .verticalScroll(scrollState) // Membolehkan skrin di-scroll secara menegak
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // --- 1. HEADER ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
                //.background(Color.Red),

            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically //AlignmentRow
        ) {
            Column {
                Text(
                    text = "Welcome,",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Black
                )
                Text(
                    text = "Smart Learning",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
            
            Column(horizontalAlignment = Alignment.CenterHorizontally) {  //AlignmentColumn

                Image(
                    painter = painterResource(id = R.drawable.radh),
                    contentDescription = "Gambar Profil",
                    modifier = Modifier
                        .size(45.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Radhiah",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // --- 2. KAD PROMOSI ---
        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .fillMaxWidth()
                .height(80.dp)
                .background(Color.Blue, shape = RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center  //AlignmentBox, CenterStart, BottomEnd
        ) {
            Text(
                text = "Let's learn something new!",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium 
            )
            /*Text(
                text = "Comes joint us!",
                color = Color.White,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .align(Alignment.BottomEnd)

            )*/
        }

        // --- 3. SENARAI KURSUS ---
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Your Courses",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                fontWeight = FontWeight.Bold 
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Menggunakan imej daripada drawable
            val courses = listOf(
                CourseData("Java Basic", "Beginning", R.drawable.java),
                CourseData("Mobile Development", "Intermediate", R.drawable.android),
                CourseData("Cybersecurity Fundamentals", "Beginning", R.drawable.cyber2),
                CourseData("AI & Machine Learning", "Advanced", R.drawable.ai),
                CourseData("Cisco/Networking", "Intermediate", R.drawable.network)
            )

            courses.forEach { course ->
                CourseItem(course)
                Spacer(modifier = Modifier.height(6.dp))
            }
        }

        // Ruang sebelum footer
        Spacer(modifier = Modifier.height(32.dp))

        // --- 4. FOOTER ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Copyright @Smart Learning Corp",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
        }
    }
}

data class CourseData(
    val name: String,
    val level: String,
    val imageResId: Int
)

@Composable
fun CourseItem(course: CourseData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(10.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Imej Kursus daripada drawable dengan latar belakang neutral
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF0F4F8)), // Latar belakang kelabu cair yang neutral
            contentAlignment = Alignment.Center
        ) {
            /* KOD ASAL (MENYEBABKAN ERROR: Try catch is not supported around composable function)
            try {
                Image(
                    painter = painterResource(id = course.imageResId),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    contentScale = ContentScale.Crop
                )
            } catch (e: Exception) { }
            */

            Image(
                painter = painterResource(id = course.imageResId),
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = course.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Level : ${course.level}",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EduScreenPreview() {
    A214188_RadhiahJamalludin_DrNazatul_Lab01Theme {
        EduScreenSDG4()
    }
}
