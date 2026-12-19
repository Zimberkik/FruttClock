package com.zimberkik.fruttclock;

import android.app.AlarmManager;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final int MINT = 0xFF7CFFB2;
    private static final int YELLOW = 0xFFFFD166;
    private static final int BLUE = 0xFF7CC7FF;
    private static final int ORANGE = 0xFFFF9F6B;
    private static final int TEXT = 0xFFD6D6DA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int pad = (int) (24 * getResources().getDisplayMetrics().density);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(pad, pad, pad, pad);
        root.setBackgroundColor(Color.parseColor("#121214"));

        root.addView(line("Frutt Clock", MINT, 30, 0));
        root.addView(line("время друга в Красноярске", YELLOW, 14, pad / 2));

        root.addView(line("Виджет 3×1 — время в Красноярске\nи разница с твоим поясом.", TEXT, 15, pad / 2));

        root.addView(line("Как поставить:", BLUE, 15, pad / 8));

        SpannableStringBuilder steps = new SpannableStringBuilder();
        addStep(steps, "1. Зажми пустое место на рабочем столе");
        addStep(steps, "2. Выбери «Виджеты»");
        addStep(steps, "3. Найди Frutt Clock и перетащи 3×1");

        TextView stepsView = new TextView(this);
        stepsView.setText(steps);
        stepsView.setTextColor(TEXT);
        stepsView.setTextSize(15);
        stepsView.setLineSpacing(0, 1.3f);
        stepsView.setPadding(0, 0, 0, pad / 2);
        root.addView(stepsView);

        root.addView(line("Если время замирает — разреши автозапуск\nи сними ограничения батареи.", ORANGE, 13, pad));

        Button start = new Button(this);
        start.setText("Включить часы");
        start.setAllCaps(false);
        start.setOnClickListener(v -> {
            ClockWidgetProvider.updateAllWidgets(this);
            ClockAlarm.scheduleNext(this);
            askExactAlarm();
        });
        root.addView(start);

        setContentView(root);

        ClockWidgetProvider.updateAllWidgets(this);
        ClockAlarm.scheduleNext(this);
        askExactAlarm();
    }

    private void askExactAlarm() {
        if (Build.VERSION.SDK_INT >= 31 && Build.VERSION.SDK_INT <= 32) {
            AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
            if (am != null && !am.canScheduleExactAlarms()) {
                startActivity(new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM));
            }
        }
    }

    private TextView line(String text, int color, float size, int padBottom) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(color);
        tv.setTextSize(size);
        tv.setLineSpacing(0, 1.25f);
        if (padBottom > 0) {
            tv.setPadding(0, 0, 0, padBottom);
        }
        return tv;
    }

    private void addStep(SpannableStringBuilder sb, String text) {
        int start = sb.length();
        sb.append(text).append("\n");
        sb.setSpan(new ForegroundColorSpan(MINT), start, start + 2, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    }
}
