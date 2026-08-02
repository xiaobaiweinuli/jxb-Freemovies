package com.noah.adn.pangolin;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.noah.adn.pangolin.PangolinHelper;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.ThreadManager;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinBannerAdn extends com.noah.sdk.business.adn.c<TTNativeExpressAd> {
    public static final String b = "PangolinBannerAdn";
    public TTNativeExpressAd a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTAdNative.NativeExpressAdListener {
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

        public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
            try {
                this.a.d.onAdLoaded(new ArrayList(list));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements TTNativeExpressAd.ExpressAdInteractionListener {
        public b() {
        }

        public void onAdClicked(View view, int i) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.getSlotKey(), PangolinBannerAdn.b, new String[]{"pangolin banner onAdClicked"});
            PangolinBannerAdn pangolinBannerAdn = PangolinBannerAdn.this;
            pangolinBannerAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) pangolinBannerAdn).mAdAdapter);
        }

        public void onAdShow(View view, int i) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.getSlotKey(), PangolinBannerAdn.b, new String[]{"pangolin banner onAdShow"});
            PangolinBannerAdn pangolinBannerAdn = PangolinBannerAdn.this;
            pangolinBannerAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) pangolinBannerAdn).mAdAdapter);
        }

        public void onRenderFail(View view, String str, int i) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinBannerAdn.this).mAdTask.getSlotKey(), PangolinBannerAdn.b, new String[]{"pangolin banner onRenderFail: " + i + " " + str});
        }

        public void onRenderSuccess(View view, float f, float f2) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements PangolinHelper.d {
        public c() {
        }

        @Override // com.noah.adn.pangolin.PangolinHelper.d
        public void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj) {
            PangolinBannerAdn.this.sendAdEventCallBack(aVar, i, obj);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements Runnable {

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements TTAdDislike.DislikeInteractionCallback {
            public a() {
            }

            public void onCancel() {
            }

            public void onSelected(int i, String str, boolean z) {
                PangolinBannerAdn pangolinBannerAdn = PangolinBannerAdn.this;
                pangolinBannerAdn.sendCloseCallBack(((com.noah.sdk.business.adn.d) pangolinBannerAdn).mAdAdapter);
            }

            public void onShow() {
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TTNativeExpressAd tTNativeExpressAd;
            Activity activity = PangolinBannerAdn.this.getActivity();
            if (activity != null && (tTNativeExpressAd = PangolinBannerAdn.this.a) != null) {
                tTNativeExpressAd.setDislikeCallback(activity, new a());
            }
            TTNativeExpressAd tTNativeExpressAd2 = PangolinBannerAdn.this.a;
            if (tTNativeExpressAd2 != null) {
                tTNativeExpressAd2.render();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (((com.noah.sdk.business.adn.d) r3).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PangolinBannerAdn(com.noah.sdk.business.config.server.a r4, com.noah.sdk.business.engine.c r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.pangolin.PangolinBannerAdn.<init>(com.noah.sdk.business.config.server.a, com.noah.sdk.business.engine.c):void");
    }

    public View adChoiceView() {
        ImageView imageView = new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageBitmap(G.c("noah_pangolin_logo"));
        return imageView;
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        TTNativeExpressAd tTNativeExpressAd = this.a;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.destroy();
        }
        this.a = null;
    }

    public void fetchAd(b.d<TTNativeExpressAd> dVar) {
        super.fetchAd(dVar);
        TTAdSdk.getAdManager().createAdNative(getContext()).loadBannerExpressAd(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask).setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSupportDeepLink(true).setAdCount(1).setExpressViewAcceptedSize(f(), e()).build(), new a(dVar));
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

    public void onAdResponse(List<TTNativeExpressAd> list) {
        TTNativeExpressAd tTNativeExpressAd = list.get(0);
        this.a = tTNativeExpressAd;
        com.noah.sdk.business.ad.g a2 = a(tTNativeExpressAd, "", getFinalPrice(tTNativeExpressAd), getRealTimePriceFromSDK(this.a), f(), e(), (JSONObject) null, (JSONObject) null);
        if (F.c("")) {
            a2.b(1058, "");
        }
        PangolinHelper.a(a2, (Map<String, Object>) this.a.getMediaExtraInfo());
        this.a.setExpressInteractionListener(new b());
        if (this.a.getInteractionType() == 4) {
            this.a.setDownloadListener(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, new c()));
        }
        ThreadManager.post(2, new d());
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        TTNativeExpressAd tTNativeExpressAd = this.a;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.loss((Double) null, (String) null, (String) null);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.a != null) {
            RunLog.i(b, "notifyBid win", new Object[0]);
            this.a.win(Double.valueOf(-1.0d));
        }
    }

    public View view() {
        TTNativeExpressAd tTNativeExpressAd = this.a;
        if (tTNativeExpressAd != null) {
            return tTNativeExpressAd.getExpressAdView();
        }
        return null;
    }

    public final int e() {
        if (((com.noah.sdk.business.adn.d) this).mAdTask.E() != null) {
            return ((com.noah.sdk.business.adn.d) this).mAdTask.E().y;
        }
        return -1;
    }

    public final int f() {
        if (((com.noah.sdk.business.adn.d) this).mAdTask.E() != null) {
            return ((com.noah.sdk.business.adn.d) this).mAdTask.E().x;
        }
        return -1;
    }
}
