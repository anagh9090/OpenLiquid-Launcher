package com.luutinhit.launcherios.wallpaper;

import A3.h;
import D3.k;
import G3.t;
import S3.a;
import S3.b;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcherios.activity.I;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public class WallpaperCropView extends View {

    /* renamed from: H */
    public static final /* synthetic */ int f20721H = 0;

    /* renamed from: A */
    public float f20722A;

    /* renamed from: B */
    public float f20723B;

    /* renamed from: C */
    public float f20724C;

    /* renamed from: D */
    public float f20725D;

    /* renamed from: E */
    public float f20726E;

    /* renamed from: F */
    public b f20727F;

    /* renamed from: G */
    public final h f20728G;

    /* renamed from: k */
    public final Matrix f20729k;

    /* renamed from: l */
    public final float[] f20730l;

    /* renamed from: m */
    public final Paint f20731m;

    /* renamed from: n */
    public final OverScroller f20732n;

    /* renamed from: o */
    public final ScaleGestureDetector f20733o;

    /* renamed from: p */
    public final GestureDetector f20734p;

    /* renamed from: q */
    public final ValueAnimator f20735q;

    /* renamed from: r */
    public Bitmap f20736r;

    /* renamed from: s */
    public int f20737s;

    /* renamed from: t */
    public int f20738t;

    /* renamed from: u */
    public float f20739u;

    /* renamed from: v */
    public boolean f20740v;

    /* renamed from: w */
    public int f20741w;

    /* renamed from: x */
    public int f20742x;

    /* renamed from: y */
    public boolean f20743y;

    /* renamed from: z */
    public boolean f20744z;

    public WallpaperCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20729k = new Matrix();
        this.f20730l = new float[9];
        this.f20731m = new Paint(6);
        this.f20739u = 1.0f;
        this.f20728G = new h(13, this);
        setClickable(true);
        setFocusable(true);
        this.f20732n = new OverScroller(context);
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new t(1, this));
        this.f20733o = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        this.f20734p = new GestureDetector(context, new a(0, this));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f20735q = ofFloat;
        ofFloat.setDuration(240L);
        ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
        ofFloat.addUpdateListener(new k(4, this));
    }

    public static void a(WallpaperCropView wallpaperCropView, float f6, float f7, float f8) {
        wallpaperCropView.h();
        wallpaperCropView.c();
        float max = Math.max(1.0f, Math.min(4.0f, f6));
        float currentScale = wallpaperCropView.getCurrentScale();
        wallpaperCropView.f20722A = currentScale;
        wallpaperCropView.f20723B = wallpaperCropView.f20739u * max;
        wallpaperCropView.f20726E = currentScale;
        wallpaperCropView.f20724C = f7;
        wallpaperCropView.f20725D = f8;
        wallpaperCropView.f20735q.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0076, code lost:
    
        r6 = r17.getColorSpace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0080, code lost:
    
        if (r11 != false) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0127 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap f(Bitmap bitmap, RectF rectF, int i6, int i7) {
        ColorSpace colorSpace;
        Bitmap createBitmap;
        Bitmap bitmap2;
        Bitmap createBitmap2;
        boolean isWideGamut;
        if (bitmap.isRecycled() || i6 <= 0 || i7 <= 0) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        float f6 = width;
        int max = Math.max(0, Math.min(width - 1, Math.round(rectF.left * f6)));
        float f7 = height;
        int max2 = Math.max(0, Math.min(height - 1, Math.round(rectF.top * f7)));
        int max3 = Math.max(max + 1, Math.min(width, Math.round(rectF.right * f6))) - max;
        int max4 = Math.max(max2 + 1, Math.min(height, Math.round(rectF.bottom * f7))) - max2;
        int i8 = 26;
        if (Build.VERSION.SDK_INT >= 26 && colorSpace != null) {
            isWideGamut = colorSpace.isWideGamut();
        }
        colorSpace = null;
        Paint paint = new Paint(7);
        Canvas canvas = new Canvas();
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        Bitmap bitmap3 = bitmap;
        while (max3 > i6 * 2 && max4 > i7 * 2) {
            try {
                int max5 = Math.max(i6, max3 / 2);
                int max6 = Math.max(i7, max4 / 2);
                int i9 = max4;
                if (Build.VERSION.SDK_INT >= i8 && colorSpace != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        createBitmap2 = Bitmap.createBitmap(max5, max6, Bitmap.Config.ARGB_8888, false, colorSpace);
                    } catch (Throwable unused) {
                    }
                    rect.set(max, max2, max3 + max, max2 + i9);
                    rect2.set(0, 0, max5, max6);
                    canvas.setBitmap(createBitmap2);
                    canvas.drawBitmap(bitmap3, rect, rect2, paint);
                    canvas.setBitmap(null);
                    if (bitmap3 != bitmap && !bitmap3.isRecycled()) {
                        bitmap3.recycle();
                    }
                    bitmap3 = createBitmap2;
                    max3 = max5;
                    max4 = max6;
                    max = 0;
                    i8 = 26;
                    max2 = 0;
                }
                createBitmap2 = Bitmap.createBitmap(max5, max6, Bitmap.Config.ARGB_8888);
                rect.set(max, max2, max3 + max, max2 + i9);
                rect2.set(0, 0, max5, max6);
                canvas.setBitmap(createBitmap2);
                canvas.drawBitmap(bitmap3, rect, rect2, paint);
                canvas.setBitmap(null);
                if (bitmap3 != bitmap) {
                    bitmap3.recycle();
                }
                bitmap3 = createBitmap2;
                max3 = max5;
                max4 = max6;
                max = 0;
                i8 = 26;
                max2 = 0;
            } catch (Throwable unused2) {
                bitmap2 = null;
                if (bitmap2 != null) {
                    try {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    } finally {
                        if (bitmap3 != bitmap && bitmap3 != bitmap2 && !bitmap3.isRecycled()) {
                            bitmap3.recycle();
                        }
                    }
                }
                if (bitmap3 != bitmap || bitmap3 == bitmap2 || bitmap3.isRecycled()) {
                    return null;
                }
                bitmap3.recycle();
                return null;
            }
        }
        int i10 = max4;
        try {
            if (Build.VERSION.SDK_INT >= 26 && colorSpace != null) {
                try {
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888, false, colorSpace);
                } catch (Throwable unused3) {
                }
                rect.set(max, max2, max3 + max, max2 + i10);
                rect2.set(0, 0, i6, i7);
                canvas.setBitmap(bitmap2);
                canvas.drawBitmap(bitmap3, rect, rect2, paint);
                canvas.setBitmap(null);
                bitmap2.setHasAlpha(false);
                return bitmap2;
            }
            rect.set(max, max2, max3 + max, max2 + i10);
            rect2.set(0, 0, i6, i7);
            canvas.setBitmap(bitmap2);
            canvas.drawBitmap(bitmap3, rect, rect2, paint);
            canvas.setBitmap(null);
            bitmap2.setHasAlpha(false);
            return bitmap2;
        } catch (Throwable unused4) {
            bitmap2 = bitmap2;
            if (bitmap2 != null) {
            }
            return bitmap3 != bitmap ? null : null;
        }
        createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
    }

    public float getCurrentScale() {
        Matrix matrix = this.f20729k;
        float[] fArr = this.f20730l;
        matrix.getValues(fArr);
        return fArr[0];
    }

    public final void c() {
        ValueAnimator valueAnimator = this.f20735q;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    public final void d() {
        float max;
        float max2;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0 && this.f20737s > 0 && this.f20738t > 0) {
            Matrix matrix = this.f20729k;
            float[] fArr = this.f20730l;
            matrix.getValues(fArr);
            float f6 = fArr[0];
            float f7 = fArr[2];
            float f8 = fArr[5];
            float f9 = this.f20737s * f6;
            float f10 = this.f20738t * f6;
            float f11 = width;
            float f12 = f11 - f9;
            float f13 = height;
            float f14 = f13 - f10;
            if (f9 <= f11) {
                max = f12 * 0.5f;
            } else {
                max = Math.max(f12, Math.min(0.0f, f7));
            }
            if (f10 <= f13) {
                max2 = f14 * 0.5f;
            } else {
                max2 = Math.max(f14, Math.min(0.0f, f8));
            }
            float f15 = max - f7;
            float f16 = max2 - f8;
            if (Math.abs(f15) > 0.01f || Math.abs(f16) > 0.01f) {
                matrix.postTranslate(f15, f16);
            }
        }
    }

    public final void e(int i6, int i7) {
        int i8;
        int i9;
        if (i6 > 0 && i7 > 0 && (i8 = this.f20737s) > 0 && (i9 = this.f20738t) > 0) {
            float f6 = i6;
            float f7 = i7;
            float max = Math.max(f6 / i8, f7 / i9);
            this.f20739u = max;
            float j6 = AbstractC1854a.j(this.f20737s, max, f6, 0.5f);
            float j7 = AbstractC1854a.j(this.f20738t, max, f7, 0.5f);
            Matrix matrix = this.f20729k;
            matrix.reset();
            float f8 = this.f20739u;
            matrix.postScale(f8, f8);
            matrix.postTranslate(j6, j7);
            this.f20740v = true;
        }
    }

    public final void g() {
        Bitmap bitmap;
        if (this.f20727F != null && (bitmap = this.f20736r) != null && !bitmap.isRecycled() && this.f20737s > 0 && this.f20738t > 0 && this.f20740v) {
            this.f20729k.getValues(this.f20730l);
            b bVar = this.f20727F;
            float[] fArr = this.f20730l;
            float f6 = fArr[2];
            float f7 = fArr[5];
            float f8 = fArr[0];
            int i6 = this.f20737s;
            int i7 = this.f20738t;
            WallpaperActivity wallpaperActivity = ((I) bVar).f19776k;
            if (!wallpaperActivity.f20014x0 && wallpaperActivity.Y() && i6 > 0 && i7 > 0) {
                wallpaperActivity.f19998h0.getLocationOnScreen(wallpaperActivity.f20010t0);
                int round = Math.round(f6) + wallpaperActivity.f20010t0[0];
                int round2 = Math.round(f7) + wallpaperActivity.f20010t0[1];
                int d6 = Up.d(1, i6, f8);
                int d7 = Up.d(1, i7, f8);
                LiquidGlassCircleButton liquidGlassCircleButton = wallpaperActivity.f19999i0;
                if (liquidGlassCircleButton != null) {
                    liquidGlassCircleButton.h0(round, round2, d6, d7);
                }
                LiquidGlassCircleButton liquidGlassCircleButton2 = wallpaperActivity.f20000j0;
                if (liquidGlassCircleButton2 != null) {
                    liquidGlassCircleButton2.h0(round, round2, d6, d7);
                }
            }
        }
    }

    public float getCurrentZoomFactor() {
        if (this.f20739u <= 1.0E-4f) {
            return 1.0f;
        }
        return getCurrentScale() / this.f20739u;
    }

    public Bitmap getImageBitmap() {
        Bitmap bitmap = this.f20736r;
        if (bitmap != null && !bitmap.isRecycled()) {
            return this.f20736r;
        }
        return null;
    }

    public final void h() {
        this.f20743y = false;
        removeCallbacks(this.f20728G);
        OverScroller overScroller = this.f20732n;
        if (!overScroller.isFinished()) {
            overScroller.forceFinished(true);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        h();
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f20736r;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (!this.f20740v && getWidth() > 0 && getHeight() > 0) {
                e(getWidth(), getHeight());
                g();
            }
            canvas.drawBitmap(this.f20736r, this.f20729k, this.f20731m);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        Bitmap bitmap;
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0 && (bitmap = this.f20736r) != null && !bitmap.isRecycled()) {
            if (!this.f20740v) {
                e(i6, i7);
            } else {
                float f6 = i6;
                float f7 = i7;
                this.f20739u = Math.max(f6 / this.f20737s, f7 / this.f20738t);
                float currentScale = getCurrentScale();
                float f8 = this.f20739u;
                if (currentScale < f8) {
                    float max = f8 / Math.max(1.0E-4f, currentScale);
                    this.f20729k.postScale(max, max, f6 * 0.5f, f7 * 0.5f);
                }
                d();
            }
            g();
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Bitmap bitmap = this.f20736r;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f20733o.onTouchEvent(motionEvent);
            this.f20734p.onTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1) {
                super.performClick();
            }
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setImageBitmap(Bitmap bitmap) {
        h();
        c();
        this.f20736r = bitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f20737s = bitmap.getWidth();
            this.f20738t = bitmap.getHeight();
        } else {
            this.f20737s = 0;
            this.f20738t = 0;
        }
        this.f20740v = false;
        if (getWidth() > 0 && getHeight() > 0) {
            e(getWidth(), getHeight());
        }
        invalidate();
        g();
    }

    public void setOnViewportChangedListener(b bVar) {
        this.f20727F = bVar;
    }
}
