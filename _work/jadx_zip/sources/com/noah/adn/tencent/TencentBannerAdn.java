package com.noah.adn.tencent;

import android.app.Activity;
import android.view.View;
import com.noah.api.IDownloadConfirmCallBack;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.qq.e.ads.banner2.UnifiedBannerADListener;
import com.qq.e.ads.banner2.UnifiedBannerView;
import com.qq.e.comm.compliance.DownloadConfirmCallBack;
import com.qq.e.comm.compliance.DownloadConfirmListener;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentBannerAdn extends com.noah.sdk.business.adn.c<UnifiedBannerView> {
    public static final String b = "TencentBannerAdn";
    public UnifiedBannerView a;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements UnifiedBannerADListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADClicked() {
            try {
                TencentBannerAdn.this.onADClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADClosed() {
            TencentBannerAdn.this.onADClose();
        }

        public void onADExposure() {
            try {
                TencentBannerAdn.this.onADShow();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onADLeftApplication() {
        }

        public void onADReceive() {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(TencentBannerAdn.this.a);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNoAD(AdError adError) {
            int i;
            try {
                String str = "";
                v.a("Noah-Core", ((com.noah.sdk.business.adn.d) TencentBannerAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) TencentBannerAdn.this).mAdTask.getSlotKey(), TencentBannerAdn.b, new String[]{"onAdError", "error code:" + (adError != null ? Integer.valueOf(adError.getErrorCode()) : "-1") + " error message: " + (adError != null ? adError.getErrorMsg() : "")});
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
    public class b implements DownloadConfirmListener {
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

        public b(IDownloadConfirmListener iDownloadConfirmListener) {
            this.c = iDownloadConfirmListener;
        }

        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            this.c.onDownloadConfirm(activity, new a(downloadConfirmCallBack));
        }
    }

    public TencentBannerAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        TencentHelper.a(getContext(), cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        UnifiedBannerView unifiedBannerView = this.a;
        if (unifiedBannerView != null) {
            unifiedBannerView.destroy();
        }
        this.a = null;
    }

    public void fetchAd(b.d<UnifiedBannerView> dVar) {
        super.fetchAd(dVar);
        UnifiedBannerView unifiedBannerView = new UnifiedBannerView(getActivity(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar));
        this.a = unifiedBannerView;
        unifiedBannerView.loadAD();
    }

    public void onADClick() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"banner onADClick"});
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onADClose() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(113, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"banner onADClose"});
        sendCloseCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onADShow() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"banner onADShow"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onAdResponse(List<UnifiedBannerView> list) {
        String str;
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), b, new String[]{"bannerAd onAdLoad"});
        UnifiedBannerView unifiedBannerView = list.get(0);
        this.a = unifiedBannerView;
        JSONObject a2 = TencentHelper.a(unifiedBannerView, TencentHelper.j);
        if (a2 == null) {
            str = "";
        } else {
            str = TencentHelper.a(a2);
        }
        String str2 = str;
        int i = ((com.noah.sdk.business.adn.d) this).mAdTask.E() != null ? ((com.noah.sdk.business.adn.d) this).mAdTask.E().x : -1;
        int i2 = ((com.noah.sdk.business.adn.d) this).mAdTask.E() != null ? ((com.noah.sdk.business.adn.d) this).mAdTask.E().y : -1;
        double price = getPrice();
        UnifiedBannerView unifiedBannerView2 = this.a;
        a(unifiedBannerView2, str2, price, price, i, i2, a2, TencentHelper.a((Map<String, Object>) unifiedBannerView2.getExtraInfo()));
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        UnifiedBannerView unifiedBannerView = this.a;
        if (unifiedBannerView != null) {
            unifiedBannerView.sendLossNotification(-1, 1, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        UnifiedBannerView unifiedBannerView = this.a;
        if (unifiedBannerView != null) {
            unifiedBannerView.sendWinNotification((int) getPrice());
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
        if (this.a == null || !needDownloadConfirm()) {
            return;
        }
        if (((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher == null) {
            c cVar = new c(((com.noah.sdk.business.adn.d) this).mAdTask, TencentHelper.a(this.a.getApkInfoUrl()), null, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
            ((com.noah.sdk.business.adn.d) this).mDownloadApkInfoFetcher = cVar;
            cVar.d();
        }
        this.a.setDownloadConfirmListener(new b(iDownloadConfirmListener));
    }

    public View view() {
        return this.a;
    }
}
