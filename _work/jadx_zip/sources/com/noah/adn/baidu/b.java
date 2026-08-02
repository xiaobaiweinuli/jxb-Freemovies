package com.noah.adn.baidu;

import com.baidu.mobads.sdk.api.NativeResponse;
import com.noah.api.DownloadApkInfo;
import com.noah.baseutil.F;
import com.noah.baseutil.v;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b extends com.noah.sdk.business.download.a {
    public static final String i = "BaiduDownloadApkInfoFetcher";
    public final NativeResponse h;

    public b(com.noah.sdk.business.engine.c cVar, NativeResponse nativeResponse, com.noah.sdk.business.adn.adapter.a aVar) {
        super(cVar, aVar);
        ((com.noah.sdk.business.download.a) this).e = 7;
        this.h = nativeResponse;
    }

    public void a() {
        NativeResponse nativeResponse = this.h;
        if (nativeResponse != null && nativeResponse.isNeedDownloadApp() && !F.b(this.h.getBrandName())) {
            DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
            downloadApkInfo.appName = this.h.getBrandName();
            downloadApkInfo.versionName = this.h.getAppVersion();
            downloadApkInfo.authorName = this.h.getPublisher();
            downloadApkInfo.iconUrl = this.h.getIconUrl();
            downloadApkInfo.privacyAgreementUrl = this.h.getAppPrivacyLink();
            downloadApkInfo.fileSize = this.h.getAppSize();
            downloadApkInfo.permissionUrl = this.h.getAppPermissionLink();
            downloadApkInfo.functionDescUrl = this.h.getAppFunctionLink();
            v.a("Noah-Debug", i, new String[]{"baidu fetch DownloadApkInfo success."});
            super.a(downloadApkInfo);
            return;
        }
        v.a("Noah-Debug", i, new String[]{"baidu fetch DownloadApkInfo fail."});
        super.a((DownloadApkInfo) null);
    }

    public DownloadApkInfo c() {
        if (((com.noah.sdk.business.download.a) this).f.getRequestInfo().suportCustomCtaDownload) {
            NativeResponse nativeResponse = this.h;
            if (nativeResponse != null && nativeResponse.isNeedDownloadApp() && !F.b(this.h.getBrandName())) {
                DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
                downloadApkInfo.appName = this.h.getBrandName();
                downloadApkInfo.versionName = this.h.getAppVersion();
                downloadApkInfo.authorName = this.h.getPublisher();
                downloadApkInfo.iconUrl = this.h.getIconUrl();
                downloadApkInfo.privacyAgreementUrl = this.h.getAppPrivacyLink();
                downloadApkInfo.fileSize = this.h.getAppSize();
                downloadApkInfo.permissionUrl = this.h.getAppPermissionLink();
                downloadApkInfo.functionDescUrl = this.h.getAppFunctionLink();
                v.a("Noah-Debug", i, new String[]{"baidu fetch DownloadApkInfo success."});
                return downloadApkInfo;
            }
            v.a("Noah-Debug", i, new String[]{"baidu fetch DownloadApkInfo fail."});
        }
        return null;
    }
}
