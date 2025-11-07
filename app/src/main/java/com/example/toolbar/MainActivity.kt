package com.example.toolbar

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.my_toolbar)
        setSupportActionBar(toolbar)

        // Optional: Set toolbar properties programmatically
        toolbar.title = "Toolbar Example"
        toolbar.setTitleTextColor(resources.getColor(android.R.color.white))
        toolbar.setNavigationIcon(R.drawable.ic_arrow_back)

        toolbar.setNavigationOnClickListener {
            Toast.makeText(this, "Back pressed", Toast.LENGTH_SHORT).show()
        }
    }

    // Inflate menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Handle menu clicks
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_home -> Toast.makeText(this, "Home clicked", Toast.LENGTH_SHORT).show()
            R.id.action_search -> Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
            R.id.action_settings -> Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
            R.id.action_profile -> Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
            R.id.action_logout -> Toast.makeText(this, "Logout clicked", Toast.LENGTH_SHORT).show()
        }
        return super.onOptionsItemSelected(item)
    }
}