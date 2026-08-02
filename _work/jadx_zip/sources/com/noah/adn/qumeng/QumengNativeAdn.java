package com.noah.adn.qumeng;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.noah.api.AdError;
import com.noah.api.AdScene;
import com.noah.baseutil.F;
import com.noah.baseutil.k;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.common.ThreadManager;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.business.download.d;
import com.noah.sdk.player.b;
import com.noah.sdk.player.j;
import com.noah.sdk.service.D;
import com.noah.sdk.util.QumengMediaURL;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IAppDownloadListener;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class QumengNativeAdn extends l<IMultiAdObject> {
    public static final String a = "QumengNativeAdn";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements AdRequestParam.ADLoadListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            if (iMultiAdObject == null) {
                onAdFailed("qumeng result is null");
                return;
            }
            ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAds = Collections.singletonList(iMultiAdObject);
            this.a.d.onAdLoaded(((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAds);
            Log.i(QumengNativeAdn.a, "onADLoaded");
        }

        public void onAdFailed(String str) {
            RunLog.e(QumengNativeAdn.a, "onAdFailed " + str, new Object[0]);
            this.a.d.a(new AdError(str));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements d.a {
        public final /* synthetic */ IMultiAdObject a;

        public b(IMultiAdObject iMultiAdObject) {
            this.a = iMultiAdObject;
        }

        public String a() {
            return this.a.getAppName();
        }

        public String b() {
            return this.a.getAppInformation().permissionProtocolUrl;
        }

        public long c() {
            return 0L;
        }

        public String d() {
            return this.a.getAppInformation().privacyProtocolUrl;
        }

        public String e() {
            return this.a.getAppInformation().functionDescUrl;
        }

        public String f() {
            return this.a.getAppLogoUrl();
        }

        public String g() {
            return this.a.getAppInformation().getDevelopers();
        }

        public String h() {
            return this.a.getAppInformation().appVersion;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements IMultiAdObject.MediaStateListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onVideoCompleted() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoCompleted", new Object[0]);
            QumengNativeAdn.this.onVideoCompletion(this.a);
        }

        public void onVideoPause() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoPause", new Object[0]);
            QumengNativeAdn.this.onVideoPause(this.a);
        }

        public void onVideoReady() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoReady", new Object[0]);
        }

        public void onVideoResume() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoResume", new Object[0]);
            QumengNativeAdn.this.onVideoResume(this.a);
        }

        public void onVideoStart() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoAdStartPlay", new Object[0]);
            QumengNativeAdn.this.onVideoPlay(this.a);
        }

        public void onVideoStop() {
            RunLog.i(QumengNativeAdn.a, "qumeng native onVideoStop", new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements IAppDownloadListener {
        public void onDownloadActive(long j, long j2, String str) {
            RunLog.i(QumengNativeAdn.a, "onDownloadActive", new Object[0]);
        }

        public void onDownloadCompleted(String str) {
            RunLog.i(QumengNativeAdn.a, "onDownloadCompleted", new Object[0]);
        }

        public void onDownloadFailed() {
            RunLog.i(QumengNativeAdn.a, "onDownloadFailed", new Object[0]);
        }

        public void onDownloadPaused(long j, long j2, String str) {
            RunLog.i(QumengNativeAdn.a, "onDownloadPaused", new Object[0]);
        }

        public void onIdle() {
            RunLog.i(QumengNativeAdn.a, "onIdle", new Object[0]);
        }

        public void onInstalled(String str) {
            RunLog.i(QumengNativeAdn.a, "onInstalled", new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements IMultiAdObject.ADEventListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public e(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onADExposed() {
            ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, "onShow"});
            QumengNativeAdn.this.sendShowCallBack(this.a);
        }

        public void onAdClick() {
            ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, "onAdClicked"});
            QumengNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onAdFailed(String str) {
            ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, "onError"});
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class g implements j.c {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a c;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f d;
        public final /* synthetic */ com.noah.sdk.player.b e;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.d.C() != null) {
                    g.this.d.C().onVideoStart();
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.d.C() != null) {
                    g.this.d.C().onVideoPause();
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class c implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;

            public c(long j, long j2) {
                this.a = j;
                this.b = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.d.C() != null) {
                    g.this.d.C().onProgress(this.a, this.b);
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.d.C() != null) {
                    g.this.d.C().onVideoEnd();
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class e implements Runnable {
            public e() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.d.C() != null) {
                    g.this.d.C().onVideoError();
                }
            }
        }

        public g(com.noah.sdk.business.adn.adapter.a aVar, com.noah.sdk.business.adn.adapter.f fVar, com.noah.sdk.player.b bVar) {
            this.c = aVar;
            this.d = fVar;
            this.e = bVar;
        }

        public void a() {
        }

        public void a(int i) {
        }

        public boolean a(int i, int i2) {
            return false;
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, new String[]{"qumeng native ad on video progress update"});
            long currentPosition = this.e.getCurrentPosition();
            long duration = this.e.getDuration();
            ThreadManager.post(2, new c(currentPosition, duration));
            QumengNativeAdn.this.sendAdEventCallBack(this.d, 2, Float.valueOf(duration > 0 ? (((float) currentPosition) * 1.0f) / ((float) duration) : 0.0f));
        }

        public void e() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, new String[]{"qumeng native ad on video start"});
            QumengNativeAdn.this.h(this.c);
            ThreadManager.post(2, new a());
            QumengNativeAdn.this.sendAdEventCallBack(this.d, 1, null);
            D.c(((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdnInfo.U());
        }

        public void onCompletion() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, new String[]{"qumeng native ad on video complete"});
            QumengNativeAdn.this.h(this.c);
            ThreadManager.post(2, new d());
            QumengNativeAdn.this.sendAdEventCallBack(this.d, 4, null);
        }

        public void onPause() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, new String[]{"qumeng native ad on video pause"});
            ThreadManager.post(2, new b());
            QumengNativeAdn.this.sendAdEventCallBack(this.d, 8, null);
        }

        public boolean b(int i, int i2) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) QumengNativeAdn.this).mAdTask.getSlotKey(), QumengNativeAdn.a, new String[]{"qumeng native ad on video error"});
            ThreadManager.post(2, new e());
            QumengNativeAdn.this.sendAdEventCallBack(this.d, 4, null);
            return false;
        }
    }

    public QumengNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        QumengHelper.initIfNeeded(cVar.c(), aVar);
    }

    public final boolean a(int i) {
        return i == 5 || i == 9;
    }

    public final com.noah.sdk.player.b createCustomizeVideoView(com.noah.sdk.business.adn.adapter.a aVar) {
        int i;
        int i2;
        String str = null;
        if (!(aVar instanceof com.noah.sdk.business.adn.adapter.f)) {
            return null;
        }
        com.noah.sdk.business.adn.adapter.f fVar = (com.noah.sdk.business.adn.adapter.f) aVar;
        IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
        if (!(iMultiAdObject instanceof IMultiAdObject)) {
            return null;
        }
        String videoUrl = iMultiAdObject.getVideoUrl();
        if (F.b(videoUrl)) {
            RunLog.i("Noah-Ad", ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey() + " " + ((com.noah.sdk.business.adn.d) this).mAdnInfo.F() + " qumeng customize video url is empty", new Object[0]);
            return null;
        }
        if (iMultiAdObject.getVideoCoverImage() != null) {
            str = iMultiAdObject.getVideoCoverImage();
            i2 = ((Integer) iMultiAdObject.getMediaSize().first).intValue();
            i = ((Integer) iMultiAdObject.getMediaSize().second).intValue();
        } else {
            i = 0;
            i2 = 0;
        }
        boolean z = fVar.f().getRequestInfo().scene == AdScene.INFO_UCV;
        b.e eVar = new b.e();
        eVar.a = ((com.noah.sdk.business.adn.d) this).mContext;
        eVar.b = videoUrl;
        eVar.c = str;
        eVar.d = i2;
        eVar.e = i;
        eVar.g = isAutoPlay();
        eVar.f = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableVideoClickPlayPause;
        eVar.h = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableCustomVideoPlayerPreload;
        eVar.i = z;
        eVar.k = ((l) this).mVideoMute;
        eVar.n = fVar.i0();
        eVar.l = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().hideVideoPlayBtn;
        eVar.m = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().hostContainerWidth;
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(eVar);
        bVar.setVideoEventListener(new g(aVar, fVar, bVar));
        return bVar;
    }

    public u<IMultiAdObject> createEnityRecyle() {
        return new f();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.remove(aVar);
        if (iMultiAdObject != null) {
            iMultiAdObject.destroy();
        }
        super.destroy(aVar);
        ((l) this).mVideoLifeCallback = null;
    }

    public void fetchAd(b.d<IMultiAdObject> dVar) {
        super.fetchAd(dVar);
        IMultiAdRequest createAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (createAdRequest != null) {
            createAdRequest.invokeADV(new AdRequestParam.Builder().adslotID(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).adType(3).adLoadListener(new a(dVar)).build());
        }
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        View videoView;
        try {
            RunLog.d(a, "qumeng native ad get media view", new Object[0]);
            IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
            if (aVar == null || iMultiAdObject == null) {
                return null;
            }
            if (aVar.J() && ((com.noah.sdk.business.adn.d) this).mAdTask.b() != null) {
                View createCustomizeVideoView = createCustomizeVideoView(aVar);
                if (createCustomizeVideoView != null) {
                    ((l) this).mCustomVideoViewMap.put(aVar, createCustomizeVideoView);
                    videoView = createCustomizeVideoView;
                } else {
                    videoView = iMultiAdObject.getVideoView((Context) ((com.noah.sdk.business.adn.d) this).mAdTask.b().get());
                    if (videoView != null && (videoView.getParent() instanceof ViewGroup)) {
                        ((ViewGroup) videoView.getParent()).removeView(videoView);
                    }
                }
                com.noah.sdk.stats.wa.g.b(aVar, createCustomizeVideoView != null);
                return videoView;
            }
            return createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, aVar.m().n0(), aVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof IMultiAdObject) {
            double ecpm = ((IMultiAdObject) obj).getECPM();
            if (Double.isNaN(ecpm)) {
                return -1.0d;
            }
            return ecpm;
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public View getShakeView(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.service.F F2;
        if (aVar.m().P1() <= 0) {
            return null;
        }
        if (com.noah.sdk.util.a.a(((com.noah.sdk.business.adn.d) this).mAdTask, "noah_enable_shake_by_rule") && (F2 = aVar.m().F2()) != null) {
            return createNoahShakeViewFromRuleEngine(aVar, F2);
        }
        return g(aVar);
    }

    public boolean isValid() {
        return QumengHelper.isValid(((com.noah.sdk.business.adn.d) this).mAds);
    }

    public void onAdResponse(List<IMultiAdObject> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (IMultiAdObject iMultiAdObject : list) {
            com.noah.sdk.business.ad.g buildProduct = buildProduct(iMultiAdObject);
            com.noah.adn.qumeng.b bVar = new com.noah.adn.qumeng.b(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((l) this).mNativeAdMap.put(bVar, iMultiAdObject);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(bVar);
            if (!buildProduct.c4() && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
            c(iMultiAdObject);
            QumengMediaURL.getInstance().collectNativeAdn(bVar);
            a(iMultiAdObject, (com.noah.sdk.business.adn.adapter.a) bVar);
            if (buildProduct.x3()) {
                com.noah.sdk.business.download.d dVar = new com.noah.sdk.business.download.d(((com.noah.sdk.business.adn.d) this).mAdTask, bVar, new b(iMultiAdObject));
                dVar.e();
                ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(bVar, dVar);
            }
            com.noah.sdk.business.detective.c.a(((com.noah.sdk.business.adn.d) this).mAdnInfo);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        super.registerViewForInteraction(aVar, viewGroup, list, list2, list3);
        IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
        ArrayList arrayList = new ArrayList();
        if (((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("qumeng_clickable_add_parent", 1) == 1) {
            arrayList.add(viewGroup);
        }
        arrayList.addAll(list);
        if (iMultiAdObject != null) {
            iMultiAdObject.bindEvent(viewGroup, arrayList, new e(aVar));
            c(iMultiAdObject);
            a(iMultiAdObject, aVar);
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i, i2);
        IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
        if (iMultiAdObject != null) {
            iMultiAdObject.lossNotice(i, "101", "other");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i);
        IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
        if (iMultiAdObject != null) {
            iMultiAdObject.winNotice(i);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements u<IMultiAdObject> {
        public f() {
        }

        public void a(IMultiAdObject iMultiAdObject, boolean z) {
            iMultiAdObject.setDownloadListener((IAppDownloadListener) null);
            iMultiAdObject.setOnMediaStateListener((IMultiAdObject.MediaStateListener) null);
            if (z) {
                iMultiAdObject.destroy();
            }
        }

        public boolean a(IMultiAdObject iMultiAdObject) {
            return iMultiAdObject.isValid();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) this).mCustomVideoViewMap.get(aVar);
        if (bVar != null) {
            bVar.f();
        }
    }

    public final View g(com.noah.sdk.business.adn.adapter.a aVar) {
        View tView;
        if (((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(getSlotKey(), "noah_nativeshake_enable_" + ((com.noah.sdk.business.adn.d) this).mAdnInfo.i(), -1) != 1) {
            return null;
        }
        try {
            IMultiAdObject iMultiAdObject = (IMultiAdObject) ((l) this).mNativeAdMap.get(aVar);
            if (iMultiAdObject == null || (tView = iMultiAdObject.getTView(getContext(), 0)) == null) {
                return null;
            }
            aVar.m().b(1098, "shake");
            return tView;
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public static void c(IMultiAdObject iMultiAdObject) {
        iMultiAdObject.setDownloadListener(new d());
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(IMultiAdObject iMultiAdObject) {
        if (iMultiAdObject != null) {
            return QumengHelper.getCreateTypeFromAdn(iMultiAdObject, configUseVideoAdAsImageAd());
        }
        return super/*com.noah.sdk.business.adn.d*/.getCreateTypeFromAdn(iMultiAdObject);
    }

    public final void a(IMultiAdObject iMultiAdObject, com.noah.sdk.business.adn.adapter.a aVar) {
        iMultiAdObject.setOnMediaStateListener(new c(aVar));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.noah.sdk.business.ad.g buildProduct(IMultiAdObject iMultiAdObject) {
        String str;
        com.noah.sdk.business.ad.g buildProduct = super.buildProduct(iMultiAdObject);
        boolean z = true;
        boolean z2 = iMultiAdObject.getInteractionType() == 2;
        buildProduct.b(101, iMultiAdObject.getDesc());
        buildProduct.b(100, iMultiAdObject.getTitle());
        buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), z2));
        buildProduct.b(401, Integer.valueOf(z2 ? 1 : 2));
        JSONObject responseContent = QumengHelper.getResponseContent(iMultiAdObject, QumengHelper.b);
        if (responseContent == null) {
            str = "";
        } else {
            str = QumengHelper.getAdId(responseContent);
            buildProduct.b(1021, responseContent.toString());
        }
        buildProduct.b(1049, str);
        ArrayList arrayList = new ArrayList();
        List imageUrls = iMultiAdObject.getImageUrls();
        if (!k.a(imageUrls)) {
            if (imageUrls.size() > 0 && imageUrls.size() < 3) {
                arrayList.add(new Image((String) imageUrls.get(0), ((Integer) iMultiAdObject.getMediaSize().first).intValue(), ((Integer) iMultiAdObject.getMediaSize().second).intValue()));
            } else {
                Iterator it = iMultiAdObject.getImageUrls().iterator();
                while (it.hasNext()) {
                    arrayList.add(new Image((String) it.next(), ((Integer) iMultiAdObject.getMediaSize().first).intValue(), ((Integer) iMultiAdObject.getMediaSize().second).intValue()));
                }
            }
        }
        buildProduct.b(301, arrayList);
        String appLogoUrl = iMultiAdObject.getAppLogoUrl();
        if (F.c(appLogoUrl) && com.noah.sdk.common.net.util.a.e(appLogoUrl)) {
            buildProduct.b(201, new Image(appLogoUrl, -1, -1));
        }
        if (iMultiAdObject.getMaterialType() != 4 && iMultiAdObject.getMaterialType() != 9) {
            z = false;
        }
        buildProduct.b(526, Boolean.valueOf(z));
        return buildProduct;
    }
}
