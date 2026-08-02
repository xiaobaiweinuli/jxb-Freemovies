package com.noah.adn.kuaishou;

import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.model.NativeAdExtraData;
import com.noah.api.AdError;
import com.noah.api.CustomizeVideo;
import com.noah.api.IDownloadConfirmCallBack;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.common.LiveInfo;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.player.b;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class KuaiShouNativeAdn extends l<KsNativeAd> {
    public static final String d = "KuaiShouNativeAdn";
    public IDownloadConfirmListener a;
    public int b;
    public final Map<com.noah.sdk.business.adn.adapter.a, View> c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements KsLoadManager.NativeAdListener {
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

        public void onNativeAdLoad(List<KsNativeAd> list) {
            try {
                this.a.d.onAdLoaded(list);
                KuaiShouAdHelper.c();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements KsNativeAd.VideoPlayListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f a;

        public b(com.noah.sdk.business.adn.adapter.f fVar) {
            this.a = fVar;
        }

        public void onVideoPlayComplete() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.getSlotKey(), KuaiShouNativeAdn.d, new String[]{"onVideoCompleted"});
            KuaiShouNativeAdn.this.onVideoCompletion(this.a);
        }

        public void onVideoPlayError(int i, int i2) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.getSlotKey(), KuaiShouNativeAdn.d, new String[]{"onVideoError"});
            KuaiShouNativeAdn.this.onVideoError(this.a, i, i2);
        }

        public void onVideoPlayPause() {
            KuaiShouNativeAdn.this.onVideoPause(this.a);
        }

        public void onVideoPlayReady() {
            KuaiShouNativeAdn.this.sendAdEventCallBack(this.a, 45, null);
        }

        public void onVideoPlayResume() {
            KuaiShouNativeAdn.this.onVideoResume(this.a);
        }

        public void onVideoPlayStart() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.getSlotKey(), KuaiShouNativeAdn.d, new String[]{"onVideoStart"});
            KuaiShouNativeAdn.this.onVideoPlay(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements KsNativeAd.AdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements IDownloadConfirmCallBack {
            public final /* synthetic */ DialogInterface.OnClickListener a;

            public a(DialogInterface.OnClickListener onClickListener) {
                this.a = onClickListener;
            }

            public int getTarget() {
                return c.this.a.hashCode();
            }

            public boolean isClickCta() {
                com.noah.sdk.business.adn.adapter.f fVar = c.this.a;
                return fVar != null && fVar.m0();
            }

            public boolean needMobileNetworkDownloadConfirm() {
                return false;
            }

            public void onCancel() {
                this.a.onClick(null, -2);
            }

            public void onConfirm() {
                this.a.onClick(null, -1);
            }
        }

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public boolean handleDownloadDialog(DialogInterface.OnClickListener onClickListener) {
            Activity activity = KuaiShouNativeAdn.this.getActivity();
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            if (kuaiShouNativeAdn.a == null || activity == null) {
                return false;
            }
            int apkDownloadStatus = kuaiShouNativeAdn.getApkDownloadStatus(this.a);
            if (apkDownloadStatus != 3 && apkDownloadStatus != 4) {
                KuaiShouNativeAdn.this.a.onDownloadConfirm(activity, new a(onClickListener));
                return true;
            }
            onClickListener.onClick(null, -1);
            KuaiShouNativeAdn kuaiShouNativeAdn2 = KuaiShouNativeAdn.this;
            com.noah.sdk.business.adn.adapter.a aVar = this.a;
            kuaiShouNativeAdn2.sendDownloadStatusChangedCallback(aVar, kuaiShouNativeAdn2.getApkDownloadStatus(aVar));
            return true;
        }

        public void onAdClicked(View view, KsNativeAd ksNativeAd) {
            ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.getSlotKey(), KuaiShouNativeAdn.d, new String[]{"onAdClicked"});
            KuaiShouNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdShow(KsNativeAd ksNativeAd) {
            ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) KuaiShouNativeAdn.this).mAdTask.getSlotKey(), KuaiShouNativeAdn.d, new String[]{"onAdExposure"});
            KuaiShouNativeAdn.this.sendShowCallBack(this.a);
            com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) KuaiShouNativeAdn.this).mCustomVideoViewMap.get(this.a);
            if (bVar == null || !KuaiShouNativeAdn.this.isAutoPlay()) {
                return;
            }
            bVar.t();
        }

        public void onDownloadTipsDialogDismiss() {
        }

        public void onDownloadTipsDialogShow() {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d extends l<KsNativeAd>.s {
        public final /* synthetic */ com.noah.adn.kuaishou.d f;
        public final /* synthetic */ com.noah.sdk.player.b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(com.noah.sdk.business.adn.adapter.f fVar, com.noah.sdk.player.b bVar, com.noah.adn.kuaishou.d dVar, com.noah.sdk.player.b bVar2) {
            super(KuaiShouNativeAdn.this, fVar, bVar);
            this.f = dVar;
            this.g = bVar2;
        }

        public void e() {
            super.e();
            com.noah.adn.kuaishou.d dVar = this.f;
            if (dVar != null) {
                dVar.reportVideoStart(KuaiShouNativeAdn.this.isAutoPlay(), this.g.getCurrentPosition());
            }
        }

        public void onCompletion() {
            super.onCompletion();
            com.noah.adn.kuaishou.d dVar = this.f;
            if (dVar != null) {
                dVar.reportVideoCompleted(this.g.getDuration());
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements KsAppDownloadListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f a;

        public f(com.noah.sdk.business.adn.adapter.f fVar) {
            this.a = fVar;
        }

        public void onDownloadFailed() {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            kuaiShouNativeAdn.b = 1;
            com.noah.sdk.business.adn.adapter.f fVar = this.a;
            kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
        }

        public void onDownloadFinished() {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            kuaiShouNativeAdn.b = 3;
            com.noah.sdk.business.adn.adapter.f fVar = this.a;
            kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
        }

        public void onDownloadStarted() {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            if (kuaiShouNativeAdn.b != 2) {
                kuaiShouNativeAdn.b = 2;
                com.noah.sdk.business.adn.adapter.f fVar = this.a;
                kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
            }
        }

        public void onIdle() {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            kuaiShouNativeAdn.b = 1;
            com.noah.sdk.business.adn.adapter.f fVar = this.a;
            kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
        }

        public void onInstalled() {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            kuaiShouNativeAdn.b = 4;
            com.noah.sdk.business.adn.adapter.f fVar = this.a;
            kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
        }

        public void onProgressUpdate(int i) {
            KuaiShouNativeAdn kuaiShouNativeAdn = KuaiShouNativeAdn.this;
            if (kuaiShouNativeAdn.b == 1) {
                kuaiShouNativeAdn.b = 2;
                com.noah.sdk.business.adn.adapter.f fVar = this.a;
                kuaiShouNativeAdn.sendDownloadStatusChangedCallback(fVar, kuaiShouNativeAdn.getApkDownloadStatus(fVar));
            }
        }
    }

    public KuaiShouNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.b = 1;
        this.c = new HashMap();
        KuaiShouAdHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCache());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public u<KsNativeAd> createEnityRecyle() {
        return new e();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        this.c.remove(aVar);
        super.destroy(aVar);
    }

    public void destroyMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        this.c.remove(aVar);
        super.destroyMediaView(aVar, view);
    }

    public void fetchAd(b.d<KsNativeAd> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        long a2 = F.a(((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), -1L);
        if (a2 <= 0) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(84, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            dVar.d.a(new AdError("placmentId error."));
            return;
        }
        if (com.noah.sdk.business.engine.a.n()) {
            KuaiShouAdHelper.b(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        }
        NativeAdExtraData nativeAdExtraData = new NativeAdExtraData();
        nativeAdExtraData.setEnableShake(((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), new StringBuilder("noah_nativeshake_enable_").append(((com.noah.sdk.business.adn.d) this).mAdnInfo.i()).toString(), -1) == 1);
        nativeAdExtraData.setShowLiveStatus(((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "ks_show_live_status", 0));
        nativeAdExtraData.setShowLiveStyle(((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "ks_show_live_style", 0));
        KsAdSDK.getLoadManager().loadNativeAd(new KsScene.Builder(a2).setNativeAdExtraData(nativeAdExtraData).build(), new a(dVar));
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        return null;
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(getContext());
    }

    public int getApkDownloadStatus(com.noah.sdk.business.adn.adapter.a aVar) {
        return this.b;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b a2;
        if (aVar != null) {
            try {
                KsNativeAd ksNativeAd = (KsNativeAd) getAd(aVar);
                if (ksNativeAd != null) {
                    if (aVar.m().c4()) {
                        if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableCustomVideoPlayer && (a2 = a(aVar, ksNativeAd)) != null) {
                            return a2;
                        }
                        KsAdVideoPlayConfig.Builder builder = new KsAdVideoPlayConfig.Builder();
                        builder.videoSoundEnable(false);
                        int autoPlayType = getAutoPlayType();
                        int i = 3;
                        if (autoPlayType == 3) {
                            i = 1;
                        } else if (autoPlayType != 4) {
                            i = 2;
                        }
                        builder.videoAutoPlayType(i);
                        View videoView = ksNativeAd.getVideoView(getContext(), builder.build());
                        if (videoView == null) {
                            return null;
                        }
                        this.c.put(aVar, videoView);
                        if (videoView.getParent() instanceof ViewGroup) {
                            ((ViewGroup) videoView.getParent()).removeView(videoView);
                        }
                        return new com.noah.adn.kuaishou.e(getContext(), videoView, ksNativeAd.getVideoCoverImage(), getCreateTypeFromAdn(ksNativeAd));
                    }
                    return createImageLayout(getContext(), aVar.m().n0(), aVar);
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
        return null;
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof KsNativeAd)) {
            return -1.0d;
        }
        double ecpm = ((KsNativeAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdResponse(List<KsNativeAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (KsNativeAd ksNativeAd : list) {
            g buildProduct = buildProduct(ksNativeAd);
            com.noah.adn.kuaishou.c cVar = new com.noah.adn.kuaishou.c(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(cVar);
            ((l) this).mNativeAdMap.put(cVar, ksNativeAd);
            if (KuaiShouAdHelper.a(ksNativeAd)) {
                a(ksNativeAd, cVar);
            } else if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
            if (((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
                com.noah.adn.kuaishou.b bVar = new com.noah.adn.kuaishou.b(((com.noah.sdk.business.adn.d) this).mAdTask, ksNativeAd, cVar);
                ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher = bVar;
                bVar.e();
            }
        }
    }

    public void onResume() {
        KuaiShouAdHelper.b();
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        KsNativeAd ksNativeAd;
        if (aVar == null || (ksNativeAd = (KsNativeAd) getAd(aVar)) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator<View> it = list.iterator();
        while (it.hasNext()) {
            hashMap.put(it.next(), 4);
        }
        View view = this.c.get(aVar);
        if (view != null) {
            hashMap.put(view, 4);
        }
        ksNativeAd.setBidEcpm((int) getPostBackPrice(ksNativeAd));
        ksNativeAd.registerViewForInteraction(getActivity(), viewGroup, hashMap, new c(aVar));
        if (aVar instanceof com.noah.sdk.business.adn.adapter.f) {
            com.noah.sdk.business.adn.adapter.f fVar = (com.noah.sdk.business.adn.adapter.f) aVar;
            a(fVar);
            if (KuaiShouAdHelper.a(ksNativeAd)) {
                a(ksNativeAd, fVar);
            }
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        if (aVar == null || !needDownloadConfirm() || ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null || ((KsNativeAd) getAd(aVar)) == null) {
            return;
        }
        this.a = iDownloadConfirmListener;
    }

    public void setNativeAdToChoiceView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void setNativeAdToMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements u<KsNativeAd> {
        public e() {
        }

        public boolean a(KsNativeAd ksNativeAd) {
            return true;
        }

        public void a(KsNativeAd ksNativeAd, boolean z) {
            ksNativeAd.setDownloadListener((KsAppDownloadListener) null);
            ksNativeAd.setVideoPlayListener((KsNativeAd.VideoPlayListener) null);
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(KsNativeAd ksNativeAd) {
        if (ksNativeAd != null) {
            return KuaiShouAdHelper.a(ksNativeAd, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
        }
        return -1;
    }

    public final void a(KsNativeAd ksNativeAd, com.noah.sdk.business.adn.adapter.f fVar) {
        ksNativeAd.setVideoPlayListener(new b(fVar));
    }

    public final com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, KsNativeAd ksNativeAd) {
        if (ksNativeAd.getMaterialType() == 8) {
            return null;
        }
        Image l0 = aVar.m().l0();
        if (TextUtils.isEmpty(ksNativeAd.getVideoUrl()) || l0 == null || !(aVar instanceof com.noah.sdk.business.adn.adapter.f)) {
            return null;
        }
        com.noah.sdk.business.adn.adapter.f fVar = (com.noah.sdk.business.adn.adapter.f) aVar;
        b.e customMediaViewParams = getCustomMediaViewParams(fVar, ksNativeAd.getVideoUrl(), l0);
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(customMediaViewParams);
        aVar.m().b(1130, 1);
        aVar.m().b(1140, Boolean.valueOf(customMediaViewParams.a()));
        CustomizeVideo s0 = fVar.m().s0();
        bVar.setVideoEventListener(new d(fVar, bVar, s0 instanceof com.noah.adn.kuaishou.d ? (com.noah.adn.kuaishou.d) s0 : null, bVar));
        ((l) this).mCustomVideoViewMap.put(aVar, bVar);
        return bVar;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public g buildProduct(KsNativeAd ksNativeAd) {
        String str;
        g buildProduct = super.buildProduct(ksNativeAd);
        JSONObject a2 = KuaiShouAdHelper.a(ksNativeAd, KuaiShouAdHelper.f);
        if (a2 == null) {
            str = "";
        } else {
            str = KuaiShouAdHelper.a(a2);
            buildProduct.b(1021, a2.toString());
        }
        buildProduct.b(1049, str);
        buildProduct.b(101, ksNativeAd.getAdDescription());
        boolean z = false;
        boolean z2 = 1 == ksNativeAd.getInteractionType();
        if (useAndCtaText(ksNativeAd.getActionDescription())) {
            buildProduct.b(1024, ksNativeAd.getActionDescription());
        }
        buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), z2));
        buildProduct.b(1116, G.h("noah_sdk_kuaishou_ad_logo"));
        buildProduct.b(401, Integer.valueOf(z2 ? 1 : 2));
        String appName = ksNativeAd.getAppName();
        if (F.b(appName)) {
            appName = "该广告费用于赞助正版内容";
        }
        buildProduct.b(100, appName);
        buildProduct.b(527, ksNativeAd.getAdSource());
        String appIconUrl = ksNativeAd.getAppIconUrl();
        if (F.c(appIconUrl)) {
            buildProduct.b(201, new Image(appIconUrl, -1, -1));
        }
        String videoUrl = ksNativeAd.getVideoUrl();
        if (F.c(videoUrl) && openExternalVideoPlayerConfig()) {
            buildProduct.b(1096, new com.noah.adn.kuaishou.d(ksNativeAd));
        }
        buildProduct.b(1117, videoUrl);
        int p0 = buildProduct.p0();
        ArrayList arrayList = new ArrayList();
        if (KuaiShouAdHelper.a(ksNativeAd)) {
            KsImage videoCoverImage = ksNativeAd.getVideoCoverImage();
            if (videoCoverImage != null) {
                if (p0 == 5) {
                    arrayList.add(new Image(videoCoverImage.getImageUrl(), videoCoverImage.getWidth(), videoCoverImage.getHeight(), 0.5625d));
                } else {
                    arrayList.add(new Image(videoCoverImage.getImageUrl(), videoCoverImage.getWidth(), videoCoverImage.getHeight(), 1.7777777777777777d));
                }
            }
        } else if (ksNativeAd.getImageList() != null && ksNativeAd.getImageList().size() > 0) {
            if (ksNativeAd.getImageList().size() > 1) {
                for (KsImage ksImage : ksNativeAd.getImageList()) {
                    if (ksImage != null && !F.b(ksImage.getImageUrl())) {
                        arrayList.add(new Image(ksImage.getImageUrl(), 38, 25, 1.5d));
                        if (useMultiImageAsSingle()) {
                            break;
                        }
                    }
                }
            } else {
                KsImage ksImage2 = (KsImage) ksNativeAd.getImageList().get(0);
                if (!F.b(ksImage2.getImageUrl())) {
                    if (p0 == 9) {
                        arrayList.add(new Image(ksImage2.getImageUrl(), 9, 16, 0.5625d));
                    } else {
                        arrayList.add(new Image(ksImage2.getImageUrl(), ksImage2.getWidth(), ksImage2.getHeight(), 1.7777777777777777d));
                    }
                }
            }
        }
        buildProduct.b(301, arrayList);
        if (!configUseVideoAdAsImageAd() && KuaiShouAdHelper.a(ksNativeAd)) {
            z = true;
        }
        buildProduct.b(526, Boolean.valueOf(z));
        if (p0 == 14) {
            LiveInfo liveInfo = new LiveInfo();
            liveInfo.setAvatarUrl(ksNativeAd.getAppIconUrl());
            liveInfo.setAuthorNickName(ksNativeAd.getProductName());
            liveInfo.setWatchCount(-1);
            liveInfo.setFollowerCount(-1);
            buildProduct.b(1057, liveInfo);
        }
        return buildProduct;
    }

    public final void a(com.noah.sdk.business.adn.adapter.f fVar) {
        KsNativeAd ksNativeAd = fVar != null ? (KsNativeAd) getAd(fVar) : null;
        if (ksNativeAd != null) {
            ksNativeAd.setDownloadListener(new f(fVar));
        }
    }
}
