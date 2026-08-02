package com.noah.adn.qumeng;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.noah.api.AdError;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.o;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.ui.e;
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
public class QumengSplashAdn extends o<IMultiAdObject> {
    public static final String b = "QumengSplashAdn";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements AdRequestParam.ADLoadListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onADLoaded(IMultiAdObject iMultiAdObject) {
            ((d) QumengSplashAdn.this).mAds = Collections.singletonList(iMultiAdObject);
            this.a.d.onAdLoaded(((d) QumengSplashAdn.this).mAds);
            Log.i(QumengSplashAdn.b, "onADLoaded");
        }

        public void onAdFailed(String str) {
            RunLog.e(QumengSplashAdn.b, "onAdFailed" + str, new Object[0]);
            this.a.d.a(new AdError(str));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements IMultiAdObject.SplashEventListener {
        public b() {
        }

        public void onObClicked() {
            RunLog.d(QumengSplashAdn.b, "onAdClick", new Object[0]);
            QumengSplashAdn qumengSplashAdn = QumengSplashAdn.this;
            qumengSplashAdn.sendClickCallBack(((d) qumengSplashAdn).mAdAdapter);
        }

        public void onObShow() {
            RunLog.d(QumengSplashAdn.b, "onAdClick", new Object[0]);
            ((d) QumengSplashAdn.this).mAdTask.a(97, new String[]{((d) QumengSplashAdn.this).mAdnInfo.j(), ((d) QumengSplashAdn.this).mAdnInfo.F()});
            QumengSplashAdn qumengSplashAdn = QumengSplashAdn.this;
            qumengSplashAdn.sendShowCallBack(((d) qumengSplashAdn).mAdAdapter);
        }

        public void onObSkip() {
            RunLog.d(QumengSplashAdn.b, "onAdSkip", new Object[0]);
            QumengSplashAdn qumengSplashAdn = QumengSplashAdn.this;
            qumengSplashAdn.sendAdEventCallBack(((d) qumengSplashAdn).mAdAdapter, 10, null);
        }

        public void onObTimeOver() {
            RunLog.d(QumengSplashAdn.b, "onAdTimeOver2", new Object[0]);
            QumengSplashAdn qumengSplashAdn = QumengSplashAdn.this;
            qumengSplashAdn.sendAdEventCallBack(((d) qumengSplashAdn).mAdAdapter, 11, null);
        }
    }

    public QumengSplashAdn(com.noah.sdk.business.config.server.a aVar, c cVar) {
        super(aVar, cVar);
        QumengHelper.initIfNeeded(cVar.c(), aVar);
    }

    public void destroy() {
        QumengMediaURL.getInstance().clear(((d) this).mAdAdapter);
        RunLog.i(b, "Qumeng destroy", new Object[0]);
        if (((d) this).mAds.get(0) != null) {
            ((IMultiAdObject) ((d) this).mAds.get(0)).destroy();
        }
        ((d) this).mAdTask.a(71, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void fetchAd(b.d<IMultiAdObject> dVar) {
        super.fetchAd(dVar);
        IMultiAdRequest createAdRequest = AiClkAdManager.getInstance().createAdRequest();
        if (createAdRequest != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("countdown_time", 5);
            createAdRequest.invokeADV(new AdRequestParam.Builder().adslotID(((d) this).mAdnInfo.F()).adType(6).adLoadListener(new a(dVar)).extraBundle(bundle).build());
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (obj instanceof IMultiAdObject) {
            double ecpm = ((IMultiAdObject) obj).getECPM();
            if (Double.isNaN(ecpm)) {
                return -1.0d;
            }
            return ecpm;
        }
        return super/*com.noah.sdk.business.adn.d*/.getRealTimePriceFromSDK(obj);
    }

    public boolean isReadyForShowImpl() {
        return false;
    }

    public boolean isValid() {
        return QumengHelper.isValid(((d) this).mAds);
    }

    public void onAdResponse(List<IMultiAdObject> list) {
        String str;
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        if (list != null && list.size() > 0) {
            IMultiAdObject iMultiAdObject = list.get(0);
            v.a("Noah-Core", ((d) this).mAdTask.D(), ((d) this).mAdTask.getSlotKey(), b, new String[]{"onAdLoaded"});
            JSONObject responseContent = QumengHelper.getResponseContent(iMultiAdObject, QumengHelper.d);
            if (responseContent == null) {
                str = "";
            } else {
                str = QumengHelper.getAdId(responseContent);
            }
            b(iMultiAdObject, str, getFinalPrice(iMultiAdObject), getRealTimePriceFromSDK(iMultiAdObject), (Bitmap) null, responseContent, (SdkAdDetail) null, false, -1L);
            com.noah.sdk.business.detective.c.a(((d) this).mAdnInfo);
            return;
        }
        RunLog.e(b, "ads empty", new Object[0]);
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

    public void show(ViewGroup viewGroup) {
        ((d) this).mAdTask.a(106, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
        if (((d) this).mAds.get(0) == null) {
            NHLogger.sendException("qumeng show error, mAds is empty");
            return;
        }
        RunLog.i(b, "qumeng show", new Object[0]);
        QumengMediaURL.getInstance().handleShowAd(((d) this).mAdAdapter);
        ((IMultiAdObject) ((d) this).mAds.get(0)).showSplashView(viewGroup, new b());
        viewGroup.addView((View) new e(((d) this).mContext, ((o) this).a), new ViewGroup.LayoutParams(-1, -1));
    }
}
