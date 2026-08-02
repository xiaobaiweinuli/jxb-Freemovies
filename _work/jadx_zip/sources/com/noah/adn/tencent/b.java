package com.noah.adn.tencent;

import android.content.Context;
import com.noah.baseutil.v;
import com.noah.logger.NHLogger;
import com.noah.sdk.util.w;
import com.qq.e.ads.cfg.VideoOption;
import com.qq.e.ads.nativ.ADSize;
import com.qq.e.ads.nativ.NativeADUnifiedListener;
import com.qq.e.ads.nativ.NativeExpressAD;
import com.qq.e.ads.nativ.NativeExpressADView;
import com.qq.e.ads.nativ.NativeUnifiedAD;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.comm.constants.LoadAdParams;
import com.qq.e.comm.util.AdError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b {
    public static final String a = "TencentBusinessLoader";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface a<T> {
        void onAdLoaded(T t);

        void onError(int i, String str);
    }

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.tencent.b$b, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class C0014b {
        public volatile List<NativeUnifiedADData> a;

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.tencent.b$b$a */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements NativeExpressAD.NativeExpressADListener {
            public int a;
            public final /* synthetic */ a b;

            public a(a aVar) {
                this.b = aVar;
            }

            public void onADClicked(NativeExpressADView nativeExpressADView) {
                h a = C0014b.this.a(nativeExpressADView);
                if (a != null) {
                    a.b();
                }
            }

            public void onADClosed(NativeExpressADView nativeExpressADView) {
            }

            public void onADExposure(NativeExpressADView nativeExpressADView) {
                h a = C0014b.this.a(nativeExpressADView);
                if (a != null) {
                    a.c();
                }
            }

            public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
            }

            public void onADLoaded(List<NativeExpressADView> list) {
                if (list != null) {
                    this.a = list.size();
                    Iterator<NativeExpressADView> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().render();
                    }
                }
            }

            public void onNoAD(AdError adError) {
                int errorCode;
                String errorMsg;
                if (adError == null) {
                    errorCode = -1;
                    errorMsg = "";
                } else {
                    try {
                        errorCode = adError.getErrorCode();
                        errorMsg = adError.getErrorMsg();
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                this.b.onError(errorCode, errorMsg);
            }

            public void onRenderFail(NativeExpressADView nativeExpressADView) {
                onNoAD(new AdError(-1, "render fail from sdk"));
            }

            public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
                if (C0014b.this.a == null) {
                    C0014b.this.a = new ArrayList();
                }
                if (C0014b.this.a.size() >= this.a) {
                    return;
                }
                C0014b.this.a.add(new h(nativeExpressADView));
                if (C0014b.this.a.size() == this.a) {
                    this.b.onAdLoaded(C0014b.this.a);
                }
            }
        }

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.tencent.b$b$b, reason: collision with other inner class name */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class C0015b implements NativeADUnifiedListener {
            public final /* synthetic */ a a;

            public C0015b(a aVar) {
                this.a = aVar;
            }

            public void onADLoaded(List<NativeUnifiedADData> list) {
                if (list != null) {
                    try {
                        if (!list.isEmpty()) {
                            this.a.onAdLoaded(list);
                        }
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                this.a.onError(-1, "tencent native ad no fill");
            }

            public void onNoAD(AdError adError) {
                int errorCode;
                String errorMsg;
                if (adError == null) {
                    errorCode = -1;
                    errorMsg = "";
                } else {
                    try {
                        errorCode = adError.getErrorCode();
                        errorMsg = adError.getErrorMsg();
                    } catch (Throwable th) {
                        NHLogger.sendException(th);
                        return;
                    }
                }
                this.a.onError(errorCode, errorMsg);
            }
        }

        public void a(Context context, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar, VideoOption videoOption, a<List<NativeUnifiedADData>> aVar2) {
            LoadAdParams loadAdParams;
            int b;
            if (aVar.e() == 13) {
                NativeExpressAD nativeExpressAD = new NativeExpressAD(context, new ADSize(-1, -2), aVar.F(), new a(aVar2));
                nativeExpressAD.setVideoOption(videoOption);
                nativeExpressAD.loadAD(aVar.E());
                return;
            }
            if (!w.a(cVar, aVar.j()) || (b = w.b(cVar)) <= 0) {
                loadAdParams = null;
            } else {
                if (w.c(cVar)) {
                    b++;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("slot", String.valueOf(b));
                loadAdParams = new LoadAdParams();
                loadAdParams.setDevExtra(hashMap);
                v.b("Noah-Core", new String[]{"tencent native fetch ad add global setting ext param : slot = " + b});
            }
            new NativeUnifiedAD(context, aVar.F(), new C0015b(aVar2)).loadData(aVar.E(), loadAdParams);
        }

        public final h a(NativeExpressADView nativeExpressADView) {
            for (NativeUnifiedADData nativeUnifiedADData : this.a) {
                if (nativeUnifiedADData instanceof h) {
                    h hVar = (h) nativeUnifiedADData;
                    if (hVar.a() == nativeExpressADView) {
                        return hVar;
                    }
                }
            }
            return null;
        }
    }
}
