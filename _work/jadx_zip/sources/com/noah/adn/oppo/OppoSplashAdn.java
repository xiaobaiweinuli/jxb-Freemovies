package com.noah.adn.oppo;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.heytap.msp.mobad.api.ad.HotSplashAd;
import com.heytap.msp.mobad.api.listener.IHotSplashListener;
import com.heytap.msp.mobad.api.params.SplashAdParams;
import com.noah.api.AdError;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.ui.e;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class OppoSplashAdn extends o<HotSplashAd> {
    public static final String f = "OppoSplashAdn";
    public HotSplashAd b;
    public boolean c;
    public boolean d;
    public long e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements IHotSplashListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdClick() {
            ((d) OppoSplashAdn.this).mAdTask.a(98, new String[]{((d) OppoSplashAdn.this).mAdnInfo.j(), ((d) OppoSplashAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((d) OppoSplashAdn.this).mAdTask.D(), new Object[]{((d) OppoSplashAdn.this).mAdTask.getSlotKey(), OppoSplashAdn.f, "oppo splash clicked"});
            OppoSplashAdn oppoSplashAdn = OppoSplashAdn.this;
            if (oppoSplashAdn.c) {
                return;
            }
            oppoSplashAdn.c = true;
            oppoSplashAdn.sendClickCallBack(((d) oppoSplashAdn).mAdAdapter);
        }

        public void onAdDismissed() {
            RunLog.d(OppoSplashAdn.f, "onAdDismissed, isClicked: " + OppoSplashAdn.this.c, new Object[0]);
            OppoSplashAdn oppoSplashAdn = OppoSplashAdn.this;
            if (oppoSplashAdn.d) {
                return;
            }
            oppoSplashAdn.d = true;
            if (oppoSplashAdn.c) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            OppoSplashAdn oppoSplashAdn2 = OppoSplashAdn.this;
            if (currentTimeMillis - oppoSplashAdn2.e > 4000) {
                ((d) oppoSplashAdn2).mAdTask.a(111, new String[]{((d) OppoSplashAdn.this).mAdnInfo.j(), ((d) OppoSplashAdn.this).mAdnInfo.F()});
                OppoSplashAdn oppoSplashAdn3 = OppoSplashAdn.this;
                oppoSplashAdn3.sendAdEventCallBack(((d) oppoSplashAdn3).mAdAdapter, 11, null);
            } else {
                ((d) oppoSplashAdn2).mAdTask.a(110, new String[]{((d) OppoSplashAdn.this).mAdnInfo.j(), ((d) OppoSplashAdn.this).mAdnInfo.F()});
                OppoSplashAdn oppoSplashAdn4 = OppoSplashAdn.this;
                oppoSplashAdn4.sendAdEventCallBack(((d) oppoSplashAdn4).mAdAdapter, 10, null);
            }
        }

        public void onAdFailed(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }

        public void onAdReady() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(OppoSplashAdn.this.b);
            this.a.d.onAdLoaded(arrayList);
        }

        public void onAdShow(String str) {
            RunLog.d(OppoSplashAdn.f, "onAdShow", new Object[0]);
            ((d) OppoSplashAdn.this).mAdTask.a(97, new String[]{((d) OppoSplashAdn.this).mAdnInfo.j(), ((d) OppoSplashAdn.this).mAdnInfo.F()});
            OppoSplashAdn.this.e = System.currentTimeMillis();
            OppoSplashAdn oppoSplashAdn = OppoSplashAdn.this;
            oppoSplashAdn.sendShowCallBack(((d) oppoSplashAdn).mAdAdapter);
        }
    }

    public OppoSplashAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        OppoAdHelper.initIfNeeded(com.noah.sdk.business.engine.a.c(), ((d) this).mAdnInfo.f());
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        HotSplashAd hotSplashAd = this.b;
        if (hotSplashAd != null) {
            hotSplashAd.destroyAd();
            this.b = null;
        }
    }

    public void fetchAd(b.d<HotSplashAd> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        this.b = new HotSplashAd(getActivity(), ((d) this).mAdnInfo.F(), new a(dVar), new SplashAdParams.Builder().setShowPreLoadPage(false).build());
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof HotSplashAd)) {
            return -1.0d;
        }
        double ecpm = ((HotSplashAd) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdResponse(List<HotSplashAd> list) {
        RunLog.i("Noah-Core", ((d) this).mAdTask.D(), new Object[]{((d) this).mAdTask.getSlotKey(), f, "oppo splash loaded"});
        HotSplashAd hotSplashAd = list.get(0);
        this.b = hotSplashAd;
        JSONObject splashResponseContent = OppoAdHelper.getSplashResponseContent(hotSplashAd);
        String adId = OppoAdHelper.getAdId(splashResponseContent);
        HotSplashAd hotSplashAd2 = this.b;
        a(hotSplashAd2, adId, getFinalPrice(hotSplashAd2), getRealTimePriceFromSDK(this.b), (Bitmap) null, splashResponseContent, false, -1L).b(1116, G.h("noah_oppo_logo"));
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i, i2);
        HotSplashAd hotSplashAd = this.b;
        if (hotSplashAd != null) {
            hotSplashAd.notifyRankLoss(1, "other", i);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i);
        HotSplashAd hotSplashAd = this.b;
        if (hotSplashAd != null) {
            hotSplashAd.notifyRankWin(0);
        }
    }

    public void show(ViewGroup viewGroup) {
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        if (this.b == null || ((d) this).mAdAdapter == null) {
            return;
        }
        viewGroup.addView((View) new e(((d) this).mContext, ((o) this).a), new ViewGroup.LayoutParams(-1, -1));
        this.b.showAd(getActivity());
    }
}
