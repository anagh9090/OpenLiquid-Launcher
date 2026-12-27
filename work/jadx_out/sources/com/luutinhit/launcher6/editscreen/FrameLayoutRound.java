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
import android.widget.FrameLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.g;

/* loaded from: classes.dex */
public class FrameLayoutRound extends FrameLayout {

    /* renamed from: A, reason: collision with root package name */
    public final Path f18105A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f18106B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f18107C;

    /* renamed from: k, reason: collision with root package name */
    public float f18108k;

    /* renamed from: l, reason: collision with root package name */
    public float f18109l;

    /* renamed from: m, reason: collision with root package name */
    public float f18110m;

    /* renamed from: n, reason: collision with root package name */
    public float f18111n;

    /* renamed from: o, reason: collision with root package name */
    public float f18112o;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f18113p;

    /* renamed from: q, reason: collision with root package name */
    public final RectF f18114q;

    /* renamed from: r, reason: collision with root package name */
    public float f18115r;

    /* renamed from: s, reason: collision with root package name */
    public float f18116s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f18117t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f18118u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f18119v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f18120w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f18121x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f18122y;

    /* renamed from: z, reason: collision with root package name */
    public final Path f18123z;

    public FrameLayoutRound(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18108k = 400.0f;
        this.f18109l = 400.0f;
        this.f18110m = -1.0f;
        this.f18111n = 0.0f;
        this.f18112o = 0.0f;
        this.f18114q = new RectF();
        this.f18115r = 0.0f;
        this.f18116s = 0.0f;
        this.f18117t = true;
        this.f18118u = true;
        this.f18119v = false;
        this.f18120w = false;
        this.f18121x = false;
        this.f18122y = true;
        this.f18123z = new Path();
        this.f18105A = new Path();
        c cVar = new c(7, this);
        this.f18106B = true;
        this.f18107C = false;
        int i6 = -2565928;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20314m);
            this.f18110m = obtainStyledAttributes.getDimensionPixelSize(5, -1);
            this.f18121x = obtainStyledAttributes.getBoolean(2, false);
            this.f18122y = obtainStyledAttributes.getBoolean(1, true);
            this.f18117t = obtainStyledAttributes.getBoolean(6, true);
            this.f18118u = obtainStyledAttributes.getBoolean(7, true);
            this.f18119v = obtainStyledAttributes.getBoolean(3, false);
            this.f18120w = obtainStyledAttributes.getBoolean(4, false);
            i6 = obtainStyledAttributes.getColor(0, -2565928);
            obtainStyledAttributes.recycle();
        }
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i6);
        setOutlineProvider(cVar);
        setClipToOutline(true);
        Paint paint2 = new Paint(1);
        this.f18113p = paint2;
        paint2.setColor(1062228048);
    }

    public final void a() {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        Path path = this.f18123z;
        path.reset();
        Path path2 = this.f18105A;
        path2.reset();
        float f14 = this.f18108k;
        if (f14 > 0.0f) {
            float f15 = this.f18109l;
            if (f15 > 0.0f) {
                float min = Math.min(f14, f15) / 2.0f;
                float f16 = this.f18110m;
                if (f16 <= 0.0f) {
                    f16 = C1555b0.h(getContext());
                }
                float f17 = f16;
                float f18 = this.f18108k;
                float f19 = this.f18109l;
                path2.reset();
                float f20 = f18 - 0.0f;
                float f21 = f19 - 0.0f;
                if (f20 <= 0.0f || f21 <= 0.0f) {
                    f6 = 2.0f;
                } else {
                    if (f17 < 0.0f) {
                        f7 = 0.0f;
                    } else {
                        f7 = f17;
                    }
                    float f22 = f20 / 2.0f;
                    float f23 = this.f18111n - f22;
                    float f24 = f21 / 2.0f;
                    float f25 = this.f18112o - f24;
                    float min2 = f7 / Math.min(f22, f24);
                    f6 = 2.0f;
                    float f26 = 1.0f;
                    if (min2 > 0.5f) {
                        f8 = 1.0f - (Math.min(1.0f, (min2 - 0.5f) / 0.4f) * 0.13877845f);
                    } else {
                        f8 = 1.0f;
                    }
                    if (min2 > 0.6f) {
                        f26 = 1.0f + (Math.min(1.0f, (min2 - 0.6f) / 0.3f) * 0.042454004f);
                    }
                    float f27 = f23 + f20;
                    float f28 = f25 + f21;
                    float f29 = f7 / 100.0f;
                    float f30 = f8 * 128.19f * f29;
                    float f31 = 83.62f * f29 * f26;
                    float f32 = 67.45f * f29;
                    float f33 = 51.16f * f29;
                    float f34 = 34.86f * f29;
                    float f35 = 22.07f * f29;
                    float f36 = 13.36f * f29;
                    float f37 = 4.64f * f29;
                    float max = Math.max(f22, f20 - f30);
                    float max2 = Math.max(f24, f21 - f30);
                    float min3 = Math.min(f22, f30);
                    float min4 = Math.min(f24, f30);
                    path2.moveTo(f22 + f23, f25);
                    if (!this.f18118u) {
                        path2.lineTo(f27, f25);
                        f9 = f32;
                        f11 = f27;
                        f10 = f25;
                    } else {
                        path2.lineTo(f23 + max, f25);
                        path2.cubicTo(f27 - f31, f25, f27 - f32, f25 + f37, f27 - f33, f25 + f36);
                        f9 = f32;
                        f10 = f25;
                        path2.cubicTo(f27 - f34, f25 + f35, f27 - f35, f25 + f34, f27 - f36, f25 + f33);
                        path2.cubicTo(f27 - f37, f10 + f9, f27, f10 + f31, f27, f10 + min4);
                        f11 = f27;
                    }
                    if (!this.f18120w) {
                        path2.lineTo(f11, f28);
                        f12 = f28;
                    } else {
                        path2.lineTo(f11, f10 + max2);
                        path2.cubicTo(f11, f28 - f31, f11 - f37, f28 - f9, f11 - f36, f28 - f33);
                        float f38 = f11;
                        path2.cubicTo(f38 - f35, f28 - f34, f38 - f34, f28 - f35, f38 - f33, f28 - f36);
                        path2.cubicTo(f38 - f9, f28 - f37, f38 - f31, f28, f23 + max, f28);
                        f12 = f28;
                    }
                    if (!this.f18119v) {
                        path2.lineTo(f23, f12);
                        f13 = f23;
                    } else {
                        path2.lineTo(f23 + min3, f12);
                        path2.cubicTo(f23 + f31, f12, f23 + f9, f12 - f37, f23 + f33, f12 - f36);
                        float f39 = f12;
                        path2.cubicTo(f23 + f34, f39 - f35, f23 + f35, f39 - f34, f23 + f36, f39 - f33);
                        path2.cubicTo(f23 + f37, f39 - f9, f23, f39 - f31, f23, f10 + max2);
                        f13 = f23;
                    }
                    if (!this.f18117t) {
                        path2.lineTo(f13, f10);
                    } else {
                        path2.lineTo(f13, f10 + min4);
                        path2.cubicTo(f13, f10 + f31, f13 + f37, f10 + f9, f13 + f36, f10 + f33);
                        float f40 = f13;
                        path2.cubicTo(f40 + f35, f10 + f34, f40 + f34, f10 + f35, f40 + f33, f10 + f36);
                        path2.cubicTo(f40 + f9, f10 + f37, f40 + f31, f10, f40 + min3, f10);
                    }
                    path2.close();
                }
                boolean z5 = this.f18121x;
                if (z5 && f17 == this.f18108k / f6) {
                    path.addRoundRect(new RectF(0.0f, 0.0f, this.f18108k, this.f18109l), f17, f17, Path.Direction.CW);
                } else if (!z5 && f17 == min) {
                    path.addRoundRect(new RectF(0.0f, 0.0f, this.f18108k, this.f18109l), f17, f17, Path.Direction.CW);
                } else {
                    path.addPath(path2);
                }
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!this.f18107C) {
            ViewParent parent = getParent();
            if ((parent instanceof LiquidGlassView) && ((LiquidGlassView) parent).B()) {
                this.f18106B = false;
            } else {
                this.f18106B = true;
            }
            this.f18107C = true;
        }
        if (this.f18106B) {
            canvas.clipPath(this.f18123z);
        }
        super.draw(canvas);
    }

    public float getRectHeight() {
        return this.f18109l;
    }

    public float getRectWidth() {
        return this.f18108k;
    }

    public float getRoundRadius() {
        return this.f18110m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18107C = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18107C = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f18122y) {
            canvas.save();
            canvas.translate(this.f18111n - (this.f18108k / 2.0f), this.f18112o - (this.f18109l / 2.0f));
            canvas.translate((this.f18108k / 2.0f) - (this.f18115r / 2.0f), this.f18116s * 2.0f);
            RectF rectF = this.f18114q;
            float f6 = this.f18116s;
            canvas.drawRoundRect(rectF, f6, f6, this.f18113p);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        boolean z5;
        super.onSizeChanged(i6, i7, i8, i9);
        float f6 = i6;
        this.f18108k = f6;
        float f7 = i7;
        this.f18109l = f7;
        this.f18111n = f6 / 2.0f;
        this.f18112o = f7 / 2.0f;
        if (i6 == i7) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f18121x = z5;
        float f8 = f6 / 10.0f;
        this.f18115r = f8;
        float f9 = f8 / 8.0f;
        this.f18116s = f9;
        this.f18114q.set(0.0f, 0.0f, f8, f9);
        a();
    }

    public void setDarkModeBackgroundColor(int i6) {
        setBackgroundColor(i6);
    }

    public void setIsSquare(boolean z5) {
        this.f18121x = z5;
    }

    public void setRectHeight(float f6) {
        if (this.f18109l != f6) {
            this.f18109l = f6;
            a();
            invalidate();
        }
    }

    public void setRectWidth(float f6) {
        if (this.f18108k != f6) {
            this.f18108k = f6;
            a();
            invalidate();
        }
    }

    public void setRoundRadius(float f6) {
        if (this.f18110m != f6) {
            this.f18110m = f6;
            a();
            invalidateOutline();
            invalidate();
        }
    }
}
