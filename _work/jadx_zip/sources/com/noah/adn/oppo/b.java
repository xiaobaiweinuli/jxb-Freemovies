package com.noah.adn.oppo;

import android.view.ViewGroup;
import com.noah.sdk.business.ad.g;
import com.noah.sdk.business.adn.adapter.f;
import com.noah.sdk.business.adn.i;
import com.noah.sdk.business.engine.c;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b extends f {
    public static final String K = "OPPONativeAdapter";

    public b(g gVar, i iVar, c cVar) {
        super(gVar, iVar, cVar);
    }

    public ViewGroup c0() {
        return ((f) this).G.getAdContainer(this, false);
    }
}
