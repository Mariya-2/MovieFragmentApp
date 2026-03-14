package com.example.moviefragmentapp

import android.content.Context
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment

class MovieBasicFragment : Fragment() {

    lateinit var movieId: EditText
    lateinit var movieName: EditText
    lateinit var language: EditText
    lateinit var year: EditText
    lateinit var category: EditText
    lateinit var duration: EditText
    lateinit var rating: EditText
    lateinit var saveBtn: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_movie_basic, container, false)

        movieId = view.findViewById(R.id.movieId)
        movieName = view.findViewById(R.id.movieName)
        language = view.findViewById(R.id.language)
        year = view.findViewById(R.id.year)
        category = view.findViewById(R.id.category)
        duration = view.findViewById(R.id.duration)
        rating = view.findViewById(R.id.rating)
        saveBtn = view.findViewById(R.id.saveBasic)

        val shared = requireActivity().getSharedPreferences("MovieData", Context.MODE_PRIVATE)

        movieId.setText(shared.getString("movieId",""))
        movieName.setText(shared.getString("movieName",""))
        language.setText(shared.getString("language",""))
        year.setText(shared.getString("year",""))
        category.setText(shared.getString("category",""))
        duration.setText(shared.getString("duration",""))
        rating.setText(shared.getString("rating",""))

        saveBtn.setOnClickListener {

            val editor = shared.edit()

            editor.putString("movieId", movieId.text.toString())
            editor.putString("movieName", movieName.text.toString())
            editor.putString("language", language.text.toString())
            editor.putString("year", year.text.toString())
            editor.putString("category", category.text.toString())
            editor.putString("duration", duration.text.toString())
            editor.putString("rating", rating.text.toString())

            editor.apply()

            Toast.makeText(activity,"Basic Details Saved",Toast.LENGTH_SHORT).show()
        }

        return view
    }
}