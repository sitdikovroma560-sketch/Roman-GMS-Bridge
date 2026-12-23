package com.roman.gmsbridge;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.Gravity;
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
    private static final int BG = Color.rgb(13, 19, 32);
    private static final int PANEL = Color.rgb(25, 35, 54);
    private static final int TEXT = Color.rgb(240, 245, 255);
    private static final int MUTED = Color.rgb(164, 178, 202);
    private static final int ACCENT = Color.rgb(91, 156, 255);
    private LinearLayout root;
    private LinearLayout content;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(22), dp(20), dp(28));
        root.setBackgroundColor(BG);
        scroll.addView(root);
        setContentView(scroll);
        showHome();
    }

    private void showHome() {
        root.removeAllViews();
        title(root, "ROMAN", 13, ACCENT, true);
        title(root, "GMS Bridge", 30, TEXT, true);
        text(root, "Центр быстрого доступа к приложениям и сервисам", 14, MUTED);
        space(root, 18);

        LinearLayout hero = panel(root);
        title(hero, "Быстрый запуск", 19, TEXT, true);
        text(hero, "Начнём с ChatGPT. Приложение попробует открыть установленную версию напрямую, а если её нет — откроет веб-версию.", 14, MUTED);
        space(hero, 12);
        action(hero, "Открыть ChatGPT", "Самый быстрый путь к помощнику", ACCENT, new Runnable() {
            @Override public void run() { launchOrWeb("com.openai.chatgpt", "https://chatgpt.com"); }
        });
        space(root, 12);

        LinearLayout apps = panel(root);
        title(apps, "Google-приложения", 19, TEXT, true);
        text(apps, "Открываются установленные приложения напрямую. Если приложения нет, Bridge попробует открыть веб-версию или страницу сервиса.", 13, MUTED);
        title(apps, "Поиск и помощники", 15, ACCENT, true);
        appAction(apps, "Google / Assistant", "com.google.android.googlequicksearchbox", "https://www.google.com");
        appAction(apps, "Google Home", "com.google.android.apps.chromecast.app", "https://home.google.com");
        title(apps, "Общение и почта", 15, ACCENT, true);
        appAction(apps, "Gmail", "com.google.android.gm", "https://mail.google.com");
        appAction(apps, "Google Meet", "com.google.android.apps.tachyon", "https://meet.google.com");
        appAction(apps, "Google Contacts", "com.google.android.contacts", "https://contacts.google.com");
        title(apps, "Видео и музыка", 15, ACCENT, true);
        appAction(apps, "YouTube", "com.google.android.youtube", "https://m.youtube.com");
        appAction(apps, "YouTube Music", "com.google.android.apps.youtube.music", "https://music.youtube.com");
        title(apps, "Карты и фото", 15, ACCENT, true);
        appAction(apps, "Google Maps", "com.google.android.apps.maps", "https://maps.google.com");
        appAction(apps, "Google Photos", "com.google.android.apps.photos", "https://photos.google.com");
        title(apps, "Работа и документы", 15, ACCENT, true);
        appAction(apps, "Google Drive", "com.google.android.apps.docs", "https://drive.google.com");
        appAction(apps, "Google Docs", "com.google.android.apps.docs.editors.docs", "https://docs.google.com");
        appAction(apps, "Google Sheets", "com.google.android.apps.docs.editors.sheets", "https://sheets.google.com");
        appAction(apps, "Google Slides", "com.google.android.apps.docs.editors.slides", "https://slides.google.com");
        appAction(apps, "Google Calendar", "com.google.android.calendar", "https://calendar.google.com");
        appAction(apps, "Google Keep", "com.google.android.keep", "https://keep.google.com");
        appAction(apps, "Google Translate", "com.google.android.apps.translate", "https://translate.google.com");
        title(apps, "Браузер и платежи", 15, ACCENT, true);
        appAction(apps, "Google Chrome", "com.android.chrome", "https://www.google.com/chrome");
        appAction(apps, "Google Wallet", "com.google.android.apps.walletnfcrel", "https://wallet.google.com");
        appAction(apps, "Google Play", "com.android.vending", "https://play.google.com/store");
        space(root, 12);

        LinearLayout tools = panel(root);
        title(tools, "Инструменты", 19, TEXT, true);
        action(tools, "Диагностика совместимости", "Проверка установленных компонентов", PANEL, new Runnable() {
            @Override public void run() { showDiagnostics(); }
        });
        action(tools, "О Roman GMS Bridge", "Версия 0.4.0 · Android 6 и новее", PANEL, new Runnable() {
            @Override public void run() { showAbout(); }
        });
        space(root, 14);
        text(root, "Важно: Bridge не подменяет системные Google Play Services. Он открывает доступные приложения напрямую и не требует от тебя паролей Google.", 12, MUTED);
    }

    private void showDiagnostics() {
        root.removeAllViews();
        header("Диагностика", "Сведения о компонентах на устройстве");
        action(root, "← На главную", "", PANEL, new Runnable() {
            @Override public void run() { showHome(); }
        });
        space(root, 8);
        title(root, "Устройство", 18, TEXT, true);
        text(root, Build.MANUFACTURER + " " + Build.MODEL + " · Android " + Build.VERSION.RELEASE + " · API " + Build.VERSION.SDK_INT, 14, MUTED);
        space(root, 14);
        for (String[] item : CHECKS) {
            LinearLayout card = panel(root);
            title(card, item[0], 16, TEXT, true);
            try {
                PackageInfo info = getPackageManager().getPackageInfo(item[1], PackageManager.GET_SIGNATURES);
                text(card, "Найден · " + item[1], 13, Color.rgb(111, 220, 160));
                text(card, "Версия: " + (info.versionName == null ? "не указана" : info.versionName) + " · код " + versionCode(info), 12, MUTED);
                text(card, "Состояние: " + (info.applicationInfo.enabled ? "включён" : "отключён"), 12, MUTED);
                text(card, "Источник установки: " + getInstaller(item[1]), 12, MUTED);
                text(card, "SHA-256: " + signatureHash(info), 11, MUTED);
            } catch (PackageManager.NameNotFoundException e) {
                text(card, "Не найден · " + item[1], 13, Color.rgb(255, 160, 140));
            } catch (Exception e) {
                text(card, "Не удалось прочитать сведения о пакете.", 13, MUTED);
            }
        }
        space(root, 8);
        text(root, "Наличие пакета не подтверждает подлинность сервиса и не гарантирует работу Google API. Не удаляй GBox или microG на основании этого отчёта.", 12, MUTED);
    }

    private void showAbout() {
        root.removeAllViews();
        header("О приложении", "Roman GMS Bridge 0.4.0");
        action(root, "← На главную", "", PANEL, new Runnable() {
            @Override public void run() { showHome(); }
        });
        space(root, 12);
        LinearLayout card = panel(root);
        title(card, "Что умеет эта версия", 18, TEXT, true);
        text(card, "• Быстрый запуск ChatGPT и расширенного каталога Google-приложений: Assistant, Home, Gmail, Meet, YouTube, Photos, Maps, Drive, Docs, Sheets, Slides, Calendar, Keep, Translate, Chrome, Wallet и других.\n\n• Попытка открыть установленное Android-приложение напрямую.\n\n• Переход на веб-версию, если приложение не установлено.\n\n• Вход в ChatGPT выполняется в официальном приложении или на chatgpt.com — Bridge не запрашивает пароль.\n\n• Диагностика пакетов, версий, источников установки и SHA-256.", 14, MUTED);
        space(card, 12);
        title(card, "Чего она пока не умеет", 18, TEXT, true);
        text(card, "Эта версия пока не предоставляет Google Play Services другим приложениям. Наличие ярлыков Google не означает, что вход Google, push-уведомления или Google API заработают внутри сторонних приложений. Обычное Android-приложение не может выдавать себя за системные Google Play Services или обходить проверки подписи и авторизации.", 14, MUTED);
    }

    private void header(String heading, String subtitle) {
        title(root, "ROMAN GMS BRIDGE", 13, ACCENT, true);
        title(root, heading, 27, TEXT, true);
        text(root, subtitle, 14, MUTED);
        space(root, 16);
    }

    private void appAction(LinearLayout parent, String label, String pkg, String url) {
        action(parent, label, "Открыть приложение или веб-версию", PANEL, new Runnable() {
            @Override public void run() { launchOrWeb(pkg, url); }
        });
    }

    private void launchOrWeb(String packageName, String url) {
        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage(packageName);
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                return;
            }
        } catch (Exception ignored) { }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            android.widget.Toast.makeText(this, "Не удалось открыть приложение или сайт", android.widget.Toast.LENGTH_LONG).show();
        }
    }

    private LinearLayout panel(LinearLayout parent) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(15), dp(16), dp(12));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(PANEL);
        bg.setCornerRadius(dp(18));
        box.setBackground(bg);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(12);
        parent.addView(box, lp);
        return box;
    }

    private void action(LinearLayout parent, String label, String sub, int color, Runnable run) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER_VERTICAL);
        item.setPadding(dp(13), dp(12), dp(13), dp(12));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(dp(13));
        item.setBackground(bg);
        item.setClickable(true);
        item.setFocusable(true);
        TextView name = new TextView(this);
        name.setText(label);
        name.setTextColor(TEXT);
        name.setTextSize(16);
        name.setTypeface(null, Typeface.BOLD);
        item.addView(name);
        if (sub != null && !sub.isEmpty()) {
            TextView detail = new TextView(this);
            detail.setText(sub);
            detail.setTextColor(MUTED);
            detail.setTextSize(12);
            item.addView(detail);
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(8);
        parent.addView(item, lp);
        item.setOnClickListener(v -> run.run());
    }

    private void title(LinearLayout parent, String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(null, Typeface.BOLD);
        v.setPadding(0, 0, 0, dp(7));
        parent.addView(v);
    }

    private void text(LinearLayout parent, String value, int size, int color) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        v.setTextIsSelectable(true);
        v.setPadding(0, 0, 0, dp(7));
        parent.addView(v);
    }

    private void space(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private String versionCode(PackageInfo info) {
        return Build.VERSION.SDK_INT >= 28 ? String.valueOf(info.getLongVersionCode()) : String.valueOf(info.versionCode);
    }

    private String getInstaller(String packageName) {
        try {
            String name = Build.VERSION.SDK_INT >= 30
                ? getPackageManager().getInstallSourceInfo(packageName).getInstallingPackageName()
                : getPackageManager().getInstallerPackageName(packageName);
            return name == null ? "неизвестен" : name;
        } catch (Exception e) { return "неизвестен"; }
    }

    private String signatureHash(PackageInfo info) {
        try {
            Signature[] signatures = info.signatures;
            if (signatures == null || signatures.length == 0) return "недоступен";
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(signatures[0].toByteArray());
            StringBuilder out = new StringBuilder();
            for (byte b : digest) out.append(String.format("%02X", b));
            return out.toString();
        } catch (Exception e) { return "не удалось вычислить"; }
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
