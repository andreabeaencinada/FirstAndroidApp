package com.example.helloandrea

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.AdapterView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.helloandrea.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var dataList: MutableList<ListData> = mutableListOf()
    private lateinit var binding: ActivityMainBinding
    private lateinit var listAdapter: ListAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("main activity", "onCreate called")

        Thread.sleep(2000)
        installSplashScreen()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val nameList = getResourcesList(R.array.names)
        val descList = getResourcesList(R.array.descs)
        val solutionList = getResourcesList(R.array.solutions)
        val imageList = getImage()

        dataList.addAll(nameList.mapIndexed { index, name ->
            ListData(name, solutionList[index], descList[index], imageList[index])
        })

        listAdapter = ListAdapter(this, dataList)
        binding.listview.adapter = listAdapter
        binding.listview.isClickable = true

        binding.listview.onItemClickListener = AdapterView.OnItemClickListener { _, _, i, _ ->
            Log.e("Main Activity","item clicked")
            Intent(this, DetailedActivity::class.java).apply {
                putExtra(DetailedActivity.NAME_KEY, nameList[i])
                putExtra(DetailedActivity.SOLUTION_KEY, solutionList[i])
                putExtra(DetailedActivity.DESC_KEY, descList[i])
                putExtra(DetailedActivity.IMAGE_KEY, imageList[i])
                putExtra(DetailedActivity.POSITION_KEY, i+1)
                startActivity(this)
            }
        }
    }

    private fun getImage(): IntArray {
        return intArrayOf(
            R.drawable.pyramids_of_nagasetti,
            R.drawable.shift_cipher,
            R.drawable.learning_to_capitalize,
            R.drawable.readable_mobile_num,
            R.drawable.character_frequency,
            R.drawable.contains_duplicate,
            R.drawable.parenthesis_matching,
            R.drawable.search_properly,
            R.drawable.niner_num,
            R.drawable.simple_interest_calcu
        )
    }

    override fun onStart() {
        super.onStart()
        Log.e("MainActivity","onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.e("MainActivity", "onResume called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("MainActivity","onDestroy called")
    }

    override fun onPause() {
        super.onPause()
        Log.e("MainActivity","onPaused called")
    }

    override fun onStop() {
        super.onStop()
        Log.e("MainActivity","onStop called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.e("Main Activity", "onRestart called")
    }

        private fun getResourcesList(arrayResId: Int): Array<String> {
            return resources.getStringArray(arrayResId)
        }
}
