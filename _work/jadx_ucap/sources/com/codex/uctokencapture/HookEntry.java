package com.codex.uctokencapture;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class HookEntry implements IXposedHookLoadPackage {
    private static final String PREFS = "uc_token_capture_v4";
    private static final String TAG = "UCTokenCapture";
    private static final String TARGET = "com.ucmobile.lite";
    private static volatile Activity activity;
    private static volatile Application app;
    private static volatile AlertDialog dialogRef;
    private static final String[] KEEP = {"kps", "ut", "ds", "mt", "de", "dn", "ni", "lb", "wf", "ch", "ve", "sn", "mi", "bd", "fr", "pr"};
    private static final Pattern KPS_P = Pattern.compile("(?i)(?:^|[?&#\"'\\s,;])(?:x-u-kps-wg|kps)\\s*[=:]\\s*\"?([A-Za-z0-9+/_=-]{48,512})");
    private static final Pattern UT_P = Pattern.compile("(?i)(?:^|[?&#\"'\\s,;])ut\\s*[=:]\\s*\"?([A-Za-z0-9+/_=-]{28,256})");
    private static final Pattern KV_P = Pattern.compile("(?i)(?:^|[?&#\"'\\s,;])(ds|mt|de|dn|ni|lb|wf|ch|ve|sn|mi|bd|fr|pr)\\s*[=:]\\s*\"?([^&#\"'\\s,]{2,512})");
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final AtomicBoolean DIALOG_OPEN = new AtomicBoolean(false);
    private static final AtomicLong LAST_SCAN_MS = new AtomicLong(0);
    private static final Object LOCK = new Object();
    private static final Map<String, String> TOK = new LinkedHashMap();
    private static volatile boolean popped = false;
    private static volatile String lastLine = "";
    private static volatile long lastPopupMs = 0;

    /* renamed from: -$$Nest$smready, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m8$$Nest$smready() {
        return ready();
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        if (TARGET.equals(loadPackageParam.packageName)) {
            if (loadPackageParam.processName == null || TARGET.equals(loadPackageParam.processName)) {
                XposedBridge.log("[UCTokenCapture] v4 stable loaded pid=" + Process.myPid());
                popped = false;
                lastLine = "";
                try {
                    hookApp();
                    hookActivity();
                    hookUriParse();
                    hookWebView(loadPackageParam.classLoader);
                    hookOkHttp(loadPackageParam.classLoader);
                    hookSharedPrefs(loadPackageParam.classLoader);
                } catch (Throwable th) {
                    XposedBridge.log(th);
                }
            }
        }
    }

    private static void hookApp() {
        XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                try {
                    HookEntry.app = (Application) methodHookParam.thisObject;
                    HookEntry.loadCache();
                    XposedBridge.log("[UCTokenCapture] app onCreate ready=" + HookEntry.m8$$Nest$smready());
                } catch (Throwable th) {
                    XposedBridge.log(th);
                }
            }
        }});
    }

    private static void hookActivity() {
        XposedHelpers.findAndHookMethod(Activity.class, "onResume", new Object[]{new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.2
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                try {
                    HookEntry.activity = (Activity) methodHookParam.thisObject;
                    if (!HookEntry.popped && HookEntry.m8$$Nest$smready()) {
                        HookEntry.MAIN.postDelayed(new Runnable() { // from class: com.codex.uctokencapture.HookEntry.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (HookEntry.popped || !HookEntry.m8$$Nest$smready()) {
                                    return;
                                }
                                HookEntry.showOnce(false);
                            }
                        }, 800L);
                    }
                } catch (Throwable th) {
                }
            }
        }});
    }

    private static void hookUriParse() {
        try {
            XposedHelpers.findAndHookMethod(Uri.class, "parse", new Object[]{String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        Object obj = methodHookParam.args[0];
                        if (obj instanceof String) {
                            HookEntry.softScan((String) obj);
                        }
                    } catch (Throwable th) {
                    }
                }
            }});
        } catch (Throwable th) {
            XposedBridge.log(th);
        }
    }

    private static void hookWebView(ClassLoader classLoader) {
        try {
            Class findClass = XposedHelpers.findClass("android.webkit.WebView", classLoader);
            XposedHelpers.findAndHookMethod(findClass, "loadUrl", new Object[]{String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.4
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        Object obj = methodHookParam.args[0];
                        if (obj instanceof String) {
                            HookEntry.softScan((String) obj);
                        }
                    } catch (Throwable th) {
                    }
                }
            }});
            try {
                XposedHelpers.findAndHookMethod(findClass, "loadUrl", new Object[]{String.class, Map.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.5
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        try {
                            Object obj = methodHookParam.args[0];
                            if (obj instanceof String) {
                                HookEntry.softScan((String) obj);
                            }
                            Object obj2 = methodHookParam.args[1];
                            if (obj2 instanceof Map) {
                                for (Object obj3 : ((Map) obj2).values()) {
                                    if (obj3 != null) {
                                        HookEntry.softScan(String.valueOf(obj3));
                                    }
                                }
                            }
                        } catch (Throwable th) {
                        }
                    }
                }});
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
    }

    private static void hookOkHttp(ClassLoader classLoader) {
        try {
            Class findClass = XposedHelpers.findClass("okhttp3.Request$Builder", classLoader);
            XposedHelpers.findAndHookMethod(findClass, "url", new Object[]{String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.6
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        Object obj = methodHookParam.args[0];
                        if (obj instanceof String) {
                            HookEntry.softScan((String) obj);
                        }
                    } catch (Throwable th) {
                    }
                }
            }});
            try {
                XposedHelpers.findAndHookMethod(findClass, "url", new Object[]{XposedHelpers.findClass("okhttp3.HttpUrl", classLoader), new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.7
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        try {
                            if (methodHookParam.args[0] != null) {
                                HookEntry.softScan(String.valueOf(methodHookParam.args[0]));
                            }
                        } catch (Throwable th) {
                        }
                    }
                }});
            } catch (Throwable th) {
            }
            try {
                XposedHelpers.findAndHookMethod(findClass, "addHeader", new Object[]{String.class, String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.8
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        try {
                            String valueOf = String.valueOf(methodHookParam.args[0]);
                            String valueOf2 = String.valueOf(methodHookParam.args[1]);
                            String lowerCase = valueOf.toLowerCase(Locale.ROOT);
                            if (lowerCase.contains("kps") || lowerCase.equals("ut") || lowerCase.contains("x-u-")) {
                                HookEntry.softScan(valueOf + "=" + valueOf2);
                            }
                        } catch (Throwable th2) {
                        }
                    }
                }});
            } catch (Throwable th2) {
            }
        } catch (Throwable th3) {
        }
        try {
            XposedHelpers.findAndHookMethod("java.net.HttpURLConnection", classLoader, "setRequestProperty", new Object[]{String.class, String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.9
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        String valueOf = String.valueOf(methodHookParam.args[0]);
                        String valueOf2 = String.valueOf(methodHookParam.args[1]);
                        String lowerCase = valueOf.toLowerCase(Locale.ROOT);
                        if (lowerCase.contains("kps") || "ut".equals(lowerCase) || lowerCase.contains("x-u-")) {
                            HookEntry.softScan(valueOf + "=" + valueOf2);
                        }
                    } catch (Throwable th4) {
                    }
                }
            }});
        } catch (Throwable th4) {
        }
        try {
            XposedHelpers.findAndHookConstructor(URL.class, new Object[]{String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.10
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        Object obj = methodHookParam.args[0];
                        if (obj instanceof String) {
                            HookEntry.softScan((String) obj);
                        }
                    } catch (Throwable th5) {
                    }
                }
            }});
        } catch (Throwable th5) {
        }
    }

    private static void hookSharedPrefs(ClassLoader classLoader) {
        try {
            XposedHelpers.findAndHookMethod("android.app.SharedPreferencesImpl", classLoader, "getString", new Object[]{String.class, String.class, new XC_MethodHook() { // from class: com.codex.uctokencapture.HookEntry.11
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    try {
                        String valueOf = String.valueOf(methodHookParam.args[0]);
                        Object result = methodHookParam.getResult();
                        if (result instanceof String) {
                            String str = (String) result;
                            if (str.length() >= 28 && str.length() <= 800) {
                                String lowerCase = valueOf.toLowerCase(Locale.ROOT);
                                if (lowerCase.contains("kps")) {
                                    HookEntry.put("kps", HookEntry.decode(str));
                                } else {
                                    if (!lowerCase.equals("ut") && !lowerCase.endsWith("_ut") && !lowerCase.contains("utoken")) {
                                        if (str.contains("kps=") || str.contains("ut=")) {
                                            HookEntry.softScan(str);
                                        }
                                    }
                                    HookEntry.put("ut", HookEntry.decode(str));
                                }
                                if (HookEntry.m8$$Nest$smready() && !HookEntry.popped) {
                                    HookEntry.MAIN.post(new Runnable() { // from class: com.codex.uctokencapture.HookEntry.11.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            HookEntry.showOnce(false);
                                        }
                                    });
                                }
                            }
                        }
                    } catch (Throwable th) {
                    }
                }
            }});
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void softScan(String str) {
        int length;
        if (str == null || (length = str.length()) < 40 || length > 12000) {
            return;
        }
        if (containsIgnoreCase(str, "kps") || containsIgnoreCase(str, "ut=")) {
            long currentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = LAST_SCAN_MS;
            long j = atomicLong.get();
            if (currentTimeMillis - j >= 80 && atomicLong.compareAndSet(j, currentTimeMillis)) {
                try {
                    scan(str);
                } catch (Throwable th) {
                    XposedBridge.log(th);
                }
            }
        }
    }

    private static boolean containsIgnoreCase(String str, String str2) {
        int length = str2.length();
        int length2 = str.length() - length;
        for (int i = 0; i <= length2; i++) {
            if (str.regionMatches(true, i, str2, 0, length)) {
                return true;
            }
        }
        return false;
    }

    private static void scan(String str) {
        if (str.indexOf(37) >= 0 && (str.contains("%3D") || str.contains("%2B") || str.contains("%2F") || str.contains("%3d"))) {
            try {
                str = URLDecoder.decode(str, "UTF-8");
            } catch (Throwable th) {
            }
        }
        int i = 0;
        try {
            int indexOf = str.indexOf(63);
            String substring = indexOf >= 0 ? str.substring(indexOf + 1) : str;
            if ((substring.indexOf(61) > 0 && substring.indexOf(38) >= 0) || substring.contains("kps=") || substring.contains("ut=")) {
                for (String str2 : substring.split("&")) {
                    int indexOf2 = str2.indexOf(61);
                    if (indexOf2 > 0) {
                        String lowerCase = str2.substring(0, indexOf2).trim().toLowerCase(Locale.ROOT);
                        String trim = str2.substring(indexOf2 + 1).trim();
                        if (!lowerCase.isEmpty() && !trim.isEmpty()) {
                            if ("x-u-kps-wg".equals(lowerCase)) {
                                lowerCase = "kps";
                            }
                            put(lowerCase, decode(trim));
                        }
                    }
                }
            }
        } catch (Throwable th2) {
        }
        Matcher matcher = KPS_P.matcher(str);
        while (matcher.find()) {
            put("kps", decode(matcher.group(1)));
        }
        Matcher matcher2 = UT_P.matcher(str);
        while (matcher2.find()) {
            put("ut", decode(matcher2.group(1)));
        }
        Matcher matcher3 = KV_P.matcher(str);
        while (matcher3.find()) {
            int i2 = i + 1;
            if (i >= 24) {
                break;
            }
            put(matcher3.group(1).toLowerCase(Locale.ROOT), decode(matcher3.group(2)));
            i = i2;
        }
        if (ready()) {
            MAIN.post(new Runnable() { // from class: com.codex.uctokencapture.HookEntry.12
                @Override // java.lang.Runnable
                public void run() {
                    HookEntry.autoCopy();
                    HookEntry.saveCache();
                    HookEntry.saveFile();
                    if (!HookEntry.popped) {
                        HookEntry.showOnce(true);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String decode(String str) {
        if (str == null) {
            return "";
        }
        String trim = str.trim();
        if ((trim.startsWith("\"") && trim.endsWith("\"")) || (trim.startsWith("'") && trim.endsWith("'"))) {
            trim = trim.substring(1, trim.length() - 1);
        }
        int i = 0;
        while (i < 2 && trim.indexOf(37) >= 0) {
            try {
                String decode = URLDecoder.decode(trim, "UTF-8");
                if (decode.equals(trim)) {
                    break;
                }
                i++;
                trim = decode;
            } catch (Throwable th) {
            }
        }
        if (trim.indexOf(32) >= 0 && trim.matches("[A-Za-z0-9+/=_ -]+")) {
            trim = trim.replace(' ', '+');
        }
        return trim.trim();
    }

    private static boolean ok(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        String trim = str2.trim();
        if ("kps".equals(str)) {
            if (trim.length() < 48 || trim.length() > 512 || !trim.matches("[A-Za-z0-9+/=_-]+")) {
                return false;
            }
            return trim.length() >= 64 || trim.endsWith("=") || trim.endsWith("==");
        }
        if (!"ut".equals(str)) {
            return trim.length() >= 2 && trim.length() <= 512 && trim.indexOf(32) < 0;
        }
        if (trim.length() < 28 || trim.length() > 256) {
            return false;
        }
        return trim.matches("[A-Za-z0-9+/=_-]+");
    }

    private static int score(String str, String str2) {
        if (!ok(str, str2)) {
            return -1;
        }
        int length = str2.length();
        if (str2.endsWith("==")) {
            length += 30;
        } else if (str2.endsWith("=")) {
            length += 15;
        }
        if (str2.startsWith("AA")) {
            length += 20;
        }
        return str2.indexOf(43) >= 0 ? length + 5 : length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void put(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        if ("x-u-kps-wg".equals(lowerCase)) {
            lowerCase = "kps";
        }
        String[] strArr = KEEP;
        int length = strArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (strArr[i].equals(lowerCase)) {
                z = true;
                break;
            }
            i++;
        }
        if (z && ok(lowerCase, str2)) {
            synchronized (LOCK) {
                Map<String, String> map = TOK;
                String str3 = map.get(lowerCase);
                if (str3 != null) {
                    int score = score(lowerCase, str3);
                    int score2 = score(lowerCase, str2);
                    if (score2 < score) {
                        return;
                    }
                    if (score2 == score && str2.equals(str3)) {
                        return;
                    }
                }
                map.put(lowerCase, str2);
                XposedBridge.log("[UCTokenCapture] put " + lowerCase + " len=" + str2.length());
            }
        }
    }

    private static boolean ready() {
        boolean z;
        synchronized (LOCK) {
            Map<String, String> map = TOK;
            z = ok("kps", map.get("kps")) && ok("ut", map.get("ut"));
        }
        return z;
    }

    private static String line() {
        String str;
        synchronized (LOCK) {
            Map<String, String> map = TOK;
            String str2 = map.get("kps");
            String str3 = map.get("ut");
            if (ok("kps", str2) && ok("ut", str3)) {
                StringBuilder sb = new StringBuilder(512);
                sb.append("UC#kps=").append(str2).append("&ut=").append(str3);
                for (String str4 : KEEP) {
                    if (!"kps".equals(str4) && !"ut".equals(str4) && (str = TOK.get(str4)) != null && str.length() >= 2) {
                        sb.append('&').append(str4).append('=').append(str);
                    }
                }
                return sb.toString();
            }
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadCache() {
        try {
            if (app == null) {
                return;
            }
            SharedPreferences sharedPreferences = app.getSharedPreferences(PREFS, 0);
            synchronized (LOCK) {
                for (String str : KEEP) {
                    String string = sharedPreferences.getString(str, "");
                    if (ok(str, string)) {
                        TOK.put(str, string);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveCache() {
        try {
            if (app == null) {
                return;
            }
            SharedPreferences.Editor edit = app.getSharedPreferences(PREFS, 0).edit();
            synchronized (LOCK) {
                for (String str : KEEP) {
                    String str2 = TOK.get(str);
                    if (str2 != null) {
                        edit.putString(str, str2);
                    }
                }
            }
            edit.apply();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveFile() {
        String line = line();
        if (line.isEmpty()) {
            return;
        }
        try {
            Context context = app != null ? app : activity;
            if (context == null) {
                return;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                externalFilesDir = context.getFilesDir();
            }
            File file = new File(externalFilesDir, "uc_accounts.txt");
            FileOutputStream fileOutputStream = new FileOutputStream(file, false);
            fileOutputStream.write(line.getBytes("UTF-8"));
            fileOutputStream.close();
            XposedBridge.log("[UCTokenCapture] saved " + file.getAbsolutePath());
        } catch (Throwable th) {
            XposedBridge.log(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void autoCopy() {
        String line = line();
        if (line.isEmpty()) {
            return;
        }
        try {
            Context context = activity != null ? activity : app;
            if (context == null) {
                return;
            }
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("UC_ACCOUNTS", line));
            }
            XposedBridge.log("[UCTokenCapture] clipboard set len=" + line.length());
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showOnce(final boolean z) {
        if (!popped || z) {
            final String line = line();
            if (line.isEmpty()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (!popped || currentTimeMillis - lastPopupMs >= 8000) {
                final Activity activity2 = activity;
                if (activity2 == null || activity2.isFinishing()) {
                    autoCopy();
                    try {
                        if (app != null) {
                            Toast.makeText(app, "KPS/UT captured, copied to clipboard", 1).show();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        return;
                    }
                }
                AtomicBoolean atomicBoolean = DIALOG_OPEN;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        if (Looper.myLooper() != Looper.getMainLooper()) {
                            atomicBoolean.set(false);
                            MAIN.post(new Runnable() { // from class: com.codex.uctokencapture.HookEntry.13
                                @Override // java.lang.Runnable
                                public void run() {
                                    HookEntry.showOnce(z);
                                }
                            });
                            return;
                        }
                        try {
                            if (dialogRef != null && dialogRef.isShowing()) {
                                dialogRef.dismiss();
                            }
                        } catch (Throwable th2) {
                        }
                        float f = activity2.getResources().getDisplayMetrics().density;
                        int i = (int) (14.0f * f);
                        LinearLayout linearLayout = new LinearLayout(activity2);
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(i, i, i, i);
                        linearLayout.setBackgroundColor(Color.parseColor("#1B2733"));
                        TextView textView = new TextView(activity2);
                        textView.setText("Captured. Paste into UC_ACCOUNTS");
                        textView.setTextColor(Color.parseColor("#E3F2FD"));
                        textView.setTextSize(15.0f);
                        linearLayout.addView(textView);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(Color.parseColor("#0D1B22"));
                        gradientDrawable.setCornerRadius(12.0f * f);
                        gradientDrawable.setStroke(Math.max(1, (int) f), Color.parseColor("#4FC3F7"));
                        TextView textView2 = new TextView(activity2);
                        textView2.setText(line);
                        textView2.setTextIsSelectable(true);
                        textView2.setTypeface(Typeface.MONOSPACE);
                        textView2.setTextSize(13.0f);
                        textView2.setTextColor(Color.parseColor("#FAFAFA"));
                        textView2.setBackground(gradientDrawable);
                        textView2.setPadding(i, i, i, i);
                        ScrollView scrollView = new ScrollView(activity2);
                        scrollView.addView(textView2);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (f * 220.0f));
                        layoutParams.topMargin = i / 2;
                        linearLayout.addView(scrollView, layoutParams);
                        final AlertDialog create = new AlertDialog.Builder(activity2).setTitle("KPS / UT").setView(linearLayout).setPositiveButton("Copy", (DialogInterface.OnClickListener) null).setNegativeButton("Close", (DialogInterface.OnClickListener) null).setCancelable(true).create();
                        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.codex.uctokencapture.HookEntry$$ExternalSyntheticLambda0
                            @Override // android.content.DialogInterface.OnShowListener
                            public final void onShow(DialogInterface dialogInterface) {
                                HookEntry.lambda$showOnce$1(create, activity2, line, dialogInterface);
                            }
                        });
                        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.codex.uctokencapture.HookEntry$$ExternalSyntheticLambda1
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                HookEntry.lambda$showOnce$2(line, dialogInterface);
                            }
                        });
                        dialogRef = create;
                        create.show();
                        popped = true;
                        lastLine = line;
                        lastPopupMs = currentTimeMillis;
                        autoCopy();
                        XposedBridge.log("[UCTokenCapture] dialog shown");
                    } catch (Throwable th3) {
                        DIALOG_OPEN.set(false);
                        XposedBridge.log(th3);
                        autoCopy();
                        try {
                            Toast.makeText(activity2, "KPS/UT captured & copied", 1).show();
                        } catch (Throwable th4) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showOnce$1(AlertDialog alertDialog, final Activity activity2, final String str, DialogInterface dialogInterface) {
        try {
            if (alertDialog.getWindow() != null) {
                alertDialog.getWindow().getDecorView().setBackgroundColor(Color.parseColor("#1B2733"));
            }
            alertDialog.getButton(-1).setTextColor(Color.parseColor("#00E5FF"));
            alertDialog.getButton(-2).setTextColor(Color.parseColor("#ECEFF1"));
            alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.codex.uctokencapture.HookEntry$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HookEntry.lambda$showOnce$0(activity2, str, view);
                }
            });
        } catch (Throwable th) {
            XposedBridge.log(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showOnce$0(Activity activity2, String str, View view) {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) activity2.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("UC_ACCOUNTS", str));
            }
            Toast.makeText(activity2, "Copied", 0).show();
        } catch (Throwable th) {
            Toast.makeText(activity2, "Copy failed, long-press text", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showOnce$2(String str, DialogInterface dialogInterface) {
        dialogRef = null;
        DIALOG_OPEN.set(false);
        popped = true;
        lastLine = str;
        lastPopupMs = System.currentTimeMillis();
    }
}
