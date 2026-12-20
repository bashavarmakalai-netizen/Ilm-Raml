package com.example.raml

import android.os.Bundle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { SandBackground { RamlApp() } } }
    }
}

private enum class AppLanguage(val label: String) {
    ENGLISH("English"), TAMIL("தமிழ்"), ARABIC("العربية")
}

private val HOUSE_NAMES = listOf(
    "Self and life", "Wealth and possessions", "Siblings and short journeys",
    "Home, parents and land", "Children and pleasure", "Health and daily work",
    "Marriage and partners", "Shared resources and transformation",
    "Long journeys and philosophy", "Career and public standing",
    "Friends and hopes", "Hidden matters and institutions",
    "First witness / auxiliary house", "Second witness / auxiliary house",
    "Judge", "Reconciler"
)

private val HOUSE_TA = listOf(
    "சுயம் மற்றும் வாழ்க்கை", "செல்வம் மற்றும் உடைமைகள்", "உடன்பிறப்புகள் மற்றும் குறுகிய பயணங்கள்",
    "வீடு, பெற்றோர் மற்றும் நிலம்", "குழந்தைகள் மற்றும் மகிழ்ச்சி", "உடல்நலம் மற்றும் அன்றாட வேலை",
    "திருமணம் மற்றும் கூட்டாளிகள்", "பகிர்ந்த வளங்கள் மற்றும் மாற்றம்",
    "நீண்ட பயணங்கள் மற்றும் தத்துவம்", "தொழில் மற்றும் பொது மதிப்பு",
    "நண்பர்கள் மற்றும் நம்பிக்கைகள்", "மறைந்தவை மற்றும் நிறுவனங்கள்",
    "முதல் சாட்சி / துணை வீடு", "இரண்டாம் சாட்சி / துணை வீடு", "நீதிபதி", "சமரசகர்"
)

private val HOUSE_AR = listOf(
    "النفس والحياة", "المال والممتلكات", "الإخوة والأسفار القصيرة",
    "البيت والوالدان والأرض", "الأطفال والسرور", "الصحة والعمل اليومي",
    "الزواج والشركاء", "الموارد المشتركة والتحول", "الأسفار البعيدة والفلسفة",
    "المهنة والمكانة العامة", "الأصدقاء والآمال", "الأمور الخفية والمؤسسات",
    "الشاهد الأول", "الشاهد الثاني", "الحَكَم", "المُصالِح"
)

