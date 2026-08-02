package com.noah.adn.pangolin;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.noah.adn.pangolin.PangolinHelper;
import com.noah.logger.NHLogger;
import com.noah.logger.util.RunLog;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class d {
    public static final String a = "PangolinBusinessLoader";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class a implements TTAdNative.DrawFeedAdListener {
        public final SoftReference<InterfaceC0005d<TTDrawFeedAd>> a;

        public a(InterfaceC0005d<TTDrawFeedAd> interfaceC0005d) {
            this.a = new SoftReference<>(interfaceC0005d);
        }

        public void onDrawFeedAdLoad(List<TTDrawFeedAd> list) {
            try {
                InterfaceC0005d<TTDrawFeedAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onSuccess(list);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onError(int i, String str) {
            try {
                InterfaceC0005d<TTDrawFeedAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onError(i, str);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class b implements TTAdNative.FeedAdListener {
        public final SoftReference<InterfaceC0005d<TTFeedAd>> a;

        public b(InterfaceC0005d<TTFeedAd> interfaceC0005d) {
            this.a = new SoftReference<>(interfaceC0005d);
        }

        public void onError(int i, String str) {
            try {
                InterfaceC0005d<TTFeedAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onError(i, str);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onFeedAdLoad(List<TTFeedAd> list) {
            try {
                InterfaceC0005d<TTFeedAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onSuccess(list);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface c<T> {
        void onAdLoaded(T t);

        void onError(int i, String str);
    }

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.pangolin.d$d, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface InterfaceC0005d<T> {
        void onError(int i, String str);

        void onSuccess(List<T> list);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class e implements TTAdNative.NativeAdListener {
        public final SoftReference<InterfaceC0005d<TTNativeAd>> a;

        public e(InterfaceC0005d<TTNativeAd> interfaceC0005d) {
            this.a = new SoftReference<>(interfaceC0005d);
        }

        public void onError(int i, String str) {
            try {
                InterfaceC0005d<TTNativeAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onError(i, str);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }

        public void onNativeAdLoad(List<TTNativeAd> list) {
            try {
                InterfaceC0005d<TTNativeAd> interfaceC0005d = this.a.get();
                if (interfaceC0005d != null) {
                    interfaceC0005d.onSuccess(list);
                    this.a.clear();
                }
            } catch (Throwable th) {
                NHLogger.sendException(th);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class f {

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements InterfaceC0005d<TTNativeAd> {
            public final /* synthetic */ c a;

            public a(c cVar) {
                this.a = cVar;
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onError(int i, String str) {
                try {
                    this.a.onError(i, str);
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                }
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onSuccess(List<TTNativeAd> list) {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            this.a.onAdLoaded(new ArrayList(list));
                        }
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                onError(1001, "pangolin fill but empty");
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class b implements InterfaceC0005d<TTFeedAd> {
            public final /* synthetic */ c a;

            public b(c cVar) {
                this.a = cVar;
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onError(int i, String str) {
                try {
                    this.a.onError(i, str);
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                }
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onSuccess(List<TTFeedAd> list) {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(list);
                            this.a.onAdLoaded(arrayList);
                        }
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                onError(1001, "pangolin fill but empty");
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class c implements InterfaceC0005d<TTDrawFeedAd> {
            public final /* synthetic */ c a;

            public c(c cVar) {
                this.a = cVar;
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onError(int i, String str) {
                try {
                    this.a.onError(i, str);
                } catch (Throwable th) {
                    NHLogger.sendException(th);
                }
            }

            @Override // com.noah.adn.pangolin.d.InterfaceC0005d
            public void onSuccess(List<TTDrawFeedAd> list) {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(list);
                            this.a.onAdLoaded(arrayList);
                        }
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                onError(1001, "pangolin fill but empty");
            }
        }

        public void a(Context context, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar, boolean z, c<List<TTNativeAd>> cVar2) {
            AdSlot build;
            String F = aVar.F();
            TTAdNative createAdNative = TTAdSdk.getAdManager().createAdNative(context);
            PangolinHelper.e a2 = PangolinHelper.a(cVar, aVar);
            if (a2 == PangolinHelper.e.BannerAd) {
                createAdNative.loadNativeAd(PangolinHelper.a(cVar).setCodeId(F).setSupportDeepLink(true).setAdCount(aVar.E()).setNativeAdType(1).setIsAutoPlay(z).build(), new e(new a(cVar2)));
                return;
            }
            if (a2 == PangolinHelper.e.FeedAd) {
                if (aVar.b() == 16) {
                    build = PangolinHelper.a(cVar).setCodeId(F).setSupportDeepLink(true).setAdCount(aVar.E()).setIsAutoPlay(z).setUserData(d.a(cVar.getRequestInfo().userData)).build();
                    RunLog.d(d.a, "Pangolin native build ad request, pid = " + F, new Object[0]);
                } else {
                    build = PangolinHelper.a(cVar).setCodeId(F).setSupportDeepLink(true).setAdCount(aVar.E()).setIsAutoPlay(z).build();
                }
                createAdNative.loadFeedAd(build, new b(new b(cVar2)));
                return;
            }
            if (a2 == PangolinHelper.e.DrawAd) {
                createAdNative.loadDrawFeedAd(PangolinHelper.a(cVar).setCodeId(F).setSupportDeepLink(true).setAdCount(1).setIsAutoPlay(z).build(), new a(new c(cVar2)));
            }
        }
    }

    public static String a(Map<String, String> map) {
        JSONArray jSONArray = new JSONArray();
        if (map != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "media_uid");
                jSONObject.put("value", map.get("media_uid"));
                jSONArray.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", "reward_gold");
                jSONObject2.put("value", map.get("reward_gold"));
                jSONArray.put(jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        String jSONArray2 = jSONArray.toString();
        RunLog.d(a, "set user data : origin = " + map + ", sdk set = " + jSONArray2, new Object[0]);
        return jSONArray2;
    }
}
