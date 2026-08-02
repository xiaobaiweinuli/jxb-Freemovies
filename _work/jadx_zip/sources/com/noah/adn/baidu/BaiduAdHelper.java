package com.noah.adn.baidu;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.LruCache;
import android.util.Pair;
import com.baidu.mobads.sdk.api.AdSettings;
import com.baidu.mobads.sdk.api.BDAdConfig;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.C;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.baseutil.w;
import com.noah.logger.util.RunLog;
import com.noah.sdk.service.u;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.noah.sdk.util.E;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class BaiduAdHelper {
    public static final String f = "BaiduHelper";
    public static final String[] a = {"mFeedsProd", "p"};
    public static final String[] b = {"mAdProd", "B", "ao"};
    public static final String[] c = {"mAdProd", "Q", "ao"};
    public static final String[] d = {"mInterstitialAd", "mNativeInterstitialAdProd", "m", "adProdTemplate", "g", "I"};
    public static volatile AtomicInteger e = new AtomicInteger(1);
    public static final List<AdnInitCallback> g = new ArrayList();
    public static final ReentrantLock h = new ReentrantLock();
    public static final AtomicBoolean i = new AtomicBoolean(false);

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ComponentCallbacks2 {
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i == 5 || i == 10 || i == 15 || i == 20 || i == 40 || i == 60 || i == 80) {
                RunLog.i(BaiduAdHelper.f, "百度视频广告图片缓存清理", new Object[0]);
                BDAdConfig.clearMemoryCache();
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public enum b {
        Intersititial,
        Reward
    }

    public static int a(int i2) {
        if (i2 >= 0 && i2 <= 100) {
            return 2;
        }
        if (i2 == 103) {
            return 4;
        }
        if (i2 == 101) {
            return 3;
        }
        return i2 == 102 ? 5 : 1;
    }

    public static boolean b(NativeResponse nativeResponse) {
        return NativeResponse.MaterialType.VIDEO == nativeResponse.getMaterialType();
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        if (e.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (e.get() == 2) {
            g.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        return AdSettings.getSDKVersion();
    }

    public static void a(com.noah.sdk.business.engine.a aVar, String str, String str2) {
        if (aVar == null) {
            v.a(f, "invalidate input params, activity is null or app key is empty", new String[0]);
            return;
        }
        if (e.compareAndSet(1, 2)) {
            new BDAdConfig.Builder().setAppName(str2).setAppsid(str).build(aVar.getAppContext()).init();
            MobadsPermissionSettings.setPermissionReadDeviceID(false);
            MobadsPermissionSettings.setPermissionAppList(false);
            MobadsPermissionSettings.setPermissionLocation(false);
            MobadsPermissionSettings.setLimitPersonalAds(!B.a(7));
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            boolean z = aVar.e().getGlobalSdkConfigInt("enable_baidu_image_cache_clear", 1) == 1;
            if (Build.VERSION.SDK_INT < 26 && z) {
                aVar.getAppContext().registerComponentCallbacks(new a());
            }
            e.set(3);
            List<AdnInitCallback> list = g;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AdnInitCallback adnInitCallback = (AdnInitCallback) it.next();
                if (adnInitCallback != null) {
                    adnInitCallback.success();
                }
                it.remove();
            }
            a();
            v.a("Noah-Core", "", "", f, new String[]{"baidu init use appkey = " + str});
        }
    }

    public static JSONObject b(Object obj, String... strArr) {
        Object a2 = com.noah.sdk.business.monitor.d.a(obj, strArr);
        if (a2 instanceof JSONObject) {
            return (JSONObject) a2;
        }
        return null;
    }

    public static SdkAdDetail b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        SdkAdDetail sdkAdDetail = new SdkAdDetail();
        sdkAdDetail.adId = jSONObject.optString("id");
        sdkAdDetail.clickUrls.add(new Pair(jSONObject.optString("curl"), "other"));
        sdkAdDetail.creativeUrls.add(jSONObject.optString("w_picurl"));
        return sdkAdDetail;
    }

    public static b a(com.noah.sdk.business.config.server.a aVar) {
        return aVar.e() == 5 ? b.Intersititial : b.Reward;
    }

    public static int a(NativeResponse nativeResponse) {
        return a(nativeResponse, false, false);
    }

    public static int a(NativeResponse nativeResponse, boolean z, boolean z2) {
        int mainPicWidth = nativeResponse.getMainPicWidth();
        int mainPicHeight = nativeResponse.getMainPicHeight();
        if (NativeResponse.MaterialType.VIDEO == nativeResponse.getMaterialType()) {
            return mainPicWidth >= mainPicHeight ? z ? 1 : 4 : z ? 9 : 5;
        }
        List multiPicUrls = nativeResponse.getMultiPicUrls();
        if (multiPicUrls != null && !multiPicUrls.isEmpty()) {
            return multiPicUrls.size() == 1 ? mainPicWidth >= mainPicHeight ? 1 : 9 : mainPicWidth >= mainPicHeight ? z2 ? 1 : 3 : z2 ? 9 : 3;
        }
        if (F.c(nativeResponse.getImageUrl())) {
            return mainPicWidth >= mainPicHeight ? 1 : 9;
        }
        return -1;
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("id");
    }

    public static JSONObject a(Object obj, String... strArr) {
        Object a2 = com.noah.sdk.business.monitor.d.a(obj, strArr);
        if (!(a2 instanceof JSONObject)) {
            return null;
        }
        try {
            Object obj2 = ((JSONObject) a2).getJSONArray("ad").get(0);
            if (obj2 instanceof JSONObject) {
                return (JSONObject) obj2;
            }
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void a() {
        Object a2;
        if (u.o().e().getGlobalSdkConfigInt("bd_modify_cache_size_enable", 1) == 1 && i.compareAndSet(false, true)) {
            try {
                Class loadClass = com.noah.sdk.business.engine.a.h().loadClass("com.baidu.mobads.container.util.b.a");
                if (loadClass == null || (a2 = E.a(loadClass, "a", new Class[]{Context.class}, new Object[]{com.noah.sdk.business.engine.a.c()})) == null) {
                    return;
                }
                a(a2, "m");
                a(a2, "n");
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Object obj, String str) {
        Object a2 = C.a(obj, str);
        if ((a2 instanceof LruCache) && w.a((LruCache) a2, 2)) {
            RunLog.d(f, "resize " + str + " size success", new Object[0]);
        }
    }
}
