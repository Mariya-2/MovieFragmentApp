package com.example.moviefragmentapp

import android.content.Context
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class MovieAdditionalFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_movie_additional, container, false)

        val cast = view.findViewById<EditText>(R.id.cast)
        val director = view.findViewById<EditText>(R.id.director)
        val music = view.findViewById<EditText>(R.id.music)
        val producer = view.findViewById<EditText>(R.id.producer)
        val saveBtn = view.findViewById<Button>(R.id.saveAdditional)

        val shared = requireActivity().getSharedPreferences("MovieData", Context.MODE_PRIVATE)

        cast.setText(shared.getString("cast",""))
        director.setText(shared.getString("director",""))
        music.setText(shared.getString("music",""))
        producer.setText(shared.getString("producer",""))

        saveBtn.setOnClickListener {

            val editor = shared.edit()

            editor.putString("cast", cast.text.toString())
            editor.putString("director", director.text.toString())
            editor.putString("music", music.text.toString())
            editor.putString("producer", producer.text.toString())

            editor.apply()

            Toast.makeText(activity,"Additional Details Saved",Toast.LENGTH_SHORT).show()
        }

        return view
    }
}