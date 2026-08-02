package com.noah.adn.jingdong;

import android.content.Context;
import android.util.Pair;
import com.jd.ad.sdk.bl.initsdk.JADPrivateController;
import com.jd.ad.sdk.bl.initsdk.JADYunSdk;
import com.jd.ad.sdk.bl.initsdk.JADYunSdkConfig;
import com.jd.ad.sdk.dl.addata.JADMaterialData;
import com.jd.ad.sdk.splash.JADSplash;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.E;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class JDAdHelper {
    public static final String b = "JDAdHelper";
    public static volatile AtomicInteger a = new AtomicInteger(1);
    public static final List<AdnInitCallback> c = new ArrayList();
    public static final ReentrantLock d = new ReentrantLock();

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends JADPrivateController {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public String getOaid() {
            return this.a;
        }

        public boolean isCanUseIP() {
            return false;
        }
    }

    public static void a(Context context, String str, String str2) {
        if (a.compareAndSet(1, 2)) {
            JADYunSdk.init(context, new JADYunSdkConfig.Builder().setAppId(str).setEnableLog(false).setPrivateController(new a(str2)).build());
            ReentrantLock reentrantLock = d;
            reentrantLock.lock();
            a.set(3);
            List<AdnInitCallback> list = c;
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
            v.a("Noah-Core", "", "", b, new String[]{"jingdong init use appkey = " + str});
        }
    }

    public static SdkAdDetail b(JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        JSONArray optJSONArray2;
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject optJSONObject2 = jSONObject.optJSONObject("seatbid");
            if (optJSONObject2 != null && (optJSONArray = optJSONObject2.optJSONArray("bid")) != null && optJSONArray.length() > 0 && (optJSONObject = optJSONArray.optJSONObject(0)) != null) {
                SdkAdDetail sdkAdDetail = new SdkAdDetail();
                sdkAdDetail.adId = optJSONObject.optString("adid");
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("adm");
                if (optJSONObject3 != null && (optJSONArray2 = optJSONObject3.optJSONArray("items")) != null && optJSONArray2.length() > 0 && (jSONObject2 = optJSONArray2.getJSONObject(0)) != null) {
                    String optString = jSONObject2.optString("img");
                    if (F.c(optString)) {
                        sdkAdDetail.creativeUrls.add(optString);
                    }
                    String optString2 = jSONObject2.optString("click_url");
                    if (F.c(optString2)) {
                        sdkAdDetail.clickUrls.add(new Pair(optString2, "app_scheme"));
                    }
                    if (F.c(jSONObject2.optString("download_url"))) {
                        sdkAdDetail.clickUrls.add(new Pair(optString2, "app_download"));
                    }
                    String optString3 = jSONObject2.optString("video");
                    if (F.c(optString3)) {
                        sdkAdDetail.videoUrls.add(optString3);
                    }
                }
                return sdkAdDetail;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        if (a.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (a.get() == 2) {
            c.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        return JADYunSdk.getSDKVersion();
    }

    public static int a(JADMaterialData jADMaterialData, boolean z, boolean z2) {
        int mediaSpecSetType = jADMaterialData.getMediaSpecSetType();
        if (10007 == mediaSpecSetType) {
            return z ? 1 : 4;
        }
        if (10008 == mediaSpecSetType) {
            return z ? 9 : 5;
        }
        if (10001 == mediaSpecSetType || 10002 == mediaSpecSetType) {
            return 9;
        }
        if (10009 == mediaSpecSetType) {
            return 5;
        }
        List imageUrls = jADMaterialData.getImageUrls();
        if (imageUrls == null || imageUrls.isEmpty()) {
            return -1;
        }
        if (imageUrls.size() == 1) {
            return 10010 == mediaSpecSetType ? 9 : 1;
        }
        if (z2) {
            return 10010 == mediaSpecSetType ? 9 : 1;
        }
        return 3;
    }

    public static String a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        JSONObject optJSONObject2;
        return (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("seatbid")) == null || (optJSONArray = optJSONObject.optJSONArray("bid")) == null || optJSONArray.length() <= 0 || (optJSONObject2 = optJSONArray.optJSONObject(0)) == null) ? "" : optJSONObject2.optString("adid");
    }

    public static String a(JADSplash jADSplash) {
        if (jADSplash == null) {
            return "";
        }
        Object a2 = E.a(jADSplash, new String[]{"mInstanceId"});
        return a2 instanceof String ? (String) a2 : "";
    }

    public static JSONObject a(String str) {
        Field a2;
        Object obj;
        Field a3;
        Object obj2;
        if (F.b(str)) {
            return null;
        }
        try {
            a2 = E.a(Class.forName("com.jd.ad.sdk.jad_na.jad_cp$jad_an"), "jad_an");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (a2 == null || (obj = a2.get(null)) == null || (a3 = E.a(obj.getClass(), "jad_an")) == null) {
            return null;
        }
        Object obj3 = a3.get(obj);
        if ((obj3 instanceof Map) && (obj2 = ((Map) obj3).get(str)) != null) {
            String obj4 = obj2.toString();
            if (F.c(obj4)) {
                return new JSONObject(obj4);
            }
        }
        return null;
    }
}
