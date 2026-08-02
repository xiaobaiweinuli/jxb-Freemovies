package com.noah.adn.pangolin;

import com.bytedance.sdk.openadsdk.ComplianceInfo;
import com.noah.api.DownloadApkInfo;
import com.noah.baseutil.F;
import java.util.Map;
import java.util.Set;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class g extends com.noah.sdk.business.download.a {
    public final ComplianceInfo h;

    public g(com.noah.sdk.business.engine.c cVar, ComplianceInfo complianceInfo, com.noah.sdk.business.adn.adapter.a aVar) {
        super(cVar, aVar);
        ((com.noah.sdk.business.download.a) this).e = 2;
        this.h = complianceInfo;
    }

    public void a() {
        Set<String> keySet;
        ComplianceInfo complianceInfo = this.h;
        if (complianceInfo != null && !F.b(complianceInfo.getAppName())) {
            DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
            downloadApkInfo.appName = this.h.getAppName() == null ? "" : this.h.getAppName();
            downloadApkInfo.versionName = this.h.getAppVersion() == null ? "" : this.h.getAppVersion();
            downloadApkInfo.authorName = this.h.getDeveloperName() == null ? "" : this.h.getDeveloperName();
            downloadApkInfo.privacyAgreementUrl = this.h.getPrivacyUrl() == null ? "" : this.h.getPrivacyUrl();
            downloadApkInfo.functionDescUrl = this.h.getFunctionDescUrl() != null ? this.h.getFunctionDescUrl() : "";
            Map permissionsMap = this.h.getPermissionsMap();
            if (permissionsMap != null && (keySet = permissionsMap.keySet()) != null) {
                for (String str : keySet) {
                    if (F.c(str)) {
                        String str2 = (String) permissionsMap.get(str);
                        if (F.c(str2)) {
                            downloadApkInfo.permissions.add(str);
                            downloadApkInfo.permissionDescriptions.add(str2);
                        }
                    }
                }
            }
            super.a(downloadApkInfo);
            return;
        }
        a((DownloadApkInfo) null);
    }

    public DownloadApkInfo c() {
        Set<String> keySet;
        ComplianceInfo complianceInfo = this.h;
        if (complianceInfo == null || !F.c(complianceInfo.getAppName())) {
            return null;
        }
        DownloadApkInfo downloadApkInfo = new DownloadApkInfo();
        downloadApkInfo.appName = this.h.getAppName() == null ? "" : this.h.getAppName();
        downloadApkInfo.versionName = this.h.getAppVersion() == null ? "" : this.h.getAppVersion();
        downloadApkInfo.authorName = this.h.getDeveloperName() == null ? "" : this.h.getDeveloperName();
        downloadApkInfo.privacyAgreementUrl = this.h.getPrivacyUrl() == null ? "" : this.h.getPrivacyUrl();
        downloadApkInfo.functionDescUrl = this.h.getFunctionDescUrl() != null ? this.h.getFunctionDescUrl() : "";
        Map permissionsMap = this.h.getPermissionsMap();
        if (permissionsMap != null && (keySet = permissionsMap.keySet()) != null) {
            for (String str : keySet) {
                if (F.c(str)) {
                    String str2 = (String) permissionsMap.get(str);
                    if (F.c(str2)) {
                        downloadApkInfo.permissions.add(str);
                        downloadApkInfo.permissionDescriptions.add(str2);
                    }
                }
            }
        }
        return downloadApkInfo;
    }
}
