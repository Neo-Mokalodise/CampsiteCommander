package za.ac.iie.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etItems = findViewById<EditText>(R.id.etItems)
        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnAddGear = findViewById<Button>(R.id.btnAddGear)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnNext2 = findViewById<Button>(R.id.btnNext2)


        val items = arrayOf("Tent", "Marshmallows", "Flashlight")
        val category = arrayOf("Shelter", "Food", "Safety")
        val quantity = arrayOf(1, 3, 2)
        val comments = arrayOf(
            "4-person waterproof",
            "For S'mores (Mega size)",
            "Check batteries (AA)"

        )

        btnClear.setOnClickListener {
            etItems.text.clear()
            etNumber.text.clear()
            tvResult.text = ""
        }
        btnAddGear.setOnClickListener {
            val item = etItems.text.toString()
            val number = etNumber.text.toString().toInt()

            var totalQuantity = 0
            var counter = 0 // Controller outside the loop

            while (counter < quantity.count()) {
                totalQuantity += quantity[counter]
                counter++ // Controller inside the loop
            }

            tvResult.text = "Total quantity of items: $totalQuantity"


        }
        btnNext2.setOnClickListener {
            val intent = Intent(this, DetailedViewScreen::class.java)
            startActivity(intent)
        }
    }
}