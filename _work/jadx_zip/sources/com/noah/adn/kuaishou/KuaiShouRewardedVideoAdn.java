package com.noah.adn.kuaishou;

import android.app.Activity;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class KuaiShouRewardedVideoAdn extends n<KsRewardVideoAd> {
    public static final String e = "KuaiShouRewardedVideo";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements KsLoadManager.RewardVideoAdListener {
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

        public void onRewardVideoAdLoad(List<KsRewardVideoAd> list) {
            try {
                this.a.d.onAdLoaded(list);
                KuaiShouAdHelper.c();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onRewardVideoResult(List<KsRewardVideoAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements KsRewardVideoAd.RewardAdInteractionListener {
        public b() {
        }

        public void onAdClicked() {
            KuaiShouRewardedVideoAdn.this.onAdClicked();
        }

        public void onExtraRewardVerify(int i) {
        }

        public void onPageDismiss() {
            KuaiShouRewardedVideoAdn.this.onAdClose();
        }

        public void onRewardStepVerify(int i, int i2) {
        }

        public void onRewardVerify(Map<String, Object> map) {
        }

        public void onVideoPlayEnd() {
            KuaiShouRewardedVideoAdn.this.onVideoEnd();
        }

        public void onVideoPlayError(int i, int i2) {
        }

        public void onVideoPlayStart() {
            KuaiShouRewardedVideoAdn.this.onAdExposed();
        }

        public void onVideoSkipToEnd(long j) {
        }

        public void onRewardVerify() {
            KuaiShouRewardedVideoAdn.this.onRewards();
        }
    }

    public KuaiShouRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        KuaiShouAdHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void fetchAd(b.d<KsRewardVideoAd> dVar) {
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
            KsAdSDK.getLoadManager().loadRewardVideoAd(new KsScene.Builder(a2).build(), new a(dVar));
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof KsRewardVideoAd)) {
            return -1.0d;
        }
        double ecpm = ((KsRewardVideoAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
        return (aVar == null || getAd(aVar) == null) ? false : true;
    }

    public void onAdClicked() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), e, new String[]{"reward onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdExposed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), e, new String[]{"reward onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onAdResponse(List<KsRewardVideoAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        KsRewardVideoAd ksRewardVideoAd = list.get(0);
        ksRewardVideoAd.setRewardAdInteractionListener(new b());
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), e, new String[]{"reward onAdLoad"});
        JSONObject a2 = KuaiShouAdHelper.a(ksRewardVideoAd, KuaiShouAdHelper.g);
        if (a2 == null) {
            str = "";
        } else {
            str = KuaiShouAdHelper.a(a2);
        }
        a(ksRewardVideoAd, str, getFinalPrice(ksRewardVideoAd), getRealTimePriceFromSDK(ksRewardVideoAd), a2);
    }

    public void onRewards() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), e, new String[]{"reward onReward"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
    }

    public void onVideoEnd() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), e, new String[]{"reward onVideoEnd"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void show() {
        KsRewardVideoAd ksRewardVideoAd;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            Activity activity = getActivity();
            com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
            if (aVar == null || activity == null || (ksRewardVideoAd = (KsRewardVideoAd) getAd(aVar)) == null) {
                return;
            }
            ksRewardVideoAd.setBidEcpm((int) getPostBackPrice(ksRewardVideoAd));
            ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
            ksRewardVideoAd.showRewardVideoAd(activity, (KsVideoPlayConfig) null);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
