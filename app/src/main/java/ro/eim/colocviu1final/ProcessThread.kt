package ro.eim.colocviu1final

import android.content.Context
import android.content.Intent
import java.util.Date
import kotlin.math.sqrt

class ProcessThread(
    val context: Context,
    val1: Int,
    val2: Int
) : Thread() {

    var isRunning = true
    val arithmetic = (val1 + val2) / 2
    val geometric = sqrt(val1.toDouble()) * sqrt(val2.toDouble())

    override fun run() {
        while (isRunning) {
            try {
                sleep(3000)
                sendMessages()
            } catch (e : InterruptedException) {

            }
        }
    }

    fun sendMessages() {
        val intent = Intent()
        intent.action = "ro.eim.colocviu1final"
        intent.putExtra(
            "result",
            "${Date(System.currentTimeMillis())}: ${arithmetic}, $geometric"
        )

        context.sendBroadcast(intent)
    }

}