package com.noah.adn.mimo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.miui.zeus.mimo.sdk.MimoCustomController;
import com.miui.zeus.mimo.sdk.MimoSdk;
import com.miui.zeus.mimo.sdk.NativeAdData;
import com.miui.zeus.mimo.sdk.base.BaseAd;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.utils.MimoSdkInitHolder;
import com.noah.baseutil.C;
import com.noah.baseutil.F;
import com.noah.common.Image;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.download.d;
import com.noah.sdk.player.b;
import com.noah.sdk.service.u;
import com.noah.sdk.util.AdnInitCallback;
import com.noah.sdk.util.G;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class MimoHelper {
    private static final String TAG = "MimoHelper";
    private static final List<AdnInitCallback> sInitCallbacks = new ArrayList();
    private static final ReentrantLock sInitLock = new ReentrantLock();
    private static int sInitState;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends MimoCustomController {
        public boolean alist() {
            return false;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements MimoSdk.InitCallback {
        public void fail(int i, String str) {
            RunLog.d(MimoHelper.TAG, "mimo sdk init fail, error cod: %d, msg: %s", new Object[]{Integer.valueOf(i), str});
            ReentrantLock reentrantLock = MimoHelper.sInitLock;
            reentrantLock.lock();
            MimoHelper.sInitState = 3;
            List list = MimoHelper.sInitCallbacks;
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
            RunLog.d(MimoHelper.TAG, "mimo sdk init success!!!", new Object[0]);
            ReentrantLock reentrantLock = MimoHelper.sInitLock;
            reentrantLock.lock();
            MimoHelper.sInitState = 2;
            List list = MimoHelper.sInitCallbacks;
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

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c extends l.t {
        public final /* synthetic */ NativeAdData a;

        public c(NativeAdData nativeAdData) {
            this.a = nativeAdData;
        }

        public Drawable b() {
            return G.h("noah_sdk_mimo_ad_logo");
        }

        public List<Image> c() {
            int i;
            int i2;
            ArrayList arrayList = new ArrayList();
            List<String> imageList = this.a.getImageList();
            if (imageList == null) {
                return null;
            }
            for (String str : imageList) {
                RunLog.i(MimoHelper.TAG, "mimo cover img: %s", new Object[]{str});
                int adStyle = this.a.getAdStyle();
                if (adStyle == 212 || adStyle == 213) {
                    i = 3;
                    i2 = 2;
                } else {
                    i = 16;
                    i2 = 9;
                }
                arrayList.add(new Image(str, i, i2));
            }
            return arrayList;
        }

        public String d() {
            return this.a.getDesc();
        }

        public Image e() {
            return new Image(this.a.getIconUrl(), -1, -1);
        }

        public boolean f() {
            return F.c(this.a.getVideoUrl());
        }

        public int g() {
            return this.a.getAdType() == 2 ? 1 : 2;
        }

        public String h() {
            String str = (String) C.a(C.a(this.a, "a"), "mBrand");
            if (F.c(str)) {
                return str;
            }
            String appName = this.a.getAppName();
            return F.c(appName) ? appName : this.a.getTitle();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements d.n {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public d(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements d.a {
        public final /* synthetic */ NativeAdData a;

        public e(NativeAdData nativeAdData) {
            this.a = nativeAdData;
        }

        public String a() {
            return this.a.getAppName();
        }

        public String b() {
            return this.a.getAppPermission();
        }

        public long c() {
            return 0L;
        }

        public String d() {
            return this.a.getAppPrivacy();
        }

        public String e() {
            return this.a.getAppIntroduction();
        }

        public String f() {
            return this.a.getIconUrl();
        }

        public String g() {
            return this.a.getAppDeveloper();
        }

        public String h() {
            return this.a.getAppVersion();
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

    public static com.noah.sdk.business.download.a createApkInfoFetcher(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.adn.adapter.a aVar, NativeAdData nativeAdData) {
        return new com.noah.sdk.business.download.d(cVar, aVar, new e(nativeAdData));
    }

    public static synchronized com.noah.sdk.player.b createCustomVideoView(com.noah.sdk.business.adn.adapter.a aVar, NativeAdData nativeAdData, b.e eVar) {
        synchronized (MimoHelper.class) {
            if (!(aVar instanceof f)) {
                return null;
            }
            com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(eVar);
            aVar.m().b(1130, 1);
            aVar.m().b(1140, Boolean.valueOf(eVar.a()));
            return bVar;
        }
    }

    public static View findTagView(View view, String str) {
        View findTagView;
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getTag() != null && childAt.getTag().equals(str)) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (findTagView = findTagView(childAt, str)) != null) {
                return findTagView;
            }
        }
        return null;
    }

    public static d.n getAdnResponseInfo(BaseAd baseAd) {
        JSONObject responseContent = getResponseContent(baseAd);
        return new d(responseContent != null ? responseContent.toString() : "", responseContent != null ? responseContent.optString("id") : "");
    }

    public static int getCreateTypeFromAdn(String str, NativeAdData nativeAdData) {
        if (u.o().e().b(str, "enable_mino_material_api", 1) == 1) {
            String assetOrientation = nativeAdData.getAssetOrientation();
            int materialType = nativeAdData.getMaterialType();
            RunLog.i(TAG, "mimo getCreateTypeFromAdn orientation = " + assetOrientation + " materialType=" + materialType, new Object[0]);
            if (NativeAdData.AD_ASSET_ORIENTATION_HORIZONTAL.equals(assetOrientation)) {
                if (materialType == 1) {
                    return 1;
                }
                if (materialType == 3) {
                    return 4;
                }
            } else if (NativeAdData.AD_ASSET_ORIENTATION_VERTICAL.equals(assetOrientation)) {
                if (materialType == 1) {
                    return 9;
                }
                if (materialType == 3) {
                    return 5;
                }
            }
        }
        RunLog.i(TAG, "mimo creative type: %d", new Object[]{Integer.valueOf(nativeAdData.getAdStyle())});
        if (F.c(nativeAdData.getVideoUrl())) {
            return 4;
        }
        switch (nativeAdData.getAdStyle()) {
            case 211:
                return 1;
            case 212:
                return 2;
            case 213:
                return 3;
            default:
                return -1;
        }
    }

    public static l.t getNativeProductInfo(NativeAdData nativeAdData) {
        return new c(nativeAdData);
    }

    public static double getRealTimePriceFromSDK(NativeAdData nativeAdData) {
        Object obj;
        Map mediaExtraInfo = nativeAdData.getMediaExtraInfo();
        if (mediaExtraInfo == null || mediaExtraInfo.isEmpty() || (obj = mediaExtraInfo.get("price")) == null) {
            return 0.0d;
        }
        return ((Long) obj).doubleValue();
    }

    public static JSONObject getResponseContent(BaseAd baseAd) {
        BaseAdImpl baseAdImpl;
        MimoAdInfo mimoAdInfo;
        if (baseAd == null || (baseAdImpl = baseAd.mAdImpl) == null || (mimoAdInfo = baseAdImpl.a) == null) {
            return null;
        }
        Object a2 = com.noah.sdk.business.monitor.d.a(mimoAdInfo, new String[]{"mRawData"});
        if (a2 instanceof JSONObject) {
            return (JSONObject) a2;
        }
        return null;
    }

    public static String getSdkVer() {
        return MimoSdkInitHolder.getVersionName();
    }

    public static void initIfNeeded() {
        ReentrantLock reentrantLock = sInitLock;
        reentrantLock.lock();
        try {
            int i = sInitState;
            if (i != 1 && i != 2) {
                sInitState = 1;
                reentrantLock.unlock();
                Context appContext = u.o().getAppContext();
                if (com.noah.sdk.service.C.a(24)) {
                    appContext = new com.noah.adn.mimo.b(appContext);
                }
                MimoSdk.init(appContext, new a(), new b());
                MimoSdk.setDebugOn(com.noah.sdk.business.engine.a.f().isDebug());
                return;
            }
            RunLog.w(TAG, "mimo init skip", new Object[0]);
            reentrantLock.unlock();
        } catch (Throwable th) {
            sInitLock.unlock();
            throw th;
        }
    }
}
