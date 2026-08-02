package com.noah.adn.tanx;

import android.util.Log;
import com.noah.adn.pangolin.h;
import com.noah.common.ThreadManager;
import com.noah.sdk.service.u;
import com.noah.sdk.stats.wa.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class a {
    public static final String g = "AppendRewardArrivedTask";
    public volatile int a;
    public Runnable b;
    public Integer c = 0;
    public long d;
    public boolean e;
    public boolean f;

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.tanx.a$a, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class RunnableC0008a implements Runnable {
        public final /* synthetic */ b a;

        public RunnableC0008a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = System.currentTimeMillis() - a.this.d;
            Log.i(a.g, "最后发奖回调 rewardType:" + a.this.c + " time:" + currentTimeMillis);
            g.a(currentTimeMillis);
            b bVar = this.a;
            Integer num = a.this.c;
            bVar.a(num != null ? num.intValue() : -1);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface b {
        void a(int i);
    }

    /* compiled from: ProGuard */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public @interface c {
        public static final int g = -1;
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;
    }

    public void a(int i, b bVar) {
        if (bVar == null) {
            return;
        }
        if (u.o().e().getGlobalSdkConfigInt("noah_tanx_pending_query", 1) == 0) {
            bVar.a(i);
            return;
        }
        if (this.b == null) {
            this.d = System.currentTimeMillis();
            this.b = new RunnableC0008a(bVar);
        }
        this.a++;
        if (this.a == 1) {
            Log.i(g, "第一次发奖回调");
            a(i);
            ThreadManager.postDelayed(2, this.b, u.o().e().getGlobalSdkConfigInt("noah_tanx_query_timeout", h.b0));
            return;
        }
        if (this.a == 2) {
            Log.i(g, "第二次发奖回调");
            a(i);
            ThreadManager.removeRunnable(this.b);
            this.b.run();
            this.b = null;
        }
    }

    public final void a(int i) {
        if (i >= 0) {
            if (i == 0) {
                this.c = 0;
                this.e = true;
            } else {
                this.c = 1;
                this.f = true;
            }
            if (this.e && this.f) {
                this.c = 2;
            }
        }
    }
}
