package com.noah.adn.tencent;

import android.app.Activity;
import android.content.Context;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.ads.interstitial2.UnifiedInterstitialMediaListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentFullScreenAdn extends com.noah.sdk.business.adn.f<UnifiedInterstitialAD> {
    public static final String b = "TencentFullScreenAdn";
    public UnifiedInterstitialAD a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements UnifiedInterstitialADListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADClicked() {
            try {
                TencentFullScreenAdn.this.onADClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADClosed() {
            try {
                TencentFullScreenAdn.this.onADClose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADExposure() {
            try {
                TencentFullScreenAdn.this.onADExpose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADLeftApplication() {
        }

        public void onADOpened() {
        }

        public void onADReceive() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(TencentFullScreenAdn.this.a);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNoAD(AdError adError) {
            int errorCode;
            if (adError != null) {
                try {
                    errorCode = adError.getErrorCode();
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                    return;
                }
            } else {
                errorCode = -1;
            }
            this.a.d.a(new com.noah.api.AdError(errorCode, "error message: " + (adError != null ? adError.getErrorMsg() : "")));
        }

        public void onRenderFail() {
        }

        public void onRenderSuccess() {
        }

        public void onVideoCached() {
            try {
                TencentFullScreenAdn.this.onAdVideoCached();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements UnifiedInterstitialMediaListener {
        public b() {
        }

        public void onVideoComplete() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentFullScreenAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentFullScreenAdn.this).mAdTask.getSlotKey(), TencentFullScreenAdn.b, new String[]{"full screen onVideoComplete"});
            TencentFullScreenAdn tencentFullScreenAdn = TencentFullScreenAdn.this;
            tencentFullScreenAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tencentFullScreenAdn).mAdAdapter, 4, null);
        }

        public void onVideoError(AdError adError) {
        }

        public void onVideoInit() {
        }

        public void onVideoLoading() {
        }

        public void onVideoPageClose() {
        }

        public void onVideoPageOpen() {
        }

        public void onVideoPause() {
        }

        public void onVideoReady(long j) {
        }

        public void onVideoStart() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentFullScreenAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentFullScreenAdn.this).mAdTask.getSlotKey(), TencentFullScreenAdn.b, new String[]{"full screen onVideoStart"});
            TencentFullScreenAdn tencentFullScreenAdn = TencentFullScreenAdn.this;
            tencentFullScreenAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tencentFullScreenAdn).mAdAdapter, 1, null);
        }
    }

    public TencentFullScreenAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TencentHelper.a(e(), cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.a;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.close();
            this.a.destroy();
            this.a = null;
        }
    }

    public void fetchAd(b.d<UnifiedInterstitialAD> dVar) {
        super.fetchAd(dVar);
        UnifiedInterstitialAD unifiedInterstitialAD = new UnifiedInterstitialAD(getActivity(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar));
        this.a = unifiedInterstitialAD;
        unifiedInterstitialAD.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(true).build());
        this.a.loadFullScreenAD();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof UnifiedInterstitialAD) {
            return F.a(((UnifiedInterstitialAD) obj).getECPMLevel(), -1.0d);
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        UnifiedInterstitialAD unifiedInterstitialAD;
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || (unifiedInterstitialAD = this.a) == null || !unifiedInterstitialAD.isValid()) ? false : true;
    }

    public boolean isValid() {
        UnifiedInterstitialAD unifiedInterstitialAD = this.a;
        if (unifiedInterstitialAD == null) {
            return false;
        }
        return unifiedInterstitialAD.isValid();
    }

    public void onADClick() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"full screen onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onADClose() {
        if (this.a != null) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"full screen onADClose"});
            sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        }
    }

    public void onADExpose() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"full screen onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<UnifiedInterstitialAD> list) {
        String str;
        UnifiedInterstitialAD unifiedInterstitialAD = list.get(0);
        this.a = unifiedInterstitialAD;
        JSONObject a2 = TencentHelper.a(unifiedInterstitialAD, TencentHelper.i);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        UnifiedInterstitialAD unifiedInterstitialAD2 = this.a;
        a(unifiedInterstitialAD2, str, getFinalPrice(unifiedInterstitialAD2), getRealTimePriceFromSDK(this.a), a2, TencentHelper.a((Map<String, Object>) this.a.getExtraInfo()));
        this.a.setMediaListener(new b());
    }

    public void onAdVideoCached() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"full screen onVideoCached"});
    }

    public void pause() {
    }

    public void resume() {
    }

    public void show() {
        UnifiedInterstitialAD unifiedInterstitialAD;
        try {
            Activity activity = getActivity();
            if (!isReadyForShowImpl() || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
                sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
            } else if (activity != null && (unifiedInterstitialAD = this.a) != null && unifiedInterstitialAD.isValid()) {
                ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
                this.a.showFullScreenAD(activity);
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"full screen show result : true"});
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }

    private Context e() {
        Context context = ((com.noah.sdk.business.adn.d) this).mAdTask.b() == null ? null : (Context) ((com.noah.sdk.business.adn.d) this).mAdTask.b().get();
        return context == null ? com.noah.sdk.business.engine.a.c() : context;
    }
}
