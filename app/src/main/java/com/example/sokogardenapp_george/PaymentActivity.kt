package com.example.sokogardenapp_george

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.annotation.GlideModule
import com.loopj.android.http.RequestParams
import com.bumptech.glide.Glide

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // retrieve views from the payment _activity template
        val productname=findViewById<TextView>(R.id.product_name)
        val productcost=findViewById<TextView>(R.id.product_cost)
        val productphoto=findViewById<ImageView>(R.id.product_photo)
        // extracting values from the intent
        val name=intent.getStringExtra("product_name")
        val cost=intent.getStringExtra("product_cost")
        val image=intent.getStringExtra("product_photo")
        // connecting our actual value
        productname.text=name
        productcost.text="50ksh $cost"
        // using glide to load image
        val imageUrl = "https://taliafungo.alwaysdata.net/static/images/${image}"
        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(productphoto)

        // making actual request
        // fetch user details
        val phone=findViewById<EditText>(R.id.phone)

        // calling the button
        val purchaseButton=findViewById<Button>(R.id.pay)
        purchaseButton.setOnClickListener{
            val api_url = "https://taliafungo.alwaysdata.net/api/mpesa_payment"
            val data= RequestParams()
            data.put("Amount",cost)
            data.put("phone",phone)
            // access api helper to api helper
            val helper = ApiHelper(applicationContext)
            helper.post(api_url,data)

        }
    }
}