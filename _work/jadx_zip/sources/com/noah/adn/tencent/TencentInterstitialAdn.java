package com.noah.adn.tencent;

import com.noah.baseutil.F;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.j;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialADListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentInterstitialAdn extends j<UnifiedInterstitialAD> {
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
                ((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdnInfo.F()});
                TencentInterstitialAdn tencentInterstitialAdn = TencentInterstitialAdn.this;
                tencentInterstitialAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) tencentInterstitialAdn).mAdAdapter);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADClosed() {
            TencentInterstitialAdn tencentInterstitialAdn = TencentInterstitialAdn.this;
            tencentInterstitialAdn.sendCloseCallBack(((com.noah.sdk.business.adn.d) tencentInterstitialAdn).mAdAdapter);
        }

        public void onADExposure() {
            ((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TencentInterstitialAdn.this).mAdnInfo.F()});
            TencentInterstitialAdn tencentInterstitialAdn = TencentInterstitialAdn.this;
            tencentInterstitialAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) tencentInterstitialAdn).mAdAdapter);
        }

        public void onADLeftApplication() {
        }

        public void onADOpened() {
        }

        public void onADReceive() {
        }

        public void onNoAD(AdError adError) {
            this.a.d.a(com.noah.api.AdError.NO_FILL);
        }

        public void onRenderFail() {
        }

        public void onRenderSuccess() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(TencentInterstitialAdn.this.a);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onVideoCached() {
        }
    }

    public TencentInterstitialAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TencentHelper.a(((com.noah.sdk.business.adn.d) this).mContext, cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        UnifiedInterstitialAD unifiedInterstitialAD = this.a;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.close();
            this.a.destroy();
        }
    }

    public void fetchAd(b.d<UnifiedInterstitialAD> dVar) {
        super.fetchAd(dVar);
        UnifiedInterstitialAD unifiedInterstitialAD = new UnifiedInterstitialAD(getActivity(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar));
        this.a = unifiedInterstitialAD;
        unifiedInterstitialAD.setVideoOption(new VideoOption.Builder().setAutoPlayPolicy(0).build());
        this.a.loadAD();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof UnifiedInterstitialAD)) {
            return -1.0d;
        }
        UnifiedInterstitialAD unifiedInterstitialAD = (UnifiedInterstitialAD) obj;
        if ((((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().useGDTECPMInterface && unifiedInterstitialAD.getECPM() >= 0) || TencentHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask)) {
            return unifiedInterstitialAD.getECPM();
        }
        return F.a(unifiedInterstitialAD.getECPMLevel(), -1.0d);
    }

    public boolean isReadyForShowImpl() {
        return false;
    }

    public void onAdResponse(List<UnifiedInterstitialAD> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        JSONObject a2 = TencentHelper.a(this.a, TencentHelper.h);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        UnifiedInterstitialAD unifiedInterstitialAD = this.a;
        a(unifiedInterstitialAD, str, getFinalPrice(unifiedInterstitialAD), getRealTimePriceFromSDK(this.a), a2, TencentHelper.a((Map<String, Object>) this.a.getExtraInfo()));
    }

    public void show() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        UnifiedInterstitialAD unifiedInterstitialAD = this.a;
        if (unifiedInterstitialAD != null) {
            unifiedInterstitialAD.show();
        }
        com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
        if (aVar != null) {
            aVar.O();
        }
    }
}
