package com.example.coolspaceapi

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.codepath.asynchttpclient.AsyncHttpClient
import android.util.Log
import android.widget.Button
import android.widget.TextView
import com.bumptech.glide.Glide
import okhttp3.Headers
import com.codepath.asynchttpclient.BuildConfig
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler


class MainActivity : AppCompatActivity() {
    var num =1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        getPokeMans(num)
        setupButton(findViewById(R.id.theButton))
    }
    private fun getPokeMans(x: Int ){
        val client = AsyncHttpClient()
        val pokemonName = x// or any name/ID
        client["https://pokeapi.co/api/v2/pokemon/$pokemonName", object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JsonHttpResponseHandler.JSON) {
                Log.d("Pokemon", "response successful: $json")
                val pokemonImageURL = json.jsonObject.getJSONObject("sprites")
                val frontURL = pokemonImageURL.getString("front_default")
                Log.d("PokemonURL", "pet image URL set: $frontURL")
                val pokemonName = json.jsonObject.getString("name").replaceFirstChar { it.uppercaseChar() }
                val name: TextView = findViewById(R.id.text)
                val typing = json.jsonObject.getJSONArray("types")
                val typeObject = typing.getJSONObject(0).getJSONObject("type")
                val type1Name = typeObject.getString("name").replaceFirstChar { it.uppercaseChar() }
                val type1N: TextView = findViewById(R.id.text2)
                type1N.text = type1Name
                name.text = pokemonName
                Glide.with(this@MainActivity)
                    .load(frontURL)
                    .fitCenter()
                    .into(findViewById(R.id.pokeImage))
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                errorResponse: String,
                throwable: Throwable?
            ) {
                Log.d("Pokemon Error", errorResponse)
            }
        }]

    }
    private fun setupButton(button: Button) {
        button.setOnClickListener {
            num= num+1
            getPokeMans(num)
        }

    }
}