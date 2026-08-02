package com.noah.adn.mimo;

import android.app.Activity;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.RewardVideoAd;
import com.noah.api.AdError;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MimoRewardedVideoAdn extends n<RewardVideoAd> {
    public static final String f = "MimoRewardedVideoAdn";
    public RewardVideoAd e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements RewardVideoAd.RewardVideoLoadListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdLoadFailed(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }

        public void onAdLoadSuccess() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(MimoRewardedVideoAdn.this.e);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onAdRequestSuccess() {
            RunLog.i(MimoRewardedVideoAdn.f, "onAdRequestSuccess", new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements RewardVideoAd.RewardVideoDownloadListener {
        public b() {
        }

        public void onDownloadCancel() {
            RunLog.i(MimoRewardedVideoAdn.f, "onDownloadCancel", new Object[0]);
        }

        public void onDownloadFailed(int i) {
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 6, null);
        }

        public void onDownloadFinished() {
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 7, null);
        }

        public void onDownloadPaused() {
            RunLog.i(MimoRewardedVideoAdn.f, "onDownloadPaused", new Object[0]);
        }

        public void onDownloadProgressUpdated(int i) {
            RunLog.i(MimoRewardedVideoAdn.f, "onDownloadProgressUpdated " + i + "%", new Object[0]);
        }

        public void onDownloadStarted() {
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 5, null);
        }

        public void onInstallFailed(int i) {
            RunLog.i(MimoRewardedVideoAdn.f, "onInstallFailed: " + i, new Object[0]);
        }

        public void onInstallStart() {
            RunLog.i(MimoRewardedVideoAdn.f, "onInstallStart", new Object[0]);
        }

        public void onInstallSuccess() {
            RunLog.i(MimoRewardedVideoAdn.f, "onInstallSuccess", new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements RewardVideoAd.RewardVideoInteractionListener {
        public c() {
        }

        public void onAdClick() {
            ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, new String[]{"reward onADClick"});
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter);
        }

        public void onAdDismissed() {
            MimoRewardedVideoAdn.this.onAdClose();
        }

        public void onAdFailed(String str) {
            RunLog.e("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, "mimo reward show error"});
        }

        public void onAdPresent() {
            ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, new String[]{"reward onADExpose"});
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter);
        }

        public void onPicAdEnd() {
            onVideoComplete();
        }

        public void onReward() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, new String[]{"reward onReward"});
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 3, null);
        }

        public void onVideoComplete() {
            ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, new String[]{"reward onVideoComplete"});
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoPause() {
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 8, null);
        }

        public void onVideoSkip() {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.getSlotKey(), MimoRewardedVideoAdn.f, "reward onSkipVideo"});
            ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdTask.a(110, new String[]{((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoRewardedVideoAdn.this).mAdnInfo.F()});
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 10, null);
        }

        public void onVideoStart() {
            MimoRewardedVideoAdn mimoRewardedVideoAdn = MimoRewardedVideoAdn.this;
            mimoRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) mimoRewardedVideoAdn).mAdAdapter, 1, null);
        }
    }

    public MimoRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        MimoHelper.initIfNeeded();
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
            this.e = null;
        }
    }

    public void fetchAd(b.d<RewardVideoAd> dVar) {
        super.fetchAd(dVar);
        boolean z = getAdContext().e().a(getSlotKey(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.i(), "hcsdk_video_play_mutely", 1) == 1;
        ADParams build = new ADParams.Builder().setUpId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).build();
        RewardVideoAd rewardVideoAd = new RewardVideoAd();
        this.e = rewardVideoAd;
        rewardVideoAd.setMute(z);
        this.e.loadAd(build, new a(dVar));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Object obj2;
        if (obj instanceof RewardVideoAd) {
            Map mediaExtraInfo = ((RewardVideoAd) obj).getMediaExtraInfo();
            if (mediaExtraInfo == null || mediaExtraInfo.isEmpty() || (obj2 = mediaExtraInfo.get("price")) == null) {
                return 0.0d;
            }
            return ((Long) obj2).doubleValue();
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public boolean isReadyForShowImpl() {
        return this.e != null;
    }

    public void onAdResponse(List<RewardVideoAd> list) {
        String str;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, new String[]{"reward onAdLoad"});
        RewardVideoAd rewardVideoAd = list.get(0);
        JSONObject responseContent = MimoHelper.getResponseContent(rewardVideoAd);
        if (responseContent == null) {
            str = "";
        } else {
            str = responseContent.optString("id");
        }
        a(rewardVideoAd, str, getFinalPrice(this.e), getRealTimePriceFromSDK(this.e), responseContent);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.loss("");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            long j = i;
            rewardVideoAd.win(j);
            this.e.setPrice(j);
        }
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            Activity activity = getActivity();
            if (activity != null && (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) != null && this.e != null) {
                aVar.O();
                this.e.setDownloadListener(new b());
                this.e.showAd(activity, new c());
            } else {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, new String[]{"mimo reward show failed by activity is null"});
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
