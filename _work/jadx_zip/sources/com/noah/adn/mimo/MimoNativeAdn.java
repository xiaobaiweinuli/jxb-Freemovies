package com.noah.adn.mimo;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.NativeAdData;
import com.noah.api.AdError;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import java.util.Collections;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MimoNativeAdn extends l<e> {
    public static final String c = "MimoNativeAdn";
    public e a;
    public com.noah.sdk.player.b b;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements NativeAd.NativeAdLoadListener {
        public final /* synthetic */ b.d a;
        public final /* synthetic */ NativeAd b;

        public b(b.d dVar, NativeAd nativeAd) {
            this.a = dVar;
            this.b = nativeAd;
        }

        public void onAdLoadFailed(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }

        public void onAdLoadSuccess(NativeAdData nativeAdData) {
            this.a.d.onAdLoaded(Collections.singletonList(new e(this.b, nativeAdData)));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements NativeAd.NativeDownloadListener {
        public void onDownloadCancel() {
            RunLog.w(MimoNativeAdn.c, "onDownloadCancel", new Object[0]);
        }

        public void onDownloadFailed(int i) {
            RunLog.e(MimoNativeAdn.c, "onDownloadFailed", new Object[0]);
        }

        public void onDownloadFinished() {
            RunLog.i(MimoNativeAdn.c, "onDownloadFinished", new Object[0]);
        }

        public void onDownloadPaused() {
            RunLog.i(MimoNativeAdn.c, "onDownloadPaused", new Object[0]);
        }

        public void onDownloadProgressUpdated(int i) {
        }

        public void onDownloadStarted() {
            RunLog.i(MimoNativeAdn.c, "onDownloadStarted", new Object[0]);
        }

        public void onInstallFailed(int i) {
            RunLog.i(MimoNativeAdn.c, "onInstallFailed", new Object[0]);
        }

        public void onInstallStart() {
            RunLog.i(MimoNativeAdn.c, "onInstallStart", new Object[0]);
        }

        public void onInstallSuccess() {
            RunLog.i(MimoNativeAdn.c, "onInstallSuccess", new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements NativeAd.NativeAdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public d(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClick() {
            ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.F()});
            MimoNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdClosed() {
        }

        public void onAdShow() {
            com.noah.sdk.player.b bVar;
            ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.F()});
            MimoNativeAdn.this.sendShowCallBack(this.a);
            if (!MimoNativeAdn.this.isAutoPlay() || (bVar = (com.noah.sdk.player.b) ((l) MimoNativeAdn.this).mCustomVideoViewMap.get(this.a)) == null) {
                return;
            }
            bVar.t();
        }

        public void onRenderFail(int i, String str) {
            ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoNativeAdn.this).mAdnInfo.F()});
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class e {
        public NativeAd a;
        public NativeAdData b;

        public e(NativeAd nativeAd, NativeAdData nativeAdData) {
            this.a = nativeAd;
            this.b = nativeAdData;
        }
    }

    public MimoNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        MimoHelper.initIfNeeded();
    }

    public u<e> createEnityRecyle() {
        return new a();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        super.destroy(aVar);
        e eVar = this.a;
        if (eVar != null) {
            eVar.a.destroy();
        }
    }

    public void fetchAd(b.d<e> dVar) {
        super.fetchAd(dVar);
        NativeAd nativeAd = new NativeAd();
        nativeAd.load(((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new b(dVar, nativeAd));
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            RunLog.d(c, "mimo native ad get media view", new Object[0]);
            e eVar = (e) ((l) this).mNativeAdMap.get(aVar);
            NativeAdData nativeAdData = eVar != null ? eVar.b : null;
            if (aVar != null && nativeAdData != null) {
                if (aVar.J()) {
                    View a2 = a(aVar, nativeAdData);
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
        if (obj instanceof e) {
            return MimoHelper.getRealTimePriceFromSDK(((e) obj).b);
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public void onAdResponse(List<e> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        e eVar = list.get(0);
        this.a = eVar;
        g buildProduct = buildProduct(eVar);
        f fVar = new f(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
        ((l) this).mNativeAdMap.put(fVar, eVar);
        ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(fVar);
        if (!buildProduct.c4()) {
            if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
        } else if (isAutoPlay()) {
            a((com.noah.sdk.business.adn.adapter.a) fVar, this.a.b);
        }
        b(eVar);
        if (buildProduct.x3()) {
            com.noah.sdk.business.download.a createApkInfoFetcher = MimoHelper.createApkInfoFetcher(((com.noah.sdk.business.adn.d) this).mAdTask, fVar, eVar.b);
            createApkInfoFetcher.e();
            ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(fVar, createApkInfoFetcher);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        super.registerViewForInteraction(aVar, viewGroup, list, list2, list3);
        e eVar = (e) ((l) this).mNativeAdMap.get(aVar);
        NativeAd nativeAd = eVar != null ? eVar.a : null;
        if (nativeAd != null) {
            nativeAd.registerAdView(viewGroup, new d(aVar));
            b(eVar);
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        e eVar = this.a;
        if (eVar != null) {
            eVar.a.loss("");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        e eVar = this.a;
        if (eVar != null) {
            long j = i;
            eVar.a.win(j);
            this.a.a.setPrice(j);
        }
    }

    public d.n getAdnResponseInfo(e eVar) {
        return MimoHelper.getAdnResponseInfo(eVar.a);
    }

    public l.t getNativeProductInfo(e eVar) {
        return MimoHelper.getNativeProductInfo(eVar.b);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements u<e> {
        public a() {
        }

        public boolean a(e eVar) {
            return true;
        }

        public void a(e eVar, boolean z) {
            eVar.a.setDownLoadListener((NativeAd.NativeDownloadListener) null);
            if (z) {
                eVar.a.destroy();
            }
        }
    }

    public static void b(e eVar) {
        eVar.a.setDownLoadListener(new c());
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(e eVar) {
        if (eVar != null) {
            return MimoHelper.getCreateTypeFromAdn(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), eVar.b);
        }
        return super/*com.noah.sdk.business.adn.d*/.getCreateTypeFromAdn(eVar);
    }

    private synchronized com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, NativeAdData nativeAdData) {
        com.noah.sdk.player.b bVar = this.b;
        if (bVar != null) {
            return bVar;
        }
        if (!(aVar instanceof f)) {
            return null;
        }
        f fVar = (f) aVar;
        com.noah.sdk.player.b createCustomVideoView = MimoHelper.createCustomVideoView(aVar, nativeAdData, getCustomMediaViewParams(fVar, nativeAdData.getVideoUrl(), new Image(nativeAdData.getImageList().size() > 0 ? (String) nativeAdData.getImageList().get(0) : "", nativeAdData.getAssetWidth(), nativeAdData.getAssetHeight())));
        createCustomVideoView.setVideoEventListener(new l.s(this, fVar, createCustomVideoView));
        this.b = createCustomVideoView;
        return createCustomVideoView;
    }
}
