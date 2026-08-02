package com.noah.adn.tanx.nativesplash;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.alimm.tanx.core.ad.ad.feed.FeedVideoPlayer;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedInteractionListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoPlayer;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.alimm.tanx.core.utils.PlayerListManager;
import com.alimm.tanx.core.utils.VideoCacheManager;
import com.alimm.tanx.core.view.player.cache.PreloadManager;
import com.noah.adn.tanx.TanxHelper;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxNativeSplashAdn extends o<ITanxFeedAd> {
    public static final String d = "TanxNativeSplashAdn";
    public f b;
    public com.noah.adn.tanx.nativesplash.d c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends TanxAdView {
        public a(Context context) {
            super(context);
        }

        public boolean allowSettingViewSize() {
            return true;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ITanxRequestLoader.OnBiddingListener<ITanxFeedAd> {
        public c() {
        }

        public void onResult(List<ITanxFeedAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements com.noah.adn.tanx.nativesplash.c {
        public d() {
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(View view, Object obj) {
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void b(Object obj, long j) {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.getSlotKey(), TanxNativeSplashAdn.d, "splash dismiss"});
            TanxNativeSplashAdn tanxNativeSplashAdn = TanxNativeSplashAdn.this;
            tanxNativeSplashAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxNativeSplashAdn).mAdAdapter, 11, null);
            TanxNativeSplashAdn tanxNativeSplashAdn2 = TanxNativeSplashAdn.this;
            tanxNativeSplashAdn2.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxNativeSplashAdn2).mAdAdapter, 10, null);
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Object obj, long j) {
            ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.F()});
            TanxNativeSplashAdn tanxNativeSplashAdn = TanxNativeSplashAdn.this;
            tanxNativeSplashAdn.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxNativeSplashAdn).mAdAdapter, 11, null);
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Context context, View view, Object obj, long j) {
            ITanxFeedAd a;
            com.noah.adn.tanx.nativesplash.d dVar = TanxNativeSplashAdn.this.c;
            if (dVar == null || (a = dVar.a()) == null) {
                return;
            }
            a.click(TanxNativeSplashAdn.this.c.b());
            Log.i(TanxNativeSplashAdn.d, "onAdClicked");
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Object obj, int i, String str) {
            ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.F()});
        }
    }

    public TanxNativeSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.b = new f(cVar, aVar);
    }

    public void destroy() {
    }

    public boolean enableNoahComponentService() {
        return true;
    }

    public boolean enableSplashBannerStyleDetect() {
        return false;
    }

    public void fetchAd(b.d<ITanxFeedAd> dVar) {
        this.b.a(((com.noah.sdk.business.adn.d) this).mContext, dVar);
    }

    public boolean g() {
        return true;
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof ITanxFeedAd) {
            return ((ITanxFeedAd) obj).getBiddingInfo().getAdPrice();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        com.noah.adn.tanx.nativesplash.d dVar;
        return (((com.noah.sdk.business.adn.d) this).mAdAdapter == null || (dVar = this.c) == null || dVar.c()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAdResponse(java.util.List<com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd> r22) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tanx.nativesplash.TanxNativeSplashAdn.onAdResponse(java.util.List):void");
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        b(false);
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        b(true);
    }

    public void show(ViewGroup viewGroup) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        if (this.c == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
            return;
        }
        ViewGroup h = h();
        this.c.a((TanxAdView) h);
        this.c.a(TanxHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter));
        viewGroup.addView(h, new ViewGroup.LayoutParams(-1, -1));
        this.c.a(h, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdAdapter, new d());
    }

    private TanxAdView h() {
        a aVar = new a(((com.noah.sdk.business.adn.d) this).mContext);
        Activity activity = getActivity();
        com.noah.adn.tanx.nativesplash.d dVar = this.c;
        ITanxFeedAd a2 = dVar != null ? dVar.a() : null;
        if (activity != null && a2 != null) {
            a2.bindFeedAdView(aVar, new ArrayList(), (View) null, new b());
        }
        return aVar;
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        String str;
        String str2;
        com.noah.adn.tanx.nativesplash.d dVar = this.c;
        ITanxFeedAd a2 = dVar != null ? dVar.a() : null;
        if (a2 != null && VideoCacheManager.mCachedVideoMap.containsValue(a2)) {
            for (Map.Entry entry : VideoCacheManager.mCachedVideoMap.entrySet()) {
                if (entry.getValue() == a2) {
                    str = (String) entry.getKey();
                    break;
                }
            }
        }
        str = null;
        VideoCacheManager.mCachedVideoMap.remove(str);
        if (a2 != null) {
            ITanxFeedVideoPlayer iTanxVideoView = a2.getITanxVideoView(((com.noah.sdk.business.adn.d) this).mContext);
            if ((iTanxVideoView instanceof FeedVideoPlayer) && PlayerListManager.mPlayerMap.containsValue(iTanxVideoView)) {
                for (Map.Entry entry2 : PlayerListManager.mPlayerMap.entrySet()) {
                    if (entry2.getValue() == iTanxVideoView) {
                        str2 = (String) entry2.getKey();
                        break;
                    }
                }
            }
        }
        str2 = null;
        PlayerListManager.mPlayerMap.remove(str2);
        this.c = null;
        PreloadManager.getInstance(((com.noah.sdk.business.adn.d) this).mContext).removeAllPreloadTask();
        super/*com.noah.sdk.business.adn.d*/.destroy(aVar);
    }

    public JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tanx_sdk_shake_accelertion", TanxHelper.b(((com.noah.sdk.business.adn.d) this).mAdTask));
            return jSONObject;
        } catch (Throwable th) {
            RunLog.e(d, "createInteractiveModeBizData error", th, new Object[0]);
            return super.e();
        }
    }

    public int getCreateTypeFromAdn(ITanxFeedAd iTanxFeedAd) {
        if (iTanxFeedAd != null) {
            return TanxHelper.a(iTanxFeedAd, false);
        }
        return -1;
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ITanxFeedInteractionListener {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdClicked(TanxAdView tanxAdView, ITanxFeedAd iTanxFeedAd) {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.getSlotKey(), TanxNativeSplashAdn.d, "splash click"});
            ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.F()});
            TanxNativeSplashAdn tanxNativeSplashAdn = TanxNativeSplashAdn.this;
            tanxNativeSplashAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) tanxNativeSplashAdn).mAdAdapter);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onClickCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onExposureCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        public void onAdClose() {
            RunLog.i(TanxNativeSplashAdn.d, "tanx native ad closed", new Object[0]);
        }

        public void onAdDislike() {
            RunLog.i(TanxNativeSplashAdn.d, "tanx native ad dislike clicked", new Object[0]);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdShow(ITanxFeedAd iTanxFeedAd) {
            ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) TanxNativeSplashAdn.this).mAdTask.getSlotKey(), TanxNativeSplashAdn.d, "splash show"});
            TanxNativeSplashAdn tanxNativeSplashAdn = TanxNativeSplashAdn.this;
            tanxNativeSplashAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) tanxNativeSplashAdn).mAdAdapter);
        }
    }

    private void b(boolean z) {
        com.noah.adn.tanx.nativesplash.d dVar = this.c;
        if (dVar == null || dVar.a() == null) {
            return;
        }
        ITanxFeedAd a2 = this.c.a();
        ITanxRequestLoader a3 = this.b.a();
        if (a3 != null) {
            ArrayList arrayList = new ArrayList();
            a2.getBiddingInfo().setBidResult(z);
            arrayList.add(a2);
            a3.biddingResult(arrayList, new c());
        }
    }

    public void a(com.noah.sdk.business.ad.g gVar, Map<String, Object> map) {
        super.a(gVar, map);
        try {
            Object obj = map.get("sens");
            if (obj instanceof String) {
                gVar.b(1152, obj);
            }
        } catch (Throwable th) {
            RunLog.e(d, "onGetClickTypeFromRuleCompleted error", th, new Object[0]);
        }
    }
}
