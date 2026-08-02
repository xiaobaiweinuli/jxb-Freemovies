package com.noah.adn.qumeng;

import android.content.pm.PackageInfo;
import com.noah.baseutil.F;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.monitor.a;
import com.noah.sdk.business.monitor.d;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.noah.sdk.util.J;
import com.noah.sdk.util.PrivacyInfoHelper;
import com.noah.sdk.util.g;
import com.qumeng.advlib.__remote__.core.proto.response.AdsObject;
import com.qumeng.advlib.api.AiClkAdManager;
import com.qumeng.advlib.core.IMultiAdObject;
import com.qumeng.advlib.core.IQLocation;
import com.qumeng.advlib.core.QMConfig;
import com.qumeng.advlib.core.QMCustomControl;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class QumengHelper {
    public static final String a = "QumengHelper";
    public static final String[] b = {"adConvertor", "v"};
    public static final String[] c = {"adConvertor", "v"};
    public static final String[] d = {"adConvertor", "v"};
    public static int e = 0;
    public static final List<AdnInitCallback> f = new ArrayList();
    public static final ReentrantLock g = new ReentrantLock();

    public static Object a(Object obj, String[] strArr) {
        if (obj == null) {
            return null;
        }
        for (String str : strArr) {
            try {
                Field a2 = d.a(obj.getClass(), str);
                if (a2 != null) {
                    a2.setAccessible(true);
                    obj = a2.get(obj);
                    if (obj == null) {
                        break;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return obj;
    }

    public static /* synthetic */ JSONObject b(Object obj) {
        try {
            JSONObject marshal = ((AdsObject) obj).marshal();
            if (marshal == null || !marshal.has("native_material") || !marshal.has("sdk_pk_info")) {
                return null;
            }
            if (marshal.has("media_appsid")) {
                return marshal;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = g;
        reentrantLock.lock();
        if (e <= 1) {
            List<AdnInitCallback> list = f;
            if (list.size() < 100) {
                list.add(adnInitCallback);
                reentrantLock.unlock();
                return;
            }
        }
        if (e == 2) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    public static int getCreateTypeFromAdn(IMultiAdObject iMultiAdObject, boolean z) {
        int materialType = iMultiAdObject.getMaterialType();
        if (materialType == 1) {
            return 2;
        }
        if (materialType != 2) {
            if (materialType == 3) {
                return 3;
            }
            if (materialType == 4) {
                return z ? 1 : 4;
            }
            if (materialType != 6) {
                if (materialType != 9) {
                    return -1;
                }
                return z ? 9 : 5;
            }
        }
        return iMultiAdObject.getMediaSize() != null ? ((Integer) iMultiAdObject.getMediaSize().first).intValue() >= ((Integer) iMultiAdObject.getMediaSize().second).intValue() ? 1 : 9 : 6 == iMultiAdObject.getMaterialType() ? 9 : 1;
    }

    public static JSONObject getResponseContent(Object obj, String... strArr) {
        return new com.noah.sdk.business.monitor.a().a(new a.d() { // from class: com.noah.adn.qumeng.QumengHelper$$ExternalSyntheticLambda0
            public final boolean a(Object obj2) {
                return QumengHelper.a(obj2);
            }
        }).a(new a.e() { // from class: com.noah.adn.qumeng.QumengHelper$$ExternalSyntheticLambda1
            public final JSONObject a(Object obj2) {
                return QumengHelper.b(obj2);
            }
        }).a(com.noah.sdk.business.engine.a.c(), obj);
    }

    public static String getSdkVer() {
        String sdkVersion = AiClkAdManager.getSdkVersion();
        return F.b(sdkVersion) ? com.noah.sdk.business.config.server.a.a("com.uc.platform.adq", "com.noah.adn.com.noah.adn.qumeng-impl") : sdkVersion;
    }

    public static void initIfNeeded(final com.noah.sdk.business.engine.a aVar, com.noah.sdk.business.config.server.a aVar2) {
        ReentrantLock reentrantLock = g;
        reentrantLock.lock();
        try {
            int i = e;
            if (i != 1 && i != 2) {
                e = 1;
                RunLog.i(a, "Qumeng init, state = " + e + ", appContext = " + aVar.getAppContext(), new Object[0]);
                AiClkAdManager.getInstance().init(new QMConfig.Builder().debug(com.noah.sdk.business.engine.a.f().isDebug()).customControl(new QMCustomControl() { // from class: com.noah.adn.qumeng.QumengHelper.1
                    public String getAndroidId() {
                        return g.a();
                    }

                    public List<PackageInfo> getAppList() {
                        return Collections.emptyList();
                    }

                    public Map<String, Object> getCustomConfig() {
                        HashMap hashMap = new HashMap();
                        hashMap.put("lt_bt", "1");
                        return hashMap;
                    }

                    public String getDevImei() {
                        return g.e(aVar.getAppContext());
                    }

                    public String getDevImsi() {
                        return null;
                    }

                    public String getMacAddress() {
                        return g.g(aVar.getAppContext());
                    }

                    public String getOaid() {
                        return J.c();
                    }

                    public IQLocation getQLocation() {
                        return PrivacyInfoHelper.getLocation();
                    }

                    public boolean isCanUseAndroidId() {
                        return false;
                    }

                    public boolean isCanUseAppList() {
                        return false;
                    }

                    public boolean isCanUseBootId() {
                        return false;
                    }

                    public boolean isCanUseOaid() {
                        return true;
                    }

                    public boolean isCanUsePhoneState() {
                        return false;
                    }
                }).build(aVar.getAppContext()));
                AiClkAdManager.getInstance().setPersonalRecommend(B.a(27));
                e = 2;
                reentrantLock.unlock();
                return;
            }
            RunLog.w(a, "Qumeng init skip, state = %d", new Object[]{Integer.valueOf(i)});
            reentrantLock.unlock();
        } catch (Throwable th) {
            try {
                e = 3;
                RunLog.e(a, "Qumeng init error, ", th, new Object[0]);
            } finally {
                g.unlock();
            }
        }
    }

    public static boolean isValid(List<IMultiAdObject> list) {
        if (list.isEmpty() || list.get(0) == null) {
            return true;
        }
        return list.get(0).isValid();
    }

    public static String getAdId(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("native_material");
        if (optJSONObject == null) {
            return "";
        }
        return optJSONObject.optString("idea_id");
    }

    public static /* synthetic */ boolean a(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            boolean z = false;
            boolean z2 = false;
            for (Field field : obj.getClass().getDeclaredFields()) {
                int modifiers = field.getModifiers();
                if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && field.getType() == String.class) {
                    field.setAccessible(true);
                    if ("AdsObject".equals(field.get(null))) {
                        if (z) {
                            return true;
                        }
                        z2 = true;
                    }
                }
                if (field.getType() == Integer.TYPE && "requestAdType".equals(field.getName())) {
                    if (z2) {
                        return true;
                    }
                    z = true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
