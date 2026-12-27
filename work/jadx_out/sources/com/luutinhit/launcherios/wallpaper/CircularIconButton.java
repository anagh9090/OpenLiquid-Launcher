package com.luutinhit.launcherios.wallpaper;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public class CircularIconButton extends View {

    /* renamed from: C, reason: collision with root package name */
    public static final float[] f20673C = {0.0f, 0.15f, 0.5f, 0.65f, 1.0f};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f20674D = {-1325400065, 419430399, Integer.MIN_VALUE, 419430399, -1325400065};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f20675E = {-855638017, 553648127, -1996488705, 553648127, -855638017};

    /* renamed from: A, reason: collision with root package name */
    public boolean f20676A;

    /* renamed from: B, reason: collision with root package name */
    public Drawable f20677B;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f20678k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20679l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f20680m;

    /* renamed from: n, reason: collision with root package name */
    public final Path f20681n;

    /* renamed from: o, reason: collision with root package name */
    public final int f20682o;

    /* renamed from: p, reason: collision with root package name */
    public final int f20683p;

    /* renamed from: q, reason: collision with root package name */
    public final int f20684q;

    /* renamed from: r, reason: collision with root package name */
    public final int f20685r;

    /* renamed from: s, reason: collision with root package name */
    public float f20686s;

    /* renamed from: t, reason: collision with root package name */
    public float f20687t;

    /* renamed from: u, reason: collision with root package name */
    public float f20688u;

    /* renamed from: v, reason: collision with root package name */
    public float f20689v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f20690w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f20691x;

    /* renamed from: y, reason: collision with root package name */
    public int f20692y;

    /* renamed from: z, reason: collision with root package name */
    public int f20693z;

    public CircularIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.f20678k = paint;
        Paint paint2 = new Paint(1);
        this.f20679l = paint2;
        Paint paint3 = new Paint(1);
        this.f20680m = paint3;
        this.f20681n = new Path();
        this.f20692y = -1;
        this.f20693z = -1;
        setClickable(true);
        setFocusable(true);
        this.f20682o = i.l(context, R.color.wallpaper_circular_btn_bg_light);
        this.f20683p = i.l(context, R.color.wallpaper_circular_btn_bg_dark);
        this.f20684q = i.l(context, R.color.wallpaper_circular_btn_icon_light);
        this.f20685r = i.l(context, R.color.wallpaper_circular_btn_icon_dark);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f20682o);
        float max = Math.max(1.0f, context.getResources().getDisplayMetrics().density * 0.85f);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(max);
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setColor(this.f20684q);
    }

    public final void a() {
        int i6;
        if (this.f20690w) {
            i6 = this.f20683p;
        } else {
            i6 = this.f20682o;
        }
        int alpha = Color.alpha(i6);
        Paint paint = this.f20678k;
        int i7 = 255;
        if (this.f20691x) {
            alpha = Math.min(255, alpha + 52);
        }
        paint.setAlpha(alpha);
        Paint paint2 = this.f20680m;
        if (this.f20691x) {
            i7 = 185;
        }
        paint2.setAlpha(i7);
    }

    public final void b() {
        if (this.f20677B != null) {
            float f6 = this.f20688u;
            if (f6 > 0.0f) {
                int round = Math.round(f6 * 0.48f);
                int round2 = Math.round(this.f20686s);
                int round3 = Math.round(this.f20687t);
                this.f20677B.setBounds(round2 - round, round3 - round, round2 + round, round3 + round);
            }
        }
    }

    public final void c(int i6, int i7) {
        int[] iArr;
        if (i6 > 0 && i7 > 0) {
            if (this.f20692y != i6 || this.f20693z != i7 || this.f20676A != this.f20690w) {
                this.f20692y = i6;
                this.f20693z = i7;
                this.f20676A = this.f20690w;
                Paint paint = this.f20679l;
                float f6 = this.f20686s;
                float f7 = this.f20687t;
                if (this.f20690w) {
                    iArr = f20675E;
                } else {
                    iArr = f20674D;
                }
                paint.setShader(new SweepGradient(f6, f7, iArr, f20673C));
            }
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        float f6;
        super.drawableStateChanged();
        boolean isPressed = isPressed();
        if (this.f20691x != isPressed) {
            this.f20691x = isPressed;
            a();
            if (isPressed) {
                f6 = 0.92f;
            } else {
                f6 = 1.0f;
            }
            setScaleX(f6);
            setScaleY(f6);
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6 = this.f20688u;
        if (f6 <= 0.0f) {
            return;
        }
        canvas.drawCircle(this.f20686s, this.f20687t, f6, this.f20678k);
        canvas.drawCircle(this.f20686s, this.f20687t, this.f20689v, this.f20679l);
        Drawable drawable = this.f20677B;
        if (drawable != null) {
            drawable.draw(canvas);
        } else {
            canvas.drawPath(this.f20681n, this.f20680m);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0) {
            this.f20686s = i6 * 0.5f;
            this.f20687t = i7 * 0.5f;
            float min = Math.min(i6, i7) * 0.5f * 0.92f;
            this.f20688u = min;
            this.f20689v = Math.max(0.0f, min - (this.f20679l.getStrokeWidth() * 0.5f));
            this.f20680m.setStrokeWidth(Math.max(2.0f, this.f20688u * 0.115f));
            c(i6, i7);
            Path path = this.f20681n;
            path.rewind();
            float f6 = this.f20688u;
            float f7 = 0.34f * f6;
            float f8 = this.f20686s;
            float f9 = (0.42f * f7) + f8;
            float f10 = f6 * 0.72f * 0.5f;
            path.moveTo(f9, this.f20687t - f10);
            path.lineTo(f8 - (f7 * 0.58f), this.f20687t);
            path.lineTo(f9, this.f20687t + f10);
            b();
        }
    }

    public void setDarkMode(boolean z5) {
        int i6;
        int i7;
        if (this.f20690w == z5) {
            return;
        }
        this.f20690w = z5;
        Paint paint = this.f20678k;
        if (z5) {
            i6 = this.f20683p;
        } else {
            i6 = this.f20682o;
        }
        paint.setColor(i6);
        if (z5) {
            i7 = this.f20685r;
        } else {
            i7 = this.f20684q;
        }
        this.f20680m.setColor(i7);
        Drawable drawable = this.f20677B;
        if (drawable != null) {
            drawable.setTint(i7);
        }
        a();
        c(getWidth(), getHeight());
        invalidate();
    }

    public void setIconResource(int i6) {
        int i7;
        Drawable drawable = getContext().getDrawable(i6);
        if (drawable != null) {
            Drawable R5 = i.R(drawable.mutate());
            this.f20677B = R5;
            if (this.f20690w) {
                i7 = this.f20685r;
            } else {
                i7 = this.f20684q;
            }
            R5.setTint(i7);
            b();
        } else {
            this.f20677B = null;
        }
        invalidate();
    }
}
