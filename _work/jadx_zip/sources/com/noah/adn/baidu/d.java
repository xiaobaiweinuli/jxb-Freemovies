package com.noah.adn.baidu;

import android.os.Handler;
import android.os.Message;
import com.baidu.mobads.sdk.api.FeedPortraitVideoView;
import com.noah.api.delegate.IVideoLifeCallback;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class d {
    public static final int d = 1;
    public FeedPortraitVideoView a;
    public IVideoLifeCallback b;
    public final Handler c = new a();

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            d dVar;
            FeedPortraitVideoView feedPortraitVideoView;
            super.handleMessage(message);
            if (message.what != 1 || (feedPortraitVideoView = (dVar = d.this).a) == null) {
                return;
            }
            dVar.a(feedPortraitVideoView.getCurrentPosition(), d.this.a.getDuration());
            sendEmptyMessageDelayed(1, 1000L);
        }
    }

    public d(FeedPortraitVideoView feedPortraitVideoView, IVideoLifeCallback iVideoLifeCallback) {
        this.a = feedPortraitVideoView;
        this.b = iVideoLifeCallback;
    }

    public final void a(long j, long j2) {
        IVideoLifeCallback iVideoLifeCallback = this.b;
        if (iVideoLifeCallback == null || this.a == null) {
            return;
        }
        iVideoLifeCallback.onProgress(j, j2);
    }

    public final float b() {
        FeedPortraitVideoView feedPortraitVideoView = this.a;
        if (feedPortraitVideoView == null || feedPortraitVideoView.getDuration() == 0) {
            return -1.0f;
        }
        return (((float) this.a.getCurrentPosition()) * 1.0f) / ((float) this.a.getDuration());
    }

    public void c() {
        h();
    }

    public void d() {
        h();
    }

    public void e() {
        h();
    }

    public void f() {
        i();
    }

    public void g() {
        i();
    }

    public final void h() {
        this.c.removeMessages(1);
    }

    public final void i() {
        h();
        this.c.sendEmptyMessage(1);
    }

    public void a() {
        h();
        this.b = null;
    }
}
