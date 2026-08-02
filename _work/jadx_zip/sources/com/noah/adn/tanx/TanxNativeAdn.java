package com.noah.adn.tanx;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alimm.tanx.core.TanxCoreSdk;
import com.alimm.tanx.core.ad.ad.feed.FeedVideoPlayer;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedInteractionListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoAdListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoPlayer;
import com.alimm.tanx.core.ad.ad.reward.model.VideoParam;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.alimm.tanx.core.request.TanxPlayerError;
import com.alimm.tanx.core.utils.PlayerListManager;
import com.alimm.tanx.core.utils.VideoCacheManager;
import com.alimm.tanx.core.view.player.cache.PreloadManager;
import com.noah.api.AdError;
import com.noah.api.BitmapOption;
import com.noah.baseutil.F;
import com.noah.baseutil.k;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.util.G;
import com.noah.sdk.util.v;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxNativeAdn extends l<ITanxFeedAd> {
    private static final String TAG = "TanxNativeAdn";
    private boolean mIsVideoPlaying;
    private Map<com.noah.sdk.business.adn.adapter.a, ITanxFeedVideoPlayer> mTanxVideoViewMap;
    private Map<com.noah.sdk.business.adn.adapter.a, View> mVideoViewMap;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ ViewGroup c;

        public a(ViewGroup viewGroup) {
            this.c = viewGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.c.callOnClick();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ITanxFeedVideoAdListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public b(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public View onCustomLoadingIcon() {
            FrameLayout frameLayout = new FrameLayout(((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mContext);
            LayoutInflater.from(((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mContext).inflate(G.l("noah_adn_loading_layout"), frameLayout);
            return frameLayout;
        }

        public View onCustomPlayIcon() {
            FrameLayout frameLayout = new FrameLayout(((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mContext);
            if (!((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdTask.getRequestInfo().hideVideoPlayBtn) {
                ImageView imageView = new ImageView(((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mContext);
                imageView.setImageDrawable(G.h("noah_adn_player_start"));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.noah.sdk.util.h.a(TanxNativeAdn.this.getContext(), 60.0f), com.noah.sdk.util.h.a(TanxNativeAdn.this.getContext(), 60.0f));
                layoutParams.gravity = 17;
                frameLayout.addView(imageView, layoutParams);
            }
            return frameLayout;
        }

        public void onError(TanxError tanxError) {
            TanxNativeAdn.this.onVideoError(this.a, tanxError.getCode(), tanxError.getCode());
        }

        public void onProgressUpdate(long j, long j2) {
            TanxNativeAdn.this.onVideoProgressChange(this.a, (j2 - j) * 1000, j2 * 1000);
        }

        public void onVideoAdPaused(ITanxFeedAd iTanxFeedAd) {
            TanxNativeAdn.this.onVideoPause(this.a);
            TanxNativeAdn.this.mIsVideoPlaying = false;
        }

        public void onVideoAdStartPlay(ITanxFeedAd iTanxFeedAd) {
            TanxNativeAdn.this.onVideoPlay(this.a);
            TanxNativeAdn.this.mIsVideoPlaying = true;
        }

        public void onVideoComplete() {
            TanxNativeAdn.this.onVideoCompletion(this.a);
            TanxNativeAdn.this.mIsVideoPlaying = false;
        }

        public void onVideoError(TanxPlayerError tanxPlayerError) {
            TanxNativeAdn.this.onVideoError(this.a, tanxPlayerError.getCode(), tanxPlayerError.getCode());
        }

        public void onVideoLoad(ITanxFeedAd iTanxFeedAd) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c extends l.u {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.f g;
        public final /* synthetic */ com.noah.sdk.player.b h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.noah.sdk.business.adn.adapter.f fVar, com.noah.sdk.player.b bVar, com.noah.sdk.business.adn.adapter.f fVar2, com.noah.sdk.player.b bVar2) {
            super(fVar, bVar);
            this.g = fVar2;
            this.h = bVar2;
        }

        public boolean b(int i, int i2) {
            boolean b = super.b(i, i2);
            TanxNativeAdn.this.sendAdEventCallBack(this.g, 4, null);
            return b;
        }

        public void d() {
            super.d();
            long currentPosition = this.h.getCurrentPosition();
            long duration = this.h.getDuration();
            TanxNativeAdn.this.sendAdEventCallBack(this.g, 2, Float.valueOf(duration > 0 ? (((float) currentPosition) * 1.0f) / ((float) duration) : 0.0f));
        }

        public void e() {
            TanxNativeAdn.this.hideCustomPlayerCover(this.g);
            super.e();
            TanxNativeAdn.this.sendAdEventCallBack(this.g, 1, null);
        }

        public void onCompletion() {
            TanxNativeAdn.this.hideCustomPlayerCover(this.g);
            super.onCompletion();
            TanxNativeAdn.this.sendAdEventCallBack(this.g, 4, null);
        }

        public void onPause() {
            super.onPause();
            TanxNativeAdn.this.sendAdEventCallBack(this.g, 8, null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements ITanxRequestLoader.OnBiddingListener<ITanxFeedAd> {
        public e() {
        }

        public void onResult(List<ITanxFeedAd> list) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class f extends WebView {
        public f(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class g implements ITanxRequestLoader.ITanxRequestListener<ITanxFeedAd> {
        public final SoftReference<b.d<ITanxFeedAd>> a;
        public final SoftReference<com.noah.sdk.business.config.server.a> b;

        public g(com.noah.sdk.business.config.server.a aVar, b.d<ITanxFeedAd> dVar) {
            this.a = new SoftReference<>(dVar);
            this.b = new SoftReference<>(aVar);
        }

        public void onError(TanxError tanxError) {
            try {
                com.noah.sdk.business.config.server.a aVar = this.b.get();
                b.d<ITanxFeedAd> dVar = this.a.get();
                if (aVar == null || dVar == null) {
                    return;
                }
                dVar.d.a(new AdError(tanxError.getCode(), tanxError.getMessage()));
                this.a.clear();
                this.b.clear();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onSuccess(List<ITanxFeedAd> list) {
            try {
                com.noah.sdk.business.config.server.a aVar = this.b.get();
                b.d<ITanxFeedAd> dVar = this.a.get();
                if (aVar == null || dVar == null) {
                    return;
                }
                dVar.d.onAdLoaded(list);
                this.a.clear();
                this.b.clear();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onTimeOut() {
            try {
                onError(new TanxError("", -1, "tanx timeout"));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class h extends FrameLayout {
        public com.noah.sdk.business.adn.adapter.a c;

        public h(Context context, com.noah.sdk.business.adn.adapter.a aVar) {
            super(context);
            this.c = aVar;
            List n0 = aVar.m().n0();
            if (n0 == null || n0.size() <= 0) {
                return;
            }
            com.noah.sdk.business.render.view.c cVar = new com.noah.sdk.business.render.view.c(context, n0, ((Image) n0.get(0)).getWidth(), ((Image) n0.get(0)).getHeight());
            cVar.render(((Image) n0.get(0)).getVerticalTypeDisplayRate(), aVar.m().p0(), 0, (BitmapOption) null);
            addView(cVar);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (!this.c.f().getRequestInfo().enableVideoClickPlayPause) {
                return false;
            }
            if (TanxNativeAdn.this.mVideoViewMap.size() == 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                TanxNativeAdn tanxNativeAdn = TanxNativeAdn.this;
                if (tanxNativeAdn.mIsVideoPlaying) {
                    tanxNativeAdn.pause(this.c, null);
                } else {
                    tanxNativeAdn.play(this.c, null);
                }
            }
            return true;
        }
    }

    public TanxNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.mTanxVideoViewMap = new HashMap();
        this.mVideoViewMap = new HashMap();
        TanxHelper.a(cVar.c(), aVar);
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    private com.noah.sdk.player.b createCustomizeVideoView(com.noah.sdk.business.adn.adapter.a aVar) {
        Image image;
        if (!(aVar instanceof com.noah.sdk.business.adn.adapter.f)) {
            return null;
        }
        com.noah.sdk.business.adn.adapter.f fVar = (com.noah.sdk.business.adn.adapter.f) aVar;
        ITanxFeedAd iTanxFeedAd = (ITanxFeedAd) ((l) this).mNativeAdMap.get(aVar);
        if (iTanxFeedAd == null) {
            return null;
        }
        String creativeVideoPath = iTanxFeedAd.getBidInfo() == null ? null : iTanxFeedAd.getBidInfo().getCreativeVideoPath();
        if (F.b(creativeVideoPath)) {
            RunLog.i("Noah-Ad", ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey() + " " + ((com.noah.sdk.business.adn.d) this).mAdnInfo.F() + " qumeng customize video url is empty", new Object[0]);
            return null;
        }
        List n0 = aVar.m().n0();
        Image image2 = new Image("", 0, 0);
        if (!k.a(n0) && (image = (Image) n0.get(0)) != null) {
            image2 = image;
        }
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(getCustomMediaViewParams(fVar, creativeVideoPath, image2));
        bVar.setVideoEventListener(new c(fVar, bVar, fVar, bVar));
        return bVar;
    }

    private View createImgMediaView(com.noah.sdk.business.adn.adapter.a aVar, ITanxFeedAd iTanxFeedAd) {
        ViewGroup createImageLayout = createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, aVar.m().n0(), aVar);
        if (aVar.f().c().e().b(aVar.f().getSlotKey(), "tanx_webview_mask", 0) == 1) {
            f fVar = new f(((com.noah.sdk.business.adn.d) this).mContext);
            fVar.getSettings().setLoadWithOverviewMode(true);
            fVar.getSettings().setUseWideViewPort(true);
            fVar.getSettings().setJavaScriptEnabled(true);
            fVar.setBackgroundColor(0);
            fVar.setWebViewClient(new WebViewClient());
            fVar.setWebChromeClient(new WebChromeClient());
            fVar.loadUrl(iTanxFeedAd.getBidInfo().getTemplateConf().getRenderUrl());
            createImageLayout.addView(fVar, -1, -1);
        }
        return createImageLayout;
    }

    public u createEnityRecyle() {
        return null;
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        String str;
        ITanxFeedAd iTanxFeedAd = (ITanxFeedAd) ((l) this).mNativeAdMap.get(aVar);
        String str2 = null;
        if (iTanxFeedAd != null && VideoCacheManager.mCachedVideoMap.containsValue(iTanxFeedAd)) {
            for (Map.Entry entry : VideoCacheManager.mCachedVideoMap.entrySet()) {
                if (entry.getValue() == iTanxFeedAd) {
                    str = (String) entry.getKey();
                    break;
                }
            }
        }
        str = null;
        VideoCacheManager.mCachedVideoMap.remove(str);
        if (iTanxFeedAd != null) {
            ITanxFeedVideoPlayer iTanxVideoView = iTanxFeedAd.getITanxVideoView(((com.noah.sdk.business.adn.d) this).mContext);
            if ((iTanxVideoView instanceof FeedVideoPlayer) && PlayerListManager.mPlayerMap.containsValue(iTanxVideoView)) {
                Iterator it = PlayerListManager.mPlayerMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry2 = (Map.Entry) it.next();
                    if (entry2.getValue() == iTanxVideoView) {
                        str2 = (String) entry2.getKey();
                        break;
                    }
                }
            }
        }
        PlayerListManager.mPlayerMap.remove(str2);
        this.mTanxVideoViewMap.remove(aVar);
        this.mVideoViewMap.remove(aVar);
        ((l) this).mCustomVideoViewMap.remove(aVar);
        PreloadManager.getInstance(((com.noah.sdk.business.adn.d) this).mContext).removeAllPreloadTask();
        super.destroy(aVar);
    }

    public void fetchAd(b.d<ITanxFeedAd> dVar) {
        boolean z;
        boolean z2;
        ITanxRequestLoader createRequestLoader = TanxCoreSdk.getSDKManager().createRequestLoader(((com.noah.sdk.business.adn.d) this).mContext);
        if (createRequestLoader == null) {
            dVar.d.a(new AdError(-1, "tanx create request loader null"));
            return;
        }
        int autoPlayType = getAutoPlayType();
        if (autoPlayType == 1) {
            z = false;
            z2 = true;
        } else if (autoPlayType == 2 ? !v.g() : autoPlayType != 4) {
            z2 = false;
            z = false;
        } else {
            z2 = false;
            z = true;
        }
        createRequestLoader.request(new TanxAdSlot.Builder().adCount(dVar.a).pid(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).adType(2).setCacheUnderWifi(((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableCacheUnderWifi).setIsCustomPlayer(true).setPlayUnderWifi(z2).setNotAutoPlay(z).setVideoParam(new VideoParam(((l) this).mVideoMute, false)).build(), new g(((com.noah.sdk.business.adn.d) this).mAdnInfo, dVar));
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        return super.getAdChoicesView(aVar);
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        TanxAdView tanxAdView = new TanxAdView(((com.noah.sdk.business.adn.d) this).mContext);
        Activity activity = getActivity();
        ITanxFeedAd iTanxFeedAd = (ITanxFeedAd) ((l) this).mNativeAdMap.get(aVar);
        if (activity != null && iTanxFeedAd != null && aVar != null) {
            iTanxFeedAd.bindFeedAdView(tanxAdView, new ArrayList(), (View) null, new d(aVar));
        }
        return tanxAdView;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        View createCustomizeVideoView;
        try {
            RunLog.d(TAG, "tanx native ad get media view", new Object[0]);
            ITanxFeedAd iTanxFeedAd = (ITanxFeedAd) ((l) this).mNativeAdMap.get(aVar);
            if (aVar == null || iTanxFeedAd == null) {
                return null;
            }
            if (aVar.m().c4()) {
                h hVar = new h(((com.noah.sdk.business.adn.d) this).mContext, aVar);
                if (iTanxFeedAd.getBidInfo() != null && F.c(iTanxFeedAd.getBidInfo().getCreativeVideoPath()) && (createCustomizeVideoView = createCustomizeVideoView(aVar)) != null) {
                    ((l) this).mCustomVideoViewMap.put(aVar, createCustomizeVideoView);
                    if (createCustomizeVideoView.getParent() instanceof ViewGroup) {
                        ((ViewGroup) createCustomizeVideoView.getParent()).removeView(createCustomizeVideoView);
                    }
                    hVar.addView(createCustomizeVideoView);
                    com.noah.sdk.stats.wa.g.b(aVar, true);
                    return hVar;
                }
                ITanxFeedVideoPlayer iTanxVideoView = iTanxFeedAd.getITanxVideoView(((com.noah.sdk.business.adn.d) this).mContext);
                View videoAdView = iTanxVideoView.getVideoAdView(new b(aVar));
                if (videoAdView == null) {
                    return createImgMediaView(aVar, iTanxFeedAd);
                }
                this.mTanxVideoViewMap.put(aVar, iTanxVideoView);
                this.mVideoViewMap.put(aVar, videoAdView);
                if (videoAdView.getParent() instanceof ViewGroup) {
                    ((ViewGroup) videoAdView.getParent()).removeView(videoAdView);
                }
                hVar.addView(videoAdView);
                com.noah.sdk.stats.wa.g.b(aVar, false);
                return hVar;
            }
            return createImgMediaView(aVar, iTanxFeedAd);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof ITanxFeedAd)) {
            return -1.0d;
        }
        RunLog.d(TAG, "tanx get realtime price from sdk", new Object[0]);
        return ((ITanxFeedAd) obj).getBiddingInfo().getAdPrice();
    }

    public void onAdResponse(List<ITanxFeedAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (ITanxFeedAd iTanxFeedAd : list) {
            com.noah.sdk.business.ad.g buildProduct = buildProduct(iTanxFeedAd);
            com.noah.adn.tanx.c cVar = new com.noah.adn.tanx.c(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
            ((l) this).mNativeAdMap.put(cVar, iTanxFeedAd);
            ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(cVar);
            if (!buildProduct.c4() && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                preDownloadImagesIfEnable(buildProduct.n0());
            }
        }
    }

    public void pause(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        super.pause(aVar, view);
        ITanxFeedVideoPlayer iTanxFeedVideoPlayer = this.mTanxVideoViewMap.get(aVar);
        if (iTanxFeedVideoPlayer != null) {
            Log.d(TAG, "pauseVideo");
            iTanxFeedVideoPlayer.pause();
        }
    }

    public boolean play(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        boolean play = super.play(aVar, view);
        if (play) {
            return play;
        }
        ITanxFeedVideoPlayer iTanxFeedVideoPlayer = this.mTanxVideoViewMap.get(aVar);
        if (iTanxFeedVideoPlayer == null) {
            return false;
        }
        Log.d(TAG, "startVideo");
        iTanxFeedVideoPlayer.play();
        return true;
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new a(viewGroup));
        }
    }

    public void replay(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        super.replay(aVar, view);
        ITanxFeedVideoPlayer iTanxFeedVideoPlayer = this.mTanxVideoViewMap.get(aVar);
        if (iTanxFeedVideoPlayer != null) {
            Log.d(TAG, "replayVideo");
            iTanxFeedVideoPlayer.replay();
        } else {
            super.replay(aVar, view);
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        ITanxRequestLoader createRequestLoader;
        ITanxFeedAd iTanxFeedAd = (ITanxFeedAd) ((l) this).mNativeAdMap.get(aVar);
        if (iTanxFeedAd == null || (createRequestLoader = TanxCoreSdk.getSDKManager().createRequestLoader(getContext())) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        iTanxFeedAd.getBiddingInfo().setBidResult(false);
        arrayList.add(iTanxFeedAd);
        createRequestLoader.biddingResult(arrayList, new e());
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements ITanxFeedInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public d(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdClicked(TanxAdView tanxAdView, ITanxFeedAd iTanxFeedAd) {
            ((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdnInfo.F()});
            TanxNativeAdn.this.sendClickCallBack(this.a);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onClickCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onExposureCommitSuccess(ITanxFeedAd iTanxFeedAd) {
        }

        public void onAdClose() {
            RunLog.i(TanxNativeAdn.TAG, "tanx native ad closed", new Object[0]);
        }

        public void onAdDislike() {
            RunLog.i(TanxNativeAdn.TAG, "tanx native ad dislike clicked", new Object[0]);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdShow(ITanxFeedAd iTanxFeedAd) {
            ((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) TanxNativeAdn.this).mAdnInfo.F()});
            TanxNativeAdn.this.sendShowCallBack(this.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.noah.sdk.business.ad.g buildProduct(com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd r12) {
        /*
            r11 = this;
            com.noah.sdk.business.ad.g r0 = super.buildProduct(r12)
            com.alimm.tanx.core.ad.bean.BidInfo r1 = r12.getBidInfo()
            com.alimm.tanx.core.ad.bean.CreativeItem r1 = r1.getCreativeItem()
            java.lang.String r1 = r1.getTitle()
            r2 = 101(0x65, float:1.42E-43)
            r0.b(r2, r1)
            com.alimm.tanx.core.ad.bean.BidInfo r1 = r12.getBidInfo()
            com.alimm.tanx.core.ad.bean.CreativeItem r1 = r1.getCreativeItem()
            java.lang.String r1 = r1.getAdvName()
            r2 = 100
            r0.b(r2, r1)
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 401(0x191, float:5.62E-43)
            r0.b(r2, r1)
            r1 = 1012(0x3f4, float:1.418E-42)
            r2 = 0
            r0.b(r1, r2)
            java.lang.String r1 = com.noah.adn.tanx.TanxHelper.a(r12)
            r2 = 1021(0x3fd, float:1.431E-42)
            r0.b(r2, r1)
            com.alimm.tanx.core.ad.bean.BidInfo r1 = r12.getBidInfo()
            java.lang.String r1 = r1.getCreativeId()
            r2 = 1049(0x419, float:1.47E-42)
            r0.b(r2, r1)
            java.lang.String r1 = r11.getSlotKey()
            r2 = 0
            java.lang.String r1 = com.noah.sdk.business.ad.c.a(r1, r2)
            r3 = 102(0x66, float:1.43E-43)
            r0.b(r3, r1)
            com.alimm.tanx.core.ad.bean.BidInfo r1 = r12.getBidInfo()
            java.lang.String r1 = r1.getSessionId()
            r3 = 1022(0x3fe, float:1.432E-42)
            r0.b(r3, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.alimm.tanx.core.ad.bean.BidInfo r3 = r12.getBidInfo()
            com.alimm.tanx.core.ad.bean.CreativeItem r3 = r3.getCreativeItem()
            java.lang.String r5 = r3.getImageUrl()
            com.alimm.tanx.core.ad.bean.BidInfo r3 = r12.getBidInfo()
            com.alimm.tanx.core.ad.bean.CreativeItem r3 = r3.getCreativeItem()
            java.lang.String r3 = r3.getImageWidth()
            r4 = 16
            int r6 = com.noah.baseutil.F.a(r3, r4)
            com.alimm.tanx.core.ad.bean.BidInfo r3 = r12.getBidInfo()
            com.alimm.tanx.core.ad.bean.CreativeItem r3 = r3.getCreativeItem()
            java.lang.String r3 = r3.getImageHeight()
            r4 = 9
            int r7 = com.noah.baseutil.F.a(r3, r4)
            int r3 = r0.p0()
            r10 = 1
            if (r3 != r4) goto Laf
            com.noah.common.Image r3 = new com.noah.common.Image
            r8 = 4603241769126068224(0x3fe2000000000000, double:0.5625)
            r4 = r3
            r4.<init>(r5, r6, r7, r8)
            r1.add(r3)
            goto Le2
        Laf:
            if (r3 != r10) goto Lc0
            com.noah.common.Image r3 = new com.noah.common.Image
            r8 = 4610685218510194460(0x3ffc71c71c71c71c, double:1.7777777777777777)
            r4 = r3
            r4.<init>(r5, r6, r7, r8)
            r1.add(r3)
            goto Le2
        Lc0:
            r4 = 4
            if (r3 != r4) goto Ld3
            com.noah.common.Image r3 = new com.noah.common.Image
            r8 = 4610685218510194460(0x3ffc71c71c71c71c, double:1.7777777777777777)
            r4 = r3
            r4.<init>(r5, r6, r7, r8)
            r1.add(r3)
        Ld1:
            r3 = r10
            goto Le3
        Ld3:
            r4 = 5
            if (r3 != r4) goto Le2
            com.noah.common.Image r3 = new com.noah.common.Image
            r8 = 4603241769126068224(0x3fe2000000000000, double:0.5625)
            r4 = r3
            r4.<init>(r5, r6, r7, r8)
            r1.add(r3)
            goto Ld1
        Le2:
            r3 = r2
        Le3:
            r4 = 301(0x12d, float:4.22E-43)
            r0.b(r4, r1)
            boolean r1 = r11.configUseVideoAdAsImageAd()
            if (r1 != 0) goto Lf1
            if (r3 == 0) goto Lf1
            r2 = r10
        Lf1:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r2 = 526(0x20e, float:7.37E-43)
            r0.b(r2, r1)
            com.alimm.tanx.core.ad.bean.BidInfo r12 = r12.getBidInfo()
            java.lang.String r12 = r12.getCreativeVideoPath()
            boolean r1 = com.noah.baseutil.F.c(r12)
            if (r1 == 0) goto L10d
            r1 = 1117(0x45d, float:1.565E-42)
            r0.b(r1, r12)
        L10d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tanx.TanxNativeAdn.buildProduct(com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd):com.noah.sdk.business.ad.g");
    }

    public int getCreateTypeFromAdn(ITanxFeedAd iTanxFeedAd) {
        if (iTanxFeedAd != null) {
            return TanxHelper.a(iTanxFeedAd, configUseVideoAdAsImageAd());
        }
        return -1;
    }
}
