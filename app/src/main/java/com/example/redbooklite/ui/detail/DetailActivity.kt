package com.example.redbooklite.ui.detail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.redbooklite.R
import com.example.redbooklite.RedBookApp
import com.example.redbooklite.databinding.ActivityDetailBinding
import com.example.redbooklite.model.Note

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var viewModel: DetailViewModel
    private var noteId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        noteId = intent.getStringExtra(EXTRA_NOTE_ID) ?: run {
            finish()
            return
        }

        val repository = RedBookApp.instance.repository
        viewModel = ViewModelProvider(this, DetailViewModelFactory(repository, noteId))[DetailViewModel::class.java]

        setupObservers()
        setupClickListeners()
    }

    private fun setupObservers() {
        viewModel.note.observe(this) { note ->
            note?.let { bindNote(it) }
        }
    }

    private fun bindNote(note: Note) {
        binding.ivDetailCover.load(note.coverUri) {
            crossfade(true)
            placeholder(R.color.divider_light)
        }
        binding.tvDetailTitle.text = note.title
        binding.tvDetailAuthor.text = note.author.ifEmpty { "匿名" }
        binding.tvDetailBody.text = note.body
        binding.tvDetailLikeCount.text = note.likeCount.toString()

        updateLikeIcon(note)
    }

    private fun updateLikeIcon(note: Note) {
        binding.ivDetailLike.setImageResource(
            if (note.likeCount > 0) R.drawable.ic_like_filled
            else R.drawable.ic_like
        )
        binding.tvDetailLikeCount.text = note.likeCount.toString()
        binding.tvDetailLikeCount.setTextColor(
            ContextCompat.getColor(this, if (note.likeCount > 0) R.color.red_primary else R.color.text_secondary)
        )
    }

    private fun setupClickListeners() {
        binding.btnLike.setOnClickListener {
            viewModel.toggleLike()
        }

        viewModel.likedNote.observe(this) { note ->
            note?.let { updateLikeIcon(it) }
        }
    }

    companion object {
        private const val EXTRA_NOTE_ID = "note_id"

        fun start(context: Context, noteId: String) {
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra(EXTRA_NOTE_ID, noteId)
            context.startActivity(intent)
        }
    }
}
