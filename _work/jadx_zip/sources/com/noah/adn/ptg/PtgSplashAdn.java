package com.noah.adn.ptg;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.G;
import com.noah.sdk.util.g;
import com.ptg.adsdk.lib.PtgAdSdk;
import com.ptg.adsdk.lib.interf.PtgSplashAd;
import com.ptg.adsdk.lib.model.AdError;
import com.ptg.adsdk.lib.model.AdSlot;
import com.ptg.adsdk.lib.provider.PtgAdNative;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PtgSplashAdn extends o<PtgSplashAd> {
    public static final String c = "PtgSplashAdn";
    public PtgSplashAd b;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements PtgAdNative.SplashAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onError(AdError adError) {
            this.a.d.a(new com.noah.api.AdError(adError.getErrorCode(), adError.getMessage()));
        }

        public void onSplashAdLoad(PtgSplashAd ptgSplashAd) {
            Log.d(PtgSplashAdn.c, "onSplashAdLoad");
            ArrayList arrayList = new ArrayList();
            arrayList.add(ptgSplashAd);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onTimeout() {
            Log.d(PtgSplashAdn.c, "onTimeout");
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements PtgSplashAd.AdInteractionListener {
        public b() {
        }

        public void onAdClicked() {
            Log.d(PtgSplashAdn.c, "广告点击");
            PtgSplashAdn.this.onADClick();
        }

        public void onAdShow() {
            PtgSplashAdn.this.onADExpose();
        }

        public void onAdSkip() {
            Log.d(PtgSplashAdn.c, "onAdSkip");
            PtgSplashAdn.this.onADDismissed();
        }

        public void onAdTimeOver() {
            Log.d(PtgSplashAdn.c, "onAdTimeOver");
            PtgSplashAdn.this.onADDismissed();
        }

        public void onDismiss(int i) {
            Log.d(PtgSplashAdn.c, "onDismiss type=" + i);
        }

        public void onRenderError(AdError adError) {
            Log.d(PtgSplashAdn.c, "onRenderError：" + adError.getErrorCode() + " " + adError.getMessage());
        }

        public void onRenderSuccess() {
        }
    }

    public PtgSplashAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        PtgAdvertHelper.a(getContext(), ((d) this).mAdnInfo, ((d) this).mAdTask.c().getSdkConfig().useLocation() && ((d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        PtgSplashAd ptgSplashAd = this.b;
        if (ptgSplashAd != null) {
            ptgSplashAd.destroy();
            this.b = null;
        }
    }

    public void fetchAd(b.d<PtgSplashAd> dVar) {
        super.fetchAd(dVar);
        Context c2 = com.noah.sdk.business.engine.a.c();
        int c3 = ((d) this).mAdTask.getRequestInfo().requestImageWidth > 0 ? ((d) this).mAdTask.getRequestInfo().requestImageWidth : g.c(c2);
        int b2 = ((d) this).mAdTask.getRequestInfo().requestImageHeight > 0 ? ((d) this).mAdTask.getRequestInfo().requestImageHeight : g.b(c2);
        RunLog.i(c, ((d) this).mAdTask.getSlotKey() + " ptg splash width:" + c3 + " height:" + b2, new Object[0]);
        PtgAdSdk.get().loadSplashAd(c2, new AdSlot.Builder().setPtgSlotId(((d) this).mAdnInfo.F()).setExpressViewAcceptedDpSize(c3, b2).setPlayMuted(true).build(), new a(dVar));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof PtgSplashAd) {
            return ((PtgSplashAd) obj).getEcpm();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        PtgSplashAd ptgSplashAd;
        return (((d) this).mAdAdapter == null || (ptgSplashAd = this.b) == null || !ptgSplashAd.isReady()) ? false : true;
    }

    public boolean isValid() {
        PtgSplashAd ptgSplashAd = this.b;
        if (ptgSplashAd != null) {
            return ptgSplashAd.isReady();
        }
        return super/*com.noah.sdk.business.adn.d*/.isValid();
    }

    public void onADClick() {
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), c, "splash click"});
        ((d) this).mAdTask.a(98, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        sendClickCallBack(((d) this).mAdAdapter);
    }

    public void onADDismissed() {
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), c, "splash dismiss"});
        sendAdEventCallBack(((d) this).mAdAdapter, 11, (Object) null);
        sendAdEventCallBack(((d) this).mAdAdapter, 10, (Object) null);
    }

    public void onADExpose() {
        ((d) this).mAdTask.a(97, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), c, "splash show"});
        sendShowCallBack(((d) this).mAdAdapter);
    }

    public void onAdResponse(List<PtgSplashAd> list) {
        PtgSplashAd ptgSplashAd = list.get(0);
        this.b = ptgSplashAd;
        ptgSplashAd.setSplashInteractionListener(new b());
        JSONObject a2 = PtgAdvertHelper.a(this.b);
        String a3 = PtgAdvertHelper.a(this.b.getAdvertData(), a2);
        PtgSplashAd ptgSplashAd2 = this.b;
        try {
            a(ptgSplashAd2, a3, getFinalPrice(ptgSplashAd2), getRealTimePriceFromSDK(this.b), (Bitmap) null, a2, false, -1L).b(1116, G.h("noah_sdk_ptg_ad_logo"));
        } catch (Throwable th) {
            RunLog.e(c, "get drawable error", th, new Object[0]);
        }
    }

    public void show(ViewGroup viewGroup) {
        try {
            ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
            if (this.b == null || getActivity() == null || ((d) this).mAdAdapter == null) {
                return;
            }
            viewGroup.removeAllViews();
            e eVar = new e(com.noah.sdk.business.engine.a.c(), ((o) this).a);
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
            this.b.showAd(eVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
