package ro.eim.colocviu1final

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var pressMeButton : Button
    lateinit var pressMeTooButton : Button
    lateinit var navigateButton : Button

    lateinit var text1 : EditText
    lateinit var text2 : EditText

    val BROADCAST_ACTION = "ro.eim.colocviu1final.SUM_ACTION"
    val messageBroadcaster = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            intent?.getStringExtra("result")?.let {
                Log.d("BROADCAST RECEIVED", it)
            }
        }
    }

    val intentFilter = IntentFilter(BROADCAST_ACTION)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        pressMeButton = findViewById(R.id.buttonPressMe)
        pressMeTooButton = findViewById(R.id.buttonPressMeToo)
        navigateButton = findViewById(R.id.navigateButton)

        text1 = findViewById(R.id.text1)
        text2 = findViewById(R.id.text2)

        val activityResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                Toast.makeText(this, "RESULT OK", Toast.LENGTH_LONG).show()
            } else if (result.resultCode == RESULT_CANCELED) {
                Toast.makeText(this, "RESULT CANCELLED", Toast.LENGTH_LONG).show()
            }
        }

        pressMeButton.setOnClickListener {
            var text1Value = text1.text.toString().toInt()
            text1Value++

            checkForService()

            text1.setText(text1Value.toString())
        }

        pressMeTooButton.setOnClickListener {
            var text1Value = text2.text.toString().toInt()
            text1Value++

            checkForService()

            text2.setText(text1Value.toString())
        }

        navigateButton.setOnClickListener {
            val intent = Intent(this, SecondaryActivity::class.java)
            intent.putExtra("suma", text1.text.toString().toInt() + text2.text.toString().toInt())
            activityResultLauncher.launch(intent)
        }
    }

    fun checkForService() {
        if (text1.text.toString().toInt() + text2.text.toString().toInt() >= 10) {
            val intent = Intent(this, MyService::class.java)
            intent.putExtra("val1", text1.text.toString())
            intent.putExtra("val2", text2.text.toString())
            startService(intent)
        }
    }

    override fun onPause() {
        super.onPause()

        unregisterReceiver(messageBroadcaster)
    }

    override fun onResume() {
        super.onResume()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(messageBroadcaster, intentFilter, RECEIVER_NOT_EXPORTED)
        } else {
            registerReceiver(messageBroadcaster, intentFilter)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        outState.putString("text1", text1.text.toString())
        outState.putString("text2", text2.text.toString())
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        if (savedInstanceState.containsKey("text1") && savedInstanceState.containsKey("text2")) {
            text1.setText(savedInstanceState.getString("text1"))
            text2.setText(savedInstanceState.getString("text2"))
        }
    }

    override fun onDestroy() {

        val intent = Intent(this, MyService::class.java)
        stopService(intent)

        super.onDestroy()
    }
}