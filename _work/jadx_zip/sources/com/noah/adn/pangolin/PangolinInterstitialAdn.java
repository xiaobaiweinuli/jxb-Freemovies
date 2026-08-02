package com.noah.adn.pangolin;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.noah.adn.pangolin.PangolinHelper;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinInterstitialAdn extends com.noah.sdk.business.adn.j<TTFullScreenVideoAd> implements TTFullScreenVideoAd.FullScreenVideoAdInteractionListener {
    public static final String b = "PangolinInterstitialAdn";
    public TTFullScreenVideoAd a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTAdNative.FullScreenVideoAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onError(int i, String str) {
            try {
                v.b("Noah-Core", PangolinInterstitialAdn.b, new String[]{"onAdError", "error code:" + i + " error message: " + str});
                this.a.d.a(new AdError(i, str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(tTFullScreenVideoAd);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onFullScreenVideoCached() {
        }

        public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements PangolinHelper.d {
        public b() {
        }

        @Override // com.noah.adn.pangolin.PangolinHelper.d
        public void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj) {
            PangolinInterstitialAdn.this.sendAdEventCallBack(aVar, i, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (((com.noah.sdk.business.adn.d) r3).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PangolinInterstitialAdn(com.noah.sdk.business.config.server.a r4, com.noah.sdk.business.engine.c r5) {
        /*
            r3 = this;
            r3.<init>(r4, r5)
            com.noah.sdk.business.engine.c r4 = r3.mAdTask
            com.noah.sdk.business.engine.a r4 = r4.c()
            com.noah.api.SdkConfig r4 = r4.getSdkConfig()
            boolean r4 = r4.useLocation()
            if (r4 == 0) goto L27
            com.noah.sdk.business.engine.c r4 = r3.mAdTask
            com.noah.sdk.business.engine.a r4 = r4.c()
            com.noah.sdk.business.config.server.d r4 = r4.e()
            java.lang.String r0 = "use_ad_sdk_location"
            r1 = 1
            int r4 = r4.getGlobalSdkConfigInt(r0, r1)
            if (r4 != r1) goto L27
            goto L28
        L27:
            r1 = 0
        L28:
            com.noah.sdk.business.engine.c r4 = r3.mAdTask
            com.noah.sdk.business.engine.a r4 = r4.c()
            com.noah.api.SdkConfig r4 = r4.getSdkConfig()
            java.lang.String r4 = r4.getExtraDataString()
            com.noah.sdk.business.config.server.a r0 = r3.mAdnInfo
            java.lang.String r0 = r0.f()
            com.noah.sdk.business.config.server.a r2 = r3.mAdnInfo
            java.lang.String r2 = r2.o()
            com.noah.adn.pangolin.PangolinHelper.a(r5, r0, r2, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.pangolin.PangolinInterstitialAdn.<init>(com.noah.sdk.business.config.server.a, com.noah.sdk.business.engine.c):void");
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        this.a = null;
    }

    public void fetchAd(b.d<TTFullScreenVideoAd> dVar) {
        super.fetchAd(dVar);
        TTAdSdk.getAdManager().createAdNative(getContext()).loadFullScreenVideoAd(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask).setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setExpressViewAcceptedSize(500.0f, 500.0f).setSupportDeepLink(true).setOrientation(1).build(), new a(dVar));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof TTFullScreenVideoAd) || (mediaExtraInfo = ((TTFullScreenVideoAd) obj).getMediaExtraInfo()) == null) {
            return -1.0d;
        }
        if (mediaExtraInfo.get("price") instanceof Integer) {
            return ((Integer) r3).intValue();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || this.a == null) ? false : true;
    }

    public boolean isValid() {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.a;
        if (tTFullScreenVideoAd == null) {
            return false;
        }
        return System.currentTimeMillis() < tTFullScreenVideoAd.getExpirationTimestamp();
    }

    public void onAdClose() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin interstitial closed"});
        sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<TTFullScreenVideoAd> list) {
        String str;
        String str2;
        TTFullScreenVideoAd tTFullScreenVideoAd = list.get(0);
        this.a = tTFullScreenVideoAd;
        JSONObject a2 = PangolinHelper.a(PangolinHelper.q, tTFullScreenVideoAd);
        if (a2 == null) {
            str = "";
            str2 = "";
        } else {
            String a3 = PangolinHelper.a(a2);
            str = PangolinHelper.b(a2);
            str2 = a3;
        }
        TTFullScreenVideoAd tTFullScreenVideoAd2 = this.a;
        com.noah.sdk.business.ad.g a4 = a(tTFullScreenVideoAd2, str2, getFinalPrice(tTFullScreenVideoAd2), getRealTimePriceFromSDK(this.a), a2);
        if (F.c(str)) {
            a4.b(1058, str);
        }
        PangolinHelper.a(a4, (Map<String, Object>) this.a.getMediaExtraInfo());
    }

    public void onAdShow() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin interstitial show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onAdVideoBarClick() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin interstitial clicked"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onSkippedVideo() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin interstitial skipped"});
    }

    public void onVideoComplete() {
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.a;
        if (tTFullScreenVideoAd != null) {
            tTFullScreenVideoAd.loss((Double) null, (String) null, (String) null);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        TTFullScreenVideoAd tTFullScreenVideoAd = this.a;
        if (tTFullScreenVideoAd != null) {
            tTFullScreenVideoAd.win(Double.valueOf(-1.0d));
        }
    }

    public void show() {
        TTFullScreenVideoAd tTFullScreenVideoAd;
        try {
            Activity activity = ((com.noah.sdk.business.adn.d) this).mAdTask.b() == null ? null : (Activity) ((com.noah.sdk.business.adn.d) this).mAdTask.b().get();
            if (activity != null && ((com.noah.sdk.business.adn.d) this).mAdAdapter != null && (tTFullScreenVideoAd = this.a) != null) {
                tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(this);
                this.a.setDownloadListener(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, new b()));
                ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
                this.a.showFullScreenVideoAd(activity);
                return;
            }
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin interstitial screen show failed by activity is null"});
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
