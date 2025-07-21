import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import kotlinx.coroutines.*

/**
 * 翻译服务类
 * 首先尝试从 definitions.json 文件中查找单词定义
 * 如果找不到，则使用免费的公共翻译 API
 */
class TranslationService {
    private val definitions: Map<String, String>

    init {
        // 加载 definitions.json
        val definitionsJsonString = try {
            val inputStream = this::class.java.getResourceAsStream("/definitions.json")
            inputStream?.bufferedReader()?.use { it.readText() } ?: "{}"
        } catch (e: Exception) {
            println("无法读取 definitions.json 文件: ${e.message}")
            "{}"
        }

        val definitionsJsonElement = Json.parseToJsonElement(definitionsJsonString)
        definitions = definitionsJsonElement.jsonObject.mapValues { (_, value) ->
            value.jsonPrimitive.content
        }

        println("已加载 ${definitions.size} 个单词释义")
    }

    /**
     * 获取单词的翻译/定义
     * @param word 要翻译的单词
     * @return 格式化的定义字符串，格式为 "WORD": "definition"
     */
    suspend fun getTranslation(word: String): String {
        val upperWord = word.uppercase()

        // 首先尝试从本地 definitions.json 查找
        definitions[upperWord]?.let { definition ->
            return "\"$upperWord\": \"$definition\""
        }

        // 如果本地找不到，使用免费翻译 API
        return try {
            val translation = translateWithFreeAPI(word)
            "\"$upperWord\": \"$translation\""
        } catch (e: Exception) {
            println("翻译 API 调用失败: ${e.message}")
            "\"$upperWord\": \"翻译失败\""
        }
    }

    /**
     * 使用免费的翻译 API 进行翻译
     * 这里使用 MyMemory 翻译 API，它是免费的且无需 API key
     * 在线翻译时将单词转换为小写以提高翻译准确性
     */
    private suspend fun translateWithFreeAPI(word: String): String = withContext(Dispatchers.IO) {
        try {
            // 将单词转换为小写进行在线翻译
            val lowercaseWord = word.lowercase()
            val encodedWord = URLEncoder.encode(lowercaseWord, "UTF-8")
            val urlString = "https://api.mymemory.translated.net/get?q=$encodedWord&langpair=en|zh"

            val url = URL(urlString)
            val connection = url.openConnection() as HttpURLConnection

            connection.apply {
                requestMethod = "GET"
                connectTimeout = 5000
                readTimeout = 10000
                setRequestProperty("User-Agent", "AnagramSolver/1.0")
            }

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val response = connection.inputStream.bufferedReader().use { it.readText() }
                parseTranslationResponse(response, lowercaseWord)
            } else {
                "网络请求失败 (HTTP $responseCode)"
            }
        } catch (e: Exception) {
            "翻译失败: ${e.message}"
        }
    }

    /**
     * 解析翻译 API 的响应
     */
    private fun parseTranslationResponse(response: String, originalWord: String): String {
        return try {
            val json = Json.parseToJsonElement(response).jsonObject
            val responseData = json["responseData"]?.jsonObject
            val translatedText = responseData?.get("translatedText")?.jsonPrimitive?.content

            if (!translatedText.isNullOrBlank() && translatedText != originalWord) {
                // 检查翻译结果是否仍然是英文
                if (isEnglishText(translatedText)) {
                    "未找到翻译"
                } else {
                    "n. $translatedText"
                }
            } else {
                "未找到翻译"
            }
        } catch (_: Exception) {
            "解析翻译结果失败"
        }
    }

    /**
     * 检查文本是否主要是英文
     * 简单的启发式方法：如果文本主要由英文字母组成，则认为是英文
     */
    private fun isEnglishText(text: String): Boolean {
        val englishChars = text.count { it.isLetter() && it.code < 128 }
        val totalChars = text.count { it.isLetter() }
        return totalChars > 0 && (englishChars.toDouble() / totalChars) > 0.7
    }
    /**
     * 检查单词是否在本地词典中
     */
    fun isInLocalDictionary(word: String): Boolean {
        return definitions.containsKey(word.uppercase())
    }

    /**
     * 获取本地词典中的单词数量
     */
    fun getLocalDictionarySize(): Int {
        return definitions.size
    }
}
