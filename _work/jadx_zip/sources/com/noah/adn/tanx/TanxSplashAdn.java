package com.noah.adn.tanx;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.template.rendering.splash.ITanxSplashExpressAd;
import com.alimm.tanx.core.ad.listener.ITanxAdLoader;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.alimm.tanx.ui.TanxSdk;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.v;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxSplashAdn extends o<ITanxSplashExpressAd> implements ITanxSplashExpressAd.OnSplashAdListener {
    public static final String d = "TanxSplashAdn";
    public ITanxSplashExpressAd b;
    public ITanxAdLoader c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ITanxAdLoader.OnAdLoadListener<ITanxSplashExpressAd> {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onError(TanxError tanxError) {
            this.a.d.a(new AdError(tanxError.getCode(), tanxError.getMessage()));
        }

        public void onLoaded(List<ITanxSplashExpressAd> list) {
            this.a.d.onAdLoaded(list);
        }

        public void onTimeOut() {
            onError(new TanxError("tanx is timeout from sdk"));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ITanxRequestLoader.OnBiddingListener<ITanxSplashExpressAd> {
        public b() {
        }

        public void onResult(List<ITanxSplashExpressAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ITanxRequestLoader.OnBiddingListener<ITanxSplashExpressAd> {
        public c() {
        }

        public void onResult(List<ITanxSplashExpressAd> list) {
        }
    }

    public TanxSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void destroy() {
        if (this.b != null) {
            this.b = null;
        }
    }

    public void fetchAd(b.d<ITanxSplashExpressAd> dVar) {
        if (this.c == null) {
            this.c = TanxSdk.getSDKManager().createAdLoader(getContext());
        }
        ArrayList arrayList = new ArrayList();
        TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, arrayList);
        this.c.loadSplashAd(new TanxAdSlot.Builder().adCount(1).pid(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setFeedBackDialog(false).setPreviewCreatives(arrayList).build(), new a(dVar), ((com.noah.sdk.business.adn.d) this).mAdnInfo.W());
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof ITanxSplashExpressAd) {
            return ((ITanxSplashExpressAd) obj).getBidInfo().getBidPrice();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || this.b == null) ? false : true;
    }

    public void onAdClicked() {
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, "splash click"});
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdClosed() {
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, "splash dismiss"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
    }

    public void onAdFinish() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
    }

    public void onAdRender(ITanxSplashExpressAd iTanxSplashExpressAd) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[0]);
    }

    public void onAdResponse(List<ITanxSplashExpressAd> list) {
        this.b = list.get(0);
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"onAdLoaded"});
        ITanxSplashExpressAd iTanxSplashExpressAd = this.b;
        g a2 = a(iTanxSplashExpressAd, iTanxSplashExpressAd.getBidInfo().getCreativeId(), getPrice(), getRealTimePriceFromSDK(this.b), (Bitmap) null, TanxHelper.b((ITanxAd) this.b), (SdkAdDetail) null, false, -1L);
        a2.b(1116, G.h("noah_tanx_ad_logo"));
        a2.b(1022, this.b.getBidInfo().getSessionId());
        TanxHelper.a(this.b.getBidInfo(), a2);
    }

    public void onAdShake() {
        onAdClicked();
    }

    public void onAdShow() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, "splash show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onClickCommitSuccess(ITanxAd iTanxAd) {
    }

    public void onExposureCommitSuccess(ITanxAd iTanxAd) {
    }

    public void onShowError(TanxError tanxError) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.c == null || this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.b.getBiddingInfo().setBidResult(false);
        arrayList.add(this.b);
        this.c.biddingResult(arrayList, new c());
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.c == null || this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.b.getBiddingInfo().setBidResult(true);
        arrayList.add(this.b);
        this.c.biddingResult(arrayList, new b());
    }

    public void show(ViewGroup viewGroup) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        ITanxSplashExpressAd iTanxSplashExpressAd = this.b;
        if (iTanxSplashExpressAd == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
            return;
        }
        iTanxSplashExpressAd.setOnSplashAdListener(this);
        e eVar = new e(((com.noah.sdk.business.adn.d) this).mContext, ((o) this).a);
        eVar.addView(this.b.getAdView());
        viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
    }
}
