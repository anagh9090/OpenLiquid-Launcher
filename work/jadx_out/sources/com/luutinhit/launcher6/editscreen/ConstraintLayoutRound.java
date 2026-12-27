package com.luutinhit.launcher6.editscreen;

import B2.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.g;
import w3.A;
import w3.f0;

/* loaded from: classes.dex */
public class ConstraintLayoutRound extends ConstraintLayout {

    /* renamed from: A, reason: collision with root package name */
    public boolean f18021A;

    /* renamed from: k, reason: collision with root package name */
    public float f18022k;

    /* renamed from: l, reason: collision with root package name */
    public float f18023l;

    /* renamed from: m, reason: collision with root package name */
    public float f18024m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f18025n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f18026o;

    /* renamed from: p, reason: collision with root package name */
    public float f18027p;

    /* renamed from: q, reason: collision with root package name */
    public float f18028q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f18029r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f18030s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f18031t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f18032u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f18033v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f18034w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18035x;

    /* renamed from: y, reason: collision with root package name */
    public A f18036y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f18037z;

    public ConstraintLayoutRound(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18022k = 0.0f;
        this.f18023l = 0.0f;
        this.f18024m = -1.0f;
        this.f18026o = new RectF();
        this.f18027p = 0.0f;
        this.f18028q = 0.0f;
        this.f18029r = true;
        this.f18030s = true;
        this.f18031t = true;
        this.f18032u = true;
        this.f18033v = false;
        this.f18034w = new Path();
        this.f18035x = false;
        c cVar = new c(5, this);
        this.f18037z = true;
        this.f18021A = false;
        int i6 = -2565928;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20309h);
            this.f18024m = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            obtainStyledAttributes.getBoolean(2, false);
            this.f18033v = obtainStyledAttributes.getBoolean(1, false);
            this.f18029r = obtainStyledAttributes.getBoolean(6, true);
            this.f18030s = obtainStyledAttributes.getBoolean(7, true);
            this.f18031t = obtainStyledAttributes.getBoolean(3, true);
            this.f18032u = obtainStyledAttributes.getBoolean(4, true);
            i6 = obtainStyledAttributes.getColor(0, -2565928);
            obtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
        setBackgroundColor(i6);
        setOutlineProvider(cVar);
        setClipToOutline(true);
        Paint paint = new Paint(1);
        this.f18025n = paint;
        paint.setColor(1062228048);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        A a6;
        if (!this.f18021A) {
            if (this.f18033v && getClipToOutline()) {
                this.f18037z = false;
            } else {
                ViewParent parent = getParent();
                if ((parent instanceof LiquidGlassView) && ((LiquidGlassView) parent).B()) {
                    this.f18037z = false;
                } else {
                    this.f18037z = true;
                }
            }
            this.f18021A = true;
        }
        if (this.f18037z) {
            canvas.clipPath(this.f18034w);
        }
        super.draw(canvas);
        if (this.f18035x && (a6 = this.f18036y) != null) {
            a6.a(canvas);
        }
    }

    public float getRectHeight() {
        return this.f18023l;
    }

    public float getRectWidth() {
        return this.f18022k;
    }

    public float getRoundRadius() {
        return this.f18024m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18021A = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18021A = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f18033v) {
            canvas.save();
            canvas.translate((this.f18022k / 2.0f) - (this.f18027p / 2.0f), this.f18028q * 2.0f);
            RectF rectF = this.f18026o;
            float f6 = this.f18028q;
            canvas.drawRoundRect(rectF, f6, f6, this.f18025n);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6;
        this.f18022k = f6;
        this.f18023l = i7;
        float f7 = f6 / 10.0f;
        this.f18027p = f7;
        float f8 = f7 / 8.0f;
        this.f18028q = f8;
        this.f18026o.set(0.0f, 0.0f, f7, f8);
        w();
    }

    public void setDarkModeBackgroundColor(int i6) {
        setBackgroundColor(i6);
    }

    public void setGlassEdgeEnabled(boolean z5) {
        float f6;
        float f7;
        float f8;
        float f9;
        if (this.f18035x == z5) {
            return;
        }
        this.f18035x = z5;
        if (z5) {
            if (this.f18036y == null) {
                this.f18036y = new A(getContext());
            }
            if (this.f18022k > 0.0f && this.f18023l > 0.0f) {
                float f10 = this.f18024m;
                if (f10 <= 0.0f) {
                    f10 = C1555b0.h(getContext());
                }
                A a6 = this.f18036y;
                int round = Math.round(this.f18022k);
                int round2 = Math.round(this.f18023l);
                if (this.f18029r) {
                    f6 = f10;
                } else {
                    f6 = 0.0f;
                }
                if (this.f18030s) {
                    f7 = f10;
                } else {
                    f7 = 0.0f;
                }
                if (this.f18032u) {
                    f8 = f10;
                } else {
                    f8 = 0.0f;
                }
                if (this.f18031t) {
                    f9 = f10;
                } else {
                    f9 = 0.0f;
                }
                a6.b(f6, f7, f8, f9, round, round2);
            }
        }
        invalidate();
    }

    public void setIsSquare(boolean z5) {
    }

    public void setRectHeight(float f6) {
        if (this.f18023l != f6) {
            this.f18023l = f6;
            w();
            invalidate();
        }
    }

    public void setRectWidth(float f6) {
        if (this.f18022k != f6) {
            this.f18022k = f6;
            w();
            invalidate();
        }
    }

    public void setRoundRadius(float f6) {
        if (this.f18024m != f6) {
            this.f18024m = f6;
            w();
            invalidateOutline();
            invalidate();
        }
    }

    public final void w() {
        float f6;
        float f7;
        float f8;
        float f9;
        Path path = this.f18034w;
        path.reset();
        if (this.f18022k > 0.0f && this.f18023l > 0.0f) {
            float f10 = this.f18024m;
            if (f10 <= 0.0f) {
                f10 = C1555b0.h(getContext());
            }
            if (this.f18029r) {
                f6 = f10;
            } else {
                f6 = 0.0f;
            }
            if (this.f18030s) {
                f7 = f10;
            } else {
                f7 = 0.0f;
            }
            if (this.f18032u) {
                f8 = f10;
            } else {
                f8 = 0.0f;
            }
            if (this.f18031t) {
                f9 = f10;
            } else {
                f9 = 0.0f;
            }
            float f11 = f9;
            float f12 = f8;
            float f13 = f7;
            float f14 = f6;
            path.set(f0.c(this.f18022k, this.f18023l, f14, f13, f12, f11));
            A a6 = this.f18036y;
            if (a6 != null) {
                a6.b(f14, f13, f12, f11, Math.round(this.f18022k), Math.round(this.f18023l));
            }
        }
    }
}
