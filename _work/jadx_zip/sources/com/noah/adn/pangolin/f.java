package com.noah.adn.pangolin;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class f extends FrameLayout {
    public final com.noah.sdk.ui.d c;

    public f(Context context, int i, int i2) {
        super(context);
        this.c = new com.noah.sdk.ui.d(i, i2, 1.7777777777777777d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.a(i, i2);
        measureChildren(View.MeasureSpec.makeMeasureSpec(this.c.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.c.a(), 1073741824));
        setMeasuredDimension(this.c.b(), this.c.a());
    }
}
