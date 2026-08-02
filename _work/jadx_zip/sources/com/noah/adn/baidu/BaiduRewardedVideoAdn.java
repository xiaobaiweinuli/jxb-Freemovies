package com.noah.adn.baidu;

import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressInterstitialListener;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.noah.adn.baidu.BaiduAdHelper;
import com.noah.adn.baidu.a;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduRewardedVideoAdn extends n<g> {
    public static final String g = "BaiduRewardedVideo";
    public g e;
    public RewardVideoAd f;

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
                BaiduRewardedVideoAdn.this.onAdExposed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADExposureFailed() {
        }

        public void onADLoaded() {
            try {
                a.C0000a c0000a = new a.C0000a(this.a);
                ArrayList arrayList = new ArrayList();
                arrayList.add(c0000a);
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
                BaiduRewardedVideoAdn.this.onAdClicked();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdClose() {
            try {
                BaiduRewardedVideoAdn.this.onVideoEnd();
                BaiduRewardedVideoAdn.this.onRewards();
                BaiduRewardedVideoAdn.this.onAdClose();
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

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements RewardVideoAd.RewardVideoAdListener {
        public final /* synthetic */ b.d a;

        public b(b.d dVar) {
            this.a = dVar;
        }

        public void onAdClick() {
            try {
                BaiduRewardedVideoAdn.this.onAdClicked();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdClose(float f) {
            try {
                BaiduRewardedVideoAdn.this.onAdClose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdFailed(String str) {
            try {
                this.a.d.a(new AdError(str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdLoaded() {
            try {
                a.b bVar = new a.b(BaiduRewardedVideoAdn.this.f);
                ArrayList arrayList = new ArrayList();
                arrayList.add(bVar);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdShow() {
            try {
                BaiduRewardedVideoAdn.this.onAdExposed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdSkip(float f) {
        }

        public void onRewardVerify(boolean z, Map<String, Object> map) {
            try {
                BaiduRewardedVideoAdn.this.onRewards();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onVideoDownloadFailed() {
            try {
                this.a.d.a(new AdError("video download failed."));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onVideoDownloadSuccess() {
            try {
                BaiduRewardedVideoAdn.this.onVideoCached();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void playCompletion() {
            try {
                BaiduRewardedVideoAdn.this.onVideoEnd();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public BaiduRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        BaiduAdHelper.a(cVar.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.e = null;
        this.f = null;
    }

    public void fetchAd(b.d<g> dVar) {
        super.fetchAd(dVar);
        if (BaiduAdHelper.a(((com.noah.sdk.business.adn.d) this).mAdnInfo) == BaiduAdHelper.b.Intersititial) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(80, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            ExpressInterstitialAd expressInterstitialAd = new ExpressInterstitialAd(getContext().getApplicationContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F());
            expressInterstitialAd.setDialogFrame(true);
            expressInterstitialAd.setLoadListener(new a(expressInterstitialAd, dVar));
            expressInterstitialAd.load();
            return;
        }
        RewardVideoAd rewardVideoAd = new RewardVideoAd(getContext().getApplicationContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new b(dVar));
        this.f = rewardVideoAd;
        rewardVideoAd.load();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof g) {
            return F.a(((g) obj).getECPMLevel(), -1.0d);
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || this.e == null) ? false : true;
    }

    public void onAdClicked() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"reward onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdExposed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"reward onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onAdResponse(List<g> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"reward onAdLoad"});
        g gVar = list.get(0);
        this.e = gVar;
        JSONObject b2 = BaiduAdHelper.b(gVar.a(), this.e.b());
        if (b2 == null) {
            str = "";
        } else {
            str = BaiduAdHelper.a(b2);
        }
        g gVar2 = this.e;
        a(gVar2, str, getFinalPrice(gVar2), getRealTimePriceFromSDK(this.e), b2);
    }

    public void onRewards() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"reward onReward"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
    }

    public void onVideoCached() {
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 45, (Object) null);
    }

    public void onVideoEnd() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (this.e == null || (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) == null) {
                return;
            }
            aVar.O();
            this.e.show();
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
