package com.roman.gmsbridge;

import android.app.Activity;
import android.os.Bundle;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String[][] CHECKS = {
        {"Google Play Services", "com.google.android.gms"},
        {"Google Play Store", "com.android.vending"},
        {"Google Services Framework", "com.google.android.gsf"},
        {"Huawei ID", "com.huawei.hwid"},
        {"Huawei Mobile Services", "com.huawei.hms"}
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int)(20 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);
        scroll.addView(layout);

        add(layout, "Roman GMS Bridge", 26, true);
        add(layout, "Диагностика сервисов устройства", 16, false);
        add(layout, "Модель: " + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL, 16, false);
        add(layout, "Android: " + android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")", 16, false);
        add(layout, "\nНаличие пакетов:", 19, true);

        for (String[] check : CHECKS) {
            boolean installed = isInstalled(check[1]);
            add(layout, (installed ? "✓ Найдено: " : "✗ Не найдено: ") + check[0] + "\n" + check[1], 16, false);
        }
        add(layout, "\nВажно: это диагностическое приложение. Оно не устанавливает и не подменяет Google Play Services. Даже если пакет найден, вход Google и отдельные API могут не работать без подлинных системных компонентов и проверки подписи.", 15, false);
        setContentView(scroll);
    }

    private boolean isInstalled(String packageName) {
        try {
            PackageInfo info = getPackageManager().getPackageInfo(packageName, 0);
            return info != null;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private void add(LinearLayout parent, String value, int sp, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sp);
        if (bold) view.setTypeface(null, android.graphics.Typeface.BOLD);
        view.setPadding(0, 0, 0, 18);
        parent.addView(view);
    }
}
