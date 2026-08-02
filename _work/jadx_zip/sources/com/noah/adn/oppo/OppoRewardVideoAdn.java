package com.noah.adn.oppo;

import com.heytap.msp.mobad.api.ad.RewardVideoAd;
import com.heytap.msp.mobad.api.listener.IRewardVideoAdListener;
import com.heytap.msp.mobad.api.params.RewardVideoAdParams;
import com.noah.api.AdError;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.business.engine.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class OppoRewardVideoAdn extends n<RewardVideoAd> {
    public static final String f = "OppoRewardVideoAdn";
    public RewardVideoAd e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements IRewardVideoAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdClick(long j) {
            ((d) OppoRewardVideoAdn.this).mAdTask.a(98, new String[]{((d) OppoRewardVideoAdn.this).mAdnInfo.j(), ((d) OppoRewardVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) OppoRewardVideoAdn.this).mAdTask.D(), new Object[]{((d) OppoRewardVideoAdn.this).mAdTask.getSlotKey(), OppoRewardVideoAdn.f, "reward onADClick"});
            OppoRewardVideoAdn oppoRewardVideoAdn = OppoRewardVideoAdn.this;
            oppoRewardVideoAdn.sendClickCallBack(((d) oppoRewardVideoAdn).mAdAdapter);
        }

        public void onAdFailed(String str) {
        }

        public void onAdSuccess() {
            RunLog.i(OppoRewardVideoAdn.f, "oppo get reward video ad success, reward scene: " + OppoRewardVideoAdn.this.e.getRewardScene(), new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(OppoRewardVideoAdn.this.e);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onLandingPageClose() {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onLandingPageClose", new Object[0]);
        }

        public void onLandingPageOpen() {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onLandingPageOpen", new Object[0]);
        }

        public void onReward(Object... objArr) {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onReward", new Object[0]);
            ((d) OppoRewardVideoAdn.this).mAdTask.a(112, new String[]{((d) OppoRewardVideoAdn.this).mAdnInfo.j(), ((d) OppoRewardVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) OppoRewardVideoAdn.this).mAdTask.D(), new Object[]{((d) OppoRewardVideoAdn.this).mAdTask.getSlotKey(), OppoRewardVideoAdn.f, "reward onReward"});
            OppoRewardVideoAdn oppoRewardVideoAdn = OppoRewardVideoAdn.this;
            oppoRewardVideoAdn.sendAdEventCallBack(((d) oppoRewardVideoAdn).mAdAdapter, 3, null);
        }

        public void onVideoPlayClose(long j) {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onVideoPlayClose: " + j, new Object[0]);
            OppoRewardVideoAdn.this.onAdClose();
        }

        public void onVideoPlayComplete() {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onVideoPlayComplete", new Object[0]);
            ((d) OppoRewardVideoAdn.this).mAdTask.a(111, new String[]{((d) OppoRewardVideoAdn.this).mAdnInfo.j(), ((d) OppoRewardVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) OppoRewardVideoAdn.this).mAdTask.D(), new Object[]{((d) OppoRewardVideoAdn.this).mAdTask.getSlotKey(), OppoRewardVideoAdn.f, "reward onVideoEnd"});
            OppoRewardVideoAdn oppoRewardVideoAdn = OppoRewardVideoAdn.this;
            oppoRewardVideoAdn.sendAdEventCallBack(((d) oppoRewardVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoPlayError(String str) {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onVideoPlayError: " + str, new Object[0]);
        }

        public void onVideoPlayStart() {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onVideoPlayStart", new Object[0]);
            ((d) OppoRewardVideoAdn.this).mAdTask.a(97, new String[]{((d) OppoRewardVideoAdn.this).mAdnInfo.j(), ((d) OppoRewardVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) OppoRewardVideoAdn.this).mAdTask.D(), new Object[]{((d) OppoRewardVideoAdn.this).mAdTask.getSlotKey(), OppoRewardVideoAdn.f, "oppo reward show"});
            OppoRewardVideoAdn oppoRewardVideoAdn = OppoRewardVideoAdn.this;
            oppoRewardVideoAdn.sendShowCallBack(((d) oppoRewardVideoAdn).mAdAdapter);
            OppoRewardVideoAdn oppoRewardVideoAdn2 = OppoRewardVideoAdn.this;
            oppoRewardVideoAdn2.sendAdEventCallBack(((d) oppoRewardVideoAdn2).mAdAdapter, 1, null);
        }

        public void onAdFailed(int i, String str) {
            RunLog.i(OppoRewardVideoAdn.f, "oppo onAdFailed, code: " + i + " ,msg: " + str, new Object[0]);
            this.a.d.a(new AdError(i, str));
        }
    }

    public OppoRewardVideoAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        OppoAdHelper.initIfNeeded(cVar.c().getAppContext(), ((d) this).mAdnInfo.f());
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        RunLog.i(f, "oppo destroy", new Object[0]);
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroyAd();
        }
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void fetchAd(b.d<RewardVideoAd> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        this.e = new RewardVideoAd(((d) this).mAdTask.c().getAppContext(), ((d) this).mAdnInfo.F(), new a(dVar));
        this.e.loadAd(new RewardVideoAdParams.Builder().build());
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof RewardVideoAd)) {
            return -1.0d;
        }
        double ecpm = ((RewardVideoAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdResponse(List<RewardVideoAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        RewardVideoAd rewardVideoAd = list.get(0);
        this.e = rewardVideoAd;
        JSONObject rewardResponseContent = OppoAdHelper.getRewardResponseContent(rewardVideoAd);
        if (rewardResponseContent == null) {
            str = "";
        } else {
            str = OppoAdHelper.getAdId(rewardResponseContent);
        }
        RewardVideoAd rewardVideoAd2 = this.e;
        a(rewardVideoAd2, str, getFinalPrice(rewardVideoAd2), getRealTimePriceFromSDK(this.e), rewardResponseContent);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i, i2);
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.notifyRankLoss(1, "other", i);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i);
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.notifyRankWin(0);
        }
    }

    public void show() {
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null && rewardVideoAd.isReady()) {
            this.e.showAd();
            com.noah.sdk.business.adn.adapter.a aVar = ((d) this).mAdAdapter;
            if (aVar != null) {
                aVar.O();
                return;
            }
            return;
        }
        RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), f, "show ad failed, ad is not ready"});
    }
}
