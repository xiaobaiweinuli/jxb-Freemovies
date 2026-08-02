package com.noah.adn.tencent;

import com.noah.api.DownloadApkInfo;
import com.noah.baseutil.F;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class e extends com.noah.sdk.business.download.a {
    public final NativeUnifiedADAppMiitInfo h;

    public e(com.noah.sdk.business.engine.c cVar, NativeUnifiedADAppMiitInfo nativeUnifiedADAppMiitInfo, com.noah.sdk.business.adn.adapter.a aVar) {
        super(cVar, aVar);
        ((com.noah.sdk.business.download.a) this).e = 3;
        this.h = nativeUnifiedADAppMiitInfo;
    }

    public void a() {
        NativeUnifiedADAppMiitInfo nativeUnifiedADAppMiitInfo = this.h;
        if (nativeUnifiedADAppMiitInfo != null && !F.b(nativeUnifiedADAppMiitInfo.getAppName())) {
            DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
            downloadApkInfo.appName = this.h.getAppName() == null ? "" : this.h.getAppName();
            downloadApkInfo.versionName = this.h.getVersionName() == null ? "" : this.h.getVersionName();
            downloadApkInfo.authorName = this.h.getAuthorName() == null ? "" : this.h.getAuthorName();
            downloadApkInfo.privacyAgreementUrl = this.h.getPrivacyAgreement() == null ? "" : this.h.getPrivacyAgreement();
            downloadApkInfo.fileSize = this.h.getPackageSizeBytes();
            downloadApkInfo.functionDescUrl = this.h.getDescriptionUrl() == null ? "" : this.h.getDescriptionUrl();
            downloadApkInfo.permissionUrl = this.h.getPermissionsUrl() == null ? "" : this.h.getPermissionsUrl();
            com.noah.sdk.business.adn.adapter.a b = b();
            if (b != null && b.m().h1() != null) {
                String url = b.m().h1().getUrl();
                downloadApkInfo.iconUrl = url != null ? url : "";
            }
            super.a(downloadApkInfo);
            return;
        }
        a((DownloadApkInfo) null);
    }
}
