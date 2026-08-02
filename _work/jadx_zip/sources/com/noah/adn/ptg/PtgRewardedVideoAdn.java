package com.noah.adn.ptg;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.business.engine.c;
import com.ptg.adsdk.lib.PtgAdSdk;
import com.ptg.adsdk.lib.interf.PtgRewardVideoAd;
import com.ptg.adsdk.lib.model.AdBidLossReason;
import com.ptg.adsdk.lib.model.AdError;
import com.ptg.adsdk.lib.model.AdSlot;
import com.ptg.adsdk.lib.provider.PtgAdNative;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PtgRewardedVideoAdn extends n<PtgRewardVideoAd> {
    public static final String g = "PtgRewardedVideoAdn";
    public PtgRewardVideoAd e;
    public b.d<PtgRewardVideoAd> f;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements PtgAdNative.RewardVideoAdListener {
        public a() {
        }

        public void onError(AdError adError) {
            Log.d(PtgRewardedVideoAdn.g, "reward onError " + adError.getErrorCode() + " " + adError.getMessage());
            b.d<PtgRewardVideoAd> dVar = PtgRewardedVideoAdn.this.f;
            if (dVar != null) {
                dVar.d.a(new com.noah.api.AdError(adError.getErrorCode(), adError.getMessage()));
            }
        }

        public void onRewardVideoAdLoad(PtgRewardVideoAd ptgRewardVideoAd) {
            Log.d(PtgRewardedVideoAdn.g, "reward onRewardVideoAdLoad");
            if (PtgRewardedVideoAdn.this.f != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ptgRewardVideoAd);
                PtgRewardedVideoAdn.this.f.d.onAdLoaded(arrayList);
            }
        }

        public void onRewardVideoCached(PtgRewardVideoAd ptgRewardVideoAd) {
            Log.d(PtgRewardedVideoAdn.g, "reward onRewardVideoCached");
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements PtgRewardVideoAd.RewardAdInteractionListener {
        public b() {
        }

        public void onAdClose() {
            PtgRewardedVideoAdn.this.onAdClose();
        }

        public void onAdShow() {
            ((d) PtgRewardedVideoAdn.this).mAdTask.a(97, new String[]{((d) PtgRewardedVideoAdn.this).mAdnInfo.j(), ((d) PtgRewardedVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) PtgRewardedVideoAdn.this).mAdTask.D(), new Object[]{((d) PtgRewardedVideoAdn.this).mAdTask.getSlotKey(), PtgRewardedVideoAdn.g, "ptg reward onADExpose"});
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendShowCallBack(((d) ptgRewardedVideoAdn).mAdAdapter);
        }

        public void onAdVideoBarClick() {
            ((d) PtgRewardedVideoAdn.this).mAdTask.a(98, new String[]{((d) PtgRewardedVideoAdn.this).mAdnInfo.j(), ((d) PtgRewardedVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) PtgRewardedVideoAdn.this).mAdTask.D(), new Object[]{((d) PtgRewardedVideoAdn.this).mAdTask.getSlotKey(), PtgRewardedVideoAdn.g, "ptg reward onADClick"});
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendClickCallBack(((d) ptgRewardedVideoAdn).mAdAdapter);
        }

        public void onRenderError(AdError adError) {
        }

        public void onRewardVerify(boolean z, Bundle bundle) {
            if (z) {
                ((d) PtgRewardedVideoAdn.this).mAdTask.a(112, new String[]{((d) PtgRewardedVideoAdn.this).mAdnInfo.j(), ((d) PtgRewardedVideoAdn.this).mAdnInfo.F()});
                RunLog.i("Noah-Core", ((d) PtgRewardedVideoAdn.this).mAdTask.D(), new Object[]{((d) PtgRewardedVideoAdn.this).mAdTask.getSlotKey(), PtgRewardedVideoAdn.g, "ptg rewarded, map = " + (bundle != null ? bundle.toString() : "")});
                PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
                ptgRewardedVideoAdn.sendAdEventCallBack(((d) ptgRewardedVideoAdn).mAdAdapter, 3, null);
            }
        }

        public void onSkippedVideo() {
        }

        public void onVideoComplete() {
            ((d) PtgRewardedVideoAdn.this).mAdTask.a(111, new String[]{((d) PtgRewardedVideoAdn.this).mAdnInfo.j(), ((d) PtgRewardedVideoAdn.this).mAdnInfo.F()});
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendAdEventCallBack(((d) ptgRewardedVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoError(int i, String str) {
            RunLog.e("Noah-Core", ((d) PtgRewardedVideoAdn.this).mAdTask.D(), new Object[]{((d) PtgRewardedVideoAdn.this).mAdTask.getSlotKey(), PtgRewardedVideoAdn.g, "ptg reward video error"});
        }

        public void onVideoPause() {
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendAdEventCallBack(((d) ptgRewardedVideoAdn).mAdAdapter, 8, null);
        }

        public void onVideoProgressUpdate(long j, long j2) {
        }

        public void onVideoResume() {
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendAdEventCallBack(((d) ptgRewardedVideoAdn).mAdAdapter, 9, null);
        }

        public void onVideoStart() {
            PtgRewardedVideoAdn ptgRewardedVideoAdn = PtgRewardedVideoAdn.this;
            ptgRewardedVideoAdn.sendAdEventCallBack(((d) ptgRewardedVideoAdn).mAdAdapter, 1, null);
        }
    }

    public PtgRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        PtgAdvertHelper.a(getContext(), ((d) this).mAdnInfo, ((d) this).mAdTask.c().getSdkConfig().useLocation() && ((d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        PtgRewardVideoAd ptgRewardVideoAd = this.e;
        if (ptgRewardVideoAd != null) {
            ptgRewardVideoAd.destroy();
            this.e = null;
        }
    }

    public void fetchAd(b.d<PtgRewardVideoAd> dVar) {
        super.fetchAd(dVar);
        this.f = dVar;
        PtgAdSdk.get().loadRewardVideoAd(getContext(), new AdSlot.Builder().setPtgSlotId(((d) this).mAdnInfo.F()).setPlayMuted(true).build(), new a());
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof PtgRewardVideoAd) {
            return ((PtgRewardVideoAd) obj).getEcpm();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((d) this).mAdAdapter != null;
    }

    public boolean isValid() {
        PtgRewardVideoAd ptgRewardVideoAd = this.e;
        if (ptgRewardVideoAd != null) {
            return ptgRewardVideoAd.isReady();
        }
        return super/*com.noah.sdk.business.adn.d*/.isValid();
    }

    public void onAdResponse(List<PtgRewardVideoAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "ptg reward onAdLoad"});
        PtgRewardVideoAd ptgRewardVideoAd = list.get(0);
        this.e = ptgRewardVideoAd;
        ptgRewardVideoAd.setRewardAdInteractionListener(new b());
        JSONObject a2 = PtgAdvertHelper.a(this.e);
        String a3 = PtgAdvertHelper.a(this.e.getAdvertData(), a2);
        PtgRewardVideoAd ptgRewardVideoAd2 = this.e;
        a(ptgRewardVideoAd2, a3, getFinalPrice(ptgRewardVideoAd2), getRealTimePriceFromSDK(this.e), a2);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.e != null) {
            AdBidLossReason adBidLossReason = new AdBidLossReason();
            adBidLossReason.setLossCode("1001");
            this.e.notifyBidLoss(adBidLossReason);
            this.e.destroy();
            this.e = null;
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        PtgRewardVideoAd ptgRewardVideoAd = this.e;
        if (ptgRewardVideoAd != null) {
            ptgRewardVideoAd.notifyBidWin(i, -1.0d);
        }
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        Activity activity = getActivity();
        if (this.e != null && activity != null && (aVar = ((d) this).mAdAdapter) != null) {
            aVar.O();
            this.e.showRewardVideoAd(activity);
        } else {
            RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "ptg reward show failed by activity is null"});
        }
    }
}
