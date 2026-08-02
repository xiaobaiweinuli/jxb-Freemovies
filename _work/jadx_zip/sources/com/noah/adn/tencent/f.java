package com.noah.adn.tencent;

import android.view.ViewGroup;
import com.noah.logger.util.RunLog;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.comm.listeners.ADRewardListener;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class f extends com.noah.sdk.business.adn.adapter.f {
    public static final String L = "f";
    public i K;

    public f(com.noah.sdk.business.ad.g gVar, NativeUnifiedADData nativeUnifiedADData, com.noah.sdk.business.adn.i iVar, com.noah.sdk.business.engine.c cVar, ADRewardListener aDRewardListener) {
        super(gVar, iVar, cVar);
        if (cVar.getRequestInfo().adSlotType == 3) {
            this.K = new i(this, nativeUnifiedADData, aDRewardListener);
        }
    }

    public void b(boolean z) {
        super.b(z);
        i iVar = this.K;
        if (iVar != null) {
            iVar.a(z);
        }
    }

    public ViewGroup c0() {
        return ((com.noah.sdk.business.adn.adapter.f) this).G.getAdContainer(this, false);
    }

    public int g0() {
        i iVar = this.K;
        if (iVar != null) {
            return iVar.e();
        }
        return -1;
    }

    public void r0() {
        i iVar = this.K;
        if (iVar != null) {
            iVar.g();
        }
    }

    public void s0() {
        RunLog.d(L, "onADStatusChanged", new Object[0]);
        i iVar = this.K;
        if (iVar != null) {
            iVar.h();
        }
    }

    public void b() {
        super.b();
        i iVar = this.K;
        if (iVar != null) {
            iVar.c();
        }
    }
}
