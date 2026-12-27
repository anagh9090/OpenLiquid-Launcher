package com.luutinhit.launcher6;

import android.animation.FloatArrayEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import m3.C1957e;

/* renamed from: com.luutinhit.launcher6.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1632o0 extends View {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f19020L = 0;

    /* renamed from: A, reason: collision with root package name */
    public WeakReference f19021A;

    /* renamed from: B, reason: collision with root package name */
    public WeakReference[] f19022B;

    /* renamed from: C, reason: collision with root package name */
    public float[] f19023C;

    /* renamed from: D, reason: collision with root package name */
    public float[] f19024D;

    /* renamed from: E, reason: collision with root package name */
    public float[] f19025E;

    /* renamed from: F, reason: collision with root package name */
    public float[] f19026F;

    /* renamed from: G, reason: collision with root package name */
    public boolean[] f19027G;

    /* renamed from: H, reason: collision with root package name */
    public int f19028H;

    /* renamed from: I, reason: collision with root package name */
    public float f19029I;

    /* renamed from: J, reason: collision with root package name */
    public float f19030J;

    /* renamed from: K, reason: collision with root package name */
    public final int[] f19031K;

    /* renamed from: k, reason: collision with root package name */
    public final Bitmap f19032k;

    /* renamed from: l, reason: collision with root package name */
    public Paint f19033l;

    /* renamed from: m, reason: collision with root package name */
    public final int f19034m;

    /* renamed from: n, reason: collision with root package name */
    public final int f19035n;

    /* renamed from: o, reason: collision with root package name */
    public Point f19036o;

    /* renamed from: p, reason: collision with root package name */
    public Rect f19037p;

    /* renamed from: q, reason: collision with root package name */
    public final DragLayer f19038q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f19039r;

    /* renamed from: s, reason: collision with root package name */
    public final ValueAnimator f19040s;

    /* renamed from: t, reason: collision with root package name */
    public float f19041t;

    /* renamed from: u, reason: collision with root package name */
    public float f19042u;

    /* renamed from: v, reason: collision with root package name */
    public final float f19043v;

    /* renamed from: w, reason: collision with root package name */
    public float f19044w;

    /* renamed from: x, reason: collision with root package name */
    public float[] f19045x;

    /* renamed from: y, reason: collision with root package name */
    public ValueAnimator f19046y;

    /* renamed from: z, reason: collision with root package name */
    public WeakReference f19047z;

    public C1632o0(Launcher launcher, Bitmap bitmap, int i6, int i7, int i8, int i9, float f6) {
        super(launcher);
        float f7;
        this.f19036o = null;
        this.f19037p = null;
        this.f19038q = null;
        this.f19039r = false;
        this.f19041t = 0.0f;
        this.f19042u = 0.0f;
        this.f19043v = 1.0f;
        this.f19044w = 1.0f;
        this.f19028H = 0;
        this.f19029I = 0.0f;
        this.f19030J = 0.0f;
        this.f19031K = new int[2];
        this.f19038q = launcher.getDragLayer();
        this.f19043v = f6;
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dragViewScale);
        if (i8 > 0) {
            float f8 = i8;
            f7 = (dimensionPixelSize + f8) / f8;
        } else {
            f7 = f6;
        }
        setScaleX(f6);
        setScaleY(f6);
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        this.f19040s = b2;
        b2.setDuration(150L);
        b2.addUpdateListener(new C1628n0(this, f6, f7));
        this.f19032k = Bitmap.createBitmap(bitmap, 0, 0, i8, i9);
        setDragRegion(new Rect(0, 0, i8, i9));
        this.f19034m = i6;
        this.f19035n = i7;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        measure(makeMeasureSpec, makeMeasureSpec);
        this.f19033l = new Paint(2);
        if (f3.f18258k) {
            setElevation(getResources().getDimension(R.dimen.drag_elevation));
        }
    }

    public static void c(int i6, ColorMatrix colorMatrix) {
        colorMatrix.setScale(Color.red(i6) / 255.0f, Color.green(i6) / 255.0f, Color.blue(i6) / 255.0f, Color.alpha(i6) / 255.0f);
    }

    public final void a(float[] fArr) {
        float[] fArr2 = this.f19045x;
        if (fArr2 == null) {
            fArr2 = new ColorMatrix().getArray();
        }
        this.f19045x = Arrays.copyOf(fArr2, fArr2.length);
        ValueAnimator valueAnimator = this.f19046y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new FloatArrayEvaluator(this.f19045x), fArr2, fArr);
        this.f19046y = ofObject;
        ofObject.setDuration(120);
        this.f19046y.addUpdateListener(new C1566e(4, this));
        this.f19046y.start();
    }

    public final void b() {
        LiquidGlassView liquidGlassView;
        m3.m mVar;
        if (this.f19022B != null) {
            for (int i6 = 0; i6 < this.f19028H; i6++) {
                WeakReference weakReference = this.f19022B[i6];
                if (weakReference != null) {
                    liquidGlassView = (LiquidGlassView) weakReference.get();
                } else {
                    liquidGlassView = null;
                }
                if (liquidGlassView != null) {
                    liquidGlassView.setMotionLodEnabled(false);
                    liquidGlassView.q();
                    if (!liquidGlassView.isAttachedToWindow()) {
                        boolean[] zArr = this.f19027G;
                        if (zArr != null && zArr[i6]) {
                            liquidGlassView.setBackdropManager(null);
                        }
                        if (!liquidGlassView.isAttachedToWindow() && (mVar = liquidGlassView.f17933k) != null) {
                            mVar.l();
                        }
                    }
                }
            }
        }
        this.f19047z = null;
        this.f19021A = null;
        this.f19022B = null;
        this.f19023C = null;
        this.f19024D = null;
        this.f19025E = null;
        this.f19026F = null;
        this.f19027G = null;
        this.f19028H = 0;
    }

    public Rect getDragRegion() {
        return this.f19037p;
    }

    public int getDragRegionHeight() {
        return this.f19037p.height();
    }

    public int getDragRegionLeft() {
        return this.f19037p.left;
    }

    public int getDragRegionTop() {
        return this.f19037p.top;
    }

    public int getDragRegionWidth() {
        return this.f19037p.width();
    }

    public Point getDragVisualizeOffset() {
        return this.f19036o;
    }

    public float getInitialScale() {
        return this.f19043v;
    }

    public float getIntrinsicIconScaleFactor() {
        return this.f19044w;
    }

    public float getOffsetY() {
        return this.f19042u;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        DragLayer dragLayer;
        View view;
        C1957e c1957e;
        LiquidGlassView liquidGlassView;
        C1957e c1957e2;
        Bitmap bitmap;
        boolean z5 = true;
        this.f19039r = true;
        if (this.f19028H > 0 && this.f19047z != null && this.f19022B != null && this.f19023C != null && this.f19024D != null && this.f19025E != null && this.f19026F != null && this.f19027G != null && (dragLayer = this.f19038q) != null && canvas.isHardwareAccelerated() && this.f19033l.getColorFilter() == null && (view = (View) this.f19047z.get()) != null && view.getWidth() > 0 && view.getHeight() > 0) {
            WeakReference weakReference = this.f19021A;
            if (weakReference != null) {
                c1957e = (C1957e) weakReference.get();
            } else {
                c1957e = null;
            }
            dragLayer.getLocationOnScreen(this.f19031K);
            float max = Math.max(0.05f, getScaleX());
            float max2 = Math.max(0.05f, getScaleY());
            float pivotX = getPivotX();
            float pivotY = getPivotY();
            int i6 = 0;
            float translationX = getTranslationX() + getLeft() + r7[0] + pivotX;
            float translationY = getTranslationY() + getTop() + r7[1] + pivotY;
            boolean z6 = false;
            while (i6 < this.f19028H) {
                WeakReference weakReference2 = this.f19022B[i6];
                if (weakReference2 != null) {
                    liquidGlassView = (LiquidGlassView) weakReference2.get();
                } else {
                    liquidGlassView = null;
                }
                if (liquidGlassView != null && liquidGlassView.B()) {
                    if (!liquidGlassView.isAttachedToWindow() && c1957e != null && liquidGlassView.getBackdropManager() != c1957e) {
                        liquidGlassView.setBackdropManager(c1957e);
                        this.f19027G[i6] = z5;
                    }
                    C1957e backdropManager = liquidGlassView.getBackdropManager();
                    if (backdropManager != null) {
                        bitmap = backdropManager.f22836a;
                    } else {
                        bitmap = null;
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        float f6 = this.f19025E[i6];
                        float f7 = this.f19026F[i6];
                        c1957e2 = c1957e;
                        liquidGlassView.Y(w3.a0.a((this.f19029I + this.f19023C[i6]) + f6, pivotX, max, translationX) - f6, w3.a0.a((this.f19030J + this.f19024D[i6]) + f7, pivotY, max2, translationY) - f7, max, max2);
                        z6 = true;
                        i6++;
                        c1957e = c1957e2;
                        z5 = true;
                    }
                }
                c1957e2 = c1957e;
                i6++;
                c1957e = c1957e2;
                z5 = true;
            }
            if (z6) {
                int save = canvas.save();
                canvas.translate(this.f19029I, this.f19030J);
                view.draw(canvas);
                canvas.restoreToCount(save);
                return;
            }
        }
        canvas.drawBitmap(this.f19032k, 0.0f, 0.0f, this.f19033l);
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        Bitmap bitmap = this.f19032k;
        setMeasuredDimension(bitmap.getWidth(), bitmap.getHeight());
    }

    @Override // android.view.View
    public void setAlpha(float f6) {
        super.setAlpha(f6);
        this.f19033l.setAlpha((int) (f6 * 255.0f));
        invalidate();
    }

    public void setColor(int i6) {
        if (this.f19033l == null) {
            this.f19033l = new Paint(2);
        }
        if (i6 != 0) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            ColorMatrix colorMatrix2 = new ColorMatrix();
            c(i6, colorMatrix2);
            colorMatrix.postConcat(colorMatrix2);
            if (f3.f18258k) {
                a(colorMatrix.getArray());
                return;
            } else {
                this.f19033l.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                invalidate();
                return;
            }
        }
        if (f3.f18258k && this.f19045x != null) {
            a(new ColorMatrix().getArray());
        } else {
            this.f19033l.setColorFilter(null);
            invalidate();
        }
    }

    public void setCrossFadeBitmap(Bitmap bitmap) {
    }

    public void setDragRegion(Rect rect) {
        this.f19037p = rect;
    }

    public void setDragVisualizeOffset(Point point) {
        this.f19036o = point;
    }

    public void setIntrinsicIconScaleFactor(float f6) {
        this.f19044w = f6;
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleX(f6);
            if (this.f19028H > 0) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleY(f6);
            if (this.f19028H > 0) {
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f6) {
        super.setTranslationX(f6);
        if (this.f19028H > 0) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f6) {
        super.setTranslationY(f6);
        if (this.f19028H > 0) {
            invalidate();
        }
    }
}
