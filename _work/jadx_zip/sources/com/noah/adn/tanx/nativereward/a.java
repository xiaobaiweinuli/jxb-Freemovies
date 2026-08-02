package com.noah.adn.tanx.nativereward;

import com.noah.api.RequestInfo;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class a extends com.noah.adn.huichuan.api.a {
    public com.noah.sdk.business.engine.c b;
    public com.noah.sdk.business.config.server.a c;

    public a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        this.b = cVar;
        this.c = aVar;
    }

    public String e() {
        return "";
    }

    public com.noah.sdk.business.config.server.a getAdnInfo() {
        return this.c;
    }

    public RequestInfo getRequestInfo() {
        return this.b.getRequestInfo();
    }

    public String getSlotKey() {
        return this.b.getSlotKey();
    }

    public long h() {
        if (q() == null) {
            return 0L;
        }
        return q().a(this.b.getSlotKey(), this.c.i(), "hcsdk_video_close_button_after", 0L);
    }

    public String l() {
        return this.b.getRequestInfo().sceneName;
    }

    public boolean p() {
        return q() != null && q().b(this.b.getSlotKey(), "tanx_native_reward_check_duration", 1) == 1;
    }

    public int r() {
        return 0;
    }

    public com.noah.sdk.business.engine.c s() {
        return this.b;
    }

    public boolean u() {
        return this.b.getRequestInfo().requireMobileNetworkDownloadConfirm;
    }
}
