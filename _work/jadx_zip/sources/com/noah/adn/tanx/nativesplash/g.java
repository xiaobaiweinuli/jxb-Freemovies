package com.noah.adn.tanx.nativesplash;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoAdListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoPlayer;
import com.alimm.tanx.core.ad.ad.splash.ITanxSplashAd;
import com.alimm.tanx.core.request.TanxError;
import com.alimm.tanx.core.request.TanxPlayerError;
import com.noah.adn.tanx.AppTanxSplashVideoView;
import com.noah.api.BitmapOption;
import com.noah.common.Image;
import com.noah.logger.util.RunLog;
import com.noah.sdk.util.G;
import com.noah.sdk.util.h;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class g extends com.noah.adn.tanx.nativesplash.a<ITanxAd> {
    public static final boolean P = true;
    public static final String Q = "TanxNativeSplashVideo";
    public boolean M;
    public ITanxFeedVideoPlayer N;
    public FrameLayout O;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ITanxFeedVideoAdListener<ITanxFeedAd> {
        public final /* synthetic */ ITanxFeedVideoPlayer a;

        public a(ITanxFeedVideoPlayer iTanxFeedVideoPlayer) {
            this.a = iTanxFeedVideoPlayer;
        }

        public View onCustomLoadingIcon() {
            FrameLayout frameLayout = new FrameLayout(g.this.getContext());
            LayoutInflater.from(g.this.getContext()).inflate(G.l("noah_adn_loading_layout"), frameLayout);
            return frameLayout;
        }

        public View onCustomPlayIcon() {
            return new View(g.this.getContext());
        }

        public void onError(TanxError tanxError) {
            Log.i(g.Q, "onError");
            g.this.t();
        }

        public void onProgressUpdate(long j, long j2) {
            Log.i(g.Q, "onProgressUpdate:" + ((j2 - j) * 1000));
        }

        public void onVideoAdPaused(ITanxFeedAd iTanxFeedAd) {
            Log.i(g.Q, "onVideoAdPaused");
        }

        public void onVideoAdStartPlay(ITanxFeedAd iTanxFeedAd) {
            Log.i(g.Q, "onVideoAdStartPlay");
        }

        public void onVideoComplete() {
            Log.i(g.Q, "onVideoComplete");
            g.this.s();
        }

        public void onVideoError(TanxPlayerError tanxPlayerError) {
            Log.i(g.Q, "onVideoError");
            g.this.t();
        }

        public void onVideoLoad(ITanxFeedAd iTanxFeedAd) {
            Log.i(g.Q, "onVideoLoad");
            this.a.play();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ITanxFeedVideoPlayer iTanxFeedVideoPlayer = g.this.N;
            if (iTanxFeedVideoPlayer != null) {
                iTanxFeedVideoPlayer.mute();
                g.this.N.destroy();
                g.this.N = null;
            }
        }
    }

    public g(Context context, com.noah.sdk.business.engine.c cVar, com.noah.adn.tanx.nativesplash.b bVar) {
        super(context, cVar, bVar);
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public void b() {
        RunLog.d(Q, "doStart", new Object[0]);
        ITanxFeedVideoPlayer iTanxFeedVideoPlayer = this.N;
        if (iTanxFeedVideoPlayer == null) {
            RunLog.d(Q, "doStart: mTanxVideoView is empty", new Object[0]);
            return;
        }
        iTanxFeedVideoPlayer.play();
        this.v = SystemClock.elapsedRealtime();
        n();
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public boolean f() {
        RunLog.d(Q, "stopWhenTimeOut: isTimeOut = " + this.w + ", isVideoCompleted = " + this.M, new Object[0]);
        return this.w && this.M;
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public void k() {
        super.k();
        ITanxFeedVideoPlayer iTanxFeedVideoPlayer = this.N;
        if (iTanxFeedVideoPlayer != null) {
            iTanxFeedVideoPlayer.pause();
        }
    }

    public final void s() {
        RunLog.d(Q, "onVideoCompleted", new Object[0]);
        this.M = true;
        if (f()) {
            this.u.a((c) this.s, SystemClock.elapsedRealtime() - this.v);
        }
    }

    public final void t() {
        RunLog.d(Q, "onVideoError", new Object[0]);
        this.u.a(this.s, 5, "ERROR_PLAY_VIDEO");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.noah.adn.tanx.nativesplash.a
    public void a(Context context) {
        super.a(context);
        this.O = (FrameLayout) findViewById(G.j("noah_native_splash_ad"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.noah.adn.tanx.nativesplash.a
    public void a(ITanxAd iTanxAd, com.noah.sdk.business.adn.adapter.a aVar) {
        ITanxFeedVideoPlayer appTanxSplashVideoView;
        super.a((g) iTanxAd, aVar);
        if (iTanxAd instanceof ITanxFeedAd) {
            appTanxSplashVideoView = ((ITanxFeedAd) iTanxAd).getITanxVideoView(getContext());
        } else {
            appTanxSplashVideoView = iTanxAd instanceof ITanxSplashAd ? new AppTanxSplashVideoView(getContext(), aVar.m().p3()) : null;
        }
        a(appTanxSplashVideoView, aVar);
        a(this.O);
        r();
        q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ITanxFeedVideoPlayer iTanxFeedVideoPlayer, com.noah.sdk.business.adn.adapter.a aVar) {
        View view;
        if (iTanxFeedVideoPlayer != null) {
            view = iTanxFeedVideoPlayer.getVideoAdView(new a(iTanxFeedVideoPlayer));
            this.N = iTanxFeedVideoPlayer;
        } else {
            view = null;
        }
        List n0 = aVar.m().n0();
        int i = this.J.getRequestInfo().requestImageHeight;
        int b2 = h.b(getContext());
        if (n0 != null && n0.size() > 0) {
            Image image = (Image) n0.get(0);
            int width = image.getWidth();
            int height = image.getHeight();
            b2 = Math.max((int) (i * (height != 0 ? (width * 1.0f) / height : 0.5625d)), b2);
            View cVar = new com.noah.sdk.business.render.view.c(getContext(), n0, width, height);
            cVar.render(image.getVerticalTypeDisplayRate(), aVar.m().p0(), 0, (BitmapOption) null);
            this.O.addView(cVar, new FrameLayout.LayoutParams(b2, i));
        }
        if (view != null) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.O.addView(view, new FrameLayout.LayoutParams(b2, i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.noah.adn.tanx.nativesplash.a
    public void a() {
        RunLog.d(Q, "dispose", new Object[0]);
        super.a();
        post(new b());
    }
}
