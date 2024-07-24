package com.example.helloandrea

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log
import androidx.appcompat.widget.Toolbar
import com.example.helloandrea.databinding.ActivityDetailedBinding

class DetailedActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("Detailed Activity", "onCreate called")
        binding = ActivityDetailedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        handleIntent()
    }

    private fun setupToolbar() {
        val toolbar: Toolbar = binding.toolbar
        setSupportActionBar(toolbar)

        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }

        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed() }
    }

    private fun handleIntent() {
        intent?.let {
            val name = it.getIntExtra(NAME_KEY, R.string.error)
            val solution = it.getIntExtra(SOLUTION_KEY, R.string.error)
            val desc = it.getIntExtra(DESC_KEY, R.string.error)
            val image = it.getIntExtra(IMAGE_KEY, R.drawable.ic_launcher_foreground)
           val position = it.getIntExtra(POSITION_KEY, 0)

            binding.apply {
                problemSetName.setText(name)
                problemSetDescription.setText(desc)
                problemSetSolution.setText(solution)
                problemSetImage.setImageResource(image)
            }
            supportActionBar?.title = "Problem Set $position"
        }
    }

    override fun onStart() {
        super.onStart()
        Log.e("Detailed Activity","onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.e("Detailed Activity", "onResume called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("Detailed Activity","onDestroy called")
    }

    override fun onPause() {
        super.onPause()
        Log.e("Detailed Activity","onPaused called")
    }

    override fun onStop() {
        super.onStop()
        Log.e("Detailed Activity","onStop called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.e("Detailed Activity", "onRestart called")
    }

    companion object {
        const val NAME_KEY= "name"
        const val DESC_KEY = "desc"
        const val SOLUTION_KEY = "solution"
        const val IMAGE_KEY = "image"
        const val POSITION_KEY = "position"
    }
}
