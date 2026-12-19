package com.zimberkik.fruttclock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ClockAlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        ClockWidgetProvider.updateAllWidgets(context);
        ClockAlarm.scheduleNext(context);
    }
}
