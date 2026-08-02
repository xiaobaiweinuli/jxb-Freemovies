package com.noah.adn.mimo;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.miui.zeus.mimo.sdk.ad.nativead.view.DirectDownloadView;
import com.noah.api.IAdnCtaView;
import com.noah.sdk.util.G;
import com.noah.sdk.util.I;
import java.util.Arrays;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class c extends FrameLayout implements IAdnCtaView {
    public Path c;
    public RectF d;
    public Paint e;
    public float[] f;
    public DirectDownloadView g;

    public c(Context context) {
        super(context);
        this.c = new Path();
        this.d = new RectF();
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new float[8];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public final Path a() {
        this.c.reset();
        this.c.addRoundRect(this.d, this.f, Path.Direction.CW);
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.clipPath(a());
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.clipPath(a());
        super.draw(canvas);
    }

    public DirectDownloadView getCta() {
        return this.g;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d.set(0.0f, 0.0f, i, i2);
    }

    public void setPrograssColor(boolean z) {
        String packageName = getContext().getPackageName();
        if (!"con.UCMobile".equals(packageName) && !"com.ucmobile.lite".equals(packageName)) {
            if ("com.quark.browser".equals(packageName)) {
                this.g.setProgressRes(G.i("noah_mimo_progress_quark".concat(z ? "dark" : "day")));
                return;
            } else {
                this.g.setProgressRes(G.i("noah_mimo_progress_".concat(z ? "dark" : "day")));
                return;
            }
        }
        this.g.setProgressRes(G.i("noah_mimo_progress_uc".concat(z ? "dark" : "day")));
    }

    public void setRadius(float f) {
        if (f > 0.0f) {
            Arrays.fill(this.f, f);
        }
    }

    public void setTextColor(boolean z, int i) {
        this.g.setTextColor(i);
        this.g.setDownloadTextColor(i);
        if (z) {
            this.g.setDownloadTextColor(Color.parseColor("#80FFFFFF"));
        } else {
            this.g.setDownloadTextColor(-1);
        }
    }

    public void setTextSize(int i) {
        if (this.g == null) {
            DirectDownloadView inflate = I.a(getContext()).inflate(G.l("noah_mimo_cta_layout"), (ViewGroup) null);
            this.g = inflate;
            inflate.setBackground((Drawable) null);
            addView(this.g);
        }
    }
}
