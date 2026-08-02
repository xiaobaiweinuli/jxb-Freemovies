package com.noah.adn.tanx.nativesplash;

import android.content.Context;
import com.alimm.tanx.core.TanxCoreSdk;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.reward.model.VideoParam;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.noah.adn.tanx.TanxHelper;
import com.noah.api.AdError;
import com.noah.logger.NHLogger;
import com.noah.sdk.business.adn.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class f {
    public com.noah.sdk.business.engine.c a;
    public com.noah.sdk.business.config.server.a b;
    public ITanxRequestLoader c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class a implements ITanxRequestLoader.ITanxRequestListener<ITanxFeedAd> {
        public final b.b<ITanxFeedAd> a;
        public final com.noah.sdk.business.config.server.a b;

        public a(com.noah.sdk.business.config.server.a aVar, b.b<ITanxFeedAd> bVar) {
            this.a = bVar;
            this.b = aVar;
        }

        public void onError(TanxError tanxError) {
            try {
                this.a.a(new AdError(tanxError.getCode(), tanxError.getMessage()));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onSuccess(List<ITanxFeedAd> list) {
            try {
                this.a.onAdLoaded(list);
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onTimeOut() {
            try {
                onError(new TanxError("", -1, "tanx timeout"));
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    public f(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        this.a = cVar;
        this.b = aVar;
    }

    public void a(Context context, b.d<ITanxFeedAd> dVar) {
        if (this.c == null) {
            this.c = TanxCoreSdk.getSDKManager().createRequestLoader(context);
        }
        if (this.c != null && dVar != null && dVar.d != null) {
            ArrayList arrayList = new ArrayList();
            TanxHelper.a(this.a, arrayList);
            this.c.request(new TanxAdSlot.Builder().adCount(dVar.a).pid(this.b.F()).adType(2).setCacheUnderWifi(true).setPlayUnderWifi(true).setNotAutoPlay(false).setPreviewCreatives(arrayList).setVideoParam(new VideoParam(true, false)).build(), new a(this.b, dVar.d));
            return;
        }
        dVar.d.a(new AdError(-1, "tanx create request loader null"));
    }

    public ITanxRequestLoader a() {
        return this.c;
    }
}
