package com.example.android_app

import Item
import SimplesAdapter
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.navigation.NavigationView
import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import java.util.Locale
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var menuButton: View
    private lateinit var searchEditText: EditText
    private lateinit var micButton: View
    private lateinit var adapter: SimplesAdapter
    private val allItems = listOf(
        Item("Toronto, Canada", "$200 CAD / night", "257km", "Oct 24 - 26", "4.1 (1,648)"),
        Item("Paris, France", "$350 EUR / night", "800km", "Nov 1 - 3", "4.8 (2,100)"),
        Item("Tokyo, Japan", "$150 USD / night", "1500km", "Dec 10 - 15", "4.5 (950)")
    )

    // The launcher to handle the speech recognition result
    private val speechRecognitionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val recognizedText = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!recognizedText.isNullOrEmpty()) {
                // Set the recognized speech to the search EditText
                searchEditText.setText(recognizedText[0])
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find the DrawerLayout, NavigationView, menu button, and search EditText
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.navigation_view)
        menuButton = findViewById(R.id.menuButton)
        searchEditText = findViewById(R.id.searchEditText)
        micButton = findViewById(R.id.micIcon) // Find the microphone button

        // Set a click listener for the menu button to open the drawer
        menuButton.setOnClickListener {
            drawerLayout.openDrawer(navigationView)
        }

        // Set a click listener for the microphone button to start voice recognition
        micButton.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Say something...")

            try {
                speechRecognitionLauncher.launch(intent)
            } catch (e: Exception) {
                // Handle the case where a voice recognition service is not available
                // You can show a Toast or an AlertDialog to the user here.
            }
        }

        // Find the RecyclerView by its ID
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        // Set up the LinearLayoutManager for the RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Create an adapter with the full list and set it to the RecyclerView
        adapter = SimplesAdapter(allItems)
        recyclerView.adapter = adapter

        // Add a TextWatcher to the search EditText to filter the list
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filter(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // Not used
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Not used
            }
        })
    }

    private fun filter(text: String) {
        val filteredList = allItems.filter {
            it.location.contains(text, ignoreCase = true)
        }
        adapter.updateList(filteredList)
    }
}
