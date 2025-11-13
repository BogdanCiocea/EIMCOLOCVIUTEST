package ro.eim.colocviu1final

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import java.sql.Date
import kotlin.math.sqrt

class MyService : Service() {

    private val TAG = "ForegroundService"
    private val CHANNEL_ID = "11"
    private val CHANNEL_NAME = "ForegroundServiceChannel"

    private fun dummyNotification() {
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }

        val notification = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(applicationContext, CHANNEL_ID)
                .setContentTitle("Foreground Service")
                .setContentText("Service is running...")
                .setSmallIcon(android.R.drawable.ic_media_play)
                .build()
        } else {
            Notification.Builder(applicationContext)
                .setContentTitle("Foreground Service")
                .setContentText("Service is running...")
                .setSmallIcon(android.R.drawable.ic_media_play)
                .build()
        }

        startForeground(1, notification)
    }

    override fun onBind(intent: Intent): IBinder {
        TODO("Return the communication channel to the service.")
    }

    override fun onCreate() {
        super.onCreate()
        dummyNotification()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val val1 = intent?.getStringExtra("val1")?.toInt() ?: 0
        val val2 = intent?.getStringExtra("val2")?.toInt() ?: 0

        Thread {
            while (true) {
                Thread.sleep(2000)

                val arithmetic = (val1 + val2) / 2
                val geometric = sqrt(val1.toDouble()) * sqrt(val2.toDouble())

                val broadcastIntent = Intent("ro.eim.colocviu1final.SUM_ACTION")
                broadcastIntent.setPackage(packageName)
                broadcastIntent.putExtra(
                    "result",
                    "${Date(System.currentTimeMillis())}: $arithmetic, $geometric"
                )

                sendBroadcast(broadcastIntent)
            }
        }.start()

        return START_REDELIVER_INTENT
    }
}