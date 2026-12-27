package com.luutinhit.launcher6.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class BackCircleView extends View {

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f19184x = {-16777216, 0, -16777216, 0, -16777216};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f19185y = {-1, 0, -1, 0, -1};

    /* renamed from: z, reason: collision with root package name */
    public static final float[] f19186z = {0.0f, 0.125f, 0.5f, 0.625f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public final Paint f19187k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f19188l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f19189m;

    /* renamed from: n, reason: collision with root package name */
    public float f19190n;

    /* renamed from: o, reason: collision with root package name */
    public float f19191o;

    /* renamed from: p, reason: collision with root package name */
    public float f19192p;

    /* renamed from: q, reason: collision with root package name */
    public float f19193q;

    /* renamed from: r, reason: collision with root package name */
    public final Path f19194r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f19195s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f19196t;

    /* renamed from: u, reason: collision with root package name */
    public int f19197u;

    /* renamed from: v, reason: collision with root package name */
    public int f19198v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f19199w;

    public BackCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f19187k = paint;
        Paint paint2 = new Paint(1);
        this.f19188l = paint2;
        Paint paint3 = new Paint(1);
        this.f19189m = paint3;
        this.f19194r = new Path();
        this.f19195s = false;
        this.f19196t = false;
        this.f19197u = -1;
        this.f19198v = -1;
        this.f19199w = false;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-2134061876);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setColor(-16777216);
        paint3.setStyle(style);
        paint3.setStrokeWidth(1.0f);
    }

    public final void a() {
        int i6;
        int i7;
        Paint paint = this.f19187k;
        if (this.f19196t) {
            i6 = 180;
        } else {
            i6 = 128;
        }
        paint.setAlpha(i6);
        Paint paint2 = this.f19188l;
        if (this.f19196t) {
            i7 = 160;
        } else {
            i7 = 255;
        }
        paint2.setAlpha(i7);
    }

    public final void b(int i6, int i7) {
        int[] iArr;
        if (i6 > 0 && i7 > 0) {
            if (this.f19197u != i6 || this.f19198v != i7 || this.f19199w != this.f19195s) {
                this.f19197u = i6;
                this.f19198v = i7;
                this.f19199w = this.f19195s;
                Paint paint = this.f19189m;
                float f6 = this.f19190n;
                float f7 = this.f19191o;
                if (this.f19195s) {
                    iArr = f19185y;
                } else {
                    iArr = f19184x;
                }
                paint.setShader(new SweepGradient(f6, f7, iArr, f19186z));
            }
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        boolean isPressed = isPressed();
        if (this.f19196t != isPressed) {
            this.f19196t = isPressed;
            a();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6 = this.f19192p;
        if (f6 <= 0.0f) {
            return;
        }
        canvas.drawCircle(this.f19190n, this.f19191o, f6, this.f19187k);
        canvas.drawCircle(this.f19190n, this.f19191o, this.f19193q, this.f19189m);
        canvas.drawPath(this.f19194r, this.f19188l);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0) {
            this.f19190n = i6 * 0.5f;
            this.f19191o = i7 * 0.5f;
            this.f19192p = Math.min(i6, i7) * 0.5f * 0.9f;
            float strokeWidth = this.f19189m.getStrokeWidth();
            float f6 = this.f19192p;
            this.f19193q = f6 - (strokeWidth * 0.5f);
            this.f19188l.setStrokeWidth(f6 / 9.0f);
            b(i6, i7);
            Path path = this.f19194r;
            path.reset();
            float f7 = this.f19192p;
            float f8 = this.f19190n;
            float f9 = 0.38f * f7 * 0.5f;
            float f10 = f8 + f9;
            float f11 = f8 - f9;
            float f12 = this.f19191o;
            float f13 = f7 * 0.8f * 0.5f;
            path.moveTo(f10, f12 - f13);
            path.lineTo(f11, this.f19191o);
            path.lineTo(f10, f12 + f13);
        }
    }

    public void setDarkMode(boolean z5) {
        int i6;
        int i7;
        if (this.f19195s == z5) {
            return;
        }
        this.f19195s = z5;
        Paint paint = this.f19187k;
        if (z5) {
            i6 = -2143667652;
        } else {
            i6 = -2134061876;
        }
        paint.setColor(i6);
        Paint paint2 = this.f19188l;
        if (z5) {
            i7 = -1;
        } else {
            i7 = -16777216;
        }
        paint2.setColor(i7);
        a();
        b(getWidth(), getHeight());
        invalidate();
    }
}
