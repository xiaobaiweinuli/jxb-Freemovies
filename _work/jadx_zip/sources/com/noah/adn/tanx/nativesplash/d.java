package com.noah.adn.tanx.nativesplash;

import android.view.View;
import android.view.ViewGroup;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.noah.adn.tanx.TanxHelper;
import com.noah.adn.tanx.nativesplash.b;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class d {
    public String a;
    public boolean b;
    public int c;
    public ITanxFeedAd d;
    public int e;
    public TanxAdView f;

    public d(ITanxFeedAd iTanxFeedAd, int i) {
        this.d = iTanxFeedAd;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.noah.adn.tanx.nativesplash.a, android.view.View] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public void a(ViewGroup viewGroup, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.adn.adapter.a aVar, c cVar2) {
        ?? r1;
        b a = new b.a().a(this.a).a(this.b).b(this.c).a(TanxHelper.a(cVar)).a();
        int i = this.e;
        if (i == 1) {
            r1 = new e(viewGroup.getContext(), cVar, a);
        } else if (i == 5) {
            r1 = new g(viewGroup.getContext(), cVar, a);
        } else {
            cVar2.a(this.d, 0, "ERROR_RS_NOT_SUPPORTED");
            return;
        }
        viewGroup.addView((View) r1, new ViewGroup.LayoutParams(-1, -1));
        r1.setRenderCallback(cVar2);
        r1.a(this.d, aVar);
        r1.m();
    }

    public TanxAdView b() {
        return this.f;
    }

    public boolean c() {
        return this.d == null;
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void a(int i) {
        this.c = i;
    }

    public ITanxFeedAd a() {
        return this.d;
    }

    public void a(TanxAdView tanxAdView) {
        this.f = tanxAdView;
    }
}
