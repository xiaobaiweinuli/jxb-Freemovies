package com.noah.adn.pangolin;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdLoadType;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinDrawAdn extends com.noah.sdk.business.adn.e<TTNativeExpressAd> {
    public static final String b = "PangolinDrawAdn";
    public TTNativeExpressAd a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTAdNative.NativeExpressAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onError(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }

        public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
            this.a.d.onAdLoaded(new ArrayList(list));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements TTNativeExpressAd.ExpressAdInteractionListener {
        public b() {
        }

        public void onAdClicked(View view, int i) {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter);
        }

        public void onAdShow(View view, int i) {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter);
        }

        public void onRenderFail(View view, String str, int i) {
        }

        public void onRenderSuccess(View view, float f, float f2) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements TTNativeExpressAd.ExpressVideoAdListener {
        public c() {
        }

        public void onClickRetry() {
        }

        public void onProgressUpdate(long j, long j2) {
        }

        public void onVideoAdComplete() {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter, 4, null);
        }

        public void onVideoAdContinuePlay() {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter, 9, null);
        }

        public void onVideoAdPaused() {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter, 8, null);
        }

        public void onVideoAdStartPlay() {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter, 1, null);
        }

        public void onVideoError(int i, int i2) {
        }

        public void onVideoLoad() {
            PangolinDrawAdn pangolinDrawAdn = PangolinDrawAdn.this;
            pangolinDrawAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinDrawAdn).mAdAdapter, 45, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (((com.noah.sdk.business.adn.d) r3).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PangolinDrawAdn(com.noah.sdk.business.config.server.a r4, com.noah.sdk.business.engine.c r5) {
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
            java.lang.String r5 = "use_ad_sdk_location"
            r0 = 1
            int r4 = r4.getGlobalSdkConfigInt(r5, r0)
            if (r4 != r0) goto L27
            goto L28
        L27:
            r0 = 0
        L28:
            com.noah.sdk.business.engine.c r4 = r3.mAdTask
            com.noah.sdk.business.engine.a r4 = r4.c()
            com.noah.api.SdkConfig r4 = r4.getSdkConfig()
            java.lang.String r4 = r4.getExtraDataString()
            com.noah.sdk.business.engine.c r5 = r3.mAdTask
            com.noah.sdk.business.config.server.a r1 = r3.mAdnInfo
            java.lang.String r1 = r1.f()
            com.noah.sdk.business.config.server.a r2 = r3.mAdnInfo
            java.lang.String r2 = r2.o()
            com.noah.adn.pangolin.PangolinHelper.a(r5, r1, r2, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.pangolin.PangolinDrawAdn.<init>(com.noah.sdk.business.config.server.a, com.noah.sdk.business.engine.c):void");
    }

    public void destroy(com.noah.sdk.business.adn.adapter.c cVar) {
        ((com.noah.sdk.business.adn.d) this).mAdAdapter = null;
        TTNativeExpressAd tTNativeExpressAd = this.a;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
            this.a = null;
        }
    }

    public void fetchAd(b.d<TTNativeExpressAd> dVar) {
        super.fetchAd(dVar);
        TTAdSdk.getAdManager().createAdNative(getContext()).loadExpressDrawFeedAd(new AdSlot.Builder().setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize(com.noah.sdk.util.h.b(com.noah.sdk.business.engine.a.c(), com.noah.sdk.util.g.c(getContext())), com.noah.sdk.util.h.b(com.noah.sdk.business.engine.a.c(), com.noah.sdk.util.g.b(getContext()))).setAdLoadType(TTAdLoadType.LOAD).build(), new a(dVar));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof TTNativeExpressAd) || (mediaExtraInfo = ((TTNativeExpressAd) obj).getMediaExtraInfo()) == null) {
            return -1.0d;
        }
        if (mediaExtraInfo.get("price") instanceof Integer) {
            return ((Integer) r3).intValue();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return false;
    }

    public void notifyBid(boolean z) {
        if (this.a == null) {
            return;
        }
        RunLog.i(b, "%s notifyBid isWin: %s", new Object[]{getClass().getSimpleName(), String.valueOf(z)});
        if (z) {
            this.a.win(Double.valueOf(-1.0d));
        } else {
            this.a.loss((Double) null, "102", (String) null);
        }
    }

    public void onAdResponse(List<TTNativeExpressAd> list) {
        TTNativeExpressAd tTNativeExpressAd = list.get(0);
        this.a = tTNativeExpressAd;
        com.noah.sdk.business.ad.g buildProduct = buildProduct(tTNativeExpressAd);
        this.a.setExpressInteractionListener(new b());
        this.a.setVideoAdListener(new c());
        com.noah.sdk.business.adn.adapter.c cVar = new com.noah.sdk.business.adn.adapter.c(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
        ((com.noah.sdk.business.adn.d) this).mAdAdapter = cVar;
        ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(cVar);
    }

    public void render() {
        try {
            TTNativeExpressAd tTNativeExpressAd = this.a;
            if (tTNativeExpressAd != null) {
                tTNativeExpressAd.render();
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        notifyBid(false);
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        notifyBid(true);
    }

    public void show(com.noah.sdk.business.adn.adapter.c cVar, ViewGroup viewGroup) {
        View expressAdView;
        try {
            v.a("Noah-Core", b, new String[]{"call Pangolin draw ad show."});
            TTNativeExpressAd tTNativeExpressAd = this.a;
            if (tTNativeExpressAd == null || (expressAdView = tTNativeExpressAd.getExpressAdView()) == null) {
                return;
            }
            if (expressAdView.getParent() instanceof ViewGroup) {
                ((ViewGroup) expressAdView.getParent()).removeView(expressAdView);
            }
            viewGroup.addView(expressAdView, new ViewGroup.LayoutParams(-1, -1));
            com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
            if (aVar != null) {
                aVar.O();
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.noah.sdk.business.ad.g buildProduct(TTNativeExpressAd tTNativeExpressAd) {
        com.noah.sdk.business.ad.g buildProduct = super/*com.noah.sdk.business.adn.d*/.buildProduct(tTNativeExpressAd);
        buildProduct.b(1010, 12);
        JSONObject a2 = PangolinHelper.a(PangolinHelper.n, tTNativeExpressAd);
        if (a2 != null) {
            String a3 = PangolinHelper.a(a2);
            String b2 = PangolinHelper.b(a2);
            buildProduct.b(1021, a2.toString());
            if (F.c(b2)) {
                buildProduct.b(1058, b2);
            }
            if (F.c(a3)) {
                buildProduct.b(1049, a3);
            }
        }
        buildProduct.b(100, PangolinHelper.c(a2));
        buildProduct.b(301, PangolinHelper.a(a2, tTNativeExpressAd.getImageMode()));
        PangolinHelper.a(buildProduct, (Map<String, Object>) tTNativeExpressAd.getMediaExtraInfo());
        return buildProduct;
    }
}
