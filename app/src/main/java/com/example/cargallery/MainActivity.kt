package com.example.cargallery

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {

    private val cars = intArrayOf(R.drawable.car1, R.drawable.car2, R.drawable.car3)
    private val KEY_INDEX = "selected_car_index"
    private var currentIndex = 0
    private lateinit var ivPicture: ImageView
    private lateinit var spinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ivPicture = findViewById(R.id.picture)
        spinner = findViewById(R.id.pictures_list)

        val adapter = ArrayAdapter.createFromResource(this, R.array.pictures, R.layout.item)
        spinner.adapter = adapter

        val prefs = getPreferences(Context.MODE_PRIVATE)
        currentIndex = prefs.getInt(KEY_INDEX, 0)
        if (currentIndex < 0 || currentIndex >= cars.size) {
            currentIndex = 0
        }

        ivPicture.setImageResource(cars[currentIndex])
        spinner.setSelection(currentIndex, false)
        spinner.onItemSelectedListener = this
    }

    private fun showCar(index: Int) {
        currentIndex = index
        ivPicture.setImageResource(cars[index])
        if (spinner.selectedItemPosition != index) {
            spinner.setSelection(index)
        }
        getPreferences(Context.MODE_PRIVATE).edit().putInt(KEY_INDEX, index).apply()

    }

    fun onChangePictureClick(v: View) {
        val position = (currentIndex + 1) % cars.size
        showCar(position)
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        if (position != currentIndex) {
            showCar(position)
        }
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {
    }
}