package com.example.ui.screens

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    
    val faqs = listOf(
        "Apa itu Fatty Liver?" to "Fatty liver atau perlemakan hati adalah kondisi medis dimana lemak menumpuk secara berlebihan di dalam sel-sel hati.",
        "Apa penyebab utama Fatty Liver?" to "Penyebab utamanya bervariasi, termasuk obesitas, resistensi insulin, tingginya kadar gula darah, dan tingginya kadar lemak (trigliserida) dalam darah.",
        "Apakah Fatty Liver berbahaya?" to "Jika dibiarkan, fatty liver dapat berkembang menjadi peradangan hati (steatohepatitis), jaringan parut (sirosis), bahkan gagal hati atau kanker hati.",
        "Bagaimana cara mengetahui jika saya memiliki Fatty Liver?" to "Gejala awalnya seringkali tidak terasa. Diagnosis pasti memerlukan pemeriksaan medis seperti tes fungsi hati, USG, atau biopsi hati. Anda bisa mencoba deteksi mandiri risiko pada aplikasi ini.",
        "Apakah Fatty Liver bisa disembuhkan?" to "Ya, pada tahap awal. Dengan perubahan gaya hidup, diet sehat, penurunan berat badan, dan olahraga teratur, perlemakan hati bisa membaik.",
        "Makanan apa yang harus dihindari penderita Fatty Liver?" to "Hindari makanan tinggi gula tambahan, karbohidrat olahan (seperti roti putih), daging merah berlemak, makanan gorengan, dan alkohol.",
        "Apakah olahraga efektif untuk Fatty Liver?" to "Sangat efektif. Olahraga membantu mengurangi lemak di seluruh tubuh, termasuk di hati. Lakukan setidaknya 150 menit olahraga intensitas sedang setiap minggu."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Halo, Sobat Feli!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Mari pantau kesehatan liver Anda",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            AsyncImage(
                model = "https://lh3.googleusercontent.com/d/1FCk2O4u1kyGQr4-Q1p3A18JXWiGoTnP4",
                contentDescription = "Logo SiFeli",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
        }

        // Quick Action / Banner
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Cek Risiko Anda",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Deteksi dini fatty liver hanya dalam 2 menit.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { navController.navigate("deteksi") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text("Mulai Deteksi", fontWeight = FontWeight.Bold)
                    }
                }
                Icon(
                    imageVector = Icons.Default.MonitorHeart,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        // Latest Education
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Artikel Terbaru",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                TextButton(onClick = { navController.navigate("edukasi") }) {
                    Text("Lihat Semua")
                }
            }
            
            // Large Article
            ArticleCard(
                title = "Mengenal Apa Itu Fatty Liver",
                summary = "Fatty liver atau perlemakan hati adalah kondisi medis dimana lemak menumpuk...",
                imgUrl = "https://images.unsplash.com/photo-1576086213369-97a306d36557?auto=format&fit=crop&q=80&w=400",
                onClick = {
                    val encodedTitle = Uri.encode("Mengenal Apa Itu Fatty Liver")
                    val encodedImg = Uri.encode("https://images.unsplash.com/photo-1576086213369-97a306d36557?auto=format&fit=crop&q=80&w=400")
                    navController.navigate("edukasi_detail/$encodedTitle/$encodedImg")
                }
            )

            // Small Grid (3 items)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SmallArticleCard(
                    modifier = Modifier.weight(1f),
                    title = "Cara Mencegah",
                    imgUrl = "https://images.unsplash.com/photo-1505576399279-565b52d4ac71?auto=format&fit=crop&q=80&w=200",
                    onClick = {
                        val title = Uri.encode("Cara Mencegah Perlemakan Hati")
                        val img = Uri.encode("https://images.unsplash.com/photo-1505576399279-565b52d4ac71?auto=format&fit=crop&q=80&w=400")
                        navController.navigate("edukasi_detail/$title/$img")
                    }
                )
                SmallArticleCard(
                    modifier = Modifier.weight(1f),
                    title = "Diet Sehat",
                    imgUrl = "https://images.unsplash.com/photo-1490645935967-10de6ba17061?auto=format&fit=crop&q=80&w=200",
                    onClick = {
                        val title = Uri.encode("Diet Sehat")
                        val img = Uri.encode("https://images.unsplash.com/photo-1490645935967-10de6ba17061?auto=format&fit=crop&q=80&w=400")
                        navController.navigate("edukasi_detail/$title/$img")
                    }
                )
                SmallArticleCard(
                    modifier = Modifier.weight(1f),
                    title = "Olahraga",
                    imgUrl = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&q=80&w=200",
                    onClick = {
                        val title = Uri.encode("Olahraga Rutin")
                        val img = Uri.encode("https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&q=80&w=400")
                        navController.navigate("edukasi_detail/$title/$img")
                    }
                )
            }
        }

        // FAQ Section
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "Pertanyaan Umum (FAQ)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            faqs.forEach { (question, answer) ->
                FaqAccordionItem(question = question, answer = answer)
            }
        }
    }
}

