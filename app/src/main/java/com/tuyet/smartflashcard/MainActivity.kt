package com.tuyet.smartflashcard

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.tuyet.smartflashcard.data.FlashcardStorage
import com.tuyet.smartflashcard.databinding.ActivityMainBinding
import com.tuyet.smartflashcard.databinding.DialogAuthorInfoBinding
import com.tuyet.smartflashcard.model.Flashcard

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var storage: FlashcardStorage

    private var allCards: MutableList<Flashcard> = mutableListOf()
    private var filteredCards: MutableList<Flashcard> = mutableListOf()

    private var currentIndex: Int = 0
    private var selectedTopic: String = TOPIC_ALL
    private var onlyUnmastered: Boolean = false

    private var isShowingFront: Boolean = true
    private var isFlipping: Boolean = false
    private var activeAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        storage = FlashcardStorage(this)

        setupCardCameraDistance()
        setupListeners()
        loadCardsAndRefresh(resetIndex = true)
    }

    override fun onResume() {
        super.onResume()
        loadCardsAndRefresh(resetIndex = false)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_manage_cards -> {
                startActivity(Intent(this, ManageCardsActivity::class.java))
                true
            }
            R.id.action_author_info -> {
                showAuthorInfoDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupCardCameraDistance() {
        val scale = resources.displayMetrics.density
        val distance = 8000f * scale
        binding.cardFront.cameraDistance = distance
        binding.cardBack.cameraDistance = distance
    }

    private fun setupListeners() {
        binding.cardFront.setOnClickListener { flipCard() }
        binding.cardBack.setOnClickListener { flipCard() }

        binding.chipGroupTopic.setOnCheckedStateChangeListener { _, checkedIds ->
            val checkedId = checkedIds.firstOrNull()
            selectedTopic = when (checkedId) {
                R.id.chipCommunication -> FlashcardStorage.TOPIC_COMMUNICATION
                R.id.chipTechnology -> FlashcardStorage.TOPIC_TECHNOLOGY
                R.id.chipLife -> FlashcardStorage.TOPIC_LIFE
                else -> TOPIC_ALL
            }
            applyFilters(resetIndex = true)
        }

        binding.switchUnmastered.setOnCheckedChangeListener { _, isChecked ->
            onlyUnmastered = isChecked
            applyFilters(resetIndex = true)
        }

        binding.btnPrevious.setOnClickListener {
            if (filteredCards.isEmpty()) return@setOnClickListener
            currentIndex = if (currentIndex > 0) currentIndex - 1 else filteredCards.size - 1
            resetCardToFront()
            displayCurrentCard()
        }

        binding.btnNext.setOnClickListener {
            if (filteredCards.isEmpty()) return@setOnClickListener
            currentIndex = if (currentIndex < filteredCards.size - 1) currentIndex + 1 else 0
            resetCardToFront()
            displayCurrentCard()
        }

        binding.btnShuffle.setOnClickListener {
            if (filteredCards.size <= 1) return@setOnClickListener
            filteredCards.shuffle()
            currentIndex = 0
            resetCardToFront()
            displayCurrentCard()
            Toast.makeText(this, getString(R.string.msg_shuffled), Toast.LENGTH_SHORT).show()
        }

        binding.btnToggleMastered.setOnClickListener {
            if (filteredCards.isEmpty() || currentIndex !in filteredCards.indices) return@setOnClickListener
            val currentCard = filteredCards[currentIndex]
            currentCard.isMastered = !currentCard.isMastered
            storage.updateCard(currentCard)

            val cardInAll = allCards.find { it.id == currentCard.id }
            cardInAll?.isMastered = currentCard.isMastered

            if (onlyUnmastered && currentCard.isMastered) {
                applyFilters(resetIndex = false)
            } else {
                updateMasteredProgress()
                displayCurrentCard()
            }
        }
    }

    private fun loadCardsAndRefresh(resetIndex: Boolean) {
        allCards = storage.getAllCards()
        applyFilters(resetIndex = resetIndex)
    }

    private fun applyFilters(resetIndex: Boolean) {
        val currentCardId = if (!resetIndex && currentIndex in filteredCards.indices) {
            filteredCards[currentIndex].id
        } else {
            null
        }

        filteredCards = allCards.filter { card ->
            val matchTopic = (selectedTopic == TOPIC_ALL) || (card.topic == selectedTopic)
            val matchMastered = !onlyUnmastered || !card.isMastered
            matchTopic && matchMastered
        }.toMutableList()

        currentIndex = when {
            filteredCards.isEmpty() -> 0
            currentCardId != null -> {
                val foundIdx = filteredCards.indexOfFirst { it.id == currentCardId }
                if (foundIdx != -1) foundIdx else currentIndex.coerceIn(0, filteredCards.size - 1)
            }
            else -> 0
        }

        resetCardToFront()
        updateMasteredProgress()
        displayCurrentCard()
    }

    private fun updateMasteredProgress() {
        val total = allCards.size
        val masteredCount = allCards.count { it.isMastered }
        binding.tvMasteredCount.text = getString(R.string.progress_mastered_format, masteredCount, total)
        binding.progressMastered.max = if (total > 0) total else 1
        binding.progressMastered.setProgress(masteredCount, true)
    }

    private fun displayCurrentCard() {
        if (filteredCards.isEmpty()) {
            binding.tvCardProgress.text = getString(R.string.progress_card_empty)
            binding.cardFront.visibility = View.GONE
            binding.cardBack.visibility = View.GONE
            binding.cardEmptyState.visibility = View.VISIBLE

            binding.btnPrevious.isEnabled = false
            binding.btnNext.isEnabled = false
            binding.btnShuffle.isEnabled = false
            binding.btnToggleMastered.isEnabled = false
            return
        }

        binding.cardEmptyState.visibility = View.GONE
        if (isShowingFront) {
            binding.cardFront.visibility = View.VISIBLE
            binding.cardBack.visibility = View.GONE
        } else {
            binding.cardFront.visibility = View.GONE
            binding.cardBack.visibility = View.VISIBLE
        }

        binding.btnPrevious.isEnabled = filteredCards.size > 1
        binding.btnNext.isEnabled = filteredCards.size > 1
        binding.btnShuffle.isEnabled = filteredCards.size > 1
        binding.btnToggleMastered.isEnabled = true

        val card = filteredCards[currentIndex]
        binding.tvCardProgress.text = getString(
            R.string.progress_card_format,
            currentIndex + 1,
            filteredCards.size
        )

        // Mặt trước
        binding.tvFrontTopic.text = card.topic
        binding.tvEnglishWord.text = card.englishWord
        binding.tvPhonetic.text = card.phonetic.ifBlank { "/.../" }

        // Mặt sau
        binding.tvBackTopic.text = card.topic
        binding.tvMeaningVi.text = card.meaningVi
        binding.tvExample.text = card.example.ifBlank { "Chưa có câu ví dụ cho từ này." }

        updateStatusViews(card.isMastered)
    }

    private fun updateStatusViews(isMastered: Boolean) {
        if (isMastered) {
            val masteredText = getString(R.string.status_mastered)
            val successColor = ContextCompat.getColor(this, R.color.success)

            binding.tvFrontStatus.text = masteredText
            binding.tvFrontStatus.setTextColor(successColor)
            binding.tvFrontStatus.setBackgroundResource(R.drawable.bg_status_mastered)

            binding.tvBackStatus.text = masteredText
            binding.tvBackStatus.setTextColor(successColor)
            binding.tvBackStatus.setBackgroundResource(R.drawable.bg_status_mastered)

            binding.btnToggleMastered.text = getString(R.string.btn_mark_review)
            binding.btnToggleMastered.setIconResource(R.drawable.ic_refresh)
            binding.btnToggleMastered.backgroundTintList = ColorStateList.valueOf(
                ContextCompat.getColor(this, R.color.warning)
            )
        } else {
            val unmasteredText = getString(R.string.status_unmastered)
            val warningColor = ContextCompat.getColor(this, R.color.warning)

            binding.tvFrontStatus.text = unmasteredText
            binding.tvFrontStatus.setTextColor(warningColor)
            binding.tvFrontStatus.setBackgroundResource(R.drawable.bg_status_unmastered)

            binding.tvBackStatus.text = unmasteredText
            binding.tvBackStatus.setTextColor(warningColor)
            binding.tvBackStatus.setBackgroundResource(R.drawable.bg_status_unmastered)

            binding.btnToggleMastered.text = getString(R.string.btn_mark_mastered)
            binding.btnToggleMastered.setIconResource(R.drawable.ic_check_circle)
            binding.btnToggleMastered.backgroundTintList = ColorStateList.valueOf(
                ContextCompat.getColor(this, R.color.success)
            )
        }
    }

    private fun flipCard() {
        if (isFlipping || filteredCards.isEmpty()) return
        isFlipping = true

        val outgoingView = if (isShowingFront) binding.cardFront else binding.cardBack
        val incomingView = if (isShowingFront) binding.cardBack else binding.cardFront

        val firstHalf = ObjectAnimator.ofFloat(outgoingView, "rotationY", 0f, 90f).apply {
            duration = 180
            interpolator = AccelerateDecelerateInterpolator()
        }

        val secondHalf = ObjectAnimator.ofFloat(incomingView, "rotationY", -90f, 0f).apply {
            duration = 180
            interpolator = AccelerateDecelerateInterpolator()
        }

        firstHalf.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                outgoingView.visibility = View.GONE
                outgoingView.rotationY = 0f

                incomingView.rotationY = -90f
                incomingView.visibility = View.VISIBLE
                activeAnimator = secondHalf
                secondHalf.start()
            }
        })

        secondHalf.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                isShowingFront = !isShowingFront
                isFlipping = false
                activeAnimator = null
            }
        })

        activeAnimator = firstHalf
        firstHalf.start()
    }

    private fun resetCardToFront() {
        activeAnimator?.cancel()
        activeAnimator = null
        isFlipping = false
        isShowingFront = true

        binding.cardFront.rotationY = 0f
        binding.cardBack.rotationY = 0f
        if (filteredCards.isNotEmpty()) {
            binding.cardFront.visibility = View.VISIBLE
            binding.cardBack.visibility = View.GONE
        }
    }

    private fun showAuthorInfoDialog() {
        val dialogBinding = DialogAuthorInfoBinding.inflate(layoutInflater)
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.author_dialog_title))
            .setView(dialogBinding.root)
            .setPositiveButton(getString(R.string.btn_close), null)
            .show()
    }

    companion object {
        private const val TOPIC_ALL = "Tất cả"
    }
}
