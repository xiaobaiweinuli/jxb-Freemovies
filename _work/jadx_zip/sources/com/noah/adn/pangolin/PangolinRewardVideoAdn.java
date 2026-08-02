package com.noah.adn.pangolin;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.noah.adn.pangolin.PangolinHelper;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.service.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinRewardVideoAdn extends n<TTRewardVideoAd> implements TTRewardVideoAd.RewardAdInteractionListener {
    public static final String h = "PangolinRewardVideoAdn";
    public TTRewardVideoAd e;
    public boolean f;
    public final int g;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTAdNative.RewardVideoAdListener {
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

        public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(tTRewardVideoAd);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onRewardVideoCached(TTRewardVideoAd tTRewardVideoAd) {
        }

        public void onRewardVideoCached() {
            PangolinRewardVideoAdn pangolinRewardVideoAdn = PangolinRewardVideoAdn.this;
            pangolinRewardVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) pangolinRewardVideoAdn).mAdAdapter, 45, null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements PangolinHelper.d {
        public b() {
        }

        @Override // com.noah.adn.pangolin.PangolinHelper.d
        public void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj) {
            PangolinRewardVideoAdn.this.sendAdEventCallBack(aVar, i, obj);
        }
    }

    public PangolinRewardVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        PangolinHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o(), ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().getExtraDataString());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.g = i();
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.e = null;
    }

    public void fetchAd(b.d<TTRewardVideoAd> dVar) {
        String str;
        super.fetchAd(dVar);
        String a2 = ((com.noah.sdk.business.adn.d) this).mAdTask.c().d().a("ali_utdid");
        Map map = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().rewardVideoMediaExtraData;
        if (map == null) {
            str = "";
        } else {
            if (map.containsKey("thirdAdCode")) {
                map.put("thirdAdCode", ((com.noah.sdk.business.adn.d) this).mAdnInfo.F());
            }
            Set<String> keySet = map.keySet();
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str2 : keySet) {
                    jSONObject.put(str2, map.get(str2));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            str = jSONObject.toString();
        }
        TTAdSdk.getAdManager().createAdNative(getContext()).loadRewardVideoAd(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask).setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSupportDeepLink(true).setUserID(a2).setOrientation(1).setMediaExtra(str).build(), new a(dVar));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof TTRewardVideoAd) || (mediaExtraInfo = ((TTRewardVideoAd) obj).getMediaExtraInfo()) == null) {
            return -1.0d;
        }
        if (mediaExtraInfo.get("price") instanceof Integer) {
            return ((Integer) r3).intValue();
        }
        return -1.0d;
    }

    public final int i() {
        return u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "pangolin_check_reward_valid", 0);
    }

    public boolean isReadyForShowImpl() {
        return ((com.noah.sdk.business.adn.d) this).mAdAdapter != null;
    }

    public final void j() {
        if (this.f) {
            return;
        }
        this.f = true;
        super.onAdClose();
    }

    public void onAdClose() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward closed"});
        j();
    }

    public void onAdResponse(List<TTRewardVideoAd> list) {
        String str;
        String str2;
        TTRewardVideoAd tTRewardVideoAd = list.get(0);
        this.e = tTRewardVideoAd;
        tTRewardVideoAd.setRewardAdInteractionListener(this);
        JSONObject a2 = PangolinHelper.a(PangolinHelper.p, this.e);
        if (a2 == null) {
            str = "";
            str2 = "";
        } else {
            str = PangolinHelper.a(a2);
            str2 = PangolinHelper.b(a2);
        }
        if (F.b(str)) {
            str = PangolinHelper.a(this.e);
        }
        TTRewardVideoAd tTRewardVideoAd2 = this.e;
        com.noah.sdk.business.ad.g a3 = a(tTRewardVideoAd2, str, getFinalPrice(tTRewardVideoAd2), getRealTimePriceFromSDK(this.e), a2);
        if (F.c(str2)) {
            a3.b(1058, str2);
        }
        PangolinHelper.a(a3, (Map<String, Object>) this.e.getMediaExtraInfo());
        this.e.setDownloadListener(PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, new b()));
    }

    public void onAdShow() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onAdVideoBarClick() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward clicked"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onRewardArrived(boolean z, int i, Bundle bundle) {
        if (this.g <= 0) {
            return;
        }
        if (bundle == null) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin rewarded arrived, reward verify = " + z + " , reward type = " + i + " , extra info is null"});
            sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
            return;
        }
        int i2 = bundle.getInt("reward_extra_key_error_code");
        String string = bundle.getString("reward_extra_key_reward_name");
        int i3 = bundle.getInt("reward_extra_key_reward_amount");
        float f = bundle.getFloat("reward_extra_key_reward_propose");
        HashMap hashMap = new HashMap();
        hashMap.put("is_reward_valid", z ? "1" : "0");
        hashMap.put("reward_type", String.valueOf(i));
        hashMap.put("reward_name", string);
        hashMap.put("reward_amount", String.valueOf(i3));
        hashMap.put("reward_propose", String.valueOf(f));
        hashMap.put("reward_code", String.valueOf(i2));
        a(hashMap);
        boolean z2 = i2 != 10111;
        int i4 = this.g;
        if (i4 == 3) {
            z2 = z2 && z;
        } else if (i4 == 2) {
            z2 = z;
        }
        if (!z2) {
            v.d("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new String[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, "pangolin rewarded arrived, reward verify = " + z + " , reward type = " + i + " ,errorCode : " + i2 + " , is illegal callback, do not send event"});
            return;
        }
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin rewarded arrived, reward verify = " + z + " , reward type = " + i + " , rewardName = " + string});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
    }

    @Deprecated
    public void onRewardVerify(boolean z, int i, String str, int i2, String str2) {
        if (this.g > 0) {
            return;
        }
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin rewarded verify, reward verify = " + z + " rewardAmount = " + i + " rewardName = " + str});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
    }

    public void onSkippedVideo() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward skipped"});
        j();
    }

    public void onVideoComplete() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void onVideoError() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward video error"});
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        TTRewardVideoAd tTRewardVideoAd = this.e;
        if (tTRewardVideoAd != null) {
            tTRewardVideoAd.loss((Double) null, (String) null, (String) null);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        TTRewardVideoAd tTRewardVideoAd = this.e;
        if (tTRewardVideoAd != null) {
            tTRewardVideoAd.win(Double.valueOf(-1.0d));
        }
    }

    public void show() {
        com.noah.sdk.business.adn.adapter.a aVar;
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            Activity activity = getActivity();
            if (activity != null && (aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter) != null) {
                aVar.O();
                this.e.showRewardVideoAd(activity);
            } else {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"pangolin reward show failed by activity is null"});
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
