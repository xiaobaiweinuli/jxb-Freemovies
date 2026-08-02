package com.noah.adn.tanx.nativesplash;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alimm.tanx.core.ad.ITanxAd;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.noah.adn.base.utils.i;
import com.noah.adn.base.utils.j;
import com.noah.adn.extend.DefaultInteractiveImpl;
import com.noah.adn.extend.ExtendBaseCreateParams;
import com.noah.adn.extend.ShakeParams;
import com.noah.adn.huichuan.view.splash.l;
import com.noah.adn.tanx.TanxHelper;
import com.noah.baseutil.v;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.splash.SdkAdverConfigManager;
import com.noah.sdk.business.splash.constant.a;
import com.noah.sdk.business.splash.view.rotaion.a;
import com.noah.sdk.render.component.C;
import com.noah.sdk.render.data.NoahRenderBean;
import com.noah.sdk.render.template.o;
import com.noah.sdk.util.G;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public abstract class a<T> extends TanxAdView {
    public static final String c = "BaseNativeSplashAdView";
    public static final boolean d = true;
    public static final boolean e = true;
    public static final int f = -1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    public static final int k = 4;
    public static final int l = 5;
    public static final int m = 6;
    public static final int n = 7;
    public static final int o = -10007;
    public static final int p = 300;
    public static int q = 5;
    public static final int r = 14;
    public int A;
    public boolean B;
    public TextView C;
    public View D;
    public View E;
    public CountDownTimer F;
    public final int G;
    public final String H;
    public final boolean I;
    public com.noah.sdk.business.engine.c J;
    public TextView K;
    public View L;
    public T s;
    public com.noah.sdk.business.adn.adapter.a t;
    public com.noah.adn.tanx.nativesplash.c u;
    public long v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.tanx.nativesplash.a$a, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class ViewOnClickListenerC0013a implements View.OnClickListener {
        public ViewOnClickListenerC0013a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            aVar.e(aVar.s);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b extends CountDownTimer {
        public b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RunLog.d(a.c, "onFinish.", new Object[0]);
            a aVar = a.this;
            aVar.f(aVar.s);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            a.this.A = Math.round(((float) j) / 1000.0f);
            RunLog.d(a.c, "onTick: currentCount = " + a.this.A + ", millisUntilFinished = " + j, new Object[0]);
            a aVar = a.this;
            if (aVar.A < 1) {
                aVar.A = 1;
            }
            aVar.a(aVar.A);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ Object c;

        public c(Object obj) {
            this.c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.d(this.c);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class d implements View.OnClickListener {
        public final /* synthetic */ Object c;

        public d(Object obj) {
            this.c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.d(this.c);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements View.OnClickListener {
        public final /* synthetic */ boolean c;

        public e(boolean z) {
            this.c = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.c) {
                a aVar = a.this;
                aVar.d(aVar.s);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class g extends DefaultInteractiveImpl {
        public g() {
        }

        public void onShake(ShakeParams shakeParams) {
            a aVar = a.this;
            if (aVar.E != null) {
                aVar.d(aVar.s);
            }
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class h extends DefaultInteractiveImpl {
        public h() {
        }

        public void onShake(ShakeParams shakeParams) {
            a aVar = a.this;
            if (aVar.E != null) {
                aVar.d(aVar.s);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, com.noah.sdk.business.engine.c cVar, com.noah.adn.tanx.nativesplash.b bVar) {
        super(context);
        this.w = false;
        this.x = false;
        this.y = false;
        this.B = false;
        this.J = cVar;
        this.H = bVar.b();
        this.G = bVar.c();
        this.I = bVar.d();
        this.z = bVar.a();
        LayoutInflater.from(context).inflate(G.l("noah_native_splash_ad"), (ViewGroup) this);
        a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Context context) {
        View findViewById = findViewById(G.j("noah_native_splash_skip"));
        this.L = findViewById;
        if (j()) {
            findViewById.setVisibility(8);
        }
        findViewById.setOnClickListener(new ViewOnClickListenerC0013a());
        this.C = (TextView) findViewById(G.j("noah_native_splash_countdown"));
        l();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.topMargin += j.a(getContext(), 14.0f);
        findViewById.setLayoutParams(layoutParams);
    }

    public final void b(T t) {
        if (!h() && !j()) {
            if (g() && this.D != null) {
                a(false);
                this.D.setOnClickListener(new c(t));
                return;
            } else {
                if (i() && this.E != null && this.I) {
                    a(false);
                    this.E.setOnClickListener(new d(t));
                    return;
                }
                return;
            }
        }
        a(true);
    }

    public final boolean c(T t) {
        return false;
    }

    public final void d() {
        int i2 = this.z;
        this.A = i2;
        a(i2);
        this.F = new b(this.z * com.noah.adn.pangolin.h.b0, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        SdkAdverConfigManager.getInstance().getShakeViewSpace(getContext(), new int[4]);
        v.a("Noah-Core", "", "", c, new String[]{"ADM 出现摇一摇"});
        a.b b2 = TanxHelper.b(this.t);
        if (b2 != null) {
            a.e eVar = new a.e();
            eVar.a = b2;
            eVar.b = TanxHelper.a(this.t);
            eVar.c = this.I;
            ((ExtendBaseCreateParams) eVar).slotKey = this.J.getSlotKey();
            this.E = SdkAdverConfigManager.getInstance().getRotationView(getContext(), new g(), eVar, true ^ c(this.s));
        } else {
            this.E = SdkAdverConfigManager.getInstance().getShakeView(getContext(), this.J.getSlotKey(), new h(), this.H, !c(this.s));
        }
        if (c(this.s)) {
            layoutParams.height = j.a(getContext(), 238.0f);
        } else {
            layoutParams.height = j.a(getContext(), 214.0f);
        }
        addView(this.E, layoutParams);
    }

    public final void f(T t) {
        com.noah.adn.tanx.nativesplash.c cVar;
        RunLog.d(c, "onAdTimeOut: advInfo = " + t, new Object[0]);
        this.w = true;
        if (!f() || (cVar = this.u) == null) {
            return;
        }
        cVar.a((com.noah.adn.tanx.nativesplash.c) t, SystemClock.elapsedRealtime() - this.v);
    }

    public final boolean g() {
        return this.G == 2;
    }

    public final boolean h() {
        return this.G == 1;
    }

    public final boolean i() {
        return this.G == 4;
    }

    public boolean j() {
        return this.G == 3;
    }

    public void k() {
        p();
    }

    public final void l() {
        if (this.C.getPaint() != null) {
            this.C.setMinWidth((int) (this.C.getPaddingLeft() + this.C.getPaddingRight() + this.C.getPaint().measureText("跳过 5")));
        }
    }

    public void m() {
        RunLog.d(c, "start()", new Object[0]);
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n() {
        RunLog.d(c, "doShow: currentCount = " + this.A + ", isTimerStarted = " + this.B + ", countDownTimer = " + this.F, new Object[0]);
        if (!this.B && this.F != null && !j()) {
            this.F.start();
            this.B = true;
        }
        com.noah.adn.tanx.nativesplash.c cVar = this.u;
        if (cVar != null) {
            cVar.a((View) this, (a<T>) this.s);
        }
    }

    public void o() {
        RunLog.d(c, "stop: isStopped = " + this.x, new Object[0]);
        if (this.x) {
            return;
        }
        this.x = true;
        p();
        a();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o();
    }

    public void p() {
        CountDownTimer countDownTimer = this.F;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.F = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q() {
        if (this.G != 7) {
            return;
        }
        o T1 = this.t.m().T1();
        if (T1 == null) {
            v.b("Noah-Temp", this.J.D(), new String[]{this.J.getSlotKey(), c, "bind template intercept view failed. check ssp template config"});
            return;
        }
        int l2 = T1.l();
        View view = this.L;
        if (view != null && view.getVisibility() == 0 && (this.L.getLayoutParams() instanceof FrameLayout.LayoutParams)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            if (l2 == 3) {
                layoutParams.gravity = 85;
                layoutParams.bottomMargin = j.a(getContext(), this.t.m().J3() ? 28.0f : 14.0f);
                this.L.requestLayout();
            } else if (l2 == 4) {
                layoutParams.gravity = 83;
                layoutParams.leftMargin = j.a(getContext(), 14.0f);
                layoutParams.bottomMargin = j.a(getContext(), this.t.m().J3() ? 28.0f : 14.0f);
                this.L.requestLayout();
            }
        }
        if (l2 == 1 || l2 == 3) {
            ViewGroup.LayoutParams layoutParams2 = this.K.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.gravity = 83;
                layoutParams3.leftMargin = j.a(getContext(), 14.0f);
                layoutParams3.bottomMargin = j.a(getContext(), this.t.m().J3() ? 28.0f : 14.0f);
                this.K.requestLayout();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        if (this.K == null) {
            return;
        }
        int a = a(getContext(), 10.0f);
        this.K.setBackground(G.h("noah_shape_bg_logo_view"));
        Drawable m2 = this.t.m().m();
        if (m2 != null) {
            m2.setBounds(0, 0, a, a);
            this.K.setCompoundDrawables(m2, null, null, null);
            this.K.setCompoundDrawablePadding(i.a(getContext(), 2.0f));
        }
        this.K.setText("广告");
    }

    public void setRenderCallback(com.noah.adn.tanx.nativesplash.c cVar) {
        this.u = cVar;
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f extends C {
        public final /* synthetic */ Object a;

        public f(Object obj) {
            this.a = obj;
        }

        public void a(View view, NoahRenderBean.ComponentsDTO componentsDTO) {
        }

        public void a(NoahRenderBean.ComponentsDTO componentsDTO) {
        }

        public void c(NoahRenderBean.ComponentsDTO componentsDTO) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(String str, Object obj) {
            if ("action_ad_gesture_click".equals(str) || "action_ad_gesture_swipe".equals(str) || "action_ad_trigger_shake".equals(str)) {
                v.d("Noah-Temp", a.c, new String[]{"template render tiger action = " + str + ", set click view tag = " + l.b(obj)});
                a.this.d(this.a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.D = SdkAdverConfigManager.getInstance().getBannerContainerStrategy(getContext(), false, (Object) null, "点击跳转至第三方应用或详情页");
        layoutParams.bottomMargin = a(getContext(), 35.0f);
        addView(this.D, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(T t) {
        RunLog.d(c, "onAdClicked: clickedOnce = " + this.y + ", advInfo = " + t, new Object[0]);
        if (this.y) {
            return;
        }
        this.y = true;
        k();
        com.noah.adn.tanx.nativesplash.c cVar = this.u;
        if (cVar != null) {
            cVar.a(getContext(), this, t, SystemClock.elapsedRealtime() - this.v);
        }
    }

    public boolean f() {
        return this.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(FrameLayout frameLayout) {
        TextView textView = new TextView(getContext());
        this.K = textView;
        textView.setTextSize(0, a(getContext(), 12.0f));
        this.K.setTextColor(Color.parseColor("#99ffffff"));
        this.K.setTextSize(1, 9.0f);
        int a = i.a(getContext(), 3.0f);
        int a2 = i.a(getContext(), 1.0f);
        this.K.setPadding(a, a2, a, a2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        int a3 = a(getContext(), 14.0f);
        layoutParams.bottomMargin = a3;
        layoutParams.rightMargin = a3;
        layoutParams.leftMargin = a(getContext(), 4.0f);
        frameLayout.addView(this.K, layoutParams);
    }

    public void b() {
        RunLog.d(c, "doStart()", new Object[0]);
    }

    public void a(T t, com.noah.sdk.business.adn.adapter.a aVar) {
        this.t = aVar;
        this.s = t;
        d();
        int i2 = this.G;
        if (i2 == 7) {
            long uptimeMillis = SystemClock.uptimeMillis();
            a((a<T>) t);
            v.d("Noah-Temp", c, new String[]{"bind template intercept view, time cost = " + (SystemClock.uptimeMillis() - uptimeMillis)});
        } else {
            if (i2 == 2) {
                c();
            } else if (i2 == 4) {
                e();
            }
            b(t);
        }
    }

    public final void e(T t) {
        RunLog.d(c, "onAdClosed: advInfo = " + t, new Object[0]);
        k();
        com.noah.adn.tanx.nativesplash.c cVar = this.u;
        if (cVar != null) {
            cVar.b(t, SystemClock.elapsedRealtime() - this.v);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z) {
        setOnClickListener(new e(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(T t) {
        o T1 = this.t.m().T1();
        if (T1 == null) {
            v.b("Noah-Temp", this.J.D(), new String[]{this.J.getSlotKey(), c, "bind template intercept view failed. check ssp template config"});
            return;
        }
        v.d("Noah-Temp", c, new String[]{"template render begin click banner. update close_style = " + T1.l()});
        com.noah.sdk.render.data.a aVar = new com.noah.sdk.render.data.a();
        aVar.l = this.t.m().J3();
        aVar.d = this.t.m().i3();
        aVar.m = this.t.m().u0();
        if (t instanceof ITanxAd) {
            aVar.e = ((ITanxAd) t).getBidInfo().getCreativeItem().getAdvLogo();
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(G.j("noah_native_splash_intercept"));
        frameLayout.setVisibility(0);
        T1.a(frameLayout, aVar, new f(t));
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void a() {
        RunLog.d(c, "dispose: type = , this = " + this, new Object[0]);
    }

    public final void a(int i2) {
        TextView textView = this.C;
        if (textView == null || i2 <= 0) {
            return;
        }
        textView.setText("跳过 " + i2);
    }
}
