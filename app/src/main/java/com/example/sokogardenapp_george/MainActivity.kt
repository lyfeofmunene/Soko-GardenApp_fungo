package com.example.sokogardenapp_george

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // signup intent
        val signupActivityCall = findViewById<Button>(R.id.Signup)
        signupActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }

        // signin intent
        val signinActivityCall = findViewById<Button>(R.id.Signin)
        signinActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
            // about intent
            val aboutActivity = findViewById<Button>(R.id.about)
            aboutActivity.setOnClickListener {
                val intent = Intent(applicationContext, AboutActivity::class.java)
                startActivity(intent)
            }
            // logout implememtation
            val logoutButton = findViewById<Button>(R.id.Logout)
            // extracting user details from share preference
            val prefs = getSharedPreferences("user_session", Context.MODE_PRIVATE)
            val username = prefs.getString("username", null)

            if (username != null) {
                signinActivityCall.visibility = View.GONE
                signupActivityCall.visibility = View.GONE
                logoutButton.visibility = View.VISIBLE

                Toast.makeText(this, "Welcome Back $username", Toast.LENGTH_SHORT).show()
            } else {
                signinActivityCall.visibility = View.VISIBLE
                signupActivityCall.visibility = View.VISIBLE
                logoutButton.visibility = View.GONE
            }
            logoutButton.setOnClickListener {
                val editor = prefs.edit()
                editor.clear()
                editor.apply()
                Toast.makeText(this, "logged out", Toast.LENGTH_SHORT).show()

                // reset ui
                signinActivityCall.visibility = View.VISIBLE
                signupActivityCall.visibility = View.VISIBLE
                logoutButton.visibility = View.GONE


            }
            // getting progress bar and te recycler view
            val progressBar = findViewById<ProgressBar>(R.id.progress)
            val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
            // url request
            val api_url = "https://taliafungo.alwaysdata.net/api/get_product_details"


            val helper = ApiHelper(applicationContext)
            helper.loadProducts(api_url, recyclerView, progressBar)
        }
    }
}