package com.noah.adn.kuaishou;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.sdk.api.KsImage;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class e extends FrameLayout {
    public static final double d = 1.7777777777777777d;
    public com.noah.sdk.ui.d c;

    public e(Context context, View view, KsImage ksImage, int i) {
        super(context);
        addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        if (ksImage != null) {
            this.c = new com.noah.sdk.ui.d(ksImage.getWidth(), ksImage.getHeight(), 1.7777777777777777d);
        } else if (i == 14) {
            this.c = new com.noah.sdk.ui.d(-1, -1, 0.5625d);
        } else {
            this.c = new com.noah.sdk.ui.d(-1, -1, 1.7777777777777777d);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.a(i, i2);
        measureChildren(View.MeasureSpec.makeMeasureSpec(this.c.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.c.a(), 1073741824));
        setMeasuredDimension(this.c.b(), this.c.a());
    }
}
