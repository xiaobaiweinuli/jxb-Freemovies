package com.noah.adn.pangolin;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.noah.adn.pangolin.PangolinHelper;
import com.noah.adn.pangolin.d;
import com.noah.adn.pangolin.h;
import com.noah.api.AdError;
import com.noah.api.delegate.IVideoLifeCallback;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.common.LiveInfo;
import com.noah.common.ThreadManager;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.player.b;
import com.noah.sdk.player.j;
import com.noah.sdk.service.D;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinNativeAdn extends l<TTNativeAd> {
    public static final String b = "PangolinNativeAdn";
    public d.f a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTNativeAd.AdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public a(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClicked(View view, TTNativeAd tTNativeAd) {
            ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.F()});
            PangolinNativeAdn.this.a(view, this.a);
            PangolinNativeAdn.this.sendClickCallBack(this.a);
            Log.i("swallow-testh", "onAdClicked: " + tTNativeAd.hashCode());
        }

        public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
            ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.F()});
            PangolinNativeAdn.this.a(view, this.a);
            PangolinNativeAdn.this.sendClickCallBack(this.a);
            Log.i("swallow-testh", "onAdCreativeClick: " + tTNativeAd.hashCode());
        }

        public void onAdShow(TTNativeAd tTNativeAd) {
            com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) PangolinNativeAdn.this).mCustomVideoViewMap.get(this.a);
            if (bVar != null && PangolinNativeAdn.this.isAutoPlay()) {
                bVar.t();
            }
            ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.F()});
            PangolinNativeAdn.this.sendShowCallBack(this.a);
            Log.i("swallow-testh", "onAdShow: " + PangolinHelper.a(tTNativeAd));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements Runnable {
        public final /* synthetic */ TTNativeAd a;
        public final /* synthetic */ i b;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b.a(this.a);
            }
        }

        public b(TTNativeAd tTNativeAd, i iVar) {
            this.a = tTNativeAd;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadManager.post(2, new a(this.a.getAdView()));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements d.c<List<TTNativeAd>> {
        public final /* synthetic */ b.d a;

        public d(b.d dVar) {
            this.a = dVar;
        }

        @Override // com.noah.adn.pangolin.d.c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(List<TTNativeAd> list) {
            this.a.d.onAdLoaded(list);
        }

        @Override // com.noah.adn.pangolin.d.c
        public void onError(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements h.b {
        public e() {
        }

        @Override // com.noah.adn.pangolin.h.b
        public void a(com.noah.adn.pangolin.h hVar) {
            ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.F()});
            RunLog.i(PangolinNativeAdn.b, "pangolin native reward arrived", new Object[0]);
            PangolinNativeAdn.this.sendAdEventCallBack(hVar, 3, null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements PangolinHelper.d {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public f(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        @Override // com.noah.adn.pangolin.PangolinHelper.d
        public void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj) {
            PangolinNativeAdn.this.sendAdEventCallBack(aVar, i, obj);
            com.noah.adn.pangolin.h hVar = this.a;
            if (hVar instanceof com.noah.adn.pangolin.h) {
                if (i == 105) {
                    hVar.a(false, true, obj);
                } else if (i == 7) {
                    hVar.a(true, false, obj);
                }
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class g implements TTFeedAd.VideoAdListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f a;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.a.C() != null) {
                    g.this.a.C().onVideoError();
                }
                g gVar = g.this;
                PangolinNativeAdn.this.sendAdEventCallBack(gVar.a, 4, null);
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.a.C() != null) {
                    g.this.a.C().onVideoStart();
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.a.C() != null) {
                    g.this.a.C().onVideoPause();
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
                if (g.this.a.C() != null) {
                    g.this.a.C().onVideoResume();
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class e implements Runnable {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;

            public e(long j, long j2) {
                this.a = j;
                this.b = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.a.C() != null) {
                    g.this.a.C().onProgress(this.a, this.b);
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (g.this.a.C() != null) {
                    g.this.a.C().onVideoEnd();
                }
            }
        }

        public g(com.noah.sdk.business.adn.adapter.f fVar) {
            this.a = fVar;
        }

        public void onProgressUpdate(long j, long j2) {
            ThreadManager.post(2, new e(j, j2));
            PangolinNativeAdn.this.sendAdEventCallBack(this.a, 2, Float.valueOf(j2 > 0 ? (((float) j) * 1.0f) / ((float) j2) : 0.0f));
        }

        public void onVideoAdComplete(TTFeedAd tTFeedAd) {
            PangolinNativeAdn.this.h((com.noah.sdk.business.adn.adapter.a) this.a);
            ThreadManager.post(2, new f());
            PangolinNativeAdn.this.sendAdEventCallBack(this.a, 4, null);
        }

        public void onVideoAdContinuePlay(TTFeedAd tTFeedAd) {
            ThreadManager.post(2, new d());
            PangolinNativeAdn.this.sendAdEventCallBack(this.a, 9, null);
        }

        public void onVideoAdPaused(TTFeedAd tTFeedAd) {
            ThreadManager.post(2, new c());
            PangolinNativeAdn.this.sendAdEventCallBack(this.a, 8, null);
        }

        public void onVideoAdStartPlay(TTFeedAd tTFeedAd) {
            PangolinNativeAdn.this.h((com.noah.sdk.business.adn.adapter.a) this.a);
            ThreadManager.post(2, new b());
            PangolinNativeAdn.this.sendAdEventCallBack(this.a, 1, null);
            D.c(((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.U());
        }

        public void onVideoError(int i, int i2) {
            ThreadManager.post(2, new a());
        }

        public void onVideoLoad(TTFeedAd tTFeedAd) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video load"});
            PangolinNativeAdn.this.onVideoCached(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class h implements j.c {
        public final /* synthetic */ TTFeedAd.CustomizeVideo c;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a d;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f e;
        public final /* synthetic */ com.noah.sdk.player.b f;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (h.this.e.C() != null) {
                    h.this.e.C().onVideoStart();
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
                if (h.this.e.C() != null) {
                    h.this.e.C().onVideoPause();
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
                if (h.this.e.C() != null) {
                    h.this.e.C().onProgress(this.a, this.b);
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
                if (h.this.e.C() != null) {
                    h.this.e.C().onVideoEnd();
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
                if (h.this.e.C() != null) {
                    h.this.e.C().onVideoError();
                }
            }
        }

        public h(TTFeedAd.CustomizeVideo customizeVideo, com.noah.sdk.business.adn.adapter.a aVar, com.noah.sdk.business.adn.adapter.f fVar, com.noah.sdk.player.b bVar) {
            this.c = customizeVideo;
            this.d = aVar;
            this.e = fVar;
            this.f = bVar;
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
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video progress update"});
            long currentPosition = this.f.getCurrentPosition();
            long duration = this.f.getDuration();
            ThreadManager.post(2, new c(currentPosition, duration));
            PangolinNativeAdn.this.sendAdEventCallBack(this.e, 2, Float.valueOf(duration > 0 ? (((float) currentPosition) * 1.0f) / ((float) duration) : 0.0f));
        }

        public void e() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video start"});
            this.c.reportVideoStart();
            PangolinNativeAdn.this.h(this.d);
            ThreadManager.post(2, new a());
            PangolinNativeAdn.this.sendAdEventCallBack(this.e, 1, null);
            D.c(((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdnInfo.U());
        }

        public void onCompletion() {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video complete"});
            this.c.reportVideoFinish();
            PangolinNativeAdn.this.h(this.d);
            ThreadManager.post(2, new d());
            PangolinNativeAdn.this.sendAdEventCallBack(this.e, 4, null);
        }

        public void onPause() {
            this.c.reportVideoPause(this.f.getCurrentPosition());
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video pause"});
            ThreadManager.post(2, new b());
            PangolinNativeAdn.this.sendAdEventCallBack(this.e, 8, null);
        }

        public boolean b(int i, int i2) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) PangolinNativeAdn.this).mAdTask.getSlotKey(), PangolinNativeAdn.b, new String[]{"pangolin native ad on video error"});
            this.c.reportVideoError(this.f.getCurrentPosition(), -111, -111);
            ThreadManager.post(2, new e());
            PangolinNativeAdn.this.sendAdEventCallBack(this.e, 4, null);
            return false;
        }
    }

    public PangolinNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        PangolinHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o(), ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().getExtraDataString());
        this.a = new d.f();
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public u<TTNativeAd> createEnityRecyle() {
        return new c();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        this.a = null;
        if (aVar != null) {
            TTFeedAd tTFeedAd = (TTNativeAd) ((l) this).mNativeAdMap.remove(aVar);
            if (tTFeedAd != null) {
                if (tTFeedAd instanceof TTFeedAd) {
                    tTFeedAd.setVideoAdListener((TTFeedAd.VideoAdListener) null);
                }
                tTFeedAd.destroy();
            }
            aVar.a((IVideoLifeCallback) null);
        }
        super.destroy(aVar);
    }

    public void destroyAdIconView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void destroyMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        super.destroyMediaView(aVar, view);
        if (view instanceof i) {
            ((i) view).a();
        }
    }

    public void fetchAd(b.d<TTNativeAd> dVar) {
        super.fetchAd(dVar);
        d.f fVar = this.a;
        if (fVar != null) {
            fVar.a(com.noah.sdk.business.engine.a.c(), ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo, isAutoPlay(), new d(dVar));
        }
    }

    public AdError findAdErrorOnLoaded(List<TTNativeAd> list) {
        Iterator<TTNativeAd> it = list.iterator();
        while (it.hasNext()) {
            if (getCreateTypeFromAdn(it.next()) > 0) {
                return super.findAdErrorOnLoaded(list);
            }
        }
        return AdError.NO_FILL;
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        Drawable m;
        ImageView imageView = new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
        if (aVar == null || (m = aVar.m().m()) == null) {
            return null;
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(m);
        int a2 = com.noah.adn.base.utils.j.a(((com.noah.sdk.business.adn.d) this).mContext, 20.0f);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(a2, a2));
        return imageView;
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0012, B:9:0x0025, B:11:0x002b, B:13:0x0031, B:14:0x0037, B:16:0x0046, B:20:0x005a, B:22:0x0060, B:26:0x006f, B:29:0x0084, B:31:0x0050, B:32:0x008a), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084 A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0012, B:9:0x0025, B:11:0x002b, B:13:0x0031, B:14:0x0037, B:16:0x0046, B:20:0x005a, B:22:0x0060, B:26:0x006f, B:29:0x0084, B:31:0x0050, B:32:0x008a), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getMediaView(com.noah.sdk.business.adn.adapter.a r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L9d
            boolean r0 = r9.J()     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L8a
            java.util.Map r0 = r8.mNativeAdMap     // Catch: java.lang.Throwable -> L99
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L99
            com.bytedance.sdk.openadsdk.TTNativeAd r0 = (com.bytedance.sdk.openadsdk.TTNativeAd) r0     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L8a
            com.bytedance.sdk.openadsdk.TTImage r1 = r0.getVideoCoverImage()     // Catch: java.lang.Throwable -> L99
            com.noah.sdk.business.ad.g r2 = r9.m()     // Catch: java.lang.Throwable -> L99
            int r2 = r2.p0()     // Catch: java.lang.Throwable -> L99
            boolean r2 = com.noah.adn.pangolin.PangolinHelper.b(r2)     // Catch: java.lang.Throwable -> L99
            r3 = 0
            if (r2 == 0) goto L37
            java.util.List r4 = r0.getImageList()     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L37
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L99
            if (r5 <= 0) goto L37
            java.lang.Object r1 = r4.get(r3)     // Catch: java.lang.Throwable -> L99
            com.bytedance.sdk.openadsdk.TTImage r1 = (com.bytedance.sdk.openadsdk.TTImage) r1     // Catch: java.lang.Throwable -> L99
        L37:
            r4 = r1
            com.noah.sdk.business.ad.g r1 = r9.m()     // Catch: java.lang.Throwable -> L99
            int r1 = r1.p0()     // Catch: java.lang.Throwable -> L99
            boolean r5 = com.noah.adn.pangolin.PangolinHelper.d(r1)     // Catch: java.lang.Throwable -> L99
            if (r5 != 0) goto L50
            boolean r1 = com.noah.adn.pangolin.PangolinHelper.c(r1)     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L4d
            goto L50
        L4d:
            r5 = 0
            goto L5a
        L50:
            com.noah.sdk.business.engine.c r1 = r9.f()     // Catch: java.lang.Throwable -> L99
            com.noah.api.RequestInfo r1 = r1.getRequestInfo()     // Catch: java.lang.Throwable -> L99
            double r5 = r1.verticalTypeDisplayRate     // Catch: java.lang.Throwable -> L99
        L5a:
            com.noah.sdk.player.b r1 = r8.a(r4, r9)     // Catch: java.lang.Throwable -> L99
            if (r1 != 0) goto L84
            com.noah.sdk.business.engine.c r9 = r9.f()     // Catch: java.lang.Throwable -> L99
            com.noah.api.RequestInfo r9 = r9.getRequestInfo()     // Catch: java.lang.Throwable -> L99
            boolean r9 = r9.isDrawNativeAd     // Catch: java.lang.Throwable -> L99
            if (r9 == 0) goto L6f
            if (r2 == 0) goto L6f
            r3 = 1
        L6f:
            r7 = r3
            com.noah.adn.pangolin.i r9 = new com.noah.adn.pangolin.i     // Catch: java.lang.Throwable -> L99
            android.content.Context r2 = r8.mContext     // Catch: java.lang.Throwable -> L99
            com.noah.sdk.business.engine.c r3 = r8.mAdTask     // Catch: java.lang.Throwable -> L99
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: java.lang.Throwable -> L99
            com.noah.adn.pangolin.PangolinNativeAdn$b r1 = new com.noah.adn.pangolin.PangolinNativeAdn$b     // Catch: java.lang.Throwable -> L99
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L99
            com.noah.common.ThreadManager.execute(r1)     // Catch: java.lang.Throwable -> L99
            r1 = r9
            goto L89
        L84:
            java.util.Map r0 = r8.mCustomVideoViewMap     // Catch: java.lang.Throwable -> L99
            r0.put(r9, r1)     // Catch: java.lang.Throwable -> L99
        L89:
            return r1
        L8a:
            android.content.Context r0 = r8.mContext     // Catch: java.lang.Throwable -> L99
            com.noah.sdk.business.ad.g r1 = r9.m()     // Catch: java.lang.Throwable -> L99
            java.util.List r1 = r1.n0()     // Catch: java.lang.Throwable -> L99
            android.view.ViewGroup r9 = r8.createImageLayout(r0, r1, r9)     // Catch: java.lang.Throwable -> L99
            return r9
        L99:
            r9 = move-exception
            com.noah.logger.NHLogger.sendException(r9)
        L9d:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.pangolin.PangolinNativeAdn.getMediaView(com.noah.sdk.business.adn.adapter.a):android.view.View");
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof TTNativeAd) || (mediaExtraInfo = ((TTNativeAd) obj).getMediaExtraInfo()) == null) {
            return -1.0d;
        }
        if (mediaExtraInfo.get("price") instanceof Integer) {
            return ((Integer) r3).intValue();
        }
        return -1.0d;
    }

    public void onAdResponse(List<TTNativeAd> list) {
        com.noah.sdk.business.adn.adapter.a fVar;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (TTNativeAd tTNativeAd : list) {
            com.noah.sdk.business.ad.g buildProduct = buildProduct(tTNativeAd);
            if (e()) {
                fVar = new com.noah.adn.pangolin.h(buildProduct, tTNativeAd, this, ((com.noah.sdk.business.adn.d) this).mAdTask, new e());
            } else {
                fVar = new com.noah.sdk.business.adn.adapter.f(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            }
            ((l) this).mNativeAdMap.put(fVar, tTNativeAd);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(fVar);
            tTNativeAd.setDownloadListener(g(fVar));
            if (buildProduct.c4()) {
                a(tTNativeAd, (com.noah.sdk.business.adn.adapter.f) fVar);
            } else if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
            com.noah.adn.pangolin.g gVar = new com.noah.adn.pangolin.g(((com.noah.sdk.business.adn.d) this).mAdTask, tTNativeAd.getComplianceInfo(), fVar);
            gVar.e();
            ((com.noah.sdk.business.adn.d) this).mDownloadFetcherMap.put(fVar, gVar);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        TTNativeAd tTNativeAd;
        if (list2 != null) {
            for (View view : list) {
                if (!list2.contains(view)) {
                    list2.add(view);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        View a2 = com.noah.sdk.util.h.a(viewGroup, 600);
        if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableDirectDownloadViews && a2 != null) {
            arrayList.add(a2);
            if (list3 != null && !list3.isEmpty()) {
                arrayList.addAll(list3);
            }
        }
        if (aVar == null || (tTNativeAd = (TTNativeAd) ((l) this).mNativeAdMap.get(aVar)) == null) {
            return;
        }
        tTNativeAd.registerViewForInteraction(viewGroup, (List) null, list, list2, arrayList, (View) null, new a(aVar));
        tTNativeAd.setDownloadListener(g(aVar));
        if (aVar.m().c4() && (aVar instanceof com.noah.sdk.business.adn.adapter.f)) {
            a(tTNativeAd, (com.noah.sdk.business.adn.adapter.f) aVar);
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        TTNativeAd tTNativeAd = (TTNativeAd) ((l) this).mNativeAdMap.get(aVar);
        if (tTNativeAd != null) {
            tTNativeAd.loss((Double) null, "102", (String) null);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        TTNativeAd tTNativeAd = (TTNativeAd) ((l) this).mNativeAdMap.get(aVar);
        if (tTNativeAd != null) {
            tTNativeAd.win(Double.valueOf(-1.0d));
        }
    }

    public void setNativeAdToChoiceView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void setNativeAdToMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements u<TTNativeAd> {
        public c() {
        }

        public boolean a(TTNativeAd tTNativeAd) {
            return true;
        }

        public void a(TTNativeAd tTNativeAd, boolean z) {
            tTNativeAd.setDownloadListener((TTAppDownloadListener) null);
            if (tTNativeAd instanceof TTFeedAd) {
                ((TTFeedAd) tTNativeAd).setVideoAdListener((TTFeedAd.VideoAdListener) null);
            }
            if (z) {
                tTNativeAd.destroy();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) this).mCustomVideoViewMap.get(aVar);
        if (bVar != null) {
            bVar.f();
        }
    }

    public final boolean e() {
        return ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().adSlotType == 3;
    }

    public final TTAppDownloadListener g(com.noah.sdk.business.adn.adapter.a aVar) {
        return PangolinHelper.a(com.noah.sdk.business.engine.a.c(), ((com.noah.sdk.business.adn.d) this).mAdTask, aVar, new f(aVar));
    }

    public final void a(View view, com.noah.sdk.business.adn.adapter.a aVar) {
        Object tag = view != null ? view.getTag() : null;
        if ((tag instanceof Integer) && ((Integer) tag).intValue() == 305) {
            Log.w("isaacTag", "pangolin updateViewClickTag : clickTag = " + tag + ", setAdViewClickTag = 305");
            aVar.c(305, -1);
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(TTNativeAd tTNativeAd) {
        return PangolinHelper.a(tTNativeAd, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
    }

    public final String c(TTNativeAd tTNativeAd) {
        TTFeedAd.CustomizeVideo customVideo;
        if (!(tTNativeAd instanceof TTFeedAd) || (customVideo = ((TTFeedAd) tTNativeAd).getCustomVideo()) == null) {
            return null;
        }
        return customVideo.getVideoUrl();
    }

    public final int a(int i, Map<String, Object> map) {
        if (i != 4) {
            return 3;
        }
        if (map == null) {
            return 1;
        }
        Object obj = map.get("ad_package_name");
        RunLog.i(b, "pangolin ad_package_name:" + obj, new Object[0]);
        return ((obj instanceof String) && com.noah.adn.base.utils.a.a((String) obj, com.noah.sdk.business.engine.a.c())) ? 3 : 1;
    }

    public static void a(Map<String, Object> map, TTNativeAd tTNativeAd, com.noah.sdk.business.ad.g gVar) {
        String str;
        if (tTNativeAd.getComplianceInfo() == null) {
            str = "";
        } else {
            str = tTNativeAd.getComplianceInfo().getAppName();
            RunLog.i(b, "pangolin getComplianceInfo:" + str, new Object[0]);
        }
        if (F.b(str)) {
            str = tTNativeAd.getSource();
            RunLog.i(b, "pangolin getSource:" + str, new Object[0]);
        }
        if (F.b(str)) {
            str = "应用";
        }
        gVar.b(1231, str);
    }

    public final void a(TTNativeAd tTNativeAd, com.noah.sdk.business.adn.adapter.f fVar) {
        if (tTNativeAd instanceof TTFeedAd) {
            ((TTFeedAd) tTNativeAd).setVideoAdListener(new g(fVar));
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.noah.sdk.business.ad.g buildProduct(TTNativeAd tTNativeAd) {
        String str;
        LiveInfo liveInfo;
        com.noah.sdk.business.ad.g buildProduct = super.buildProduct(tTNativeAd);
        int imageMode = tTNativeAd.getImageMode();
        int p0 = buildProduct.p0();
        int interactionType = tTNativeAd.getInteractionType();
        boolean z = false;
        boolean z2 = interactionType == 4;
        JSONObject a2 = PangolinHelper.a(PangolinHelper.l, tTNativeAd);
        if (a2 == null && (tTNativeAd instanceof TTDrawFeedAd)) {
            a2 = PangolinHelper.a(PangolinHelper.m, tTNativeAd);
        }
        if (a2 == null) {
            str = "";
        } else {
            str = PangolinHelper.a(a2);
            buildProduct.b(1021, a2.toString());
            String b2 = PangolinHelper.b(a2);
            if (F.c(b2)) {
                buildProduct.b(1058, b2);
            }
        }
        if (F.b(str)) {
            str = PangolinHelper.a(tTNativeAd);
        }
        PangolinHelper.a(buildProduct, (Map<String, Object>) tTNativeAd.getMediaExtraInfo());
        buildProduct.b(101, tTNativeAd.getDescription());
        buildProduct.b(100, tTNativeAd.getTitle());
        buildProduct.b(1116, G.h("noah_pangolin_logo"));
        buildProduct.b(401, Integer.valueOf(z2 ? 1 : 2));
        buildProduct.b(104, Integer.valueOf(tTNativeAd.getAppScore()));
        buildProduct.b(1049, str);
        Map<String, Object> mediaExtraInfo = tTNativeAd.getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            buildProduct.a(mediaExtraInfo);
        }
        a(mediaExtraInfo, tTNativeAd, buildProduct);
        buildProduct.b(1204, Integer.valueOf(a(interactionType, mediaExtraInfo)));
        boolean b3 = PangolinHelper.b(p0);
        if (b3) {
            liveInfo = new LiveInfo();
            if (mediaExtraInfo != null) {
                Object obj = mediaExtraInfo.get("live_watch_count");
                if (obj instanceof Integer) {
                    liveInfo.setWatchCount(((Integer) obj).intValue());
                }
                Object obj2 = mediaExtraInfo.get("live_room");
                if (obj2 instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj2;
                    liveInfo.setAvatarUrl(jSONObject.optString("avatar_url"));
                    liveInfo.setAuthorNickName(jSONObject.optString("author_nickname"));
                    if (liveInfo.getWatchCount() < 0 && jSONObject.optInt("watch_count", -1) >= 0) {
                        liveInfo.setWatchCount(jSONObject.optInt("watch_count"));
                    }
                }
                Object obj3 = mediaExtraInfo.get("live_author_follower_count");
                if (obj3 instanceof Integer) {
                    liveInfo.setFollowerCount(((Integer) obj3).intValue());
                }
                Object obj4 = mediaExtraInfo.get("product");
                if (obj4 instanceof JSONObject) {
                    liveInfo.setProduct((JSONObject) obj4);
                }
                liveInfo.setCouponSwitch(((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "noah_pangolin_coupon", 0) == 1);
                liveInfo.setCouponStartShowTime(((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), "noah_pangolin_coupontime", 3));
                Object obj5 = mediaExtraInfo.get("coupon");
                if (obj5 instanceof JSONObject) {
                    liveInfo.setCoupon((JSONObject) obj5);
                    if (liveInfo.isCouponOpen()) {
                        buildProduct.b(1104, liveInfo.isHasCoupon() ? "1" : "0");
                    }
                }
            }
            buildProduct.b(1057, liveInfo);
            buildProduct.b(1044, "抖音");
        } else {
            liveInfo = null;
        }
        if (mediaExtraInfo != null) {
            Object obj6 = mediaExtraInfo.get("ecom_info");
            if (obj6 instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj6;
                if (jSONObject2.has("if_ecbudget")) {
                    int optInt = jSONObject2.optInt("if_ecbudget");
                    buildProduct.b(1091, String.valueOf(optInt));
                    if (optInt == 1) {
                        buildProduct.b(1084, jSONObject2.optString("discount_info"));
                    }
                }
            }
        }
        buildProduct.b(102, PangolinHelper.a(getSlotKey(), z2, b3));
        buildProduct.b(1024, tTNativeAd.getButtonText());
        buildProduct.b(1117, c(tTNativeAd));
        if ((imageMode == 5 || imageMode == 15 || imageMode == 166) && !configUseVideoAdAsImageAd()) {
            z = true;
        }
        buildProduct.b(526, Boolean.valueOf(z));
        if (b3 && !TextUtils.isEmpty(liveInfo.getAvatarUrl())) {
            int a3 = com.noah.sdk.util.h.a(((com.noah.sdk.business.adn.d) this).mContext, 35.0f);
            buildProduct.b(201, new Image(liveInfo.getAvatarUrl(), a3, a3));
        } else {
            TTImage icon = tTNativeAd.getIcon();
            if (icon != null) {
                buildProduct.b(201, new Image(icon.getImageUrl(), icon.getWidth(), icon.getHeight()));
            }
        }
        if (liveInfo != null) {
            if (TextUtils.isEmpty(liveInfo.getAvatarUrl()) && tTNativeAd.getIcon() != null) {
                liveInfo.setAvatarUrl(tTNativeAd.getIcon().getImageUrl());
            }
            if (TextUtils.isEmpty(liveInfo.getAuthorNickName())) {
                liveInfo.setAuthorNickName(tTNativeAd.getTitle());
            }
        }
        ArrayList arrayList = new ArrayList();
        List<TTImage> imageList = tTNativeAd.getImageList();
        if (imageList != null) {
            for (TTImage tTImage : imageList) {
                arrayList.add(new Image(tTImage.getImageUrl(), tTImage.getWidth(), tTImage.getHeight(), PangolinHelper.a(imageMode)));
                if (useMultiImageAsSingle()) {
                    break;
                }
            }
            buildProduct.b(301, arrayList);
        }
        buildProduct.b(527, tTNativeAd.getSource());
        return buildProduct;
    }

    public final com.noah.sdk.player.b a(TTImage tTImage, com.noah.sdk.business.adn.adapter.a aVar) {
        TTFeedAd tTFeedAd;
        TTFeedAd.CustomizeVideo customVideo;
        String str;
        int i;
        if (!(aVar instanceof com.noah.sdk.business.adn.adapter.f)) {
            return null;
        }
        com.noah.sdk.business.adn.adapter.f fVar = (com.noah.sdk.business.adn.adapter.f) aVar;
        TTFeedAd tTFeedAd2 = (TTNativeAd) ((l) this).mNativeAdMap.get(fVar);
        if (!(tTFeedAd2 instanceof TTFeedAd) || (customVideo = (tTFeedAd = tTFeedAd2).getCustomVideo()) == null) {
            return null;
        }
        String c2 = c((TTNativeAd) tTFeedAd);
        int i2 = 0;
        if (F.b(c2)) {
            RunLog.i("Noah-Ad", ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey() + " " + ((com.noah.sdk.business.adn.d) this).mAdnInfo.F() + " pangolin customize video url is empty", new Object[0]);
            return null;
        }
        if (fVar.m().p0() == 13) {
            return null;
        }
        if (tTImage == null) {
            str = "";
            i = 0;
        } else {
            str = tTImage.getImageUrl();
            i2 = tTImage.getWidth();
            i = tTImage.getHeight();
        }
        b.e customMediaViewParams = getCustomMediaViewParams(fVar, c2, new Image(str, i2, i));
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(customMediaViewParams);
        aVar.m().b(1130, 1);
        aVar.m().b(1140, Boolean.valueOf(customMediaViewParams.a()));
        bVar.setVideoEventListener(new h(customVideo, aVar, fVar, bVar));
        return bVar;
    }
}
