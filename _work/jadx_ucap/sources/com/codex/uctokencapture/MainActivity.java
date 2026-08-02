package com.codex.uctokencapture;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: classes.dex */
public class MainActivity extends Activity {
    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = (int) (getResources().getDisplayMetrics().density * 16.0f);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#102027"));
        linearLayout.setPadding(i, i, i, i);
        TextView textView = new TextView(this);
        textView.setText("UC KPS/UT Capture v4");
        textView.setTextColor(Color.parseColor("#00E5FF"));
        textView.setTextSize(2, 20.0f);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("1. Install this APK\n2. Enable in LSPosed\n3. Scope: com.ucmobile.lite ONLY\n4. Force-stop UC Lite, then open it\n5. Open welfare/task page, wait network\n6. Popup shows UC#kps=...&ut=...\n7. Tap Copy, paste to UC_ACCOUNTS\n\nBackup file: Android/data/com.ucmobile.lite/files/uc_accounts.txt\nLog tag: UCTokenCapture");
        textView2.setTextColor(Color.parseColor("#ECEFF1"));
        textView2.setTextSize(2, 15.0f);
        textView2.setPadding(0, i, 0, 0);
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(textView2);
        linearLayout.addView(scrollView);
        setContentView(linearLayout);
    }
}
