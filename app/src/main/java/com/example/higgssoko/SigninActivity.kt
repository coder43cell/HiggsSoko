package com.example.higgssoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the views by use of their id
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signinbutton=findViewById<Button>(R.id.signBtn)
        signinbutton.setOnClickListener {

            //            specify the api endpoint
            val api="http://adrianhiggs.alwaysdata.net/api/signin"

//            create a requestParam object that will enable to hold data as a package/envelop
            val data= RequestParams()
//            insert/add the two details i.we the email and the password
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())

//            import the helper class
            val helper= ApiHelper(applicationContext)
//            access the function post_login
            helper.post_login(api,data)
        }
    }
}