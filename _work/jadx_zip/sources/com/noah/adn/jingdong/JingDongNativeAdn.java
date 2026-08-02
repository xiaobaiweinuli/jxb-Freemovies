package com.noah.adn.jingdong;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.jd.ad.sdk.dl.addata.JADMaterialData;
import com.jd.ad.sdk.dl.model.JADSlot;
import com.jd.ad.sdk.nativead.JADNative;
import com.jd.ad.sdk.nativead.JADNativeInteractionListener;
import com.jd.ad.sdk.nativead.JADNativeLoadListener;
import com.jd.ad.sdk.nativead.JADNativeSplashInteractionListener;
import com.noah.api.AdError;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.v;
import com.noah.common.Image;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.player.b;
import com.noah.sdk.util.G;
import com.noah.sdk.util.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class JingDongNativeAdn extends l<JADNative> {
    public static final String a = "JingDongNativeAdn";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements JADNativeLoadListener {
        public final /* synthetic */ JADNative a;
        public final /* synthetic */ b.d b;

        public a(JADNative jADNative, b.d dVar) {
            this.a = jADNative;
            this.b = dVar;
        }

        public void onLoadFailure(int i, String str) {
            this.b.d.a(new AdError(i, str));
        }

        public void onLoadSuccess() {
            List dataList = this.a.getDataList();
            if (dataList != null && !dataList.isEmpty() && dataList.get(0) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.a);
                this.b.d.onAdLoaded(arrayList);
                return;
            }
            onLoadFailure(-1, "load ad is empty");
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements JADNativeSplashInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public b(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onClick(View view) {
            ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.getSlotKey(), JingDongNativeAdn.a, "onAdClicked"});
            JingDongNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onClose(View view) {
        }

        public void onCountdown(int i) {
        }

        public void onExposure() {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.getSlotKey(), JingDongNativeAdn.a, "onAdExposure"});
            JingDongNativeAdn.this.sendShowCallBack(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements JADNativeInteractionListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onClick(View view) {
            ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdnInfo.F()});
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.getSlotKey(), JingDongNativeAdn.a, new String[]{"onAdClicked"});
            JingDongNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onClose(View view) {
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.getSlotKey(), JingDongNativeAdn.a, new String[]{"onAdClose"});
            JingDongNativeAdn.this.sendCloseCallBack(this.a);
        }

        public void onExposure() {
            com.noah.sdk.player.b bVar = (com.noah.sdk.player.b) ((l) JingDongNativeAdn.this).mCustomVideoViewMap.get(this.a);
            if (bVar != null && JingDongNativeAdn.this.isAutoPlay()) {
                bVar.t();
            }
            v.a("Noah-Core", ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.D(), ((com.noah.sdk.business.adn.d) JingDongNativeAdn.this).mAdTask.getSlotKey(), JingDongNativeAdn.a, new String[]{"onAdExposure"});
            JingDongNativeAdn.this.sendShowCallBack(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d extends l<JADNative>.s {
        public final /* synthetic */ JADNative f;
        public final /* synthetic */ com.noah.sdk.player.b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(f fVar, com.noah.sdk.player.b bVar, JADNative jADNative, com.noah.sdk.player.b bVar2) {
            super(JingDongNativeAdn.this, fVar, bVar);
            this.f = jADNative;
            this.g = bVar2;
        }

        public boolean b(int i, int i2) {
            this.f.getJADVideoReporter().reportVideoError(this.g.getCurrentPosition(), -111, -111);
            return super.b(i, i2);
        }

        public void e() {
            this.f.getJADVideoReporter().reportVideoStart(this.g.getCurrentPosition());
            super.e();
        }

        public void onCompletion() {
            this.f.getJADVideoReporter().reportVideoCompleted((float) this.g.getDuration());
            super.onCompletion();
        }

        public void onPause() {
            this.f.getJADVideoReporter().reportVideoPause(this.g.getCurrentPosition());
            super.onPause();
        }
    }

    public JingDongNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        JDAdHelper.a(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdnInfo.f(), J.c());
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCaches());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public static void fetchAdInner(b.d<JADNative> dVar, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        JADNative jADNative = new JADNative(new JADSlot.Builder().setSlotID(aVar.F()).setImageSize(b(cVar, aVar), a(cVar, aVar)).setAdType(aVar.e() == 7 ? 1 : 2).build());
        jADNative.loadAd(new a(jADNative, dVar));
    }

    public static Image getCover(JADMaterialData jADMaterialData, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        double d2;
        int i;
        int i2;
        int b2 = (int) b(cVar, aVar);
        int a2 = (int) a(cVar, aVar);
        int mediaSpecSetType = jADMaterialData.getMediaSpecSetType();
        if (10003 != mediaSpecSetType) {
            if (10010 != mediaSpecSetType) {
                if (10004 == mediaSpecSetType || 10005 == mediaSpecSetType) {
                    d2 = 1.5d;
                    i2 = 3;
                    i = 2;
                } else {
                    if (10006 == mediaSpecSetType) {
                        d2 = 2.0d;
                        i = 1;
                    } else if (10002 != mediaSpecSetType) {
                        if (10001 == mediaSpecSetType) {
                            d2 = 0.6666666666666666d;
                            i = 3;
                        } else if (10007 != mediaSpecSetType) {
                            if (10008 != mediaSpecSetType) {
                                i = a2;
                                i2 = b2;
                                d2 = -1.0d;
                            }
                        }
                    }
                    i2 = 2;
                }
                return new Image("", i2, i, d2);
            }
            d2 = 0.5625d;
            i2 = 9;
            i = 16;
            return new Image("", i2, i, d2);
        }
        d2 = 1.7777777777777777d;
        i = 9;
        i2 = 16;
        return new Image("", i2, i, d2);
    }

    public static JADMaterialData getJADMaterialData(JADNative jADNative) {
        List dataList;
        if (jADNative == null || (dataList = jADNative.getDataList()) == null || dataList.isEmpty() || dataList.get(0) == null) {
            return null;
        }
        return (JADMaterialData) dataList.get(0);
    }

    public void checkoutAdnSdkBuildIn() {
    }

    public u<JADNative> createEnityRecyle() {
        return new e();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        JADNative jADNative;
        if (aVar != null && (jADNative = (JADNative) ((l) this).mNativeAdMap.get(aVar)) != null) {
            jADNative.destroy();
            ((l) this).mNativeAdMap.remove(aVar);
        }
        super.destroy(aVar);
    }

    public void destroyMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
        super.destroyMediaView(aVar, view);
    }

    public void fetchAd(b.d<JADNative> dVar) {
        super.fetchAd(dVar);
        fetchAdInner(dVar, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo);
    }

    public View getAdChoicesView(com.noah.sdk.business.adn.adapter.a aVar) {
        Drawable m;
        ImageView imageView = new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
        if (aVar == null || (m = aVar.m().m()) == null) {
            return null;
        }
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(m);
        return imageView;
    }

    public View getAdIconView(com.noah.sdk.business.adn.adapter.a aVar) {
        return new ImageView(((com.noah.sdk.business.adn.d) this).mContext);
    }

    public int getApkDownloadStatus(com.noah.sdk.business.adn.adapter.a aVar) {
        return -1;
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            JADNative jADNative = (JADNative) ((l) this).mNativeAdMap.get(aVar);
            if (jADNative == null) {
                return null;
            }
            if (aVar.J()) {
                com.noah.sdk.player.b a2 = a(aVar, jADNative);
                if (a2 != null) {
                    ((l) this).mCustomVideoViewMap.put(aVar, a2);
                    return a2;
                }
                return createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, aVar.m().n0(), aVar);
            }
            return createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, aVar.m().n0(), aVar);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof JADNative)) {
            return -1.0d;
        }
        if (((JADNative) obj).getJADExtra() != null) {
            return r3.getJADExtra().getPrice();
        }
        return -1.0d;
    }

    public void onAdResponse(List<JADNative> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        for (JADNative jADNative : list) {
            if (getJADMaterialData(jADNative) != null) {
                g buildProduct = buildProduct(jADNative);
                f fVar = new f(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
                ((l) this).mNativeAdMap.put(fVar, jADNative);
                ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(fVar);
                if (((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
                    preDownloadImagesIfEnable(buildProduct.n0());
                }
            }
        }
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        JADNative jADNative;
        Activity activity;
        if (aVar == null || (jADNative = (JADNative) ((l) this).mNativeAdMap.get(aVar)) == null || (activity = getActivity()) == null) {
            return;
        }
        if (((com.noah.sdk.business.adn.d) this).mAdnInfo.e() == 7) {
            jADNative.registerNativeView(activity, viewGroup, list, (List) null, new b(aVar));
        } else {
            jADNative.registerNativeView(activity, viewGroup, list, (List) null, new c(aVar));
        }
    }

    public void setDownloadConfirmListener(com.noah.sdk.business.adn.adapter.a aVar, IDownloadConfirmListener iDownloadConfirmListener) {
    }

    public void setNativeAdToChoiceView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    public void setNativeAdToMediaView(com.noah.sdk.business.adn.adapter.a aVar, View view) {
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements u<JADNative> {
        public e() {
        }

        public boolean a(JADNative jADNative) {
            return true;
        }

        public void a(JADNative jADNative, boolean z) {
            if (z) {
                jADNative.destroy();
            }
        }
    }

    public static float a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        return cVar.c().e().a(cVar.getSlotKey(), aVar.i(), "jd_native_height", 9);
    }

    public static float b(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar) {
        return cVar.c().e().a(cVar.getSlotKey(), aVar.i(), "jd_native_width", 16);
    }

    public final com.noah.sdk.player.b a(com.noah.sdk.business.adn.adapter.a aVar, JADNative jADNative) {
        JADMaterialData jADMaterialData = getJADMaterialData(jADNative);
        if (jADMaterialData == null || !(aVar instanceof f)) {
            return null;
        }
        f fVar = (f) aVar;
        b.e customMediaViewParams = getCustomMediaViewParams(fVar, jADMaterialData.getVideoUrl(), new Image(jADMaterialData.getImageUrls().size() > 0 ? (String) jADMaterialData.getImageUrls().get(0) : "", jADMaterialData.getImageWidth(), jADMaterialData.getImageHeight()));
        com.noah.sdk.player.b bVar = new com.noah.sdk.player.b(customMediaViewParams);
        aVar.m().b(1130, 1);
        aVar.m().b(1140, Boolean.valueOf(customMediaViewParams.a()));
        bVar.setVideoEventListener(new d(fVar, bVar, jADNative, bVar));
        return bVar;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(JADNative jADNative) {
        JADMaterialData jADMaterialData;
        if (jADNative == null || (jADMaterialData = getJADMaterialData(jADNative)) == null) {
            return -1;
        }
        return JDAdHelper.a(jADMaterialData, configUseVideoAdAsImageAd(), useMultiImageAsSingle());
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public g buildProduct(JADNative jADNative) {
        boolean z;
        List imageUrls;
        g buildProduct = super.buildProduct(jADNative);
        JSONObject a2 = JDAdHelper.a(jADNative.getInstanceId());
        if (a2 != null) {
            buildProduct.b(1021, a2.toString());
        }
        buildProduct.b(1049, JDAdHelper.a(a2));
        buildProduct.b(1116, G.h("noah_jad_logo_normal"));
        JADMaterialData jADMaterialData = getJADMaterialData(jADNative);
        if (jADMaterialData != null) {
            buildProduct.b(101, jADMaterialData.getDescription());
            buildProduct.b(100, jADMaterialData.getTitle());
            int mediaSpecSetType = jADMaterialData.getMediaSpecSetType();
            z = 10007 == mediaSpecSetType || 10008 == mediaSpecSetType;
            Image cover = getCover(jADMaterialData, ((com.noah.sdk.business.adn.d) this).mAdTask, ((com.noah.sdk.business.adn.d) this).mAdnInfo);
            buildProduct.b(1072, Integer.valueOf((cover.getWidth() * 10) / cover.getHeight()));
            buildProduct.b(1117, jADMaterialData.getVideoUrl());
            ArrayList arrayList = new ArrayList();
            if (jADMaterialData.getImageUrls() != null && (imageUrls = jADMaterialData.getImageUrls()) != null) {
                Iterator it = imageUrls.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Image((String) it.next(), cover.getWidth(), cover.getHeight(), cover.getScale()));
                    if (useMultiImageAsSingle()) {
                        break;
                    }
                }
            }
            buildProduct.b(301, arrayList);
        } else {
            z = false;
        }
        buildProduct.b(526, Boolean.valueOf(!configUseVideoAdAsImageAd() && z));
        if (z) {
            buildProduct.b(1067, Integer.valueOf(jADMaterialData.getVideoDuration()));
        }
        buildProduct.b(102, com.noah.sdk.business.ad.c.a(getSlotKey(), false));
        buildProduct.b(401, 2);
        return buildProduct;
    }
}
