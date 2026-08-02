package com.noah.adn.kuaishou;

import com.kwad.sdk.api.KsNativeAd;
import com.noah.api.CustomizeVideo;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class d implements CustomizeVideo {
    public final KsNativeAd a;

    public d(KsNativeAd ksNativeAd) {
        this.a = ksNativeAd;
    }

    public long getVideoDuration() {
        return this.a.getVideoDuration();
    }

    public String getVideoUrl() {
        return this.a.getVideoUrl();
    }

    public void reportVideoCompleted(long j) {
        this.a.reportAdVideoPlayEnd();
    }

    public void reportVideoError(long j, int i, int i2) {
    }

    public void reportVideoPause(long j) {
    }

    public void reportVideoPreload() {
    }

    public void reportVideoQuit(long j) {
    }

    public void reportVideoResume(long j) {
    }

    public void reportVideoStart(boolean z, long j) {
        this.a.reportAdVideoPlayStart();
    }
}
