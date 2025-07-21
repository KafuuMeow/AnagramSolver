import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive
class AnagramSolver {
    private val wordGroups: Map<String, List<String>>
    private val translationService: TranslationService

    init {
        // 加载word_groups.json
        val wordGroupsJsonString = try {
            val inputStream = this::class.java.getResourceAsStream("/word_groups.json")
            inputStream?.bufferedReader()?.use { it.readText() } ?: "{}"
        } catch (e: Exception) {
            println("无法读取word_groups.json文件: ${e.message}")
            "{}"
        }

        val jsonElement = Json.parseToJsonElement(wordGroupsJsonString)
        wordGroups = jsonElement.jsonObject.mapValues { (_, value) ->
            value.jsonArray.map { it.jsonPrimitive.content }
        }

        // 初始化翻译服务
        translationService = TranslationService()

        println("已加载 ${wordGroups.size} 个字母组合")
        println("翻译服务已初始化，本地词典包含 ${translationService.getLocalDictionarySize()} 个单词")
    }

    fun solve(scrambledLetters: String): List<String> {
        val sortedKey = scrambledLetters.lowercase().toCharArray().sorted().joinToString("")
        return wordGroups[sortedKey] ?: emptyList()
    }

    suspend fun getDefinition(word: String): String {
        return try {
            // 使用翻译服务获取定义，返回格式已经是 "WORD": "definition"
            val result = translationService.getTranslation(word)
            // 提取引号中的定义部分
            val definitionPart = result.substringAfter("\": \"").substringBeforeLast("\"")
            definitionPart
        } catch (_: Exception) {
            "获取释义失败"
        }
    }

    fun isInLocalDictionary(word: String): Boolean {
        return translationService.isInLocalDictionary(word)
    }
}

@Composable
fun WordDefinitionCard(
    word: String,
    anagramSolver: AnagramSolver
) {
    var definition by remember(word) { mutableStateOf("加载中...") }
    var isLoading by remember(word) { mutableStateOf(true) }
    val isLocal = remember(word) { anagramSolver.isInLocalDictionary(word) }

    LaunchedEffect(word) {
        definition = try {
            anagramSolver.getDefinition(word)
        } catch (_: Exception) {
            "获取释义失败"
        } finally {
            isLoading = false
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 2.dp,
        shape = RoundedCornerShape(8.dp),
        backgroundColor = if (isLocal) Color(0xFFE8F5E8) else Color(0xFFF0F8FF)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            // 左侧显示单词和来源标识
            Column(
                modifier = Modifier.weight(0.3f)
            ) {
                Text(
                    text = word.lowercase(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )

                Text(
                    text = if (isLocal) "📚 本地" else "🌐 在线",
                    fontSize = 12.sp,
                    color = if (isLocal) Color(0xFF2E7D32) else Color(0xFF1976D2),
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            // 右侧显示释义
            Box(
                modifier = Modifier
                    .weight(0.7f)
                    .padding(start = 12.dp)
            ) {
                if (isLoading) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = Color(0xFF2E7D32)
                        )
                        Text(
                            text = "加载中...",
                            fontSize = 14.sp,
                            color = Color(0xFF666666),
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                } else {
                    Text(
                        text = definition,
                        fontSize = 14.sp,
                        color = Color(0xFF555555),
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun App() {
    val anagramSolver = remember { AnagramSolver() }
    var inputText by remember { mutableStateOf("") }
    var results by remember { mutableStateOf<List<String>>(emptyList()) }
    var isSearching by remember { mutableStateOf(false) }
    var hasSearched by remember { mutableStateOf(false) }

    // 搜索函数
    val performSearch = {
        if (inputText.isNotBlank()) {
            isSearching = true
            results = anagramSolver.solve(inputText.trim())
            hasSearched = true
            isSearching = false
        }
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 标题
            Text(
                text = "字谜解算器",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "输入乱序字母，找出所有可能的单词",
                fontSize = 16.sp,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // 输入区域
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Text(
                        text = "输入乱序字母:",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = {
                                inputText = it
                                if (it.isBlank()) {
                                    hasSearched = false
                                    results = emptyList()
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 12.dp),
                            placeholder = { Text("例如: aairt, ohlel, ldorw") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                imeAction = ImeAction.Search
                            ),
                            keyboardActions = KeyboardActions(
                                onSearch = {
                                    performSearch()
                                }
                            ),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF2E7D32),
                                cursorColor = Color(0xFF2E7D32)
                            )
                        )

                        Button(
                            onClick = { performSearch() },
                            modifier = Modifier.height(56.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFF2E7D32)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            if (isSearching) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = "搜索",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }

            // 结果区域
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "搜索结果:",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )

                        if (results.isNotEmpty()) {
                            Text(
                                text = "找到 ${results.size} 个单词",
                                fontSize = 14.sp,
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    if (results.isEmpty() && hasSearched && !isSearching) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "😔",
                                    fontSize = 48.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )
                                Text(
                                    text = "未找到匹配的单词",
                                    fontSize = 16.sp,
                                    color = Color(0xFF666666),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "请尝试其他字母组合",
                                    fontSize = 14.sp,
                                    color = Color(0xFF999999),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else if (results.isEmpty() && !hasSearched) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "🔤",
                                    fontSize = 48.sp,
                                    modifier = Modifier.padding(bottom = 8.dp)
                                )
                                Text(
                                    text = "输入字母开始搜索",
                                    fontSize = 16.sp,
                                    color = Color(0xFF666666),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(results) { word ->
                                WordDefinitionCard(
                                    word = word,
                                    anagramSolver = anagramSolver
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "字谜解算器 - Anagram Solver"
    ) {
        App()
    }
}
