package com.noah.adn.pangolin;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.byazt.js.DownloadInfo;
import com.byazt.wwl.Downloader;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.LocationProvider;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.TTLocation;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.monitor.a;
import com.noah.sdk.service.u;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.noah.sdk.util.J;
import com.noah.sdk.util.PrivacyInfoHelper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PangolinHelper {
    public static final String a = "6.1.1.2";
    public static final String b = "6.1.5.0";
    public static final String c = "6.1.6.8";
    public static final String d = "6.4.2.2";
    public static final String e = "6.4.4.0";
    public static final String f = "6.4.7.5";
    public static final String g = "6.6.0.4";
    public static final String h = "6.8.1.5";
    public static final String i = "6.8.5.3";
    public static final String j = "7.0.1.0";
    public static final String k = "7.1.3.1";
    public static final String l = "native";
    public static final String m = "native_draw";
    public static final String n = "draw";
    public static final String o = "splash";
    public static final String p = "reward";
    public static final String q = "interstitial";
    public static final String z = "PangolinInit";
    public static final List<f> r = new ArrayList();
    public static final List<f> s = new ArrayList();
    public static final List<f> t = new ArrayList();
    public static final List<f> u = new ArrayList();
    public static final List<f> v = new ArrayList();
    public static final List<f> w = new ArrayList();
    public static final ReentrantLock x = new ReentrantLock();
    public static final List<AdnInitCallback> y = new ArrayList();
    public static volatile AtomicInteger A = new AtomicInteger(1);

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends TTCustomController {
        public final /* synthetic */ Context a;

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.pangolin.PangolinHelper$a$a, reason: collision with other inner class name */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class C0003a implements LocationProvider {
            public C0003a() {
            }

            public double getLatitude() {
                Location location = PrivacyInfoHelper.getLocation();
                if (location == null) {
                    return 0.0d;
                }
                return location.getLatitude();
            }

            public double getLongitude() {
                Location location = PrivacyInfoHelper.getLocation();
                if (location == null) {
                    return 0.0d;
                }
                return location.getLongitude();
            }
        }

        public a(Context context) {
            this.a = context;
        }

        public boolean alist() {
            return false;
        }

        public String getAndroidId() {
            return com.noah.sdk.util.g.a();
        }

        public String getDevImei() {
            return com.noah.sdk.util.g.e(this.a);
        }

        public String getDevOaid() {
            return J.c();
        }

        public String getMacAddress() {
            return com.noah.sdk.util.g.g(this.a);
        }

        public LocationProvider getTTLocation() {
            return new C0003a();
        }

        public boolean isCanUseAndroidId() {
            return false;
        }

        public boolean isCanUseLocation() {
            return false;
        }

        public boolean isCanUsePermissionRecordAudio() {
            return false;
        }

        public boolean isCanUsePhoneState() {
            return false;
        }

        public boolean isCanUseWifiState() {
            return false;
        }

        public boolean isCanUseWriteExternal() {
            return false;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements TTAdSdk.Callback {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ JSONArray d;

        public b(String str, String str2, String str3, JSONArray jSONArray) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = jSONArray;
        }

        public void fail(int i, String str) {
            v.a("Noah-Core", "PangolinHelper", new String[]{"Pangolin SDK init fail: " + str});
            ReentrantLock reentrantLock = PangolinHelper.x;
            reentrantLock.lock();
            PangolinHelper.A.set(-1);
            List<AdnInitCallback> list = PangolinHelper.y;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AdnInitCallback adnInitCallback = (AdnInitCallback) it.next();
                if (adnInitCallback != null) {
                    adnInitCallback.error(i, str);
                }
                it.remove();
            }
        }

        public void success() {
            v.a("Noah-Core", "PangolinHelper", new String[]{"Pangolin SDK init success."});
            ReentrantLock reentrantLock = PangolinHelper.x;
            reentrantLock.lock();
            PangolinHelper.A.set(3);
            List<AdnInitCallback> list = PangolinHelper.y;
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
            com.noah.sdk.stats.wa.g.a(2, this.a, this.b, this.c, this.d.length() > 0 ? this.d.toString() : "");
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements TTAppDownloadListener {
        public boolean a = false;
        public boolean b = false;
        public final /* synthetic */ com.noah.sdk.business.engine.c c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a e;
        public final /* synthetic */ d f;

        public c(com.noah.sdk.business.engine.c cVar, Context context, com.noah.sdk.business.adn.adapter.a aVar, d dVar) {
            this.c = cVar;
            this.d = context;
            this.e = aVar;
            this.f = dVar;
        }

        public void onDownloadActive(long j, long j2, String str, String str2) {
            DownloadInfo downloadInfo;
            if (!this.b) {
                this.b = true;
                List allDownloadInfo = Downloader.getInstance(this.d.getApplicationContext()).getAllDownloadInfo();
                if (allDownloadInfo != null && allDownloadInfo.size() > 0) {
                    for (int i = 0; i < allDownloadInfo.size(); i++) {
                        downloadInfo = (DownloadInfo) allDownloadInfo.get(i);
                        if (downloadInfo != null && TextUtils.equals(downloadInfo.getTargetFilePath(), str)) {
                            break;
                        }
                    }
                }
                downloadInfo = null;
                HashMap hashMap = new HashMap(3);
                if (downloadInfo != null) {
                    hashMap.put("package_name", downloadInfo.getPackageName());
                }
                hashMap.put("xijing_sid", this.e.m().H2());
                hashMap.put("xijing_cid", this.e.m().getAssetId());
                this.f.a(this.e, 5, hashMap);
                com.noah.sdk.business.detective.d.a(1, this.e.f().getSlotKey(), this.e.l().i(), hashMap);
            }
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad click apk active"});
        }

        public void onDownloadFailed(long j, long j2, String str, String str2) {
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad click apk download failed"});
            this.f.a(this.e, 6, null);
        }

        public void onDownloadFinished(long j, String str, String str2) {
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad click apk download finished"});
            if (this.a) {
                return;
            }
            this.a = true;
            HashMap hashMap = new HashMap(4);
            hashMap.put("download_file_path", str);
            hashMap.put("app_name", str2);
            hashMap.put("xijing_sid", this.e.m().H2());
            hashMap.put("xijing_cid", this.e.m().getAssetId());
            this.f.a(this.e, 7, hashMap);
            com.noah.sdk.business.detective.d.a(2, this.e.f().getSlotKey(), this.e.l().i(), hashMap);
        }

        public void onDownloadPaused(long j, long j2, String str, String str2) {
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad click apk paused"});
        }

        public void onIdle() {
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad onIdle"});
        }

        public void onInstalled(String str, String str2) {
            v.a("Noah-Core", this.c.D(), this.c.getSlotKey(), PangolinHelper.z, new String[]{"pangolin native ad click apk installed"});
            HashMap hashMap = new HashMap(4);
            hashMap.put("xijing_sid", this.e.m().H2());
            hashMap.put("xijing_cid", this.e.m().getAssetId());
            this.f.a(this.e, 105, hashMap);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface d {
        void a(com.noah.sdk.business.adn.adapter.a aVar, int i, Object obj);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public enum e {
        FeedAd,
        BannerAd,
        DrawAd
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class f {
        public String[] a;
        public String b;

        public f(String[] strArr, String str) {
            this.a = strArr;
            this.b = str;
        }
    }

    public static double a(int i2) {
        if (i2 == 2 || i2 == 4) {
            return 1.5d;
        }
        return (i2 == 15 || i2 == 16) ? 0.5625d : 1.7777777777777777d;
    }

    public static boolean b(int i2) {
        return i2 == 13 || i2 == 14 || i2 == 19;
    }

    public static boolean c(int i2) {
        return i2 == 13 || i2 == 14;
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = x;
        reentrantLock.lock();
        if (A.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (A.get() == 2) {
            y.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static boolean d(int i2) {
        return i2 == 5 || i2 == 9;
    }

    public static String getSdkPluginVer() {
        return TTAdSdk.getAdManager().getPluginVersion();
    }

    public static String getSdkVer() {
        return TTAdSdk.getAdManager().getSDKVersion();
    }

    public static void a(com.noah.sdk.business.engine.c cVar, String str, String str2, boolean z2, String str3) {
        String str4;
        Log.println(6, z, "pangplin-test, Noah call pangolin init: " + System.currentTimeMillis());
        if (B.a(2)) {
            str4 = "";
        } else {
            str4 = "[{\"name\":\"personal_ads_type\",\"value\":\"0\"}]";
        }
        a(com.noah.sdk.business.engine.a.c(), str, str2, z2, new TTLocation(cVar.c().getSdkConfig().getLatitude(), cVar.c().getSdkConfig().getLongtitude()), str4, str3);
    }

    public static boolean b(TTNativeAd tTNativeAd) {
        Map mediaExtraInfo = tTNativeAd.getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            Object obj = mediaExtraInfo.get("live_watch_count");
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue() >= 0;
            }
            Object obj2 = mediaExtraInfo.get("live_room");
            if ((obj2 instanceof JSONObject) && ((JSONObject) obj2).optInt("watch_count", -1) >= 0) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ JSONObject c(Object obj) {
        try {
            for (Method method : obj.getClass().getDeclaredMethods()) {
                if (method.getReturnType() == JSONObject.class && method.getParameterTypes().length == 0) {
                    method.setAccessible(true);
                    JSONObject jSONObject = (JSONObject) method.invoke(obj, null);
                    if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("ext"))) {
                        return jSONObject;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("title");
    }

    public static void a(Context context, String str, String str2, boolean z2, String str3, String str4) {
        a(context, str, str2, z2, null, str3, str4);
    }

    public static void a(Context context, String str, String str2, boolean z2, TTLocation tTLocation, String str3, String str4) {
        a(context, str, str2, z2, tTLocation, str3, str4, 0);
    }

    public static void a(Context context, String str, String str2, boolean z2, TTLocation tTLocation, String str3, String str4, int i2) {
        if (!A.compareAndSet(1, 2)) {
            RunLog.w(z, "pangolin init skip", new Object[0]);
            return;
        }
        v.a("Noah-Core", z, new String[]{"init pangolin:  appid: " + str + " appName: " + str2 + " useLocation: " + z2 + " extraData: " + str4});
        if (!F.b(str) && !F.b(str2)) {
            TTAdConfig.Builder builder = new TTAdConfig.Builder();
            builder.appId(str);
            builder.appName(str2);
            builder.debug(false);
            builder.titleBarTheme(1).allowShowNotify(true).customController(new a(context)).directDownloadNetworkType(new int[]{4, 5}).supportMultiProcess(false);
            JSONArray jSONArray = new JSONArray();
            try {
                if (F.c(str3)) {
                    JSONArray jSONArray2 = new JSONArray(str3);
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        jSONArray.put(jSONArray2.optJSONObject(i3));
                    }
                }
                if (u.o().e().getGlobalSdkConfigInt("pgl_op_ems", 0) == 1) {
                    String f2 = u.o().e().f();
                    if (F.c(f2)) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", "user_embedding");
                        jSONObject.put("value", f2);
                        jSONArray.put(jSONObject);
                    }
                }
                if (jSONArray.length() > 0) {
                    builder.data(jSONArray.toString());
                }
            } catch (Throwable unused) {
                RunLog.w(z, "data setting error", new Object[0]);
            }
            if (i2 > 0) {
                builder.setPluginUpdateConfig(i2);
            } else {
                int a2 = a();
                if (a2 == 1) {
                    builder.setPluginUpdateConfig(16);
                } else if (a2 == 2) {
                    builder.setPluginUpdateConfig(32);
                } else if (a2 == 3) {
                    builder.setPluginUpdateConfig(64);
                } else if (a2 == 4) {
                    builder.setPluginUpdateConfig(80);
                } else {
                    builder.setPluginUpdateConfig(80);
                }
            }
            String sDKVersion = TTAdSdk.getAdManager().getSDKVersion();
            a(sDKVersion);
            v.a("Noah-Core", "PangolinHelper", new String[]{"Pangolin SDK init start."});
            TTAdSdk.init(context, builder.build());
            TTAdSdk.start(new b(str, str2, sDKVersion, jSONArray));
            v.a("Noah-Core", "", "", z, new String[]{"pangolin init use appId = " + str + " appName: " + str2});
            return;
        }
        A.set(-1);
    }

    public static String b(JSONObject jSONObject) {
        String str = null;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("ext");
        if (F.c(optString)) {
            try {
                str = new JSONObject(optString).optString("cid");
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return F.b(str) ? jSONObject.optString("cid") : str;
    }

    public static List<f> b(String str) {
        str.hashCode();
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1052618729:
                if (str.equals(l)) {
                    c2 = 0;
                    break;
                }
                break;
            case -934326481:
                if (str.equals(p)) {
                    c2 = 1;
                    break;
                }
                break;
            case -895866265:
                if (str.equals(o)) {
                    c2 = 2;
                    break;
                }
                break;
            case 3091780:
                if (str.equals(n)) {
                    c2 = 3;
                    break;
                }
                break;
            case 604727084:
                if (str.equals(q)) {
                    c2 = 4;
                    break;
                }
                break;
            case 1750666348:
                if (str.equals(m)) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return r;
            case 1:
                return u;
            case 2:
                return t;
            case 3:
                return v;
            case 4:
                return w;
            case 5:
                return s;
            default:
                return null;
        }
    }

    public static /* synthetic */ boolean b(Object obj) {
        if (!obj.getClass().getName().contains("com.by") || a(obj, JSONObject.class.getName()) <= 5 || b(obj, JSONObject.class.getName()) <= 5) {
            return false;
        }
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (method.getReturnType() == JSONObject.class && method.getParameterTypes().length == 0) {
                method.setAccessible(true);
                JSONObject jSONObject = (JSONObject) method.invoke(obj, null);
                if (jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("ext"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int b(Object obj, String str) {
        if (obj == null) {
            return 0;
        }
        int i2 = 0;
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (F.a(str, method.getReturnType().getName())) {
                i2++;
            }
        }
        return i2;
    }

    public static SdkAdDetail b(CSJSplashAd cSJSplashAd) {
        Object a2;
        SdkAdDetail sdkAdDetail = null;
        if (cSJSplashAd == null) {
            return null;
        }
        Object a3 = com.noah.sdk.business.monitor.b.a(cSJSplashAd, new String[]{"g", "ww", "s"});
        if (a3 instanceof String) {
            sdkAdDetail = new SdkAdDetail();
            sdkAdDetail.adId = a3.toString();
            Object a4 = com.noah.sdk.business.monitor.b.a(cSJSplashAd, new String[]{"g", "ww", "un"});
            if (a4 instanceof String) {
                sdkAdDetail.clickUrls.add(new Pair((String) a4, "other"));
            }
            Object a5 = com.noah.sdk.business.monitor.b.a(cSJSplashAd, new String[]{"g", "ww", "p"});
            if (a5 != null && (a2 = com.noah.sdk.business.monitor.b.a(a5, 0)) != null) {
                Object a6 = com.noah.sdk.business.monitor.b.a(a2, new String[]{"g"});
                if (a6 instanceof String) {
                    sdkAdDetail.creativeUrls.add(a6.toString());
                }
            }
        }
        return sdkAdDetail;
    }

    public static boolean b(com.noah.sdk.business.engine.c cVar) {
        return cVar.getRequestInfo().isUseNative || cVar.c().e().b(cVar.getSlotKey(), "use_native", -1L) == 1;
    }

    public static int a() {
        int tTLivePluginSwitch = com.noah.sdk.business.engine.a.f().getTTLivePluginSwitch();
        return (tTLivePluginSwitch < 1 || tTLivePluginSwitch > 4) ? u.o().e().getGlobalSdkConfigInt("enable_tt_live_plugin", 4) : tTLivePluginSwitch;
    }

    public static String a(String str, boolean z2, boolean z3) {
        String str2;
        if (z3) {
            str2 = "2";
        } else {
            str2 = z2 ? "1" : "0";
        }
        return com.noah.sdk.business.ad.c.a(str, str2);
    }

    public static int a(TTNativeAd tTNativeAd, boolean z2, boolean z3) {
        if (tTNativeAd == null) {
            return -1;
        }
        int imageMode = tTNativeAd.getImageMode();
        int a2 = a((Object) tTNativeAd);
        boolean b2 = b(tTNativeAd);
        if (a2 == 2 && imageMode != 166 && b2) {
            return imageMode == 5 ? z2 ? 1 : 19 : z2 ? 9 : 14;
        }
        if (imageMode == 15) {
            return z2 ? 9 : 5;
        }
        if (imageMode == 16) {
            return 9;
        }
        if (imageMode == 166) {
            if (z2) {
                return 9;
            }
            if (b2) {
                return a2 == 2 ? 13 : 14;
            }
            return 5;
        }
        if (imageMode == 2) {
            return 2;
        }
        if (imageMode == 3) {
            return 1;
        }
        if (imageMode == 4) {
            return z3 ? 1 : 3;
        }
        if (imageMode != 5) {
            return -1;
        }
        return z2 ? 1 : 4;
    }

    public static int a(Object obj) {
        Map mediaExtraInfo;
        if (!(obj instanceof TTNativeAd) || (mediaExtraInfo = ((TTNativeAd) obj).getMediaExtraInfo()) == null) {
            return -1;
        }
        Object obj2 = mediaExtraInfo.get("pro_type");
        if (obj2 instanceof Integer) {
            return ((Integer) obj2).intValue();
        }
        return -1;
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("ad_id");
    }

    public static void a(String str) {
        List<f> b2;
        str.hashCode();
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1364216194:
                if (str.equals(j)) {
                    c2 = 0;
                    break;
                }
                break;
            case -1363290750:
                if (str.equals(k)) {
                    c2 = 1;
                    break;
                }
                break;
            case 2044174786:
                if (str.equals(b)) {
                    c2 = 2;
                    break;
                }
                break;
            case 2044175755:
                if (str.equals(c)) {
                    c2 = 3;
                    break;
                }
                break;
            case 2046942468:
                if (str.equals(d)) {
                    c2 = 4;
                    break;
                }
                break;
            case 2046944388:
                if (str.equals(e)) {
                    c2 = 5;
                    break;
                }
                break;
            case 2046947276:
                if (str.equals(f)) {
                    c2 = 6;
                    break;
                }
                break;
            case 2048787590:
                if (str.equals(g)) {
                    c2 = 7;
                    break;
                }
                break;
            case 2050635594:
                if (str.equals(h)) {
                    c2 = '\b';
                    break;
                }
                break;
            case 2050639436:
                if (str.equals(i)) {
                    c2 = '\t';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                List<f> list = r;
                list.add(new f(new String[]{"vf", "cy", "q"}, "ii"));
                list.add(new f(new String[]{"vf", "q"}, "ii"));
                w.add(new f(new String[]{"vf", "s"}, "ii"));
                u.add(new f(new String[]{"vf", "s"}, "ii"));
                t.add(new f(new String[]{"vf", "l", "vf"}, "ii"));
                v.add(new f(new String[]{"vf", "if", "vf"}, "ii"));
                s.add(new f(new String[]{"vf", "cy", "q"}, "ii"));
                break;
            case 1:
                r.add(new f(new String[]{"h", "je", "bj"}, "wq"));
                w.add(new f(new String[]{"h", "bj"}, "wq"));
                u.add(new f(new String[]{"h", "bj"}, "wq"));
                t.add(new f(new String[]{"h", "c", "wl"}, "wq"));
                v.add(new f(new String[]{"h", "cg"}, "wq"));
                s.add(new f(new String[]{"h", "yv"}, "wq"));
                break;
            case 2:
                List<f> list2 = r;
                list2.add(new f(new String[]{"cu", "m", "x"}, "ci"));
                list2.add(new f(new String[]{"cu", "h", "vg"}, "hd"));
                s.add(new f(new String[]{"cu", "nr"}, "ci"));
                u.add(new f(new String[]{"cu", "x"}, "ci"));
                t.add(new f(new String[]{"cu", "x"}, "ci"));
                v.add(new f(new String[]{"cu", "x"}, "ci"));
                w.add(new f(new String[]{"cu", "x"}, "ci"));
                break;
            case 3:
                List<f> list3 = r;
                list3.add(new f(new String[]{"mr", "h", "vg"}, "hd"));
                list3.add(new f(new String[]{"mr", "l", "h"}, "qa"));
                s.add(new f(new String[]{"mr", "s"}, "hd"));
                List<f> list4 = u;
                list4.add(new f(new String[]{"mr", "vg"}, "hd"));
                list4.add(new f(new String[]{"mr", "h"}, "qa"));
                list4.add(new f(new String[]{"mr", "s"}, "hd"));
                List<f> list5 = t;
                list5.add(new f(new String[]{"mr", "vg"}, "hd"));
                list5.add(new f(new String[]{"mr", "b", "l"}, "qa"));
                v.add(new f(new String[]{"mr", "s"}, "hd"));
                w.add(new f(new String[]{"mr", "vg"}, "hd"));
                break;
            case 4:
                r.add(new f(new String[]{"p", "kz", "c"}, "ml"));
                List<f> list6 = s;
                list6.add(new f(new String[]{"p", "bu"}, "ml"));
                list6.add(new f(new String[]{"p", "pe"}, "ml"));
                u.add(new f(new String[]{"p", "c"}, "ml"));
                t.add(new f(new String[]{"p", "c"}, "ml"));
                v.add(new f(new String[]{"p", "bu"}, "ml"));
                w.add(new f(new String[]{"p", "c"}, "ml"));
                break;
            case 5:
                r.add(new f(new String[]{"ug", "z", "a"}, "ov"));
                List<f> list7 = s;
                list7.add(new f(new String[]{"ug", "a"}, "ov"));
                list7.add(new f(new String[]{"ug", "s"}, "ov"));
                u.add(new f(new String[]{"ug", "a"}, "ov"));
                t.add(new f(new String[]{"ug", "a"}, "ov"));
                v.add(new f(new String[]{"ug", "mj"}, "ov"));
                w.add(new f(new String[]{"ug", "a"}, "ov"));
                break;
            case com.noah.adn.tanx.nativesplash.a.m /* 6 */:
                List<f> list8 = r;
                list8.add(new f(new String[]{"u", "ff", "ia"}, "jx"));
                list8.add(new f(new String[]{"u", "y", "uk"}, "cq"));
                s.add(new f(new String[]{"u", "e"}, "jx"));
                List<f> list9 = u;
                list9.add(new f(new String[]{"u", "ia"}, "jx"));
                list9.add(new f(new String[]{"u", "uk"}, "cq"));
                List<f> list10 = t;
                list10.add(new f(new String[]{"u", "ad", "u"}, "jx"));
                list10.add(new f(new String[]{"u", "rk", "wr"}, "cq"));
                List<f> list11 = v;
                list11.add(new f(new String[]{"u", "rc"}, "jx"));
                list11.add(new f(new String[]{"u", "t"}, "cq"));
                List<f> list12 = w;
                list12.add(new f(new String[]{"u", "ia"}, "jx"));
                list12.add(new f(new String[]{"u", "uk"}, "cq"));
                break;
            case com.noah.adn.tanx.nativesplash.a.n /* 7 */:
                r.add(new f(new String[]{"le", "o", "ss"}, "qh"));
                s.add(new f(new String[]{"le", "b"}, "qh"));
                u.add(new f(new String[]{"le", "ss"}, "qh"));
                t.add(new f(new String[]{"le", "ss"}, "qh"));
                v.add(new f(new String[]{"le", "le", "nx", ""}, "qh"));
                w.add(new f(new String[]{"le", "ss"}, "qh"));
                break;
            case com.noah.adn.vivo.b.c /* 8 */:
                r.add(new f(new String[]{"b", "b", "cq"}, "fo"));
                w.add(new f(new String[]{"b", "b", "uj"}, "fo"));
                u.add(new f(new String[]{"b", "b", "uj"}, "fo"));
                t.add(new f(new String[]{"b", "b", "uj"}, "fo"));
                v.add(new f(new String[]{"b", "b", "z", ""}, "fo"));
                s.add(new f(new String[]{"b", "b", "qt"}, "fo"));
                break;
            case com.noah.adn.vivo.b.d /* 9 */:
                r.add(new f(new String[]{"wj", "wj", "ro"}, "mh"));
                w.add(new f(new String[]{"wj", "wj", "y"}, "mh"));
                u.add(new f(new String[]{"wj", "wj", "y"}, "mh"));
                t.add(new f(new String[]{"wj", "wj", "y"}, "mh"));
                v.add(new f(new String[]{"wj", "wj", "g"}, "mh"));
                s.add(new f(new String[]{"wj", "wj", "e"}, "mh"));
                break;
        }
        String globalSdkConfigString = u.o().e().getGlobalSdkConfigString("pgl_rsreader", "");
        if (F.b(globalSdkConfigString)) {
            return;
        }
        try {
            JSONObject optJSONObject = new JSONObject(globalSdkConfigString).optJSONObject(str);
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    ArrayList arrayList = new ArrayList();
                    JSONArray optJSONArray = optJSONObject.optJSONArray(next);
                    if (optJSONArray != null) {
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                            if (optJSONObject2 != null) {
                                JSONArray optJSONArray2 = optJSONObject2.optJSONArray("field");
                                ArrayList arrayList2 = new ArrayList();
                                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                                    for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                                        arrayList2.add(optJSONArray2.optString(i3));
                                    }
                                    arrayList.add(new f((String[]) arrayList2.toArray(new String[0]), optJSONObject2.optString("method")));
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && (b2 = b(next)) != null) {
                            b2.addAll(arrayList);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            RunLog.i(z, th.getMessage(), new Object[0]);
        }
    }

    public static JSONObject a(String str, Object obj) {
        return new com.noah.sdk.business.monitor.a().a(new a.d() { // from class: com.noah.adn.pangolin.PangolinHelper$$ExternalSyntheticLambda0
            public final boolean a(Object obj2) {
                return PangolinHelper.b(obj2);
            }
        }).a(new a.e() { // from class: com.noah.adn.pangolin.PangolinHelper$$ExternalSyntheticLambda1
            public final JSONObject a(Object obj2) {
                return PangolinHelper.c(obj2);
            }
        }).a(com.noah.sdk.business.engine.a.c(), obj);
    }

    public static int a(Object obj, String str) {
        if (obj == null) {
            return 0;
        }
        int i2 = 0;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (F.a(str, field.getType().getName())) {
                i2++;
            }
        }
        return i2;
    }

    public static JSONObject a(Object obj, List<String> list) {
        if (list.size() >= u.o().e().getGlobalSdkConfigInt("pgl_hack_deep", 3)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        do {
            for (Field field : cls.getDeclaredFields()) {
                if (field != null) {
                    try {
                        try {
                            field.setAccessible(true);
                            try {
                                Object obj2 = field.get(obj);
                                if (obj2 != null) {
                                    if (obj2.getClass().getName().contains("com.bytedance.sdk.openadsdk") && a(obj2, JSONObject.class.getName()) > 5 && b(obj2, JSONObject.class.getName()) > 5) {
                                        for (Method method : obj2.getClass().getDeclaredMethods()) {
                                            if (method.getReturnType().getName().contains(JSONObject.class.getName()) && method.getParameterTypes().length == 0) {
                                                method.setAccessible(true);
                                                JSONObject jSONObject = (JSONObject) method.invoke(obj2, null);
                                                if (jSONObject != null && F.c(jSONObject.optString("s_sig_ts"))) {
                                                    list.add(field.getName());
                                                    list.add(method.getName());
                                                    return jSONObject;
                                                }
                                            }
                                        }
                                    }
                                    list.add(field.getName());
                                    JSONObject a2 = a(obj2, list);
                                    if (a2 != null) {
                                        return a2;
                                    }
                                    list.remove(list.size() - 1);
                                }
                            } catch (IllegalAccessException e2) {
                                e = e2;
                                RunLog.e("swallow-test", "error: ", e, new Object[0]);
                            }
                        } catch (InvocationTargetException e3) {
                            throw new RuntimeException(e3);
                        }
                    } catch (IllegalAccessException e4) {
                        e = e4;
                    }
                }
            }
            cls = cls.getSuperclass();
        } while (cls != null);
        return null;
    }

    public static List<Image> a(JSONObject jSONObject, int i2) {
        JSONArray optJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray("image")) != null && optJSONArray.length() > 0) {
            for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                if (optJSONObject != null) {
                    arrayList.add(new Image(optJSONObject.optString("url"), optJSONObject.optInt("height"), optJSONObject.optInt("width"), a(i2)));
                }
            }
        }
        return arrayList;
    }

    public static String a(TTNativeExpressAd tTNativeExpressAd) {
        return a(tTNativeExpressAd.getMediaExtraInfo());
    }

    public static String a(TTNativeAd tTNativeAd) {
        return a(tTNativeAd.getMediaExtraInfo());
    }

    public static String a(TTRewardVideoAd tTRewardVideoAd) {
        return a(tTRewardVideoAd.getMediaExtraInfo());
    }

    public static String a(CSJSplashAd cSJSplashAd) {
        return a(cSJSplashAd.getMediaExtraInfo());
    }

    public static String a(Map map) {
        Object obj;
        if (map != null && (obj = map.get("ad_id")) != null) {
            return String.valueOf(obj);
        }
        return "";
    }

    public static AdSlot.Builder a(com.noah.sdk.business.engine.c cVar) {
        AdSlot.Builder builder = new AdSlot.Builder();
        if (cVar.c().e().b(cVar.getSlotKey(), "pangolin_merge_req", 0) == 1) {
            int f2 = cVar.f();
            String a2 = cVar.a(2);
            RunLog.i(z, "getAdSlotBuilder, enable merge pangolin req, adLoadSeq = %d, primeRit = %s", new Object[]{Integer.valueOf(f2), a2});
            builder.setAdloadSeq(f2).setPrimeRit(a2);
        }
        return builder;
    }

    public static e a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        if (b(cVar)) {
            return e.BannerAd;
        }
        e eVar = e.FeedAd;
        int e2 = aVar.e();
        if (e2 != 8) {
            return (e2 == 2 || e2 == 3 || e2 == 4) ? e.BannerAd : eVar;
        }
        return e.DrawAd;
    }

    public static TTAppDownloadListener a(Context context, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.adn.adapter.a aVar, d dVar) {
        return new c(cVar, context, aVar, dVar);
    }

    public static void a(com.noah.sdk.business.ad.g gVar, Map<String, Object> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                gVar.b(1132, (String) map.get("request_id"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
