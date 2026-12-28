package com.tuyet.smartflashcard

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.tuyet.smartflashcard.adapter.FlashcardAdapter
import com.tuyet.smartflashcard.data.FlashcardStorage
import com.tuyet.smartflashcard.databinding.ActivityManageCardsBinding
import com.tuyet.smartflashcard.databinding.DialogAddEditCardBinding
import com.tuyet.smartflashcard.model.Flashcard

class ManageCardsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityManageCardsBinding
    private lateinit var storage: FlashcardStorage
    private lateinit var adapter: FlashcardAdapter

    private val topics = listOf(
        FlashcardStorage.TOPIC_COMMUNICATION,
        FlashcardStorage.TOPIC_TECHNOLOGY,
        FlashcardStorage.TOPIC_LIFE
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityManageCardsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        storage = FlashcardStorage(this)
        setupToolbar()
        setupRecyclerView()
        setupFab()
        refreshList()
    }

    private fun setupToolbar() {
        binding.toolbarManage.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {
        adapter = FlashcardAdapter(
            cards = emptyList(),
            onEditClick = { card -> showAddEditDialog(card) },
            onDeleteClick = { card -> confirmDeleteCard(card) }
        )
        binding.recyclerViewCards.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCards.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddCard.setOnClickListener {
            showAddEditDialog(existingCard = null)
        }
    }

    private fun refreshList() {
        val cards = storage.getAllCards()
        adapter.updateData(cards)
        if (cards.isEmpty()) {
            binding.layoutEmptyManage.visibility = View.VISIBLE
            binding.recyclerViewCards.visibility = View.GONE
        } else {
            binding.layoutEmptyManage.visibility = View.GONE
            binding.recyclerViewCards.visibility = View.VISIBLE
        }
    }

    private fun showAddEditDialog(existingCard: Flashcard?) {
        val dialogBinding = DialogAddEditCardBinding.inflate(layoutInflater)
        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            topics
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        dialogBinding.spinnerTopic.adapter = spinnerAdapter

        if (existingCard != null) {
            dialogBinding.edtEnglishWord.setText(existingCard.englishWord)
            dialogBinding.edtPhonetic.setText(existingCard.phonetic)
            dialogBinding.edtMeaningVi.setText(existingCard.meaningVi)
            dialogBinding.edtExample.setText(existingCard.example)
            val topicIndex = topics.indexOf(existingCard.topic)
            if (topicIndex >= 0) {
                dialogBinding.spinnerTopic.setSelection(topicIndex)
            }
        }

        val dialogTitle = if (existingCard == null) {
            getString(R.string.dialog_add_title)
        } else {
            getString(R.string.dialog_edit_title)
        }

        val dialog = AlertDialog.Builder(this)
            .setTitle(dialogTitle)
            .setView(dialogBinding.root)
            .setPositiveButton(getString(R.string.btn_save), null)
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .create()

        dialog.setOnShowListener {
            val saveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
            saveButton.setOnClickListener {
                val englishWord = dialogBinding.edtEnglishWord.text?.toString()?.trim().orEmpty()
                val phonetic = dialogBinding.edtPhonetic.text?.toString()?.trim().orEmpty()
                val meaningVi = dialogBinding.edtMeaningVi.text?.toString()?.trim().orEmpty()
                val example = dialogBinding.edtExample.text?.toString()?.trim().orEmpty()
                val selectedTopic = dialogBinding.spinnerTopic.selectedItem?.toString()
                    ?: FlashcardStorage.TOPIC_COMMUNICATION

                var hasError = false
                if (englishWord.isEmpty()) {
                    dialogBinding.tilEnglishWord.error = getString(R.string.error_empty_english)
                    hasError = true
                } else {
                    dialogBinding.tilEnglishWord.error = null
                }

                if (meaningVi.isEmpty()) {
                    dialogBinding.tilMeaningVi.error = getString(R.string.error_empty_meaning)
                    hasError = true
                } else {
                    dialogBinding.tilMeaningVi.error = null
                }

                if (hasError) return@setOnClickListener

                if (existingCard == null) {
                    val newCard = Flashcard(
                        id = System.currentTimeMillis().toString(),
                        englishWord = englishWord,
                        phonetic = phonetic,
                        meaningVi = meaningVi,
                        example = example,
                        topic = selectedTopic,
                        isMastered = false
                    )
                    storage.addCard(newCard)
                    Toast.makeText(this, getString(R.string.msg_card_added), Toast.LENGTH_SHORT).show()
                } else {
                    val updatedCard = existingCard.copy(
                        englishWord = englishWord,
                        phonetic = phonetic,
                        meaningVi = meaningVi,
                        example = example,
                        topic = selectedTopic
                    )
                    storage.updateCard(updatedCard)
                    Toast.makeText(this, getString(R.string.msg_card_updated), Toast.LENGTH_SHORT).show()
                }

                refreshList()
                dialog.dismiss()
            }
        }

        dialog.show()
    }

    private fun confirmDeleteCard(card: Flashcard) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.dialog_delete_title))
            .setMessage(getString(R.string.dialog_delete_message, card.englishWord))
            .setPositiveButton(getString(R.string.btn_delete)) { _, _ ->
                storage.deleteCard(card.id)
                refreshList()
                Toast.makeText(this, getString(R.string.msg_card_deleted), Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .show()
    }
}
