package com.noah.adn.kuaishou;

import android.app.Activity;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.j;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class KuaiShouInterstitialAdn extends j<KsInterstitialAd> implements KsInterstitialAd.AdInteractionListener {
    public static final String a = "KuaiShouInterstitialAdn";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements KsLoadManager.InterstitialAdListener {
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

        public void onInterstitialAdLoad(List<KsInterstitialAd> list) {
            try {
                this.a.d.onAdLoaded(list);
                KuaiShouAdHelper.c();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onRequestResult(int i) {
        }
    }

    public KuaiShouInterstitialAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        KuaiShouAdHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
    }

    public void destroy() {
    }

    public void fetchAd(b.d<KsInterstitialAd> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        long a2 = F.a(((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), -1L);
        if (a2 <= 0) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(84, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            dVar.d.a(new AdError("placmentId error."));
        } else {
            if (com.noah.sdk.business.engine.a.n()) {
                KuaiShouAdHelper.b(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
            }
            KsAdSDK.getLoadManager().loadInterstitialAd(new KsScene.Builder(a2).build(), new a(dVar));
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof KsInterstitialAd)) {
            return -1.0d;
        }
        double ecpm = ((KsInterstitialAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdClicked() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad clicked"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdClosed() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad closed"});
    }

    public void onAdResponse(List<KsInterstitialAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        if (((com.noah.sdk.business.adn.d) this).mAdAdapter != null) {
            return;
        }
        KsInterstitialAd ksInterstitialAd = list.get(0);
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad loaded"});
        ksInterstitialAd.setAdInteractionListener(this);
        JSONObject a2 = KuaiShouAdHelper.a(ksInterstitialAd, KuaiShouAdHelper.h);
        if (a2 == null) {
            str = "";
        } else {
            str = KuaiShouAdHelper.a(a2);
        }
        a(ksInterstitialAd, str, getFinalPrice(ksInterstitialAd), getRealTimePriceFromSDK(ksInterstitialAd), a2);
    }

    public void onAdShow() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onPageDismiss() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial page dismiss"});
        sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onSkippedAd() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad skip ad"});
    }

    public void onVideoPlayEnd() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad video play end"});
    }

    public void onVideoPlayError(int i, int i2) {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad video play error"});
    }

    public void onVideoPlayStart() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial ad video play start"});
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            Activity activity = getActivity();
            if (activity != null && !activity.isFinishing() && (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) != null) {
                KsInterstitialAd ksInterstitialAd = (KsInterstitialAd) getAd(aVar);
                if (ksInterstitialAd != null) {
                    ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
                    ksInterstitialAd.setBidEcpm((int) getPostBackPrice(ksInterstitialAd));
                    ksInterstitialAd.showInterstitialAd(activity, new KsVideoPlayConfig.Builder().videoSoundEnable(false).build());
                } else {
                    v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial show failed by ad is null"});
                }
            } else {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), a, new String[]{"ks interstitial show failed by activity is null"});
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
