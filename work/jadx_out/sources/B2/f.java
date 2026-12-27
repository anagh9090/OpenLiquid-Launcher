package B2;

import I2.A;
import I2.C;
import I2.z;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import t2.C2129c;

/* loaded from: classes.dex */
public final class f extends P2.g implements Drawable.Callback, z {

    /* renamed from: P0, reason: collision with root package name */
    public static final int[] f471P0 = {R.attr.state_enabled};

    /* renamed from: Q0, reason: collision with root package name */
    public static final ShapeDrawable f472Q0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A0, reason: collision with root package name */
    public int f473A0;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f474B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f475C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f476D0;

    /* renamed from: E0, reason: collision with root package name */
    public ColorFilter f477E0;

    /* renamed from: F0, reason: collision with root package name */
    public PorterDuffColorFilter f478F0;

    /* renamed from: G0, reason: collision with root package name */
    public ColorStateList f479G0;

    /* renamed from: H, reason: collision with root package name */
    public ColorStateList f480H;

    /* renamed from: H0, reason: collision with root package name */
    public PorterDuff.Mode f481H0;

    /* renamed from: I, reason: collision with root package name */
    public ColorStateList f482I;

    /* renamed from: I0, reason: collision with root package name */
    public int[] f483I0;

    /* renamed from: J, reason: collision with root package name */
    public float f484J;

    /* renamed from: J0, reason: collision with root package name */
    public ColorStateList f485J0;

    /* renamed from: K, reason: collision with root package name */
    public float f486K;

    /* renamed from: K0, reason: collision with root package name */
    public WeakReference f487K0;

    /* renamed from: L, reason: collision with root package name */
    public ColorStateList f488L;

    /* renamed from: L0, reason: collision with root package name */
    public TextUtils.TruncateAt f489L0;

    /* renamed from: M, reason: collision with root package name */
    public float f490M;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f491M0;

    /* renamed from: N, reason: collision with root package name */
    public ColorStateList f492N;

    /* renamed from: N0, reason: collision with root package name */
    public int f493N0;

    /* renamed from: O, reason: collision with root package name */
    public CharSequence f494O;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f495O0;

    /* renamed from: P, reason: collision with root package name */
    public boolean f496P;

    /* renamed from: Q, reason: collision with root package name */
    public Drawable f497Q;

    /* renamed from: R, reason: collision with root package name */
    public ColorStateList f498R;

    /* renamed from: S, reason: collision with root package name */
    public float f499S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f500T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f501U;

    /* renamed from: V, reason: collision with root package name */
    public Drawable f502V;

    /* renamed from: W, reason: collision with root package name */
    public RippleDrawable f503W;

    /* renamed from: X, reason: collision with root package name */
    public ColorStateList f504X;

    /* renamed from: Y, reason: collision with root package name */
    public float f505Y;

    /* renamed from: Z, reason: collision with root package name */
    public SpannableStringBuilder f506Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f507a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f508b0;

    /* renamed from: c0, reason: collision with root package name */
    public Drawable f509c0;

    /* renamed from: d0, reason: collision with root package name */
    public ColorStateList f510d0;

    /* renamed from: e0, reason: collision with root package name */
    public C2129c f511e0;
    public C2129c f0;

    /* renamed from: g0, reason: collision with root package name */
    public float f512g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f513h0;

    /* renamed from: i0, reason: collision with root package name */
    public float f514i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f515j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f516k0;

    /* renamed from: l0, reason: collision with root package name */
    public float f517l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f518m0;

    /* renamed from: n0, reason: collision with root package name */
    public float f519n0;

    /* renamed from: o0, reason: collision with root package name */
    public final Context f520o0;

    /* renamed from: p0, reason: collision with root package name */
    public final Paint f521p0;

    /* renamed from: q0, reason: collision with root package name */
    public final Paint.FontMetrics f522q0;

    /* renamed from: r0, reason: collision with root package name */
    public final RectF f523r0;

    /* renamed from: s0, reason: collision with root package name */
    public final PointF f524s0;

    /* renamed from: t0, reason: collision with root package name */
    public final Path f525t0;

