package com.noah.adn.meishu;

import android.content.Context;
import android.location.Location;
import android.util.Log;
import com.google.gson.Gson;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import com.meishu.sdk.core.ad.BaseAdSlot;
import com.meishu.sdk.core.ad.IAd;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.engine.c;
import com.noah.sdk.business.monitor.d;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.B;
import com.noah.sdk.util.J;
import com.noah.sdk.util.PrivacyInfoHelper;
import com.noah.sdk.util.g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MeishuAdHelper {
    private static final String TAG = "MeishuAdHelper";
    private static int sInitState;
    private static final List<AdnInitCallback> sInitCallbacks = new ArrayList();
    private static final ReentrantLock sInitLock = new ReentrantLock();
    private static final AtomicBoolean sAlreadyInit = new AtomicBoolean(false);
    static final String[] SPLASH_ASSET_FIELDS = {"a", "a"};
    static final String[] REWARD_ASSET_FIELDS = {"e"};
    static final String[] NATIVE_ASSET_FIELDS = {"b", "i"};

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends MSAdConfig.CustomController {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Context b;

        public a(boolean z, Context context) {
            this.a = z;
            this.b = context;
        }

        public boolean canReadInstalledPackages() {
            return false;
        }

        public boolean canUseMacAddress() {
            return false;
        }

        public boolean canUseNetworkState() {
            return false;
        }

        public boolean canUseStoragePermission() {
            return false;
        }

        public String getAndroidId() {
            return g.a();
        }

        public String getDevImei() {
            return g.e(this.b);
        }

        public Location getLocation() {
            return PrivacyInfoHelper.getLocation();
        }

        public String getMacAddress() {
            return g.g(this.b);
        }

        public String getOaid() {
            return J.c();
        }

        public boolean isCanUseAndroidId() {
            return false;
        }

        public boolean isCanUseLocation() {
            return this.a;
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

        public boolean isCsjUsePhoneState() {
            return false;
        }
    }

    public static void checkInit(AdnInitCallback adnInitCallback) {
        ReentrantLock reentrantLock = sInitLock;
        reentrantLock.lock();
        if (sInitState <= 1) {
            List<AdnInitCallback> list = sInitCallbacks;
            if (list.size() < 100) {
                list.add(adnInitCallback);
                reentrantLock.unlock();
                return;
            }
        }
        if (sInitState == 2) {
            reentrantLock.unlock();
            adnInitCallback.success();
        } else {
            reentrantLock.unlock();
            adnInitCallback.error(-1, "init error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getAdId(java.lang.Object r1, org.json.JSONObject r2) {
        /*
            if (r1 == 0) goto L2c
            boolean r0 = r1 instanceof com.meishu.sdk.core.ad.IAd
            if (r0 == 0) goto L17
            com.meishu.sdk.core.ad.IAd r1 = (com.meishu.sdk.core.ad.IAd) r1
            com.meishu.sdk.core.utils.ResultBean r0 = r1.getData()
            if (r0 == 0) goto L2c
            com.meishu.sdk.core.utils.ResultBean r1 = r1.getData()
            java.lang.String r1 = r1.getCid()
            goto L2d
        L17:
            boolean r0 = r1 instanceof com.meishu.sdk.core.ad.recycler.RecyclerAdData
            if (r0 == 0) goto L2c
            com.meishu.sdk.core.ad.recycler.RecyclerAdData r1 = (com.meishu.sdk.core.ad.recycler.RecyclerAdData) r1
            com.meishu.sdk.core.utils.ResultBean r0 = r1.getData()
            if (r0 == 0) goto L2c
            com.meishu.sdk.core.utils.ResultBean r1 = r1.getData()
            java.lang.String r1 = r1.getCid()
            goto L2d
        L2c:
            r1 = 0
        L2d:
            boolean r0 = com.noah.baseutil.F.c(r1)
            if (r0 == 0) goto L34
            return r1
        L34:
            if (r2 == 0) goto L3d
            java.lang.String r1 = "cid"
            java.lang.String r1 = r2.optString(r1)
            return r1
        L3d:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.meishu.MeishuAdHelper.getAdId(java.lang.Object, org.json.JSONObject):java.lang.String");
    }

    public static JSONObject getResponseContentObj(Object obj, String... strArr) {
        Field a2;
        try {
            for (String str : strArr) {
                if (obj != null && str != null && (a2 = d.a(obj.getClass(), str)) != null) {
                    a2.setAccessible(true);
                    obj = a2.get(obj);
                }
            }
            if (obj instanceof BaseAdSlot) {
                return new JSONObject(new Gson().toJson(obj));
            }
            return null;
        } catch (Throwable th) {
            RunLog.e(TAG, Log.getStackTraceString(th), new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r7 != false) goto L14;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0012. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getSdkCreateType(com.meishu.sdk.core.ad.recycler.RecyclerAdData r5, boolean r6, boolean r7) {
        /*
            int r0 = r5.getAdPatternType()
            int r1 = r5.getWidth()
            int r5 = r5.getHeight()
            r2 = 2
            r3 = 1
            r4 = 9
            if (r0 == r2) goto L26
            switch(r0) {
                case 11: goto L21;
                case 12: goto L21;
                case 13: goto L17;
                default: goto L15;
            }
        L15:
            r3 = -1
            goto L31
        L17:
            if (r1 < r5) goto L1c
            if (r7 == 0) goto L1f
            goto L31
        L1c:
            if (r7 == 0) goto L1f
            goto L2f
        L1f:
            r3 = 3
            goto L31
        L21:
            if (r1 < r5) goto L24
            goto L31
        L24:
            r3 = r4
            goto L31
        L26:
            if (r1 < r5) goto L2d
            if (r6 == 0) goto L2b
            goto L31
        L2b:
            r3 = 4
            goto L31
        L2d:
            if (r6 == 0) goto L30
        L2f:
            goto L24
        L30:
            r3 = 5
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.meishu.MeishuAdHelper.getSdkCreateType(com.meishu.sdk.core.ad.recycler.RecyclerAdData, boolean, boolean):int");
    }

    public static String getSdkVer() {
        return AdSdk.getVersionName();
    }

    public static void initIfNeeded(c cVar, com.noah.sdk.business.config.server.a aVar, boolean z) {
        AtomicBoolean atomicBoolean = sAlreadyInit;
        if (atomicBoolean.get()) {
            RunLog.w(TAG, "already init, meishu init skip", new Object[0]);
            return;
        }
        ReentrantLock reentrantLock = sInitLock;
        reentrantLock.lock();
        try {
            int i = sInitState;
            if (i != 1 && i != 2) {
                sInitState = 1;
                Context appContext = cVar.c().getAppContext();
                MSAdConfig.Builder customController = new MSAdConfig.Builder().appId(aVar.f()).userId(cVar.c().d().a("ali_utdid")).enableDebug(com.noah.sdk.business.engine.a.f().isDebug()).downloadConfirm(1).enableOaid(false).enableSdkPersonalRecommend(B.a(31)).customController(new a(z, appContext));
                if (cVar.c().e().getGlobalSdkConfigInt("disable_motion_sensor_" + aVar.i(), 0) == 1) {
                    customController.disableSensorType(1).disableSensorType(9).disableSensorType(4);
                }
                AdSdk.init(appContext, customController.build());
                RunLog.d(TAG, "meishu sdk init success!!!", new Object[0]);
                sInitState = 2;
                atomicBoolean.set(true);
                reentrantLock.unlock();
                return;
            }
            RunLog.w(TAG, "meishu init skip", new Object[0]);
            reentrantLock.unlock();
        } catch (Throwable th) {
            try {
                sInitState = 3;
                RunLog.e(TAG, "Meishu init error, ", th, new Object[0]);
            } finally {
                sInitLock.unlock();
            }
        }
    }

    public static boolean isValid(IAd iAd) {
        if (iAd != null) {
            return iAd.isAdValid();
        }
        return false;
    }
}
