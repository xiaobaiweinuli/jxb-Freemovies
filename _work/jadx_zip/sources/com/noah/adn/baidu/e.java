package com.noah.adn.baidu;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.baidu.mobads.sdk.api.FeedPortraitVideoView;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.noah.api.delegate.IVideoLifeCallback;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class e extends FrameLayout {
    public static final double l = 1.7777777777777777d;
    public final int c;
    public com.noah.sdk.ui.d d;
    public FeedPortraitVideoView e;
    public NativeResponse f;
    public boolean g;
    public boolean h;
    public d i;
    public boolean j;
    public MotionEvent k;

    public e(Context context, View view, NativeResponse nativeResponse, boolean z, boolean z2, IVideoLifeCallback iVideoLifeCallback) {
        super(context);
        int i;
        int i2;
        this.f = nativeResponse;
        if (view instanceof FeedPortraitVideoView) {
            FeedPortraitVideoView feedPortraitVideoView = (FeedPortraitVideoView) view;
            this.e = feedPortraitVideoView;
            this.i = new d(feedPortraitVideoView, iVideoLifeCallback);
        }
        this.h = z2;
        this.g = z;
        addView(view, new FrameLayout.LayoutParams(-1, -1, 17));
        if (nativeResponse != null) {
            i = nativeResponse.getMainPicWidth();
            i2 = nativeResponse.getMainPicHeight();
        } else {
            i = 0;
            i2 = 0;
        }
        this.d = new com.noah.sdk.ui.d(i, i2, 1.7777777777777777d);
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void a() {
        FeedPortraitVideoView feedPortraitVideoView = this.e;
        if (feedPortraitVideoView != null) {
            if (feedPortraitVideoView.isPlaying()) {
                this.e.pause();
            } else {
                this.e.resume();
            }
        }
    }

    public void b() {
        d dVar = this.i;
        if (dVar != null) {
            dVar.c();
        }
    }

    public void c() {
        d dVar = this.i;
        if (dVar != null) {
            dVar.d();
        }
    }

    public void d() {
        d dVar = this.i;
        if (dVar != null) {
            dVar.e();
        }
    }

    public void e() {
        d dVar = this.i;
        if (dVar != null) {
            dVar.f();
        }
    }

    public void f() {
        d dVar = this.i;
        if (dVar != null) {
            dVar.g();
        }
    }

    public FeedPortraitVideoView getFeedPortraitVideoView() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        FeedPortraitVideoView feedPortraitVideoView;
        NativeResponse nativeResponse;
        super.onAttachedToWindow();
        if (!this.h || (feedPortraitVideoView = this.e) == null || (nativeResponse = this.f) == null) {
            return;
        }
        feedPortraitVideoView.setAdData(nativeResponse);
        if (this.g) {
            this.e.play();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        FeedPortraitVideoView feedPortraitVideoView;
        super.onDetachedFromWindow();
        if (this.h && (feedPortraitVideoView = this.e) != null) {
            feedPortraitVideoView.stop();
        }
        d dVar = this.i;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.a(i, i2);
        measureChildren(View.MeasureSpec.makeMeasureSpec(this.d.b(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.d.a(), 1073741824));
        setMeasuredDimension(this.d.b(), this.d.a());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.j) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.k = motionEvent;
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (!a(motionEvent)) {
                return super.onTouchEvent(motionEvent);
            }
            a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void a(boolean z) {
        this.j = z;
    }

    public final boolean a(MotionEvent motionEvent) {
        return this.k != null && Math.sqrt(Math.pow((double) (motionEvent.getRawX() - this.k.getRawX()), 2.0d) + Math.pow((double) (motionEvent.getRawY() - this.k.getRawY()), 2.0d)) <= ((double) this.c);
    }
}
