package com.tuyet.smartflashcard.data

import android.content.Context
import com.tuyet.smartflashcard.model.Flashcard
import org.json.JSONArray
import org.json.JSONObject

class FlashcardStorage(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAllCards(): MutableList<Flashcard> {
        if (!prefs.getBoolean(KEY_INITIALIZED, false)) {
            val defaultCards = createDefaultCards()
            saveAllCards(defaultCards)
            prefs.edit().putBoolean(KEY_INITIALIZED, true).apply()
            return defaultCards
        }

        val jsonString = prefs.getString(KEY_FLASHCARDS, "[]") ?: "[]"
        val cards = mutableListOf<Flashcard>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                cards.add(
                    Flashcard(
                        id = obj.optString("id"),
                        englishWord = obj.optString("englishWord"),
                        phonetic = obj.optString("phonetic"),
                        meaningVi = obj.optString("meaningVi"),
                        example = obj.optString("example"),
                        topic = obj.optString("topic"),
                        isMastered = obj.optBoolean("isMastered", false)
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return cards
    }

    fun saveAllCards(cards: List<Flashcard>) {
        val jsonArray = JSONArray()
        for (card in cards) {
            val obj = JSONObject().apply {
                put("id", card.id)
                put("englishWord", card.englishWord)
                put("phonetic", card.phonetic)
                put("meaningVi", card.meaningVi)
                put("example", card.example)
                put("topic", card.topic)
                put("isMastered", card.isMastered)
            }
            jsonArray.put(obj)
        }
        prefs.edit()
            .putString(KEY_FLASHCARDS, jsonArray.toString())
            .putBoolean(KEY_INITIALIZED, true)
            .apply()
    }

    fun addCard(card: Flashcard) {
        val cards = getAllCards()
        cards.add(0, card)
        saveAllCards(cards)
    }

    fun updateCard(updatedCard: Flashcard) {
        val cards = getAllCards()
        val index = cards.indexOfFirst { it.id == updatedCard.id }
        if (index != -1) {
            cards[index] = updatedCard
            saveAllCards(cards)
        }
    }

    fun deleteCard(cardId: String) {
        val cards = getAllCards()
        val filtered = cards.filter { it.id != cardId }
        saveAllCards(filtered)
    }

    private fun createDefaultCards(): MutableList<Flashcard> {
        return mutableListOf(
            // Chủ đề 1: Giao tiếp (5 từ)
            Flashcard(
                id = "1",
                englishWord = "Collaborate",
                phonetic = "/kəˈlæb.ə.reɪt/",
                meaningVi = "Hợp tác, cộng tác",
                example = "Our teams collaborate closely on this project.\n(Các nhóm của chúng tôi hợp tác chặt chẽ trong dự án này.)",
                topic = TOPIC_COMMUNICATION,
                isMastered = false
            ),
            Flashcard(
                id = "2",
                englishWord = "Persuade",
                phonetic = "/pəˈsweɪd/",
                meaningVi = "Thuyết phục",
                example = "She tried to persuade him to join the meeting.\n(Cô ấy đã cố gắng thuyết phục anh ấy tham gia cuộc họp.)",
                topic = TOPIC_COMMUNICATION,
                isMastered = false
            ),
            Flashcard(
                id = "3",
                englishWord = "Appreciate",
                phonetic = "/əˈpriː.ʃi.eɪt/",
                meaningVi = "Trân trọng, cảm kích",
                example = "I really appreciate your timely support.\n(Tôi thực sự cảm kích sự hỗ trợ kịp thời của bạn.)",
                topic = TOPIC_COMMUNICATION,
                isMastered = false
            ),
            Flashcard(
                id = "4",
                englishWord = "Clarify",
                phonetic = "/ˈklær.ɪ.faɪ/",
                meaningVi = "Làm rõ, giải thích rõ",
                example = "Could you clarify the main requirement?\n(Bạn có thể làm rõ yêu cầu chính được không?)",
                topic = TOPIC_COMMUNICATION,
                isMastered = false
            ),
            Flashcard(
                id = "5",
                englishWord = "Negotiate",
                phonetic = "/nəˈɡəʊ.ʃi.eɪt/",
                meaningVi = "Đàm phán, thương lượng",
                example = "Both sides agreed to negotiate the contract terms.\n(Hai bên đã đồng ý đàm phán các điều khoản hợp đồng.)",
                topic = TOPIC_COMMUNICATION,
                isMastered = false
            ),

            // Chủ đề 2: Công nghệ (5 từ)
            Flashcard(
                id = "6",
                englishWord = "Algorithm",
                phonetic = "/ˈæl.ɡə.rɪ.ðəm/",
                meaningVi = "Thuật toán",
                example = "This sorting algorithm improves app performance.\n(Thuật toán sắp xếp này cải thiện hiệu năng ứng dụng.)",
                topic = TOPIC_TECHNOLOGY,
                isMastered = false
            ),
            Flashcard(
                id = "7",
                englishWord = "Database",
                phonetic = "/ˈdeɪ.tə.beɪs/",
                meaningVi = "Cơ sở dữ liệu",
                example = "User profiles are stored safely in the database.\n(Hồ sơ người dùng được lưu trữ an toàn trong cơ sở dữ liệu.)",
                topic = TOPIC_TECHNOLOGY,
                isMastered = false
            ),
            Flashcard(
                id = "8",
                englishWord = "Interface",
                phonetic = "/ˈɪn.tə.feɪs/",
                meaningVi = "Giao diện",
                example = "The mobile app has a clean and modern interface.\n(Ứng dụng di động có giao diện gọn gàng và hiện đại.)",
                topic = TOPIC_TECHNOLOGY,
                isMastered = false
            ),
            Flashcard(
                id = "9",
                englishWord = "Encrypt",
                phonetic = "/ɪnˈkrɪpt/",
                meaningVi = "Mã hóa",
                example = "We encrypt sensitive data before sending it.\n(Chúng tôi mã hóa dữ liệu nhạy cảm trước khi gửi đi.)",
                topic = TOPIC_TECHNOLOGY,
                isMastered = false
            ),
            Flashcard(
                id = "10",
                englishWord = "Synchronize",
                phonetic = "/ˈsɪŋ.krə.naɪz/",
                meaningVi = "Đồng bộ hóa",
                example = "Your flashcards synchronize across devices automatically.\n(Thẻ ghi nhớ của bạn tự động đồng bộ giữa các thiết bị.)",
                topic = TOPIC_TECHNOLOGY,
                isMastered = false
            ),

            // Chủ đề 3: Đời sống (5 từ)
            Flashcard(
                id = "11",
                englishWord = "Routine",
                phonetic = "/ruːˈtiːn/",
                meaningVi = "Thói quen hằng ngày",
                example = "Reading for 15 minutes is part of my daily routine.\n(Đọc sách 15 phút là một phần thói quen hằng ngày của tôi.)",
                topic = TOPIC_LIFE,
                isMastered = false
            ),
            Flashcard(
                id = "12",
                englishWord = "Nutritious",
                phonetic = "/njuːˈtrɪʃ.əs/",
                meaningVi = "Giàu dinh dưỡng",
                example = "A nutritious breakfast gives you energy for the day.\n(Bữa sáng giàu dinh dưỡng mang lại năng lượng cho cả ngày.)",
                topic = TOPIC_LIFE,
                isMastered = false
            ),
            Flashcard(
                id = "13",
                englishWord = "Relaxation",
                phonetic = "/ˌriː.lækˈseɪ.ʃən/",
                meaningVi = "Sự thư giãn",
                example = "Listening to soft music helps with relaxation.\n(Nghe nhạc nhẹ giúp thư giãn tinh thần.)",
                topic = TOPIC_LIFE,
                isMastered = false
            ),
            Flashcard(
                id = "14",
                englishWord = "Convenient",
                phonetic = "/kənˈviː.ni.ənt/",
                meaningVi = "Thuận tiện, tiện lợi",
                example = "Learning vocabulary on a phone is very convenient.\n(Học từ vựng trên điện thoại rất thuận tiện.)",
                topic = TOPIC_LIFE,
                isMastered = false
            ),
            Flashcard(
                id = "15",
                englishWord = "Sustainable",
                phonetic = "/səˈsteɪ.nə.bəl/",
                meaningVi = "Bền vững",
                example = "Using reusable bags supports a sustainable lifestyle.\n(Dùng túi tái sử dụng giúp ủng hộ lối sống bền vững.)",
                topic = TOPIC_LIFE,
                isMastered = false
            )
        )
    }

    companion object {
        private const val PREFS_NAME = "smart_flashcard_prefs"
        private const val KEY_FLASHCARDS = "flashcards_json"
        private const val KEY_INITIALIZED = "is_initialized"

        const val TOPIC_COMMUNICATION = "Giao tiếp"
        const val TOPIC_TECHNOLOGY = "Công nghệ"
        const val TOPIC_LIFE = "Đời sống"
    }
}
