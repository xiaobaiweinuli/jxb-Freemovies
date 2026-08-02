package com.noah.adn.tencent;

import android.os.SystemClock;
import com.noah.common.ThreadManager;
import com.noah.logger.util.RunLog;
import com.noah.sdk.render.template.o;
import com.qq.e.ads.nativ.NativeUnifiedADData;
import com.qq.e.comm.listeners.ADRewardListener;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class i {
    public static final String t = "TencentNativeRewardAdapter";
    public static int u = -1;
    public final o a;
    public ADRewardListener b;
    public final boolean c;
    public boolean d;
    public int e;
    public String f;
    public NativeUnifiedADData g;
    public long h;
    public long i;
    public com.noah.sdk.business.ad.g m;
    public f n;
    public long o;
    public Runnable s;
    public boolean j = false;
    public boolean k = false;
    public int l = -1;
    public String p = "";
    public boolean q = false;
    public boolean r = false;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            if (iVar.j) {
                return;
            }
            iVar.a("download timeout, not rewarded");
            i.this.b(false);
        }
    }

    public i(f fVar, NativeUnifiedADData nativeUnifiedADData, ADRewardListener aDRewardListener) {
        this.d = false;
        this.e = 0;
        this.f = "";
        this.n = fVar;
        this.b = aDRewardListener;
        this.g = nativeUnifiedADData;
        com.noah.sdk.business.ad.g m = fVar.m();
        this.m = m;
        o T1 = m.T1();
        this.a = T1;
        this.e = this.m.O1();
        if (T1 != null && T1.n() > 0) {
            int n = T1.n();
            this.m.b(1204, Integer.valueOf(n));
            this.e = n;
        }
        this.m.b(1185, Integer.valueOf(this.e));
        Map extraInfo = nativeUnifiedADData.getExtraInfo();
        if (extraInfo != null) {
            Object obj = extraInfo.get("task_action_name");
            if (obj instanceof String) {
                this.f = (String) obj;
            }
        }
        this.d = this.e != 0;
        boolean d = d();
        this.c = d;
        int a2 = com.noah.sdk.util.a.a(this.m, d);
        u = a2;
        this.m.b(1230, Integer.valueOf(a2));
        a(u, false);
        a(String.format("taskAction = %s, taskName = %s, active = %s", Integer.valueOf(this.e), this.f, Boolean.valueOf(this.d)));
    }

    public final void a(f fVar, String str) {
        this.p = str;
        if (this.b != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("adapter", fVar);
            this.b.onReward(hashMap);
            a(0, true);
        }
        b(true);
    }

    public final int b() {
        int i = -1;
        if (a() && !this.j && this.h > 0) {
            if (com.noah.sdk.util.a.f(this.e) || this.c) {
                long elapsedRealtime = this.i + (SystemClock.elapsedRealtime() - this.h);
                this.i = elapsedRealtime;
                this.h = 0L;
                long j = u * com.noah.adn.pangolin.h.b0;
                a(String.format("View Accumulated Time Ms = %s minDuration = %s", Long.valueOf(elapsedRealtime), Long.valueOf(j)));
                if (j > 0) {
                    int i2 = u;
                    if (this.i >= j) {
                        a(this.n, "time_threshold");
                        this.j = true;
                    } else {
                        i = (int) Math.ceil((((float) (j - r4)) * 1.0f) / 1000.0f);
                        b(false);
                        i2 = i;
                    }
                    a(String.format("viewShowTime = %s, calculate = %s", Integer.valueOf(i2), Long.valueOf(j - this.i)));
                    a(i2, this.j);
                    return i;
                }
            }
        } else {
            a(String.format("mActive = %s, mIsRewarded = %s, mViewStartTimestampMs = %s, mTaskAction = %s", Boolean.valueOf(this.d), Boolean.valueOf(this.j), Long.valueOf(this.h), Integer.valueOf(this.e)));
        }
        return -1;
    }

    public void c() {
        i();
        if (!this.j && this.d && !this.r) {
            b(false);
        }
        this.g = null;
        this.b = null;
        this.m.b(1205, (Object) null);
        this.k = false;
    }

    public final boolean d() {
        o oVar;
        int i;
        return this.m != null && (oVar = this.a) != null && oVar.o() == 1 && ((i = this.e) == 1 || i == 2);
    }

    public int e() {
        return this.l;
    }

    public final String f() {
        boolean f = com.noah.sdk.util.a.f(this.e);
        if (this.c) {
            return "3";
        }
        if (f) {
            return "2";
        }
        return "1";
    }

    public void g() {
        this.k = true;
        this.o = SystemClock.elapsedRealtime();
        if (com.noah.sdk.util.a.f(this.e)) {
            h();
            return;
        }
        if (this.c) {
            this.h = SystemClock.elapsedRealtime();
            a("start record time");
        }
        j();
    }

    public void h() {
        if (this.j || !a()) {
            return;
        }
        if (!this.k) {
            a("onADStatusChanged: user not clicked this adapter, ignore");
            return;
        }
        NativeUnifiedADData nativeUnifiedADData = this.g;
        String str = (nativeUnifiedADData == null || nativeUnifiedADData.getExtraInfo() == null || !(this.g.getExtraInfo().get("navigation_action") instanceof String)) ? "NAVIGATE" : (String) this.g.getExtraInfo().get("navigation_action");
        a(String.format("NAVIGATION_ACTION = %s", str));
        switch (this.e) {
            case 1:
                if (8 == this.g.getAppStatus()) {
                    a(this.n, "download_complete");
                    this.j = true;
                    return;
                } else {
                    if ("NAVIGATE".equals(str)) {
                        a(this.n, "navigate_jump");
                        this.j = true;
                        return;
                    }
                    return;
                }
            case 2:
                if (1 == this.g.getAppStatus()) {
                    a(this.n, "install_complete");
                    this.j = true;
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
                this.h = SystemClock.elapsedRealtime();
                return;
            default:
                return;
        }
    }

    public final void i() {
        Runnable runnable = this.s;
        if (runnable != null) {
            ThreadManager.removeRunnable(runnable);
            this.s = null;
        }
    }

    public final void j() {
        if (u <= 0) {
            return;
        }
        i();
        a aVar = new a();
        this.s = aVar;
        long j = u * 1000;
        ThreadManager.postDelayed(2, aVar, j);
        a("scheduleDownloadTimeout: " + j + "ms");
    }

    public void a(boolean z) {
        if (z) {
            this.l = b();
        }
    }

    public boolean a() {
        return this.d;
    }

    public final void a(String str) {
        RunLog.d(t, str, new Object[0]);
    }

    public final void a(int i, boolean z) {
        com.noah.sdk.business.ad.g gVar = this.m;
        if (gVar == null || !(gVar.a(1205, (Object) null) instanceof com.noah.sdk.render.utils.a)) {
            return;
        }
        ((com.noah.sdk.render.utils.a) this.m.a(1205, (Object) null)).a(i, z);
    }

    public final void b(boolean z) {
        if (z) {
            if (this.q) {
                return;
            }
            this.q = true;
            i();
        } else {
            this.r = true;
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("task_action", String.valueOf(this.e));
            hashMap.put("task_action_name", this.f);
            NativeUnifiedADData nativeUnifiedADData = this.g;
            String str = "";
            hashMap.put("ad_title", nativeUnifiedADData != null ? nativeUnifiedADData.getTitle() : "");
            hashMap.put("rewarded", z ? "1" : "0");
            hashMap.put("reward_path", z ? this.p : "");
            if (!z) {
                str = f();
            }
            hashMap.put("not_reward_reason", str);
            hashMap.put("elapsed_time_ms", String.valueOf(this.o > 0 ? SystemClock.elapsedRealtime() - this.o : 0L));
            com.noah.sdk.stats.wa.g.d(this.n, hashMap);
            RunLog.e(t, "reportRewardResult" + hashMap.toString(), new Object[0]);
        } catch (Exception e) {
            RunLog.e(t, "reportRewardResult error", e, new Object[0]);
        }
    }
}
