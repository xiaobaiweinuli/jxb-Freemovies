package com.noah.adn.baidu;

import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduInterstitialAdn extends j<ExpressInterstitialAd> {
    public static final String b = "BaiduInterstitialAdn";
    public ExpressInterstitialAd a;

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
                BaiduInterstitialAdn.this.onAdExposed();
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
                BaiduInterstitialAdn.this.onAdClicked();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdClose() {
            try {
                BaiduInterstitialAdn.this.onAdClosed();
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

    public BaiduInterstitialAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        BaiduAdHelper.a(cVar.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        ExpressInterstitialAd expressInterstitialAd = this.a;
        if (expressInterstitialAd != null) {
            expressInterstitialAd.destroy();
            this.a = null;
        }
    }

    public void fetchAd(b.d<ExpressInterstitialAd> dVar) {
        super.fetchAd(dVar);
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

    public boolean isReadyForShowImpl() {
        ExpressInterstitialAd expressInterstitialAd;
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || (expressInterstitialAd = this.a) == null || !expressInterstitialAd.isReady()) ? false : true;
    }

    public void onAdClicked() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdClosed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(113, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADClose"});
        sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdExposed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "BaiduInterstitialAdn", new String[]{"baidu interstitial onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<ExpressInterstitialAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        ExpressInterstitialAd expressInterstitialAd = list.get(0);
        this.a = expressInterstitialAd;
        JSONObject b2 = BaiduAdHelper.b(expressInterstitialAd, BaiduAdHelper.d);
        if (b2 == null) {
            str = "";
        } else {
            str = BaiduAdHelper.a(b2);
        }
        ExpressInterstitialAd expressInterstitialAd2 = this.a;
        a(expressInterstitialAd2, str, getFinalPrice(expressInterstitialAd2), getRealTimePriceFromSDK(this.a), b2);
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (this.a == null || (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) == null) {
                return;
            }
            aVar.O();
            this.a.show();
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
