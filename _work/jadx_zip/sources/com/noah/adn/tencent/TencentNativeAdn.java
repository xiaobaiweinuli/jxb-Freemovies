package com.noah.adn.tencent;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.noah.adn.tencent.b;
import com.noah.api.IDownloadConfirmCallBack;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.common.ThreadManager;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.util.G;
import com.qq.e.ads.nativ.CustomizeVideo;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.listeners.ADRewardListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentNativeAdn extends com.noah.sdk.business.adn.l<NativeUnifiedADData> implements ADRewardListener {
    public static final String j = "TencentNativeAdn";
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public static final int p = 5;
    public MediaView a;
    public final Handler b;
    public final b.C0014b c;
    public View d;
    public int e;
    public Runnable f;
    public boolean g;
    public final Runnable h;
    public Runnable i;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements DownloadConfirmListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a c;
        public final /* synthetic */ IDownloadConfirmListener d;
        public final /* synthetic */ NativeUnifiedADData e;

        public a(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener, NativeUnifiedADData nativeUnifiedADData) {
            this.c = aVar;
            this.d = iDownloadConfirmListener;
            this.e = nativeUnifiedADData;
        }

        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"gdt click: onDownloadConfirm 1"});
            if (downloadConfirmCallBack == null) {
                return;
            }
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"gdt click: onDownloadConfirm 2"});
            int apkDownloadStatus = TencentNativeAdn.this.getApkDownloadStatus(this.c);
            if (apkDownloadStatus == 3 || apkDownloadStatus == 4) {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"gdt click: callBack.onConfirm"});
                TencentNativeAdn.this.a(this.c, activity, this.d, downloadConfirmCallBack);
                TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
                com.noah.sdk.business.adn.adapter.a aVar = this.c;
                tencentNativeAdn.sendDownloadStatusChangedCallback(aVar, tencentNativeAdn.getApkDownloadStatus(aVar));
                return;
            }
            if (apkDownloadStatus != 2) {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"gdt click: onDownloadConfirm 3"});
                TencentNativeAdn.this.a(this.c, activity, this.d, downloadConfirmCallBack);
                return;
            }
            this.e.pauseAppDownload();
            TencentNativeAdn tencentNativeAdn2 = TencentNativeAdn.this;
            com.noah.sdk.business.adn.adapter.a aVar2 = this.c;
            tencentNativeAdn2.sendDownloadStatusChangedCallback(aVar2, tencentNativeAdn2.getApkDownloadStatus(aVar2));
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"gdt click: mNativeData.pauseAppDownload"});
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements IDownloadConfirmCallBack {
        public final /* synthetic */ DownloadConfirmCallBack a;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a b;

        public b(DownloadConfirmCallBack downloadConfirmCallBack, com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = downloadConfirmCallBack;
            this.b = aVar;
        }

        public int getTarget() {
            return this.b.hashCode();
        }

        public boolean isClickCta() {
            com.noah.sdk.business.adn.adapter.f fVar = this.b;
            return fVar != null && fVar.m0();
        }

        public boolean needMobileNetworkDownloadConfirm() {
            return true;
        }

        public void onCancel() {
            this.a.onCancel();
        }

        public void onConfirm() {
            this.a.onConfirm();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements NativeADEventListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onADClicked() {
            RunLog.i(TencentNativeAdn.j, "onADClicked", new Object[0]);
            ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdnInfo.F()});
            TencentNativeAdn.this.sendClickCallBack(this.a);
            com.noah.adn.tencent.f fVar = this.a;
            if (fVar instanceof com.noah.adn.tencent.f) {
                fVar.r0();
            }
        }

        public void onADError(AdError adError) {
        }

        public void onADExposed() {
            RunLog.i(TencentNativeAdn.j, "onADExposed", new Object[0]);
            ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdnInfo.F()});
            TencentNativeAdn.this.sendShowCallBack(this.a);
        }

        public void onADStatusChanged() {
            RunLog.i(TencentNativeAdn.j, "onADStatusChanged", new Object[0]);
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            com.noah.sdk.business.adn.adapter.a aVar = this.a;
            tencentNativeAdn.sendDownloadStatusChangedCallback(aVar, tencentNativeAdn.getApkDownloadStatus(aVar));
            com.noah.adn.tencent.f fVar = this.a;
            if (fVar instanceof com.noah.adn.tencent.f) {
                fVar.s0();
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements b.a<List<NativeUnifiedADData>> {
        public final /* synthetic */ b.d a;

        public d(b.d dVar) {
            this.a = dVar;
        }

        @Override // com.noah.adn.tencent.b.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(List<NativeUnifiedADData> list) {
            this.a.d.onAdLoaded(list);
        }

        @Override // com.noah.adn.tencent.b.a
        public void onError(int i, String str) {
            this.a.d.a(new com.noah.api.AdError(i, str));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd == null || ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mVideoLifeCallback == null) {
                return;
            }
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            if (tencentNativeAdn.e == 1) {
                ThreadManager.execute(tencentNativeAdn.i);
            }
            TencentNativeAdn tencentNativeAdn2 = TencentNativeAdn.this;
            tencentNativeAdn2.b.postDelayed(tencentNativeAdn2.h, 500L);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements Runnable {

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mVideoLifeCallback == null || ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd == null) {
                    return;
                }
                ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mVideoLifeCallback.onProgress(this.a, ((NativeUnifiedADData) ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd).getVideoDuration());
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd != null) {
                TencentNativeAdn.this.b.post(new a(((NativeUnifiedADData) ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd).getVideoCurrentPosition()));
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class g implements NativeADMediaListener {
        public final /* synthetic */ NativeUnifiedADData a;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a b;

        public g(NativeUnifiedADData nativeUnifiedADData, com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = nativeUnifiedADData;
            this.b = aVar;
        }

        public void onVideoClicked() {
        }

        public void onVideoCompleted() {
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            tencentNativeAdn.e = 5;
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) tencentNativeAdn).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"native onVideoCompleted"});
            TencentNativeAdn.this.onVideoCompletion(this.b);
            TencentNativeAdn.this.b(false);
            Log.d(TencentNativeAdn.j, "onVideoCompleted : timer.cancel()");
        }

        public void onVideoError(AdError adError) {
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            tencentNativeAdn.e = 3;
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) tencentNativeAdn).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"native onVideoError"});
            TencentNativeAdn.this.onVideoError(this.b, 0, 0);
            TencentNativeAdn.this.b(false);
            Log.d(TencentNativeAdn.j, "onVideoError : timer.cancel()");
        }

        public void onVideoInit() {
            this.a.setVideoMute(((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mVideoMute);
        }

        public void onVideoLoaded(int i) {
        }

        public void onVideoLoading() {
        }

        public void onVideoPause() {
            TencentNativeAdn.this.e = 2;
            Log.d(TencentNativeAdn.j, "bindMediaView : onVideoPause");
            TencentNativeAdn.this.onVideoPause(this.b);
            TencentNativeAdn.this.b(false);
        }

        public void onVideoReady() {
        }

        public void onVideoResume() {
            TencentNativeAdn.this.e = 1;
            Log.d(TencentNativeAdn.j, "bindMediaView : onVideoResume");
            TencentNativeAdn.this.onVideoResume(this.b);
            TencentNativeAdn.this.b(true);
        }

        public void onVideoStart() {
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            tencentNativeAdn.e = 1;
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) tencentNativeAdn).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"native onVideoStart"});
            TencentNativeAdn.this.onVideoPlay(this.b);
            Log.d(TencentNativeAdn.j, "bindMediaView : video start");
            ((com.noah.sdk.business.adn.l) TencentNativeAdn.this).mNativeAd = this.a;
            TencentNativeAdn.this.b(true);
        }

        public void onVideoStop() {
            TencentNativeAdn.this.e = 4;
            Log.d(TencentNativeAdn.j, "bindMediaView : onVideoStop");
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentNativeAdn.this).mAdTask.getSlotKey(), TencentNativeAdn.j, new String[]{"native onVideoStop"});
            TencentNativeAdn.this.b(false);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class h implements Runnable {
        public final /* synthetic */ NativeUnifiedADData a;
        public final /* synthetic */ NativeADMediaListener b;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a c;

        public h(NativeUnifiedADData nativeUnifiedADData, NativeADMediaListener nativeADMediaListener, com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = nativeUnifiedADData;
            this.b = nativeADMediaListener;
            this.c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            MediaView mediaView = tencentNativeAdn.a;
            if (mediaView != null) {
                this.a.bindMediaView(mediaView, tencentNativeAdn.f(), this.b);
                if (TencentNativeAdn.this.a.getParent() instanceof ViewGroup) {
                    TencentNativeAdn tencentNativeAdn2 = TencentNativeAdn.this;
                    tencentNativeAdn2.b(this.c, (ViewGroup) tencentNativeAdn2.a.getParent());
                }
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class i implements View.OnClickListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a c;

        public i(com.noah.sdk.business.adn.adapter.a aVar) {
            this.c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TencentNativeAdn tencentNativeAdn = TencentNativeAdn.this;
            if (tencentNativeAdn.e == 2) {
                tencentNativeAdn.resume(this.c, tencentNativeAdn.d);
            } else {
                tencentNativeAdn.pause(this.c, view);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class j implements Runnable {
        public final /* synthetic */ NativeUnifiedADData a;

        public j(NativeUnifiedADData nativeUnifiedADData) {
            this.a = nativeUnifiedADData;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.startVideo();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class l implements Runnable {
        public final /* synthetic */ NativeUnifiedADData a;

        public l(NativeUnifiedADData nativeUnifiedADData) {
            this.a = nativeUnifiedADData;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeUnifiedADData nativeUnifiedADData = this.a;
            if (nativeUnifiedADData != null) {
                nativeUnifiedADData.destroy();
            }
            TencentNativeAdn.this.a = null;
        }
    }

    public TencentNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.b = new Handler(Looper.getMainLooper());
        this.e = 0;
        this.h = new e();
        this.i = new f();
        TencentHelper.a(e(), cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        this.c = new b.C0014b();
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCache());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public u<NativeUnifiedADData> createEnityRecyle() {
        return new k();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        ((com.noah.sdk.business.adn.l) this).mVideoLifeCallback = null;
        this.b.removeCallbacks(this.h);
        Runnable runnable = this.f;
        if (runnable != null) {
            ThreadManager.removeRunnable(runnable);
            this.f = null;
        }
        ThreadManager.removeRunnable(this.i);
        ThreadManager.post(2, new l((NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar)));
        super.destroy(aVar);
    }

    public void destroyAdIconView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void fetchAd(b.d<NativeUnifiedADData> dVar) {
        super.fetchAd(dVar);
        b.C0014b c0014b = this.c;
        if (c0014b != null) {
            c0014b.a(e(), ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo, f(), new d(dVar));
        }
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        return null;
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        return new NativeAdContainer(e());
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(e());
    }

    public int getApkDownloadStatus(com.noah.sdk.business.adn.adapter.a aVar) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            return TencentHelper.a(nativeUnifiedADData.getAppStatus());
        }
        return 1;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
            if (nativeUnifiedADData == null) {
                return null;
            }
            if (aVar.m().c4()) {
                if (nativeUnifiedADData instanceof com.noah.adn.tencent.h) {
                    return new View(e());
                }
                this.a = new MediaView(e());
                if (aVar.m().p0() == 5) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                    layoutParams.gravity = 17;
                    this.a.setLayoutParams(layoutParams);
                }
                return this.a;
            }
            return createImageLayout(e(), aVar.m().n0(), aVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof NativeUnifiedADData)) {
            return -1.0d;
        }
        if ((((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(getSlotKey(), "use_gdt_ecpm", 1) == 1 && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().useGDTECPMInterface) || TencentHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask)) {
            return ((NativeUnifiedADData) obj).getECPM();
        }
        return F.a(((NativeUnifiedADData) obj).getECPMLevel(), -1.0d);
    }

    public void onAdResponse(List<NativeUnifiedADData> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (NativeUnifiedADData nativeUnifiedADData : list) {
            com.noah.sdk.business.ad.g buildProduct = buildProduct(nativeUnifiedADData);
            com.noah.sdk.service.v.b(((com.noah.sdk.business.adn.d) this).mAdTask, buildProduct);
            com.noah.adn.tencent.f fVar = new com.noah.adn.tencent.f(buildProduct, nativeUnifiedADData, this, ((com.noah.sdk.business.adn.d) this).mAdTask, this);
            ((com.noah.sdk.business.adn.l) this).mNativeAdMap.put(fVar, nativeUnifiedADData);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(fVar);
            a(nativeUnifiedADData, (com.noah.sdk.business.adn.adapter.a) fVar);
            if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
            com.noah.adn.tencent.e eVar = new com.noah.adn.tencent.e(((com.noah.sdk.business.adn.d) this).mAdTask, nativeUnifiedADData.getAppMiitInfo(), fVar);
            eVar.e();
            ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(fVar, eVar);
        }
    }

    public void onResume() {
        Object obj = ((com.noah.sdk.business.adn.l) this).mNativeAd;
        if (obj != null) {
            ((NativeUnifiedADData) obj).resume();
        }
    }

    public void onReward(Map<String, Object> map) {
        if (this.g) {
            return;
        }
        this.g = true;
        if (map == null || !(map.get("adapter") instanceof com.noah.sdk.business.adn.adapter.a)) {
            return;
        }
        com.noah.sdk.business.adn.adapter.a aVar = (com.noah.sdk.business.adn.adapter.a) map.get("adapter");
        sendAdEventCallBack(aVar, 3, (Object) null);
        RunLog.i(j, "onReward:" + aVar.m().i3() + " hashcode:" + hashCode(), new Object[0]);
    }

    public void pause(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            Log.d(j, "mNativeData.pause");
            nativeUnifiedADData.pauseVideo();
        }
    }

    public void pauseIfNeed(com.noah.sdk.business.adn.adapter.a aVar, View view, boolean z) {
        if (z) {
            return;
        }
        pause(aVar, view);
    }

    public boolean play(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData == null) {
            return false;
        }
        Log.d(j, "mNativeData.startVideo");
        nativeUnifiedADData.startVideo();
        return true;
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        NativeUnifiedADData nativeUnifiedADData;
        FrameLayout.LayoutParams layoutParams;
        this.e = 0;
        Context e2 = e();
        if (e2 == null || !(viewGroup instanceof NativeAdContainer) || (nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar)) == null) {
            return;
        }
        if (!((com.noah.sdk.business.adn.d) this).mAdTask.Y()) {
            layoutParams = new FrameLayout.LayoutParams(0, 0);
        } else {
            layoutParams = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().logoLayoutParams != null ? ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().logoLayoutParams : null;
        }
        if (openExternalVideoPlayerConfig() && aVar.m().s0() != null) {
            nativeUnifiedADData.bindAdToCustomVideo(viewGroup, viewGroup.getContext(), list, (List) null);
            return;
        }
        nativeUnifiedADData.bindAdToView(e2, (NativeAdContainer) viewGroup, layoutParams, list);
        if (this.a != null) {
            h hVar = new h(nativeUnifiedADData, new g(nativeUnifiedADData, aVar), aVar);
            if (((com.noah.sdk.business.adn.d) this).mConfig.b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "noah_tencent_bind_mediaview_post", 1) == 1) {
                this.a.post(hVar);
            } else {
                hVar.run();
            }
        }
        a(nativeUnifiedADData, aVar);
    }

    public void replay(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            Log.d(j, "mNativeData.replay");
            nativeUnifiedADData.stopVideo();
            j jVar = new j(nativeUnifiedADData);
            this.f = jVar;
            ThreadManager.postDelayed(2, jVar, 100L);
        }
    }

    public void resume(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            Log.d(j, "mNativeData.resumeVideo");
            nativeUnifiedADData.resumeVideo();
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i2, int i3) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.sendLossNotification(-1, 1, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i2) {
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.sendWinNotification((int) getPostBackPrice(nativeUnifiedADData));
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), j, new String[]{"gdt click: setDownloadConfirmListener"});
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData == null || !needDownloadConfirm() || ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            return;
        }
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), j, new String[]{"gdt click: setDownloadConfirmListener 1"});
        nativeUnifiedADData.setDownloadConfirmListener(new a(aVar, iDownloadConfirmListener, nativeUnifiedADData));
    }

    public void setMute(com.noah.sdk.business.adn.adapter.a aVar, View view, boolean z) {
        super.setMute(aVar, view, z);
        NativeUnifiedADData nativeUnifiedADData = (NativeUnifiedADData) ((com.noah.sdk.business.adn.l) this).mNativeAdMap.get(aVar);
        if (nativeUnifiedADData != null) {
            nativeUnifiedADData.setVideoMute(((com.noah.sdk.business.adn.l) this).mVideoMute);
        }
    }

    public void setNativeAdToChoiceView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void setNativeAdToMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void unregister(com.noah.sdk.business.adn.adapter.a aVar) {
    }

    public com.noah.sdk.business.ad.g buildProduct(NativeUnifiedADData nativeUnifiedADData) {
        String str;
        CustomizeVideo customizeVideo;
        Map extraInfo;
        Map map;
        Object obj;
        com.noah.sdk.business.ad.g buildProduct = super.buildProduct(nativeUnifiedADData);
        JSONObject a2 = TencentHelper.a(nativeUnifiedADData, TencentHelper.e);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        buildProduct.b(101, nativeUnifiedADData.getDesc());
        buildProduct.b(1024, nativeUnifiedADData.getCTAText());
        buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), nativeUnifiedADData.isAppAd()));
        buildProduct.b(401, Integer.valueOf(nativeUnifiedADData.isAppAd() ? 1 : 2));
        buildProduct.b(1116, G.h("noah_tencent_ad_logo"));
        buildProduct.b(100, nativeUnifiedADData.getTitle());
        buildProduct.b(1049, str);
        buildProduct.b(104, Integer.valueOf(nativeUnifiedADData.getAppScore()));
        Map extraInfo2 = nativeUnifiedADData.getExtraInfo();
        if (extraInfo2 != null) {
            Object obj2 = extraInfo2.get("task_action");
            int a3 = obj2 instanceof String ? F.a((String) obj2, 0) : 3;
            RunLog.i(j, "httpAction:" + obj2 + " taskAction:" + a3 + " map:" + extraInfo2.toString() + " title:" + nativeUnifiedADData.getTitle() + " id:" + str, new Object[0]);
            buildProduct.b(1204, Integer.valueOf(a3));
            a((Map<String, Object>) extraInfo2, nativeUnifiedADData, buildProduct);
        }
        if (F.c(nativeUnifiedADData.getIconUrl())) {
            buildProduct.b(201, new Image(nativeUnifiedADData.getIconUrl(), -1, -1));
        }
        ArrayList arrayList = new ArrayList();
        if (nativeUnifiedADData.getImgList() != null && nativeUnifiedADData.getImgList().size() >= 3) {
            List imgList = nativeUnifiedADData.getImgList();
            for (int i2 = 0; i2 < Math.min(3, imgList.size()); i2++) {
                arrayList.add(new Image((String) imgList.get(i2), 3, 2, 1.5d));
                if (useMultiImageAsSingle()) {
                    break;
                }
            }
        } else {
            arrayList.add(new Image(nativeUnifiedADData.getImgUrl(), nativeUnifiedADData.getPictureWidth(), nativeUnifiedADData.getPictureHeight(), TencentHelper.a(nativeUnifiedADData)));
        }
        buildProduct.b(301, arrayList);
        if (((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "gdt_native_adsling", 1) == 1 && (extraInfo = nativeUnifiedADData.getExtraInfo()) != null) {
            Object obj3 = extraInfo.get("widget_info");
            if ((obj3 instanceof Map) && (obj = (map = (Map) obj3).get("url")) != null && F.c(String.valueOf(obj)) && F.a(String.valueOf(map.get("type")), -1) == 1) {
                int a4 = F.a(String.valueOf(map.get("width")), 60);
                int a5 = F.a(String.valueOf(map.get("height")), 60);
                buildProduct.b(1070, new Image(String.valueOf(obj), a4, a5, a5 != 0 ? (a4 * 1.0d) / a5 : 1.0d));
            }
        }
        if (nativeUnifiedADData instanceof com.noah.adn.tencent.h) {
            buildProduct.b(1109, ((com.noah.adn.tencent.h) nativeUnifiedADData).a());
        }
        if (openExternalVideoPlayerConfig() && (customizeVideo = nativeUnifiedADData.getCustomizeVideo()) != null && F.c(customizeVideo.getVideoUrl())) {
            buildProduct.b(1096, new com.noah.adn.tencent.g(customizeVideo, nativeUnifiedADData.getVideoDuration()));
        }
        buildProduct.b(526, Boolean.valueOf(nativeUnifiedADData.getAdPatternType() == 2 && !configUseVideoAdAsImageAd()));
        if (a2 != null) {
            buildProduct.b(1021, a2.toString());
        }
        JSONObject a6 = TencentHelper.a((Map<String, Object>) nativeUnifiedADData.getExtraInfo());
        if (a6 != null) {
            buildProduct.b(1103, a6);
        }
        return buildProduct;
    }

    public int getCreateTypeFromAdn(NativeUnifiedADData nativeUnifiedADData) {
        if (nativeUnifiedADData != null) {
            return TencentHelper.a(nativeUnifiedADData, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
        }
        return -1;
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class k implements u<NativeUnifiedADData> {
        public k() {
        }

        public boolean a(NativeUnifiedADData nativeUnifiedADData) {
            return true;
        }

        public void a(NativeUnifiedADData nativeUnifiedADData, boolean z) {
            nativeUnifiedADData.setNativeAdEventListener((NativeADEventListener) null);
            if (z) {
                nativeUnifiedADData.destroy();
            }
        }
    }

    private Context e() {
        Activity activity = getActivity();
        return activity != null ? activity : com.noah.sdk.business.engine.a.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (com.noah.sdk.util.v.g() != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.qq.e.ads.cfg.VideoOption f() {
        /*
            r6 = this;
            com.qq.e.ads.cfg.VideoOption$Builder r0 = new com.qq.e.ads.cfg.VideoOption$Builder
            r0.<init>()
            int r1 = r6.getAutoPlayType()
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 != r2) goto Lf
            goto L1d
        Lf:
            r2 = 4
            r5 = 2
            if (r1 != r2) goto L14
            goto L20
        L14:
            if (r1 != r5) goto L1f
            boolean r1 = com.noah.sdk.util.v.g()
            if (r1 == 0) goto L1d
            goto L20
        L1d:
            r5 = r4
            goto L20
        L1f:
            r5 = r3
        L20:
            r0.setAutoPlayPolicy(r5)
            r0.setNeedCoverImage(r4)
            r0.setNeedProgressBar(r3)
            com.qq.e.ads.cfg.VideoOption r0 = r0.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tencent.TencentNativeAdn.f():com.qq.e.ads.cfg.VideoOption");
    }

    public final void b(boolean z) {
        this.b.removeCallbacksAndMessages(null);
        if (z) {
            this.b.postDelayed(this.h, 500L);
        }
    }

    public final void a(com.noah.sdk.business.adn.adapter.a aVar, Context context, IDownloadConfirmListener iDownloadConfirmListener, DownloadConfirmCallBack downloadConfirmCallBack) {
        iDownloadConfirmListener.onDownloadConfirm(context, new b(downloadConfirmCallBack, aVar));
    }

    public final void a(NativeUnifiedADData nativeUnifiedADData, com.noah.sdk.business.adn.adapter.a aVar) {
        nativeUnifiedADData.setNativeAdEventListener(new c(aVar));
    }

    public final void b(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup) {
        if (this.d == null) {
            this.d = new View(e().getApplicationContext());
        }
        if (this.d.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.d.getParent()).removeView(this.d);
        }
        if (aVar != null && aVar.J() && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableVideoClickPlayPause) {
            viewGroup.addView(this.d, new ViewGroup.LayoutParams(-1, -1));
            this.d.setOnClickListener(new i(aVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(java.util.Map<java.lang.String, java.lang.Object> r2, com.qq.e.ads.nativ.NativeUnifiedADData r3, com.noah.sdk.business.ad.g r4) {
        /*
            java.lang.String r0 = "ad_info"
            java.lang.Object r2 = r2.get(r0)
            boolean r0 = r2 instanceof java.util.HashMap
            if (r0 == 0) goto L1d
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r0 = "app_name"
            java.lang.Object r1 = r2.get(r0)
            boolean r1 = r1 instanceof java.lang.String
            if (r1 == 0) goto L1d
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            goto L1f
        L1d:
            java.lang.String r2 = ""
        L1f:
            boolean r0 = com.noah.baseutil.F.b(r2)
            if (r0 == 0) goto L29
            java.lang.String r2 = r3.getTitle()
        L29:
            boolean r3 = com.noah.baseutil.F.b(r2)
            if (r3 == 0) goto L31
            java.lang.String r2 = "应用"
        L31:
            r3 = 1231(0x4cf, float:1.725E-42)
            r4.b(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tencent.TencentNativeAdn.a(java.util.Map, com.qq.e.ads.nativ.NativeUnifiedADData, com.noah.sdk.business.ad.g):void");
    }
}
