package com.noah.adn.meishu;

import android.app.Activity;
import com.meishu.sdk.core.ad.MsAdSlot;
import com.meishu.sdk.core.ad.reward.RewardAdEventListener;
import com.meishu.sdk.core.ad.reward.RewardAdMediaListener;
import com.meishu.sdk.core.ad.reward.RewardVideoAd;
import com.meishu.sdk.core.ad.reward.RewardVideoLoader;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.noah.api.AdError;
import com.noah.baseutil.A;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.business.engine.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MeishuRewardedVideoAdn extends n<RewardVideoAd> implements RewardAdEventListener, RewardAdMediaListener, InteractionListener {
    public static final String g = "MeishuRewardedVideoAdn";
    public RewardVideoAd e;
    public b.d<RewardVideoAd> f;

    public MeishuRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        MeishuAdHelper.initIfNeeded(cVar, ((d) this).mAdnInfo, ((d) this).mAdTask.c().getSdkConfig().useLocation() && ((d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RewardVideoAd rewardVideoAd = this.e;
        if (rewardVideoAd != null) {
            rewardVideoAd.destroy();
            this.e = null;
        }
    }

    public void fetchAd(b.d<RewardVideoAd> dVar) {
        super.fetchAd(dVar);
        this.f = dVar;
        new RewardVideoLoader(getContext(), new MsAdSlot.Builder().setPid(((d) this).mAdnInfo.F()).setVideoMute(true).setFetchCount(((d) this).mAdnInfo.E()).build(), this).loadAd();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof RewardVideoAd) {
            RewardVideoAd rewardVideoAd = (RewardVideoAd) obj;
            if (rewardVideoAd.getData() != null) {
                return A.a(rewardVideoAd.getData().getEcpm(), -1.0d);
            }
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((d) this).mAdAdapter != null;
    }

    public boolean isValid() {
        return MeishuAdHelper.isValid(this.e);
    }

    public void onAdClicked() {
        ((d) this).mAdTask.a(98, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu reward onADClick"});
        sendClickCallBack(((d) this).mAdAdapter);
    }

    public void onAdClosed() {
        onAdClose();
    }

    public void onAdError(AdErrorInfo adErrorInfo) {
        b.d<RewardVideoAd> dVar = this.f;
        if (dVar != null) {
            dVar.d.a(new AdError(adErrorInfo.getCode(), adErrorInfo.getMessage()));
        }
    }

    public void onAdExposure() {
        ((d) this).mAdTask.a(97, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu reward onADExpose"});
        sendShowCallBack(((d) this).mAdAdapter);
    }

    public void onAdResponse(List<RewardVideoAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu reward onAdLoad"});
        RewardVideoAd rewardVideoAd = list.get(0);
        this.e = rewardVideoAd;
        rewardVideoAd.setMediaListener(this);
        this.e.setInteractionListener(this);
        JSONObject responseContentObj = MeishuAdHelper.getResponseContentObj(this.e, MeishuAdHelper.REWARD_ASSET_FIELDS);
        String adId = MeishuAdHelper.getAdId(this.e, responseContentObj);
        RewardVideoAd rewardVideoAd2 = this.e;
        a(rewardVideoAd2, adId, getFinalPrice(rewardVideoAd2), getRealTimePriceFromSDK(this.e), responseContentObj);
    }

    public void onReward(Map<String, Object> map) {
        ((d) this).mAdTask.a(112, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu rewarded, map = " + map});
        sendAdEventCallBack(((d) this).mAdAdapter, 3, (Object) null);
    }

    public void onSkippedVideo() {
    }

    public void onVideoCached(RewardVideoAd rewardVideoAd) {
        sendAdEventCallBack(((d) this).mAdAdapter, 45, (Object) null);
    }

    public void onVideoCompleted() {
        ((d) this).mAdTask.a(111, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        sendAdEventCallBack(((d) this).mAdAdapter, 4, (Object) null);
    }

    public void onVideoError() {
        RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu reward video error"});
    }

    public void onVideoPause() {
        sendAdEventCallBack(((d) this).mAdAdapter, 8, (Object) null);
    }

    public void onVideoResume() {
        sendAdEventCallBack(((d) this).mAdAdapter, 9, (Object) null);
    }

    public void onVideoStart() {
        sendAdEventCallBack(((d) this).mAdAdapter, 1, (Object) null);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.e != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("lossReason", "Low price");
            this.e.sendLossNotification(hashMap);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.e != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("winPrice", Integer.valueOf(i));
            this.e.sendWinNotification(hashMap);
        }
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        Activity activity = getActivity();
        if (this.e != null && activity != null && (aVar = ((d) this).mAdAdapter) != null) {
            aVar.O();
            this.e.showAd(activity);
        } else {
            RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), g, "meishu reward show failed by activity is null"});
        }
    }

    public void onAdReady(RewardVideoAd rewardVideoAd) {
        if (this.f != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(rewardVideoAd);
            this.f.d.onAdLoaded(arrayList);
        }
    }
}