@Composable
fun FaqAccordionItem(question: String, answer: String) {
    var expanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (expanded) 180f else 0f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = question,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation)
                )
            }
            AnimatedVisibility(visible = expanded) {
                Text(
                    text = answer,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
    }
}

@Composable
fun SmallArticleCard(modifier: Modifier = Modifier, title: String, imgUrl: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(140.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            AsyncImage(
                model = imgUrl,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun DeteksiScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Deteksi Mandiri",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Jawab pertanyaan berikut untuk mengetahui tingkat risiko fatty liver Anda. Ini bukan diagnosis medis.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                QuestionItem(question = "1. Apakah Anda sering mengonsumsi makanan tinggi gula atau lemak?", options = listOf("Sering", "Kadang-kadang", "Jarang"))
                QuestionItem(question = "2. Apakah Anda jarang berolahraga?", options = listOf("Ya, jarang", "Kadang berolahraga", "Rutin berolahraga"))
                QuestionItem(question = "3. Apakah Anda memiliki riwayat diabetes atau kolesterol tinggi?", options = listOf("Ya", "Tidak Tahu", "Tidak"))
            }
        }

        Button(
            onClick = { /* Submit dummy */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Lihat Hasil Deteksi")
        }
    }
}

@Composable
fun QuestionItem(question: String, options: List<String>) {
    var selectedOption by remember { mutableStateOf(options[0]) }
    Column {
        Text(text = question, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 8.dp))
        options.forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { selectedOption = option }) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { selectedOption = option }
                )
                Text(text = option, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

data class EdukasiData(val title: String, val img: String)

@Composable
fun EdukasiScreen(navController: NavController) {
    val articles = listOf(
        EdukasiData("Mengenal Apa Itu Fatty Liver", "https://images.unsplash.com/photo-1576086213369-97a306d36557?auto=format&fit=crop&q=80&w=400"),
        EdukasiData("Cara Mencegah Perlemakan Hati", "https://images.unsplash.com/photo-1505576399279-565b52d4ac71?auto=format&fit=crop&q=80&w=400"),
        EdukasiData("Diet Sehat untuk Penderita Fatty Liver", "https://images.unsplash.com/photo-1490645935967-10de6ba17061?auto=format&fit=crop&q=80&w=400"),
        EdukasiData("Pentingnya Olahraga Rutin", "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?auto=format&fit=crop&q=80&w=400"),
        EdukasiData("Mitos dan Fakta Seputar Kesehatan Hati", "https://images.unsplash.com/photo-1584036561566-baf8f5f1b144?auto=format&fit=crop&q=80&w=400")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Portal Edukasi",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        items(articles) { data ->
            ArticleCard(
                title = data.title,
                summary = "Temukan informasi lengkap mengenai ${data.title} beserta tips yang berguna untuk kesehatan Anda...",
                imgUrl = data.img,
                onClick = {
                    val encodedTitle = Uri.encode(data.title)
                    val encodedImg = Uri.encode(data.img)
                    navController.navigate("edukasi_detail/$encodedTitle/$encodedImg")
                }
            )
        }
    }
}

