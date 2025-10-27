package com.example.vankov_pr22

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etRecipe = findViewById<EditText>(R.id.etRecipe)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnSearch.setOnClickListener {
            val query = etRecipe.text.toString()
            if (query.isEmpty()) {
                Toast.makeText(this, "Введите название блюда", Toast.LENGTH_SHORT).show()
            } else {
                getRecipe(query, tvResult)
            }
        }
    }

    private fun getRecipe(query: String, tvResult: TextView) {
        val apiKey = "0fa877d70f4b4bccbad557bd06ed6542"
        val url = "https://api.spoonacular.com/recipes/complexSearch?query=$query&apiKey=$apiKey&number=3"

        val queue = Volley.newRequestQueue(this)

        val jsonRequest = JsonObjectRequest(url, { response ->
            val results = response.getJSONArray("results")
            var text = ""
            for (i in 0 until results.length()) {
                val item = results.getJSONObject(i)
                text += " ${item.getString("title")}\n\n"
            }
            tvResult.text = text
        }, { error ->
            tvResult.text = "Ошибка: ${error.message}"
        })

        queue.add(jsonRequest)
    }
}
