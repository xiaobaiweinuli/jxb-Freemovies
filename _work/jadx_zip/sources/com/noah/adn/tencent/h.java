package com.noah.adn.tencent;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.noah.baseutil.F;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.CustomizeVideo;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.ads.nativ.NativeExpressMediaListener;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.ads.rewardvideo.ServerSideVerificationOptions;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.listeners.ADRewardListener;
import com.qq.e.comm.listeners.NegativeFeedbackListener;
import com.qq.e.comm.util.AdError;
import java.util.List;
import java.util.Map;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class h implements NativeUnifiedADData {
    public final NativeExpressADView c;
    public NativeADEventListener d;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements NativeExpressMediaListener {
        public final /* synthetic */ NativeADMediaListener a;

        public a(NativeADMediaListener nativeADMediaListener) {
            this.a = nativeADMediaListener;
        }

        public void onVideoCached(NativeExpressADView nativeExpressADView) {
            this.a.onVideoReady();
        }

        public void onVideoComplete(NativeExpressADView nativeExpressADView) {
            this.a.onVideoCompleted();
        }

        public void onVideoError(NativeExpressADView nativeExpressADView, AdError adError) {
            this.a.onVideoError(adError);
        }

        public void onVideoInit(NativeExpressADView nativeExpressADView) {
            this.a.onVideoInit();
        }

        public void onVideoLoading(NativeExpressADView nativeExpressADView) {
            this.a.onVideoLoading();
        }

        public void onVideoPageClose(NativeExpressADView nativeExpressADView) {
        }

        public void onVideoPageOpen(NativeExpressADView nativeExpressADView) {
        }

        public void onVideoPause(NativeExpressADView nativeExpressADView) {
            this.a.onVideoPause();
        }

        public void onVideoReady(NativeExpressADView nativeExpressADView, long j) {
            this.a.onVideoReady();
        }

        public void onVideoStart(NativeExpressADView nativeExpressADView) {
            this.a.onVideoStart();
        }
    }

    public h(NativeExpressADView nativeExpressADView) {
        this.c = nativeExpressADView;
    }

    public View a() {
        return this.c;
    }

    public void b() {
        NativeADEventListener nativeADEventListener = this.d;
        if (nativeADEventListener != null) {
            nativeADEventListener.onADClicked();
        }
    }

    public void bindAdToCustomVideo(ViewGroup viewGroup, Context context, List<View> list, List<View> list2) {
    }

    public void bindAdToView(Context context, NativeAdContainer nativeAdContainer, FrameLayout.LayoutParams layoutParams, List<View> list) {
    }

    public void bindAdToView(Context context, NativeAdContainer nativeAdContainer, FrameLayout.LayoutParams layoutParams, List<View> list, List<View> list2) {
    }

    public void bindCTAViews(List<View> list) {
    }

    public void bindImageViews(List<ImageView> list, int i) {
    }

    public void bindImageViews(List<ImageView> list, byte[] bArr) {
    }

    public void bindMediaView(MediaView mediaView, VideoOption videoOption, NativeADMediaListener nativeADMediaListener) {
        this.c.setMediaListener(new a(nativeADMediaListener));
    }

    public void c() {
        NativeADEventListener nativeADEventListener = this.d;
        if (nativeADEventListener != null) {
            nativeADEventListener.onADExposed();
        }
    }

    public void destroy() {
        this.c.destroy();
        this.d = null;
    }

    public boolean equalsAdData(NativeUnifiedADData nativeUnifiedADData) {
        return false;
    }

    public int getAdPatternType() {
        return 2;
    }

    public String getApkInfoUrl() {
        return this.c.getApkInfoUrl();
    }

    public NativeUnifiedADAppMiitInfo getAppMiitInfo() {
        return null;
    }

    public double getAppPrice() {
        return 0.0d;
    }

    public int getAppScore() {
        return 0;
    }

    public int getAppStatus() {
        return -1;
    }

    public String getButtonText() {
        return "查看详情";
    }

    public String getCTAText() {
        return "查看详情";
    }

    public CustomizeVideo getCustomizeVideo() {
        return null;
    }

    public String getDesc() {
        return this.c.getBoundData().getDesc();
    }

    public long getDownloadCount() {
        return 0L;
    }

    public int getECPM() {
        return this.c.getBoundData().getECPM();
    }

    public String getECPMLevel() {
        return this.c.getBoundData().getECPMLevel();
    }

    public Map<String, Object> getExtraInfo() {
        return this.c.getBoundData().getExtraInfo();
    }

    public String getIconUrl() {
        return null;
    }

    public List<String> getImgList() {
        return null;
    }

    public String getImgUrl() {
        return "tencent-express-default";
    }

    public int getPictureHeight() {
        return 9;
    }

    public int getPictureWidth() {
        return 16;
    }

    public int getProgress() {
        return 0;
    }

    public String getTitle() {
        return this.c.getBoundData().getTitle();
    }

    public int getVideoCurrentPosition() {
        return 0;
    }

    public int getVideoDuration() {
        return this.c.getBoundData().getVideoDuration();
    }

    public boolean isAppAd() {
        return F.c(getApkInfoUrl());
    }

    public boolean isValid() {
        return this.c.isValid();
    }

    public boolean isWeChatCanvasAd() {
        return false;
    }

    public void negativeFeedback() {
        this.c.negativeFeedback();
    }

    public void pauseAppDownload() {
    }

    public void pauseVideo() {
    }

    public void resume() {
    }

    public void resumeAppDownload() {
    }

    public void resumeVideo() {
    }

    public void sendLossNotification(int i, int i2, String str) {
        this.c.sendLossNotification(i, i2, str);
    }

    public void sendWinNotification(int i) {
        this.c.sendWinNotification(i);
    }

    public void setBidECPM(int i) {
        this.c.setBidECPM(i);
    }

    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
        this.c.setDownloadConfirmListener(downloadConfirmListener);
    }

    public void setNativeAdEventListener(NativeADEventListener nativeADEventListener) {
        this.d = nativeADEventListener;
    }

    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.c.setNegativeFeedbackListener(negativeFeedbackListener);
    }

    public void setRewardListener(ADRewardListener aDRewardListener) {
    }

    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
    }

    public void setVideoMute(boolean z) {
    }

    public void startVideo() {
    }

    public void stopVideo() {
    }

    public void sendLossNotification(Map<String, Object> map) {
        this.c.sendLossNotification(map);
    }

    public void sendWinNotification(Map<String, Object> map) {
        this.c.sendWinNotification(map);
    }
}
