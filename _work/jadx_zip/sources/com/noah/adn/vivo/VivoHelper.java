package com.noah.adn.vivo;

import com.noah.baseutil.F;
import com.noah.logger.util.RunLog;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.E;
import com.noah.sdk.util.J;
import com.noah.sdk.util.g;
import com.vivo.mobilead.manager.VInitCallback;
import com.vivo.mobilead.manager.VivoAdManager;
import com.vivo.mobilead.model.VAdConfig;
import com.vivo.mobilead.model.VCustomController;
import com.vivo.mobilead.model.VLocation;
import com.vivo.mobilead.unified.base.VivoAdError;
import com.vivo.mobilead.util.k1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class VivoHelper {
    private static final String TAG = "VivoHelper";
    private static final List<AdnInitCallback> sInitCallbacks = new ArrayList();
    private static final ReentrantLock sInitLock = new ReentrantLock();
    private static int sInitState;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends VCustomController {
        public final /* synthetic */ com.noah.sdk.business.engine.a a;

        public a(com.noah.sdk.business.engine.a aVar) {
            this.a = aVar;
        }

        public String getImei() {
            return g.e(this.a.getAppContext());
        }

        public VLocation getLocation() {
            try {
                return new VLocation(Double.parseDouble(String.valueOf(this.a.getSdkConfig().getLongtitude())), Double.parseDouble(String.valueOf(this.a.getSdkConfig().getLatitude())));
            } catch (Exception unused) {
                return null;
            }
        }

        public String getOaid() {
            return J.c();
        }

        public boolean isCanPersonalRecommend() {
            return false;
        }

        public boolean isCanUseLocation() {
            return false;
        }

        public boolean isCanUsePhoneState() {
            return false;
        }

        public boolean isCanUseWriteExternal() {
            return false;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements VInitCallback {
        public void failed(VivoAdError vivoAdError) {
            RunLog.d(VivoHelper.TAG, "vivo sdk init fail, error cod: %d, msg: %s", new Object[]{Integer.valueOf(vivoAdError.getCode()), vivoAdError.getMsg()});
            ReentrantLock reentrantLock = VivoHelper.sInitLock;
            reentrantLock.lock();
            VivoHelper.sInitState = 3;
            List list = VivoHelper.sInitCallbacks;
            ArrayList arrayList = new ArrayList(list);
            list.clear();
            reentrantLock.unlock();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AdnInitCallback adnInitCallback = (AdnInitCallback) it.next();
                if (adnInitCallback != null) {
                    adnInitCallback.error(vivoAdError.getCode(), vivoAdError.getMsg());
                }
                it.remove();
            }
        }

        public void suceess() {
            RunLog.d(VivoHelper.TAG, "vivo sdk init success!!!", new Object[0]);
            ReentrantLock reentrantLock = VivoHelper.sInitLock;
            reentrantLock.lock();
            VivoHelper.sInitState = 2;
            List list = VivoHelper.sInitCallbacks;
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

    public static String getAdId(JSONObject jSONObject) {
        return jSONObject.optString("adId");
    }

    public static void initIfNeeded(com.noah.sdk.business.engine.a aVar, com.noah.sdk.business.config.server.a aVar2) {
        if (com.noah.sdk.business.config.local.a.k) {
            E.a(k1.class, "b", Boolean.TRUE);
        }
        ReentrantLock reentrantLock = sInitLock;
        reentrantLock.lock();
        try {
            int i = sInitState;
            if (i != 1 && i != 2) {
                sInitState = 1;
                reentrantLock.unlock();
                RunLog.d(TAG, "vivo init start", new Object[0]);
                VivoAdManager.getInstance().init(com.noah.sdk.business.engine.a.b(), new VAdConfig.Builder().setMediaId(aVar2.f()).setDebug(com.noah.sdk.business.config.local.a.k).setCustomController(new a(aVar)).build(), new b());
                return;
            }
            RunLog.w(TAG, "vivo init skip", new Object[0]);
            reentrantLock.unlock();
        } catch (Throwable th) {
            sInitLock.unlock();
            throw th;
        }
    }

    public static String getSdkVer() {
        if (!F.b("6.2.7.0")) {
            return "6.2.7.0";
        }
        return com.noah.sdk.business.config.server.a.a("com.uc.platform.adq", "vivo-impl");
    }
}
