package com.shreyaswaikar.corospulse

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class WidgetRefreshWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val manager = AppWidgetManager.getInstance(applicationContext)
        val ids = manager.getAppWidgetIds(
            ComponentName(applicationContext, CorosPulseWidgetProvider::class.java)
        )
        ids.forEach { id ->
            manager.updateAppWidget(
                id,
                CorosPulseWidgetProvider.placeholderViews(applicationContext)
            )
        }
        return Result.success()
    }
}
