package com.noah.adn.ptg;

import android.content.Context;
import android.location.Location;
import android.util.Log;
import com.noah.baseutil.F;
import com.noah.baseutil.v;
import com.noah.sdk.business.monitor.a;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.J;
import com.noah.sdk.util.PrivacyInfoHelper;
import com.noah.sdk.util.g;
import com.ptg.adsdk.lib.PtgAdSdk;
import com.ptg.adsdk.lib.PtgSDKConfig;
import com.ptg.adsdk.lib.interf.NativeAdvertData;
import com.ptg.adsdk.lib.interf.PtgCustomController;
import com.ptg.adsdk.lib.model.AdLocation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class PtgAdvertHelper {
    public static final String a = "PtgAdvertHelper";
    public static volatile AtomicInteger b = new AtomicInteger(1);
    public static final List<AdnInitCallback> c = new ArrayList();
    public static final ReentrantLock d = new ReentrantLock();

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends PtgCustomController {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public boolean a() {
            Log.d(this.a, "isAllowSDKObtainMacAddress");
            return false;
        }

        public boolean b() {
            Log.d(this.a, "isAllowSDKObtainPhoneInfo");
            return false;
        }

        public String getAliBoot() {
            Log.d(this.a, "getAliBoot");
            return super.getAliBoot();
        }

        public String getAliUpdate() {
            Log.d(this.a, "getAliUpdate");
            return super.getAliUpdate();
        }

        public String getMediaAndroidId() {
            Log.d(this.a, "getMediaAndroidId");
            return g.a();
        }

        public String getMediaDeviceImei() {
            Log.d(this.a, "getMediaDeviceImei");
            return g.e(com.noah.sdk.business.engine.a.c());
        }

        public String getMediaDeviceOaId() {
            Log.d(this.a, "getMediaDeviceOaId");
            return J.c();
        }

        public List<String> getMediaInstalledPackages() {
            Log.d(this.a, "getMediaInstalledPackages");
            return new ArrayList();
        }

        public AdLocation getMediaLocation() {
            Location location = PrivacyInfoHelper.getLocation();
            AdLocation adLocation = new AdLocation();
            adLocation.setLatitude(location != null ? location.getLatitude() : 0.0d);
            adLocation.setLongitude(location != null ? location.getLongitude() : 0.0d);
            return adLocation;
        }

        public String getMediaMacAddress() {
            Log.d(this.a, "getMediaMacAddress");
            return g.g(com.noah.sdk.business.engine.a.c());
        }

        public boolean isAllowSDKInstallList() {
            Log.d(this.a, "isAllowSDKInstallList");
            return false;
        }

        public boolean isAllowSDKObtainAndroidId() {
            Log.d(this.a, "isAllowSDKObtainAndroidId");
            return false;
        }

        public boolean isAllowSDKObtainLocation() {
            Log.d(this.a, "isAllowSDKObtainLocation");
            return false;
        }

        public boolean isAllowSDKObtainOaId() {
            Log.d(this.a, "isAllowSDKObtainOaId");
            return false;
        }
    }

    public static void a(Context context, com.noah.sdk.business.config.server.a aVar, boolean z) {
        if (context == null) {
            v.a(a, "invalidate input params, activity is null or app key is empty", new String[0]);
            return;
        }
        if (b.compareAndSet(1, 2)) {
            Context applicationContext = context.getApplicationContext();
            String f = aVar.f();
            PtgAdSdk.init(applicationContext, new PtgSDKConfig.Builder().setAppName(aVar.o()).setMediaId(f).setMediaSecret(aVar.n()).setDebug(false).setPtgCustomController(a(applicationContext)).build());
            ReentrantLock reentrantLock = d;
            reentrantLock.lock();
            b.set(3);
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
            v.a("Noah-Core", "", "", a, new String[]{"ptg init use appkey = " + f});
        }
    }

    public static /* synthetic */ boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            String obj2 = obj.toString();
            if (obj2 != null) {
                return obj2.startsWith("AdObject");
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* synthetic */ JSONObject c(Object obj) {
        try {
            for (Field field : obj.getClass().getDeclaredFields()) {
                if (field.getType() == String.class) {
                    field.setAccessible(true);
                    String str = (String) field.get(obj);
                    if (str != null && str.startsWith("{")) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (jSONObject.has("ad") || jSONObject.has("material_id")) {
                                return jSONObject;
                            }
                        } catch (JSONException unused) {
                            continue;
                        }
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            Log.w(a, "AdObject converter failed", th);
            return null;
        }
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        if (b.get() == 3) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else if (b.get() == 2) {
            c.add(adnInitCallback);
            reentrantLock.unlock();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static String getSdkVer() {
        return String.valueOf(PtgAdSdk.getConfig().getSdkVersionCode());
    }

    public static PtgCustomController a(Context context) {
        return new a("CustomControllerTag");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0072, code lost:
    
        if (r11 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        if (r11 != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (r2 >= r0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(com.ptg.adsdk.lib.interf.PtgNativeExpressAd r9, boolean r10, boolean r11) {
        /*
            com.ptg.adsdk.lib.interf.NativeAdvertData r0 = r9.getAdvertData()
            java.lang.String r1 = r0.getStyle()
            int r2 = r0.getWidth()
            int r0 = r0.getHeight()
            boolean r9 = r9.isVideo()
            r1.hashCode()
            r1.hashCode()
            int r3 = r1.hashCode()
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 1
            r8 = -1
            switch(r3) {
                case 50548: goto L5f;
                case 50549: goto L54;
                case 50550: goto L49;
                case 50551: goto L3e;
                case 50552: goto L33;
                case 50553: goto L28;
                default: goto L26;
            }
        L26:
            r1 = r8
            goto L69
        L28:
            java.lang.String r3 = "306"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L31
            goto L26
        L31:
            r1 = r4
            goto L69
        L33:
            java.lang.String r3 = "305"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3c
            goto L26
        L3c:
            r1 = r5
            goto L69
        L3e:
            java.lang.String r3 = "304"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L47
            goto L26
        L47:
            r1 = r6
            goto L69
        L49:
            java.lang.String r3 = "303"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L52
            goto L26
        L52:
            r1 = 2
            goto L69
        L54:
            java.lang.String r3 = "302"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L5d
            goto L26
        L5d:
            r1 = r7
            goto L69
        L5f:
            java.lang.String r3 = "301"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L68
            goto L26
        L68:
            r1 = 0
        L69:
            r3 = 9
            switch(r1) {
                case 0: goto L7d;
                case 1: goto L7d;
                case 2: goto L7d;
                case 3: goto L7a;
                case 4: goto L7a;
                case 5: goto L70;
                default: goto L6e;
            }
        L6e:
            r4 = r8
            goto L8d
        L70:
            if (r2 < r0) goto L75
            if (r11 == 0) goto L78
            goto L83
        L75:
            if (r11 == 0) goto L78
            goto L8c
        L78:
            r4 = r6
            goto L8d
        L7a:
            if (r2 < r0) goto L8c
            goto L86
        L7d:
            if (r2 < r0) goto L88
            if (r9 == 0) goto L86
            if (r10 == 0) goto L84
        L83:
            goto L86
        L84:
            r4 = r5
            goto L8d
        L86:
            r4 = r7
            goto L8d
        L88:
            if (r9 == 0) goto L8c
            if (r10 == 0) goto L8d
        L8c:
            r4 = r3
        L8d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.ptg.PtgAdvertHelper.a(com.ptg.adsdk.lib.interf.PtgNativeExpressAd, boolean, boolean):int");
    }

    public static JSONObject a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new com.noah.sdk.business.monitor.a().a(new a.d() { // from class: com.noah.adn.ptg.PtgAdvertHelper$$ExternalSyntheticLambda0
            public final boolean a(Object obj2) {
                return PtgAdvertHelper.b(obj2);
            }
        }).a(new a.e() { // from class: com.noah.adn.ptg.PtgAdvertHelper$$ExternalSyntheticLambda1
            public final JSONObject a(Object obj2) {
                return PtgAdvertHelper.c(obj2);
            }
        }).a(com.noah.sdk.business.engine.a.c(), obj);
    }

    public static String a(NativeAdvertData nativeAdvertData, JSONObject jSONObject) {
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        String materialId = nativeAdvertData != null ? nativeAdvertData.getMaterialId() : null;
        if (F.c(materialId)) {
            return materialId;
        }
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("ad")) == null || optJSONArray.length() <= 0 || (optJSONObject = optJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optString("material_id");
    }
}
