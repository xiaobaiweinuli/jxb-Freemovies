package com.noah.adn.kuaishou;

import android.content.Context;
import android.location.Location;
import android.util.Pair;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.KsCustomController;
import com.kwad.sdk.api.KsInitCallback;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.KSLifecycleObserver;
import com.kwad.sdk.core.imageloader.cache.memory.impl.FuzzyKeyMemoryCache;
import com.kwad.sdk.core.imageloader.cache.memory.impl.LruMemoryCache;
import com.kwad.sdk.core.imageloader.core.ImageLoader;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.C;
import com.noah.baseutil.F;
import com.noah.baseutil.p;
import com.noah.logger.util.RunLog;
import com.noah.sdk.service.u;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.noah.sdk.util.J;
import com.noah.sdk.util.PrivacyInfoHelper;
import com.noah.sdk.util.g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class KuaiShouAdHelper {
    public static final String b = "KuaiShouHelper";
    public static volatile AtomicInteger a = new AtomicInteger(1);
    public static final ReentrantLock c = new ReentrantLock();
    public static final List<AdnInitCallback> d = new ArrayList();
    public static final String[] e = {"mAdTemplate", "mOriginJString"};
    public static final String[] f = {"mAdTemplate", "mOriginJString"};
    public static final String[] g = {"mAdTemplate", "mOriginJString"};
    public static final String[] h = {"mAdTemplate", "mOriginJString"};
    public static final AtomicBoolean i = new AtomicBoolean(false);

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends KsCustomController {
        public boolean canReadInstalledPackages() {
            return false;
        }

        public boolean canReadLocation() {
            return false;
        }

        public boolean canUseMacAddress() {
            return false;
        }

        public boolean canUseNetworkState() {
            return false;
        }

        public boolean canUseOaid() {
            return false;
        }

        public boolean canUsePhoneState() {
            return false;
        }

        public boolean canUseStoragePermission() {
            return false;
        }

        public String getAndroidId() {
            return g.a();
        }

        public String getImei() {
            return g.e(com.noah.sdk.business.engine.a.c());
        }

        public String[] getImeis() {
            return new String[]{g.e(com.noah.sdk.business.engine.a.c())};
        }

        public List<String> getInstalledPackages() {
            return Collections.emptyList();
        }

        public Location getLocation() {
            return PrivacyInfoHelper.getLocation();
        }

        public String getMacAddress() {
            return g.g(com.noah.sdk.business.engine.a.c());
        }

        public String getOaid() {
            return J.c();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements KsInitCallback {
        public void onFail(int i, String str) {
            RunLog.i(KuaiShouAdHelper.b, "ks init error: " + i + " " + str, new Object[0]);
        }

        public void onSuccess() {
            RunLog.i(KuaiShouAdHelper.b, "ks init success", new Object[0]);
        }
    }

    public static void a(com.noah.sdk.business.engine.c cVar, String str, String str2) {
        if (a.compareAndSet(1, 2) && b(cVar, str, str2)) {
            ReentrantLock reentrantLock = c;
            reentrantLock.lock();
            a.set(3);
            List<AdnInitCallback> list = d;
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
        }
    }

    public static void b() {
    }

    public static void c() {
        if (u.o().e().getGlobalSdkConfigInt("ks_modify_cache_size_enable", 1) == 1 && ImageLoader.getInstance().isInited()) {
            try {
                if (i.compareAndSet(false, true)) {
                    FuzzyKeyMemoryCache memoryCache = ImageLoader.getInstance().getMemoryCache();
                    if (memoryCache instanceof FuzzyKeyMemoryCache) {
                        Object a2 = C.a(memoryCache, "cache");
                        if (a2 instanceof LruMemoryCache) {
                            C.a(a2, "maxSize", 5242880);
                            C.a(a2, "trimToSize", new Class[]{Integer.class}, new Object[]{5242880});
                            RunLog.d(b, "resize cache size success", new Object[0]);
                        } else {
                            com.noah.sdk.util.d.a("FuzzyKeyMemoryCache not find cache field or cache is not LruMemoryCache");
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        if (a.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (a.get() == 2) {
            d.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        String str;
        try {
            str = KsAdSDKImpl.get().getSDKVersion();
        } catch (Throwable unused) {
            str = null;
        }
        return F.b(str) ? KsAdSDK.getSDKVersion() : str;
    }

    public static boolean b(com.noah.sdk.business.engine.c cVar, String str, String str2) {
        if (p.e()) {
            return false;
        }
        Context appContext = cVar.c().getAppContext();
        KSLifecycleObserver.getInstance().init(appContext);
        KsAdSDK.init(appContext, new SdkConfig.Builder().appId(str).appName(str2).showNotification(true).setInitCallback(new b()).customController(new a()).build());
        KsAdSDK.setPersonalRecommend(B.a(8));
        KsAdSDK.start();
        return true;
    }

    public static boolean a() {
        return a.get() == 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
    
        if (r6 != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(com.kwad.sdk.api.KsNativeAd r4, boolean r5, boolean r6) {
        /*
            boolean r0 = a(r4)
            r1 = 9
            r2 = 1
            r3 = -1
            if (r0 == 0) goto L2f
            int r6 = r4.getMaterialType()
            r0 = 8
            if (r0 != r6) goto L15
            r1 = 13
            goto L62
        L15:
            com.kwad.sdk.api.KsImage r4 = r4.getVideoCoverImage()
            if (r4 == 0) goto L61
            int r6 = r4.getWidth()
            int r4 = r4.getHeight()
            if (r6 < r4) goto L2a
            if (r5 == 0) goto L28
            goto L5a
        L28:
            r1 = 4
            goto L62
        L2a:
            if (r5 == 0) goto L2d
            goto L62
        L2d:
            r1 = 5
            goto L62
        L2f:
            java.util.List r4 = r4.getImageList()
            if (r4 == 0) goto L61
            int r5 = r4.size()
            if (r5 <= 0) goto L61
            r5 = 0
            java.lang.Object r5 = r4.get(r5)
            com.kwad.sdk.api.KsImage r5 = (com.kwad.sdk.api.KsImage) r5
            if (r5 != 0) goto L45
            return r3
        L45:
            int r0 = r5.getWidth()
            int r5 = r5.getHeight()
            int r4 = r4.size()
            if (r4 != r2) goto L56
            if (r0 < r5) goto L62
            goto L5a
        L56:
            if (r0 < r5) goto L5c
            if (r6 == 0) goto L5f
        L5a:
            r1 = r2
            goto L62
        L5c:
            if (r6 == 0) goto L5f
            goto L62
        L5f:
            r1 = 3
            goto L62
        L61:
            r1 = r3
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.kuaishou.KuaiShouAdHelper.a(com.kwad.sdk.api.KsNativeAd, boolean, boolean):int");
    }

    public static boolean a(KsNativeAd ksNativeAd) {
        return 1 == ksNativeAd.getMaterialType() || 8 == ksNativeAd.getMaterialType();
    }

    public static String a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("adInfo");
            if (optJSONArray != null && optJSONArray.length() > 0 && (optJSONObject = optJSONArray.optJSONObject(0).optJSONObject("adBaseInfo")) != null) {
                return optJSONObject.optString("creativeId");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return "";
    }

    public static JSONObject a(Object obj, String... strArr) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("mAdTemplate");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            Field declaredField2 = obj2.getClass().getDeclaredField("mOriginJString");
            declaredField2.setAccessible(true);
            Object obj3 = declaredField2.get(obj2);
            if (obj3 instanceof JSONObject) {
                return (JSONObject) obj3;
            }
            if (obj3 instanceof String) {
                return new JSONObject((String) obj3);
            }
            return null;
        } catch (Throwable th) {
            RunLog.i(b, th.getMessage(), new Object[0]);
            return null;
        }
    }

    public static SdkAdDetail b(JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        SdkAdDetail sdkAdDetail = new SdkAdDetail();
        try {
            JSONArray optJSONArray2 = jSONObject.optJSONArray("adInfo");
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                JSONObject optJSONObject = optJSONArray2.optJSONObject(0);
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("adBaseInfo");
                if (optJSONObject2 != null) {
                    sdkAdDetail.adId = optJSONObject2.optString("creativeId");
                    sdkAdDetail.clickUrls.add(new Pair(optJSONObject2.optString("clickUrl"), "other"));
                }
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("adMaterialInfo");
                if (optJSONObject3 != null && (optJSONArray = optJSONObject3.optJSONArray("materialFeature")) != null && optJSONArray.length() > 0 && (jSONObject2 = optJSONArray.getJSONObject(0)) != null) {
                    sdkAdDetail.creativeUrls.add(jSONObject2.optString("materialUrl"));
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return sdkAdDetail;
    }
}
