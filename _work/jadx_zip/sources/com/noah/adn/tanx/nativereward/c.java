package com.noah.adn.tanx.nativereward;

import android.content.Context;
import com.alimm.tanx.core.TanxCoreSdk;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.ad.reward.model.VideoParam;
import com.alimm.tanx.core.ad.loader.ITanxRequestLoader;
import com.alimm.tanx.core.request.TanxAdSlot;
import com.alimm.tanx.core.request.TanxError;
import com.noah.adn.huichuan.constant.d;
import com.noah.adn.tanx.TanxHelper;
import com.noah.api.AdError;
import com.noah.baseutil.k;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.service.u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class c {
    public static final String d = "tanx_native_reward";
    public com.noah.sdk.business.engine.c a;
    public com.noah.sdk.business.config.server.a b;
    public ITanxRequestLoader c;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements b.b<ITanxFeedAd> {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void a() {
        }

        public void onAdLoaded(List<ITanxFeedAd> list) {
            ITanxFeedAd iTanxFeedAd;
            ArrayList arrayList = new ArrayList();
            if (!k.a(list) && (iTanxFeedAd = list.get(0)) != null) {
                c cVar = c.this;
                int a = TanxHelper.a(iTanxFeedAd, d.a(cVar.a, cVar.b));
                c cVar2 = c.this;
                com.noah.adn.tanx.nativereward.b bVar = new com.noah.adn.tanx.nativereward.b(cVar2.a, cVar2.b, iTanxFeedAd, a);
                if (d.a(bVar.c, bVar.getStyle())) {
                    arrayList.add(bVar);
                } else {
                    RunLog.d(c.d, "tanx native reward style is invalid: " + bVar.getStyle(), new Object[0]);
                }
            }
            this.a.d.onAdLoaded(arrayList);
        }

        public void a(AdError adError) {
            this.a.d.a(adError);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class b implements ITanxRequestLoader.ITanxRequestListener<ITanxFeedAd> {
        public final b.b<ITanxFeedAd> a;
        public final com.noah.sdk.business.config.server.a b;

        public b(com.noah.sdk.business.config.server.a aVar, b.b<ITanxFeedAd> bVar) {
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

    public c(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        this.a = cVar;
        this.b = aVar;
    }

    public void a(Context context, b.d<com.noah.adn.tanx.nativereward.b> dVar) {
        if (this.c == null) {
            this.c = TanxCoreSdk.getSDKManager().createRequestLoader(context);
        }
        if (this.c == null) {
            dVar.d.a(new AdError(-1, "tanx create request loader null"));
        } else {
            this.c.request(new TanxAdSlot.Builder().adCount(dVar.a).pid(this.b.F()).adType(2).setCacheUnderWifi(true).setPlayUnderWifi(true).setNotAutoPlay(false).setVideoParam(new VideoParam(u.o().e().a(this.a.getSlotKey(), this.b.i(), "hcsdk_video_play_mutely", 1) == 1, false)).build(), new b(this.b, new a(dVar)));
        }
    }

    public ITanxRequestLoader a() {
        return this.c;
    }
}
