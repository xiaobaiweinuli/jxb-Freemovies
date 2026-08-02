package com.noah.adn.tencent;

import com.noah.api.DownloadApkInfo;
import com.noah.baseutil.F;
import com.noah.sdk.common.net.request.k;
import com.noah.sdk.common.net.request.n;
import com.noah.sdk.common.net.request.p;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;
import java.io.IOException;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class c extends com.noah.sdk.business.download.a {
    public static final String j = "&resType=api";
    public String h;
    public NativeUnifiedADAppMiitInfo i;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements com.noah.sdk.common.net.request.b {
        public a() {
        }

        public void a(n nVar, k kVar) {
            c.super.a(null);
        }

        public void a(p pVar) throws k {
            DownloadApkInfo downloadApkInfo;
            if (pVar != null && pVar.d() == 200) {
                try {
                    downloadApkInfo = com.noah.sdk.util.i.a(pVar.a().C());
                } catch (IOException e) {
                    e.printStackTrace();
                }
                c.super.a(downloadApkInfo);
            }
            downloadApkInfo = null;
            c.super.a(downloadApkInfo);
        }
    }

    public c(com.noah.sdk.business.engine.c cVar, String str, NativeUnifiedADAppMiitInfo nativeUnifiedADAppMiitInfo, com.noah.sdk.business.adn.adapter.a aVar) {
        super(cVar, aVar);
        ((com.noah.sdk.business.download.a) this).e = 3;
        this.h = str;
        this.i = nativeUnifiedADAppMiitInfo;
    }

    public void a() {
        if (F.b(this.h)) {
            a((DownloadApkInfo) null);
            return;
        }
        n.a g = n.g();
        g.c(this.h);
        new com.noah.sdk.common.net.request.e().b(g.a()).a(new a());
    }
}
