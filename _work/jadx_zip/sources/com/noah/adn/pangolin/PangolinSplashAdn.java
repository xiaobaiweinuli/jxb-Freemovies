package com.noah.adn.pangolin;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJAdError;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinSplashAdn extends o<CSJSplashAd> implements CSJSplashAd.SplashAdListener {
    public static final String d = "PangolinSplashAdn";
    public CSJSplashAd b;
    public boolean c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements TTAdNative.CSJSplashAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onSplashLoadFail(CSJAdError cSJAdError) {
            try {
                int code = cSJAdError.getCode();
                String msg = cSJAdError.getMsg();
                if (code == 23) {
                    this.a.d.a(new AdError(10008, "pangolin splash timeout from sdks"));
                } else {
                    this.a.d.a(new AdError(code, msg));
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onSplashLoadSuccess(CSJSplashAd cSJSplashAd) {
        }

        public void onSplashRenderFail(CSJSplashAd cSJSplashAd, CSJAdError cSJAdError) {
            onSplashLoadFail(cSJAdError);
        }

        public void onSplashRenderSuccess(CSJSplashAd cSJSplashAd) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cSJSplashAd);
                this.a.d.onAdLoaded(arrayList);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public PangolinSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        PangolinHelper.a(cVar, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.o(), ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().useLocation() && ((com.noah.sdk.business.adn.d) this).mAdTask.c().e().getGlobalSdkConfigInt("use_ad_sdk_location", 1) == 1, ((com.noah.sdk.business.adn.d) this).mAdTask.c().getSdkConfig().getExtraDataString());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public final void a(View view, List<View> list) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            list.add(view);
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            View childAt = viewGroup.getChildAt(i);
            list.add(view);
            a(childAt, list);
            i++;
        }
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public void destroy() {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(71, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        this.b = null;
    }

    public com.noah.sdk.business.detect.a detectorViewInfo(View view) {
        if (view != null && view.getVisibility() == 0) {
            if ("TTCountdownView".equals(view.getClass().getSimpleName())) {
                Rect rect = new Rect();
                view.getGlobalVisibleRect(rect);
                if (Math.abs(rect.width()) > 1 && Math.abs(rect.height()) > 1) {
                    return new com.noah.sdk.business.detect.a(0, (String) null);
                }
            }
            return new com.noah.sdk.business.detect.a(-1, (String) null);
        }
        return new com.noah.sdk.business.detect.a(-1, (String) null);
    }

    public boolean enableSplashAdViewDetectAfterLayout(View view) {
        ArrayList arrayList = new ArrayList();
        a(view, arrayList);
        for (View view2 : arrayList) {
            if (view2.getVisibility() == 0 && "com.bytedance.sdk.component.widget.SSWebView".equals(view2.getClass().getName())) {
                return false;
            }
        }
        return true;
    }

    public void fetchAd(b.d<CSJSplashAd> dVar) {
        int c;
        super.fetchAd(dVar);
        TTAdNative createAdNative = TTAdSdk.getAdManager().createAdNative(getContext());
        AdSlot.Builder a2 = PangolinHelper.a(((com.noah.sdk.business.adn.d) this).mAdTask);
        a2.setCodeId(((com.noah.sdk.business.adn.d) this).mAdnInfo.F()).setSupportDeepLink(true);
        if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().requestImageWidth > 0) {
            c = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().requestImageWidth;
        } else {
            c = com.noah.sdk.util.g.c(getContext());
        }
        a2.setImageAcceptedSize(c, ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().requestImageHeight > 0 ? ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().requestImageHeight : com.noah.sdk.util.g.b(getContext()));
        createAdNative.loadSplashAd(a2.build(), new a(dVar), Math.max((int) ((com.noah.sdk.business.adn.d) this).mAdnInfo.W(), 3));
    }

    public double getRealTimePriceFromSDK(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof CSJSplashAd) || (mediaExtraInfo = ((CSJSplashAd) obj).getMediaExtraInfo()) == null) {
            return -1.0d;
        }
        if (mediaExtraInfo.get("price") instanceof Integer) {
            return ((Integer) r3).intValue();
        }
        return -1.0d;
    }

    public boolean isReadyForShowImpl() {
        return ((com.noah.sdk.business.adn.d) this).mAdAdapter != null;
    }

    public void onAdResponse(List<CSJSplashAd> list) {
        String str;
        String str2;
        CSJSplashAd cSJSplashAd = list.get(0);
        this.b = cSJSplashAd;
        cSJSplashAd.setSplashAdListener(this);
        boolean z = ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().useCustomRenderSplashAd;
        if (z) {
            this.b.hideSkipButton();
        }
        JSONObject a2 = PangolinHelper.a(PangolinHelper.o, this.b);
        if (a2 == null) {
            str = "";
            str2 = "";
        } else {
            str = PangolinHelper.a(a2);
            str2 = PangolinHelper.b(a2);
        }
        if (F.b(str)) {
            str = PangolinHelper.a(this.b);
        }
        SdkAdDetail b = PangolinHelper.b(this.b);
        CSJSplashAd cSJSplashAd2 = this.b;
        com.noah.sdk.business.ad.g b2 = b(cSJSplashAd2, str, getFinalPrice(cSJSplashAd2), getRealTimePriceFromSDK(this.b), (Bitmap) null, a2, b, z, -1L);
        b2.b(1116, G.h("noah_pangolin_logo"));
        if (F.c(str2)) {
            b2.b(1058, str2);
        }
        PangolinHelper.a(b2, (Map<String, Object>) this.b.getMediaExtraInfo());
    }

    public void onSplashAdClick(CSJSplashAd cSJSplashAd) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"pangolin splash clicked"});
        if (this.c) {
            return;
        }
        this.c = true;
        sendClickCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void onSplashAdClose(CSJSplashAd cSJSplashAd, int i) {
        if (i == 1) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(110, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"pangolin splash skip"});
            sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 10, (Object) null);
        } else if (i == 2) {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(111, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"pangolin splash time over"});
            sendAdEventCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter, 11, (Object) null);
        }
    }

    public void onSplashAdShow(CSJSplashAd cSJSplashAd) {
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
        Log.println(6, "pangplin-test", "pangplin-test, Noah pangolin onAdShow: " + System.currentTimeMillis());
        v.a("Noah-Core", ((com.noah.sdk.business.adn.d) this).mAdTask.D(), ((com.noah.sdk.business.adn.d) this).mAdTask.getSlotKey(), d, new String[]{"pangolin splash show"});
        sendShowCallBack(((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        CSJSplashAd cSJSplashAd = this.b;
        if (cSJSplashAd != null) {
            cSJSplashAd.loss((Double) null, (String) null, (String) null);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        CSJSplashAd cSJSplashAd = this.b;
        if (cSJSplashAd != null) {
            cSJSplashAd.win(Double.valueOf(-1.0d));
        }
    }

    public void show(ViewGroup viewGroup) {
        try {
            ((com.noah.sdk.business.adn.d) this).mAdTask.a(106, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
            Log.println(6, "pangplin-test", "pangplin-test, Noah pangolin call show: " + System.currentTimeMillis());
            if (this.b == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
                return;
            }
            com.noah.sdk.util.g.e();
            viewGroup.setBackgroundColor(-1);
            viewGroup.removeAllViews();
            com.noah.sdk.ui.e eVar = new com.noah.sdk.ui.e(getContext().getApplicationContext(), ((o) this).a);
            eVar.addView(this.b.getSplashView(), new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            NHLogger.sendException(th);
        }
    }
}