@Composable
fun ArticleCard(title: String, summary: String, imgUrl: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            AsyncImage(
                model = imgUrl,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun EdukasiDetailScreen(navController: NavController, title: String, imgUrl: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        IconButton(onClick = { navController.popBackStack() }, modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Dipublikasikan: 24 Okt 2026",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        AsyncImage(
            model = imgUrl,
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(12.dp))
        )
        Text(
            text = "Fatty liver atau perlemakan hati adalah kondisi dimana sel-sel hati menumpuk lemak berlebihan. Pada kondisi normal, hati memang mengandung sedikit lemak. Namun jika lemak melebihi 5-10% dari berat hati, maka hal itu disebut penyakit perlemakan hati.\n\n" +
                   "Ada dua jenis utama:\n1. Nonalcoholic Fatty Liver Disease (NAFLD): Tipe yang tidak terkait dengan alkohol.\n2. Alcoholic Fatty Liver Disease: Tipe yang diakibatkan oleh konsumsi alkohol berlebih.\n\n" +
                   "Gejala awal seringkali tidak terasa, itulah pentingnya melakukan deteksi mandiri dan menjaga pola makan. Artikel ini merupakan simulasi data dummy untuk kebutuhan edukasi di SiFeli.",
            style = MaterialTheme.typography.bodyLarge,
            lineHeight = 24.sp
        )
    }
}

@Composable
fun LainnyaModalContent(navController: NavController, onDismiss: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Menu Lainnya",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        MenuListItem(icon = Icons.Outlined.HelpOutline, title = "FAQ", subtitle = "Pertanyaan yang sering diajukan", onClick = { onDismiss(); navController.navigate("faq") })
        MenuListItem(icon = Icons.Outlined.Campaign, title = "Pengumuman", subtitle = "Informasi komunitas dan mitra", onClick = { onDismiss(); navController.navigate("pengumuman") })
        MenuListItem(icon = Icons.Outlined.Person, title = "Profil Founder", subtitle = "Mengenal tim di balik SiFeli", onClick = { onDismiss(); navController.navigate("profil") })
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun MenuListItem(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun FaqScreen(navController: NavController) {
    val faqs = listOf(
        "Apa itu aplikasi SiFeli?" to "SiFeli (Sistem Informasi Fatty Liver) adalah aplikasi yang membantu Anda melakukan deteksi mandiri serta memberikan edukasi kesehatan hati.",
        "Apakah hasil deteksi mandiri bersifat medis?" to "Tidak. Hasil deteksi hanyalah sebagai panduan awal. Silakan konsultasi ke dokter untuk diagnosis medis.",
        "Bagaimana cara membaca artikel edukasi?" to "Anda dapat membuka menu Edukasi dan memilih artikel yang tersedia untuk membaca tips dan info terkait."
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
            }
            Text("FAQ (Pertanyaan Umum)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(faqs) { (q, a) ->
                FaqAccordionItem(question = q, answer = a)
            }
        }
    }
}

@Composable
fun PengumumanScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
            }
            Text("Pengumuman", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Rencana Pengembangan Komunitas", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Kami berencana untuk membuka sesi diskusi bulanan secara daring dengan para ahli kesehatan. Nantikan jadwal lengkapnya di sini!", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Kerjasama Mitra Klinik", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("SiFeli kini bekerja sama dengan beberapa klinik lokal untuk mempermudah rujukan cek darah lengkap. Info pendaftaran akan segera dirilis.", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun ProfilScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(8.dp)) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
            }
            Text("Profil Founder", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = "https://lh3.googleusercontent.com/d/1_kaBZwh6D7x-eigzy2Z1ESmxZTcle1Y6",
                contentDescription = "Dr. dr. Syifa Mustika, Sp.PD, KGEH, FINASIM",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(60.dp))
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Dr. dr. Syifa Mustika,\nSp.PD, KGEH, FINASIM", 
                style = MaterialTheme.typography.titleLarge, 
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Founder SiFeli", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Dr. dr. Syifa Mustika, Sp.PD, KGEH, FINASIM merupakan seorang dokter spesialis penyakit dalam dan konsultan gastroenterohepatologi yang berdedikasi tinggi dalam meningkatkan kesadaran masyarakat mengenai pentingnya kesehatan hati, khususnya terkait Fatty Liver (perlemakan hati). Beliau menginisiasi SiFeli untuk memberikan edukasi serta kemudahan deteksi dini risiko perlemakan hati di Indonesia.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}
