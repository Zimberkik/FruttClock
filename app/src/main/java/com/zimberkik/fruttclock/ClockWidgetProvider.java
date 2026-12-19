package com.zimberkik.fruttclock;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Locale;

public class ClockWidgetProvider extends AppWidgetProvider {

    public static final ZoneId FIXED_ZONE = ZoneId.of("Asia/Krasnoyarsk");
    public static final String FIXED_LABEL = "КРАСНОЯРСК";

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        RemoteViews views = buildViews(context);
        for (int id : appWidgetIds) {
            appWidgetManager.updateAppWidget(id, views);
        }
        ClockAlarm.scheduleNext(context);
    }

    @Override
    public void onEnabled(Context context) {
        ClockAlarm.scheduleNext(context);
    }

    @Override
    public void onDisabled(Context context) {
        ClockAlarm.cancel(context);
    }

    public static RemoteViews buildViews(Context context) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_clock);

        ZonedDateTime now = ZonedDateTime.now();
        ZonedDateTime fixed = now.withZoneSameInstant(FIXED_ZONE);

        String time = String.format(Locale.US, "%02d:%02d", fixed.getHour(), fixed.getMinute());

        int fixedOffset = FIXED_ZONE.getRules().getOffset(now.toInstant()).getTotalSeconds();
        int localOffset = ZoneId.systemDefault().getRules().getOffset(now.toInstant()).getTotalSeconds();
        int diff = (fixedOffset - localOffset) / 3600;

        String diffText = diff == 0 ? "0 ч" : (diff > 0 ? "+" + diff : String.valueOf(diff)) + " ч";

        views.setTextViewText(R.id.timeFixed, time);
        views.setTextViewText(R.id.labelFixed, FIXED_LABEL);
        views.setTextViewText(R.id.bottom, "UTC+7 · " + diffText);

        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pending = PendingIntent.getActivity(context, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.root, pending);

        return views;
    }

    public static void updateAllWidgets(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        ComponentName name = new ComponentName(context, ClockWidgetProvider.class);
        int[] ids = manager.getAppWidgetIds(name);
        if (ids.length == 0) return;
        RemoteViews views = buildViews(context);
        for (int id : ids) {
            manager.updateAppWidget(id, views);
        }
    }
}