    /* renamed from: u0, reason: collision with root package name */
    public final A f526u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f527v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f528w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f529x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f530y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f531z0;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.google.android.renderscript.R.attr.chipStyle, com.google.android.renderscript.R.style.Widget_MaterialComponents_Chip_Action);
        this.f486K = -1.0f;
        this.f521p0 = new Paint(1);
        this.f522q0 = new Paint.FontMetrics();
        this.f523r0 = new RectF();
        this.f524s0 = new PointF();
        this.f525t0 = new Path();
        this.f476D0 = 255;
        this.f481H0 = PorterDuff.Mode.SRC_IN;
        this.f487K0 = new WeakReference(null);
        i(context);
        this.f520o0 = context;
        A a6 = new A(this);
        this.f526u0 = a6;
        this.f494O = "";
        a6.f1543a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f471P0;
        setState(iArr);
        if (!Arrays.equals(this.f483I0, iArr)) {
            this.f483I0 = iArr;
            if (T()) {
                w(getState(), iArr);
            }
        }
        this.f491M0 = true;
        f472Q0.setTint(-1);
    }

    public static void U(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean t(ColorStateList colorStateList) {
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public static boolean u(Drawable drawable) {
        if (drawable != null && drawable.isStateful()) {
            return true;
        }
        return false;
    }

    public final void A(boolean z5) {
        if (this.f508b0 != z5) {
            boolean R5 = R();
            this.f508b0 = z5;
            boolean R6 = R();
            if (R5 != R6) {
                if (R6) {
                    o(this.f509c0);
                } else {
                    U(this.f509c0);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void B(float f6) {
        if (this.f486K != f6) {
            this.f486K = f6;
            P2.j e = this.f2426k.f2404a.e();
            e.e = new P2.a(f6);
            e.f2447f = new P2.a(f6);
            e.g = new P2.a(f6);
            e.f2448h = new P2.a(f6);
            setShapeAppearanceModel(e.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f497Q;
        Drawable drawable4 = null;
        if (drawable3 != 0) {
            boolean z5 = drawable3 instanceof I.c;
            drawable2 = drawable3;
            if (z5) {
                drawable2 = ((I.d) ((I.c) drawable3)).f1521p;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float q5 = q();
            if (drawable != null) {
                drawable4 = android.support.v4.media.session.i.R(drawable).mutate();
            }
            this.f497Q = drawable4;
            float q6 = q();
            U(drawable2);
            if (S()) {
                o(this.f497Q);
            }
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void D(float f6) {
        if (this.f499S != f6) {
            float q5 = q();
            this.f499S = f6;
            float q6 = q();
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void E(ColorStateList colorStateList) {
        this.f500T = true;
        if (this.f498R != colorStateList) {
            this.f498R = colorStateList;
            if (S()) {
                this.f497Q.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void F(boolean z5) {
        if (this.f496P != z5) {
            boolean S5 = S();
            this.f496P = z5;
            boolean S6 = S();
            if (S5 != S6) {
                if (S6) {
                    o(this.f497Q);
                } else {
                    U(this.f497Q);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        if (this.f488L != colorStateList) {
            this.f488L = colorStateList;
            if (this.f495O0) {
                P2.f fVar = this.f2426k;
                if (fVar.f2407d != colorStateList) {
                    fVar.f2407d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void H(float f6) {
        if (this.f490M != f6) {
            this.f490M = f6;
            this.f521p0.setStrokeWidth(f6);
            if (this.f495O0) {
                this.f2426k.f2411j = f6;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f502V;
        Drawable drawable4 = null;
        if (drawable3 != 0) {
            boolean z5 = drawable3 instanceof I.c;
            drawable2 = drawable3;
            if (z5) {
                drawable2 = ((I.d) ((I.c) drawable3)).f1521p;
            }
        } else {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float r5 = r();
            if (drawable != null) {
                drawable4 = android.support.v4.media.session.i.R(drawable).mutate();
            }
            this.f502V = drawable4;
            this.f503W = new RippleDrawable(N2.c.a(this.f492N), this.f502V, f472Q0);
            float r6 = r();
            U(drawable2);
            if (T()) {
                o(this.f502V);
            }
            invalidateSelf();
            if (r5 != r6) {
                v();
            }
        }
    }

    public final void J(float f6) {
        if (this.f518m0 != f6) {
            this.f518m0 = f6;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void K(float f6) {
        if (this.f505Y != f6) {
            this.f505Y = f6;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void L(float f6) {
        if (this.f517l0 != f6) {
            this.f517l0 = f6;
            invalidateSelf();
            if (T()) {
                v();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.f504X != colorStateList) {
            this.f504X = colorStateList;
            if (T()) {
                this.f502V.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z5) {
        if (this.f501U != z5) {
            boolean T5 = T();
            this.f501U = z5;
            boolean T6 = T();
            if (T5 != T6) {
                if (T6) {
                    o(this.f502V);
                } else {
                    U(this.f502V);
                }
                invalidateSelf();
                v();
            }
        }
    }

    public final void O(float f6) {
        if (this.f514i0 != f6) {
            float q5 = q();
            this.f514i0 = f6;
            float q6 = q();
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void P(float f6) {
        if (this.f513h0 != f6) {
            float q5 = q();
            this.f513h0 = f6;
            float q6 = q();
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f492N != colorStateList) {
            this.f492N = colorStateList;
            this.f485J0 = null;
            onStateChange(getState());
        }
    }

    public final boolean R() {
        if (this.f508b0 && this.f509c0 != null && this.f474B0) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        if (this.f496P && this.f497Q != null) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        if (this.f501U && this.f502V != null) {
            return true;
        }
        return false;
    }

    @Override // I2.z
    public final void a() {
        v();
        invalidateSelf();
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i6;
        Canvas canvas2;
        int i7;
        boolean z5;
        int i8;
        int saveLayerAlpha;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i6 = this.f476D0) != 0) {
            if (i6 < 255) {
                float f6 = bounds.left;
                float f7 = bounds.top;
                float f8 = bounds.right;
                float f9 = bounds.bottom;
                if (Build.VERSION.SDK_INT > 21) {
                    canvas2 = canvas;
                    saveLayerAlpha = canvas2.saveLayerAlpha(f6, f7, f8, f9, i6);
                } else {
                    canvas2 = canvas;
                    saveLayerAlpha = canvas2.saveLayerAlpha(f6, f7, f8, f9, i6, 31);
                }
                i7 = saveLayerAlpha;
            } else {
                canvas2 = canvas;
                i7 = 0;
            }
            boolean z6 = this.f495O0;
            Paint paint = this.f521p0;
            RectF rectF = this.f523r0;
            if (!z6) {
                paint.setColor(this.f527v0);
                paint.setStyle(Paint.Style.FILL);
                rectF.set(bounds);
                canvas2.drawRoundRect(rectF, s(), s(), paint);
            }
            if (!this.f495O0) {
                paint.setColor(this.f528w0);
                paint.setStyle(Paint.Style.FILL);
                ColorFilter colorFilter = this.f477E0;
                if (colorFilter == null) {
                    colorFilter = this.f478F0;
                }
                paint.setColorFilter(colorFilter);
                rectF.set(bounds);
                canvas2.drawRoundRect(rectF, s(), s(), paint);
            }
            if (this.f495O0) {
                super.draw(canvas);
            }
            if (this.f490M > 0.0f && !this.f495O0) {
                paint.setColor(this.f530y0);
                paint.setStyle(Paint.Style.STROKE);
                if (!this.f495O0) {
                    ColorFilter colorFilter2 = this.f477E0;
                    if (colorFilter2 == null) {
                        colorFilter2 = this.f478F0;
                    }
                    paint.setColorFilter(colorFilter2);
                }
                float f10 = bounds.left;
                float f11 = this.f490M / 2.0f;
                rectF.set(f10 + f11, bounds.top + f11, bounds.right - f11, bounds.bottom - f11);
                float f12 = this.f486K - (this.f490M / 2.0f);
                canvas2.drawRoundRect(rectF, f12, f12, paint);
            }
            paint.setColor(this.f531z0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            if (!this.f495O0) {
                canvas2.drawRoundRect(rectF, s(), s(), paint);
            } else {
                RectF rectF2 = new RectF(bounds);
                Path path = this.f525t0;
                P2.f fVar = this.f2426k;
                this.f2421B.a(fVar.f2404a, fVar.f2410i, rectF2, this.f2420A, path);
                e(canvas2, paint, path, this.f2426k.f2404a, g());
            }
            if (S()) {
                p(bounds, rectF);
                float f13 = rectF.left;
                float f14 = rectF.top;
                canvas2.translate(f13, f14);
                this.f497Q.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
                this.f497Q.draw(canvas2);
                canvas2.translate(-f13, -f14);
            }
            if (R()) {
                p(bounds, rectF);
                float f15 = rectF.left;
                float f16 = rectF.top;
                canvas2.translate(f15, f16);
                this.f509c0.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
                this.f509c0.draw(canvas2);
                canvas2.translate(-f15, -f16);
            }
            if (this.f491M0 && this.f494O != null) {
                PointF pointF = this.f524s0;
                pointF.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                CharSequence charSequence = this.f494O;
                A a6 = this.f526u0;
                if (charSequence != null) {
                    float q5 = q() + this.f512g0 + this.f515j0;
                    if (android.support.v4.media.session.i.p(this) == 0) {
                        pointF.x = bounds.left + q5;
                    } else {
                        pointF.x = bounds.right - q5;
                        align = Paint.Align.RIGHT;
                    }
                    float centerY = bounds.centerY();
                    TextPaint textPaint = a6.f1543a;
                    Paint.FontMetrics fontMetrics = this.f522q0;
                    textPaint.getFontMetrics(fontMetrics);
                    pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
                }
                rectF.setEmpty();
                if (this.f494O != null) {
                    float q6 = q() + this.f512g0 + this.f515j0;
                    float r5 = r() + this.f519n0 + this.f516k0;
                    if (android.support.v4.media.session.i.p(this) == 0) {
                        rectF.left = bounds.left + q6;
                        rectF.right = bounds.right - r5;
                    } else {
                        rectF.left = bounds.left + r5;
                        rectF.right = bounds.right - q6;
                    }
                    rectF.top = bounds.top;
                    rectF.bottom = bounds.bottom;
                }
                M2.d dVar = a6.f1547f;
                TextPaint textPaint2 = a6.f1543a;
                if (dVar != null) {
                    textPaint2.drawableState = getState();
                    a6.f1547f.e(this.f520o0, textPaint2, a6.f1544b);
                }
                textPaint2.setTextAlign(align);
                if (Math.round(a6.a(this.f494O.toString())) > Math.round(rectF.width())) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    int save = canvas2.save();
                    canvas2.clipRect(rectF);
                    i8 = save;
                } else {
                    i8 = 0;
                }
                CharSequence charSequence2 = this.f494O;
                if (z5 && this.f489L0 != null) {
                    charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF.width(), this.f489L0);
                }
                canvas.drawText(charSequence2, 0, charSequence2.length(), pointF.x, pointF.y, textPaint2);
                canvas2 = canvas;
                if (z5) {
                    canvas2.restoreToCount(i8);
                }
            }
            if (T()) {
                rectF.setEmpty();
                if (T()) {
                    float f17 = this.f519n0 + this.f518m0;
                    if (android.support.v4.media.session.i.p(this) == 0) {
                        float f18 = bounds.right - f17;
                        rectF.right = f18;
                        rectF.left = f18 - this.f505Y;
                    } else {
                        float f19 = bounds.left + f17;
                        rectF.left = f19;
                        rectF.right = f19 + this.f505Y;
                    }
                    float exactCenterY = bounds.exactCenterY();
                    float f20 = this.f505Y;
                    float f21 = exactCenterY - (f20 / 2.0f);
                    rectF.top = f21;
                    rectF.bottom = f21 + f20;
                }
                float f22 = rectF.left;
                float f23 = rectF.top;
                canvas2.translate(f22, f23);
                this.f502V.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
                this.f503W.setBounds(this.f502V.getBounds());
                this.f503W.jumpToCurrentState();
                this.f503W.draw(canvas2);
                canvas2.translate(-f22, -f23);
            }
            if (this.f476D0 < 255) {
                canvas2.restoreToCount(i7);
            }
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f476D0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f477E0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f484J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(r() + this.f526u0.a(this.f494O.toString()) + q() + this.f512g0 + this.f515j0 + this.f516k0 + this.f519n0), this.f493N0);
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f495O0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f486K);
            outline2 = outline;
        } else {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f484J, this.f486K);
        }
        outline2.setAlpha(this.f476D0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (!t(this.f480H) && !t(this.f482I) && !t(this.f488L)) {
            M2.d dVar = this.f526u0.f1547f;
            if (dVar == null || (colorStateList = dVar.f2117j) == null || !colorStateList.isStateful()) {
                if ((!this.f508b0 || this.f509c0 == null || !this.f507a0) && !u(this.f497Q) && !u(this.f509c0) && !t(this.f479G0)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void o(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            android.support.v4.media.session.i.J(drawable, android.support.v4.media.session.i.p(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f502V) {
                if (drawable.isStateful()) {
                    drawable.setState(this.f483I0);
                }
                drawable.setTintList(this.f504X);
                return;
            }
            Drawable drawable2 = this.f497Q;
            if (drawable == drawable2 && this.f500T) {
                drawable2.setTintList(this.f498R);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i6) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i6);
        if (S()) {
            onLayoutDirectionChanged |= android.support.v4.media.session.i.J(this.f497Q, i6);
        }
        if (R()) {
            onLayoutDirectionChanged |= android.support.v4.media.session.i.J(this.f509c0, i6);
        }
        if (T()) {
            onLayoutDirectionChanged |= android.support.v4.media.session.i.J(this.f502V, i6);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i6) {
        boolean onLevelChange = super.onLevelChange(i6);
        if (S()) {
            onLevelChange |= this.f497Q.setLevel(i6);
        }
        if (R()) {
            onLevelChange |= this.f509c0.setLevel(i6);
        }
        if (T()) {
            onLevelChange |= this.f502V.setLevel(i6);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // P2.g, android.graphics.drawable.Drawable, I2.z
    public final boolean onStateChange(int[] iArr) {
        if (this.f495O0) {
            super.onStateChange(iArr);
        }
        return w(iArr, this.f483I0);
    }

    public final void p(Rect rect, RectF rectF) {
        Drawable drawable;
        Drawable drawable2;
        rectF.setEmpty();
        if (!S() && !R()) {
            return;
        }
        float f6 = this.f512g0 + this.f513h0;
        if (this.f474B0) {
            drawable = this.f509c0;
        } else {
            drawable = this.f497Q;
        }
        float f7 = this.f499S;
        if (f7 <= 0.0f && drawable != null) {
            f7 = drawable.getIntrinsicWidth();
        }
        if (android.support.v4.media.session.i.p(this) == 0) {
            float f8 = rect.left + f6;
            rectF.left = f8;
            rectF.right = f8 + f7;
        } else {
            float f9 = rect.right - f6;
            rectF.right = f9;
            rectF.left = f9 - f7;
        }
        if (this.f474B0) {
            drawable2 = this.f509c0;
        } else {
            drawable2 = this.f497Q;
        }
        float f10 = this.f499S;
        if (f10 <= 0.0f && drawable2 != null) {
            f10 = (float) Math.ceil(C.d(this.f520o0, 24));
            if (drawable2.getIntrinsicHeight() <= f10) {
                f10 = drawable2.getIntrinsicHeight();
            }
        }
        float exactCenterY = rect.exactCenterY() - (f10 / 2.0f);
        rectF.top = exactCenterY;
        rectF.bottom = exactCenterY + f10;
    }

    public final float q() {
        Drawable drawable;
        if (!S() && !R()) {
            return 0.0f;
        }
        float f6 = this.f513h0;
        if (this.f474B0) {
            drawable = this.f509c0;
        } else {
            drawable = this.f497Q;
        }
        float f7 = this.f499S;
        if (f7 <= 0.0f && drawable != null) {
            f7 = drawable.getIntrinsicWidth();
        }
        return f7 + f6 + this.f514i0;
    }

    public final float r() {
        if (T()) {
            return this.f517l0 + this.f505Y + this.f518m0;
        }
        return 0.0f;
    }

    public final float s() {
        if (this.f495O0) {
            return this.f2426k.f2404a.e.a(g());
        }
        return this.f486K;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        if (this.f476D0 != i6) {
            this.f476D0 = i6;
            invalidateSelf();
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f477E0 != colorFilter) {
            this.f477E0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f479G0 != colorStateList) {
            this.f479G0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // P2.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (this.f481H0 != mode) {
            this.f481H0 = mode;
            ColorStateList colorStateList = this.f479G0;
            if (colorStateList != null && mode != null) {
                porterDuffColorFilter = new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            } else {
                porterDuffColorFilter = null;
            }
            this.f478F0 = porterDuffColorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (S()) {
            visible |= this.f497Q.setVisible(z5, z6);
        }
        if (R()) {
            visible |= this.f509c0.setVisible(z5, z6);
        }
        if (T()) {
            visible |= this.f502V.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v() {
        e eVar = (e) this.f487K0.get();
        if (eVar != null) {
            Chip chip = (Chip) eVar;
            chip.c(chip.f16136A);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(int[] iArr, int[] iArr2) {
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        boolean z7;
        boolean z8;
        ColorStateList colorStateList;
        int i11;
        PorterDuffColorFilter porterDuffColorFilter;
        ColorStateList colorStateList2;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList3 = this.f480H;
        if (colorStateList3 != null) {
            i6 = colorStateList3.getColorForState(iArr, this.f527v0);
        } else {
            i6 = 0;
        }
        int c6 = c(i6);
        boolean z9 = true;
        if (this.f527v0 != c6) {
            this.f527v0 = c6;
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.f482I;
        if (colorStateList4 != null) {
            i7 = colorStateList4.getColorForState(iArr, this.f528w0);
        } else {
            i7 = 0;
        }
        int c7 = c(i7);
        if (this.f528w0 != c7) {
            this.f528w0 = c7;
            onStateChange = true;
        }
        int g = H.a.g(c7, c6);
        if (this.f529x0 != g) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f2426k.f2406c == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 | z6) {
            this.f529x0 = g;
            k(ColorStateList.valueOf(g));
            onStateChange = true;
        }
        ColorStateList colorStateList5 = this.f488L;
        if (colorStateList5 != null) {
            i8 = colorStateList5.getColorForState(iArr, this.f530y0);
        } else {
            i8 = 0;
        }
        if (this.f530y0 != i8) {
            this.f530y0 = i8;
            onStateChange = true;
        }
        if (this.f485J0 != null && N2.c.b(iArr)) {
            i9 = this.f485J0.getColorForState(iArr, this.f531z0);
        } else {
            i9 = 0;
        }
        if (this.f531z0 != i9) {
            this.f531z0 = i9;
        }
        M2.d dVar = this.f526u0.f1547f;
        if (dVar != null && (colorStateList2 = dVar.f2117j) != null) {
            i10 = colorStateList2.getColorForState(iArr, this.f473A0);
        } else {
            i10 = 0;
        }
        if (this.f473A0 != i10) {
            this.f473A0 = i10;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            int length = state.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (state[i12] == 16842912) {
                    if (this.f507a0) {
                        z7 = true;
                    }
                } else {
                    i12++;
                }
            }
        }
        z7 = false;
        if (this.f474B0 != z7 && this.f509c0 != null) {
            float q5 = q();
            this.f474B0 = z7;
            if (q5 != q()) {
                onStateChange = true;
                z8 = true;
                colorStateList = this.f479G0;
                if (colorStateList == null) {
                    i11 = colorStateList.getColorForState(iArr, this.f475C0);
                } else {
                    i11 = 0;
                }
                if (this.f475C0 == i11) {
                    this.f475C0 = i11;
                    ColorStateList colorStateList6 = this.f479G0;
                    PorterDuff.Mode mode = this.f481H0;
                    if (colorStateList6 != null && mode != null) {
                        porterDuffColorFilter = new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
                    } else {
                        porterDuffColorFilter = null;
                    }
                    this.f478F0 = porterDuffColorFilter;
                } else {
                    z9 = onStateChange;
                }
                if (u(this.f497Q)) {
                    z9 |= this.f497Q.setState(iArr);
                }
                if (u(this.f509c0)) {
                    z9 |= this.f509c0.setState(iArr);
                }
                if (u(this.f502V)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z9 |= this.f502V.setState(iArr3);
                }
                if (u(this.f503W)) {
                    z9 |= this.f503W.setState(iArr2);
                }
                if (z9) {
                    invalidateSelf();
                }
                if (z8) {
                    v();
                }
                return z9;
            }
            onStateChange = true;
        }
        z8 = false;
        colorStateList = this.f479G0;
        if (colorStateList == null) {
        }
        if (this.f475C0 == i11) {
        }
        if (u(this.f497Q)) {
        }
        if (u(this.f509c0)) {
        }
        if (u(this.f502V)) {
        }
        if (u(this.f503W)) {
        }
        if (z9) {
        }
        if (z8) {
        }
        return z9;
    }

    public final void x(boolean z5) {
        if (this.f507a0 != z5) {
            this.f507a0 = z5;
            float q5 = q();
            if (!z5 && this.f474B0) {
                this.f474B0 = false;
            }
            float q6 = q();
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void y(Drawable drawable) {
        if (this.f509c0 != drawable) {
            float q5 = q();
            this.f509c0 = drawable;
            float q6 = q();
            U(this.f509c0);
            o(this.f509c0);
            invalidateSelf();
            if (q5 != q6) {
                v();
            }
        }
    }

    public final void z(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f510d0 != colorStateList) {
            this.f510d0 = colorStateList;
            if (this.f508b0 && (drawable = this.f509c0) != null && this.f507a0) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }
}
