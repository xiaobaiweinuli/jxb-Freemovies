package com.noah.adn.tanx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.reward.ITanxRewardVideoAd;
import com.alimm.tanx.core.ad.ad.reward.model.VideoParam;
import com.alimm.tanx.core.ad.ad.template.rendering.reward.ITanxRewardExpressAd;
import com.alimm.tanx.core.ad.bean.RewardParam;
import com.alimm.tanx.core.ad.listener.ITanxAdLoader;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.alimm.tanx.core.request.TanxPlayerError;
import com.alimm.tanx.ui.TanxSdk;
import com.noah.adn.pangolin.k;
import com.noah.api.AdError;
import com.noah.api.IRewardsQueryCallback;
import com.noah.common.ThreadManager;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.service.u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxRewardedVideoAdn extends n<ITanxRewardExpressAd> {
    public static final String j = "TanxRewardedVideoAdn";
    public ITanxRewardExpressAd e;
    public ITanxAdLoader f;
    public final Runnable g;
    public final AtomicBoolean h;
    public final Application.ActivityLifecycleCallbacks i;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TanxRewardedVideoAdn.this.k();
            com.noah.sdk.business.engine.a.b().unregisterActivityLifecycleCallbacks(TanxRewardedVideoAdn.this.i);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements Application.ActivityLifecycleCallbacks {

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {

            /* compiled from: ProGuard */
            /* renamed from: com.noah.adn.tanx.TanxRewardedVideoAdn$b$a$a, reason: collision with other inner class name */
            /* loaded from: /workspace/_work/zip_extract/classes.dex */
            public class C0007a implements IRewardsQueryCallback {
                public C0007a() {
                }

                public void onResult(int i, int i2, Map<String, Object> map) {
                    RunLog.i(TanxRewardedVideoAdn.j, "tanx reward onResult onActivityResumed code=" + i + " mHasAdClosed = " + TanxRewardedVideoAdn.this.h.get() + "rewardType" + i2 + " extra=" + map, new Object[0]);
                    if (i == 0) {
                        TanxRewardedVideoAdn.this.a(true, i2, map);
                    }
                    ThreadManager.removeRunnable(TanxRewardedVideoAdn.this.g);
                    ThreadManager.postDelayed(2, TanxRewardedVideoAdn.this.g, ((com.noah.sdk.business.adn.d) r5).mAdTask.a("noah_tanx_ad_close_delay", 0));
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TanxRewardedVideoAdn.this.queryRewards(new C0007a());
            }
        }

        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            RunLog.i(TanxRewardedVideoAdn.j, "tanx reward onActivityResumed" + activity + " mHasAdClosed = " + TanxRewardedVideoAdn.this.h.get() + "getActivity" + TanxRewardedVideoAdn.this.getActivity(), new Object[0]);
            if (activity == TanxRewardedVideoAdn.this.getActivity()) {
                ThreadManager.post(1, new a());
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ITanxAdLoader.OnRewardAdLoadListener<ITanxRewardExpressAd> {
        public final /* synthetic */ b.d a;

        public c(b.d dVar) {
            this.a = dVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onRewardVideoCached(ITanxRewardExpressAd iTanxRewardExpressAd) {
            TanxRewardedVideoAdn tanxRewardedVideoAdn = TanxRewardedVideoAdn.this;
            tanxRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxRewardedVideoAdn).mAdAdapter, 45, null);
        }

        public void onError(TanxError tanxError) {
            try {
                this.a.d.a(new AdError(tanxError.getCode(), tanxError.getMessage()));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onLoaded(List<ITanxRewardExpressAd> list) {
            try {
                this.a.d.onAdLoaded(list);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onTimeOut() {
            try {
                onError(new TanxError("tanx is timeout from sdk"));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements ITanxRequestLoader.OnBiddingListener<ITanxRewardExpressAd> {
        public e() {
        }

        public void onResult(List<ITanxRewardExpressAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements ITanxRequestLoader.OnBiddingListener<ITanxRewardExpressAd> {
        public f() {
        }

        public void onResult(List<ITanxRewardExpressAd> list) {
        }
    }

    public TanxRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.g = new a();
        this.h = new AtomicBoolean(false);
        this.i = new b();
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void batchQueryOrderClose(List<com.noah.sdk.business.config.server.a> list, IRewardsQueryCallback iRewardsQueryCallback) {
        com.noah.adn.tanx.d.a(((com.noah.sdk.business.adn.d) this).mAdTask, list, iRewardsQueryCallback);
    }

    public void batchQueryOrderSuccess(List<com.noah.sdk.business.config.server.a> list, IRewardsQueryCallback iRewardsQueryCallback) {
        com.noah.adn.tanx.d.b(((com.noah.sdk.business.adn.d) this).mAdTask, list, iRewardsQueryCallback);
    }

    public void batchQueryRewards(Map<String, List<com.noah.sdk.business.config.server.a>> map, IRewardsQueryCallback iRewardsQueryCallback) {
        com.noah.adn.tanx.d.a(((com.noah.sdk.business.adn.d) this).mAdTask, map, iRewardsQueryCallback);
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        com.noah.sdk.business.engine.a.b().unregisterActivityLifecycleCallbacks(this.i);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.e = null;
    }

    public void fetchAd(b.d<ITanxRewardExpressAd> dVar) {
        TanxAdSlot.Builder builder = new TanxAdSlot.Builder();
        builder.pid(((com.noah.sdk.business.adn.d) this).mAdnInfo.F());
        builder.setMediaUid(j());
        builder.setRewardParam(new RewardParam(false, true, false));
        RunLog.i(j, "tanx reward userId = " + j(), new Object[0]);
        TanxAdSlot build = builder.build();
        if (this.f == null) {
            this.f = TanxSdk.getSDKManager().createAdLoader(((com.noah.sdk.business.adn.d) this).mContext);
        }
        this.f.loadRewardAd(build, new c(dVar), ((com.noah.sdk.business.adn.d) this).mAdnInfo.W());
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof ITanxRewardExpressAd)) {
            return -1.0d;
        }
        RunLog.d(j, "tanx get realtime price from sdk", new Object[0]);
        return ((ITanxRewardExpressAd) obj).getBiddingInfo().getAdPrice();
    }

    public boolean isReadyForShowImpl() {
        return this.e != null;
    }

    public void onAdResponse(List<ITanxRewardExpressAd> list) {
        this.e = list.get(0);
        RunLog.i(j, ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), j, "tanx reward response"});
        JSONObject b2 = TanxHelper.b((ITanxAd) this.e);
        String creativeId = this.e.getBidInfo().getCreativeId();
        ITanxRewardExpressAd iTanxRewardExpressAd = this.e;
        a(iTanxRewardExpressAd, creativeId, getFinalPrice(iTanxRewardExpressAd), getRealTimePriceFromSDK(this.e), b2).b(1022, this.e.getBidInfo().getSessionId());
    }

    public void pause() {
    }

    public void queryRewards(IRewardsQueryCallback iRewardsQueryCallback) {
        com.noah.adn.tanx.d.a(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo, iRewardsQueryCallback);
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        if (this.f == null || this.e == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.e.getBiddingInfo().setBidResult(false);
        arrayList.add(this.e);
        this.f.biddingResult(arrayList, new f());
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        if (this.f == null || this.e == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.e.getBiddingInfo().setBidResult(true);
        arrayList.add(this.e);
        this.f.biddingResult(arrayList, new e());
    }

    public void show() {
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (isReadyForShowImpl() && this.e != null && ((com.noah.sdk.business.adn.d) this).mAdAdapter != null && getActivity() != null) {
                logCoreI("tanx reward show");
                ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
                VideoParam videoParam = new VideoParam();
                videoParam.mute = getAdContext().e().a(getSlotKey(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.i(), "hcsdk_video_play_mutely", 1) == 1;
                this.e.setOnRewardAdListener(new d());
                if (((com.noah.sdk.business.adn.d) this).mAdnInfo.b() == 12) {
                    com.noah.sdk.business.engine.a.b().registerActivityLifecycleCallbacks(this.i);
                }
                this.e.showAd(getActivity(), videoParam);
                return;
            }
            sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }

    private Context i() {
        Context context = ((com.noah.sdk.business.adn.d) this).mAdTask.b() == null ? null : (Context) ((com.noah.sdk.business.adn.d) this).mAdTask.b().get();
        return context == null ? com.noah.sdk.business.engine.a.c() : context;
    }

    public final String j() {
        String str = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().userId;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String utdid = u.o().getSdkConfig().getUtdid();
        return !TextUtils.isEmpty(utdid) ? utdid.replace("+", "-").replace("/", k.c).replace("=", "~") : utdid;
    }

    public final void k() {
        if (this.h.getAndSet(true)) {
            RunLog.e(j, "ad has closed", new Object[0]);
        } else {
            onAdClose();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements ITanxRewardExpressAd.OnRewardAdListener {
        public d() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdClicked(TanxAdView tanxAdView, ITanxRewardVideoAd iTanxRewardVideoAd) {
            ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.F()});
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad click");
            TanxRewardedVideoAdn tanxRewardedVideoAdn = TanxRewardedVideoAdn.this;
            tanxRewardedVideoAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) tanxRewardedVideoAdn).mAdAdapter);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onClickCommitSuccess(ITanxRewardVideoAd iTanxRewardVideoAd) {
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onExposureCommitSuccess(ITanxRewardVideoAd iTanxRewardVideoAd) {
        }

        public void onAdClose() {
            RunLog.i(TanxRewardedVideoAdn.j, "tanx reward ad close", new Object[0]);
            TanxRewardedVideoAdn.this.k();
        }

        public void onError(TanxError tanxError) {
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad error" + tanxError);
            onVideoComplete();
        }

        public void onRewardArrived(boolean z, int i, Map<String, Object> map) {
            RunLog.i(TanxRewardedVideoAdn.j, "onRewardArrived: tanx sdk callback", new Object[0]);
            TanxRewardedVideoAdn.this.a(z, i, map);
        }

        public void onSkippedVideo() {
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad video skip");
            onVideoComplete();
        }

        public void onVideoComplete() {
            ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.F()});
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad video complete");
            TanxRewardedVideoAdn tanxRewardedVideoAdn = TanxRewardedVideoAdn.this;
            tanxRewardedVideoAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxRewardedVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoError(TanxPlayerError tanxPlayerError) {
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad video error");
            onVideoComplete();
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdShow(ITanxRewardVideoAd iTanxRewardVideoAd) {
            ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxRewardedVideoAdn.this).mAdnInfo.F()});
            TanxRewardedVideoAdn.this.logCoreI("tanx reward ad expose");
            TanxRewardedVideoAdn tanxRewardedVideoAdn = TanxRewardedVideoAdn.this;
            tanxRewardedVideoAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) tanxRewardedVideoAdn).mAdAdapter);
            TanxRewardedVideoAdn tanxRewardedVideoAdn2 = TanxRewardedVideoAdn.this;
            tanxRewardedVideoAdn2.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxRewardedVideoAdn2).mAdAdapter, 1, null);
        }
    }

    public final void a(boolean z, int i, Map<String, Object> map) {
        if (!z) {
            RunLog.e(j, "invalid reward", new Object[0]);
            return;
        }
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(112, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        logCoreI("tanx reward ad arrived");
        com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
        if (aVar != null) {
            aVar.m().b(1156, Integer.valueOf(i));
        }
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 3, (Object) null);
    }
}
