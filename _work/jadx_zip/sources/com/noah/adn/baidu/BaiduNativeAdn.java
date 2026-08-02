package com.noah.adn.baidu;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.AbstractData;
import com.baidu.mobads.sdk.api.BaiduNativeManager;
import com.baidu.mobads.sdk.api.FeedPortraitVideoView;
import com.baidu.mobads.sdk.api.IFeedPortraitListener;
import com.baidu.mobads.sdk.api.INativeVideoListener;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.XNativeView;
import com.baidu.mobads.sdk.api.XNativeViewManager;
import com.noah.api.AdError;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.business.config.server.d;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduNativeAdn extends l<NativeResponse> {
    public static final String h = "BaiduNativeAdn";
    public XNativeView a;
    public FeedPortraitVideoView b;
    public final Map<com.noah.sdk.business.adn.adapter.a, com.noah.adn.baidu.e> c;
    public String d;
    public View e;
    public View f;
    public View g;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements NativeResponse.AdShakeViewListener {
        public a() {
        }

        public void onDismiss() {
            Log.i(BaiduNativeAdn.h, "CouponFloatView onDismiss()");
            View view = BaiduNativeAdn.this.f;
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements BaiduNativeManager.FeedAdListener {
        public final /* synthetic */ b.d a;

        public c(b.d dVar) {
            this.a = dVar;
        }

        public void onLpClosed() {
        }

        public void onNativeFail(int i, String str, NativeResponse nativeResponse) {
            try {
                this.a.d.a(new AdError(i, str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNativeLoad(List<NativeResponse> list) {
            try {
                this.a.d.onAdLoaded(list);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNoAd(int i, String str, NativeResponse nativeResponse) {
            try {
                onNativeFail(i, str, nativeResponse);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onVideoDownloadFailed() {
        }

        public void onVideoDownloadSuccess() {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d extends FrameLayout {
        public d(Context context) {
            super(context);
        }

        @Override // android.view.View
        public void onVisibilityChanged(View view, int i) {
            super.onVisibilityChanged(view, i);
            if (i != 0) {
                BaiduNativeAdn.this.h();
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements NativeResponse.AdInteractionListener {
        public e() {
        }

        public void adActReward(int i) {
        }

        public void adActRewardSuccess() {
        }

        public void onADExposed() {
            ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onAdExposure"});
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
            View view = BaiduNativeAdn.this.g;
            if (view != null) {
                view.setVisibility(0);
            }
        }

        public void onADExposureFailed(int i) {
        }

        public void onADStatusChanged() {
        }

        public void onAdClick() {
            ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onAdClicked"});
            if (((l) BaiduNativeAdn.this).mNativeAd == null) {
                return;
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void onAdUnionClick() {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements IFeedPortraitListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public f(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void pauseBtnClick() {
        }

        public void playCompletion() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoCompleted"});
            com.noah.adn.baidu.e eVar = BaiduNativeAdn.this.c.get(this.a);
            if (eVar != null) {
                eVar.b();
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoCompletion(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void playError() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoError"});
            com.noah.adn.baidu.e eVar = BaiduNativeAdn.this.c.get(this.a);
            if (eVar != null) {
                eVar.c();
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoError(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter, 0, 0);
        }

        public void playPause() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoPause"});
            com.noah.adn.baidu.e eVar = BaiduNativeAdn.this.c.get(this.a);
            if (eVar != null) {
                eVar.d();
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoPause(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void playRenderingStart() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoStart"});
            com.noah.adn.baidu.e eVar = BaiduNativeAdn.this.c.get(this.a);
            if (eVar != null) {
                eVar.e();
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoPlay(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void playResume() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoResume"});
            com.noah.adn.baidu.e eVar = BaiduNativeAdn.this.c.get(this.a);
            if (eVar != null) {
                eVar.f();
            }
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoResume(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class g implements NativeResponse.AdDownloadWindowListener {
        public final /* synthetic */ FeedPortraitVideoView a;

        public g(FeedPortraitVideoView feedPortraitVideoView) {
            this.a = feedPortraitVideoView;
        }

        public void adDownloadWindowClose() {
            this.a.resume();
        }

        public void adDownloadWindowShow() {
            this.a.pause();
        }

        public void onADFunctionClick() {
        }

        public void onADPermissionClose() {
        }

        public void onADPermissionShow() {
        }

        public void onADPrivacyClick() {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class h implements XNativeView.INativeViewClickListener {
        public h() {
        }

        public void onNativeViewClick(XNativeView xNativeView) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class i implements INativeVideoListener {
        public i() {
        }

        public void onCompletion() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoCompleted"});
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoCompletion(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void onError() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoError"});
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoError(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter, 0, 0);
        }

        public void onPause() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoPause"});
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoPause(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void onRenderingStart() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoStart"});
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoPlay(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }

        public void onResume() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) BaiduNativeAdn.this).mAdTask.getSlotKey(), BaiduNativeAdn.h, new String[]{"onVideoResume"});
            BaiduNativeAdn.this.a.render();
            BaiduNativeAdn baiduNativeAdn = BaiduNativeAdn.this;
            baiduNativeAdn.onVideoResume(((com.noah.sdk.business.adn.d) baiduNativeAdn).mAdAdapter);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class j implements NativeResponse.AdShakeViewListener {
        public j() {
        }

        public void onDismiss() {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class k implements NativeResponse.AdShakeViewListener {
        public k() {
        }

        public void onDismiss() {
        }
    }

    public BaiduNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.c = new HashMap();
        this.d = "";
        this.e = null;
        this.f = null;
        this.g = null;
        BaiduAdHelper.a(cVar.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCache());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public u<NativeResponse> createEnityRecyle() {
        return new b();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        FeedPortraitVideoView g2 = g(aVar);
        if (g2 != null) {
            g2.stop();
        }
        if (this.a != null) {
            XNativeViewManager.getInstance().removeNativeView(this.a);
        }
        this.c.remove(aVar);
        h();
        super.destroy(aVar);
    }

    public void destroyAdIconView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void destroyMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        super.destroyMediaView(aVar, view);
        this.c.remove(aVar);
    }

    public void fetchAd(b.d<NativeResponse> dVar) {
        super.fetchAd(dVar);
        BaiduNativeManager baiduNativeManager = new BaiduNativeManager(com.noah.sdk.business.engine.a.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), com.noah.sdk.util.v.g());
        baiduNativeManager.setCacheVideoOnlyWifi(true);
        RequestParameters build = new RequestParameters.Builder().downloadAppConfirmPolicy(1).build();
        c cVar = new c(dVar);
        if (((com.noah.sdk.business.adn.d) this).mAdnInfo.e() == 8) {
            baiduNativeManager.loadPortraitVideoAd(build, cVar);
        } else {
            baiduNativeManager.loadFeedAd(build, cVar);
        }
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        return null;
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        return new d(((com.noah.sdk.business.adn.d) this).mContext);
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
    }

    public int getApkDownloadStatus(com.noah.sdk.business.adn.adapter.a aVar) {
        Object obj = ((l) this).mNativeAd;
        if (obj != null) {
            return BaiduAdHelper.a(((NativeResponse) obj).getDownloadStatus());
        }
        return 1;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.business.adn.adapter.a aVar2;
        try {
            if (((l) this).mNativeAd == null || (aVar2 = ((com.noah.sdk.business.adn.d) this).mAdAdapter) == null) {
                return null;
            }
            if (aVar2.m().c4()) {
                v.a("Noah-Debug", h, new String[]{"baidu usePortraitVideoPlayer? " + usePortraitVideoPlayer()});
                if (usePortraitVideoPlayer()) {
                    FeedPortraitVideoView feedPortraitVideoView = new FeedPortraitVideoView(((com.noah.sdk.business.adn.d) this).mContext);
                    this.b = feedPortraitVideoView;
                    feedPortraitVideoView.setUseDownloadFrame(true);
                    this.b.setVideoMute(((l) this).mVideoMute);
                    com.noah.adn.baidu.e eVar = new com.noah.adn.baidu.e(((com.noah.sdk.business.adn.d) this).mContext, this.b, (NativeResponse) ((l) this).mNativeAd, isAutoPlay(), usePortraitVideoPlayer(), ((l) this).mVideoLifeCallback);
                    eVar.a(((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableVideoClickPlayPause);
                    this.c.put(((com.noah.sdk.business.adn.d) this).mAdAdapter, eVar);
                    return eVar;
                }
                XNativeView xNativeView = new XNativeView(((com.noah.sdk.business.adn.d) this).mContext);
                this.a = xNativeView;
                xNativeView.setVideoMute(((l) this).mVideoMute);
                return new com.noah.adn.baidu.e(((com.noah.sdk.business.adn.d) this).mContext, this.a, (NativeResponse) ((l) this).mNativeAd, isAutoPlay(), usePortraitVideoPlayer(), ((l) this).mVideoLifeCallback);
            }
            return createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdAdapter.m().n0(), ((com.noah.sdk.business.adn.d) this).mAdAdapter);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof NativeResponse) {
            return F.a(((NativeResponse) obj).getECPMLevel(), -1.0d);
        }
        return -1.0d;
    }

    public View getShakeView(com.noah.sdk.business.adn.adapter.a aVar) {
        if (com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "enable_bd_add_shake", 0) == 0) {
            return super.getShakeView(aVar);
        }
        try {
            this.d = "";
            Object obj = ((l) this).mNativeAd;
            if (obj != null && ((com.noah.sdk.business.adn.d) this).mAdAdapter != null) {
                View renderShakeView = ((NativeResponse) obj).renderShakeView(80, 80, new j());
                if (renderShakeView != null) {
                    this.d = "shake";
                }
                if (renderShakeView == null && (renderShakeView = ((NativeResponse) ((l) this).mNativeAd).renderSlideView(120, 80, 3, new k())) != null) {
                    this.d = "slide";
                }
                if (renderShakeView != null) {
                    ViewGroup.LayoutParams layoutParams = renderShakeView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new FrameLayout.LayoutParams(120, 80);
                    }
                    renderShakeView.setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height));
                }
                if (F.c(this.d)) {
                    aVar.m().b(1098, this.d);
                }
                return renderShakeView;
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
        return super.getShakeView(aVar);
    }

    public boolean isSupport(int i2) {
        try {
            return Arrays.asList(com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "noah_baidu_coupon_style", "5,11,12,15").split(",")).contains(String.valueOf(i2));
        } catch (Exception e2) {
            NHLogger.sendException(e2);
            return false;
        }
    }

    public void onAdResponse(List<NativeResponse> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        NativeResponse nativeResponse = list.get(0);
        ((l) this).mNativeAd = nativeResponse;
        com.noah.sdk.business.ad.g buildProduct = buildProduct(nativeResponse);
        com.noah.adn.baidu.c cVar = new com.noah.adn.baidu.c(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
        ((com.noah.sdk.business.adn.d) this).mAdAdapter = cVar;
        ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(cVar);
        ((l) this).mNativeAdMap.put(((com.noah.sdk.business.adn.d) this).mAdAdapter, (NativeResponse) ((l) this).mNativeAd);
        if (!BaiduAdHelper.b((NativeResponse) ((l) this).mNativeAd) && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
            preDownloadImagesIfEnable(buildProduct.n0());
        }
        if (((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            com.noah.adn.baidu.b bVar = new com.noah.adn.baidu.b(((com.noah.sdk.business.adn.d) this).mAdTask, (NativeResponse) ((l) this).mNativeAd, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
            ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher = bVar;
            bVar.e();
        }
    }

    public void onResume() {
        FeedPortraitVideoView feedPortraitVideoView = this.b;
        if (feedPortraitVideoView != null) {
            feedPortraitVideoView.resume();
        }
    }

    public void pause(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        FeedPortraitVideoView g2 = g(aVar);
        if (g2 != null) {
            g2.pause();
        }
    }

    public boolean play(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        FeedPortraitVideoView g2 = g(aVar);
        if (g2 == null) {
            return false;
        }
        g2.setVideoMute(((l) this).mVideoMute);
        g2.play();
        NativeResponse nativeResponse = (NativeResponse) ((l) this).mNativeAdMap.get(aVar);
        if (nativeResponse == null) {
            return true;
        }
        g2.hideFeedPauseBtn(nativeResponse);
        return true;
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        Object obj = ((l) this).mNativeAd;
        if (obj == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null || viewGroup == null) {
            return;
        }
        ((NativeResponse) obj).recordImpression(viewGroup);
        ((NativeResponse) ((l) this).mNativeAd).registerViewForInteraction(viewGroup, list, list2, new e());
        boolean z = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().suportCustomCtaDownload;
        if (usePortraitVideoPlayer()) {
            FeedPortraitVideoView g2 = g(aVar);
            if (g2 != null) {
                g2.setUseDownloadFrame(true);
                if (BaiduAdHelper.b((NativeResponse) ((l) this).mNativeAd)) {
                    g2.setFeedPortraitListener(new f(aVar));
                    ((NativeResponse) ((l) this).mNativeAd).setAdPrivacyListener(new g(g2));
                }
                g2.setAdData((AbstractData) ((l) this).mNativeAd);
                g2.setVideoMute(((l) this).mVideoMute);
            }
        } else {
            XNativeView xNativeView = this.a;
            if (xNativeView != null) {
                xNativeView.setNativeItem((NativeResponse) ((l) this).mNativeAd);
                this.a.setUseDownloadFrame(true);
                if (BaiduAdHelper.b((NativeResponse) ((l) this).mNativeAd)) {
                    this.a.setNativeViewClickListener(new h());
                    this.a.setNativeVideoListener(new i());
                    this.a.render();
                    this.a.setVideoMute(((l) this).mVideoMute);
                }
            }
        }
        i();
        b(viewGroup);
    }

    public void replay(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        FeedPortraitVideoView g2 = g(aVar);
        if (g2 != null) {
            g2.setAdData((AbstractData) ((l) this).mNativeAd);
            g2.play();
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        if (((l) this).mNativeAd == null || !needDownloadConfirm() || ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            return;
        }
        v.a("Noah-Debug", h, new String[]{"baidu setDownloadConfirmListener."});
    }

    public void setMute(com.noah.sdk.business.adn.adapter.a aVar, View view, boolean z) {
        super.setMute(aVar, view, z);
        FeedPortraitVideoView g2 = g(aVar);
        if (g2 != null) {
            g2.setVideoMute(((l) this).mVideoMute);
        }
    }

    public void setNativeAdToChoiceView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void setNativeAdToMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void unregister(com.noah.sdk.business.adn.adapter.a aVar) {
    }

    public boolean usePortraitVideoPlayer() {
        return com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "enable_bd_use_portrait_video_player", 1) == 1;
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements u<NativeResponse> {
        public b() {
        }

        public boolean a(NativeResponse nativeResponse) {
            return true;
        }

        public void a(NativeResponse nativeResponse, boolean z) {
            nativeResponse.setAdPrivacyListener((NativeResponse.AdPrivacyListener) null);
        }
    }

    public final boolean c(ViewGroup viewGroup) {
        View view;
        Log.i(h, "showCouponFloatView");
        if (((l) this).mNativeAd == null || (view = this.f) == null || viewGroup == null) {
            return false;
        }
        viewGroup.removeView(view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(12);
        layoutParams.setMargins(0, 0, 0, a(((com.noah.sdk.business.adn.d) this).mContext, 10.0f));
        viewGroup.addView(this.f, layoutParams);
        return true;
    }

    public final boolean d(ViewGroup viewGroup) {
        View view;
        Log.i(h, "showCouponFloatViewLeft");
        if (((l) this).mNativeAd == null || (view = this.f) == null || viewGroup == null) {
            return false;
        }
        viewGroup.removeView(view);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(9);
        layoutParams.addRule(13);
        viewGroup.addView(this.f, layoutParams);
        return true;
    }

    public final float e() {
        return com.noah.sdk.service.u.o().e().a(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "noah_baidu_coupon_scale", 1.0f);
    }

    public final int f() {
        return com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "noah_baidu_coupon", 0);
    }

    public final void g() {
        Object obj = ((l) this).mNativeAd;
        if (obj != null) {
            this.e = ((NativeResponse) obj).renderFlipPageView();
            this.f = ((NativeResponse) ((l) this).mNativeAd).renderCouponFloatView(new a());
        }
    }

    public final void h() {
        View view = this.g;
        if (view != null) {
            com.noah.adn.base.utils.j.a(view);
            this.g = null;
        }
    }

    public final void i() {
        if (((com.noah.sdk.business.adn.d) this).mAdAdapter != null) {
            g();
            int g3 = ((com.noah.sdk.business.adn.d) this).mAdAdapter.m().g3();
            Log.i(h, "mAdAdapter.getAdnProduct().getTemplateId() = " + g3);
            int f2 = f();
            boolean z = false;
            if (isSupport(g3)) {
                if (f2 == d.e.H || f2 == d.e.J) {
                    z = d((ViewGroup) this.a);
                }
            } else if (f2 == d.e.H) {
                boolean c2 = c((ViewGroup) this.a);
                boolean e2 = e((ViewGroup) this.a);
                if (c2 || e2) {
                    z = true;
                }
            } else if (f2 == d.e.I) {
                z = e((ViewGroup) this.a);
            } else if (f2 == d.e.J) {
                z = c((ViewGroup) this.a);
            }
            ((com.noah.sdk.business.adn.d) this).mAdAdapter.m().b(1104, z ? "1" : "0");
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.noah.sdk.business.ad.g buildProduct(NativeResponse nativeResponse) {
        String a2;
        ArrayList arrayList;
        String imageUrl;
        String str;
        int p0;
        com.noah.sdk.business.ad.g buildProduct = super.buildProduct(nativeResponse);
        buildProduct.b(101, ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().exchangeTitleDesc ? nativeResponse.getTitle() : nativeResponse.getDesc());
        boolean isNeedDownloadApp = nativeResponse.isNeedDownloadApp();
        buildProduct.b(1024, nativeResponse.getActButtonString());
        buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), isNeedDownloadApp));
        buildProduct.b(1116, G.h("noah_sdk_baidu_ad_logo"));
        buildProduct.b(401, Integer.valueOf(isNeedDownloadApp ? 1 : 2));
        buildProduct.b(100, ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().exchangeTitleDesc ? nativeResponse.getDesc() : nativeResponse.getTitle());
        String iconUrl = nativeResponse.getIconUrl();
        if (F.c(iconUrl)) {
            buildProduct.b(201, new Image(iconUrl, -1, -1));
        }
        JSONObject a3 = BaiduAdHelper.a(((l) this).mNativeAd, BaiduAdHelper.a);
        if (a3 != null) {
            try {
                buildProduct.b(1021, a3.toString());
                a2 = BaiduAdHelper.a(a3);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            buildProduct.b(1049, a2);
            arrayList = new ArrayList();
            if (nativeResponse.getMultiPicUrls() == null && nativeResponse.getMultiPicUrls().size() > 1) {
                List multiPicUrls = nativeResponse.getMultiPicUrls();
                if (multiPicUrls != null) {
                    Iterator it = multiPicUrls.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Image((String) it.next(), 38, 25, 1.5d));
                        if (useMultiImageAsSingle()) {
                            break;
                        }
                    }
                }
            } else {
                imageUrl = nativeResponse.getImageUrl();
                if (F.b(imageUrl) && nativeResponse.getMultiPicUrls() != null && nativeResponse.getMultiPicUrls().size() > 0) {
                    imageUrl = (String) nativeResponse.getMultiPicUrls().get(0);
                }
                str = imageUrl;
                p0 = buildProduct.p0();
                if (p0 == 5 && p0 != 9) {
                    arrayList.add(new Image(str, nativeResponse.getMainPicWidth(), nativeResponse.getMainPicHeight(), 1.7777777777777777d));
                } else {
                    arrayList.add(new Image(str, nativeResponse.getMainPicWidth(), nativeResponse.getMainPicHeight(), 0.5625d));
                }
            }
            buildProduct.b(301, arrayList);
            buildProduct.b(526, Boolean.valueOf((BaiduAdHelper.b(nativeResponse) || configUseVideoAdAsImageAd()) ? false : true));
            return buildProduct;
        }
        a2 = "";
        buildProduct.b(1049, a2);
        arrayList = new ArrayList();
        if (nativeResponse.getMultiPicUrls() == null) {
        }
        imageUrl = nativeResponse.getImageUrl();
        if (F.b(imageUrl)) {
            imageUrl = (String) nativeResponse.getMultiPicUrls().get(0);
        }
        str = imageUrl;
        p0 = buildProduct.p0();
        if (p0 == 5) {
        }
        arrayList.add(new Image(str, nativeResponse.getMainPicWidth(), nativeResponse.getMainPicHeight(), 0.5625d));
        buildProduct.b(301, arrayList);
        buildProduct.b(526, Boolean.valueOf((BaiduAdHelper.b(nativeResponse) || configUseVideoAdAsImageAd()) ? false : true));
        return buildProduct;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(NativeResponse nativeResponse) {
        if (nativeResponse != null) {
            return BaiduAdHelper.a(nativeResponse, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
        }
        return -1;
    }

    public final boolean e(ViewGroup viewGroup) {
        View view;
        Log.i(h, "showFlipPageView");
        if (((l) this).mNativeAd == null || (view = this.e) == null || viewGroup == null) {
            return false;
        }
        viewGroup.removeView(view);
        int e2 = (int) (e() * 250.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(e2, e2);
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        viewGroup.addView(this.e, layoutParams);
        return true;
    }

    public final void b(ViewGroup viewGroup) {
        h();
        if (com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "enable_bd_bullet_view", 0) == 0) {
            Log.i(h, "showBulletViewIfNeed, is not enable");
            return;
        }
        Object obj = ((l) this).mNativeAd;
        if (obj != null && viewGroup != null) {
            View renderBulletView = ((NativeResponse) obj).renderBulletView(-1, -2);
            this.g = renderBulletView;
            if (renderBulletView != null) {
                renderBulletView.setVisibility(8);
                try {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = a(((com.noah.sdk.business.adn.d) this).mContext, com.noah.sdk.service.u.o().e().b(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), "bd_bullet_view_top_margin", 50));
                    viewGroup.addView(this.g, layoutParams);
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            Log.i(h, "showBulletViewIfNeed, mBulletView is null");
            return;
        }
        Log.i(h, "showBulletViewIfNeed, mNativeAd or parent is null");
    }

    public final FeedPortraitVideoView g(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.adn.baidu.e eVar = this.c.get(aVar);
        if (eVar != null) {
            return eVar.getFeedPortraitVideoView();
        }
        return null;
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
