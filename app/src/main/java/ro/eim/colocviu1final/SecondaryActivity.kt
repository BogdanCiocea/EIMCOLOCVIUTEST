package ro.eim.colocviu1final

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondaryActivity : AppCompatActivity() {

    lateinit var okButton : Button
    lateinit var cancelButton : Button
    lateinit var textView : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_secondary)

        okButton = findViewById(R.id.okButton)
        cancelButton = findViewById(R.id.cancelButton)
        textView = findViewById(R.id.textView1)

        val suma = intent.getIntExtra("suma", 0)
        textView.text = suma.toString()

        okButton.setOnClickListener {
            setResult(RESULT_OK)
            finish()
        }

        cancelButton.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }

    }
}