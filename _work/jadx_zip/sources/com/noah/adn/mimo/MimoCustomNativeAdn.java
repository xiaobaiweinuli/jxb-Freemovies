package com.noah.adn.mimo;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.miui.zeus.mimo.sdk.NativeAd;
import com.miui.zeus.mimo.sdk.NativeAdData;
import com.miui.zeus.mimo.sdk.NativeCustomAd;
import com.miui.zeus.mimo.sdk.ad.nativead.NativeAdViewBinder;
import com.miui.zeus.mimo.sdk.ad.nativead.view.NativeAdView;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.util.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MimoCustomNativeAdn extends l<e> {
    public static final String d = "MimoCustomNativeAdn";
    public e a;
    public com.noah.sdk.player.b b;
    public int c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements NativeAd.NativeAdLoadListener {
        public final /* synthetic */ b.d a;
        public final /* synthetic */ NativeCustomAd b;

        public a(b.d dVar, NativeCustomAd nativeCustomAd) {
            this.a = dVar;
            this.b = nativeCustomAd;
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
    public class b implements NativeAd.NativeDownloadListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public b(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onDownloadCancel() {
            onDownloadFailed(-1);
        }

        public void onDownloadFailed(int i) {
            MimoCustomNativeAdn mimoCustomNativeAdn = MimoCustomNativeAdn.this;
            mimoCustomNativeAdn.c = 1;
            mimoCustomNativeAdn.sendAdEventCallBack(this.a, 6, null);
            MimoCustomNativeAdn.this.sendDownloadStatusChangedCallback(this.a, 1);
        }

        public void onDownloadFinished() {
            MimoCustomNativeAdn mimoCustomNativeAdn = MimoCustomNativeAdn.this;
            mimoCustomNativeAdn.c = 3;
            mimoCustomNativeAdn.sendAdEventCallBack(this.a, 7, null);
            MimoCustomNativeAdn.this.sendDownloadStatusChangedCallback(this.a, 3);
        }

        public void onDownloadPaused() {
            MimoCustomNativeAdn mimoCustomNativeAdn = MimoCustomNativeAdn.this;
            mimoCustomNativeAdn.c = 5;
            mimoCustomNativeAdn.sendDownloadStatusChangedCallback(this.a, 5);
        }

        public void onDownloadProgressUpdated(int i) {
        }

        public void onDownloadStarted() {
            MimoCustomNativeAdn mimoCustomNativeAdn = MimoCustomNativeAdn.this;
            mimoCustomNativeAdn.c = 2;
            mimoCustomNativeAdn.sendAdEventCallBack(this.a, 5, null);
            MimoCustomNativeAdn.this.sendDownloadStatusChangedCallback(this.a, 2);
        }

        public void onInstallFailed(int i) {
            RunLog.i(MimoCustomNativeAdn.d, "on install failed", new Object[0]);
        }

        public void onInstallStart() {
            RunLog.i(MimoCustomNativeAdn.d, "on install start", new Object[0]);
        }

        public void onInstallSuccess() {
            RunLog.i(MimoCustomNativeAdn.d, "on install success", new Object[0]);
            MimoCustomNativeAdn mimoCustomNativeAdn = MimoCustomNativeAdn.this;
            mimoCustomNativeAdn.c = 4;
            mimoCustomNativeAdn.sendDownloadStatusChangedCallback(this.a, 4);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements NativeCustomAd.NativeCustomAdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClick() {
            ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.F()});
            MimoCustomNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdClosed() {
            RunLog.i(MimoCustomNativeAdn.d, "mimo ad closed", new Object[0]);
        }

        public void onAdShow() {
            ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.F()});
            MimoCustomNativeAdn.this.sendShowCallBack(this.a);
        }

        public void onRenderFail(int i, String str) {
            RunLog.i(MimoCustomNativeAdn.d, "render fail: " + i + " " + str, new Object[0]);
            ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) MimoCustomNativeAdn.this).mAdnInfo.F()});
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class e {
        public NativeCustomAd a;
        public NativeAdData b;

        public e(NativeCustomAd nativeCustomAd, NativeAdData nativeAdData) {
            this.a = nativeCustomAd;
            this.b = nativeAdData;
        }
    }

    public MimoCustomNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.c = 1;
        MimoHelper.initIfNeeded();
    }

    public u<e> createEnityRecyle() {
        return new d();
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
        NativeCustomAd nativeCustomAd = new NativeCustomAd();
        nativeCustomAd.load(((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar, nativeCustomAd));
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        return new NativeAdView(getContext());
    }

    public int getApkDownloadStatus(com.noah.sdk.business.adn.adapter.a aVar) {
        return this.c;
    }

    public View getCtaView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new com.noah.adn.mimo.c(getContext());
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            RunLog.d(d, "mimo native ad get media view", new Object[0]);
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
                return createImageLayout(getContext(), g(aVar), aVar);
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
        com.noah.adn.mimo.d dVar = new com.noah.adn.mimo.d(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
        ((l) this).mNativeAdMap.put(dVar, eVar);
        ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(dVar);
        if (isAutoPlay()) {
            a((com.noah.sdk.business.adn.adapter.a) dVar, this.a.b);
        }
        if (buildProduct.x3()) {
            a((com.noah.sdk.business.adn.adapter.a) dVar, eVar);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        super.registerViewForInteraction(aVar, viewGroup, list, list2, list3);
        e eVar = (e) ((l) this).mNativeAdMap.get(aVar);
        if (eVar == null || !(viewGroup instanceof NativeAdView)) {
            return;
        }
        NativeAdViewBinder.Builder builder = new NativeAdViewBinder.Builder();
        List<Image> g = g(aVar);
        if (F.b(eVar.b.getVideoUrl())) {
            if (g != null && !g.isEmpty()) {
                if (g.size() > 1) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Image> it = g.iterator();
                    while (it.hasNext()) {
                        View findTagView = MimoHelper.findTagView(viewGroup, it.next().getTag());
                        if (findTagView instanceof ImageView) {
                            arrayList.add((ImageView) findTagView);
                        }
                    }
                    builder.setImageViews(arrayList);
                } else {
                    View findTagView2 = MimoHelper.findTagView(viewGroup, g.get(0).getTag());
                    if (findTagView2 instanceof ImageView) {
                        builder.setImageView((ImageView) findTagView2);
                    }
                }
            }
        } else {
            com.noah.sdk.player.b bVar = this.b;
            if (bVar != null) {
                builder.setVideoView(bVar);
            }
        }
        View a2 = h.a(viewGroup, 600);
        if (a2 instanceof com.noah.adn.mimo.c) {
            builder.setDirectDownloadView(((com.noah.adn.mimo.c) a2).getCta());
        }
        this.a.a.registerAdView((NativeAdView) viewGroup, builder.build(), new c(aVar));
        if (aVar.m().x3()) {
            a(aVar, eVar);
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
            eVar.a.win(i);
        }
    }

    public final List<Image> g(com.noah.sdk.business.adn.adapter.a aVar) {
        List<Image> n0 = aVar.m().n0();
        if (n0 == null || n0.isEmpty()) {
            return n0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < n0.size(); i++) {
            Image image = new Image("", n0.get(i).getWidth(), n0.get(i).getHeight());
            image.setTag("noah_mimo_tag_" + i);
            arrayList.add(image);
        }
        return arrayList;
    }

    public d.n getAdnResponseInfo(e eVar) {
        return MimoHelper.getAdnResponseInfo(eVar.a);
    }

    public l.t getNativeProductInfo(e eVar) {
        return MimoHelper.getNativeProductInfo(eVar.b);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements u<e> {
        public d() {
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

    public final void a(com.noah.sdk.business.adn.adapter.a aVar, e eVar) {
        this.a.a.setDownLoadListener(new b(aVar));
        com.noah.sdk.business.download.a createApkInfoFetcher = MimoHelper.createApkInfoFetcher(((com.noah.sdk.business.adn.d) this).mAdTask, aVar, eVar.b);
        createApkInfoFetcher.e();
        ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(aVar, createApkInfoFetcher);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(e eVar) {
        if (eVar != null) {
            return MimoHelper.getCreateTypeFromAdn(((com.noah.sdk.business.adn.d) this).mAdnInfo.U(), eVar.b);
        }
        return super/*com.noah.sdk.business.adn.d*/.getCreateTypeFromAdn(eVar);
    }

    public final synchronized com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, NativeAdData nativeAdData) {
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
