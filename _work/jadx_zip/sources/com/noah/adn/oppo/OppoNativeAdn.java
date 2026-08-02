package com.noah.adn.oppo;

import android.view.View;
import android.view.ViewGroup;
import com.heytap.msp.mobad.api.ad.NativeAdvanceAd;
import com.heytap.msp.mobad.api.listener.INativeAdvanceInteractListener;
import com.heytap.msp.mobad.api.listener.INativeAdvanceLoadListener;
import com.heytap.msp.mobad.api.listener.INativeAdvanceMediaListener;
import com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo;
import com.heytap.msp.mobad.api.params.INativeAdvanceData;
import com.heytap.msp.mobad.api.params.MediaView;
import com.heytap.msp.mobad.api.params.NativeAdvanceContainer;
import com.noah.api.AdError;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.b;
import com.noah.sdk.business.adn.l;
import com.noah.sdk.business.cache.u;
import com.noah.sdk.business.download.d;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class OppoNativeAdn extends l<INativeAdvanceData> {
    public static final String c = "OppoNativeAdn";
    public NativeAdvanceAd a;
    public MediaView b;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements INativeAdvanceLoadListener {
        public final /* synthetic */ b.d a;

        public a(b.d dVar) {
            this.a = dVar;
        }

        public void onAdFailed(int i, String str) {
            this.a.d.a(new AdError(i, str));
        }

        public void onAdSuccess(List<INativeAdvanceData> list) {
            this.a.d.onAdLoaded(list);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements d.a {
        public final /* synthetic */ INativeAdvanceComplianceInfo a;
        public final /* synthetic */ JSONObject b;

        public b(INativeAdvanceComplianceInfo iNativeAdvanceComplianceInfo, JSONObject jSONObject) {
            this.a = iNativeAdvanceComplianceInfo;
            this.b = jSONObject;
        }

        public String a() {
            return this.a.getAppName();
        }

        public String b() {
            JSONObject jSONObject = this.b;
            if (jSONObject != null) {
                return jSONObject.optString("permissionUrl");
            }
            return "";
        }

        public long c() {
            return 0L;
        }

        public String d() {
            JSONObject jSONObject = this.b;
            if (jSONObject != null) {
                return jSONObject.optString("privacyUrl");
            }
            return "";
        }

        public String e() {
            JSONObject jSONObject = this.b;
            if (jSONObject != null) {
                return jSONObject.optString("funcDescUrl");
            }
            return "";
        }

        public String f() {
            return "";
        }

        public String g() {
            return this.a.getDeveloperName();
        }

        public String h() {
            return this.a.getAppVersion();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements INativeAdvanceInteractListener {
        public final /* synthetic */ com.noah.sdk.business.adn.adapter.a a;

        public c(com.noah.sdk.business.adn.adapter.a aVar) {
            this.a = aVar;
        }

        public void onClick() {
            ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.a(98, new String[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.getSlotKey(), OppoNativeAdn.c, "onAdClicked"});
            OppoNativeAdn.this.sendClickCallBack(this.a);
        }

        public void onError(int i, String str) {
            ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.a(107, new String[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.getSlotKey(), OppoNativeAdn.c, "onError"});
        }

        public void onShow() {
            ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.a(97, new String[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdnInfo.F()});
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.getSlotKey(), OppoNativeAdn.c, "onShow"});
            OppoNativeAdn.this.sendShowCallBack(this.a);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements INativeAdvanceMediaListener {
        public d() {
        }

        public void onVideoPlayComplete() {
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.getSlotKey(), OppoNativeAdn.c, "onVideoCompleted"});
            OppoNativeAdn oppoNativeAdn = OppoNativeAdn.this;
            oppoNativeAdn.onVideoCompletion(((com.noah.sdk.business.adn.d) oppoNativeAdn).mAdAdapter);
        }

        public void onVideoPlayError(int i, String str) {
            RunLog.i(OppoNativeAdn.c, "oppo onVideoPlayError, code: " + i + " ,msg: " + str, new Object[0]);
            OppoNativeAdn oppoNativeAdn = OppoNativeAdn.this;
            oppoNativeAdn.onVideoError(((com.noah.sdk.business.adn.d) oppoNativeAdn).mAdAdapter, 0, 0);
        }

        public void onVideoPlayStart() {
            RunLog.i(OppoNativeAdn.c, "oppo onVideoPlayStart", new Object[0]);
            RunLog.i("Noah-Core", ((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.D(), new Object[]{((com.noah.sdk.business.adn.d) OppoNativeAdn.this).mAdTask.getSlotKey(), OppoNativeAdn.c, "onVideoStart"});
            OppoNativeAdn oppoNativeAdn = OppoNativeAdn.this;
            oppoNativeAdn.onVideoPlay(((com.noah.sdk.business.adn.d) oppoNativeAdn).mAdAdapter);
        }
    }

    public OppoNativeAdn(com.noah.sdk.business.config.server.a aVar, com.noah.sdk.business.engine.c cVar) {
        super(aVar, cVar);
        OppoAdHelper.initIfNeeded(cVar.c().getAppContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.f());
        ((com.noah.sdk.business.adn.d) this).mAdnWatcher.a(tryGetAdnCache());
        ((com.noah.sdk.business.adn.d) this).mAdTask.a(70, new String[]{((com.noah.sdk.business.adn.d) this).mAdnInfo.j(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F()});
    }

    public u<INativeAdvanceData> createEnityRecyle() {
        return new e();
    }

    public void destroy(com.noah.sdk.business.adn.adapter.a aVar) {
        Object obj = ((l) this).mNativeAd;
        if (obj != null) {
            ((INativeAdvanceData) obj).release();
        }
        NativeAdvanceAd nativeAdvanceAd = this.a;
        if (nativeAdvanceAd != null) {
            nativeAdvanceAd.destroyAd();
        }
        this.b = null;
        super.destroy(aVar);
    }

    public void fetchAd(b.d<INativeAdvanceData> dVar) {
        super.fetchAd(dVar);
        dVar.d.a();
        NativeAdvanceAd nativeAdvanceAd = new NativeAdvanceAd(((com.noah.sdk.business.adn.d) this).mAdTask.c().getAppContext(), ((com.noah.sdk.business.adn.d) this).mAdnInfo.F(), new a(dVar));
        this.a = nativeAdvanceAd;
        nativeAdvanceAd.loadAd();
    }

    public ViewGroup getAdContainer(com.noah.sdk.business.adn.adapter.a aVar, boolean z) {
        return new NativeAdvanceContainer(getContext());
    }

    public View getMediaView(com.noah.sdk.business.adn.adapter.a aVar) {
        try {
            if (((l) this).mNativeAd == null || ((com.noah.sdk.business.adn.d) this).mAdAdapter == null) {
                return null;
            }
            if (e()) {
                MediaView mediaView = new MediaView(((com.noah.sdk.business.adn.d) this).mContext);
                this.b = mediaView;
                return mediaView;
            }
            return createImageLayout(((com.noah.sdk.business.adn.d) this).mContext, ((com.noah.sdk.business.adn.d) this).mAdAdapter.m().n0(), ((com.noah.sdk.business.adn.d) this).mAdAdapter);
        } catch (Throwable th) {
            NHLogger.sendException(th);
            return null;
        }
    }

    public double getRealTimePriceFromSDK(Object obj) {
        if (!(obj instanceof INativeAdvanceData)) {
            return -1.0d;
        }
        double ecpm = ((INativeAdvanceData) obj).getECPM();
        if (ecpm >= 0.0d) {
            return ecpm;
        }
        return -1.0d;
    }

    public void onAdResponse(List<INativeAdvanceData> list) {
        super/*com.noah.sdk.business.adn.d*/.onAdResponse(list);
        INativeAdvanceData iNativeAdvanceData = list.get(0);
        ((l) this).mNativeAd = iNativeAdvanceData;
        g buildProduct = buildProduct(iNativeAdvanceData);
        com.noah.adn.oppo.b bVar = new com.noah.adn.oppo.b(buildProduct, this, ((com.noah.sdk.business.adn.d) this).mAdTask);
        ((com.noah.sdk.business.adn.d) this).mAdAdapter = bVar;
        ((com.noah.sdk.business.adn.d) this).mAdAdapterList.add(bVar);
        if (!e() && ((com.noah.sdk.business.adn.d) this).mAdTask.getRequestInfo().enableImagePreDownload) {
            preDownloadImagesIfEnable(buildProduct.n0());
        }
        a((INativeAdvanceData) ((l) this).mNativeAd, buildProduct, ((com.noah.sdk.business.adn.d) this).mAdAdapter);
    }

    public void registerViewForInteraction(com.noah.sdk.business.adn.adapter.a aVar, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3) {
        Object obj = ((l) this).mNativeAd;
        if (obj == null || aVar == null) {
            return;
        }
        ((INativeAdvanceData) obj).setInteractListener(new c(aVar));
        if (viewGroup instanceof NativeAdvanceContainer) {
            ((INativeAdvanceData) ((l) this).mNativeAd).bindToView(getContext(), (NativeAdvanceContainer) viewGroup, list);
        }
        MediaView mediaView = this.b;
        if (mediaView != null) {
            ((INativeAdvanceData) ((l) this).mNativeAd).bindMediaView(((com.noah.sdk.business.adn.d) this).mContext, mediaView, new d());
        }
    }

    public void sendLossNotification(com.noah.sdk.business.adn.adapter.a aVar, int i, int i2) {
        super/*com.noah.sdk.business.adn.d*/.sendLossNotification(aVar, i, i2);
        Object obj = ((l) this).mNativeAd;
        if (obj != null) {
            ((INativeAdvanceData) obj).notifyRankLoss(1, "other", i);
        }
    }

    public void sendWinNotification(com.noah.sdk.business.adn.adapter.a aVar, int i) {
        super/*com.noah.sdk.business.adn.d*/.sendWinNotification(aVar, i);
        Object obj = ((l) this).mNativeAd;
        if (obj != null) {
            ((INativeAdvanceData) obj).notifyRankWin(0);
        }
    }

    public final boolean e() {
        Object obj = ((l) this).mNativeAd;
        return obj != null && (((INativeAdvanceData) obj).getCreativeType() == 13 || ((INativeAdvanceData) ((l) this).mNativeAd).getCreativeType() == 16);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements u<INativeAdvanceData> {
        public e() {
        }

        public boolean a(INativeAdvanceData iNativeAdvanceData) {
            return true;
        }

        public void a(INativeAdvanceData iNativeAdvanceData, boolean z) {
            iNativeAdvanceData.setInteractListener((INativeAdvanceInteractListener) null);
            if (z) {
                iNativeAdvanceData.release();
            }
        }
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int getCreateTypeFromAdn(INativeAdvanceData iNativeAdvanceData) {
        if (iNativeAdvanceData != null) {
            return OppoAdHelper.getSdkCreateType(iNativeAdvanceData, configUseVideoAdAsImageAd());
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.heytap.msp.mobad.api.params.INativeAdvanceData r4, com.noah.sdk.business.ad.g r5, com.noah.sdk.business.adn.adapter.a r6) {
        /*
            r3 = this;
            boolean r0 = r5.x3()
            if (r0 == 0) goto L45
            com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo r4 = r4.getComplianceInfo()
            if (r4 != 0) goto Ld
            return
        Ld:
            r0 = 1021(0x3fd, float:1.431E-42)
            r1 = 0
            java.lang.Object r5 = r5.a(r0, r1)
            java.lang.String r5 = (java.lang.String) r5
            boolean r0 = com.noah.baseutil.F.c(r5)
            if (r0 == 0) goto L26
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L22
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L22
            goto L27
        L22:
            r5 = move-exception
            r5.printStackTrace()
        L26:
            r0 = r1
        L27:
            if (r0 == 0) goto L2f
            java.lang.String r5 = "appPrivacyData"
            org.json.JSONObject r1 = r0.optJSONObject(r5)
        L2f:
            com.noah.sdk.business.download.d r5 = new com.noah.sdk.business.download.d
            com.noah.sdk.business.engine.c r0 = r3.mAdTask
            com.noah.adn.oppo.OppoNativeAdn$b r2 = new com.noah.adn.oppo.OppoNativeAdn$b
            r2.<init>(r4, r1)
            r5.<init>(r0, r6, r2)
            r5.e()
            java.util.Map r4 = r3.mDownloadFetcherMap
            if (r4 == 0) goto L45
            r4.put(r6, r5)
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.oppo.OppoNativeAdn.a(com.heytap.msp.mobad.api.params.INativeAdvanceData, com.noah.sdk.business.ad.g, com.noah.sdk.business.adn.adapter.a):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.noah.sdk.business.ad.g buildProduct(com.heytap.msp.mobad.api.params.INativeAdvanceData r9) {
        /*
            r8 = this;
            com.noah.sdk.business.ad.g r0 = super.buildProduct(r9)
            com.heytap.msp.mobad.api.params.INativeAdvanceComplianceInfo r1 = r9.getComplianceInfo()
            r2 = 1
            if (r1 == 0) goto Ld
            r1 = r2
            goto Le
        Ld:
            r1 = 0
        Le:
            java.lang.String r3 = r9.getDesc()
            r4 = 101(0x65, float:1.42E-43)
            r0.b(r4, r3)
            java.lang.String r3 = r9.getTitle()
            r4 = 100
            r0.b(r4, r3)
            java.lang.String r3 = r9.getClickBnText()
            r4 = 1024(0x400, float:1.435E-42)
            r0.b(r4, r3)
            java.lang.String r3 = r8.getSlotKey()
            java.lang.String r3 = com.noah.sdk.business.ad.c.a(r3, r1)
            r4 = 102(0x66, float:1.43E-43)
            r0.b(r4, r3)
            if (r1 == 0) goto L3a
            r1 = r2
            goto L3b
        L3a:
            r1 = 2
        L3b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3 = 401(0x191, float:5.62E-43)
            r0.b(r3, r1)
            org.json.JSONObject r1 = com.noah.adn.oppo.OppoAdHelper.getNativeResponseContent(r9)
            if (r1 == 0) goto L53
            java.lang.String r1 = r1.toString()
            r3 = 1021(0x3fd, float:1.431E-42)
            r0.b(r3, r1)
        L53:
            int r1 = r9.getCreativeType()
            int r3 = r9.getCreativeType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "oppo creative type: %d"
            java.lang.String r5 = "OppoNativeAdn"
            com.noah.logger.util.RunLog.i(r5, r4, r3)
            r3 = 3
            if (r1 != r3) goto L72
            java.util.List r9 = r9.getIconFiles()
            goto L76
        L72:
            java.util.List r9 = r9.getImgFiles()
        L76:
            boolean r3 = com.noah.baseutil.k.a(r9)
            if (r3 != 0) goto Lde
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 13
            r6 = 9
            r7 = 16
            if (r1 == r4) goto La3
            r4 = 15
            if (r1 == r4) goto La0
            if (r1 == r7) goto La0
            r4 = 6
            if (r1 == r4) goto La3
            r4 = 7
            if (r1 == r4) goto L9b
            r4 = 8
            if (r1 == r4) goto L9b
            r1 = r2
            goto La5
        L9b:
            r2 = 32
            r1 = 21
            goto La5
        La0:
            r2 = r6
            r1 = r7
            goto La5
        La3:
            r1 = r6
            r2 = r7
        La5:
            java.util.Iterator r9 = r9.iterator()
        La9:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto Ld9
            java.lang.Object r4 = r9.next()
            com.heytap.msp.mobad.api.params.INativeAdFile r4 = (com.heytap.msp.mobad.api.params.INativeAdFile) r4
            java.lang.String r6 = r4.getUrl()
            boolean r6 = com.noah.baseutil.F.c(r6)
            if (r6 == 0) goto La9
            java.lang.String r6 = r4.getUrl()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "oppo img: %s"
            com.noah.logger.util.RunLog.i(r5, r7, r6)
            com.noah.common.Image r6 = new com.noah.common.Image
            java.lang.String r4 = r4.getUrl()
            r6.<init>(r4, r2, r1)
            r3.add(r6)
            goto La9
        Ld9:
            r9 = 301(0x12d, float:4.22E-43)
            r0.b(r9, r3)
        Lde:
            boolean r9 = r8.e()
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            r1 = 526(0x20e, float:7.37E-43)
            r0.b(r1, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.noah.adn.oppo.OppoNativeAdn.buildProduct(com.heytap.msp.mobad.api.params.INativeAdvanceData):com.noah.sdk.business.ad.g");
    }
}
