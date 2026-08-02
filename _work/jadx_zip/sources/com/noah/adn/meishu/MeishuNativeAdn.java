package com.noah.adn.meishu;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.meishu.sdk.core.ad.MsAdSlot;
import com.meishu.sdk.core.ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.ad.recycler.RecyclerAdEventListener;
import com.meishu.sdk.core.ad.recycler.RecyclerMixAdLoader;
import com.meishu.sdk.core.ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.utils.AdErrorInfo;
import com.meishu.sdk.platform.ms.recycler.MsCustomVideo;
import com.noah.api.AdError;
import com.noah.api.delegate.IVideoLifeCallback;
import com.noah.baseutil.A;
import com.noah.baseutil.F;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.business.download.d;
import com.noah.sdk.player.b;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MeishuNativeAdn extends l<RecyclerAdData> implements RecyclerAdEventListener {
    public static final String b = "MeishuNativeAdn";
    public b.d<RecyclerAdData> a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements d.a {
        public final /* synthetic */ RecyclerAdData a;

        public a(RecyclerAdData recyclerAdData) {
            this.a = recyclerAdData;
        }

        public String a() {
            return this.a.getAppName();
        }

        public String b() {
            return this.a.getAppPremissionUrl();
        }

        public long c() {
            return 0L;
        }

        public String d() {
            return this.a.getPrivacyAgreement();
        }

        public String e() {
            return this.a.getDesc();
        }

        public String f() {
            return this.a.getIconUrl();
        }

        public String g() {
            return this.a.getDeveloper();
        }

        public String h() {
            return this.a.getAppVersion();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b extends l.t {
        public final /* synthetic */ RecyclerAdData a;

        public b(RecyclerAdData recyclerAdData) {
            this.a = recyclerAdData;
        }

        public Drawable b() {
            try {
                return G.h("noah_sdk_meishu_ad_logo");
            } catch (Throwable th) {
                RunLog.e(MeishuNativeAdn.b, "getAdLogoDrawable error", th, new Object[0]);
                return null;
            }
        }

        public List<Image> c() {
            ArrayList arrayList = new ArrayList();
            if (this.a.getAdPatternType() == 2) {
                String videoCover = this.a.getVideoCover();
                if (F.c(videoCover)) {
                    arrayList.add(new Image(videoCover, this.a.getWidth(), this.a.getHeight()));
                }
            } else {
                String[] imgUrls = this.a.getImgUrls();
                if (imgUrls != null && imgUrls.length > 0) {
                    for (String str : imgUrls) {
                        arrayList.add(new Image(str, this.a.getWidth(), this.a.getHeight()));
                    }
                }
            }
            return arrayList;
        }

        public String d() {
            return this.a.getDesc();
        }

        public Image e() {
            return new Image(this.a.getIconUrl(), -1, -1);
        }

        public boolean f() {
            return this.a.getAdPatternType() == 2 && !MeishuNativeAdn.this.configUseVideoAdAsImageAd();
        }

        public int g() {
            return this.a.getInteractionType() == 1 ? 1 : 2;
        }

        public String h() {
            return this.a.getTitle();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements RecylcerAdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClicked() {
            ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.F()});
            MeishuNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdClosed() {
        }

        public void onAdExposure() {
            com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) MeishuNativeAdn.this).mCustomVideoViewMap.get(this.a);
            if (bVar != null && MeishuNativeAdn.this.isAutoPlay()) {
                bVar.t();
            }
            ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.F()});
            MeishuNativeAdn.this.sendShowCallBack(this.a);
        }

        public void onAdRenderFailed() {
            ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdnInfo.F()});
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e extends l<RecyclerAdData>.s {
        public final /* synthetic */ MsCustomVideo f;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(f fVar, com.noah.sdk.player.b bVar, MsCustomVideo msCustomVideo, com.noah.sdk.business.adn.adapter.a aVar) {
            super(MeishuNativeAdn.this, fVar, bVar);
            this.f = msCustomVideo;
            this.g = aVar;
        }

        public boolean b(int i, int i2) {
            return super.b(i, i2);
        }

        public void e() {
            super.e();
            this.f.reportVideoStart();
            MeishuNativeAdn.this.g(this.g);
        }

        public void onCompletion() {
            super.onCompletion();
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.getSlotKey(), MeishuNativeAdn.b, "meishu native ad on video complete"});
            this.f.reportVideoComplete();
        }

        public void onPause() {
            super.onPause();
            this.f.reportVideoPause();
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) MeishuNativeAdn.this).mAdTask.getSlotKey(), MeishuNativeAdn.b, "meishu native ad on video pause"});
        }
    }

    public MeishuNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        MeishuAdHelper.initIfNeeded(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1);
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public u<RecyclerAdData> createEnityRecyle() {
        return new d();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        if (aVar != null) {
            RecyclerAdData recyclerAdData = (RecyclerAdData) ((l) this).mNativeAdMap.remove(aVar);
            if (recyclerAdData != null) {
                recyclerAdData.destroy();
            }
            aVar.a((IVideoLifeCallback) null);
        }
        super.destroy(aVar);
    }

    public boolean enableRegisterViewPost(com.noah.sdk.business.adn.adapter.a aVar) {
        return false;
    }

    public void fetchAd(b.d<RecyclerAdData> dVar) {
        super.fetchAd(dVar);
        this.a = dVar;
        new RecyclerMixAdLoader(getContext(), new MsAdSlot.Builder().setPid(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setFetchCount(((com.noah.sdk.business.adn.d) this).mAdnInfo.E()).setIsVideoAutoPlay(isAutoPlay()).build(), this).loadAd();
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            RunLog.d(b, "meishu native ad get media view", new Object[0]);
            RecyclerAdData recyclerAdData = (RecyclerAdData) ((l) this).mNativeAdMap.get(aVar);
            if (aVar != null && recyclerAdData != null) {
                if (aVar.J()) {
                    View a2 = a(aVar, recyclerAdData);
                    if (a2 == null) {
                        RunLog.e(b, "meishu native ad get media view is invalidate", new Object[0]);
                        return null;
                    }
                    ViewParent parent = a2.getParent();
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(a2);
                    }
                    a2.setMute(((l) this).mVideoMute);
                    ((l) this).mCustomVideoViewMap.put(aVar, a2);
                    return a2;
                }
                return createImageLayout(getContext(), aVar.m().n0(), aVar);
            }
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
        return null;
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof RecyclerAdData) {
            RecyclerAdData recyclerAdData = (RecyclerAdData) obj;
            if (recyclerAdData.getData() != null) {
                return A.a(recyclerAdData.getData().getEcpm(), -1.0d);
            }
        }
        return -1.0d;
    }

    public boolean isValid() {
        if (!((com.noah.sdk.business.adn.d) this).mAds.isEmpty() && ((com.noah.sdk.business.adn.d) this).mAds.get(0) != null) {
            return ((RecyclerAdData) ((com.noah.sdk.business.adn.d) this).mAds.get(0)).isAdValid();
        }
        return super/*com.noah.sdk.business.adn.d*/.isValid();
    }

    public void onAdError(AdErrorInfo adErrorInfo) {
        b.d<RecyclerAdData> dVar = this.a;
        if (dVar != null) {
            dVar.d.a(new AdError(adErrorInfo.getCode(), adErrorInfo.getMessage()));
        }
    }

    public void onAdResponse(List<RecyclerAdData> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (RecyclerAdData recyclerAdData : list) {
            g buildProduct = buildProduct(recyclerAdData);
            JSONObject responseContentObj = MeishuAdHelper.getResponseContentObj(recyclerAdData, MeishuAdHelper.NATIVE_ASSET_FIELDS);
            if (responseContentObj != null) {
                buildProduct.b(1021, responseContentObj.toString());
                buildProduct.b(1049, MeishuAdHelper.getAdId(recyclerAdData, responseContentObj));
            }
            com.noah.adn.meishu.b bVar = new com.noah.adn.meishu.b(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((l) this).mNativeAdMap.put(bVar, recyclerAdData);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(bVar);
            if (!buildProduct.c4()) {
                if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                    preDownloadImagesIfEnable(buildProduct.n0());
                }
            } else if (isAutoPlay()) {
                a((com.noah.sdk.business.adn.adapter.a) bVar, recyclerAdData);
            }
            if (buildProduct.x3()) {
                com.noah.sdk.business.download.d dVar = new com.noah.sdk.business.download.d(((com.noah.sdk.business.adn.d) this).mAdTask, bVar, new a(recyclerAdData));
                dVar.e();
                ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(bVar, dVar);
            }
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        RecyclerAdData recyclerAdData = (RecyclerAdData) ((l) this).mNativeAdMap.get(aVar);
        if (recyclerAdData == null) {
            return;
        }
        recyclerAdData.bindAdToView(getContext(), viewGroup, list, new c(aVar));
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        RecyclerAdData recyclerAdData = (RecyclerAdData) ((l) this).mNativeAdMap.get(aVar);
        if (recyclerAdData != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("lossReason", "Low price");
            recyclerAdData.sendLossNotification(hashMap);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        RecyclerAdData recyclerAdData = (RecyclerAdData) ((l) this).mNativeAdMap.get(aVar);
        if (recyclerAdData != null) {
            HashMap hashMap = new HashMap(3);
            hashMap.put("winPrice", Integer.valueOf(i));
            recyclerAdData.sendWinNotification(hashMap);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements u<RecyclerAdData> {
        public d() {
        }

        public void a(RecyclerAdData recyclerAdData, boolean z) {
            if (z) {
                recyclerAdData.destroy();
            }
        }

        public boolean a(RecyclerAdData recyclerAdData) {
            return recyclerAdData.isAdValid();
        }
    }

    public final void g(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) this).mCustomVideoViewMap.get(aVar);
        if (bVar != null) {
            bVar.f();
        }
    }

    public l.t getNativeProductInfo(RecyclerAdData recyclerAdData) {
        return new b(recyclerAdData);
    }

    public void onAdReady(List<RecyclerAdData> list) {
        b.d<RecyclerAdData> dVar = this.a;
        if (dVar != null) {
            dVar.d.onAdLoaded(list);
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(RecyclerAdData recyclerAdData) {
        if (recyclerAdData != null) {
            return MeishuAdHelper.getSdkCreateType(recyclerAdData, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
        }
        return -1;
    }

    public final synchronized com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, RecyclerAdData recyclerAdData) {
        if (!(aVar instanceof f)) {
            return null;
        }
        MsCustomVideo customVideo = recyclerAdData.getCustomVideo();
        if (customVideo == null) {
            return null;
        }
        f fVar = (f) aVar;
        b.e customMediaViewParams = getCustomMediaViewParams(fVar, (recyclerAdData.getImgUrls() == null || recyclerAdData.getImgUrls().length <= 0) ? "" : recyclerAdData.getImgUrls()[0], new Image(recyclerAdData.getVideoCover(), recyclerAdData.getWidth(), recyclerAdData.getHeight()));
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(customMediaViewParams);
        aVar.m().b(1130, 1);
        aVar.m().b(1140, Boolean.valueOf(customMediaViewParams.a()));
        bVar.setVideoEventListener(new e(fVar, bVar, customVideo, aVar));
        return bVar;
    }
}
