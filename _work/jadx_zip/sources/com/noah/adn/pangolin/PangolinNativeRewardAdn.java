package com.noah.adn.pangolin;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.noah.adn.pangolin.d;
import com.noah.adn.pangolin.e;
import com.noah.api.AdError;
import com.noah.baseutil.F;
import com.noah.common.ThreadManager;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.util.G;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinNativeRewardAdn extends l<TTNativeAd> {
    public static final String i = "PangolinNativeRewardAdn";
    public static final int j = ViewConfiguration.get(com.noah.sdk.business.engine.a.c()).getScaledTouchSlop();
    public boolean a;
    public boolean b;
    public int c;
    public com.noah.adn.pangolin.e d;
    public d.f e;
    public float f;
    public float g;
    public final Runnable h;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTNativeAd.AdInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public a(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onAdClicked(View view, TTNativeAd tTNativeAd) {
            ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.F()});
            PangolinNativeRewardAdn.this.sendClickCallBack(this.a);
        }

        public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
            ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.F()});
            PangolinNativeRewardAdn.this.sendClickCallBack(this.a);
        }

        public void onAdShow(TTNativeAd tTNativeAd) {
            ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.F()});
            PangolinNativeRewardAdn.this.sendShowCallBack(this.a);
            RunLog.d(PangolinNativeRewardAdn.i, "pangolin native reward ad showed", new Object[0]);
            PangolinNativeRewardAdn pangolinNativeRewardAdn = PangolinNativeRewardAdn.this;
            pangolinNativeRewardAdn.a = true;
            if (pangolinNativeRewardAdn.c > 0) {
                ThreadManager.postDelayed(2, pangolinNativeRewardAdn.h, 500L);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements d.c<List<TTNativeAd>> {
        public final /* synthetic */ b.d a;

        public b(b.d dVar) {
            this.a = dVar;
        }

        @Override // com.noah.adn.pangolin.d.c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(List<TTNativeAd> list) {
            this.a.d.onAdLoaded(list);
            RunLog.d(PangolinNativeRewardAdn.i, "pangolin native reward ad loaded", new Object[0]);
        }

        @Override // com.noah.adn.pangolin.d.c
        public void onError(int i, String str) {
            this.a.d.a(new AdError(i, str));
            RunLog.e(PangolinNativeRewardAdn.i, "pangolin native reward fetch error. message =" + str, new Object[0]);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c extends FrameLayout {
        public final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, View view) {
            super(context);
            this.c = view;
        }

        public final boolean a() {
            if (b()) {
                PangolinNativeRewardAdn pangolinNativeRewardAdn = PangolinNativeRewardAdn.this;
                if (!pangolinNativeRewardAdn.b && pangolinNativeRewardAdn.a && isShown()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean b() {
            com.noah.adn.pangolin.e eVar = PangolinNativeRewardAdn.this.d;
            return eVar != null && eVar.b();
        }

        public final boolean c() {
            com.noah.adn.pangolin.e eVar = PangolinNativeRewardAdn.this.d;
            return eVar != null && eVar.c();
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            com.noah.adn.pangolin.e eVar;
            int action = motionEvent.getAction();
            if (action == 0) {
                PangolinNativeRewardAdn.this.f = motionEvent.getX();
                PangolinNativeRewardAdn.this.g = motionEvent.getY();
            } else if (action == 2) {
                float abs = Math.abs(motionEvent.getX() - PangolinNativeRewardAdn.this.f);
                float abs2 = Math.abs(motionEvent.getY() - PangolinNativeRewardAdn.this.g);
                PangolinNativeRewardAdn pangolinNativeRewardAdn = PangolinNativeRewardAdn.this;
                if (pangolinNativeRewardAdn.a) {
                    float f = PangolinNativeRewardAdn.j;
                    if ((abs > f || abs2 > f) && (eVar = pangolinNativeRewardAdn.d) != null) {
                        eVar.e();
                        PangolinNativeRewardAdn pangolinNativeRewardAdn2 = PangolinNativeRewardAdn.this;
                        if (pangolinNativeRewardAdn2.b) {
                            pangolinNativeRewardAdn2.d.f();
                        }
                        PangolinNativeRewardAdn.this.b = false;
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            boolean a = a();
            RunLog.d(PangolinNativeRewardAdn.i, "onAttachedToWindow! canResumeCountDown = " + a + ", mIsAdShown = " + PangolinNativeRewardAdn.this.a + ", mIsAutoPause = " + PangolinNativeRewardAdn.this.b, new Object[0]);
            if (a) {
                PangolinNativeRewardAdn.this.d.f();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            RunLog.d(PangolinNativeRewardAdn.i, "onDetachedFromWindow!", new Object[0]);
            com.noah.adn.pangolin.e eVar = PangolinNativeRewardAdn.this.d;
            if (eVar != null) {
                eVar.d();
            }
        }

        @Override // android.view.View
        public void setVisibility(int i) {
            super.setVisibility(i);
            this.c.setVisibility(i);
            RunLog.w(PangolinNativeRewardAdn.i, "setVisibility : visibility = " + i + ", mIsAutoPause = " + PangolinNativeRewardAdn.this.b + ", mIsAdShown = " + PangolinNativeRewardAdn.this.a + ", isShown() = " + isShown(), new Object[0]);
            if (i == 0) {
                boolean a = a();
                RunLog.d(PangolinNativeRewardAdn.i, "try resume pangolin native reward ad. canResumeCountDown = " + a, new Object[0]);
                if (a) {
                    PangolinNativeRewardAdn.this.d.f();
                    return;
                }
                return;
            }
            boolean c = c();
            RunLog.d(PangolinNativeRewardAdn.i, "try pause pangolin native reward ad. isRunning = " + c, new Object[0]);
            if (c) {
                PangolinNativeRewardAdn.this.d.d();
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RunLog.w(PangolinNativeRewardAdn.i, "pangolin native reward ad incept click", new Object[0]);
            PangolinNativeRewardAdn.this.sendAdEventCallBack(!PangolinNativeRewardAdn.this.getAdAdapters().isEmpty() ? (com.noah.sdk.business.adn.adapter.a) PangolinNativeRewardAdn.this.getAdAdapters().get(0) : null, 61, null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements Runnable {

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements e.c {
            public a() {
            }

            @Override // com.noah.adn.pangolin.e.c
            public void a() {
                RunLog.d(PangolinNativeRewardAdn.i, "pangolin native view onAutoPause", new Object[0]);
                PangolinNativeRewardAdn pangolinNativeRewardAdn = PangolinNativeRewardAdn.this;
                pangolinNativeRewardAdn.b = true;
                pangolinNativeRewardAdn.d.d();
                PangolinNativeRewardAdn.this.sendAdEventCallBack(!PangolinNativeRewardAdn.this.getAdAdapters().isEmpty() ? (com.noah.sdk.business.adn.adapter.a) PangolinNativeRewardAdn.this.getAdAdapters().get(0) : null, 62, null);
            }

            @Override // com.noah.adn.pangolin.e.c
            public void onFinish() {
                RunLog.w(PangolinNativeRewardAdn.i, "pangolin native view onFinish", new Object[0]);
                com.noah.sdk.business.adn.adapter.a aVar = !PangolinNativeRewardAdn.this.getAdAdapters().isEmpty() ? (com.noah.sdk.business.adn.adapter.a) PangolinNativeRewardAdn.this.getAdAdapters().get(0) : null;
                ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) PangolinNativeRewardAdn.this).mAdnInfo.F()});
                PangolinNativeRewardAdn.this.sendAdEventCallBack(aVar, 60, null);
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PangolinNativeRewardAdn.this.d.getParent() == null) {
                return;
            }
            PangolinNativeRewardAdn pangolinNativeRewardAdn = PangolinNativeRewardAdn.this;
            pangolinNativeRewardAdn.d.a(((com.noah.sdk.business.adn.d) pangolinNativeRewardAdn).mAdnInfo.U(), PangolinNativeRewardAdn.this.c, new a());
        }
    }

    public PangolinNativeRewardAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.a = false;
        this.b = false;
        this.c = 0;
        this.h = new e();
        PangolinHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o(), ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().getExtraDataString());
        this.e = new d.f();
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public u<TTNativeAd> createEnityRecyle() {
        return null;
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        TTNativeAd tTNativeAd;
        this.e = null;
        if (aVar != null && (tTNativeAd = (TTNativeAd) ((l) this).mNativeAdMap.remove(aVar)) != null) {
            tTNativeAd.destroy();
        }
        com.noah.adn.pangolin.e eVar = this.d;
        if (eVar != null) {
            eVar.h();
        }
        super.destroy(aVar);
    }

    public void fetchAd(b.d<TTNativeAd> dVar) {
        super.fetchAd(dVar);
        if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().userData != null) {
            this.c = F.a((String) ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().userData.get("noah_ec_reward_duration"), 0);
        }
        d.f fVar = this.e;
        if (fVar != null) {
            fVar.a(com.noah.sdk.business.engine.a.c(), ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo, isAutoPlay(), new b(dVar));
        }
    }

    public AdError findAdErrorOnLoaded(List<TTNativeAd> list) {
        Iterator<TTNativeAd> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getAdView() != null) {
                return null;
            }
        }
        return AdError.NO_FILL;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new FrameLayout(com.noah.sdk.business.engine.a.c());
    }

    public void onAdResponse(List<TTNativeAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (TTNativeAd tTNativeAd : list) {
            com.noah.sdk.business.adn.adapter.f fVar = new com.noah.sdk.business.adn.adapter.f(buildProduct(tTNativeAd), this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((l) this).mNativeAdMap.put(fVar, tTNativeAd);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(fVar);
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        TTNativeAd tTNativeAd;
        if (aVar == null || (tTNativeAd = (TTNativeAd) ((l) this).mNativeAdMap.get(aVar)) == null) {
            return;
        }
        tTNativeAd.registerViewForInteraction(viewGroup, viewGroup, new a(aVar));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.noah.sdk.business.ad.g buildProduct(TTNativeAd tTNativeAd) {
        String str;
        com.noah.sdk.business.ad.g buildProduct = super.buildProduct(tTNativeAd);
        int imageMode = tTNativeAd.getImageMode();
        boolean z = false;
        boolean z2 = tTNativeAd.getInteractionType() == 4;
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
        buildProduct.b(1049, str);
        if ((imageMode == 5 || imageMode == 15 || imageMode == 166) && !configUseVideoAdAsImageAd()) {
            z = true;
        }
        buildProduct.b(526, Boolean.valueOf(z));
        buildProduct.b(1109, b(tTNativeAd));
        Map mediaExtraInfo = tTNativeAd.getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            buildProduct.a(mediaExtraInfo);
        }
        return buildProduct;
    }

    public final View b(TTNativeAd tTNativeAd) {
        if (tTNativeAd == null) {
            return null;
        }
        View adView = tTNativeAd.getAdView();
        if (adView == null || this.c <= 0) {
            RunLog.e(i, "pangolin native reward ad view is " + (adView != null ? "ok" : "invalidate") + ", user set ec-mall reward duration = " + this.c, new Object[0]);
            return adView;
        }
        Context c2 = com.noah.sdk.business.engine.a.c();
        c cVar = new c(c2, adView);
        cVar.addView(adView);
        com.noah.adn.pangolin.e eVar = new com.noah.adn.pangolin.e(c2);
        this.d = eVar;
        eVar.setOnClickListener(new d());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 85);
        layoutParams.setMargins(0, 0, com.noah.sdk.util.h.a(c2, 12.0f), com.noah.sdk.util.h.a(c2, 40.0f));
        cVar.addView(this.d, layoutParams);
        return cVar;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(TTNativeAd tTNativeAd) {
        return PangolinHelper.a(tTNativeAd, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
    }
}
