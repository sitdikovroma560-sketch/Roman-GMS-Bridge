package com.roman.gmsbridge;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.security.MessageDigest;

public class MainActivity extends Activity {
    private static final String[][] CHECKS = {
        {"Google Play Services", "com.google.android.gms"},
        {"Google Play Store", "com.android.vending"},
        {"Google Services Framework", "com.google.android.gsf"},
        {"Huawei ID", "com.huawei.hwid"},
        {"Huawei Mobile Services", "com.huawei.hms"}
    };

    private LinearLayout report;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root);

        add(root, "Roman GMS Bridge", 28, true);
        add(root, "Диагностика совместимости · версия 2", 16, false);
        add(root, "Устройство: " + Build.MANUFACTURER + " " + Build.MODEL, 16, true);
        add(root, "Android " + Build.VERSION.RELEASE + " · API " + Build.VERSION.SDK_INT, 15, false);

        Button refresh = new Button(this);
        refresh.setText("Проверить ещё раз");
        root.addView(refresh);
        report = new LinearLayout(this);
        report.setOrientation(LinearLayout.VERTICAL);
        root.addView(report);
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { runDiagnostics(); }
        });

        add(root, "Что означает отчёт", 19, true);
        add(root, "«Пакет найден» означает только, что Android видит приложение с таким именем. Это не подтверждает подлинность Google-сервиса и не гарантирует работу входа Google или API.", 14, false);
        add(root, "Roman GMS Bridge не устанавливает, не подменяет и не удаляет системные сервисы. Не удаляйте GBox или microG на основании одного этого отчёта.", 14, false);
        runDiagnostics();
        setContentView(scroll);
    }

    private void runDiagnostics() {
        report.removeAllViews();
        add(report, "Подробная проверка пакетов", 20, true);
        for (String[] item : CHECKS) {
            add(report, item[0], 17, true);
            try {
                PackageInfo info = getPackageManager().getPackageInfo(item[1], PackageManager.GET_SIGNATURES);
                add(report, "✓ Пакет найден · " + item[1], 14, false);
                add(report, "Версия: " + (info.versionName == null ? "не указана" : info.versionName)
                    + " · код " + versionCode(info), 14, false);
                add(report, "Состояние: " + (info.applicationInfo.enabled ? "включён" : "отключён"), 14, false);
                String installer = getInstaller(item[1]);
                add(report, "Источник установки: " + installer, 13, false);
                add(report, "Отпечаток сертификата SHA-256: " + signatureHash(info), 12, false);
            } catch (PackageManager.NameNotFoundException e) {
                add(report, "✗ Пакет не найден · " + item[1], 14, false);
            } catch (Exception e) {
                add(report, "Пакет обнаружен, но подробности прочитать не удалось.", 14, false);
            }
            add(report, " ", 8, false);
        }
    }

    private String versionCode(PackageInfo info) {
        if (Build.VERSION.SDK_INT >= 28) return String.valueOf(info.getLongVersionCode());
        return String.valueOf(info.versionCode);
    }

    private String getInstaller(String packageName) {
        try {
            String name;
            if (Build.VERSION.SDK_INT >= 30) name = getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName();
            else name = getPackageManager().getInstallerPackageName(packageName);
            return name == null ? "неизвестен" : name;
        } catch (Exception e) {
            return "неизвестен";
        }
    }

    private String signatureHash(PackageInfo info) {
        try {
            Signature[] signatures = info.signatures;
            if (signatures == null || signatures.length == 0) return "недоступен";
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(signatures[0].toByteArray());
            StringBuilder out = new StringBuilder();
            for (byte b : digest) out.append(String.format("%02X", b));
            return out.toString();
        } catch (Exception e) {
            return "не удалось вычислить";
        }
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void add(LinearLayout parent, String value, int sp, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sp);
        view.setTextIsSelectable(true);
        if (bold) view.setTypeface(null, Typeface.BOLD);
        view.setPadding(0, 0, 0, dp(9));
        parent.addView(view);
    }
}