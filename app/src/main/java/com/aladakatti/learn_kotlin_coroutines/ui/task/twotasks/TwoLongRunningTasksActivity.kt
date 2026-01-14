package com.aladakatti.learn_kotlin_coroutines.ui.task.twotasks

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.aladakatti.learn_kotlin_coroutines.data.api.ApiHelperImpl
import com.aladakatti.learn_kotlin_coroutines.data.api.RetrofitBuilder
import com.aladakatti.learn_kotlin_coroutines.data.local.DatabaseBuilder
import com.aladakatti.learn_kotlin_coroutines.data.local.DatabaseHelperImpl
import com.aladakatti.learn_kotlin_coroutines.databinding.ActivityLongRunningTaskBinding
import com.aladakatti.learn_kotlin_coroutines.ui.base.UiState
import com.aladakatti.learn_kotlin_coroutines.ui.base.ViewModelFactory

class TwoLongRunningTasksActivity : AppCompatActivity() {

    private lateinit var viewModel: TwoLongRunningTasksViewModel
    private lateinit var binding: ActivityLongRunningTaskBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLongRunningTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupViewModel()
        setupLongRunningTask()
    }

    private fun setupLongRunningTask() {
        viewModel.getUiState().observe(this) {
            when (it) {
                is UiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.textView.text = it.data
                    binding.textView.visibility = View.VISIBLE
                }
                is UiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.textView.visibility = View.GONE
                }
                is UiState.Error -> {
                    //Handle Error
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, it.message, Toast.LENGTH_LONG).show()
                }
            }
        }
        viewModel.startLongRunningTask()
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(
            this,
            ViewModelFactory(
                ApiHelperImpl(RetrofitBuilder.apiService),
                DatabaseHelperImpl(DatabaseBuilder.getInstance(applicationContext))
            )
        )[TwoLongRunningTasksViewModel::class.java]
    }
}
