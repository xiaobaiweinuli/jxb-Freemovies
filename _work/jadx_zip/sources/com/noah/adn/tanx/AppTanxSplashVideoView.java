package com.noah.adn.tanx;

import android.content.Context;
import android.view.View;
import com.alimm.tanx.core.TanxCoreManager;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoAdListener;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedVideoPlayer;
import com.alimm.tanx.core.request.TanxPlayerError;
import com.alimm.tanx.core.view.player.VideoScaleMode;
import com.alimm.tanx.core.view.player.core.ITanxPlayer;
import com.alimm.tanx.core.view.player.core.OnVideoStateChangeListener;
import com.alimm.tanx.core.view.player.core.PlayerState;
import com.alimm.tanx.core.view.player.ui.TanxPlayerView;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class AppTanxSplashVideoView implements ITanxFeedVideoPlayer {
    private Context mContext;
    private String mVideoUrl;
    private TanxPlayerView mVideoView;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements OnVideoStateChangeListener {
        public final /* synthetic */ ITanxFeedVideoAdListener a;

        public a(ITanxFeedVideoAdListener iTanxFeedVideoAdListener) {
            this.a = iTanxFeedVideoAdListener;
        }

        public void onStateChange(ITanxPlayer iTanxPlayer, PlayerState playerState) {
            if (playerState == PlayerState.PREPARED) {
                this.a.onVideoLoad((ITanxFeedAd) null);
                return;
            }
            if (playerState == PlayerState.STARTED) {
                this.a.onVideoAdStartPlay((ITanxFeedAd) null);
                return;
            }
            if (playerState == PlayerState.PAUSED) {
                this.a.onVideoAdPaused((ITanxFeedAd) null);
                return;
            }
            if (playerState != PlayerState.COMPLETED && playerState != PlayerState.END) {
                if (playerState == PlayerState.ERROR) {
                    this.a.onVideoError((TanxPlayerError) null);
                    return;
                }
                return;
            }
            this.a.onVideoComplete();
        }
    }

    public AppTanxSplashVideoView(Context context, String str) {
        this.mContext = context;
        this.mVideoUrl = str;
    }

    public void destroy() {
        this.mVideoView.release();
    }

    public View getVideoAdView(ITanxFeedVideoAdListener iTanxFeedVideoAdListener) {
        this.mVideoView = new TanxPlayerView(this.mContext);
        this.mVideoView.setTanxPlayer(TanxCoreManager.getInstance().getTanxCoreInstanceConfig().getTanxPlayer().create());
        this.mVideoView.setDataSource(this.mVideoUrl);
        this.mVideoView.mute();
        this.mVideoView.setVideoScaleMode(VideoScaleMode.CENTER_CROP);
        this.mVideoView.setOnVideoStateChangeListener(new a(iTanxFeedVideoAdListener));
        this.mVideoView.prepare();
        return this.mVideoView;
    }

    public boolean isMute() {
        return true;
    }

    public boolean isPlaying() {
        return this.mVideoView.isPlaying();
    }

    public void mute() {
        this.mVideoView.mute();
    }

    public void pause() {
        this.mVideoView.pause();
    }

    public void play() {
        this.mVideoView.mute();
        this.mVideoView.start();
    }

    public void replay() {
        this.mVideoView.replay();
    }

    public void resumeVolume() {
        this.mVideoView.resumeVolume();
    }

    public void setVolume(int i) {
        this.mVideoView.setVolume(i);
    }
}
