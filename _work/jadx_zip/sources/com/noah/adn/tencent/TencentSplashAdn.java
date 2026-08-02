package com.noah.adn.tencent;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.noah.api.IDownloadConfirmCallBack;
import com.noah.api.IDownloadConfirmListener;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.replace.ISplashRewardListener;
import com.noah.replace.SplashRewardResult;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.util.G;
import com.qq.e.ads.splash.SplashAD;
import com.qq.e.ads.splash.SplashADListener;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.listeners.ADRewardListener;
import com.qq.e.comm.util.AdError;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentSplashAdn extends o<SplashAD> {
    public static final String g = "TencentSplashAdn";
    public SplashAD b;
    public long c;
    public boolean d;
    public boolean e;
    public long f;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements SplashADListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADClicked() {
            try {
                TencentSplashAdn.this.onClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADDismissed() {
            try {
                TencentSplashAdn.this.onDismissed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADExposure() {
            try {
                TencentSplashAdn.this.onExpose();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADLoaded(long j) {
            try {
                TencentSplashAdn.this.onADExpireTimestamp(j);
                ArrayList arrayList = new ArrayList();
                arrayList.add(TencentSplashAdn.this.b);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADPresent() {
            try {
                TencentSplashAdn.this.onPresent();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADTick(long j) {
            try {
                TencentSplashAdn.this.onTick(j);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNoAD(AdError adError) {
            int i;
            try {
                String str = "";
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentSplashAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentSplashAdn.this).mAdTask.getSlotKey(), TencentSplashAdn.g, new String[]{"onAdError", "error code:" + (adError != null ? Integer.valueOf(adError.getErrorCode()) : "-1") + " error message: " + (adError != null ? adError.getErrorMsg() : "")});
                if (adError != null) {
                    i = adError.getErrorCode();
                    str = adError.getErrorMsg();
                } else {
                    i = -1;
                }
                this.a.d.a(new com.noah.api.AdError(i, str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ADRewardListener {
        public b() {
        }

        public void onReward(Map<String, Object> map) {
            TencentSplashAdn.this.onAdReward(map);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements ISplashRewardListener {
        public c() {
        }

        public void onConfirmReward(SplashRewardResult splashRewardResult) {
            if (splashRewardResult != null) {
                com.noah.sdk.business.engine.c cVar = ((com.noah.sdk.business.adn.d) TencentSplashAdn.this).mAdTask;
                com.noah.sdk.business.adn.adapter.a aVar = ((com.noah.sdk.business.adn.d) TencentSplashAdn.this).mAdAdapter;
                boolean z = splashRewardResult.suc;
                com.noah.sdk.stats.wa.g.a(cVar, aVar, z ? 1 : 0, splashRewardResult.coinsNumber);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements DownloadConfirmListener {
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

        public d(IDownloadConfirmListener iDownloadConfirmListener) {
            this.c = iDownloadConfirmListener;
        }

        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            this.c.onDownloadConfirm(activity, new a(downloadConfirmCallBack));
        }
    }

    public TencentSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        this.c = 0L;
        this.f = Long.MAX_VALUE;
        TencentHelper.a(getContext(), cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public com.noah.sdk.business.detect.a detectorViewInfo(View view) {
        if (view != null && view.getVisibility() == 0) {
            if ("com.qq.e.comm.plugin.r.j".equals(view.getClass().getName())) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                if (Math.abs(rect.width()) > 1 && Math.abs(rect.height()) > 1) {
                    StringBuilder sb = new StringBuilder();
                    for (Field field : view.getClass().getDeclaredFields()) {
                        if ("a".equals(field.getName()) || "b".equals(field.getName())) {
                            field.setAccessible(true);
                            try {
                                sb.append(field.get(view));
                            } catch (IllegalAccessException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    return new com.noah.sdk.business.detect.a(1, sb.toString());
                }
            }
            return new com.noah.sdk.business.detect.a(-1, (String) null);
        }
        return new com.noah.sdk.business.detect.a(-1, (String) null);
    }

    public void fetchAd(b.d<SplashAD> dVar) {
        super.fetchAd(dVar);
        if (getActivity() == null) {
            dVar.d.a(new com.noah.api.AdError("splash ad activity is null"));
            return;
        }
        a aVar = new a(dVar);
        int W = (int) ((com.noah.sdk.business.adn.d) this).mAdnInfo.W();
        if (W > 0) {
            this.b = new SplashAD(getActivity(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), aVar, W);
        } else {
            this.b = new SplashAD(getActivity(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), aVar);
        }
        this.b.setRewardListener(new b());
        this.b.fetchAdOnly();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof SplashAD)) {
            return -1.0d;
        }
        SplashAD splashAD = (SplashAD) obj;
        if ((((com.noah.sdk.business.adn.d) this).mAdTask.c().e().b(getSlotKey(), "use_gdt_ecpm", 1) == 1 && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().useGDTECPMInterface && splashAD.getECPM() >= 0) || TencentHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask)) {
            return splashAD.getECPM();
        }
        return F.a(splashAD.getECPMLevel(), -1.0d);
    }

    public boolean isReadyForShowImpl() {
        return ((com.noah.sdk.business.adn.d) this).mAdAdapter != null && SystemClock.elapsedRealtime() < this.c;
    }

    public void onADExpireTimestamp(long j) {
        this.c = j;
    }

    public void onAdResponse(List<SplashAD> list) {
        String str;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash loaded"});
        JSONObject a2 = TencentHelper.a(this.b, TencentHelper.g);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        SdkAdDetail b2 = TencentHelper.b(a2);
        SplashAD splashAD = this.b;
        a(splashAD, str, getFinalPrice(splashAD), getRealTimePriceFromSDK(this.b), (Bitmap) null, a2, TencentHelper.a((Map<String, Object>) this.b.getExtraInfo()), b2, false, -1L).b(1116, G.h("noah_tencent_ad_logo"));
    }

    public void onAdReward(Map<String, Object> map) {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"gdt splash onAdReward " + (map == null ? "" : map.toString())});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 46, new c());
    }

    public void onClick() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash clicked is clicked: " + this.e});
        if (this.e) {
            return;
        }
        this.e = true;
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onDismissed() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash dismissed isClicked: " + this.e});
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.e) {
            return;
        }
        if (this.f < 1000) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
        } else {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(110, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
        }
    }

    public void onExpose() {
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash onADExposure"});
    }

    public void onPresent() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onTick(long j) {
        this.f = j;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), g, new String[]{"splash onADTick"});
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        SplashAD splashAD = this.b;
        if (splashAD != null) {
            splashAD.sendLossNotification(-1, 1, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        SplashAD splashAD = this.b;
        if (splashAD != null) {
            splashAD.sendWinNotification((int) getPostBackPrice(splashAD));
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        if (this.b == null || !needDownloadConfirm()) {
            return;
        }
        if (((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            com.noah.adn.tencent.c cVar = new com.noah.adn.tencent.c(((com.noah.sdk.business.adn.d) this).mAdTask, TencentHelper.a(this.b.getApkInfoUrl()), null, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
            ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher = cVar;
            cVar.d();
        }
        this.b.setDownloadConfirmListener(new d(iDownloadConfirmListener));
    }

    public void show(ViewGroup viewGroup) {
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (this.b == null || getActivity() == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
                return;
            }
            viewGroup.removeAllViews();
            com.noah.sdk.ui.e eVar = new com.noah.sdk.ui.e(getActivity(), ((o) this).a);
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
            this.b.showAd(eVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
