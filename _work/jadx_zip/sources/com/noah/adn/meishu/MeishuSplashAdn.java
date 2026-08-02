package com.noah.adn.meishu;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.meishu.sdk.core.ad.MsAdSlot;
import com.meishu.sdk.core.ad.splash.ISplashAd;
import com.meishu.sdk.core.ad.splash.SplashAdEventListener;
import com.meishu.sdk.core.ad.splash.SplashAdLoader;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.noah.api.AdError;
import com.noah.baseutil.A;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.G;
import com.noah.sdk.util.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MeishuSplashAdn extends o<ISplashAd> implements SplashAdEventListener, InteractionListener {
    public static final String e = "MeishuSplashAdn";
    public ISplashAd b;
    public boolean c;
    public b.d<ISplashAd> d;

    public MeishuSplashAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        this.c = false;
        MeishuAdHelper.initIfNeeded(cVar, ((d) this).mAdnInfo, ((d) this).mAdTask.c().getSdkConfig().useLocation() && ((d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        this.d = null;
    }

    public void fetchAd(b.d<ISplashAd> dVar) {
        int c;
        super.fetchAd(dVar);
        this.d = dVar;
        dVar.d.a();
        if (((d) this).mAdTask.getRequestInfo().requestImageWidth > 0) {
            c = ((d) this).mAdTask.getRequestInfo().requestImageWidth;
        } else {
            c = g.c(getContext());
        }
        new SplashAdLoader(getContext(), (ViewGroup) null, new MsAdSlot.Builder().setPid(((d) this).mAdnInfo.F()).setFetchCount(((d) this).mAdnInfo.E()).setWidth(c).setHeight(((d) this).mAdTask.getRequestInfo().requestImageHeight > 0 ? ((d) this).mAdTask.getRequestInfo().requestImageHeight : g.b(getContext())).setIsHideSkipBtn(false).setVideoMute(true).setSplashIsFullScreen(true).build(), this, (int) ((d) this).mAdnInfo.W()).loadAd();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        try {
            if (obj instanceof ISplashAd) {
                ISplashAd iSplashAd = (ISplashAd) obj;
                if (iSplashAd.getData() != null) {
                    return A.a(iSplashAd.getData().getEcpm(), -1.0d);
                }
            }
        } catch (Throwable th) {
            RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "get price error", th});
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((d) this).mAdAdapter != null;
    }

    public boolean isValid() {
        return MeishuAdHelper.isValid(this.b);
    }

    public void onAdClicked() {
        ((d) this).mAdTask.a(98, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash clicked"});
        if (this.c) {
            return;
        }
        this.c = true;
        sendClickCallBack(((d) this).mAdAdapter);
    }

    public void onAdClosed() {
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash close"});
    }

    public void onAdError(AdErrorInfo adErrorInfo) {
        if (adErrorInfo.getErrorType() == AdErrorInfo.LOAD_ERROR) {
            RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash load error, code: " + adErrorInfo.getCode() + " ,type: " + adErrorInfo.getErrorType() + " , msg: " + adErrorInfo.getMessage()});
            b.d<ISplashAd> dVar = this.d;
            if (dVar != null) {
                dVar.d.a(new AdError(adErrorInfo.getCode(), adErrorInfo.getMessage()));
                return;
            }
            return;
        }
        ((d) this).mAdTask.a(107, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash show error, code: " + adErrorInfo.getCode() + " ,type: " + adErrorInfo.getErrorType() + " , msg: " + adErrorInfo.getMessage()});
    }

    public void onAdExposure() {
        ((d) this).mAdTask.a(97, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash show"});
        sendShowCallBack(((d) this).mAdAdapter);
    }

    public void onAdResponse(List<ISplashAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        ISplashAd iSplashAd = list.get(0);
        this.b = iSplashAd;
        iSplashAd.setInteractionListener(this);
        JSONObject responseContentObj = MeishuAdHelper.getResponseContentObj(this.b, MeishuAdHelper.SPLASH_ASSET_FIELDS);
        String adId = MeishuAdHelper.getAdId(this.b, responseContentObj);
        ISplashAd iSplashAd2 = this.b;
        try {
            a(iSplashAd2, adId, getFinalPrice(iSplashAd2), getRealTimePriceFromSDK(this.b), (Bitmap) null, responseContentObj, false, -1L).b(1116, G.h("noah_sdk_meishu_ad_logo"));
        } catch (Throwable th) {
            RunLog.e(e, "get drawable error", th, new Object[0]);
        }
    }

    public void onAdSkip(ISplashAd iSplashAd) {
        ((d) this).mAdTask.a(110, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash skip"});
        sendAdEventCallBack(((d) this).mAdAdapter, 10, (Object) null);
    }

    public void onAdTick(long j) {
    }

    public void onAdTimeOver(ISplashAd iSplashAd) {
        ((d) this).mAdTask.a(111, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "meishu splash time over"});
        sendAdEventCallBack(((d) this).mAdAdapter, 11, (Object) null);
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.b != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("lossReason", "Low price");
            this.b.sendLossNotification(hashMap);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.b != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("winPrice", Integer.valueOf(i));
            this.b.sendWinNotification(hashMap);
        }
    }

    public void show(ViewGroup viewGroup) {
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        if (this.b != null && ((d) this).mAdAdapter != null) {
            viewGroup.addView((View) new e(((d) this).mContext, ((o) this).a), new ViewGroup.LayoutParams(-1, -1));
            this.b.showAd(viewGroup);
        } else {
            RunLog.e("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), e, "show ad failed, ad is not ready"});
        }
    }

    public void onAdReady(ISplashAd iSplashAd) {
        if (this.d != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(iSplashAd);
            this.d.d.onAdLoaded(arrayList);
        }
    }
}
