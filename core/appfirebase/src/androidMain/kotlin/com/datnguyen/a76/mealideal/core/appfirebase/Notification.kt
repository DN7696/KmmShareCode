package com.datnguyen.a76.mealideal.core.appfirebase

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun showSimpleNotification(
    context: Context,
    title: String,
    message: String,
    isHighPriority: Boolean = true
) {
    context.apply {
        // 2 channels
        // when app is on foreground -> use silent mode to avoid disturbing users
        // When it's in background -> Use head up model channel
        var channelForSilent = "channelForSilent"
        var channelForHeadup = "channelForHeadUp"
        val builder: NotificationCompat.Builder = NotificationCompat.Builder(
            this,
            if (isHighPriority) channelForHeadup else channelForSilent
        )
            .setSmallIcon(com.google.firebase.appcheck.interop.R.drawable.common_google_signin_btn_icon_light_focused)
            .setColor(ContextCompat.getColor(this, com.datnguyen.a76.mealideal.core.resources.R.color.valueColor))
            .setPriority(if (isHighPriority) NotificationCompat.PRIORITY_MAX else NotificationCompat.PRIORITY_MIN)
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            .setContentTitle(title)
            .setContentText(message)
            .setAutoCancel(true)
//        val intent =
//            if (notificationTopic.lowercase().contains(PushListenerService.ALERT_TOPIC_JOIN_NETWORK)) {
//                if (message.contains("approve")) {
//                    Intent(context, NetworkListActivity::class.java).apply {
//                        flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
//                    }
//                } else {
//                    Intent(context, NetworkRequestActivity::class.java)
//                }
//            } else {
//                Intent(context, NotificationListActivity::class.java)
//            }
//        val pendingIntent = PendingIntent.getActivity(
//            this,
//            0,
//            intent,
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
//                PendingIntent.FLAG_MUTABLE
//            } else {
//                PendingIntent.FLAG_UPDATE_CURRENT
//            }
//        )
//        builder.setContentIntent(pendingIntent)
        val notificationMgr = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        createNotificationChannel(isHighPriority, channelForHeadup, channelForSilent, notificationMgr)
        notificationMgr.notify(createNotificationID(), builder.build())
    }
}
private fun createNotificationID(): Int {
    val now = Date()
    return SimpleDateFormat("HHmmssSSS", Locale.US).format(now).toInt()
}
private fun createNotificationChannel(
    isHighPriority: Boolean,
    channelForHeadup: String,
    channelForSilent: String,
    notificationMgr: NotificationManager
) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val notificationChannel =
            NotificationChannel(
                if (isHighPriority) channelForHeadup else channelForSilent,
                if (isHighPriority) channelForHeadup else channelForSilent,
                if (isHighPriority) NotificationManager.IMPORTANCE_HIGH else NotificationManager.IMPORTANCE_LOW
            )
        notificationMgr.createNotificationChannel(notificationChannel)
    }
}
