package com.example.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlin.random.Random

class JokeWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val jokes = listOf(
            "Boss: Tumhe kaam kyun nahi kiya? Employee: Sir, main JHP Directory me aapka number dhoond raha tha! 😂",
            "Pati: Suno, agar main kho gaya toh tum kya karogi? Patni: JHP Directory mein search kar lungi! 😜",
            "Teacher: 'Directory' ki spelling batao. Student: J-H-P Smart Directory! 🌟",
            "Client: Mujhe ek aisa app chahiye jo fast chale. Developer: JHP Directory download kar lo! 🚀",
            "Friend 1: Bhai tera number kya hai? Friend 2: JHP Directory khol, top par milega! 😎",
            "Doctor: Roz subah hasne wali cheezein padha karo. Patient: Main roz JHP Directory ke jokes padhta hoon! 🤣",
            "Girlfriend: Tum mujhe kitna pyaar karte ho? Boyfriend: Utna hi jitna JHP Directory mein contacts hain! ❤️",
            "Software Engineer: Code compile nahi ho raha. Senior: JHP Directory chala ke dekh! 💻",
            "Police: Aapne yeh number kahan se nikala? Thief: Sir, JHP Directory is the best! 🚨",
            "Zindagi mein chahe kitni bhi mushkilein ho, JHP Directory ka live search hamesha rasta dikha deta hai! ✨",
            "Aapka din shubh ho! JHP Directory mein naye contacts check karna mat bhooliyega! 📱",
            "Ek chutkula: Mobile kho jaye toh dukh hota hai, par JHP Directory ho toh sab asaan hai! 🎯"
        )

        val randomJoke = jokes[Random.nextInt(jokes.size)]
        showNotification(applicationContext, "😂 JHP Fun & Jokes Alert", randomJoke)
        return Result.success()
    }

    private fun showNotification(context: Context, title: String, message: String) {
        val channelId = "jhp_joke_channel"
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "JHP Fun & Jokes",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Daily funny jokes and smart notifications from JHP Directory"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_menu_info_details)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(Random.nextInt(1000, 9999), notification)
    }
}
