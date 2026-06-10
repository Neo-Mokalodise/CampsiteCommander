package za.ac.iie.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedViewScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvDisplay2 = findViewById<TextView>(R.id.tvDisplay2)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnExit2 = findViewById<Button>(R.id.btnExit2)
        val btnDisplay = findViewById<Button>(R.id.btnDisplay)


        btnDisplay.setOnClickListener {
            val items = arrayOf("Tent", "Marshmallows", "Flashlight")
            val category = arrayOf("Shelter", "Food", "Safety")
            val quantity = arrayOf(1, 3, 2)
            val comments = arrayOf(
                "4-person waterproof",
                "For S'mores (Mega size)",
                "Check batteries (AA)"
            )

            var reviewText = ""
            var counter = 0 // Controller outside the loop

            while (counter < items.count()) {
                reviewText += "Item: ${items[counter]}\n"
                reviewText += "Category: ${category[counter]}\n"
                reviewText += "Quantity: ${quantity[counter]}\n"
                reviewText += "Comments: ${comments[counter]}\n\n"

                counter++ // Controller inside the loop

            }
            // Display the results on the screen
            tvDisplay2.text = reviewText
        }

        btnBack.setOnClickListener {
            val intent = Intent(this, MainScreen::class.java)
            startActivity(intent)
        }

        btnExit2.setOnClickListener {
            finish()

        }




    }
}