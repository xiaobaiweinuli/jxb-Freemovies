package com.noah.adn.kuaishou;

import android.text.TextUtils;
import com.kwad.sdk.api.KsNativeAd;
import com.noah.api.DownloadApkInfo;
import com.noah.baseutil.F;
import java.util.ArrayList;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b extends com.noah.sdk.business.download.a {
    public KsNativeAd h;

    public b(com.noah.sdk.business.engine.c cVar, KsNativeAd ksNativeAd, com.noah.sdk.business.adn.adapter.a aVar) {
        super(cVar, aVar);
        ((com.noah.sdk.business.download.a) this).e = 8;
        this.h = ksNativeAd;
    }

    public void a() {
        KsNativeAd ksNativeAd = this.h;
        if (ksNativeAd != null && !F.b(ksNativeAd.getAppName())) {
            DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
            downloadApkInfo.appName = this.h.getAppName() == null ? "" : this.h.getAppName();
            downloadApkInfo.versionName = this.h.getAppVersion() == null ? "" : this.h.getAppVersion();
            downloadApkInfo.authorName = this.h.getProductName();
            downloadApkInfo.iconUrl = this.h.getAppIconUrl() == null ? "" : this.h.getAppIconUrl();
            downloadApkInfo.privacyAgreementUrl = this.h.getAppPrivacyUrl() == null ? "" : this.h.getAppPrivacyUrl();
            downloadApkInfo.fileSize = this.h.getAppPackageSize();
            downloadApkInfo.functionDescUrl = this.h.getIntroductionInfoUrl() != null ? this.h.getIntroductionInfoUrl() : "";
            String permissionInfo = this.h.getPermissionInfo();
            if (!TextUtils.isEmpty(permissionInfo)) {
                ArrayList arrayList = new ArrayList();
                downloadApkInfo.permissions = arrayList;
                arrayList.add(permissionInfo);
                ArrayList arrayList2 = new ArrayList();
                downloadApkInfo.permissionDescriptions = arrayList2;
                arrayList2.add(permissionInfo);
            }
            super.a(downloadApkInfo);
            return;
        }
        super.a((DownloadApkInfo) null);
    }

    public DownloadApkInfo c() {
        return null;
    }
}
