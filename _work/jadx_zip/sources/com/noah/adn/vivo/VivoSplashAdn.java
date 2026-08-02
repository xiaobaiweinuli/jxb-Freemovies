package com.noah.adn.vivo;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.noah.adn.tencent.f;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.A;
import com.noah.baseutil.k;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.service.u;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.E;
import com.vivo.mobilead.unified.base.AdParams;
import com.vivo.mobilead.unified.base.VivoAdError;
import com.vivo.mobilead.unified.splash.UnifiedVivoSplashAd;
import com.vivo.mobilead.unified.splash.UnifiedVivoSplashAdListener;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class VivoSplashAdn extends o<UnifiedVivoSplashAd> {
    public static final String d = "VivoSplashAdn";
    public UnifiedVivoSplashAd b;
    public View c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements UnifiedVivoSplashAdListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdClick() {
            RunLog.d(VivoSplashAdn.d, "onAdClick", new Object[0]);
            ((d) VivoSplashAdn.this).mAdTask.a(98, new String[]{((d) VivoSplashAdn.this).mAdnInfo.j(), ((d) VivoSplashAdn.this).mAdnInfo.F()});
            VivoSplashAdn vivoSplashAdn = VivoSplashAdn.this;
            vivoSplashAdn.sendClickCallBack(((d) vivoSplashAdn).mAdAdapter);
        }

        public void onAdFailed(VivoAdError vivoAdError) {
            RunLog.d(VivoSplashAdn.d, "onAdFailed: " + vivoAdError.toString(), new Object[0]);
            this.a.d.a(new AdError(vivoAdError.getCode(), vivoAdError.getMsg()));
        }

        public void onAdReady(View view) {
            RunLog.d(VivoSplashAdn.d, "onAdReady", new Object[0]);
            VivoSplashAdn vivoSplashAdn = VivoSplashAdn.this;
            vivoSplashAdn.c = view;
            ((d) vivoSplashAdn).mAds.add(VivoSplashAdn.this.b);
            this.a.d.onAdLoaded(((d) VivoSplashAdn.this).mAds);
        }

        public void onAdShow() {
            RunLog.d(VivoSplashAdn.d, "onAdShow", new Object[0]);
            ((d) VivoSplashAdn.this).mAdTask.a(97, new String[]{((d) VivoSplashAdn.this).mAdnInfo.j(), ((d) VivoSplashAdn.this).mAdnInfo.F()});
            VivoSplashAdn vivoSplashAdn = VivoSplashAdn.this;
            vivoSplashAdn.sendShowCallBack(((d) vivoSplashAdn).mAdAdapter);
        }

        public void onAdSkip() {
            RunLog.d(VivoSplashAdn.d, "onAdSkip", new Object[0]);
            ((d) VivoSplashAdn.this).mAdTask.a(110, new String[]{((d) VivoSplashAdn.this).mAdnInfo.j(), ((d) VivoSplashAdn.this).mAdnInfo.F()});
            VivoSplashAdn vivoSplashAdn = VivoSplashAdn.this;
            vivoSplashAdn.sendAdEventCallBack(((d) vivoSplashAdn).mAdAdapter, 10, null);
        }

        public void onAdTimeOver() {
            RunLog.d(VivoSplashAdn.d, "onAdTimeOver", new Object[0]);
            ((d) VivoSplashAdn.this).mAdTask.a(111, new String[]{((d) VivoSplashAdn.this).mAdnInfo.j(), ((d) VivoSplashAdn.this).mAdnInfo.F()});
            VivoSplashAdn vivoSplashAdn = VivoSplashAdn.this;
            vivoSplashAdn.sendAdEventCallBack(((d) vivoSplashAdn).mAdAdapter, 11, null);
        }
    }

    public VivoSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        VivoHelper.initIfNeeded(cVar.c(), aVar);
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        UnifiedVivoSplashAd unifiedVivoSplashAd = this.b;
        if (unifiedVivoSplashAd != null) {
            unifiedVivoSplashAd.destroy();
        }
        if (this.c != null) {
            this.c = null;
        }
    }

    public void fetchAd(b.d<UnifiedVivoSplashAd> dVar) {
        super.fetchAd(dVar);
        AdParams.Builder builder = new AdParams.Builder(((d) this).mAdnInfo.F());
        builder.setFetchTimeout(5);
        builder.setWxAppid(com.noah.sdk.util.a.a(u.o()));
        builder.setSplashOrientation(1);
        builder.setFloorPrice((int) getAdnInfo().v());
        AdParams build = builder.build();
        UnifiedVivoSplashAd unifiedVivoSplashAd = this.b;
        if (unifiedVivoSplashAd != null) {
            unifiedVivoSplashAd.destroy();
        }
        UnifiedVivoSplashAd unifiedVivoSplashAd2 = new UnifiedVivoSplashAd(getActivity(), new a(dVar), build);
        this.b = unifiedVivoSplashAd2;
        unifiedVivoSplashAd2.loadAd();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        int price;
        if ((obj instanceof UnifiedVivoSplashAd) && (price = ((UnifiedVivoSplashAd) obj).getPrice()) > 0) {
            return A.a(String.valueOf(price), -1.0d);
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public void onAdResponse(List<UnifiedVivoSplashAd> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        if (list != null && list.size() != 0) {
            UnifiedVivoSplashAd unifiedVivoSplashAd = list.get(0);
            JSONObject a2 = a(unifiedVivoSplashAd);
            b(unifiedVivoSplashAd, a2 != null ? VivoHelper.getAdId(a2) : null, getFinalPrice(unifiedVivoSplashAd), getRealTimePriceFromSDK(unifiedVivoSplashAd), (Bitmap) null, a2, (SdkAdDetail) null, false, -1L);
            return;
        }
        RunLog.e(d, "ads empty", new Object[0]);
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        UnifiedVivoSplashAd unifiedVivoSplashAd = this.b;
        if (unifiedVivoSplashAd != null) {
            unifiedVivoSplashAd.sendLossNotification(i2, i, 10, "");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        UnifiedVivoSplashAd unifiedVivoSplashAd = this.b;
        if (unifiedVivoSplashAd != null) {
            unifiedVivoSplashAd.sendWinNotification(i);
        }
    }

    public void show(ViewGroup viewGroup) {
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        if (!k.a(((d) this).mAds) && this.c != null) {
            viewGroup.setBackgroundColor(-1);
            viewGroup.removeAllViews();
            viewGroup.setClickable(false);
            e eVar = new e(getContext(), ((o) this).a);
            eVar.addView(this.c, new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView((View) eVar, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        NHLogger.sendException("vivo show error, mAds is empty");
    }

    public final JSONObject a(UnifiedVivoSplashAd unifiedVivoSplashAd) {
        Object a2;
        Class<? super Object> superclass;
        JSONObject jSONObject = new JSONObject();
        try {
            a2 = E.a(E.a(unifiedVivoSplashAd, new String[]{"baseSplashAdWrap"}), new String[]{"R"});
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (a2 == null || (superclass = a2.getClass().getSuperclass().getSuperclass().getSuperclass()) == null) {
            return null;
        }
        Field declaredField = superclass.getDeclaredField(f.L);
        declaredField.setAccessible(true);
        Object obj = declaredField.get(a2);
        if (obj instanceof com.vivo.ad.model.b) {
            for (String str : obj.toString().replace("ADItemData{", "").replace("}", "").split(", ")) {
                String[] split = str.split("=", 2);
                try {
                    jSONObject.put(split[0], split[1].replace("'", ""));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            RunLog.i(d, "jsonObject: " + jSONObject, new Object[0]);
        }
        return jSONObject;
    }
}
