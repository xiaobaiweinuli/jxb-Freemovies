package com.noah.adn.pangolin;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTImage;
import com.noah.api.INativeAdImageLayout;
import com.noah.common.Image;
import java.util.ArrayList;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class i extends FrameLayout {
    public static final double f = 1.7777777777777777d;
    public com.noah.sdk.ui.d c;
    public View d;
    public boolean e;

    public i(Context context, com.noah.sdk.business.engine.c cVar, View view, TTImage tTImage, double d, boolean z) {
        super(context);
        this.e = z;
        a(view);
        if (tTImage != null) {
            Image image = new Image(tTImage.getImageUrl(), tTImage.getWidth(), tTImage.getHeight(), 1.7777777777777777d);
            ArrayList arrayList = new ArrayList();
            arrayList.add(image);
            com.noah.sdk.business.render.view.c cVar2 = new com.noah.sdk.business.render.view.c(context, arrayList, cVar.getRequestInfo().requestImageWidth, cVar.getRequestInfo().requestImageHeight);
            this.d = cVar2;
            addView((View) cVar2, (ViewGroup.LayoutParams) new FrameLayout.LayoutParams(-1, -1, 17));
            this.c = new com.noah.sdk.ui.d(tTImage.getWidth(), tTImage.getHeight(), 1.7777777777777777d);
        } else {
            this.c = new com.noah.sdk.ui.d(-1, -1, 1.7777777777777777d);
        }
        this.c.a(d);
    }

    public void a(View view) {
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.e) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.a(i, i2);
        measureChildren(View.MeasureSpec.makeMeasureSpec(this.c.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.c.a(), 1073741824));
        setMeasuredDimension(this.c.b(), this.c.a());
    }

    public void a() {
        INativeAdImageLayout iNativeAdImageLayout = this.d;
        if (iNativeAdImageLayout instanceof INativeAdImageLayout) {
            iNativeAdImageLayout.destroy();
            this.d = null;
        }
    }

    public i(Context context, com.noah.sdk.business.engine.c cVar, TTImage tTImage, double d, boolean z) {
        this(context, cVar, null, tTImage, d, z);
    }
}
