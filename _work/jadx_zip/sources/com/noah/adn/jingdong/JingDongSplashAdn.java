package com.noah.adn.jingdong;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.splash.JADSplash;
import com.jd.ad.sdk.splash.JADSplashListener;
import com.noah.adn.base.utils.j;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.J;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class JingDongSplashAdn extends o<JADSplash> {
    public static final String e = "JDSplashAdn";
    public JADSplash b;
    public View c;
    public boolean d;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements JADSplashListener {
        public final /* synthetic */ b.d a;
        public final /* synthetic */ JADSplash b;

        public a(b.d dVar, JADSplash jADSplash) {
            this.a = dVar;
            this.b = jADSplash;
        }

        public void onClick() {
            try {
                JingDongSplashAdn.this.onAdClick();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onClose() {
            try {
                JingDongSplashAdn.this.onAdDismissed();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onExposure() {
            try {
                JingDongSplashAdn.this.onAdExposure();
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onLoadFailure(int i, String str) {
            try {
                this.a.d.a(new AdError(i, str));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onLoadSuccess() {
        }

        public void onRenderFailure(int i, String str) {
            try {
                onLoadFailure(i, str);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onRenderSuccess(View view) {
            try {
                JingDongSplashAdn.this.c = view;
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.b);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public JingDongSplashAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        JDAdHelper.a(((d) this).mContext, aVar.f(), J.c());
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        JADSplash jADSplash = this.b;
        if (jADSplash != null) {
            jADSplash.destroy();
            this.b = null;
        }
    }

    public boolean enableSplashBannerStyleDetect() {
        return false;
    }

    public void fetchAd(b.d<JADSplash> dVar) {
        super.fetchAd(dVar);
        JADSplash jADSplash = new JADSplash(((d) this).mContext, new JADSlot.Builder().setSlotID(((d) this).mAdnInfo.F()).setSize(j.b(((d) this).mContext), (int) (j.d(((d) this).mContext) - ((d) this).mAdTask.getRequestInfo().splashBottomHeight)).setTolerateTime(5.0f).setSkipTime(5).build());
        jADSplash.loadAd(new a(dVar, jADSplash));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof JADSplash)) {
            return -1.0d;
        }
        if (((JADSplash) obj).getJADExtra() != null) {
            return r3.getJADExtra().getPrice();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((d) this).mAdAdapter != null;
    }

    public void onAdClick() {
        ((d) this).mAdTask.a(98, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), e, new String[]{"onAdClicked"});
        if (this.d) {
            return;
        }
        this.d = true;
        sendClickCallBack(((d) this).mAdAdapter);
    }

    public void onAdDismissed() {
        ((d) this).mAdTask.a(111, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), e, new String[]{"onAdDismissed"});
        sendAdEventCallBack(((d) this).mAdAdapter, 11, (Object) null);
    }

    public void onAdExposure() {
        ((d) this).mAdTask.a(97, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), e, new String[]{"onAdPresent"});
        sendShowCallBack(((d) this).mAdAdapter);
    }

    public void onAdResponse(List<JADSplash> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        boolean z = false;
        JADSplash jADSplash = list.get(0);
        this.b = jADSplash;
        JSONObject a2 = JDAdHelper.a(JDAdHelper.a(jADSplash));
        String a3 = JDAdHelper.a(a2);
        SdkAdDetail b = JDAdHelper.b(a2);
        JADSplash jADSplash2 = this.b;
        g b2 = b(jADSplash2, a3, getFinalPrice(jADSplash2), getRealTimePriceFromSDK(this.b), (Bitmap) null, a2, b, false, -1L);
        JADSplash jADSplash3 = this.b;
        if (jADSplash3 != null && jADSplash3.isMaterialMetaVideo()) {
            z = true;
        }
        b2.b(526, Boolean.valueOf(z));
    }

    public void onAdSkip() {
        ((d) this).mAdTask.a(110, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), e, new String[]{"onAdSkip"});
        sendAdEventCallBack(((d) this).mAdAdapter, 10, (Object) null);
    }

    public void show(ViewGroup viewGroup) {
        try {
            ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
            if (this.b == null || ((d) this).mAdAdapter == null || this.c == null) {
                return;
            }
            e eVar = new e(((d) this).mContext, ((o) this).a);
            eVar.addView(this.c, new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
