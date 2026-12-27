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
import android.widget.LinearLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.g;
import w3.A;
import w3.f0;

/* loaded from: classes.dex */
public class LinearLayoutRound extends LinearLayout {

    /* renamed from: A, reason: collision with root package name */
    public boolean f18124A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f18125B;

    /* renamed from: k, reason: collision with root package name */
    public float f18126k;

    /* renamed from: l, reason: collision with root package name */
    public float f18127l;

    /* renamed from: m, reason: collision with root package name */
    public float f18128m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f18129n;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f18130o;

    /* renamed from: p, reason: collision with root package name */
    public float f18131p;

    /* renamed from: q, reason: collision with root package name */
    public float f18132q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f18133r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f18134s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f18135t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f18136u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f18137v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f18138w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18139x;

    /* renamed from: y, reason: collision with root package name */
    public A f18140y;

    /* renamed from: z, reason: collision with root package name */
    public final c f18141z;

    public LinearLayoutRound(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18126k = 0.0f;
        this.f18127l = 0.0f;
        this.f18128m = -1.0f;
        this.f18130o = new RectF();
        this.f18131p = 0.0f;
        this.f18132q = 0.0f;
        this.f18133r = true;
        this.f18134s = true;
        this.f18135t = true;
        this.f18136u = true;
        this.f18137v = false;
        this.f18138w = new Path();
        this.f18139x = false;
        c cVar = new c(8, this);
        this.f18141z = cVar;
        this.f18124A = true;
        this.f18125B = false;
        int i6 = -2565928;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20317p);
            this.f18128m = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            obtainStyledAttributes.getBoolean(2, false);
            this.f18137v = obtainStyledAttributes.getBoolean(1, false);
            this.f18133r = obtainStyledAttributes.getBoolean(6, true);
            this.f18134s = obtainStyledAttributes.getBoolean(7, true);
            this.f18135t = obtainStyledAttributes.getBoolean(3, true);
            this.f18136u = obtainStyledAttributes.getBoolean(4, true);
            i6 = obtainStyledAttributes.getColor(0, -2565928);
            obtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
        setBackgroundColor(i6);
        setOutlineProvider(cVar);
        setClipToOutline(true);
        Paint paint = new Paint(1);
        this.f18129n = paint;
        paint.setColor(1062228048);
    }

    public final void a() {
        float f6;
        float f7;
        float f8;
        float f9;
        Path path = this.f18138w;
        path.reset();
        if (this.f18126k > 0.0f && this.f18127l > 0.0f) {
            float f10 = this.f18128m;
            if (f10 <= 0.0f) {
                f10 = C1555b0.h(getContext());
            }
            if (this.f18133r) {
                f6 = f10;
            } else {
                f6 = 0.0f;
            }
            if (this.f18134s) {
                f7 = f10;
            } else {
                f7 = 0.0f;
            }
            if (this.f18136u) {
                f8 = f10;
            } else {
                f8 = 0.0f;
            }
            if (this.f18135t) {
                f9 = f10;
            } else {
                f9 = 0.0f;
            }
            float f11 = f9;
            float f12 = f8;
            float f13 = f7;
            float f14 = f6;
            path.set(f0.c(this.f18126k, this.f18127l, f14, f13, f12, f11));
            A a6 = this.f18140y;
            if (a6 != null) {
                a6.b(f14, f13, f12, f11, Math.round(this.f18126k), Math.round(this.f18127l));
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        A a6;
        if (!this.f18125B) {
            if (this.f18137v && getClipToOutline()) {
                this.f18124A = false;
            } else {
                ViewParent parent = getParent();
                if ((parent instanceof LiquidGlassView) && ((LiquidGlassView) parent).B()) {
                    this.f18124A = false;
                } else {
                    this.f18124A = true;
                }
            }
            this.f18125B = true;
        }
        if (this.f18124A) {
            canvas.clipPath(this.f18138w);
        }
        super.draw(canvas);
        if (this.f18139x && (a6 = this.f18140y) != null) {
            a6.a(canvas);
        }
    }

    public float getRectHeight() {
        return this.f18127l;
    }

    public float getRectWidth() {
        return this.f18126k;
    }

    public float getRoundRadius() {
        return this.f18128m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18125B = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18125B = false;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f18137v) {
            canvas.save();
            canvas.translate((this.f18126k / 2.0f) - (this.f18131p / 2.0f), this.f18132q * 2.0f);
            RectF rectF = this.f18130o;
            float f6 = this.f18132q;
            canvas.drawRoundRect(rectF, f6, f6, this.f18129n);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6;
        this.f18126k = f6;
        this.f18127l = i7;
        float f7 = f6 / 10.0f;
        this.f18131p = f7;
        float f8 = f7 / 8.0f;
        this.f18132q = f8;
        this.f18130o.set(0.0f, 0.0f, f7, f8);
        a();
        if (getClipToOutline()) {
            setOutlineProvider(this.f18141z);
        }
    }

    public void setDarkModeBackgroundColor(int i6) {
        setBackgroundColor(i6);
    }

    public void setDarkModeTransparentBackground(boolean z5) {
        int i6;
        if (z5) {
            i6 = -1726211044;
        } else {
            i6 = -1713447202;
        }
        setBackgroundColor(i6);
        invalidate();
    }

    public void setGlassEdgeEnabled(boolean z5) {
        float f6;
        float f7;
        float f8;
        float f9;
        if (this.f18139x == z5) {
            return;
        }
        this.f18139x = z5;
        if (z5) {
            if (this.f18140y == null) {
                this.f18140y = new A(getContext());
            }
            if (this.f18126k > 0.0f && this.f18127l > 0.0f) {
                float f10 = this.f18128m;
                if (f10 <= 0.0f) {
                    f10 = C1555b0.h(getContext());
                }
                A a6 = this.f18140y;
                int round = Math.round(this.f18126k);
                int round2 = Math.round(this.f18127l);
                if (this.f18133r) {
                    f6 = f10;
                } else {
                    f6 = 0.0f;
                }
                if (this.f18134s) {
                    f7 = f10;
                } else {
                    f7 = 0.0f;
                }
                if (this.f18136u) {
                    f8 = f10;
                } else {
                    f8 = 0.0f;
                }
                if (this.f18135t) {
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
        if (this.f18127l != f6) {
            this.f18127l = f6;
            a();
            invalidate();
        }
    }

    public void setRectWidth(float f6) {
        if (this.f18126k != f6) {
            this.f18126k = f6;
            a();
            invalidate();
        }
    }

    public void setRoundRadius(float f6) {
        if (this.f18128m != f6) {
            this.f18128m = f6;
            a();
            invalidateOutline();
            invalidate();
        }
    }
}
