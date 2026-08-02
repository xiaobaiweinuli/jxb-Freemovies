package com.noah.adn.tanx;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.alimm.tanx.core.TanxCoreSdk;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.reward.model.VideoParam;
import com.alimm.tanx.core.ad.ad.splash.ITanxSplashAd;
import com.alimm.tanx.core.ad.ad.template.rendering.splash.ITanxSplashExpressAd;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.api.delegate.ImageDownloadListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.common.glide.SdkImgLoader;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxCustomRenderSplashAdn extends o<ITanxSplashAd> implements ITanxSplashExpressAd.OnSplashAdListener {
    public static final String f = "TanxCRSplashAdn";
    public ITanxSplashAd b;
    public ITanxRequestLoader c;
    public TanxCustomSplashRender d;
    public boolean e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ITanxRequestLoader.ITanxRequestListener<ITanxSplashAd> {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onError(TanxError tanxError) {
            this.a.d.a(new AdError(tanxError.getCode(), tanxError.getMessage()));
        }

        public void onSuccess(List<ITanxSplashAd> list) {
            this.a.d.onAdLoaded(list);
        }

        public void onTimeOut() {
            onError(new TanxError("tanx custom splash is timeout from sdk"));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ITanxRequestLoader.OnBiddingListener<ITanxAd> {
        public b() {
        }

        public void onResult(List<ITanxAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ITanxRequestLoader.OnBiddingListener<ITanxSplashAd> {
        public c() {
        }

        public void onResult(List<ITanxSplashAd> list) {
        }
    }

    public TanxCustomRenderSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.d = new TanxCustomSplashRender();
        this.e = false;
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void a(g gVar, Map<String, Object> map) {
        super.a(gVar, map);
        try {
            Object obj = map.get("sens");
            if (obj instanceof String) {
                gVar.b(1152, obj);
            }
        } catch (Throwable th) {
            RunLog.e(f, "onGetClickTypeFromRuleCompleted error", th, new Object[0]);
        }
    }

    public void destroy() {
        if (this.b != null) {
            this.b = null;
        }
    }

    public JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tanx_sdk_shake_accelertion", TanxHelper.b(((com.noah.sdk.business.adn.d) this).mAdTask));
            return jSONObject;
        } catch (Throwable th) {
            RunLog.e(f, "createInteractiveModeBizData error", th, new Object[0]);
            return super.e();
        }
    }

    public boolean enableNoahComponentService() {
        return true;
    }

    public void fetchAd(b.d<ITanxSplashAd> dVar) {
        if (this.c == null) {
            this.c = TanxCoreSdk.getSDKManager().createRequestLoader(com.noah.sdk.business.engine.a.c());
        }
        ArrayList arrayList = new ArrayList();
        TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, arrayList);
        this.c.request(new TanxAdSlot.Builder().adCount(1).pid(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).adType(1).setBrandAd(true).setRtSelection(true).setCacheUnderWifi(true).setRtDownload(true).setVideoParam(new VideoParam(true, false)).setFeedBackDialog(false).setPreviewCreatives(arrayList).build(), new a(dVar), ((com.noah.sdk.business.adn.d) this).mAdnInfo.W());
    }

    public boolean g() {
        return true;
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof ITanxSplashAd) {
            return ((ITanxSplashAd) obj).getBidInfo().getBidPrice();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || this.b == null) ? false : true;
    }

    public void onAdClicked() {
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, "splash click"});
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdClosed() {
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, "splash dismiss"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
    }

    public void onAdFinish() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
    }

    public void onAdRender(ITanxSplashExpressAd iTanxSplashExpressAd) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[0]);
    }

    public void onAdResponse(List<ITanxSplashAd> list) {
        this.b = list.get(0);
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, new String[]{"onAdLoaded"});
        ITanxSplashAd iTanxSplashAd = this.b;
        g a2 = a(iTanxSplashAd, iTanxSplashAd.getBidInfo().getCreativeId(), getPrice(), getRealTimePriceFromSDK(this.b), (Bitmap) null, TanxHelper.b((ITanxAd) this.b), (SdkAdDetail) null, false, -1L);
        a2.b(1116, G.h("noah_tanx_ad_logo"));
        a2.b(1022, this.b.getBidInfo().getSessionId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Image(this.b.getBidInfo().getCreativeItem().getImageUrl(), F.a(this.b.getBidInfo().getCreativeItem().getImageWidth(), -1), F.a(this.b.getBidInfo().getCreativeItem().getImageHeight(), -1)));
        a2.b(301, arrayList);
        a2.b(1117, this.b.getBidInfo().getCreativeItem().getVideo());
        this.d.setShakeThresholdParams(TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, a2));
        this.d.setShakeClickAble(TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo));
        this.d.setSplashShowType(TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter));
        a2.b(101, this.b.getBidInfo().getCreativeItem().getTitle());
        a2.b(100, this.b.getBidInfo().getCreativeItem().getAdvName());
        SdkImgLoader.getInstance().downloadImage(this.b.getBidInfo().getCreativeItem().getImageUrl(), (ImageDownloadListener) null);
        TanxHelper.a(this.b.getBidInfo(), a2);
    }

    public void onAdShake() {
        onAdClicked();
    }

    public void onAdShow() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), f, "splash show"});
        if (this.e) {
            return;
        }
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        this.e = true;
    }

    public void onClickCommitSuccess(ITanxAd iTanxAd) {
    }

    public void onExposureCommitSuccess(ITanxAd iTanxAd) {
    }

    public void onShowError(TanxError tanxError) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.c == null || this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.b.getBiddingInfo().setBidResult(false);
        arrayList.add(this.b);
        this.c.biddingResult(arrayList, new c());
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.c == null || this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.b.getBiddingInfo().setBidResult(true);
        arrayList.add(this.b);
        this.c.biddingResult(arrayList, new b());
    }

    public void show(ViewGroup viewGroup) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        if (this.b == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
            return;
        }
        e eVar = new e(((com.noah.sdk.business.adn.d) this).mContext, ((o) this).a);
        eVar.addView(this.d.getAdView(viewGroup.getContext(), this.b, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, this));
        viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
    }
}
