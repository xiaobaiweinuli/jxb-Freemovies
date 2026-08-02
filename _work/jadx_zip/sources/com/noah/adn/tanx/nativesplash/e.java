package com.noah.adn.tanx.nativesplash;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.alimm.tanx.core.ad.ITanxAd;
import com.noah.api.delegate.ImageDecodeListener;
import com.noah.baseutil.F;
import com.noah.common.Image;
import com.noah.logger.util.RunLog;
import com.noah.sdk.common.glide.SdkImgLoader;
import com.noah.sdk.util.G;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class e extends com.noah.adn.tanx.nativesplash.a<ITanxAd> {
    public Bitmap M;
    public Rect N;
    public Rect O;
    public Paint P;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements ImageDecodeListener {
        public a() {
        }

        public void onImageDecoded(String str, boolean z, Bitmap bitmap) {
            if (z && bitmap != null && !bitmap.isRecycled()) {
                bitmap.prepareToDraw();
                e.this.b(bitmap);
            } else {
                e eVar = e.this;
                eVar.u.a(eVar.s, 3, "ERROR_DECODE_BITMAP");
            }
        }

        public BitmapFactory.Options onImageDownloaded(String str, boolean z, String str2) {
            return null;
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            e.this.n();
            e.this.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public e(Context context, com.noah.sdk.business.engine.c cVar, com.noah.adn.tanx.nativesplash.b bVar) {
        super(context, cVar, bVar);
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public void b() {
        com.noah.sdk.business.adn.adapter.a aVar;
        if (this.u == null) {
            return;
        }
        this.v = SystemClock.elapsedRealtime();
        T t = this.s;
        if (t != 0 && (aVar = this.t) != null) {
            Image l0 = aVar.m().l0();
            if (l0 != null && F.c(l0.getUrl())) {
                SdkImgLoader.getInstance().decodeNetImage(l0.getUrl(), new a());
                return;
            } else {
                RunLog.e("Noah-Debug", "TanxNativeSplashImage image is empty, cannot render", new Object[0]);
                return;
            }
        }
        this.u.a(t, -1, "AdAdapter is empty");
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = this.O;
        if (rect != null) {
            canvas.drawBitmap(this.M, this.N, rect, this.P);
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = this.M;
        if (bitmap != null) {
            a(bitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.noah.adn.tanx.nativesplash.a
    public void a(Context context) {
        super.a(context);
        FrameLayout frameLayout = (FrameLayout) findViewById(G.j("noah_native_splash_ad"));
        setVisibility(4);
        setWillNotDraw(false);
        a(frameLayout);
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public void a(ITanxAd iTanxAd, com.noah.sdk.business.adn.adapter.a aVar) {
        super.a((e) iTanxAd, aVar);
        if (aVar != null) {
            r();
            q();
        }
    }

    @Override // com.noah.adn.tanx.nativesplash.a
    public void a() {
        super.a();
        this.M = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Bitmap bitmap) {
        int i;
        int i2;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight <= 0 || height <= 0) {
            return;
        }
        Paint paint = new Paint();
        this.P = paint;
        paint.setFilterBitmap(true);
        this.P.setAntiAlias(true);
        this.N = new Rect();
        this.O = new Rect();
        float f = (measuredWidth * 1.0f) / measuredHeight;
        float f2 = width;
        float f3 = height;
        if (f > (1.0f * f2) / f3) {
            height = (int) (f2 / f);
            i = width;
            i2 = 0;
        } else {
            i = (int) (f3 * f);
            i2 = (width - i) / 2;
        }
        this.N.set(i2, 0, i + i2, height);
        this.O.set(0, 0, measuredWidth, measuredHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        this.M = bitmap;
        setVisibility(0);
        requestLayout();
        getViewTreeObserver().addOnPreDrawListener(new b());
    }
}