private fun textFor(language: AppLanguage, en: String, ta: String, ar: String) =
    when (language) { AppLanguage.ENGLISH -> en; AppLanguage.TAMIL -> ta; AppLanguage.ARABIC -> ar }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RamlApp() {
    var language by remember { mutableStateOf(AppLanguage.ENGLISH) }
    var question by remember { mutableStateOf("") }
    var chart by remember { mutableStateOf<Chart?>(null) }
    var counts by remember { mutableStateOf(emptyList<Int>()) }
    var marks by remember { mutableStateOf(emptyList<androidx.compose.ui.geometry.Offset>()) }
    var aiResult by remember { mutableStateOf("") }
    var aiError by remember { mutableStateOf("") }
    var aiLoading by remember { mutableStateOf(false) }
    var savedReadings by remember { mutableStateOf(emptyList<String>()) }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) { savedReadings = RamlHistory.load(context) }
    val step = counts.size
    val mother = step / 4
    val line = step % 4
    val isArabic = language == AppLanguage.ARABIC

    LazyColumn(
        modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Ilm al-Raml Pro", style = MaterialTheme.typography.headlineMedium,
                    color = ink, fontWeight = FontWeight.Bold)
                Text("2.0", color = ink, fontWeight = FontWeight.Bold)
            }
            Text("Persian–Arabic traditional learning mode", color = ink,
                style = MaterialTheme.typography.bodySmall)
        }
        item {
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                AppLanguage.entries.forEachIndexed { i, lang ->
                    SegmentedButton(
                        selected = language == lang,
                        onClick = { language = lang },
                        shape = SegmentedButtonDefaults.itemShape(i, AppLanguage.entries.size)
                    ) { Text(lang.label) }
                }
            }
        }
        item {
            OutlinedTextField(
                value = question, onValueChange = { question = it },
                label = { Text(textFor(language, "Your question", "உங்கள் கேள்வி", "سؤالك")) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )
        }
        if (chart == null) {
            item {
                Text(textFor(language, "Draw the four Mother figures",
                    "நான்கு தாய் வடிவங்களையும் நீங்களே வரையுங்கள்",
                    "ارسم الأشكال الأربعة للأمهات بنفسك"),
                    style = MaterialTheme.typography.titleLarge, color = ink, fontWeight = FontWeight.Bold)
                Text(textFor(language,
                    "Tap the sand pad to place dots. Complete four rows for each Mother. The app derives the remaining chart; it will not randomly replace your Mothers.",
                    "மணல் பலகையைத் தொட்டு புள்ளிகளை இடுங்கள். ஒவ்வொரு தாய் வடிவத்திற்கும் நான்கு வரிசைகளை முடிக்கவும். மீதமுள்ள ஜாதக வடிவங்கள் தானாக கணக்கிடப்படும்.",
                    "اضغط على مساحة الرمل لوضع النقاط. أكمل أربعة أسطر لكل أم، ثم يُنشئ التطبيق بقية الهيئة تلقائياً."),
                    color = ink)
            }
            item {
                Text(
                    textFor(language, "Mother ${mother + 1} · ${listOf("Fire", "Air", "Water", "Earth")[line]} line · ${step + 1}/16",
                        "தாய் ${mother + 1} · ${listOf("நெருப்பு", "காற்று", "நீர்", "மண்")[line]} வரி · ${step + 1}/16",
                        "الأم ${mother + 1} · ${listOf("نار", "هواء", "ماء", "أرض")[line]} · ${step + 1}/16"),
                    color = ink, fontWeight = FontWeight.Bold
                )
            }
            item { SandPad(marks) { marks = marks + it } }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {
                        val next = counts + marks.size
                        marks = emptyList()
                        if (next.size == 16) {
                            val mothers = List(4) { i ->
                                figureFromCounts(next.subList(i * 4, i * 4 + 4))
                            }
                            chart = chartFromMothers(mothers)
                            counts = emptyList()
                        } else counts = next
                    }) { Text(textFor(language, "Complete line (${marks.size} dots)", "வரியை முடிக்கவும் (${marks.size})", "إكمال السطر (${marks.size})")) }
                    OutlinedButton(onClick = { marks = emptyList() }) {
                        Text(textFor(language, "Clear line", "அழி", "مسح"))
                    }
                }
            }
            item {
                Text(textFor(language, "Only the four Mothers are user-drawn. No random casting is offered.",
                    "முதல் நான்கு தாய் வடிவங்கள் மட்டுமே பயனரால் வரையப்படும். சீரற்ற கணிப்பு இல்லை.",
                    "الأمهات الأربع يرسمها المستخدم فقط. لا يوجد رمي عشوائي."),
                    color = ink, style = MaterialTheme.typography.bodySmall)
            }
        } else {
            val c = chart!!
            item {
                Text(textFor(language, "Generated 16-house chart", "உருவாக்கப்பட்ட 16 வீட்டு ஜாதகம்", "هيئة البيوت الستة عشر"),
                    style = MaterialTheme.typography.titleLarge, color = ink, fontWeight = FontWeight.Bold)
                ChartBoard(c)
            }
            item {
                Text(textFor(language, "Houses and figures", "வீடுகளும் வடிவங்களும்", "البيوت والأشكال"),
                    style = MaterialTheme.typography.titleLarge, color = ink)
            }
            itemsIndexed(c.allSixteen) { i, f ->
                val house = when (language) {
                    AppLanguage.ENGLISH -> HOUSE_NAMES[i]
                    AppLanguage.TAMIL -> HOUSE_TA[i]
                    AppLanguage.ARABIC -> HOUSE_AR[i]
                }
                FigureCard("${i + 1}. $house", f)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {
                        val snapshot = "Question: $question\nFigures: ${c.allSixteen.joinToString { it.id.toString() }}"
                        RamlHistory.save(context, snapshot)
                        savedReadings = RamlHistory.load(context)
                    }) { Text("Save reading") }
                    OutlinedButton(onClick = {
                        RamlHistory.clear(context)
                        savedReadings = emptyList()
                    }) { Text("Clear history") }
                }
                if (savedReadings.isNotEmpty()) {
                    Text("Saved readings (${savedReadings.size})", fontWeight = FontWeight.Bold, color = ink)
                    savedReadings.take(10).forEachIndexed { index, entry ->
                        Text("${index + 1}. $entry", color = ink, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                Text("Historical source notes", style = MaterialTheme.typography.titleLarge,
                    color = ink, fontWeight = FontWeight.Bold)
                Text("Wellcome Collection, MS Arabic 843, folio 39r (catalogue transcription; not yet collated against the manuscript image).",
                    color = ink, style = MaterialTheme.typography.bodySmall)
            }
            itemsIndexed(HistoricalHouseTopics.entries.take(2)) { _, topic ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("House ${topic.houseNumber}", fontWeight = FontWeight.Bold, color = ink)
                        Text(topic.arabicText.orEmpty(), color = ink)
                        Text(topic.cautiousEnglish.orEmpty(), color = ink)
                        Text("${topic.sourceId} · ${topic.folio} · ${topic.evidenceStatus}",
                            color = ink, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
            item {
                Text("Houses 3–12: no house descriptions have yet been transcribed from this manuscript passage. The app will not invent them.",
                    color = ink, style = MaterialTheme.typography.bodySmall)
            }
            item {
                Text(textFor(language, "AI interpretation", "AI விளக்கம்", "تفسير الذكاء الاصطناعي"),
                    style = MaterialTheme.typography.titleLarge, color = ink, fontWeight = FontWeight.Bold)
                Text("Send the question and all sixteen chart figures to your configured secure backend. The provider key remains on the server.", color = ink)
                Button(
                    enabled = !aiLoading && question.trim().length >= 3,
                    onClick = {
                        aiLoading = true
                        aiError = ""
                        aiResult = ""
                        scope.launch {
                            try {
                                aiResult = withContext(Dispatchers.IO) {
                                    RamlApi.interpret(question.trim(), language.name.lowercase().take(2), c.allSixteen.map { it.id })
                                }
                            } catch (e: Exception) {
                                aiError = e.message ?: "Could not contact the AI service. Check the backend URL and network."
                            } finally { aiLoading = false }
                        }
                    }
                ) { Text(if (aiLoading) "Interpreting…" else "Get AI interpretation") }
                if (aiError.isNotBlank()) Text(aiError, color = MaterialTheme.colorScheme.error)
                if (aiResult.isNotBlank()) {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f))) {
                        Text(aiResult, modifier = Modifier.padding(14.dp), color = ink)
                    }
                }
            }
            item {
                Button(onClick = {
                    chart = null; counts = emptyList(); marks = emptyList()
                    aiResult = ""; aiError = ""; question = ""
                }) { Text(textFor(language, "New reading", "புதிய வாசிப்பு", "قراءة جديدة")) }
            }
            item {
                Text("Traditional symbolic study; not scientifically validated advice.",
                    style = MaterialTheme.typography.bodySmall, color = ink)
            }
        }
    }
}
