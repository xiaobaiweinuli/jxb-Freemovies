package com.noah.adn.kuaishou;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class KuaiShouSplashAdn extends o<KsSplashScreenAd> implements KsSplashScreenAd.SplashScreenAdInteractionListener {
    public static final String c = "KuaiShouSplashAdn";
    public boolean b;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements KsLoadManager.SplashScreenAdListener {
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

        public void onRequestResult(int i) {
        }

        public void onSplashScreenAdLoad(KsSplashScreenAd ksSplashScreenAd) {
            try {
                ArrayList arrayList = new ArrayList();
                if (ksSplashScreenAd != null) {
                    arrayList.add(ksSplashScreenAd);
                }
                this.a.d.onAdLoaded(arrayList);
                KuaiShouAdHelper.c();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public KuaiShouSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        KuaiShouAdHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void fetchAd(b.d<KsSplashScreenAd> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        long a2 = F.a(((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), -1L);
        if (a2 <= 0) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(84, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            dVar.d.a(new AdError("placmentId error."));
        } else {
            KsAdSDK.getLoadManager().loadSplashScreenAd(new KsScene.Builder(a2).build(), new a(dVar));
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof KsSplashScreenAd)) {
            return -1.0d;
        }
        double ecpm = ((KsSplashScreenAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdClicked() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        if (this.b) {
            return;
        }
        this.b = true;
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<KsSplashScreenAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        KsSplashScreenAd ksSplashScreenAd = list.get(0);
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), c, new String[]{"onAdLoaded"});
        JSONObject a2 = KuaiShouAdHelper.a(ksSplashScreenAd, KuaiShouAdHelper.e);
        if (a2 == null) {
            str = "";
        } else {
            str = KuaiShouAdHelper.a(a2);
        }
        b(ksSplashScreenAd, str, getFinalPrice(ksSplashScreenAd), getRealTimePriceFromSDK(ksSplashScreenAd), (Bitmap) null, a2, KuaiShouAdHelper.b(a2), false, -1L).b(1116, G.h("noah_sdk_kuaishou_ad_logo"));
    }

    public void onAdShowEnd() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
    }

    public void onAdShowError(int i, String str) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void onAdShowStart() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onDownloadTipsDialogCancel() {
    }

    public void onDownloadTipsDialogDismiss() {
    }

    public void onDownloadTipsDialogShow() {
    }

    public void onSkippedAd() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(110, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
    }

    public void show(ViewGroup viewGroup) {
        KsSplashScreenAd ksSplashScreenAd;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
            if (aVar == null || (ksSplashScreenAd = (KsSplashScreenAd) getAd(aVar)) == null) {
                return;
            }
            com.noah.sdk.ui.e eVar = new com.noah.sdk.ui.e(((com.noah.sdk.business.adn.d) this).mContext, ((o) this).a);
            eVar.addView(ksSplashScreenAd.getView(viewGroup.getContext(), this));
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
            ksSplashScreenAd.setBidEcpm((int) getPostBackPrice(ksSplashScreenAd));
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
