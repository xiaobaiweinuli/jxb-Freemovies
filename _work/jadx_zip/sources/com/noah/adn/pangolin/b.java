package com.noah.adn.pangolin;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import com.noah.adn.pangolin.e;
import com.noah.logger.util.RunLog;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b extends View {
    public static final String k = "CircularCountdownView";
    public Paint c;
    public RectF d;
    public float e;
    public float f;
    public C0004b g;
    public float h;
    public float i;
    public float j;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements c {
        public final /* synthetic */ int a;
        public final /* synthetic */ e.c b;

        public a(int i, e.c cVar) {
            this.a = i;
            this.b = cVar;
        }

        @Override // com.noah.adn.pangolin.c
        public void a(long j) {
            b bVar = b.this;
            bVar.f = ((float) j) / 1000.0f;
            bVar.invalidate();
            b bVar2 = b.this;
            float f = bVar2.j + 300.0f;
            bVar2.j = f;
            if (f >= ((float) (this.a * 1000))) {
                bVar2.j = 0.0f;
                this.b.a();
            }
        }

        @Override // com.noah.adn.pangolin.c
        public void onFinish() {
            b bVar = b.this;
            bVar.f = 0.0f;
            bVar.invalidate();
            this.b.onFinish();
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.pangolin.b$b, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class C0004b {
        public final long a;
        public final long b;
        public long c;
        public long d;
        public boolean e;
        public boolean f;
        public final c g;
        public final Handler h = new Handler();
        public final Runnable i = new a();

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.pangolin.b$b$a */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0004b c0004b = C0004b.this;
                if (!c0004b.e && !c0004b.f) {
                    RunLog.w(b.k, "PausableCountDownTimer is not running or paused! isRunning = " + C0004b.this.e + ", isPaused = " + C0004b.this.f, new Object[0]);
                    return;
                }
                long elapsedRealtime = c0004b.c - SystemClock.elapsedRealtime();
                if (elapsedRealtime <= 0) {
                    RunLog.d(b.k, "PausableCountDownTimer onFinish!, millisLeft = " + elapsedRealtime, new Object[0]);
                    C0004b c0004b2 = C0004b.this;
                    c0004b2.e = false;
                    c0004b2.g.onFinish();
                    return;
                }
                C0004b.this.g.a(elapsedRealtime);
                C0004b c0004b3 = C0004b.this;
                if (c0004b3.e) {
                    C0004b.this.h.postDelayed(this, Math.min(c0004b3.b, elapsedRealtime));
                }
            }
        }

        public C0004b(long j, long j2, c cVar) {
            this.a = j;
            this.b = j2;
            this.g = cVar;
        }

        public boolean a() {
            return this.f;
        }

        public boolean b() {
            return this.e;
        }

        public void c() {
            if (this.e && !this.f) {
                this.f = true;
                this.e = false;
                this.d = this.c - SystemClock.elapsedRealtime();
                this.h.removeCallbacksAndMessages(null);
                RunLog.d(b.k, "PausableCountDownTimer pause!", new Object[0]);
                return;
            }
            RunLog.w(b.k, "PausableCountDownTimer is not running or paused! isRunning = " + this.e + ", isPaused = " + this.f, new Object[0]);
        }

        public void d() {
            if (!this.f) {
                RunLog.w(b.k, "PausableCountDownTimer is not paused! isRunning = " + this.e + ", isPaused = " + this.f, new Object[0]);
                return;
            }
            this.f = false;
            this.e = true;
            this.c = SystemClock.elapsedRealtime() + this.d;
            this.h.removeCallbacksAndMessages(null);
            this.h.post(this.i);
            RunLog.d(b.k, "PausableCountDownTimer resume!", new Object[0]);
        }

        public void e() {
            if (!this.e && !this.f) {
                this.e = true;
                this.c = SystemClock.elapsedRealtime() + this.a;
                this.h.removeCallbacksAndMessages(null);
                this.h.post(this.i);
                RunLog.d(b.k, "PausableCountDownTimer start!", new Object[0]);
                return;
            }
            RunLog.w(b.k, "PausableCountDownTimer is already running or paused! isRunning = " + this.e + ", isPaused = " + this.f, new Object[0]);
        }

        public void f() {
            RunLog.w(b.k, "PausableCountDownTimer stop!", new Object[0]);
            this.e = false;
            this.f = false;
            this.h.removeCallbacks(this.i);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = 0.0f;
        a();
    }

    public final void a() {
        this.h = com.noah.sdk.util.h.a(getContext(), 2.5f);
        this.i = com.noah.sdk.util.h.a(getContext(), 1.0f);
        Paint paint = new Paint();
        this.c = paint;
        paint.setColor(Color.parseColor("#FFD770"));
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setStrokeWidth(this.h);
        this.c.setStrokeCap(Paint.Cap.ROUND);
    }

    public boolean b() {
        C0004b c0004b = this.g;
        return c0004b != null && c0004b.a();
    }

    public boolean c() {
        C0004b c0004b = this.g;
        return c0004b != null && c0004b.b();
    }

    public void d() {
        C0004b c0004b = this.g;
        if (c0004b != null) {
            c0004b.c();
        }
    }

    public void e() {
        this.j = 0.0f;
    }

    public void f() {
        C0004b c0004b = this.g;
        if (c0004b != null) {
            c0004b.d();
        }
    }

    public void g() {
        C0004b c0004b = this.g;
        if (c0004b != null) {
            c0004b.f();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.e;
        if (f > 0.0f) {
            canvas.drawArc(this.d, -90.0f, ((((f - this.f) * 100.0f) / f) / 100.0f) * 360.0f, false, this.c);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float min = ((Math.min(i, i2) / 2.0f) - (this.h / 2.0f)) - this.i;
        float f = i / 2.0f;
        float f2 = i2 / 2.0f;
        this.d = new RectF(f - min, f2 - min, f + min, f2 + min);
    }

    public void a(int i, int i2, e.c cVar) {
        float f = i;
        this.f = f;
        this.e = f;
        C0004b c0004b = new C0004b(f * 1000.0f, 300L, new a(i2, cVar));
        this.g = c0004b;
        c0004b.e();
    }
}
