package com.noah.adn.jingdong;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.jd.ad.sdk.dl.addata.JADMaterialData;
import com.jd.ad.sdk.nativead.JADNative;
import com.jd.ad.sdk.nativead.JADNativeInteractionListener;
import com.noah.api.SdkAdDetail;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.common.ThreadManager;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.d;
import com.noah.sdk.business.adn.p;
import com.noah.sdk.business.splash.e;
import com.noah.sdk.player.j;
import com.noah.sdk.util.G;
import com.noah.sdk.util.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class JingDongNativeSplashAdn extends p<JADNative> {
    public static final String e = "JingDongNativeSplashAdn";
    public JADNative d;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements JADNativeInteractionListener {
        public a() {
        }

        public void onClick(View view) {
            ((d) JingDongNativeSplashAdn.this).mAdTask.a(98, new String[]{((d) JingDongNativeSplashAdn.this).mAdnInfo.j(), ((d) JingDongNativeSplashAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((d) JingDongNativeSplashAdn.this).mAdTask.D(), ((d) JingDongNativeSplashAdn.this).mAdTask.getSlotKey(), JingDongNativeSplashAdn.e, new String[]{"onAdClicked"});
            JingDongNativeSplashAdn jingDongNativeSplashAdn = JingDongNativeSplashAdn.this;
            jingDongNativeSplashAdn.sendClickCallBack(((d) jingDongNativeSplashAdn).mAdAdapter);
        }

        public void onClose(View view) {
            v.a("Noah-Core", ((d) JingDongNativeSplashAdn.this).mAdTask.D(), ((d) JingDongNativeSplashAdn.this).mAdTask.getSlotKey(), JingDongNativeSplashAdn.e, new String[]{"onAdClose"});
            JingDongNativeSplashAdn jingDongNativeSplashAdn = JingDongNativeSplashAdn.this;
            jingDongNativeSplashAdn.sendCloseCallBack(((d) jingDongNativeSplashAdn).mAdAdapter);
        }

        public void onExposure() {
            JingDongNativeSplashAdn jingDongNativeSplashAdn = JingDongNativeSplashAdn.this;
            jingDongNativeSplashAdn.sendShowCallBack(((d) jingDongNativeSplashAdn).mAdAdapter);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements j.c {
        public final /* synthetic */ com.noah.sdk.player.b c;

        public b(com.noah.sdk.player.b bVar) {
            this.c = bVar;
        }

        public void a() {
        }

        public void a(int i) {
        }

        public boolean a(int i, int i2) {
            return false;
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
            JADNative jADNative = JingDongNativeSplashAdn.this.d;
            if (jADNative != null) {
                jADNative.getJADVideoReporter().reportVideoStart(this.c.getCurrentPosition());
            }
        }

        public void onCompletion() {
            JADNative jADNative = JingDongNativeSplashAdn.this.d;
            if (jADNative != null) {
                jADNative.getJADVideoReporter().reportVideoCompleted((float) this.c.getDuration());
            }
        }

        public void onPause() {
            long currentPosition = this.c.getCurrentPosition();
            JADNative jADNative = JingDongNativeSplashAdn.this.d;
            if (jADNative != null) {
                jADNative.getJADVideoReporter().reportVideoPause((float) currentPosition);
            }
        }

        public boolean b(int i, int i2) {
            long currentPosition = this.c.getCurrentPosition();
            JADNative jADNative = JingDongNativeSplashAdn.this.d;
            if (jADNative == null) {
                return false;
            }
            jADNative.getJADVideoReporter().reportVideoError((float) currentPosition, -111, -111);
            return false;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JADNative jADNative = JingDongNativeSplashAdn.this.d;
            if (jADNative != null) {
                jADNative.destroy();
                JingDongNativeSplashAdn.this.d = null;
            }
        }
    }

    public JingDongNativeSplashAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        JDAdHelper.a(((d) this).mContext, ((d) this).mAdnInfo.f(), J.c());
        ((d) this).mAdTask.a(70, new String[]{((d) this).mAdnInfo.j(), ((d) this).mAdnInfo.F()});
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        super/*com.noah.sdk.business.adn.d*/.destroy(aVar);
        ThreadManager.postDelayed(2, new c(), 1000L);
    }

    public void fetchAd(b.d<JADNative> dVar) {
        JingDongNativeAdn.fetchAdInner(dVar, ((d) this).mAdTask, ((d) this).mAdnInfo);
    }

    public e getAdView() {
        return super.getAdView();
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof JADNative)) {
            return -1.0d;
        }
        ((JADNative) obj).getJADExtra();
        return r3.getJADExtra().getPrice();
    }

    public boolean isReadyForShowImpl() {
        return (((d) this).mAdAdapter == null || this.d == null) ? false : true;
    }

    public void onAdResponse(List<JADNative> list) {
        List imageUrls;
        JADNative jADNative = list.get(0);
        this.d = jADNative;
        JADMaterialData jADMaterialData = JingDongNativeAdn.getJADMaterialData(jADNative);
        if (jADMaterialData == null) {
            return;
        }
        JSONObject a2 = JDAdHelper.a(jADNative.getInstanceId());
        String a3 = JDAdHelper.a(a2);
        g b2 = b(jADNative, a3, getFinalPrice(jADNative), getRealTimePriceFromSDK(jADNative), (Bitmap) null, a2, (SdkAdDetail) null, false, -1L);
        b2.b(1049, a3);
        b2.b(1116, G.h("noah_jd_logo"));
        b2.b(101, jADMaterialData.getTitle());
        b2.b(100, jADMaterialData.getDescription());
        b2.b(401, 2);
        b2.b(1010, Integer.valueOf(getCreateTypeFromAdn(jADNative)));
        b2.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), false));
        int mediaSpecSetType = jADMaterialData.getMediaSpecSetType();
        boolean z = 10007 == mediaSpecSetType || 10008 == mediaSpecSetType;
        Image cover = JingDongNativeAdn.getCover(jADMaterialData, ((d) this).mAdTask, ((d) this).mAdnInfo);
        b2.b(1072, Integer.valueOf((cover.getWidth() * 10) / cover.getHeight()));
        b2.b(1117, jADMaterialData.getVideoUrl());
        ArrayList arrayList = new ArrayList();
        if (jADMaterialData.getImageUrls() != null && (imageUrls = jADMaterialData.getImageUrls()) != null) {
            Iterator it = imageUrls.iterator();
            while (it.hasNext()) {
                arrayList.add(new Image((String) it.next(), cover.getWidth(), cover.getHeight(), cover.getScale()));
            }
        }
        b2.b(301, arrayList);
        b2.b(526, Boolean.valueOf(z));
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        super.registerViewForInteraction(aVar, viewGroup, list, list2, list3);
        JADNative jADNative = this.d;
        if (jADNative == null) {
            return;
        }
        jADNative.registerNativeView(getActivity(), viewGroup, list, (List) null, new a());
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
    }

    public com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar) {
        com.noah.sdk.player.b a2 = super.a(aVar);
        if (this.d != null) {
            a2.setVideoEventListener(new b(a2));
        }
        return a2;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(JADNative jADNative) {
        List dataList;
        if (jADNative == null || (dataList = jADNative.getDataList()) == null || dataList.isEmpty()) {
            return -1;
        }
        return JDAdHelper.a((JADMaterialData) dataList.get(0), false, false);
    }
}
