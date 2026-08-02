package com.noah.adn.tanx;

import android.content.Context;
import android.view.View;
import com.alimm.tanx.core.ad.ad.splash.ITanxSplashAd;
import com.alimm.tanx.core.ad.ad.template.rendering.splash.ITanxSplashExpressAd;
import com.alimm.tanx.core.ad.ad.template.rendering.splash.ITanxSplashInteractionListener;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.noah.adn.tanx.nativesplash.b;
import com.noah.adn.tanx.nativesplash.e;
import com.noah.adn.tanx.nativesplash.g;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class TanxCustomSplashRender {
    private boolean mShakeClickAble;
    private String mShakeThresholdParams;
    private int mSplashShowType;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ITanxSplashInteractionListener {
        public final /* synthetic */ ITanxSplashExpressAd.OnSplashAdListener a;

        public b(ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener) {
            this.a = onSplashAdListener;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdShow(ITanxSplashAd iTanxSplashAd) {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onClickCommitSuccess(ITanxSplashAd iTanxSplashAd) {
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onExposureCommitSuccess(ITanxSplashAd iTanxSplashAd) {
            ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener = this.a;
            if (onSplashAdListener != null) {
                onSplashAdListener.onAdShow();
            }
        }

        public void onAdClose() {
        }

        public void onAdShake() {
        }

        public void onInteraction(ITanxSplashInteractionListener.ITanxAppInteraction iTanxAppInteraction) {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAdClicked(TanxAdView tanxAdView, ITanxSplashAd iTanxSplashAd) {
            ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener = this.a;
            if (onSplashAdListener != null) {
                onSplashAdListener.onAdClicked();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.noah.adn.tanx.nativesplash.a, android.view.View, com.alimm.tanx.core.ad.view.TanxAdView] */
    public View getAdView(Context context, ITanxSplashAd iTanxSplashAd, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.adn.adapter.a aVar, ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener) {
        ?? r1;
        com.noah.adn.tanx.nativesplash.b a2 = new b.a().a(this.mShakeThresholdParams).a(this.mShakeClickAble).b(this.mSplashShowType).a(TanxHelper.a(cVar)).a();
        if (iTanxSplashAd.getBidInfo() != null && iTanxSplashAd.getBidInfo().getCreativeType() == 4) {
            r1 = new g(context, cVar, a2);
        } else {
            r1 = new e(context, cVar, a2);
        }
        r1.setRenderCallback(new a(onSplashAdListener, iTanxSplashAd, r1));
        r1.a(iTanxSplashAd, aVar);
        iTanxSplashAd.bindSplashAdView((TanxAdView) r1, (View) null, (View) null, new b(onSplashAdListener));
        r1.m();
        return r1;
    }

    public void setShakeClickAble(boolean z) {
        this.mShakeClickAble = z;
    }

    public void setShakeThresholdParams(String str) {
        this.mShakeThresholdParams = str;
    }

    public void setSplashShowType(int i) {
        this.mSplashShowType = i;
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements com.noah.adn.tanx.nativesplash.c {
        public final /* synthetic */ ITanxSplashExpressAd.OnSplashAdListener a;
        public final /* synthetic */ ITanxSplashAd b;
        public final /* synthetic */ com.noah.adn.tanx.nativesplash.a c;

        public a(ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener, ITanxSplashAd iTanxSplashAd, com.noah.adn.tanx.nativesplash.a aVar) {
            this.a = onSplashAdListener;
            this.b = iTanxSplashAd;
            this.c = aVar;
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(View view, Object obj) {
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Object obj, int i, String str) {
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void b(Object obj, long j) {
            ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener = this.a;
            if (onSplashAdListener != null) {
                onSplashAdListener.onAdClosed();
            }
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Object obj, long j) {
            ITanxSplashExpressAd.OnSplashAdListener onSplashAdListener = this.a;
            if (onSplashAdListener != null) {
                onSplashAdListener.onAdFinish();
            }
        }

        @Override // com.noah.adn.tanx.nativesplash.c
        public void a(Context context, View view, Object obj, long j) {
            this.b.click(this.c, (String) null, (String) null);
        }
    }
}
