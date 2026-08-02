package com.noah.adn.pangolin;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.noah.logger.util.RunLog;
import com.noah.sdk.render.template.o;
import com.noah.sdk.service.v;
import java.util.Map;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class h extends com.noah.sdk.business.adn.adapter.f {
    public static final String a0 = "PangolinNativeRewardAdapter";
    public static final int b0 = 1000;
    public final o K;
    public final int L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final int P;
    public String Q;
    public b R;
    public TTNativeAd S;
    public long T;
    public long U;
    public boolean V;
    public boolean W;
    public int X;
    public Handler Y;
    public final Runnable Z;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if (hVar.V || !hVar.O) {
                return;
            }
            long r0 = hVar.r0();
            h hVar2 = h.this;
            if (hVar2.V || hVar2.Y == null) {
                return;
            }
            hVar2.T = SystemClock.elapsedRealtime();
            h.this.Y.postDelayed(this, 1000L);
            h.this.b("countdown tick = " + r0);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface b {
        void a(h hVar);
    }

    public h(com.noah.sdk.business.ad.g gVar, TTNativeAd tTNativeAd, com.noah.sdk.business.adn.i iVar, com.noah.sdk.business.engine.c cVar, b bVar) {
        super(gVar, iVar, cVar);
        this.Q = "";
        this.V = false;
        this.W = false;
        this.X = -1;
        this.Z = new a();
        v.b(((com.noah.sdk.business.adn.adapter.a) this).j, gVar);
        this.S = tTNativeAd;
        this.R = bVar;
        o T1 = gVar.T1();
        this.K = T1;
        boolean z = cVar.getRequestInfo().adSlotType == 3;
        int O1 = gVar.O1();
        if (T1 != null && T1.n() > 0) {
            O1 = T1.n();
            gVar.b(1204, Integer.valueOf(O1));
        }
        this.P = O1;
        gVar.b(1185, Integer.valueOf(O1));
        Map mediaExtraInfo = tTNativeAd.getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            Object obj = mediaExtraInfo.get("task_action_name");
            if (obj instanceof String) {
                this.Q = (String) obj;
            }
        }
        boolean z2 = z && O1 != 0;
        this.O = z2;
        boolean s0 = s0();
        this.M = s0;
        int a2 = com.noah.sdk.util.a.a(gVar, s0);
        this.L = a2;
        gVar.b(1230, Integer.valueOf(a2));
        a(a2, false);
        b(String.format("taskAction = %s, taskName = %s, active = %s", Integer.valueOf(O1), this.Q, Boolean.valueOf(z2)));
    }

    public void a(com.noah.sdk.constant.a aVar) {
        super/*com.noah.sdk.business.adn.adapter.a*/.a(aVar);
        if (this.O) {
            this.W = true;
            if (com.noah.sdk.util.a.f(this.P)) {
                this.T = SystemClock.elapsedRealtime();
                return;
            }
            if (this.M) {
                this.T = SystemClock.elapsedRealtime();
                boolean w0 = w0();
                this.N = w0;
                if (w0) {
                    b("download task start countdown fallback");
                    u0();
                }
            }
        }
    }

    public void b(boolean z) {
        super.b(z);
        if (z && this.O) {
            this.X = r0();
        }
    }

    public ViewGroup c0() {
        return ((com.noah.sdk.business.adn.adapter.f) this).G.getAdContainer(this, false);
    }

    public int g0() {
        if (!this.O || this.N) {
            return -1;
        }
        return this.X;
    }

    public final int r0() {
        int i;
        int i2 = -1;
        if (!this.V && this.T > 0) {
            if (!com.noah.sdk.util.a.f(this.P) && !this.M) {
                return -1;
            }
            long elapsedRealtime = this.U + (SystemClock.elapsedRealtime() - this.T);
            this.U = elapsedRealtime;
            this.T = 0L;
            long j = this.L * 1000;
            b(String.format("View Accumulated Time Ms = %s minDuration = %s", Long.valueOf(elapsedRealtime), Long.valueOf(j)));
            if (j <= 0) {
                return this.L;
            }
            if (this.U >= j) {
                t0();
                i = this.L;
            } else {
                i2 = (int) Math.ceil((((float) (j - r4)) * 1.0f) / 1000.0f);
                i = i2;
            }
            b(String.format("viewShowTime = %s, calculate = %s", Integer.valueOf(i), Long.valueOf(j - this.U)));
            a(i, this.V);
            return i2;
        }
        b(String.format("mActive = %s, mIsRewarded = %s, mViewStartTimestampMs = %s, mTaskAction = %s", Boolean.valueOf(this.O), Boolean.valueOf(this.V), Long.valueOf(this.T), Integer.valueOf(this.P)));
        return -1;
    }

    public final boolean s0() {
        int i;
        o oVar = this.K;
        return oVar != null && oVar.o() == 1 && ((i = this.P) == 1 || i == 2);
    }

    public final void t0() {
        if (this.V) {
            b("notifyReward: already rewarded, ignore");
            return;
        }
        this.V = true;
        b("notifyReward");
        b bVar = this.R;
        if (bVar != null) {
            bVar.a(this);
        }
        v0();
    }

    public final void u0() {
        v0();
        Handler handler = new Handler(Looper.getMainLooper());
        this.Y = handler;
        handler.postDelayed(this.Z, 1000L);
        b("countdown fallback started, interval = 1000ms");
    }

    public final void v0() {
        Handler handler = this.Y;
        if (handler != null) {
            handler.removeCallbacks(this.Z);
            this.Y = null;
        }
    }

    public final boolean w0() {
        o oVar = this.K;
        return oVar != null && oVar.q() == 1;
    }

    public void b() {
        super.b();
        v0();
        this.S = null;
        this.R = null;
        m().b(1205, (Object) null);
        this.W = false;
    }

    public final void b(String str) {
        RunLog.d(a0, str, new Object[0]);
    }

    public void a(boolean z, boolean z2, Object obj) {
        if (!this.O || this.V) {
            return;
        }
        if (!this.W) {
            b("onDownloadStatusChanged: user not clicked this adapter, ignore");
            return;
        }
        b(String.format("onDownloadStatusChanged: downloadFinished = %s, installed = %s", Boolean.valueOf(z), Boolean.valueOf(z2)));
        switch (this.P) {
            case 1:
                if (z) {
                    b("download finish");
                    return;
                }
                return;
            case 2:
                if (z2) {
                    b("installed finish");
                    t0();
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
            case com.noah.adn.tanx.nativesplash.a.m /* 6 */:
            case com.noah.adn.tanx.nativesplash.a.n /* 7 */:
            case com.noah.adn.vivo.b.c /* 8 */:
            case com.noah.adn.vivo.b.d /* 9 */:
            case 10:
                this.T = SystemClock.elapsedRealtime();
                return;
            default:
                return;
        }
    }

    public final void a(int i, boolean z) {
        com.noah.sdk.business.ad.g m = m();
        if (m == null || !(m.a(1205, (Object) null) instanceof com.noah.sdk.render.utils.a)) {
            return;
        }
        ((com.noah.sdk.render.utils.a) m.a(1205, (Object) null)).a(i, z);
    }
}
