package com.noah.adn.pangolin;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.AdSlot;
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
public class PangolinFullScreenAdn extends com.noah.sdk.business.adn.f<TTFullScreenVideoAd> implements TTFullScreenVideoAd.FullScreenVideoAdInteractionListener {
    public static final String b = "PangolinFullScreenAdn";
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

        public void onFullScreenVideoCached(TTFullScreenVideoAd tTFullScreenVideoAd) {
        }

        public void onFullScreenVideoCached() {
            try {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinFullScreenAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinFullScreenAdn.this).mAdTask.getSlotKey(), PangolinFullScreenAdn.b, new String[]{"onFullScreenVideoCached, can play video"});
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements PangolinHelper.d {
        public b() {
        }

        @Override // com.noah.adn.pangolin.PangolinHelper.d
        public void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj) {
            PangolinFullScreenAdn.this.sendAdEventCallBack(aVar, i, obj);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (((com.noah.sdk.business.adn.d) r3).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PangolinFullScreenAdn(com.noah.sdk.business.config.server.a r4, com.noah.sdk.business.engine.c r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.pangolin.PangolinFullScreenAdn.<init>(com.noah.sdk.business.config.server.a, com.noah.sdk.business.engine.c):void");
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        this.a = null;
    }

    public void fetchAd(b.d<TTFullScreenVideoAd> dVar) {
        AdSlot build;
        super.fetchAd(dVar);
        TTAdNative createAdNative = TTAdSdk.getAdManager().createAdNative(getContext());
        boolean z = ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "use_template_ad", -1L) == 1;
        if (!((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().pangolinFullScreenVideoUseTemplateAd && !z) {
            build = PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask).setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSupportDeepLink(true).setOrientation(1).build();
        } else {
            build = PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask).setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setExpressViewAcceptedSize(500.0f, 500.0f).setSupportDeepLink(true).setOrientation(1).build();
        }
        createAdNative.loadFullScreenVideoAd(build, new a(dVar));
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
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin full screen closed"});
        sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<TTFullScreenVideoAd> list) {
        TTFullScreenVideoAd tTFullScreenVideoAd = list.get(0);
        this.a = tTFullScreenVideoAd;
        tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(this);
        TTFullScreenVideoAd tTFullScreenVideoAd2 = this.a;
        com.noah.sdk.business.ad.g a2 = a(tTFullScreenVideoAd2, "", getFinalPrice(tTFullScreenVideoAd2), getRealTimePriceFromSDK(this.a), (JSONObject) null);
        if (F.c("")) {
            a2.b(1058, "");
        }
        PangolinHelper.a(a2, (Map<String, Object>) this.a.getMediaExtraInfo());
        this.a.setDownloadListener(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, new b()));
    }

    public void onAdShow() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin full screen show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onAdVideoBarClick() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin full screen clicked"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onSkippedVideo() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin full screen skipped"});
    }

    public void onVideoComplete() {
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void pause() {
    }

    public void resume() {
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
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            Activity activity = getActivity();
            if (activity != null && (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) != null && this.a != null) {
                aVar.O();
                this.a.showFullScreenVideoAd(activity);
            } else {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"pangolin full screen show failed by activity is null"});
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
