package com.ki232.labwork7

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit.GsonConverterFactory
import retrofit.Retrofit
import retrofit.Callback
import retrofit.Response
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    object RetrofitClient {
        private val base = "https://jsonplaceholder.typicode.com/"
        private val client = Retrofit.Builder()
            .baseUrl(base)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = client.create(API::class.java)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val textView = findViewById<TextView>(R.id.textview)
        textView.setText(RetrofitClient.api.getFirstPost().toString())

        val request = RetrofitClient.api.getFirstPost()
        request.enqueue(object : Callback<Post>{
            override fun onResponse(
                response: Response<Post?>,
                retrofit: Retrofit
            ) {
                if (response.isSuccess && response.body() != null){
                    val post = response.body()

                    if (post != null){
                        runOnUiThread {
                            val id = post.id
                            val title = post.title
                            val body = post.body
                            val userId = post.userId

                            textView.text = "${id}\t${title} ${userId}\n${body}"
                        }
                    }
                } else {
                    runOnUiThread {
                        Toast.makeText(this@MainActivity, "Response is unsuccessful", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            override fun onFailure(
                t: Throwable
            ) {
                runOnUiThread {
                    Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
                }
            }
        })
    }
}