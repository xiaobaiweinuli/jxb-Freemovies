package com.noah.adn.qumeng;

import android.os.Bundle;
import android.util.Log;
import com.noah.api.AdError;
import com.noah.baseutil.k;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.n;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.util.QumengMediaURL;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.AdRequestParam;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IMultiAdRequest;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class QumengRewardedVideoAdn extends n<IMultiAdObject> {
    public static final String f = "QumengRewardedVideoAdn";
    public boolean e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements AdRequestParam.ADLoadListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            ((d) QumengRewardedVideoAdn.this).mAds = Collections.singletonList(iMultiAdObject);
            this.a.d.onAdLoaded(((d) QumengRewardedVideoAdn.this).mAds);
            Log.i(QumengRewardedVideoAdn.f, "onADLoaded");
        }

        public void onAdFailed(String str) {
            RunLog.e(QumengRewardedVideoAdn.f, "onAdFailed" + str, new Object[0]);
            this.a.d.a(new AdError(str));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements AdRequestParam.ADRewardVideoListener {
        public b() {
        }

        public void onAdClick(Bundle bundle) {
            ((d) QumengRewardedVideoAdn.this).mAdTask.a(98, new String[]{((d) QumengRewardedVideoAdn.this).mAdnInfo.j(), ((d) QumengRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng reward clicked"});
            QumengRewardedVideoAdn qumengRewardedVideoAdn = QumengRewardedVideoAdn.this;
            qumengRewardedVideoAdn.sendClickCallBack(((d) qumengRewardedVideoAdn).mAdAdapter);
        }

        public void onAdClose(Bundle bundle) {
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng reward closed"});
            QumengRewardedVideoAdn.this.i();
        }

        public void onAdShow(Bundle bundle) {
            ((d) QumengRewardedVideoAdn.this).mAdTask.a(97, new String[]{((d) QumengRewardedVideoAdn.this).mAdnInfo.j(), ((d) QumengRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng reward show"});
            QumengRewardedVideoAdn qumengRewardedVideoAdn = QumengRewardedVideoAdn.this;
            qumengRewardedVideoAdn.sendShowCallBack(((d) qumengRewardedVideoAdn).mAdAdapter);
            QumengRewardedVideoAdn qumengRewardedVideoAdn2 = QumengRewardedVideoAdn.this;
            qumengRewardedVideoAdn2.sendAdEventCallBack(((d) qumengRewardedVideoAdn2).mAdAdapter, 1, null);
        }

        public void onReward(Bundle bundle) {
            QumengRewardedVideoAdn.this.g();
            ((d) QumengRewardedVideoAdn.this).mAdTask.a(112, new String[]{((d) QumengRewardedVideoAdn.this).mAdnInfo.j(), ((d) QumengRewardedVideoAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng rewarded"});
            QumengRewardedVideoAdn qumengRewardedVideoAdn = QumengRewardedVideoAdn.this;
            qumengRewardedVideoAdn.sendAdEventCallBack(((d) qumengRewardedVideoAdn).mAdAdapter, 3, null);
        }

        public void onSkippedVideo(Bundle bundle) {
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng reward skipped"});
            QumengRewardedVideoAdn.this.i();
        }

        public void onVideoComplete(Bundle bundle) {
            ((d) QumengRewardedVideoAdn.this).mAdTask.a(111, new String[]{((d) QumengRewardedVideoAdn.this).mAdnInfo.j(), ((d) QumengRewardedVideoAdn.this).mAdnInfo.F()});
            QumengRewardedVideoAdn qumengRewardedVideoAdn = QumengRewardedVideoAdn.this;
            qumengRewardedVideoAdn.sendAdEventCallBack(((d) qumengRewardedVideoAdn).mAdAdapter, 4, null);
        }

        public void onVideoError(Bundle bundle) {
            v.a("Noah-Core", ((d) QumengRewardedVideoAdn.this).mAdTask.D(), ((d) QumengRewardedVideoAdn.this).mAdTask.getSlotKey(), QumengRewardedVideoAdn.f, new String[]{"qumeng reward video error"});
        }
    }

    public QumengRewardedVideoAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        QumengHelper.initIfNeeded(cVar.c(), aVar);
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy() {
        RunLog.i(f, "Qumeng destroy", new Object[0]);
        if (((d) this).mAds.get(0) != null) {
            ((IMultiAdObject) ((d) this).mAds.get(0)).destroy();
        }
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void fetchAd(b.d<IMultiAdObject> dVar) {
        super.fetchAd(dVar);
        IMultiAdRequest createAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (createAdRequest != null) {
            createAdRequest.invokeADV(new AdRequestParam.Builder().adslotID(((d) this).mAdnInfo.F()).adType(4).adLoadListener(new a(dVar)).build());
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof IMultiAdObject)) {
            return -1.0d;
        }
        double ecpm = ((IMultiAdObject) obj).getECPM();
        if (Double.isNaN(ecpm)) {
            return -1.0d;
        }
        return ecpm;
    }

    public boolean isValid() {
        return QumengHelper.isValid(((d) this).mAds);
    }

    public void onAdClose() {
        super.onAdClose();
        QumengMediaURL.getInstance().clear(((d) this).mAdAdapter);
    }

    public void onAdResponse(List<IMultiAdObject> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        IMultiAdObject iMultiAdObject = list.get(0);
        v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), f, new String[]{"reward onAdLoad"});
        JSONObject responseContent = QumengHelper.getResponseContent(iMultiAdObject, QumengHelper.c);
        if (responseContent == null) {
            str = "";
        } else {
            str = QumengHelper.getAdId(responseContent);
        }
        a(iMultiAdObject, str, getFinalPrice(iMultiAdObject), getRealTimePriceFromSDK(iMultiAdObject), responseContent);
        com.noah.sdk.business.detective.c.a(((d) this).mAdnInfo);
    }

    public void pause() {
    }

    public void resume() {
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i, i2);
        if (((d) this).mAds.get(0) != null) {
            ((IMultiAdObject) ((d) this).mAds.get(0)).lossNotice(i, "101", "other");
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i);
        if (((d) this).mAds.get(0) != null) {
            ((IMultiAdObject) ((d) this).mAds.get(0)).winNotice(i);
        }
    }

    public void show() {
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        if (k.a(((d) this).mAds)) {
            NHLogger.sendException("qumeng show error, mAds is empty");
            return;
        }
        QumengMediaURL.getInstance().handleShowAd(((d) this).mAdAdapter);
        ((IMultiAdObject) ((d) this).mAds.get(0)).showRewardVideo(getActivity(), new b());
        com.noah.sdk.business.adn.adapter.a aVar = ((d) this).mAdAdapter;
        if (aVar != null) {
            aVar.O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.e) {
            return;
        }
        this.e = true;
        onAdClose();
    }
}
