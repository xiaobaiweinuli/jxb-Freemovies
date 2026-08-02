package com.noah.adn.tanx.nativereward;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.feed.FeedVideoPlayer;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedInteractionListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoPlayer;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.alimm.tanx.core.utils.PlayerListManager;
import com.alimm.tanx.core.utils.VideoCacheManager;
import com.alimm.tanx.core.view.player.cache.PreloadManager;
import com.noah.adn.huichuan.BaseHcRewardedAdn;
import com.noah.adn.huichuan.utils.f;
import com.noah.adn.huichuan.view.rewardvideo.k;
import com.noah.adn.tanx.TanxHelper;
import com.noah.api.delegate.ImageDownloadListener;
import com.noah.baseutil.F;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.common.glide.SdkImgLoader;
import com.noah.sdk.util.G;
import com.noah.sdk.util.K;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxNativeRewardedVideoAdn extends BaseHcRewardedAdn<com.noah.adn.tanx.nativereward.b, com.noah.adn.tanx.nativereward.b> implements com.noah.adn.huichuan.view.a<com.noah.adn.tanx.nativereward.b> {
    public static final String m = "TanxNativeRewardedVideoAdn";
    public final com.noah.adn.tanx.nativereward.c j;
    public com.noah.adn.tanx.nativereward.b k;
    public TanxAdView l;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements com.noah.adn.huichuan.data.b {
        public a() {
        }

        public com.noah.sdk.business.adn.adapter.a getAdAdapter() {
            return ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdAdapter;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b extends TanxAdView {
        public b(Context context) {
            super(context);
        }

        public boolean allowSettingViewSize() {
            return true;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements ITanxRequestLoader.OnBiddingListener<ITanxFeedAd> {
        public d() {
        }

        public void onResult(List<ITanxFeedAd> list) {
        }
    }

    public TanxNativeRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.j = new com.noah.adn.tanx.nativereward.c(((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo);
    }

    public void destroy() {
        String str;
        String str2;
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        try {
            com.noah.adn.tanx.nativereward.b bVar = this.k;
            ITanxFeedAd K = bVar != null ? bVar.K() : null;
            if (K != null && VideoCacheManager.mCachedVideoMap.containsValue(K)) {
                for (Map.Entry entry : VideoCacheManager.mCachedVideoMap.entrySet()) {
                    if (entry.getValue() == K) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
            }
            str = null;
            VideoCacheManager.mCachedVideoMap.remove(str);
            if (K != null) {
                ITanxFeedVideoPlayer iTanxVideoView = K.getITanxVideoView(((com.noah.sdk.business.adn.d) this).mContext);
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
            PreloadManager.getInstance(((com.noah.sdk.business.adn.d) this).mContext).removeAllPreloadTask();
        } catch (Throwable th) {
            RunLog.w(m, "clean tanx cache error", th, new Object[0]);
        }
        this.k = null;
    }

    public void fetchAd(b.d<com.noah.adn.tanx.nativereward.b> dVar) {
        super/*com.noah.sdk.business.adn.n*/.fetchAd(dVar);
        this.j.a(((com.noah.sdk.business.adn.d) this).mContext, dVar);
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof com.noah.adn.tanx.nativereward.b) {
            return ((com.noah.adn.tanx.nativereward.b) obj).K().getBiddingInfo().getAdPrice();
        }
        return -1.0d;
    }

    public void onAdResponse(List<com.noah.adn.tanx.nativereward.b> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        com.noah.adn.tanx.nativereward.b bVar = list.get(0);
        this.k = bVar;
        ITanxFeedAd K = bVar.K();
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), m, "onAdResponse"});
        String creativeId = K.getBidInfo().getCreativeId();
        com.noah.adn.tanx.nativereward.b bVar2 = this.k;
        g a2 = a(bVar2, creativeId, getFinalPrice(bVar2), getRealTimePriceFromSDK(this.k), TanxHelper.b((ITanxAd) K));
        a2.b(1116, G.h("noah_tanx_ad_logo"));
        a2.b(1022, K.getBidInfo().getSessionId());
        String imageUrl = K.getBidInfo().getCreativeItem().getImageUrl();
        int J = this.k.J();
        a2.b(1010, Integer.valueOf(J));
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), m, "ad type: " + K.getAdType() + " , createType: " + J + " , has video: " + F.c(K.getBidInfo().getCreativeItem().getVideo())});
        a2.b(526, Boolean.valueOf(J == 4 || J == 5));
        SdkImgLoader.getInstance().downloadImage(imageUrl, (ImageDownloadListener) null);
        this.k.a(this);
        double realTimePriceDiscount = getRealTimePriceDiscount(this.k);
        a2.b(1022, K.getBidInfo().getSessionId());
        if (realTimePriceDiscount > 0.0d) {
            a2.b(1083, Double.valueOf(realTimePriceDiscount));
        }
        a2.b(1093, Boolean.valueOf(a(((com.noah.sdk.business.adn.d) this).mAdTask)));
        a2.b(1147, f.c(this.k));
        a2.b(1179, this.k.u() ? "1" : "0");
        a2.b(1209, Integer.valueOf(f.f(this.k) ? 1 : 0));
        a2.b(1210, f.a(this.k));
        a2.b(1180, this.k.getPackageName());
        com.noah.adn.tanx.nativereward.b bVar3 = this.k;
        bVar3.c.a(bVar3, ((com.noah.sdk.business.adn.d) this).mAdTask, a2);
        com.noah.adn.tanx.nativereward.b bVar4 = this.k;
        f.a(bVar4.c, bVar4);
        this.k.i = new a();
    }

    public void onAdShow(com.noah.adn.tanx.nativereward.b bVar) {
    }

    public void onApkDownloadFailed(long j, long j2, String str, String str2) {
    }

    public void onApkDownloadFinished(long j, String str, String str2) {
    }

    public void onApkDownloadIdle() {
    }

    public void onError(int i, String str) {
        RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), m, "tanx native reward onError, code: " + i + " , msg: " + str});
    }

    public void onVideoError(com.noah.adn.huichuan.constant.b bVar) {
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        c(false);
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        c(true);
    }

    public void show() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        com.noah.adn.tanx.nativereward.b bVar = this.k;
        if (bVar != null) {
            Context context = getContext();
            TanxAdView m2 = m();
            this.l = m2;
            if (!bVar.a(context, m2)) {
                ((com.noah.sdk.business.adn.d) this).mAdTask.a(120, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
                return;
            }
            com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
            if (aVar != null) {
                aVar.O();
                return;
            }
            return;
        }
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(119, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public final void c(boolean z) {
        com.noah.adn.tanx.nativereward.b bVar = this.k;
        if (bVar == null || bVar.K() == null) {
            return;
        }
        ITanxFeedAd K = this.k.K();
        ITanxRequestLoader a2 = this.j.a();
        if (a2 != null) {
            ArrayList arrayList = new ArrayList();
            K.getBiddingInfo().setBidResult(z);
            arrayList.add(K);
            a2.biddingResult(arrayList, new d());
        }
    }

    public k i() {
        com.noah.adn.tanx.nativereward.b bVar = this.k;
        if (bVar != null) {
            return bVar.c;
        }
        return null;
    }

    public TanxAdView m() {
        b bVar = new b(((com.noah.sdk.business.adn.d) this).mContext);
        Activity activity = getActivity();
        com.noah.adn.tanx.nativereward.b bVar2 = this.k;
        ITanxFeedAd K = bVar2 != null ? bVar2.K() : null;
        if (activity != null && K != null) {
            K.bindFeedAdView(bVar, new ArrayList(), (View) null, new c());
        }
        return bVar;
    }

    public void onAdClick(com.noah.adn.tanx.nativereward.b bVar, int i) {
        RunLog.i(m, "onAdClicked", new Object[0]);
        ((BaseHcRewardedAdn) this).g = true;
        if (this.k == null || this.l == null) {
            return;
        }
        com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) this).mAdAdapter;
        if (aVar != null) {
            aVar.c(i, -1);
        }
        ITanxFeedAd K = this.k.K();
        if (K != null) {
            K.click(this.l);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ITanxFeedInteractionListener {
        public c() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdClicked(TanxAdView tanxAdView, ITanxFeedAd iTanxFeedAd) {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.getSlotKey(), TanxNativeRewardedVideoAdn.m, "tanx native reward ad click"});
            ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdnInfo.F()});
            TanxNativeRewardedVideoAdn tanxNativeRewardedVideoAdn = TanxNativeRewardedVideoAdn.this;
            tanxNativeRewardedVideoAdn.sendClickCallBack(((com.noah.sdk.business.adn.d) tanxNativeRewardedVideoAdn).mAdAdapter);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onClickCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onExposureCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        public void onAdClose() {
            RunLog.i(TanxNativeRewardedVideoAdn.m, "tanx native reward ad closed", new Object[0]);
        }

        public void onAdDislike() {
            RunLog.i(TanxNativeRewardedVideoAdn.m, "tanx native reward ad dislike clicked", new Object[0]);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdShow(ITanxFeedAd iTanxFeedAd) {
            ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.getSlotKey(), TanxNativeRewardedVideoAdn.m, "tanx native reward ad show"});
            TanxNativeRewardedVideoAdn tanxNativeRewardedVideoAdn = TanxNativeRewardedVideoAdn.this;
            tanxNativeRewardedVideoAdn.sendShowCallBack(((com.noah.sdk.business.adn.d) tanxNativeRewardedVideoAdn).mAdAdapter);
            TanxNativeRewardedVideoAdn tanxNativeRewardedVideoAdn2 = TanxNativeRewardedVideoAdn.this;
            tanxNativeRewardedVideoAdn2.sendAdEventCallBack(((com.noah.sdk.business.adn.d) tanxNativeRewardedVideoAdn2).mAdAdapter, 1, null);
            K.a().x(((com.noah.sdk.business.adn.d) TanxNativeRewardedVideoAdn.this).mAdTask.getSlotKey());
        }
    }
}
