package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        init()
    }

    private fun init() = with(binding){

        loadFragment(HomeFragment())

        bottomNavMenu.setOnItemSelectedListener { item ->
              when(item.itemId){
                  R.id.homeItem -> {
                      loadFragment(HomeFragment())
                  }
                  R.id.searchItem -> {
                      loadFragment(SearchFragment())
                  }
                  R.id.profileItem -> {
                      loadFragment(ProfileFragment())
                  }
                  else -> {
                      loadFragment(HomeFragment())
                  }
              }
            true
        }
    }

    private fun loadFragment(f : Fragment){
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.placeHolder, f)
            .commit()
    }
}