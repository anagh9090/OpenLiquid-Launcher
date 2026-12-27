package com.luutinhit.launcherios.customui;

import I3.e;
import I3.f;
import I3.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.editscreen.CustomizeGlassCardView;
import com.luutinhit.launcher6.editscreen.SlidingUpCustomizeColorIconStyle;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import java.util.ArrayList;
import java.util.List;
import n3.m;
import w3.M;

/* loaded from: classes.dex */
public class ColorSeekBar extends View {

    /* renamed from: A, reason: collision with root package name */
    public int f20213A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f20214B;

    /* renamed from: C, reason: collision with root package name */
    public final Paint f20215C;

    /* renamed from: D, reason: collision with root package name */
    public final Paint f20216D;

    /* renamed from: E, reason: collision with root package name */
    public final Paint f20217E;

    /* renamed from: F, reason: collision with root package name */
    public final Paint f20218F;

    /* renamed from: G, reason: collision with root package name */
    public final Paint f20219G;

    /* renamed from: H, reason: collision with root package name */
    public final Paint f20220H;

    /* renamed from: I, reason: collision with root package name */
    public final Paint f20221I;

    /* renamed from: J, reason: collision with root package name */
    public int f20222J;

    /* renamed from: K, reason: collision with root package name */
    public int f20223K;

    /* renamed from: L, reason: collision with root package name */
    public int f20224L;

    /* renamed from: M, reason: collision with root package name */
    public int f20225M;

    /* renamed from: N, reason: collision with root package name */
    public int f20226N;

    /* renamed from: O, reason: collision with root package name */
    public int f20227O;

    /* renamed from: P, reason: collision with root package name */
    public final ArrayList f20228P;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f20229Q;

    /* renamed from: R, reason: collision with root package name */
    public int f20230R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f20231S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f20232T;

    /* renamed from: U, reason: collision with root package name */
    public int f20233U;

    /* renamed from: V, reason: collision with root package name */
    public int f20234V;

    /* renamed from: W, reason: collision with root package name */
    public int f20235W;

    /* renamed from: a0, reason: collision with root package name */
    public int f20236a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f20237b0;

    /* renamed from: k, reason: collision with root package name */
    public int f20238k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f20239l;

    /* renamed from: m, reason: collision with root package name */
    public e f20240m;

    /* renamed from: n, reason: collision with root package name */
    public g f20241n;

    /* renamed from: o, reason: collision with root package name */
    public Context f20242o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f20243p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f20244q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f20245r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20246s;

    /* renamed from: t, reason: collision with root package name */
    public final RectF f20247t;

    /* renamed from: u, reason: collision with root package name */
    public final RectF f20248u;

    /* renamed from: v, reason: collision with root package name */
    public int f20249v;

    /* renamed from: w, reason: collision with root package name */
    public float f20250w;

    /* renamed from: x, reason: collision with root package name */
    public float f20251x;

    /* renamed from: y, reason: collision with root package name */
    public int f20252y;

    /* renamed from: z, reason: collision with root package name */
    public int f20253z;

    public ColorSeekBar(ThemeStudioActivity themeStudioActivity) {
        super(themeStudioActivity);
        this.f20238k = 0;
        this.f20239l = new int[]{-2069387, -1730458, -1720197, -7617670, -10566985, -10508056, -8483616, -5210904, -2067804, -2069387};
        this.f20243p = false;
        this.f20244q = false;
        this.f20245r = false;
        this.f20246s = false;
        this.f20247t = new RectF();
        this.f20248u = new RectF();
        this.f20213A = 0;
        this.f20214B = false;
        this.f20215C = new Paint(1);
        this.f20216D = new Paint(1);
        this.f20217E = new Paint(1);
        this.f20218F = new Paint(1);
        this.f20219G = new Paint(1);
        this.f20220H = new Paint(1);
        this.f20221I = new Paint(1);
        this.f20225M = 256;
        this.f20226N = 0;
        this.f20227O = 0;
        this.f20228P = new ArrayList();
        this.f20229Q = new int[2];
        this.f20230R = -1;
        this.f20231S = false;
        this.f20232T = true;
        this.f20233U = -1;
        this.f20234V = -10508056;
        this.f20235W = -1;
        this.f20236a0 = 0;
        this.f20237b0 = -10508056;
        e(themeStudioActivity, null);
    }

