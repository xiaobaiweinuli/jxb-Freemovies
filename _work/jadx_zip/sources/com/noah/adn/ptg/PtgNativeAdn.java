package com.noah.adn.ptg;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.noah.api.delegate.IVideoLifeCallback;
import com.noah.baseutil.F;
import com.noah.baseutil.k;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.player.b;
import com.noah.sdk.util.G;
import com.ptg.adsdk.lib.PtgAdSdk;
import com.ptg.adsdk.lib.interf.NativeAdvertData;
import com.ptg.adsdk.lib.interf.PtgNativeExpressAd;
import com.ptg.adsdk.lib.model.AdBidLossReason;
import com.ptg.adsdk.lib.model.AdError;
import com.ptg.adsdk.lib.model.AdSlot;
import com.ptg.adsdk.lib.model.PtgImageInfo;
import com.ptg.adsdk.lib.provider.PtgAdNative;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PtgNativeAdn extends l<PtgNativeExpressAd> {
    public static final String c = "PtgNativeAdn";
    public b.d<PtgNativeExpressAd> a;
    public com.noah.sdk.player.b b;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements PtgAdNative.NativeExpressAdListener {
        public a() {
        }

        public void onError(AdError adError) {
            if (adError != null) {
                Log.d(PtgNativeAdn.c, "加载失败,code:" + adError.getErrorCode() + " msg:" + adError.getMessage());
                b.d<PtgNativeExpressAd> dVar = PtgNativeAdn.this.a;
                if (dVar != null) {
                    dVar.d.a(new com.noah.api.AdError(adError.getErrorCode(), adError.getMessage()));
                }
            }
        }

        public void onNativeExpressAdLoad(PtgNativeExpressAd ptgNativeExpressAd) {
            if (PtgNativeAdn.this.a != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ptgNativeExpressAd);
                PtgNativeAdn.this.a.d.onAdLoaded(arrayList);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b extends l.t {
        public final /* synthetic */ NativeAdvertData a;
        public final /* synthetic */ PtgNativeExpressAd b;

        public b(NativeAdvertData nativeAdvertData, PtgNativeExpressAd ptgNativeExpressAd) {
            this.a = nativeAdvertData;
            this.b = ptgNativeExpressAd;
        }

        public Drawable b() {
            try {
                return G.h("noah_sdk_ptg_ad_logo");
            } catch (Throwable th) {
                RunLog.e(PtgNativeAdn.c, "getAdLogoDrawable error", th, new Object[0]);
                return null;
            }
        }

        public List<Image> c() {
            ArrayList arrayList = new ArrayList();
            if (this.b.isVideo()) {
                String videoCover = this.a.getVideoCover();
                if (F.c(videoCover)) {
                    arrayList.add(new Image(videoCover, this.a.getWidth(), this.a.getHeight()));
                }
            } else {
                List<PtgImageInfo> imageList = this.a.getImageList();
                if (!k.a(imageList)) {
                    for (PtgImageInfo ptgImageInfo : imageList) {
                        arrayList.add(new Image(ptgImageInfo.getImageUrl(), ptgImageInfo.getWidth(), ptgImageInfo.getHeight()));
                    }
                }
            }
            return arrayList;
        }

        public String d() {
            return this.a.getDesc();
        }

        public Image e() {
            return new Image(this.a.getLogo(), -1, -1);
        }

        public boolean f() {
            return this.b.isVideo() && !PtgNativeAdn.this.configUseVideoAdAsImageAd();
        }

        public int g() {
            return 2;
        }

        public String h() {
            return this.a.getTitle();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements PtgNativeExpressAd.AdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClicked() {
            ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.F()});
            PtgNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdDismiss() {
            Log.d(PtgNativeAdn.c, "关闭了");
        }

        public void onAdShow() {
            com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) PtgNativeAdn.this).mCustomVideoViewMap.get(this.a);
            if (bVar != null && PtgNativeAdn.this.isAutoPlay()) {
                bVar.t();
            }
            ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.F()});
            PtgNativeAdn.this.sendShowCallBack(this.a);
        }

        public void onRenderFail(AdError adError) {
            ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdnInfo.F()});
        }

        public void onRenderSuccess(View view) {
            Log.d(PtgNativeAdn.c, "渲染成功");
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e extends l<PtgNativeExpressAd>.s {
        public final /* synthetic */ PtgNativeExpressAd.CustomizeVideo f;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(f fVar, com.noah.sdk.player.b bVar, PtgNativeExpressAd.CustomizeVideo customizeVideo, com.noah.sdk.business.adn.adapter.a aVar) {
            super(PtgNativeAdn.this, fVar, bVar);
            this.f = customizeVideo;
            this.g = aVar;
        }

        public boolean b(int i, int i2) {
            return super.b(i, i2);
        }

        public void e() {
            super.e();
            this.f.reportVideoStart();
            PtgNativeAdn.this.g(this.g);
        }

        public void onCompletion() {
            super.onCompletion();
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.getSlotKey(), PtgNativeAdn.c, "ptg native ad on video complete"});
            this.f.reportVideoComplete();
        }

        public void onPause() {
            super.onPause();
            this.f.reportVideoPause();
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) PtgNativeAdn.this).mAdTask.getSlotKey(), PtgNativeAdn.c, "ptg native ad on video pause"});
        }
    }

    public PtgNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        PtgAdvertHelper.a(getContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public u<PtgNativeExpressAd> createEnityRecyle() {
        return new d();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        if (aVar != null) {
            PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ((l) this).mNativeAdMap.remove(aVar);
            if (ptgNativeExpressAd != null) {
                ptgNativeExpressAd.destroy();
            }
            aVar.a((IVideoLifeCallback) null);
        }
        super.destroy(aVar);
    }

    public boolean enableRegisterViewPost(com.noah.sdk.business.adn.adapter.a aVar) {
        return false;
    }

    public void fetchAd(b.d<PtgNativeExpressAd> dVar) {
        super.fetchAd(dVar);
        this.a = dVar;
        PtgAdSdk.get().loadNativeExpressAd(getContext(), new AdSlot.Builder().setPtgSlotId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSelfRender(true).build(), new a());
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            RunLog.d(c, "ptg native ad get media view", new Object[0]);
            PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ((l) this).mNativeAdMap.get(aVar);
            if (aVar == null || ptgNativeExpressAd == null) {
                return null;
            }
            if (aVar.J()) {
                View a2 = a(aVar, ptgNativeExpressAd);
                ViewParent parent = a2.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(a2);
                }
                a2.setMute(((l) this).mVideoMute);
                ((l) this).mCustomVideoViewMap.put(aVar, a2);
                return a2;
            }
            return createImageLayout(getContext(), aVar.m().n0(), aVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof PtgNativeExpressAd) {
            return ((PtgNativeExpressAd) obj).getEcpm();
        }
        return -1.0d;
    }

    public boolean isValid() {
        if (!((com.noah.sdk.business.adn.d) this).mAds.isEmpty() && ((com.noah.sdk.business.adn.d) this).mAds.get(0) != null) {
            return ((PtgNativeExpressAd) ((com.noah.sdk.business.adn.d) this).mAds.get(0)).isReady();
        }
        return super/*com.noah.sdk.business.adn.d*/.isValid();
    }

    public void onAdResponse(List<PtgNativeExpressAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (PtgNativeExpressAd ptgNativeExpressAd : list) {
            g buildProduct = buildProduct(ptgNativeExpressAd);
            JSONObject a2 = PtgAdvertHelper.a(ptgNativeExpressAd);
            if (a2 != null) {
                buildProduct.b(1021, a2.toString());
            }
            buildProduct.b(1049, PtgAdvertHelper.a(ptgNativeExpressAd.getAdvertData(), a2));
            com.noah.adn.ptg.b bVar = new com.noah.adn.ptg.b(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((l) this).mNativeAdMap.put(bVar, ptgNativeExpressAd);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(bVar);
            if (!buildProduct.c4()) {
                if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                    preDownloadImagesIfEnable(buildProduct.n0());
                }
            } else if (isAutoPlay()) {
                a((com.noah.sdk.business.adn.adapter.a) bVar, ptgNativeExpressAd);
            }
            Log.i(c, "isVideo:" + buildProduct.c4());
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ((l) this).mNativeAdMap.get(aVar);
        if (ptgNativeExpressAd == null) {
            return;
        }
        ptgNativeExpressAd.registerAdvertViews(viewGroup, list, list2, (View) null);
        ptgNativeExpressAd.setExpressInteractionListener(new c(aVar));
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ((l) this).mNativeAdMap.get(aVar);
        if (ptgNativeExpressAd != null) {
            AdBidLossReason adBidLossReason = new AdBidLossReason();
            adBidLossReason.setLossCode("1001");
            ptgNativeExpressAd.notifyBidLoss(adBidLossReason);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        PtgNativeExpressAd ptgNativeExpressAd = (PtgNativeExpressAd) ((l) this).mNativeAdMap.get(aVar);
        if (ptgNativeExpressAd != null) {
            ptgNativeExpressAd.notifyBidWin(i, -1.0d);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements u<PtgNativeExpressAd> {
        public d() {
        }

        public void a(PtgNativeExpressAd ptgNativeExpressAd, boolean z) {
            if (z) {
                ptgNativeExpressAd.destroy();
            }
        }

        public boolean a(PtgNativeExpressAd ptgNativeExpressAd) {
            return ptgNativeExpressAd.isReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) this).mCustomVideoViewMap.get(aVar);
        if (bVar != null) {
            bVar.f();
        }
    }

    public l.t getNativeProductInfo(PtgNativeExpressAd ptgNativeExpressAd) {
        if (ptgNativeExpressAd == null || ptgNativeExpressAd.getAdvertData() == null) {
            return null;
        }
        return new b(ptgNativeExpressAd.getAdvertData(), ptgNativeExpressAd);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(PtgNativeExpressAd ptgNativeExpressAd) {
        if (ptgNativeExpressAd != null) {
            return PtgAdvertHelper.a(ptgNativeExpressAd, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
        }
        return -1;
    }

    public final synchronized com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, PtgNativeExpressAd ptgNativeExpressAd) {
        com.noah.sdk.player.b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        if (!(aVar instanceof f)) {
            return null;
        }
        f fVar = (f) aVar;
        PtgNativeExpressAd.CustomizeVideo customizeVideo = ptgNativeExpressAd.getCustomizeVideo();
        if (customizeVideo == null) {
            return null;
        }
        String videoUrl = customizeVideo.getVideoUrl();
        if (F.b(videoUrl)) {
            return null;
        }
        b.e customMediaViewParams = getCustomMediaViewParams(fVar, videoUrl, new Image(customizeVideo.getCoverUrl(), ptgNativeExpressAd.getAdvertData().getWidth(), ptgNativeExpressAd.getAdvertData().getHeight()));
        com.noah.sdk.player.b bVar2 = new com.noah.sdk.player.b(customMediaViewParams);
        aVar.m().b(1130, 1);
        aVar.m().b(1140, Boolean.valueOf(customMediaViewParams.a()));
        bVar2.setVideoEventListener(new e(fVar, bVar2, customizeVideo, aVar));
        this.b = bVar2;
        return bVar2;
    }
}
