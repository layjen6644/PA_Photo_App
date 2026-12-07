// Name: Layla Jenkins
// Date: 12/06/2026
// Assignment: 4.4 Performance Assessment: Photo Gallery App
package com.example.paphotogallery

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.app.AlertDialog
import android.widget.ImageView
import android.widget.GridView


class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val imagesList = ArrayList<GridViewModal>()

        imagesList.add(GridViewModal("Snack 1", R.drawable.img_snack1))
        imagesList.add(GridViewModal("Snack 2", R.drawable.img_snack2))
        imagesList.add(GridViewModal("Snack 3", R.drawable.img_snack3))
        imagesList.add(GridViewModal("Snack 4", R.drawable.img_snack4))
        imagesList.add(GridViewModal("Snack 5", R.drawable.img_snack5))
        imagesList.add(GridViewModal("Snack 6", R.drawable.img_snack6))

        val imagesGrid = findViewById<GridView>(R.id.imagesGrid)
        val adapter = ImageAdapter(this, imagesList)
        imagesGrid.adapter = adapter

        imagesGrid.setOnItemClickListener { _, _, position, _ ->
            val largeImage = ImageView(this)
            largeImage.setImageResource(imagesList[position].imageId)
            largeImage.adjustViewBounds = true
            largeImage.scaleType = ImageView.ScaleType.FIT_CENTER

            AlertDialog.Builder(this)
                .setTitle(imagesList[position].imageName)
                .setView(largeImage)
                .setPositiveButton("close", null)
                .show()
        }
    }
}