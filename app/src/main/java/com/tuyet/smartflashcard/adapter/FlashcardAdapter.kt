package com.tuyet.smartflashcard.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.tuyet.smartflashcard.R
import com.tuyet.smartflashcard.databinding.ItemFlashcardBinding
import com.tuyet.smartflashcard.model.Flashcard

class FlashcardAdapter(
    private var cards: List<Flashcard>,
    private val onEditClick: (Flashcard) -> Unit,
    private val onDeleteClick: (Flashcard) -> Unit
) : RecyclerView.Adapter<FlashcardAdapter.FlashcardViewHolder>() {

    inner class FlashcardViewHolder(
        private val binding: ItemFlashcardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(card: Flashcard) {
            val context = binding.root.context
            binding.tvItemTopic.text = card.topic
            binding.tvItemEnglish.text = card.englishWord
            binding.tvItemPhonetic.text = card.phonetic.ifBlank { "/.../" }
            binding.tvItemMeaning.text = card.meaningVi

            if (card.isMastered) {
                binding.tvItemStatus.text = context.getString(R.string.status_mastered)
                binding.tvItemStatus.setTextColor(ContextCompat.getColor(context, R.color.success))
                binding.tvItemStatus.setBackgroundResource(R.drawable.bg_status_mastered)
            } else {
                binding.tvItemStatus.text = context.getString(R.string.status_unmastered)
                binding.tvItemStatus.setTextColor(ContextCompat.getColor(context, R.color.warning))
                binding.tvItemStatus.setBackgroundResource(R.drawable.bg_status_unmastered)
            }

            binding.btnItemEdit.setOnClickListener { onEditClick(card) }
            binding.btnItemDelete.setOnClickListener { onDeleteClick(card) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlashcardViewHolder {
        val binding = ItemFlashcardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FlashcardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FlashcardViewHolder, position: Int) {
        holder.bind(cards[position])
    }

    override fun getItemCount(): Int = cards.size

    fun updateData(newCards: List<Flashcard>) {
        cards = newCards
        notifyDataSetChanged()
    }
}
