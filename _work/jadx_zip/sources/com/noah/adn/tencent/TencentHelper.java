package com.noah.adn.tencent;

import android.content.Context;
import android.util.Pair;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.k;
import com.noah.baseutil.v;
import com.noah.sdk.business.monitor.a;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.qq.e.comm.managers.status.SDKStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TencentHelper {
    public static final String a = "TencentHelper";
    public static final AtomicInteger b = new AtomicInteger(1);
    public static final ReentrantLock c = new ReentrantLock();
    public static final List<AdnInitCallback> d = new ArrayList();
    public static final String[] e = {"a", "P", "a", "a", "N", "a", "M"};
    public static final String[] f = {"a", "a", "m", "M"};
    public static final String[] g = {"a", "a", "c", "c", "a", "a", "u", "j", "M"};
    public static final String[] h = {"a", "a", "a", "b", "b", "y", "N"};
    public static final String[] i = {"a", "a", "c", "B", "M"};
    public static final String[] j = {"a", "a", "a", "g", "e", "a", "g", "d", "c", "a", "c", "I"};

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements GDTAdSdk.OnStartListener {
        public void onStartFailed(Exception exc) {
            ReentrantLock reentrantLock = TencentHelper.c;
            reentrantLock.lock();
            TencentHelper.b.set(-1);
            List<AdnInitCallback> list = TencentHelper.d;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AdnInitCallback adnInitCallback = (AdnInitCallback) it.next();
                if (adnInitCallback != null) {
                    adnInitCallback.error(-1, exc.getMessage());
                }
                it.remove();
            }
        }

        public void onStartSuccess() {
            ReentrantLock reentrantLock = TencentHelper.c;
            reentrantLock.lock();
            TencentHelper.b.set(3);
            List<AdnInitCallback> list = TencentHelper.d;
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

    public static int a(int i2) {
        if (i2 == 1) {
            return 4;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 != 8) {
            return i2 != 32 ? 1 : 5;
        }
        return 3;
    }

    public static SdkAdDetail b(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                SdkAdDetail sdkAdDetail = new SdkAdDetail();
                sdkAdDetail.adId = jSONObject.optString("cl");
                String optString = jSONObject.optString("img");
                if (F.c(optString)) {
                    sdkAdDetail.creativeUrls.add(optString);
                }
                String optString2 = jSONObject.optString("customized_invoke_url");
                String optString3 = jSONObject.optString("rl");
                JSONObject optJSONObject = jSONObject.optJSONObject("ext");
                String optString4 = optJSONObject != null ? optJSONObject.optString("pkgurl") : null;
                if (F.c(optString2)) {
                    sdkAdDetail.clickUrls.add(new Pair(optString2, "app_scheme"));
                }
                if (F.c(optString4)) {
                    sdkAdDetail.clickUrls.add(new Pair(optString4, "app_download"));
                }
                if (F.c(optString3)) {
                    sdkAdDetail.clickUrls.add(new Pair(optString3, "other"));
                }
                return sdkAdDetail;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = c;
        reentrantLock.lock();
        AtomicInteger atomicInteger = b;
        if (atomicInteger.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (atomicInteger.get() == 2) {
            d.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        return SDKStatus.getIntegrationSDKVersion();
    }

    public static void a(Context context, com.noah.sdk.business.engine.c cVar, String str) {
        v.a("Noah-Core", "", "", a, new String[]{"init start, appkey = " + str});
        if (F.b(str)) {
            b.set(-1);
            return;
        }
        if (b.compareAndSet(1, 2)) {
            HashMap hashMap = new HashMap();
            Boolean bool = Boolean.FALSE;
            hashMap.put("device_id", bool);
            hashMap.put("mac_address", bool);
            hashMap.put("netop", bool);
            hashMap.put("ssid", bool);
            hashMap.put("bssid", bool);
            hashMap.put("oaid", Boolean.TRUE);
            hashMap.put("mipaddr", bool);
            hashMap.put("wipaddr", bool);
            GlobalSetting.setAgreeReadPrivacyInfo(hashMap);
            GlobalSetting.setEnableCollectAppInstallStatus(false);
            GlobalSetting.setPersonalizedState(!B.a(3) ? 1 : 0);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("hieib", bool);
            GlobalSetting.setConvOptimizeInfo(hashMap2);
            if (cVar.c().e().getGlobalSdkConfigInt("gdt_playable_ad_enable", 0) == 1) {
                HashMap hashMap3 = new HashMap();
                HashMap hashMap4 = new HashMap();
                hashMap4.put("enable", "true");
                hashMap3.put("playable_ad_info", hashMap4);
                GlobalSetting.setCustomInfo(hashMap3);
            }
            GDTAdSdk.initWithoutStart(context, str);
            GDTAdSdk.start(new a());
            v.a("Noah-Core", "", "", a, new String[]{"tencent init use appkey = " + str});
        }
    }

    public static boolean a() {
        return b.get() == 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r8 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(com.qq.e.ads.nativ.NativeUnifiedADData r6, boolean r7, boolean r8) {
        /*
            int r0 = r6.getAdPatternType()
            int r1 = r6.getPictureWidth()
            int r6 = r6.getPictureHeight()
            r2 = 9
            r3 = 1
            if (r0 == r3) goto L32
            r4 = 2
            r5 = 4
            if (r0 == r4) goto L26
            r7 = 3
            if (r0 == r7) goto L1c
            if (r0 == r5) goto L32
            r2 = -1
            goto L35
        L1c:
            if (r1 < r6) goto L21
            if (r8 == 0) goto L24
            goto L2a
        L21:
            if (r8 == 0) goto L24
            goto L35
        L24:
            r2 = r7
            goto L35
        L26:
            if (r1 < r6) goto L2d
            if (r7 == 0) goto L2b
        L2a:
            goto L34
        L2b:
            r2 = r5
            goto L35
        L2d:
            if (r7 == 0) goto L30
            goto L35
        L30:
            r2 = 5
            goto L35
        L32:
            if (r1 < r6) goto L35
        L34:
            r2 = r3
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.tencent.TencentHelper.a(com.qq.e.ads.nativ.NativeUnifiedADData, boolean, boolean):int");
    }

    public static String a(JSONObject jSONObject) {
        return jSONObject.optString("cl");
    }

    public static JSONObject a(Object obj, String... strArr) {
        return new com.noah.sdk.business.monitor.a().a(new a.d() { // from class: com.noah.adn.tencent.TencentHelper$$ExternalSyntheticLambda0
            public final boolean a(Object obj2) {
                return TencentHelper.a(obj2);
            }
        }).a(com.noah.sdk.business.engine.a.c(), obj);
    }

    public static /* synthetic */ boolean a(Object obj) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            if (jSONObject.has("cl") && jSONObject.has("txt") && jSONObject.has("desc")) {
                return true;
            }
        }
        return false;
    }

    public static JSONObject a(Map<String, Object> map) {
        if (k.a(map)) {
            return null;
        }
        try {
            Map map2 = (Map) map.get("ad_info");
            if (map2 != null) {
                return new JSONObject(map2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    public static double a(NativeUnifiedADData nativeUnifiedADData) {
        int adPatternType = nativeUnifiedADData.getAdPatternType();
        int pictureWidth = nativeUnifiedADData.getPictureWidth();
        int pictureHeight = nativeUnifiedADData.getPictureHeight();
        if (adPatternType == 1) {
            return pictureWidth >= pictureHeight ? 1.5d : 0.5625d;
        }
        if (adPatternType != 2) {
            if (adPatternType == 3) {
                return 1.5d;
            }
            if (adPatternType != 4) {
                return 1.7777777777777777d;
            }
        }
        return pictureWidth >= pictureHeight ? 1.7777777777777777d : 0.5625d;
    }

    public static String a(String str) {
        if (F.c(str)) {
            return str + c.j;
        }
        return null;
    }

    public static boolean a(com.noah.sdk.business.engine.c cVar) {
        return cVar.c().e().b(cVar.getSlotKey(), "force_use_gdt_ecpm", 0) == 1;
    }
}
