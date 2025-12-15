package com.example.snoozelog

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.example.snoozelog.view.MainActivity

class Widget :AppWidgetProvider(){
    override fun onUpdate(context: Context?, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray){
        for (appWidgetId in appWidgetIds){
            val views = RemoteViews(context?.packageName,R.layout.widget)

            views.setTextViewText(R.id.widget_task_1,"Read Articles on maths")
            views.setTextViewText(R.id.widget_task_2,"Do home work on MAD")
            views.setTextViewText(R.id.widget_task_3,"Sleep")

            val intent = Intent(context,MainActivity::class.java)
            val pendingIntent = PendingIntent.getActivity(context,0,intent,
                PendingIntent.FLAG_IMMUTABLE)
            views.setOnClickPendingIntent(R.id.widget_title, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }

    }

}