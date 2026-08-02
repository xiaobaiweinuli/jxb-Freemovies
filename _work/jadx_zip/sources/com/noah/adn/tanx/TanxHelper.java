package com.noah.adn.tanx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.alimm.tanx.core.TanxInitListener;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.bean.BidInfo;
import com.alimm.tanx.core.config.SettingConfig;
import com.alimm.tanx.core.config.TanxConfig;
import com.alimm.tanx.core.image.ILoader;
import com.alimm.tanx.core.image.util.ImageConfig;
import com.alimm.tanx.core.request.TopCreative;
import com.alimm.tanx.core.utils.LogStatus;
import com.alimm.tanx.ui.TanxSdk;
import com.noah.api.IGlideLoader;
import com.noah.api.bean.GifConfig;
import com.noah.api.delegate.IGlidLoaderListener;
import com.noah.api.delegate.ImageDecodeListener;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.splash.constant.a;
import com.noah.sdk.common.glide.SdkImgLoader;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.J;
import com.noah.sdk.util.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxHelper {
    public static final String a = "TanxHelper";
    public static int b;
    public static final List<AdnInitCallback> c = new ArrayList();
    public static final ReentrantLock d = new ReentrantLock();

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ILoader {
        public final /* synthetic */ com.noah.sdk.business.engine.a a;

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.tanx.TanxHelper$a$a, reason: collision with other inner class name */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class C0006a implements ImageDecodeListener {
            public final /* synthetic */ ImageConfig.ImageBitmapCallback a;

            public C0006a(ImageConfig.ImageBitmapCallback imageBitmapCallback) {
                this.a = imageBitmapCallback;
            }

            public void onImageDecoded(String str, boolean z, Bitmap bitmap) {
                if (z && bitmap != null && !bitmap.isRecycled()) {
                    ImageConfig.ImageBitmapCallback imageBitmapCallback = this.a;
                    if (imageBitmapCallback != null) {
                        imageBitmapCallback.onSuccess(bitmap);
                        return;
                    }
                    return;
                }
                ImageConfig.ImageBitmapCallback imageBitmapCallback2 = this.a;
                if (imageBitmapCallback2 != null) {
                    imageBitmapCallback2.onFailure(str + " download error");
                }
            }

            public BitmapFactory.Options onImageDownloaded(String str, boolean z, String str2) {
                return null;
            }
        }

        public a(com.noah.sdk.business.engine.a aVar) {
            this.a = aVar;
        }

        public void load(ImageConfig imageConfig, ImageConfig.ImageBitmapCallback imageBitmapCallback) {
            SdkImgLoader.getInstance().decodeNetImage(imageConfig.getUrl(), new C0006a(imageBitmapCallback));
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x0055 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #0 {all -> 0x0059, blocks: (B:10:0x0004, B:12:0x000a, B:14:0x0014, B:16:0x002f, B:18:0x0036, B:5:0x0055), top: B:9:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void loadGif(com.alimm.tanx.core.image.util.GifConfig r4, com.alimm.tanx.core.image.util.ImageConfig.GifCallback r5) {
            /*
                r3 = this;
                java.lang.String r0 = ""
                if (r4 == 0) goto L51
                android.widget.ImageView r1 = r4.getGifView()     // Catch: java.lang.Throwable -> L59
                if (r1 == 0) goto L51
                java.lang.String r1 = r4.getGifUrl()     // Catch: java.lang.Throwable -> L59
                boolean r1 = com.noah.baseutil.F.b(r1)     // Catch: java.lang.Throwable -> L59
                if (r1 != 0) goto L2f
                com.noah.api.bean.GifConfig r0 = new com.noah.api.bean.GifConfig     // Catch: java.lang.Throwable -> L59
                android.widget.ImageView r1 = r4.getGifView()     // Catch: java.lang.Throwable -> L59
                java.lang.String r2 = r4.getGifUrl()     // Catch: java.lang.Throwable -> L59
                r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L59
                android.widget.ImageView r4 = r4.getGifView()     // Catch: java.lang.Throwable -> L59
                android.content.Context r4 = r4.getContext()     // Catch: java.lang.Throwable -> L59
                com.noah.sdk.business.engine.a r1 = r3.a     // Catch: java.lang.Throwable -> L59
                com.noah.adn.tanx.TanxHelper.a(r4, r1, r0, r5)     // Catch: java.lang.Throwable -> L59
                return
            L2f:
                int r1 = r4.getGifRes()     // Catch: java.lang.Throwable -> L59
                r2 = -1
                if (r1 == r2) goto L53
                com.noah.api.bean.GifConfig r0 = new com.noah.api.bean.GifConfig     // Catch: java.lang.Throwable -> L59
                android.widget.ImageView r1 = r4.getGifView()     // Catch: java.lang.Throwable -> L59
                int r2 = r4.getGifRes()     // Catch: java.lang.Throwable -> L59
                r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L59
                android.widget.ImageView r4 = r4.getGifView()     // Catch: java.lang.Throwable -> L59
                android.content.Context r4 = r4.getContext()     // Catch: java.lang.Throwable -> L59
                com.noah.sdk.business.engine.a r1 = r3.a     // Catch: java.lang.Throwable -> L59
                com.noah.adn.tanx.TanxHelper.a(r4, r1, r0, r5)     // Catch: java.lang.Throwable -> L59
                return
            L51:
                java.lang.String r0 = "imageView对象为空"
            L53:
                if (r5 == 0) goto L5d
                r5.onFailure(r0)     // Catch: java.lang.Throwable -> L59
                goto L5d
            L59:
                r4 = move-exception
                com.noah.logger.NHLogger.sendException(r4)
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tanx.TanxHelper.a.loadGif(com.alimm.tanx.core.image.util.GifConfig, com.alimm.tanx.core.image.util.ImageConfig$GifCallback):void");
        }

        public void preload(Context context, String str, ILoader.DownloadCallback downloadCallback) {
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements TanxInitListener {
        public void error(int i, String str) {
            RunLog.e(TanxHelper.a, "Tanx init error: " + str, new Object[0]);
            ReentrantLock reentrantLock = TanxHelper.d;
            reentrantLock.lock();
            TanxHelper.b = 3;
            List<AdnInitCallback> list = TanxHelper.c;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AdnInitCallback) it.next()).error(-1, str);
            }
        }

        public void succ() {
            RunLog.i(TanxHelper.a, "Tanx init success", new Object[0]);
            ReentrantLock reentrantLock = TanxHelper.d;
            reentrantLock.lock();
            TanxHelper.b = 2;
            List<AdnInitCallback> list = TanxHelper.c;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AdnInitCallback) it.next()).success();
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements IGlidLoaderListener {
        public final /* synthetic */ ImageConfig.GifCallback a;

        public c(ImageConfig.GifCallback gifCallback) {
            this.a = gifCallback;
        }

        public boolean onLoadFailed() {
            ImageConfig.GifCallback gifCallback = this.a;
            if (gifCallback == null) {
                return false;
            }
            gifCallback.onFailure("");
            return false;
        }

        public boolean onResourceReady() {
            ImageConfig.GifCallback gifCallback = this.a;
            if (gifCallback == null) {
                return false;
            }
            gifCallback.onSuccess();
            return false;
        }
    }

    public static void a(com.noah.sdk.business.engine.a aVar, com.noah.sdk.business.config.server.a aVar2) {
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        try {
            int i = b;
            if (i != 1 && i != 2) {
                b = 1;
                HashMap hashMap = new HashMap();
                if (aVar.e().b(aVar2.U(), "noah_uservalue", -1) == 1) {
                    String c2 = aVar.e().c();
                    if (F.c(c2)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c2);
                        hashMap.put("quality", arrayList);
                        RunLog.i(a, "tanx user tag = " + c2, new Object[0]);
                    }
                }
                TanxConfig build = new TanxConfig.Builder().setUserTag(hashMap).appName(aVar2.o()).appId(aVar.e().b(aVar2.U(), "tanx_app_id", "2348450172")).appKey(aVar2.f()).appSecret(aVar.e().b(aVar2.U(), "tanx_secret", "0f67ba99fae50f637aea8831588ab734")).oaid(J.c()).oaidSwitch(false).imei(g.e(aVar.getAppContext())).debug(false).logStatus(LogStatus.LOG_ALL_CLOSE).dark(new SettingConfig().setNightConfig()).imageLoader(new a(aVar)).build();
                b = 1;
                RunLog.i(a, "Tanx init, state = " + b + ", appContext = " + com.noah.sdk.business.engine.a.c() + ", config = " + build, new Object[0]);
                TanxSdk.init(com.noah.sdk.business.engine.a.b(), build, new b());
                reentrantLock.unlock();
                return;
            }
            RunLog.w(a, "Tanx init skip, state = %d", new Object[]{Integer.valueOf(i)});
            reentrantLock.unlock();
        } catch (Throwable th) {
            try {
                b = 3;
                RunLog.e(a, "Tanx init error, ", th, new Object[0]);
            } finally {
                d.unlock();
            }
        }
    }

    public static a.b b(com.noah.sdk.business.adn.adapter.a aVar) {
        String b2 = aVar.f().c().e().b(aVar.l().U(), "tanx_native_splash_ske", "-1");
        a.b bVar = a.b.o;
        if (bVar.d.equals(b2)) {
            return bVar;
        }
        a.b bVar2 = a.b.m;
        if (bVar2.d.equals(b2)) {
            return bVar2;
        }
        a.b bVar3 = a.b.n;
        if (bVar3.d.equals(b2)) {
            return bVar3;
        }
        return null;
    }

    public static boolean c(com.noah.sdk.business.engine.c cVar) {
        boolean z = cVar.c().e().b(cVar.getSlotKey(), "splash_shake_control", 1) == 1;
        if (cVar.getRequestInfo().forbidSplashShakeStyle) {
            return false;
        }
        return z;
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        if (b <= 1) {
            List<AdnInitCallback> list = c;
            if (list.size() < 100) {
                list.add(adnInitCallback);
                reentrantLock.unlock();
                return;
            }
        }
        if (b == 2) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        String str;
        try {
            str = TanxSdk.getSDKManager().getSDKVersion();
        } catch (Throwable unused) {
            str = null;
        }
        return F.b(str) ? com.noah.sdk.business.config.server.a.a("com.tanx", "TanxUISDK") : str;
    }

    public static JSONObject b(ITanxAd iTanxAd) {
        try {
            return new JSONObject(iTanxAd.getBidInfo().getRawJsonStr());
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String b(com.noah.sdk.business.engine.c cVar) {
        String b2 = cVar.c().e().b(cVar.getSlotKey(), "tanx_shake_accelertion", "");
        if (cVar.getRequestInfo().appParams == null) {
            return b2;
        }
        String str = (String) cVar.getRequestInfo().appParams.get("tanx_shake_accelertion");
        return (F.c(str) && str.split(",").length == 4) ? str : b2;
    }

    public static int a(ITanxFeedAd iTanxFeedAd, boolean z) {
        if (iTanxFeedAd.getBidInfo() == null || iTanxFeedAd.getBidInfo().getCreativeItem() == null) {
            return -1;
        }
        return iTanxFeedAd.getAdType() == 11 ? z ? 1 : 4 : iTanxFeedAd.getAdType() == 13 ? z ? 9 : 5 : Integer.parseInt(iTanxFeedAd.getBidInfo().getCreativeItem().getImageWidth()) >= Integer.parseInt(iTanxFeedAd.getBidInfo().getCreativeItem().getImageHeight()) ? 1 : 9;
    }

    public static void a(Context context, com.noah.sdk.business.engine.a aVar, GifConfig gifConfig, ImageConfig.GifCallback gifCallback) {
        IGlideLoader glideLoader = aVar.getShellGlobalConfig().getGlideLoader();
        if (glideLoader != null) {
            glideLoader.loadGif(context, gifConfig, new c(gifCallback));
        } else if (gifCallback != null) {
            gifCallback.onFailure("");
        }
    }

    public static int a(com.noah.sdk.business.adn.adapter.a aVar) {
        return aVar.f().c().e().b(aVar.l().U(), "tanx_native_splash_ske_angle", 35);
    }

    public static String a(ITanxAd iTanxAd) {
        return iTanxAd.getBidInfo().getRawJsonStr();
    }

    public static int a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.adn.adapter.a aVar) {
        if (com.noah.sdk.util.a.b(cVar.getRequestInfo(), aVar.m()) != null) {
            int i = com.noah.sdk.util.a.a(cVar.getRequestInfo(), aVar.m()) ? 7 : 2;
            v.d("Noah-Temp", a, new String[]{"", "", "", "splash_type 最终决定的展示样式(该广告位置配置了模板) : " + i});
            return i;
        }
        int b2 = cVar.c().e().b(cVar.getSlotKey(), "splash_showtype", 2);
        v.a(a, "", "", "", new String[]{"splash_type adm 打包配置的开屏默认值:2, SSP配置的值:" + b2});
        if (b2 == 4 && !c(cVar)) {
            b2 = 2;
        }
        int i2 = (b2 == 1 || b2 == 2 || b2 == 3 || b2 == 4) ? b2 : 2;
        v.a(a, "", "", "", new String[]{"splash_type adm 确定最终决定的展示样式:" + i2});
        return i2;
    }

    public static String a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.ad.g gVar) {
        int i;
        String U2 = gVar.U2();
        if (F.c(U2)) {
            i = 2;
        } else {
            U2 = b(cVar);
            i = 1;
        }
        if (F.c(U2)) {
            gVar.b("spl_sens_v", U2);
            gVar.b("sens_data_from", String.valueOf(i));
            gVar.b("sens_data_value", String.valueOf(0));
        }
        return U2;
    }

    public static boolean a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        return cVar.c().e().a(cVar.getSlotKey(), aVar.i(), "sdk_shake_clickable", 1) == 1;
    }

    public static int a(com.noah.sdk.business.engine.c cVar) {
        return cVar.c().e().b(cVar.getSlotKey(), "tanx_native_splash_duration", 5);
    }

    public static void a(com.noah.sdk.business.engine.c cVar, List<TopCreative> list) {
        String str = cVar.getRequestInfo().tanxPreviewCreativeId;
        if (F.c(str)) {
            list.add(new TopCreative(str));
        }
    }

    public static void a(BidInfo bidInfo, com.noah.sdk.business.ad.g gVar) {
        if (bidInfo == null || bidInfo.getExtendData() == null || !"1".equals(bidInfo.getExtendData().get("is_preview"))) {
            return;
        }
        gVar.b("is_preview", "1");
        gVar.b(1226, Boolean.TRUE);
    }
}
