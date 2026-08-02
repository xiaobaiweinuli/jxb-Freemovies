package com.noah.adn.vivo;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.noah.adn.base.utils.h;
import com.noah.baseutil.A;
import com.noah.baseutil.k;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.business.download.d;
import com.noah.sdk.util.E;
import com.vivo.ad.model.AdError;
import com.vivo.ad.model.AppElement;
import com.vivo.ad.nativead.NativeAdListener;
import com.vivo.ad.nativead.NativeResponse;
import com.vivo.mobilead.nativead.NativeAdParams;
import com.vivo.mobilead.nativead.VivoNativeAd;
import com.vivo.mobilead.unified.base.VivoAdError;
import com.vivo.mobilead.unified.base.callback.MediaListener;
import com.vivo.mobilead.unified.base.view.NativeVideoView;
import com.vivo.mobilead.unified.base.view.VivoNativeAdContainer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class VivoNativeAdn extends l<f> {
    public static final String b = "VivoNativeAdn";
    public static final String[] c = {"j"};
    public NativeVideoView a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements NativeAdListener {
        public final /* synthetic */ f a;

        public a(f fVar) {
            this.a = fVar;
        }

        public void onADLoaded(List<NativeResponse> list) {
            if (list == null || list.isEmpty() || list.get(0) == null) {
                return;
            }
            RunLog.d(VivoNativeAdn.b, "onADLoaded -- size :  " + list.size(), new Object[0]);
            this.a.a(list.get(0));
        }

        public void onAdClose() {
            RunLog.i(VivoNativeAdn.b, "onAdClose", new Object[0]);
            this.a.c();
        }

        public void onAdShow(NativeResponse nativeResponse) {
            RunLog.i(VivoNativeAdn.b, "onAdShow", new Object[0]);
            this.a.d();
        }

        public void onClick(NativeResponse nativeResponse) {
            RunLog.d(VivoNativeAdn.b, "onClick" + nativeResponse, new Object[0]);
            this.a.b();
        }

        public void onNoAD(AdError adError) {
            RunLog.i(VivoNativeAdn.b, "onNoAD:" + adError, new Object[0]);
            this.a.a(adError);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b extends l.t {
        public final /* synthetic */ f a;

        public b(f fVar) {
            this.a = fVar;
        }

        public Bitmap a() {
            return super.a();
        }

        public List<Image> c() {
            ArrayList arrayList = new ArrayList();
            if (!k.a(this.a.b.getImgUrl())) {
                Iterator it = this.a.b.getImgUrl().iterator();
                while (it.hasNext()) {
                    arrayList.add(new Image((String) it.next(), this.a.b.getImgDimensions()[0], this.a.b.getImgDimensions()[1]));
                }
            }
            return arrayList;
        }

        public String d() {
            return this.a.b.getDesc();
        }

        public Image e() {
            return new Image(this.a.b.getIconUrl(), -1, -1);
        }

        public boolean f() {
            return this.a.b.getMaterialMode() == 4 || this.a.b.getMaterialMode() == 5;
        }

        public int g() {
            return this.a.b.getAdType() == 2 ? 1 : 2;
        }

        public String h() {
            return this.a.b.getTitle();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements d.n {
        public final /* synthetic */ Object a;

        public c(Object obj) {
            this.a = obj;
        }

        public String a() {
            Object obj = this.a;
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).optString("adId");
            }
            return "";
        }

        public String b() {
            Object obj = this.a;
            if (obj instanceof JSONObject) {
                return obj.toString();
            }
            return null;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements MediaListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public d(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onVideoCached() {
            RunLog.v(VivoNativeAdn.b, "onVideoCached", new Object[0]);
        }

        public void onVideoCompletion() {
            RunLog.v(VivoNativeAdn.b, "onVideoCompletion", new Object[0]);
            VivoNativeAdn.this.onVideoCompletion(this.a);
        }

        public void onVideoError(VivoAdError vivoAdError) {
            RunLog.v(VivoNativeAdn.b, "onVideoError", new Object[0]);
            VivoNativeAdn.this.onVideoError(this.a, 0, 0);
        }

        public void onVideoPause() {
            RunLog.v(VivoNativeAdn.b, "onVideoPause", new Object[0]);
            VivoNativeAdn.this.onVideoPause(this.a);
        }

        public void onVideoPlay() {
            RunLog.v(VivoNativeAdn.b, "onVideoPlay", new Object[0]);
        }

        public void onVideoStart() {
            RunLog.v(VivoNativeAdn.b, "onVideoStart", new Object[0]);
            VivoNativeAdn.this.onVideoPlay(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements d.a {
        public final /* synthetic */ AppElement a;

        public e(AppElement appElement) {
            this.a = appElement;
        }

        public String a() {
            return this.a.getName();
        }

        public String b() {
            return "-";
        }

        public long c() {
            return this.a.getSize();
        }

        public String d() {
            return this.a.getPrivacyPolicyUrl();
        }

        public String e() {
            return this.a.getDescription();
        }

        public String f() {
            return "-";
        }

        public String g() {
            return this.a.getDeveloper();
        }

        public String h() {
            return this.a.getVersionName();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f {
        public VivoNativeAd a;
        public NativeResponse b;
        public com.noah.sdk.business.adn.adapter.a c;
        public b.d<f> d;

        public f(b.d<f> dVar) {
            this.d = dVar;
        }

        public void a(VivoNativeAd vivoNativeAd) {
            this.a = vivoNativeAd;
        }

        public void b() {
            com.noah.sdk.business.adn.adapter.a aVar = this.c;
            if (aVar != null) {
                VivoNativeAdn.this.sendClickCallBack(aVar);
            }
        }

        public void c() {
            com.noah.sdk.business.adn.adapter.a aVar = this.c;
            if (aVar != null) {
                VivoNativeAdn.this.sendCloseCallBack(aVar);
            }
        }

        public void d() {
            com.noah.sdk.business.adn.adapter.a aVar = this.c;
            if (aVar != null) {
                VivoNativeAdn.this.sendShowCallBack(aVar);
            }
        }

        public void a(com.noah.sdk.business.adn.adapter.a aVar) {
            this.c = aVar;
        }

        public void a(NativeResponse nativeResponse) {
            this.b = nativeResponse;
            b.d<f> dVar = this.d;
            if (dVar != null) {
                dVar.d.onAdLoaded(Collections.singletonList(this));
            }
            this.d = null;
        }

        public void a(AdError adError) {
            b.d<f> dVar = this.d;
            if (dVar != null) {
                dVar.d.a(new com.noah.api.AdError(adError.getErrorCode(), adError.getErrorMsg()));
            }
            this.d = null;
        }

        public void a() {
            this.d = null;
            this.c = null;
        }
    }

    public VivoNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        VivoHelper.initIfNeeded(cVar.c(), aVar);
    }

    public static Object getAdJson(Object obj, String... strArr) {
        JSONObject jSONObject = new JSONObject();
        if (strArr.length > 0 && obj != null) {
            for (String str : strArr) {
                try {
                    Field a2 = com.noah.sdk.business.monitor.d.a(obj.getClass(), str);
                    if (a2 != null) {
                        a2.setAccessible(true);
                        obj = a2.get(obj);
                    }
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                }
            }
            if (obj instanceof com.vivo.ad.model.b) {
                com.vivo.ad.model.b bVar = (com.vivo.ad.model.b) obj;
                jSONObject.put("positionId", bVar.W());
                jSONObject.put("subCode", bVar.l0());
                jSONObject.put("adId", bVar.e());
                jSONObject.put("adType", bVar.n());
                jSONObject.put("adStyle", bVar.l());
                jSONObject.put("materialType", bVar.M());
                jSONObject.put("adSource", E.a(bVar, new String[]{"l"}));
                jSONObject.put("token", bVar.n0());
                jSONObject.put("linkUrl", bVar.J());
                jSONObject.put("renderHtml", bVar.Y());
                jSONObject.put("webviewType", bVar.p0());
                jSONObject.put("mLoadTimestamp", bVar.K());
                jSONObject.put("dspId", bVar.x());
                jSONObject.put("sourceAvatar", bVar.i0());
                jSONObject.put("renderStyle", bVar.Z());
                jSONObject.put("dealId", bVar.t());
                jSONObject.put("price", bVar.X());
                jSONObject.put("bidMode", bVar.q());
                jSONObject.put("noticeUrl", bVar.T());
                jSONObject.put("tag", bVar.m0());
                jSONObject.put("adLogo", bVar.f());
                jSONObject.put("adText", bVar.m());
                jSONObject.put("showTime", bVar.h0());
                jSONObject.put("expireTime", E.a(bVar, new String[]{"G"}));
                jSONObject.put("autoDownloadRemind", bVar.p());
                jSONObject.put("integrationBiddingAd", E.a(bVar, new String[]{"M"}));
                jSONObject.put("integrationBiddingInfo", bVar.F() != null ? bVar.F().toString() : "");
                jSONObject.put("deepLink", bVar.S() != null ? bVar.S().toString() : "");
                jSONObject.put("quickLink", bVar.f0() != null ? bVar.f0().toString() : "");
                jSONObject.put("material", bVar.g() != null ? bVar.g().toString() : "");
                jSONObject.put("app", bVar.R() != null ? bVar.R().toString() : "");
                jSONObject.put("rpkApp", bVar.e0() != null ? bVar.e0().toString() : "");
                jSONObject.put("monitorUrls", bVar.i() != null ? bVar.i().toString() : "");
                jSONObject.put("feedbackOptions", bVar.B() != null ? bVar.B().toString() : "");
                jSONObject.put("video", bVar.o0() != null ? bVar.o0().toString() : "");
                com.vivo.ad.model.e eVar = (com.vivo.ad.model.e) E.a(bVar, new String[]{"c"});
                jSONObject.put("config", eVar != null ? eVar.toString() : "");
                jSONObject.put("showPriority", bVar.g0());
                jSONObject.put("downloadDeepLink", bVar.w() != null ? bVar.w().toString() : "");
                jSONObject.put("interactInfo", bVar.G() != null ? bVar.G().toString() : "");
                jSONObject.put("styleData", bVar.k0() != null ? bVar.k0().toString() : "");
                jSONObject.put("miniProgram", bVar.h() != null ? bVar.h().toString() : "");
                RunLog.d(b, "jsonObject " + jSONObject, new Object[0]);
            }
        }
        return jSONObject;
    }

    public u createEnityRecyle() {
        return null;
    }

    public void fetchAd(b.d<f> dVar) {
        super.fetchAd(dVar);
        NativeAdParams.Builder builder = new NativeAdParams.Builder(((com.noah.sdk.business.adn.d) this).mAdnInfo.F());
        builder.setAdCount(1);
        builder.setWxAppId(com.noah.sdk.util.a.a(com.noah.sdk.service.u.o()));
        builder.setFloorPrice((int) getAdnInfo().v());
        NativeAdParams build = builder.build();
        f fVar = new f(dVar);
        VivoNativeAd vivoNativeAd = new VivoNativeAd(getActivity(), build, new a(fVar));
        fVar.a(vivoNativeAd);
        vivoNativeAd.loadAd();
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        return new VivoNativeAdContainer(getContext());
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            RunLog.d(b, "Vivo native ad get media view", new Object[0]);
            f fVar = (f) ((l) this).mNativeAdMap.get(aVar);
            if (aVar == null || fVar == null || fVar.b == null) {
                return null;
            }
            if (aVar.J()) {
                NativeVideoView nativeVideoView = new NativeVideoView(getContext());
                this.a = nativeVideoView;
                nativeVideoView.setMediaListener(new d(aVar));
                return this.a;
            }
            return createImageLayout(getContext(), aVar.m().n0(), aVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof f) {
            String valueOf = String.valueOf(((f) obj).b.getPrice());
            RunLog.i(b, "price : " + valueOf, new Object[0]);
            return A.a(valueOf, -1.0d);
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public void onAdResponse(List<f> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (f fVar : list) {
            g buildProduct = buildProduct(fVar);
            buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), false));
            com.noah.adn.vivo.c cVar = new com.noah.adn.vivo.c(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((com.noah.sdk.business.adn.d) this).mAdAdapter = cVar;
            ((l) this).mNativeAdMap.put(cVar, fVar);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(((com.noah.sdk.business.adn.d) this).mAdAdapter);
            if (!buildProduct.c4() && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
            a(fVar.b, buildProduct, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        NativeVideoView nativeVideoView;
        super.registerViewForInteraction(aVar, viewGroup, list, list2, list3);
        f fVar = (f) ((l) this).mNativeAdMap.get(aVar);
        if (fVar != null && (viewGroup instanceof VivoNativeAdContainer)) {
            fVar.a(aVar);
            if (aVar.J()) {
                fVar.b.registerView((VivoNativeAdContainer) viewGroup, list.get(0), this.a);
                if (h.f(((com.noah.sdk.business.adn.d) this).mContext) && (nativeVideoView = this.a) != null) {
                    nativeVideoView.start();
                }
            } else {
                fVar.b.registerView((VivoNativeAdContainer) viewGroup, list.get(0));
            }
        }
        b(viewGroup);
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        f fVar = (f) ((l) this).mNativeAdMap.get(aVar);
        if (fVar != null) {
            fVar.b.sendLossNotification(i, i2, 10, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        f fVar = (f) ((l) this).mNativeAdMap.get(aVar);
        if (fVar != null) {
            fVar.b.sendWinNotification(i);
        }
    }

    public final void b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ImageView) {
                childAt.setVisibility(8);
            }
            if (childAt instanceof com.vivo.ad.view.e) {
                childAt.setVisibility(8);
            }
        }
    }

    public d.n getAdnResponseInfo(f fVar) {
        return new c(getAdJson(fVar.b, c));
    }

    public int getCreateTypeFromAdn(f fVar) {
        if (fVar == null) {
            return -1;
        }
        switch (fVar.b.getMaterialMode()) {
            case 1:
                return 3;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 4;
            case 5:
                return 5;
            case com.noah.adn.tanx.nativesplash.a.m /* 6 */:
                return 9;
            default:
                return -1;
        }
    }

    public l.t getNativeProductInfo(f fVar) {
        return new b(fVar);
    }

    public final void a(NativeResponse nativeResponse, g gVar, com.noah.sdk.business.adn.adapter.a aVar) {
        AppElement appMiitInfo;
        if (!gVar.x3() || (appMiitInfo = nativeResponse.getAppMiitInfo()) == null) {
            return;
        }
        com.noah.sdk.business.download.d dVar = new com.noah.sdk.business.download.d(((com.noah.sdk.business.adn.d) this).mAdTask, aVar, new e(appMiitInfo));
        dVar.e();
        ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(aVar, dVar);
    }
}
