package com.noah.adn.tencent;

import android.app.Activity;
import com.noah.api.IDownloadConfirmCallBack;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.ThreadManager;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.n;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.ads.rewardvideo.RewardVideoADListener;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentRewardedVideoAdn extends n<RewardVideoAD> {
    public static final String h = "TencentRewardedVideoAdn";
    public RewardVideoAD e;
    public boolean f;
    public Runnable g;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements RewardVideoADListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADClick() {
            try {
                TencentRewardedVideoAdn.this.onClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADClose() {
            try {
                TencentRewardedVideoAdn.this.onAdClose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADExpose() {
            try {
                TencentRewardedVideoAdn.this.onExpose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADLoad() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(TencentRewardedVideoAdn.this.e);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADShow() {
            try {
                TencentRewardedVideoAdn.this.onShow();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onError(AdError adError) {
            int errorCode;
            String errorMsg;
            if (adError == null) {
                errorCode = -1;
                errorMsg = "";
            } else {
                try {
                    errorCode = adError.getErrorCode();
                    errorMsg = adError.getErrorMsg();
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                    return;
                }
            }
            this.a.d.a(new com.noah.api.AdError(errorCode, errorMsg));
        }

        public void onReward(Map<String, Object> map) {
            try {
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdTask.getSlotKey(), TencentRewardedVideoAdn.h, new String[]{"reward onReward"});
                TencentRewardedVideoAdn.this.onAdReward(map);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onVideoCached() {
            try {
                TencentRewardedVideoAdn.this.onAdVideoCached();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onVideoComplete() {
            try {
                TencentRewardedVideoAdn.this.onAdVideoComplete();
            } catch (Throwable th) {
                NHLogger.sendException(th);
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
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdTask.getSlotKey(), TencentRewardedVideoAdn.h, new String[]{"reward onADClose"});
            TencentRewardedVideoAdn tencentRewardedVideoAdn = TencentRewardedVideoAdn.this;
            tencentRewardedVideoAdn.sendCloseCallBack(((com.noah.sdk.business.adn.d) tencentRewardedVideoAdn).mAdAdapter);
            com.noah.sdk.stats.wa.g.c(((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdTask, ((com.noah.sdk.business.adn.d) TencentRewardedVideoAdn.this).mAdAdapter);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements DownloadConfirmListener {
        public final /* synthetic */ IDownloadConfirmListener c;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements IDownloadConfirmCallBack {
            public final /* synthetic */ DownloadConfirmCallBack a;

            public a(DownloadConfirmCallBack downloadConfirmCallBack) {
                this.a = downloadConfirmCallBack;
            }

            public int getTarget() {
                return -1;
            }

            public boolean isClickCta() {
                return false;
            }

            public boolean needMobileNetworkDownloadConfirm() {
                return false;
            }

            public void onCancel() {
                DownloadConfirmCallBack downloadConfirmCallBack = this.a;
                if (downloadConfirmCallBack != null) {
                    downloadConfirmCallBack.onCancel();
                }
            }

            public void onConfirm() {
                DownloadConfirmCallBack downloadConfirmCallBack = this.a;
                if (downloadConfirmCallBack != null) {
                    downloadConfirmCallBack.onConfirm();
                }
            }
        }

        public c(IDownloadConfirmListener iDownloadConfirmListener) {
            this.c = iDownloadConfirmListener;
        }

        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            this.c.onDownloadConfirm(activity, new a(downloadConfirmCallBack));
        }
    }

    public TencentRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.f = true;
        this.g = new b();
        TencentHelper.a(((com.noah.sdk.business.adn.d) this).mContext, cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.e = null;
    }

    public void fetchAd(b.d<RewardVideoAD> dVar) {
        super.fetchAd(dVar);
        RewardVideoAD rewardVideoAD = new RewardVideoAD(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar), !(getAdContext().e().a(getSlotKey(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.i(), "hcsdk_video_play_mutely", 1) == 1));
        this.e = rewardVideoAD;
        rewardVideoAD.loadAD();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof RewardVideoAD)) {
            return -1.0d;
        }
        if (!((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().useGDTECPMInterface && !TencentHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask)) {
            return F.a(((RewardVideoAD) obj).getECPMLevel(), -1.0d);
        }
        return ((RewardVideoAD) obj).getECPM();
    }

    public final void i() {
        ThreadManager.postDelayed(2, this.g, getAdContext().e().a(getSlotKey(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.i(), "tent_show_error_delay", 5000));
    }

    public boolean isReadyForShowImpl() {
        RewardVideoAD rewardVideoAD = this.e;
        return (rewardVideoAD == null || rewardVideoAD.hasShown() || !isValid()) ? false : true;
    }

    public boolean isValid() {
        RewardVideoAD rewardVideoAD = this.e;
        if (rewardVideoAD != null) {
            if (!rewardVideoAD.hasShown()) {
                return this.e.isValid();
            }
            return this.f;
        }
        return super/*com.noah.sdk.business.adn.d*/.isValid();
    }

    public final void j() {
        ThreadManager.removeRunnable(this.g);
    }

    public void onAdResponse(List<RewardVideoAD> list) {
        String str;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onAdLoad"});
        JSONObject a2 = TencentHelper.a(this.e, TencentHelper.f);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        RewardVideoAD rewardVideoAD = this.e;
        a(rewardVideoAD, str, getFinalPrice(rewardVideoAD), getRealTimePriceFromSDK(this.e), a2, TencentHelper.a((Map<String, Object>) this.e.getExtraInfo()));
    }

    public void onAdReward(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("rewardAction");
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onReward rewardAction : " + obj});
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == 2 && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableGDTAdvanceReward && ((com.noah.sdk.business.adn.d) this).mAdTask.a("enable_gdt_reward_advanced", 1) == 1) {
                a(1);
            }
        }
        a(0);
    }

    public void onAdVideoCached() {
        j();
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onVideoCached"});
    }

    public void onAdVideoComplete() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onVideoComplete"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 4, (Object) null);
    }

    public void onClick() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onExpose() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        j();
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onADExpose"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 1, (Object) null);
    }

    public void onShow() {
        j();
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward onADShow"});
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        RewardVideoAD rewardVideoAD = this.e;
        if (rewardVideoAD != null) {
            rewardVideoAD.sendLossNotification(-1, 1, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        RewardVideoAD rewardVideoAD = this.e;
        if (rewardVideoAD != null) {
            rewardVideoAD.sendWinNotification((int) getPostBackPrice(rewardVideoAD));
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        if (this.e == null || !needDownloadConfirm()) {
            return;
        }
        if (((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            com.noah.adn.tencent.c cVar = new com.noah.adn.tencent.c(((com.noah.sdk.business.adn.d) this).mAdTask, TencentHelper.a(this.e.getApkInfoUrl()), null, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
            ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher = cVar;
            cVar.d();
        }
        this.e.setDownloadConfirmListener(new c(iDownloadConfirmListener));
    }

    public void show() {
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            i();
            if (isReadyForShowImpl() && ((com.noah.sdk.business.adn.d) this).mAdAdapter != null) {
                RewardVideoAD rewardVideoAD = this.e;
                if (rewardVideoAD != null) {
                    this.f = rewardVideoAD.isValid();
                    ((com.noah.sdk.business.adn.d) this).mAdAdapter.O();
                    if (getActivity() != null) {
                        this.e.showAD(getActivity());
                    } else {
                        this.e.showAD();
                    }
                    v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), h, new String[]{"reward show result : true"});
                    return;
                }
                return;
            }
            sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
