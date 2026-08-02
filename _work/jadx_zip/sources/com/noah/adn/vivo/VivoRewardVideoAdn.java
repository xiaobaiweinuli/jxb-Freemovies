package com.noah.adn.vivo;

import com.noah.adn.tencent.f;
import com.noah.api.AdError;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.service.u;
import com.noah.sdk.util.E;
import com.vivo.mobilead.unified.base.AdParams;
import com.vivo.mobilead.unified.base.VivoAdError;
import com.vivo.mobilead.unified.base.callback.MediaListener;
import com.vivo.mobilead.unified.reward.UnifiedVivoRewardVideoAd;
import com.vivo.mobilead.unified.reward.UnifiedVivoRewardVideoAdListener;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class VivoRewardVideoAdn extends n<UnifiedVivoRewardVideoAd> {
    public static final String i = "VivoRewardVideoAdn";
    public UnifiedVivoRewardVideoAd e;
    public AdParams.Builder f;
    public boolean g;
    public MediaListener h;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements UnifiedVivoRewardVideoAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdClick() {
            RunLog.d(VivoRewardVideoAdn.i, "onAdClick", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendClickCallBack(((d) vivoRewardVideoAdn).mAdAdapter);
        }

        public void onAdClose() {
            RunLog.d(VivoRewardVideoAdn.i, "onAdClose", new Object[0]);
            VivoRewardVideoAdn.this.onAdClose();
        }

        public void onAdFailed(VivoAdError vivoAdError) {
            RunLog.d(VivoRewardVideoAdn.i, "onAdFailed: " + vivoAdError.toString(), new Object[0]);
            this.a.d.a(new AdError(vivoAdError.getCode(), vivoAdError.getMsg()));
        }

        public void onAdReady() {
            RunLog.d(VivoRewardVideoAdn.i, "onAdReady", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.g = true;
            ((d) vivoRewardVideoAdn).mAds.add(VivoRewardVideoAdn.this.e);
            this.a.d.onAdLoaded(((d) VivoRewardVideoAdn.this).mAds);
        }

        public void onAdShow() {
            RunLog.d(VivoRewardVideoAdn.i, "onAdShow", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendShowCallBack(((d) vivoRewardVideoAdn).mAdAdapter);
            VivoRewardVideoAdn vivoRewardVideoAdn2 = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn2.sendAdEventCallBack(((d) vivoRewardVideoAdn2).mAdAdapter, 1, null);
        }

        public void onRewardVerify() {
            RunLog.d(VivoRewardVideoAdn.i, "onRewardVerify", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendAdEventCallBack(((d) vivoRewardVideoAdn).mAdAdapter, 3, null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements MediaListener {
        public b() {
        }

        public void onVideoCached() {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoCached", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendAdEventCallBack(((d) vivoRewardVideoAdn).mAdAdapter, 45, null);
        }

        public void onVideoCompletion() {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoCompletion", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendAdEventCallBack(((d) vivoRewardVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoError(VivoAdError vivoAdError) {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoError: " + vivoAdError.toString(), new Object[0]);
        }

        public void onVideoPause() {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoPause", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendAdEventCallBack(((d) vivoRewardVideoAdn).mAdAdapter, 8, null);
        }

        public void onVideoPlay() {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoPlay", new Object[0]);
        }

        public void onVideoStart() {
            RunLog.d(VivoRewardVideoAdn.i, "onVideoStart", new Object[0]);
            VivoRewardVideoAdn vivoRewardVideoAdn = VivoRewardVideoAdn.this;
            vivoRewardVideoAdn.sendAdEventCallBack(((d) vivoRewardVideoAdn).mAdAdapter, 1, null);
        }
    }

    public VivoRewardVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.h = new b();
        VivoHelper.initIfNeeded(cVar.c(), aVar);
    }

    public void destroy() {
        UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = this.e;
        if (unifiedVivoRewardVideoAd != null) {
            unifiedVivoRewardVideoAd.destroy();
        }
    }

    public void fetchAd(b.d<UnifiedVivoRewardVideoAd> dVar) {
        super.fetchAd(dVar);
        AdParams.Builder builder = new AdParams.Builder(((d) this).mAdnInfo.F());
        this.f = builder;
        builder.setWxAppid(com.noah.sdk.util.a.a(u.o()));
        this.f.setVideoPlayMute(getAdContext().e().a(getSlotKey(), ((d) this).mAdnInfo.i(), "hcsdk_video_play_mutely", 1) == 1);
        this.f.setFloorPrice((int) getAdnInfo().v());
        UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = new UnifiedVivoRewardVideoAd(getContext(), this.f.build(), new a(dVar));
        this.e = unifiedVivoRewardVideoAd;
        unifiedVivoRewardVideoAd.setMediaListener(this.h);
        this.e.loadAd();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        return this.e.getPrice();
    }

    public void onAdResponse(List<UnifiedVivoRewardVideoAd> list) {
        String str;
        JSONObject a2 = a(this.e);
        if (a2 == null) {
            str = "";
        } else {
            str = VivoHelper.getAdId(a2);
        }
        UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = this.e;
        a(unifiedVivoRewardVideoAd, str, getFinalPrice(unifiedVivoRewardVideoAd), getRealTimePriceFromSDK(this.e), a2);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i2, int i3) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i2, i3);
        UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = this.e;
        if (unifiedVivoRewardVideoAd != null) {
            unifiedVivoRewardVideoAd.sendLossNotification(i3, i2, 10, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i2);
        UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = this.e;
        if (unifiedVivoRewardVideoAd != null) {
            unifiedVivoRewardVideoAd.sendWinNotification(i2);
        }
    }

    public void show() {
        if (this.g) {
            UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd = this.e;
            if (unifiedVivoRewardVideoAd != null) {
                unifiedVivoRewardVideoAd.showAd(getActivity());
                com.noah.sdk.business.adn.adapter.a aVar = ((d) this).mAdAdapter;
                if (aVar != null) {
                    aVar.O();
                }
            }
            this.g = false;
        }
    }

    public final JSONObject a(UnifiedVivoRewardVideoAd unifiedVivoRewardVideoAd) {
        Object a2;
        Class<? super Object> superclass;
        JSONObject jSONObject = new JSONObject();
        try {
            a2 = E.a(E.a(unifiedVivoRewardVideoAd, new String[]{"adWrap"}), new String[]{"E"});
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (a2 == null || (superclass = a2.getClass().getSuperclass().getSuperclass().getSuperclass()) == null) {
            return null;
        }
        Field declaredField = superclass.getDeclaredField(f.L);
        declaredField.setAccessible(true);
        Object obj = declaredField.get(a2);
        if (obj instanceof com.vivo.ad.model.b) {
            for (String str : obj.toString().replace("ADItemData{", "").replace("}", "").split(", ")) {
                String[] split = str.split("=", 2);
                try {
                    jSONObject.put(split[0], split[1].replace("'", ""));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            RunLog.i(i, "jsonObject: " + jSONObject, new Object[0]);
        }
        return jSONObject;
    }
}
