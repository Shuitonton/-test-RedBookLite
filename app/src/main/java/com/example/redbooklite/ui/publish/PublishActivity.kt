package com.example.redbooklite.ui.publish

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.redbooklite.R
import com.example.redbooklite.RedBookApp
import com.example.redbooklite.databinding.ActivityPublishBinding
import com.example.redbooklite.util.ImageUtil

class PublishActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPublishBinding
    private lateinit var viewModel: PublishViewModel
    private var selectedCoverUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val localUri = ImageUtil.copyUriToInternal(this, it)
            selectedCoverUri = localUri
            binding.ivPublishCover.visibility = android.view.View.VISIBLE
            binding.tvCoverHint.visibility = android.view.View.GONE
            binding.ivPublishCover.load(localUri) {
                crossfade(true)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPublishBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.apply {
            title = getString(R.string.publish_title)
            setDisplayHomeAsUpEnabled(true)
        }

        val repository = RedBookApp.instance.repository
        viewModel = ViewModelProvider(this, PublishViewModelFactory(repository))[PublishViewModel::class.java]

        binding.frameCover.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnPublish.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val content = binding.etContent.text.toString().trim()

            if (selectedCoverUri == null) {
                Toast.makeText(this, R.string.publish_need_cover, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (title.isEmpty()) {
                Toast.makeText(this, R.string.publish_need_title, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.publish(title, content, selectedCoverUri!!.toString())
            Toast.makeText(this, R.string.publish_success, Toast.LENGTH_SHORT).show()
            setResult(Activity.RESULT_OK)
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
