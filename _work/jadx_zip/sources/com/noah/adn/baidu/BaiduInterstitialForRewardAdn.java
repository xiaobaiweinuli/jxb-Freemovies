package com.noah.adn.baidu;

import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.k;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduInterstitialForRewardAdn extends k<ExpressInterstitialAd> {
    public static final String s = "BaiduInterstitialAdn";
    public ExpressInterstitialAd r;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ExpressInterstitialListener {
        public final /* synthetic */ ExpressInterstitialAd a;
        public final /* synthetic */ b.d b;

        public a(ExpressInterstitialAd expressInterstitialAd, b.d dVar) {
            this.a = expressInterstitialAd;
            this.b = dVar;
        }

        public void onADExposed() {
            try {
                BaiduInterstitialForRewardAdn.this.onAdExposed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADExposureFailed() {
        }

        public void onADLoaded() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.a);
                this.b.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdCacheFailed() {
        }

        public void onAdCacheSuccess() {
        }

        public void onAdClick() {
            try {
                BaiduInterstitialForRewardAdn.this.onAdClicked();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdClose() {
            try {
                BaiduInterstitialForRewardAdn.this.onAdClosed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdFailed(int i, String str) {
            try {
                this.b.d.a(new AdError(i, str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onLpClosed() {
        }

        public void onNoAd(int i, String str) {
            try {
                onAdFailed(i, str);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public BaiduInterstitialForRewardAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        BaiduAdHelper.a(cVar.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        ExpressInterstitialAd expressInterstitialAd = this.r;
        if (expressInterstitialAd != null) {
            expressInterstitialAd.destroy();
            this.r = null;
        }
        k();
    }

    public void fetchAd(b.d<ExpressInterstitialAd> dVar) {
        super/*com.noah.sdk.business.adn.n*/.fetchAd(dVar);
        ExpressInterstitialAd expressInterstitialAd = new ExpressInterstitialAd(getContext().getApplicationContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F());
        expressInterstitialAd.setDialogFrame(true);
        expressInterstitialAd.setLoadListener(new a(expressInterstitialAd, dVar));
        expressInterstitialAd.load();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof ExpressInterstitialAd) {
            return F.a(((ExpressInterstitialAd) obj).getECPMLevel(), -1.0d);
        }
        return -1.0d;
    }

    public String i() {
        return "com.baidu.mobads.sdk.api.MobRewardVideoActivity";
    }

    public boolean isReadyForShowImpl() {
        ExpressInterstitialAd expressInterstitialAd;
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || (expressInterstitialAd = this.r) == null || !expressInterstitialAd.isReady()) ? false : true;
    }

    public void onAdClicked() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        n();
    }

    public void onAdClosed() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADClose"});
        l();
    }

    public void onAdExposed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        o();
    }

    public void onAdResponse(List<ExpressInterstitialAd> list) {
        String str;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onAdLoad"});
        ExpressInterstitialAd expressInterstitialAd = list.get(0);
        this.r = expressInterstitialAd;
        JSONObject b = BaiduAdHelper.b(expressInterstitialAd, BaiduAdHelper.d);
        if (b == null) {
            str = "";
        } else {
            str = BaiduAdHelper.a(b);
        }
        ExpressInterstitialAd expressInterstitialAd2 = this.r;
        a(expressInterstitialAd2, str, getFinalPrice(expressInterstitialAd2), getRealTimePriceFromSDK(this.r), b);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            super.show();
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (this.r == null || (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) == null) {
                return;
            }
            aVar.O();
            this.r.show();
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
