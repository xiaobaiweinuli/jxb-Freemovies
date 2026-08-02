package com.noah.adn.mimo;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import com.miui.zeus.mimo.sdk.MimoSdk;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b extends ContextWrapper {
    public static final String a = "MimoContextWrapper";

    public b(Context context) {
        super(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        Log.i(a, "getClassLoader");
        return MimoSdk.class.getClassLoader();
    }
}
