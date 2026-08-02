package com.noah.adn.tencent;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.MediaView;
import com.qq.e.ads.nativ.NativeADEventListener;
import com.qq.e.ads.nativ.NativeADMediaListener;
import com.qq.e.ads.nativ.NativeUnifiedADAppMiitInfo;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.ads.nativ.widget.NativeAdContainer;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public abstract class d implements NativeUnifiedADData {
    public JSONObject c;

    public d(JSONObject jSONObject) {
        this.c = jSONObject.optJSONObject("data");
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
    }

    public void destroy() {
    }

    public boolean equalsAdData(NativeUnifiedADData nativeUnifiedADData) {
        return false;
    }

    public int getAdPatternType() {
        return 0;
    }

    public String getApkInfoUrl() {
        return null;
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
        return 0;
    }

    public String getCTAText() {
        return null;
    }

    public String getDesc() {
        return null;
    }

    public long getDownloadCount() {
        return 0L;
    }

    public int getECPM() {
        return 0;
    }

    public String getECPMLevel() {
        return null;
    }

    public String getIconUrl() {
        return null;
    }

    public List<String> getImgList() {
        return null;
    }

    public String getImgUrl() {
        return null;
    }

    public int getPictureHeight() {
        return 0;
    }

    public int getPictureWidth() {
        return 0;
    }

    public int getProgress() {
        return 0;
    }

    public String getTitle() {
        return null;
    }

    public int getVideoCurrentPosition() {
        return 0;
    }

    public int getVideoDuration() {
        return 0;
    }

    public boolean isAppAd() {
        return false;
    }

    public boolean isWeChatCanvasAd() {
        return false;
    }

    public void negativeFeedback() {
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
    }

    public void sendWinNotification(int i) {
    }

    public void setDownloadConfirmListener(DownloadConfirmListener downloadConfirmListener) {
    }

    public void setNativeAdEventListener(NativeADEventListener nativeADEventListener) {
    }

    public void setVideoMute(boolean z) {
    }

    public void startVideo() {
    }

    public void stopVideo() {
    }
}