    public static int b(int i6, int i7) {
        return Math.max(0, Math.min(i7, i6));
    }

    public static int g(int i6, float f6, int i7) {
        return Math.round(f6 * (i7 - i6)) + i6;
    }

    public final void a() {
        if (this.f20224L >= 1) {
            ArrayList arrayList = this.f20228P;
            arrayList.clear();
            int i6 = 0;
            while (true) {
                int i7 = this.f20225M;
                if (i6 <= i7) {
                    arrayList.add(Integer.valueOf(h(i6 / i7)));
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    public final int c(float f6) {
        return (int) ((f6 * this.f20242o.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int[] d(int i6) {
        int i7 = 0;
        if (isInEditMode()) {
            String[] stringArray = this.f20242o.getResources().getStringArray(i6);
            int[] iArr = new int[stringArray.length];
            while (i7 < stringArray.length) {
                iArr[i7] = Color.parseColor(stringArray[i7]);
                i7++;
            }
            return iArr;
        }
        TypedArray obtainTypedArray = this.f20242o.getResources().obtainTypedArray(i6);
        int[] iArr2 = new int[obtainTypedArray.length()];
        while (i7 < obtainTypedArray.length()) {
            iArr2[i7] = obtainTypedArray.getColor(i7, -16777216);
            i7++;
        }
        obtainTypedArray.recycle();
        return iArr2;
    }

    public final void e(Context context, AttributeSet attributeSet) {
        this.f20242o = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.g, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(5, 0);
        this.f20225M = Math.max(1, obtainStyledAttributes.getInteger(7, 256));
        this.f20226N = b(obtainStyledAttributes.getInteger(4, 0), this.f20225M);
        this.f20227O = b(obtainStyledAttributes.getInteger(0, 0), 255);
        this.f20244q = obtainStyledAttributes.getBoolean(6, false);
        this.f20243p = obtainStyledAttributes.getBoolean(8, false);
        this.f20238k = obtainStyledAttributes.getColor(3, 0);
        this.f20252y = (int) obtainStyledAttributes.getDimension(1, c(20.0f));
        this.f20249v = (int) obtainStyledAttributes.getDimension(9, c(26.0f));
        this.f20253z = (int) obtainStyledAttributes.getDimension(2, c(14.0f));
        obtainStyledAttributes.recycle();
        if (resourceId != 0) {
            this.f20239l = d(resourceId);
        }
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f20220H;
        paint.setStyle(style);
        paint.setColor(805306368);
        Paint.Style style2 = Paint.Style.STROKE;
        Paint paint2 = this.f20221I;
        paint2.setStyle(style2);
        paint2.setStrokeWidth(Math.max(1.0f, c(0.5f)));
        paint2.setColor(687865855);
        setBackgroundColor(this.f20238k);
    }

    public final boolean f(RectF rectF, float f6, float f7) {
        if (rectF != null && !rectF.isEmpty()) {
            float c6 = this.f20250w + c(12.0f);
            float c7 = this.f20250w + c(8.0f);
            if (rectF.left - c6 <= f6 && f6 <= rectF.right + c6 && rectF.top - c7 <= f7 && f7 <= rectF.bottom + c7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int getAlphaBarPosition() {
        return this.f20227O;
    }

    public int getColor() {
        k();
        return this.f20234V;
    }

    public int getColorBarPosition() {
        return this.f20226N;
    }

    public int getColorWhite() {
        k();
        if (this.f20243p) {
            return this.f20237b0;
        }
        return this.f20234V;
    }

    public List<Integer> getColors() {
        return this.f20228P;
    }

    public int getMaxValue() {
        return this.f20225M;
    }

    public final int h(float f6) {
        int[] iArr = this.f20239l;
        if (iArr != null && iArr.length != 0) {
            if (f6 > 0.0f && iArr.length != 1) {
                if (f6 >= 1.0f) {
                    return iArr[iArr.length - 1];
                }
                float length = f6 * (iArr.length - 1);
                int i6 = (int) length;
                float f7 = length - i6;
                int i7 = iArr[i6];
                int i8 = iArr[i6 + 1];
                return Color.rgb(g(Color.red(i7), f7, Color.red(i8)), g(Color.green(i7), f7, Color.green(i8)), g(Color.blue(i7), f7, Color.blue(i8)));
            }
            return iArr[0];
        }
        return -10508056;
    }

    public final void i(int i6, int i7) {
        int i8;
        boolean z5 = this.f20244q;
        if (z5) {
            i8 = i7;
        } else {
            i8 = i6;
        }
        if (!z5) {
            i6 = i7;
        }
        if (i8 > 0 && i6 > 0) {
            this.f20250w = Math.max(this.f20249v, this.f20252y) / 2.0f;
            this.f20251x = Math.max(c(2.5f), this.f20250w * 0.22f);
            int ceil = (int) Math.ceil(this.f20250w + r14 + c(2.0f));
            this.f20222J = getPaddingLeft() + ceil;
            int paddingRight = (i8 - getPaddingRight()) - ceil;
            this.f20223K = paddingRight;
            this.f20224L = Math.max(1, paddingRight - this.f20222J);
            int paddingTop = (i6 - getPaddingTop()) - getPaddingBottom();
            boolean z6 = this.f20243p;
            RectF rectF = this.f20248u;
            RectF rectF2 = this.f20247t;
            if (z6) {
                int max = Math.max(this.f20249v, this.f20252y);
                int i9 = (max * 2) + this.f20253z;
                float max2 = Math.max(0.0f, (paddingTop - i9) * 0.5f) + getPaddingTop();
                float f6 = (max - r2) * 0.5f;
                float f7 = f6 + max2;
                float f8 = max2 + max + this.f20253z + f6;
                rectF2.set(this.f20222J, f7, this.f20223K, this.f20252y + f7);
                rectF.set(this.f20222J, f8, this.f20223K, this.f20252y + f8);
            } else {
                float max3 = Math.max(0.0f, (paddingTop - this.f20252y) * 0.5f) + getPaddingTop();
                rectF2.set(this.f20222J, max3, this.f20223K, this.f20252y + max3);
                rectF.setEmpty();
            }
            this.f20215C.setShader(new LinearGradient(rectF2.left, 0.0f, rectF2.right, 0.0f, this.f20239l, (float[]) null, Shader.TileMode.CLAMP));
            Paint paint = this.f20219G;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f20251x);
            paint.setColor(-1);
            paint.setStrokeCap(Paint.Cap.ROUND);
            this.f20214B = false;
            this.f20233U = -1;
            this.f20235W = -1;
            a();
            k();
        }
    }

    public final void j(int i6, int i7) {
        this.f20226N = b(i6, this.f20225M);
        this.f20227O = b(i7, 255);
        this.f20233U = -1;
        this.f20235W = -1;
        k();
        invalidate();
    }

    public final void k() {
        int h6;
        int i6 = this.f20233U;
        int i7 = this.f20226N;
        int[] iArr = this.f20229Q;
        if (i6 != i7) {
            if (i7 >= 0) {
                ArrayList arrayList = this.f20228P;
                if (i7 < arrayList.size()) {
                    h6 = ((Integer) arrayList.get(i7)).intValue();
                    this.f20234V = h6;
                    iArr[0] = h6;
                    iArr[1] = -2301722;
                    this.f20233U = this.f20226N;
                }
            }
            h6 = h(b(i7, this.f20225M) / this.f20225M);
            this.f20234V = h6;
            iArr[0] = h6;
            iArr[1] = -2301722;
            this.f20233U = this.f20226N;
        }
        if (this.f20235W == this.f20227O && this.f20236a0 == this.f20234V) {
            return;
        }
        float b2 = b(r1, 255) / 255.0f;
        int i8 = iArr[0];
        int i9 = iArr[1];
        this.f20237b0 = Color.rgb(g(Color.red(i8), b2, Color.red(i9)), g(Color.green(i8), b2, Color.green(i9)), g(Color.blue(i8), b2, Color.blue(i9)));
        this.f20235W = this.f20227O;
        this.f20236a0 = this.f20234V;
    }

    public final void l(float f6) {
        int b2 = b(Math.round(((f6 - this.f20222J) / this.f20224L) * 255.0f), 255);
        if (b2 != this.f20227O) {
            this.f20227O = b2;
            k();
            performHapticFeedback(4);
            e eVar = this.f20240m;
            if (eVar != null) {
                eVar.d(this.f20226N, this.f20227O, getColorWhite());
            }
        }
        invalidate();
    }

    public final void m(float f6) {
        int b2 = b(Math.round(((f6 - this.f20222J) / this.f20224L) * this.f20225M), this.f20225M);
        if (b2 != this.f20226N) {
            this.f20226N = b2;
            k();
            performHapticFeedback(4);
            e eVar = this.f20240m;
            if (eVar != null) {
                eVar.d(this.f20226N, this.f20227O, getColorWhite());
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f6;
        if (this.f20224L >= 1) {
            RectF rectF = this.f20247t;
            if (!rectF.isEmpty()) {
                float f7 = 1.0f;
                if (this.f20244q) {
                    canvas.save();
                    canvas.rotate(-90.0f);
                    canvas.translate(-getHeight(), 0.0f);
                    canvas.scale(-1.0f, 1.0f, getHeight() / 2.0f, getWidth() / 2.0f);
                }
                int i6 = this.f20238k;
                if (i6 != 0) {
                    canvas.drawColor(i6);
                }
                k();
                float f8 = this.f20252y * 0.5f;
                canvas.drawRoundRect(rectF, f8, f8, this.f20215C);
                Paint paint = this.f20221I;
                canvas.drawRoundRect(rectF, f8, f8, paint);
                float f9 = ((this.f20226N / this.f20225M) * this.f20224L) + this.f20222J;
                float centerY = rectF.centerY();
                float f10 = this.f20250w;
                if (this.f20245r) {
                    f6 = 1.08f;
                } else {
                    f6 = 1.0f;
                }
                float f11 = f10 * f6;
                Paint paint2 = this.f20217E;
                paint2.setColor(this.f20234V);
                float f12 = (this.f20251x * 0.5f) + f11;
                Paint paint3 = this.f20220H;
                canvas.drawCircle(f9, c(1.5f) + centerY, f12, paint3);
                canvas.drawCircle(f9, centerY, f11, paint2);
                Paint paint4 = this.f20219G;
                canvas.drawCircle(f9, centerY, f11, paint4);
                if (this.f20243p) {
                    RectF rectF2 = this.f20248u;
                    if (!rectF2.isEmpty()) {
                        boolean z5 = this.f20214B;
                        Paint paint5 = this.f20216D;
                        if (!z5 || this.f20213A != this.f20234V) {
                            paint5.setShader(new LinearGradient(rectF2.left, 0.0f, rectF2.right, 0.0f, this.f20229Q, (float[]) null, Shader.TileMode.CLAMP));
                            this.f20213A = this.f20234V;
                            this.f20214B = true;
                        }
                        canvas.drawRoundRect(rectF2, f8, f8, paint5);
                        canvas.drawRoundRect(rectF2, f8, f8, paint);
                        float f13 = ((this.f20227O / 255.0f) * this.f20224L) + this.f20222J;
                        float centerY2 = rectF2.centerY();
                        float f14 = this.f20250w;
                        if (this.f20246s) {
                            f7 = 1.08f;
                        }
                        float f15 = f14 * f7;
                        Paint paint6 = this.f20218F;
                        paint6.setColor(this.f20237b0);
                        canvas.drawCircle(f13, c(1.5f) + centerY2, (this.f20251x * 0.5f) + f15, paint3);
                        canvas.drawCircle(f13, centerY2, f15, paint6);
                        canvas.drawCircle(f13, centerY2, f15, paint4);
                    }
                }
                if (this.f20244q) {
                    canvas.restore();
                }
                if (this.f20232T) {
                    this.f20232T = false;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int c6 = c(8.0f) + Math.max(this.f20249v, this.f20252y);
        if (this.f20243p) {
            c6 = (c6 * 2) + this.f20253z;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        if (this.f20244q) {
            if (mode != 1073741824) {
                int paddingRight = getPaddingRight() + getPaddingLeft() + c6;
                if (mode != Integer.MIN_VALUE) {
                    size = Integer.MAX_VALUE;
                }
                size = Math.min(paddingRight, size);
            }
            setMeasuredDimension(size, size2);
            return;
        }
        if (mode2 != 1073741824) {
            int paddingBottom = getPaddingBottom() + getPaddingTop() + c6;
            if (mode2 != Integer.MIN_VALUE) {
                size2 = Integer.MAX_VALUE;
            }
            size2 = Math.min(paddingBottom, size2);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 > 0 && i7 > 0) {
            try {
                i(i6, i7);
                this.f20231S = true;
                int i10 = this.f20230R;
                if (i10 != -1) {
                    this.f20230R = -1;
                    setColor(i10);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x2;
        float y5;
        boolean z5;
        CustomizeGlassCardView customizeGlassCardView;
        if (isEnabled() && this.f20224L >= 1) {
            if (this.f20244q) {
                x2 = motionEvent.getY();
            } else {
                x2 = motionEvent.getX();
            }
            if (this.f20244q) {
                y5 = motionEvent.getX();
            } else {
                y5 = motionEvent.getY();
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            return super.onTouchEvent(motionEvent);
                        }
                    } else {
                        if (this.f20245r) {
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            m(x2);
                            return true;
                        }
                        if (this.f20246s) {
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            l(x2);
                            return true;
                        }
                    }
                }
                if (!this.f20245r && !this.f20246s) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                this.f20245r = false;
                this.f20246s = false;
                ViewParent parent3 = getParent();
                if (parent3 != null) {
                    parent3.requestDisallowInterceptTouchEvent(false);
                }
                if (z5) {
                    invalidate();
                    if (this.f20241n != null) {
                        k();
                        g gVar = this.f20241n;
                        int i6 = this.f20226N;
                        int i7 = this.f20227O;
                        int colorWhite = getColorWhite();
                        SlidingUpCustomizeColorIconStyle slidingUpCustomizeColorIconStyle = ((m) gVar).f23210k;
                        if (slidingUpCustomizeColorIconStyle.f18160D0) {
                            slidingUpCustomizeColorIconStyle.removeCallbacks(slidingUpCustomizeColorIconStyle.f18163G0);
                            slidingUpCustomizeColorIconStyle.f18160D0 = false;
                        }
                        slidingUpCustomizeColorIconStyle.f18188x0 = i6;
                        slidingUpCustomizeColorIconStyle.f18189y0 = i7;
                        slidingUpCustomizeColorIconStyle.f18187w0 = colorWhite;
                        Launcher launcher = slidingUpCustomizeColorIconStyle.f18164V;
                        M.O(launcher, 2, colorWhite, i6, i7);
                        slidingUpCustomizeColorIconStyle.J();
                        slidingUpCustomizeColorIconStyle.f18157A0 = false;
                        if (launcher != null) {
                            launcher.applyIconStyleToAllSurfacesSmooth();
                        }
                        if (slidingUpCustomizeColorIconStyle.f18162F0 != null && (customizeGlassCardView = slidingUpCustomizeColorIconStyle.f18167b0) != null && customizeGlassCardView.B()) {
                            slidingUpCustomizeColorIconStyle.f18162F0.c();
                        }
                    }
                    return true;
                }
            } else {
                if (f(this.f20247t, x2, y5)) {
                    this.f20245r = true;
                    this.f20246s = false;
                    ViewParent parent4 = getParent();
                    if (parent4 != null) {
                        parent4.requestDisallowInterceptTouchEvent(true);
                    }
                    m(x2);
                    return true;
                }
                if (this.f20243p && f(this.f20248u, x2, y5)) {
                    this.f20246s = true;
                    this.f20245r = false;
                    ViewParent parent5 = getParent();
                    if (parent5 != null) {
                        parent5.requestDisallowInterceptTouchEvent(true);
                    }
                    l(x2);
                    return true;
                }
            }
        }
        return false;
    }

    public void setAlphaBarPosition(int i6) {
        this.f20227O = b(i6, 255);
        this.f20235W = -1;
        k();
        invalidate();
    }

    public void setBarHeight(float f6) {
        this.f20252y = c(f6);
        requestLayout();
        invalidate();
    }

    public void setBarHeightPx(int i6) {
        this.f20252y = i6;
        requestLayout();
        invalidate();
    }

    public void setBarMargin(float f6) {
        this.f20253z = c(f6);
        requestLayout();
        invalidate();
    }

    public void setBarMarginPx(int i6) {
        this.f20253z = i6;
        requestLayout();
        invalidate();
    }

    public void setColor(int i6) {
        if (this.f20231S) {
            ArrayList arrayList = this.f20228P;
            int i7 = 0;
            if (!arrayList.isEmpty()) {
                int red = Color.red(i6);
                int green = Color.green(i6);
                int blue = Color.blue(i6);
                int i8 = 0;
                int i9 = Integer.MAX_VALUE;
                while (i7 < arrayList.size()) {
                    int intValue = ((Integer) arrayList.get(i7)).intValue();
                    int red2 = Color.red(intValue) - red;
                    int green2 = Color.green(intValue) - green;
                    int blue2 = Color.blue(intValue) - blue;
                    int i10 = blue2 * blue2;
                    int i11 = i10 + (green2 * green2) + (red2 * red2);
                    if (i11 < i9) {
                        i8 = i7;
                        i9 = i11;
                    }
                    i7++;
                }
                i7 = i8;
            }
            setColorBarPosition(i7);
            return;
        }
        this.f20230R = i6;
    }

    public void setColorBarPosition(int i6) {
        this.f20226N = b(i6, this.f20225M);
        this.f20233U = -1;
        k();
        invalidate();
        e eVar = this.f20240m;
        if (eVar != null) {
            eVar.d(this.f20226N, this.f20227O, getColorWhite());
        }
    }

    public void setColorSeeds(int i6) {
        setColorSeeds(d(i6));
    }

    public void setMaxPosition(int i6) {
        this.f20225M = Math.max(1, i6);
        a();
        invalidate();
    }

    public void setOnColorChangeListener(e eVar) {
        this.f20240m = eVar;
    }

    public void setOnSeekEndListener(g gVar) {
        this.f20241n = gVar;
    }

    public void setShowAlphaBar(boolean z5) {
        if (this.f20243p == z5) {
            return;
        }
        this.f20243p = z5;
        requestLayout();
        invalidate();
    }

    public void setColorSeeds(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        this.f20239l = iArr;
        if (getWidth() > 0 && getHeight() > 0) {
            i(getWidth(), getHeight());
        } else {
            a();
        }
        invalidate();
        e eVar = this.f20240m;
        if (eVar != null) {
            eVar.d(this.f20226N, this.f20227O, getColorWhite());
        }
    }

    public ColorSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20238k = 0;
        this.f20239l = new int[]{-2069387, -1730458, -1720197, -7617670, -10566985, -10508056, -8483616, -5210904, -2067804, -2069387};
        this.f20243p = false;
        this.f20244q = false;
        this.f20245r = false;
        this.f20246s = false;
        this.f20247t = new RectF();
        this.f20248u = new RectF();
        this.f20213A = 0;
        this.f20214B = false;
        this.f20215C = new Paint(1);
        this.f20216D = new Paint(1);
        this.f20217E = new Paint(1);
        this.f20218F = new Paint(1);
        this.f20219G = new Paint(1);
        this.f20220H = new Paint(1);
        this.f20221I = new Paint(1);
        this.f20225M = 256;
        this.f20226N = 0;
        this.f20227O = 0;
        this.f20228P = new ArrayList();
        this.f20229Q = new int[2];
        this.f20230R = -1;
        this.f20231S = false;
        this.f20232T = true;
        this.f20233U = -1;
        this.f20234V = -10508056;
        this.f20235W = -1;
        this.f20236a0 = 0;
        this.f20237b0 = -10508056;
        e(context, attributeSet);
    }

    public void setOnInitDoneListener(f fVar) {
    }
}
