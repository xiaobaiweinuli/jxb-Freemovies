package com.noah.adn.pangolin;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.noah.sdk.service.u;
import com.noah.sdk.util.G;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class e extends FrameLayout {
    public com.noah.adn.pangolin.b c;
    public ImageView d;
    public TextView e;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements c {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // com.noah.adn.pangolin.e.c
        public void a() {
            this.a.a();
        }

        @Override // com.noah.adn.pangolin.e.c
        public void onFinish() {
            e.this.g();
            e.this.e.animate().alpha(1.0f).setDuration(300L).start();
            this.a.onFinish();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.d.setPivotX(r0.getWidth() / 2.0f);
            e.this.d.setPivotY(r0.getHeight() / 2.0f);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface c {
        void a();

        void onFinish();
    }

    public e(Context context) {
        super(context);
        a();
    }

    public final void a() {
        int a2 = a(52.0f);
        View view = new View(getContext());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.argb(175, 0, 0, 0));
        view.setBackground(gradientDrawable);
        addView(view, new FrameLayout.LayoutParams(a2, a2, 1));
        this.c = new com.noah.adn.pangolin.b(getContext(), null);
        addView(this.c, new FrameLayout.LayoutParams(a2, a2, 1));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        imageView.setImageResource(G.i("noah_sdk_pangolin_rebbag"));
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.d.setLayerType(1, paint);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a(26.0f), a(31.0f), 1);
        layoutParams.setMargins(a(13.0f), a(11.0f), a(13.0f), 0);
        addView(this.d, layoutParams);
        TextView textView = new TextView(getContext());
        this.e = textView;
        textView.setText("领金币");
        this.e.setTextSize(1, 10.0f);
        this.e.setTypeface(Typeface.defaultFromStyle(1));
        this.e.setTextColor(Color.parseColor("#764D13"));
        this.e.setGravity(17);
        this.e.setPadding(a(5.0f), 0, a(5.0f), 0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        float applyDimension = TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        gradientDrawable2.setColor(Color.parseColor("#FFD770"));
        gradientDrawable2.setCornerRadius(applyDimension);
        this.e.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, a(16.0f), 81);
        layoutParams2.setMargins(0, a(38.0f), 0, 0);
        addView(this.e, layoutParams2);
        this.e.setAlpha(0.0f);
    }

    public boolean b() {
        return this.c.b();
    }

    public boolean c() {
        return this.c.c();
    }

    public void d() {
        this.c.d();
    }

    public void e() {
        this.c.e();
    }

    public void f() {
        this.c.f();
    }

    public final void g() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.d, "rotation", 0.0f, -7.0f, 7.0f, -5.0f, 5.0f, 0.0f);
        ofFloat.setDuration(800L);
        ofFloat.setRepeatCount(1);
        this.d.post(new b());
        ofFloat.start();
    }

    public void h() {
        this.c.g();
    }

    public final int a(float f) {
        return com.noah.sdk.util.h.a(getContext(), f);
    }

    public void a(String str, int i, c cVar) {
        this.c.a(i, u.o().e().b(str, "noah_ecmall_touchless_interval", 20), new a(cVar));
    }
}
