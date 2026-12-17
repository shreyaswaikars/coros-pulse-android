package com.shreyaswaikar.corospulse

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class CorosPulseWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { id ->
            appWidgetManager.updateAppWidget(id, placeholderViews(context))
        }
        val refresh = PeriodicWorkRequestBuilder<WidgetRefreshWorker>(6, TimeUnit.HOURS).build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "coros_pulse_refresh",
            ExistingPeriodicWorkPolicy.KEEP,
            refresh
        )
    }

    companion object {
        fun placeholderViews(context: Context): RemoteViews =
            RemoteViews(context.packageName, R.layout.widget_coros_pulse).apply {
                setTextViewText(
                    R.id.widget_status,
                    "Your COROS dashboard will appear here once account authorization is configured.\n\nWeekly training  •  Monthly activity\nSleep  •  HRV  •  Recovery"
                )
                setTextViewText(R.id.widget_updated, "Setup required • Demo data is not shown")
            }
    }
}
