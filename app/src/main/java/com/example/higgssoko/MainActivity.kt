package com.example.higgssoko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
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
//        Fetch the signup and sign in buttons using id
        val signupbutton=findViewById<Button>(R.id.signup)
        val signinbutton=findViewById<Button>(R.id.signin)
        val aboutbutton=findViewById<Button>(R.id.about)
        signupbutton.setOnClickListener {
//            put explicit intent to take you to signup activity
            val intent= Intent(applicationContext,SignupActivity::class.java)
            startActivity(intent)

        }
        aboutbutton.setOnClickListener {
//            put explicit intent to take you to signup activity
            val intent= Intent(applicationContext,AboutActivity::class.java)
            startActivity(intent)

        }
        signinbutton.setOnClickListener {
//            put explicit intent to take you to signin activity
            val intent= Intent(applicationContext,SigninActivity::class.java)
            startActivity(intent)
        }
//        fetch the progressbar and recycler view
        val progressbar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)

//        define your api
        val api="http://adrianhiggs.alwaysdata.net/api/getproducts"
//        define helper and load products
        val helper= ApiHelper(this)
        helper.loadProducts(api,recyclerView,progressbar)

    }
}