package com.noah.adn.tencent;

import com.noah.api.CustomizeVideo;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class g implements CustomizeVideo {
    public final com.qq.e.ads.nativ.CustomizeVideo a;
    public final int b;

    public g(com.qq.e.ads.nativ.CustomizeVideo customizeVideo, int i) {
        this.a = customizeVideo;
        this.b = i;
    }

    public long getVideoDuration() {
        return this.b;
    }

    public String getVideoUrl() {
        return this.a.getVideoUrl();
    }

    public void reportVideoCompleted(long j) {
        this.a.reportVideoCompleted();
    }

    public void reportVideoError(long j, int i, int i2) {
        this.a.reportVideoError(j, i, i2);
    }

    public void reportVideoPause(long j) {
        this.a.reportVideoPause(j);
    }

    public void reportVideoPreload() {
        this.a.reportVideoPreload();
    }

    public void reportVideoQuit(long j) {
    }

    public void reportVideoResume(long j) {
        this.a.reportVideoResume(j);
    }

    public void reportVideoStart(boolean z, long j) {
        this.a.reportVideoStart();
    }
}
