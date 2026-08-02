package com.noah.adn.baidu;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduSplashAdn extends o<SplashAd> {
    public static final String d = "BaiduSplashAdn";
    public SplashAd b;
    public boolean c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements SplashInteractionListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADLoaded() {
            try {
                RunLog.i("baidu-splash", "onADLoaded", new Object[0]);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdCacheFailed() {
            RunLog.i("baidu-splash", "onAdCacheFailed", new Object[0]);
            onAdFailed("this error from baidu onAdCacheFailed by sdk");
        }

        public void onAdCacheSuccess() {
            RunLog.i("baidu-splash", "onAdCacheSuccess", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(BaiduSplashAdn.this.b);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onAdClick() {
            try {
                BaiduSplashAdn.this.onClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdDismissed() {
            try {
                BaiduSplashAdn.this.onDismissed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdExposed() {
        }

        public void onAdFailed(String str) {
            try {
                this.a.d.a(new AdError(str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdPresent() {
            try {
                BaiduSplashAdn.this.onPresent();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onAdSkip() {
            BaiduSplashAdn.this.onSkip();
        }

        public void onLpClosed() {
        }
    }

    public BaiduSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        BaiduAdHelper.a(cVar.c(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        SplashAd splashAd = this.b;
        if (splashAd != null) {
            splashAd.destroy();
            this.b = null;
        }
    }

    public void fetchAd(b.d<SplashAd> dVar) {
        super.fetchAd(dVar);
        RequestParameters.Builder builder = new RequestParameters.Builder();
        builder.addExtra("use_dialog_frame", "true");
        SplashAd splashAd = new SplashAd(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), builder.build(), new a(dVar));
        this.b = splashAd;
        splashAd.load();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof SplashAd) {
            return F.a(((SplashAd) obj).getECPMLevel(), -1.0d);
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((com.noah.sdk.business.adn.d) this).mAdAdapter != null;
    }

    public void onAdResponse(List<SplashAd> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        SplashAd splashAd = list.get(0);
        this.b = splashAd;
        JSONObject b = BaiduAdHelper.b(splashAd, BaiduAdHelper.c);
        if (b == null) {
            str = "";
        } else {
            str = BaiduAdHelper.a(b);
        }
        SdkAdDetail b2 = BaiduAdHelper.b(b);
        SplashAd splashAd2 = this.b;
        b(splashAd2, str, getFinalPrice(splashAd2), getRealTimePriceFromSDK(this.b), (Bitmap) null, b, b2, false, -1L).b(1116, G.h("noah_sdk_baidu_ad_logo"));
    }

    public void onClick() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"onAdClicked"});
        if (this.c) {
            return;
        }
        this.c = true;
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onDismissed() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"onAdDismissed"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
    }

    public void onPresent() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"onAdPresent"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onSkip() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(110, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"onAdSkip"});
        sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
    }

    public void show(ViewGroup viewGroup) {
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            if (this.b == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
                return;
            }
            com.noah.sdk.ui.e eVar = new com.noah.sdk.ui.e(((com.noah.sdk.business.adn.d) this).mContext, ((o) this).a);
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
            this.b.show(eVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
