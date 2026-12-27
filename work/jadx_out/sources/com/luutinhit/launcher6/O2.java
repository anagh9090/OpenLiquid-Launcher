package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class O2 extends ViewGroup implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: u0, reason: collision with root package name */
    public static final Matrix f17202u0 = new Matrix();

    /* renamed from: v0, reason: collision with root package name */
    public static final float[] f17203v0 = new float[2];

    /* renamed from: w0, reason: collision with root package name */
    public static final Rect f17204w0 = new Rect();

    /* renamed from: x0, reason: collision with root package name */
    public static final RectF f17205x0 = new RectF();

    /* renamed from: A, reason: collision with root package name */
    public int f17206A;

    /* renamed from: B, reason: collision with root package name */
    public float f17207B;

    /* renamed from: C, reason: collision with root package name */
    public float f17208C;

    /* renamed from: D, reason: collision with root package name */
    public float f17209D;

    /* renamed from: E, reason: collision with root package name */
    public float f17210E;

    /* renamed from: F, reason: collision with root package name */
    public float f17211F;

    /* renamed from: G, reason: collision with root package name */
    public float f17212G;

    /* renamed from: H, reason: collision with root package name */
    public float f17213H;

    /* renamed from: I, reason: collision with root package name */
    public float f17214I;

    /* renamed from: J, reason: collision with root package name */
    public float f17215J;

    /* renamed from: K, reason: collision with root package name */
    public float f17216K;

    /* renamed from: L, reason: collision with root package name */
    public int f17217L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f17218M;

    /* renamed from: N, reason: collision with root package name */
    public int[] f17219N;

    /* renamed from: O, reason: collision with root package name */
    public int f17220O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f17221P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f17222Q;

    /* renamed from: R, reason: collision with root package name */
    public View.OnLongClickListener f17223R;

    /* renamed from: S, reason: collision with root package name */
    public final int f17224S;

    /* renamed from: T, reason: collision with root package name */
    public final int f17225T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f17226U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f17227V;

    /* renamed from: W, reason: collision with root package name */
    public final int[] f17228W;

    /* renamed from: a0, reason: collision with root package name */
    public int f17229a0;

    /* renamed from: b0, reason: collision with root package name */
    public N2 f17230b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f17231c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f17232d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f17233e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public final int f17234g0;

    /* renamed from: h0, reason: collision with root package name */
    public PageIndicatorSpotlight f17235h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Rect f17236i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f17237j0;

    /* renamed from: k, reason: collision with root package name */
    public boolean f17238k;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f17239k0;

    /* renamed from: l, reason: collision with root package name */
    public int f17240l;

    /* renamed from: l0, reason: collision with root package name */
    public View f17241l0;

    /* renamed from: m, reason: collision with root package name */
    public int f17242m;

    /* renamed from: m0, reason: collision with root package name */
    public L2 f17243m0;

    /* renamed from: n, reason: collision with root package name */
    public final int f17244n;

    /* renamed from: n0, reason: collision with root package name */
    public int f17245n0;

    /* renamed from: o, reason: collision with root package name */
    public final int f17246o;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f17247o0;

    /* renamed from: p, reason: collision with root package name */
    public final int f17248p;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f17249p0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17250q;

    /* renamed from: q0, reason: collision with root package name */
    public int f17251q0;

    /* renamed from: r, reason: collision with root package name */
    public int f17252r;

    /* renamed from: r0, reason: collision with root package name */
    public RunnableC1672y1 f17253r0;

    /* renamed from: s, reason: collision with root package name */
    public int f17254s;

    /* renamed from: s0, reason: collision with root package name */
    public final Rect f17255s0;

    /* renamed from: t, reason: collision with root package name */
    public int f17256t;

    /* renamed from: t0, reason: collision with root package name */
    public final boolean f17257t0;

    /* renamed from: u, reason: collision with root package name */
    public int f17258u;

    /* renamed from: v, reason: collision with root package name */
    public int f17259v;

    /* renamed from: w, reason: collision with root package name */
    public int f17260w;

    /* renamed from: x, reason: collision with root package name */
    public final C1669x2 f17261x;

    /* renamed from: y, reason: collision with root package name */
    public Interpolator f17262y;

    /* renamed from: z, reason: collision with root package name */
    public VelocityTracker f17263z;

    public O2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f17238k = false;
        this.f17240l = -1;
        this.f17242m = -1;
        this.f17250q = true;
        this.f17256t = -1001;
        this.f17259v = -1;
        this.f17206A = 0;
        this.f17217L = -1;
        this.f17220O = 0;
        this.f17221P = false;
        this.f17222Q = false;
        this.f17227V = true;
        this.f17228W = new int[2];
        this.f17229a0 = -1;
        this.f17231c0 = false;
        this.f17232d0 = false;
        this.f17236i0 = new Rect();
        this.f17237j0 = 1.0f;
        this.f17239k0 = false;
        this.f17245n0 = -1;
        this.f17247o0 = false;
        this.f17255s0 = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20320s, 0, 0);
        obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f17234g0 = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        setHapticFeedbackEnabled(false);
        this.f17257t0 = f3.z(getResources());
        this.f17261x = new C1669x2(getContext());
        setDefaultInterpolator(new A3.g(4));
        this.f17254s = 0;
        this.f17226U = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f17224S = viewConfiguration.getScaledPagingTouchSlop();
        this.f17225T = viewConfiguration.getScaledMaximumFlingVelocity();
        float f6 = getResources().getDisplayMetrics().density;
        this.f17244n = (int) (500.0f * f6);
        this.f17246o = (int) (250.0f * f6);
        this.f17248p = (int) (f6 * 1500.0f);
        setOnHierarchyChangeListener(this);
        setWillNotDraw(false);
    }

    public static float[] U(O2 o22, float f6, float f7) {
        float[] fArr = f17203v0;
        fArr[0] = f6 - o22.getLeft();
        fArr[1] = f7 - o22.getTop();
        Matrix matrix = o22.getMatrix();
        Matrix matrix2 = f17202u0;
        matrix.invert(matrix2);
        matrix2.mapPoints(fArr);
        return fArr;
    }

    public static float[] V(O2 o22, float f6, float f7) {
        float[] fArr = f17203v0;
        fArr[0] = f6;
        fArr[1] = f7;
        o22.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + o22.getLeft();
        fArr[1] = fArr[1] + o22.getTop();
        return fArr;
    }

    private int getNearestHoverOverPageIndex() {
        if (this.f17241l0 != null) {
            int translationX = (int) (this.f17241l0.getTranslationX() + (this.f17241l0.getMeasuredWidth() / 2.0f) + r0.getLeft());
            int[] iArr = this.f17228W;
            K(iArr);
            int indexOfChild = indexOfChild(this.f17241l0);
            int i6 = Integer.MAX_VALUE;
            for (int i7 = iArr[0]; i7 <= iArr[1]; i7++) {
                View M5 = M(i7);
                int abs = Math.abs(translationX - ((M5.getMeasuredWidth() / 2) + M5.getLeft()));
                if (abs < i6) {
                    indexOfChild = i7;
                    i6 = abs;
                }
            }
            return indexOfChild;
        }
        return -1;
    }

    private void setEnableFreeScroll(boolean z5) {
        this.f17238k = z5;
        if (z5) {
            u0();
            int[] iArr = this.f17228W;
            K(iArr);
            int currentPage = getCurrentPage();
            int i6 = iArr[0];
            if (currentPage < i6) {
                setCurrentPage(i6);
            } else {
                int currentPage2 = getCurrentPage();
                int i7 = iArr[1];
                if (currentPage2 > i7) {
                    setCurrentPage(i7);
                }
            }
        }
        setEnableOverscroll(!z5);
    }

    public void A(MotionEvent motionEvent) {
        G(motionEvent, 1.0f);
    }

    public void G(MotionEvent motionEvent, float f6) {
        int findPointerIndex = motionEvent.findPointerIndex(this.f17229a0);
        if (findPointerIndex != -1) {
            float x2 = motionEvent.getX(findPointerIndex);
            if (T((int) x2, (int) motionEvent.getY(findPointerIndex)) && ((int) Math.abs(x2 - this.f17213H)) > Math.round(f6 * this.f17224S)) {
                this.f17220O = 1;
                this.f17216K = Math.abs(this.f17213H - x2) + this.f17216K;
                this.f17213H = x2;
                this.f17214I = 0.0f;
                getViewportOffsetX();
                getScrollX();
                a0();
                if (!this.f17231c0) {
                    this.f17231c0 = true;
                    Y();
                }
            }
        }
    }

    public final void H() {
        setEnableFreeScroll(false);
    }

    public final void I() {
        setEnableFreeScroll(true);
    }

    public final int J(int i6) {
        if (i6 >= 0 && i6 <= getChildCount() - 1) {
            return M(i6).getLeft() - getViewportOffsetX();
        }
        return 0;
    }

    public void K(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = Math.max(0, getChildCount() - 1);
    }

    public final int L(int i6) {
        int[] iArr = this.f17219N;
        int i7 = 0;
        if (iArr == null || i6 >= iArr.length || i6 < 0) {
            return 0;
        }
        View childAt = getChildAt(i6);
        if (!((M2) childAt.getLayoutParams()).f17183a) {
            if (this.f17257t0) {
                i7 = getPaddingRight();
            } else {
                i7 = getPaddingLeft();
            }
        }
        return (int) (childAt.getX() - (getViewportOffsetX() + (this.f17219N[i6] + i7)));
    }

    public View M(int i6) {
        return getChildAt(i6);
    }

    public abstract com.bumptech.glide.manager.e N(int i6);

    public final int O(int i6) {
        int[] iArr = this.f17219N;
        if (iArr != null && i6 < iArr.length && i6 >= 0) {
            return iArr[i6];
        }
        return 0;
    }

    public final void P(int[] iArr) {
        int childCount = getChildCount();
        iArr[0] = -1;
        iArr[1] = -1;
        if (childCount > 0) {
            int i6 = -getLeft();
            int viewportWidth = getViewportWidth() + i6;
            Matrix pageShiftMatrix = getPageShiftMatrix();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View M5 = M(i8);
                RectF rectF = f17205x0;
                rectF.left = 0.0f;
                rectF.right = M5.getMeasuredWidth();
                M5.getMatrix().mapRect(rectF);
                rectF.offset(M5.getLeft() - getScrollX(), 0.0f);
                pageShiftMatrix.mapRect(rectF);
                if (rectF.left <= viewportWidth && rectF.right >= i6) {
                    if (iArr[0] < 0) {
                        iArr[0] = i8;
                    }
                    i7 = i8;
                } else if (iArr[0] != -1) {
                    break;
                }
            }
            iArr[1] = i7;
            return;
        }
        iArr[0] = -1;
        iArr[1] = -1;
    }

    public final boolean R() {
        boolean z5;
        boolean z6 = this.f17249p0;
        if (this.f17220O == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        return z6 & z5;
    }

    public final boolean S() {
        int i6;
        int i7;
        if (this.f17220O == 0 && !this.f17232d0 && (i6 = this.f17233e0) <= this.f17260w && i6 >= 0) {
            C1669x2 c1669x2 = this.f17261x;
            if (c1669x2.f19614o || Math.abs(c1669x2.f19605d - c1669x2.f19607h) < this.f17224S / 3) {
                int childCount = getChildCount();
                if (childCount > 0) {
                    int i8 = this.f17259v;
                    if (i8 != -1) {
                        i7 = v0(i8);
                    } else {
                        i7 = this.f17254s;
                    }
                    if (i7 < 0 || i7 >= childCount || Math.abs(getScrollX() - O(i7)) < this.f17224S / 3) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean T(int i6, int i7) {
        Rect rect = this.f17236i0;
        int width = rect.left - (rect.width() / 2);
        int i8 = rect.top;
        int width2 = (rect.width() / 2) + rect.right;
        int i9 = rect.bottom;
        Rect rect2 = f17204w0;
        rect2.set(width, i8, width2, i9);
        return rect2.contains(i6, i7);
    }

    public abstract void W();

    public void X() {
        this.f17249p0 = false;
    }

    public abstract void Y();

    public abstract void Z();

    public final void a(boolean z5) {
        C1669x2 c1669x2 = this.f17261x;
        c1669x2.f19607h = c1669x2.f19605d;
        c1669x2.f19608i = c1669x2.e;
        c1669x2.f19614o = true;
        if (z5) {
            this.f17259v = -1;
        }
    }

    public void a0() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i6, int i7) {
        int i8 = this.f17254s;
        if (i8 >= 0 && i8 < getPageCount()) {
            M(this.f17254s).addFocusables(arrayList, i6, i7);
        }
        if (i6 == 17) {
            int i9 = this.f17254s;
            if (i9 > 0) {
                M(i9 - 1).addFocusables(arrayList, i6, i7);
                return;
            }
            return;
        }
        if (i6 == 66 && this.f17254s < getPageCount() - 1) {
            M(this.f17254s + 1).addFocusables(arrayList, i6, i7);
        }
    }

    public void b0() {
    }

    public final void c0(MotionEvent motionEvent) {
        int i6;
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f17229a0) {
            if (action == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            float x2 = motionEvent.getX(i6);
            this.f17209D = x2;
            this.f17213H = x2;
            this.f17215J = motionEvent.getY(i6);
            this.f17214I = 0.0f;
            this.f17229a0 = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f17263z;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof M2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x016b, code lost:
    
        if (r11.f17233e0 == r1.f19607h) goto L60;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void computeScroll() {
        float f6;
        float interpolation;
        float f7;
        float f8;
        C1669x2 c1669x2 = this.f17261x;
        if (c1669x2.f19614o) {
            if (this.f17259v != -1) {
                AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
                if (accessibilityManager != null && accessibilityManager.isEnabled() && this.f17254s != getNextPage()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain(4096);
                    obtain.setScrollable(true);
                    obtain.setScrollX(getScrollX());
                    obtain.setScrollY(getScrollY());
                    obtain.setMaxScrollX(this.f17260w);
                    obtain.setMaxScrollY(0);
                    sendAccessibilityEventUnchecked(obtain);
                }
                this.f17254s = v0(this.f17259v);
                this.f17259v = -1;
                W();
                if (this.f17220O == 0 && this.f17231c0) {
                    this.f17231c0 = false;
                    Z();
                }
                int i6 = this.f17251q0 - 1;
                this.f17251q0 = i6;
                RunnableC1672y1 runnableC1672y1 = this.f17253r0;
                if (runnableC1672y1 != null && i6 == 0) {
                    runnableC1672y1.run();
                    this.f17253r0 = null;
                }
                AccessibilityManager accessibilityManager2 = (AccessibilityManager) getContext().getSystemService("accessibility");
                if (accessibilityManager2 != null && accessibilityManager2.isEnabled()) {
                    announceForAccessibility(getCurrentPageDescription());
                    return;
                }
                return;
            }
            return;
        }
        int currentAnimationTimeMillis = (int) (AnimationUtils.currentAnimationTimeMillis() - c1669x2.f19609j);
        int i7 = c1669x2.f19610k;
        if (currentAnimationTimeMillis < i7) {
            int i8 = c1669x2.f19602a;
            if (i8 != 0) {
                if (i8 == 1) {
                    float f9 = i7;
                    float f10 = currentAnimationTimeMillis / f9;
                    int i9 = (int) (f10 * 100.0f);
                    if (i9 < 100) {
                        float f11 = i9 / 100.0f;
                        int i10 = i9 + 1;
                        float[] fArr = C1669x2.f19600y;
                        float f12 = fArr[i9];
                        f7 = (fArr[i10] - f12) / ((i10 / 100.0f) - f11);
                        f8 = w3.a0.a(f10, f11, f7, f12);
                    } else {
                        f7 = 0.0f;
                        f8 = 1.0f;
                    }
                    c1669x2.f19618s = ((f7 * c1669x2.f19619t) / f9) * 1000.0f;
                    int round = Math.round((c1669x2.f19605d - r4) * f8) + c1669x2.f19603b;
                    c1669x2.f19607h = round;
                    int min = Math.min(round, c1669x2.g);
                    c1669x2.f19607h = min;
                    c1669x2.f19607h = Math.max(min, c1669x2.f19606f);
                    int round2 = Math.round(f8 * (c1669x2.e - r4)) + c1669x2.f19604c;
                    c1669x2.f19608i = round2;
                    int min2 = Math.min(round2, 0);
                    c1669x2.f19608i = min2;
                    int max = Math.max(min2, 0);
                    c1669x2.f19608i = max;
                    if (c1669x2.f19607h == c1669x2.f19605d && max == c1669x2.e) {
                        c1669x2.f19614o = true;
                    }
                }
            } else {
                float f13 = currentAnimationTimeMillis * c1669x2.f19611l;
                TimeInterpolator timeInterpolator = c1669x2.f19615p;
                if (timeInterpolator == null) {
                    interpolation = C1669x2.b(f13);
                } else {
                    interpolation = timeInterpolator.getInterpolation(f13);
                }
                c1669x2.f19607h = Math.round(c1669x2.f19612m * interpolation) + c1669x2.f19603b;
                c1669x2.f19608i = Math.round(interpolation * c1669x2.f19613n) + c1669x2.f19604c;
            }
        } else {
            c1669x2.f19607h = c1669x2.f19605d;
            c1669x2.f19608i = c1669x2.e;
            c1669x2.f19614o = true;
        }
        if (getUnboundedScrollX() == this.f17261x.f19607h) {
            int scrollY = getScrollY();
            C1669x2 c1669x22 = this.f17261x;
            if (scrollY == c1669x22.f19608i) {
            }
        }
        if (this.f17238k) {
            f6 = getScaleX();
        } else {
            f6 = 1.0f;
        }
        scrollTo((int) ((1.0f / f6) * r1.f19607h), this.f17261x.f19608i);
        postInvalidateOnAnimation();
    }

    public void d0() {
        this.f17220O = 4;
        this.f17249p0 = true;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z5;
        boolean z6;
        int childCount = getChildCount();
        if (childCount > 0) {
            int scrollX = getScrollX() + (getViewportWidth() / 2);
            if (scrollX != this.f17217L || this.f17221P) {
                this.f17221P = false;
                h0(scrollX);
                this.f17217L = scrollX;
            }
            P(this.f17228W);
            int[] iArr = this.f17228W;
            int i6 = iArr[0];
            int i7 = iArr[1];
            if (i6 != -1 && i7 != -1) {
                synchronized (canvas) {
                    try {
                        long drawingTime = getDrawingTime();
                        canvas.save();
                        canvas.clipRect(getScrollX(), getScrollY(), (getScrollX() + getRight()) - getLeft(), (getScrollY() + getBottom()) - getTop());
                        for (int i8 = childCount - 1; i8 >= 0; i8--) {
                            View M5 = M(i8);
                            if (M5 != this.f17241l0) {
                                if (i6 <= i8 && i8 <= i7) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5 && l0(M5)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (M5 instanceof J2) {
                                    ((CellLayout) ((J2) M5)).A(z5);
                                }
                                if (z6) {
                                    drawChild(canvas, M5, drawingTime);
                                }
                            }
                        }
                        View view = this.f17241l0;
                        if (view != null) {
                            drawChild(canvas, view, drawingTime);
                        }
                        canvas.restore();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchUnhandledMove(View view, int i6) {
        if (super.dispatchUnhandledMove(view, i6)) {
            return true;
        }
        if (this.f17257t0) {
            if (i6 == 17) {
                i6 = 66;
            } else if (i6 == 66) {
                i6 = 17;
            }
        }
        if (i6 == 17) {
            if (getCurrentPage() > 0) {
                n0(getCurrentPage() - 1);
                return true;
            }
            return false;
        }
        if (i6 == 66 && getCurrentPage() < getPageCount() - 1) {
            n0(getCurrentPage() + 1);
            return true;
        }
        return false;
    }

    public void e0(float f6) {
        y(f6);
    }

    public final void f0(int i6) {
        int i7;
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f17235h0;
        if (pageIndicatorSpotlight != null && !this.f17249p0 && (i7 = pageIndicatorSpotlight.f17281R0) != 0) {
            int min = Math.min(i7, 5);
            int j02 = PageIndicatorSpotlight.j0(i6, pageIndicatorSpotlight.f17281R0 - 1);
            int i8 = pageIndicatorSpotlight.f17282S0;
            if (j02 < i8) {
                pageIndicatorSpotlight.f17282S0 = i8 - 1;
                pageIndicatorSpotlight.U0--;
            } else if (j02 == i8 && j02 == pageIndicatorSpotlight.f17281R0 - 1) {
                pageIndicatorSpotlight.f17282S0 = i8 - 1;
                pageIndicatorSpotlight.U0--;
            }
            int i9 = pageIndicatorSpotlight.f17281R0;
            int i10 = i9 - 1;
            pageIndicatorSpotlight.f17281R0 = i10;
            if (i10 == 0) {
                pageIndicatorSpotlight.f17282S0 = 0;
                pageIndicatorSpotlight.U0 = 0;
                pageIndicatorSpotlight.f17283T0 = 0;
            } else {
                pageIndicatorSpotlight.f17282S0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight.f17282S0, i9 - 2);
                pageIndicatorSpotlight.U0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight.U0, pageIndicatorSpotlight.f17281R0 - 1);
                pageIndicatorSpotlight.f17283T0 = pageIndicatorSpotlight.i0(pageIndicatorSpotlight.f17282S0);
            }
            pageIndicatorSpotlight.l0(false);
            if (min != Math.min(pageIndicatorSpotlight.f17281R0, 5)) {
                pageIndicatorSpotlight.requestLayout();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void focusableViewAvailable(View view) {
        View M5 = M(this.f17254s);
        for (View view2 = view; view2 != M5; view2 = (View) view2.getParent()) {
            if (view2 == this || !(view2.getParent() instanceof View)) {
                return;
            }
        }
        super.focusableViewAvailable(view);
    }

    public final void g0() {
        VelocityTracker velocityTracker = this.f17263z;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.f17263z.recycle();
            this.f17263z = null;
        }
        if (this.f17247o0) {
            this.f17247o0 = false;
            this.f17253r0 = new RunnableC1672y1(19, this, new RunnableC1562d(11, this));
            this.f17251q0 = 2;
            o0(indexOfChild(this.f17241l0), 0);
            if (this.f17241l0 != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.playTogether(ObjectAnimator.ofFloat(this.f17241l0, "translationX", 0.0f), ObjectAnimator.ofFloat(this.f17241l0, "translationY", 0.0f), ObjectAnimator.ofFloat(this.f17241l0, "scaleX", 1.0f), ObjectAnimator.ofFloat(this.f17241l0, "scaleY", 1.0f));
                animatorSet.addListener(new B0.l(12, this));
                animatorSet.start();
            }
        }
        this.f17218M = false;
        this.f17220O = 0;
        this.f17229a0 = -1;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.M2, android.view.ViewGroup$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ?? layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.f17183a = false;
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.M2, android.view.ViewGroup$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ?? layoutParams = new ViewGroup.LayoutParams(getContext(), attributeSet);
        layoutParams.f17183a = false;
        return layoutParams;
    }

    public int getChildGap() {
        return 0;
    }

    public int getCurrentPage() {
        return this.f17254s;
    }

    public String getCurrentPageDescription() {
        return String.format(getContext().getString(R.string.default_scroll_format), Integer.valueOf(getNextPage() + 1), Integer.valueOf(getChildCount()));
    }

    public int getNextPage() {
        int i6 = this.f17259v;
        if (i6 != -1) {
            return i6;
        }
        return this.f17254s;
    }

    public int getNormalChildHeight() {
        return this.f17252r;
    }

    public int getPageCount() {
        return getChildCount();
    }

    public PageIndicatorSpotlight getPageIndicator() {
        return this.f17235h0;
    }

    public View.OnClickListener getPageIndicatorClickListener() {
        return null;
    }

    public String getPageIndicatorDescription() {
        return getCurrentPageDescription();
    }

    public int getPageNearestToCenterOfScreen() {
        int viewportWidth = (getViewportWidth() / 2) + getScrollX() + getViewportOffsetX();
        int childCount = getChildCount();
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < childCount; i8++) {
            int abs = Math.abs(((J(i8) + getViewportOffsetX()) + (M(i8).getMeasuredWidth() / 2)) - viewportWidth);
            if (abs < i6) {
                i7 = i8;
                i6 = abs;
            }
        }
        return i7;
    }

    public Matrix getPageShiftMatrix() {
        return getMatrix();
    }

    public int getPageSnapDuration() {
        int i6 = this.f17233e0;
        if (i6 <= this.f17260w && i6 >= 0) {
            return 750;
        }
        return 500;
    }

    public int getRestorePage() {
        return this.f17256t;
    }

    public int getUnboundedScrollX() {
        return this.f0;
    }

    public int getViewportHeight() {
        return this.f17236i0.height();
    }

    public int getViewportOffsetX() {
        return (getMeasuredWidth() - getViewportWidth()) / 2;
    }

    public int getViewportOffsetY() {
        return (getMeasuredHeight() - getViewportHeight()) / 2;
    }

    public int getViewportWidth() {
        return this.f17236i0.width();
    }

    public abstract void h0(int i6);

    public void i0() {
        if (getNextPage() > 0) {
            n0(getNextPage() - 1);
        }
    }

    public void j0() {
        if (getNextPage() < getChildCount() - 1) {
            n0(getNextPage() + 1);
        }
    }

    public final void k0() {
        int i6;
        C1669x2 c1669x2 = this.f17261x;
        if (!c1669x2.f19614o) {
            if (Math.abs(c1669x2.f19605d - c1669x2.f19607h) < this.f17224S / 3 && !this.f17238k) {
                setCurrentPage(getNextPage());
                if (this.f17231c0) {
                    this.f17231c0 = false;
                    Z();
                    return;
                }
                return;
            }
            m0();
            return;
        }
        if (this.f17220O == 0 && getChildCount() > 0 && (i6 = this.f17254s) >= 0 && i6 < getChildCount() && getScrollX() != O(this.f17254s)) {
            m0();
        }
    }

    public boolean l0(View view) {
        if (view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void m0() {
        o0(getPageNearestToCenterOfScreen(), getPageSnapDuration());
    }

    public final void n0(int i6) {
        o0(i6, 750);
    }

    public final void o0(int i6, int i7) {
        int v02 = v0(i6);
        p0(v02, O(v02) - getUnboundedScrollX(), i7, false, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i6;
        try {
            super.onAttachedToWindow();
        } catch (Throwable unused) {
        }
        ViewGroup viewGroup = (ViewGroup) ((ViewGroup) getParent()).getParent();
        if (this.f17235h0 == null && (i6 = this.f17234g0) > -1) {
            PageIndicatorSpotlight pageIndicatorSpotlight = (PageIndicatorSpotlight) viewGroup.findViewById(i6);
            this.f17235h0 = pageIndicatorSpotlight;
            int min = Math.min(pageIndicatorSpotlight.f17281R0, 5);
            pageIndicatorSpotlight.f17281R0 = 0;
            pageIndicatorSpotlight.f17282S0 = 0;
            pageIndicatorSpotlight.U0 = 0;
            pageIndicatorSpotlight.f17283T0 = 0;
            pageIndicatorSpotlight.l0(false);
            if (min != 0) {
                pageIndicatorSpotlight.requestLayout();
            }
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                arrayList.add(N(i7));
            }
            PageIndicatorSpotlight pageIndicatorSpotlight2 = this.f17235h0;
            pageIndicatorSpotlight2.getClass();
            if (!arrayList.isEmpty()) {
                int min2 = Math.min(pageIndicatorSpotlight2.f17281R0, 5);
                int size = arrayList.size() + pageIndicatorSpotlight2.f17281R0;
                pageIndicatorSpotlight2.f17281R0 = size;
                pageIndicatorSpotlight2.f17282S0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight2.f17282S0, size - 1);
                pageIndicatorSpotlight2.U0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight2.U0, pageIndicatorSpotlight2.f17281R0 - 1);
                pageIndicatorSpotlight2.f17283T0 = pageIndicatorSpotlight2.i0(pageIndicatorSpotlight2.f17282S0);
                pageIndicatorSpotlight2.l0(false);
                if (min2 != Math.min(pageIndicatorSpotlight2.f17281R0, 5)) {
                    pageIndicatorSpotlight2.requestLayout();
                }
            }
            View.OnClickListener pageIndicatorClickListener = getPageIndicatorClickListener();
            if (pageIndicatorClickListener != null) {
                this.f17235h0.setOnClickListener(pageIndicatorClickListener);
            }
            this.f17235h0.setContentDescription(getPageIndicatorDescription());
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        int i6;
        if (this.f17235h0 != null && !this.f17249p0) {
            int indexOfChild = indexOfChild(view2);
            PageIndicatorSpotlight pageIndicatorSpotlight = this.f17235h0;
            N(indexOfChild);
            int min = Math.min(pageIndicatorSpotlight.f17281R0, 5);
            int j02 = PageIndicatorSpotlight.j0(indexOfChild, pageIndicatorSpotlight.f17281R0);
            int i7 = pageIndicatorSpotlight.f17281R0;
            if (i7 > 0 && j02 <= (i6 = pageIndicatorSpotlight.f17282S0)) {
                pageIndicatorSpotlight.f17282S0 = i6 + 1;
                pageIndicatorSpotlight.U0++;
            }
            pageIndicatorSpotlight.f17281R0 = i7 + 1;
            pageIndicatorSpotlight.f17282S0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight.f17282S0, i7);
            pageIndicatorSpotlight.U0 = PageIndicatorSpotlight.j0(pageIndicatorSpotlight.U0, pageIndicatorSpotlight.f17281R0 - 1);
            pageIndicatorSpotlight.f17283T0 = pageIndicatorSpotlight.i0(pageIndicatorSpotlight.f17282S0);
            pageIndicatorSpotlight.l0(false);
            if (min != Math.min(pageIndicatorSpotlight.f17281R0, 5)) {
                pageIndicatorSpotlight.requestLayout();
            }
        }
        this.f17221P = true;
        u0();
        invalidate();
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        this.f17221P = true;
        u0();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
        } catch (Throwable unused) {
        }
        this.f17235h0 = null;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        float axisValue;
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8) {
            if ((motionEvent.getMetaState() & 1) != 0) {
                axisValue = motionEvent.getAxisValue(9);
                f6 = 0.0f;
            } else {
                f6 = -motionEvent.getAxisValue(9);
                axisValue = motionEvent.getAxisValue(10);
            }
            if (axisValue != 0.0f || f6 != 0.0f) {
                if (!this.f17257t0 ? !(axisValue > 0.0f || f6 > 0.0f) : !(axisValue < 0.0f || f6 < 0.0f)) {
                    i0();
                } else {
                    j0();
                }
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        boolean z5 = true;
        if (getPageCount() <= 1) {
            z5 = false;
        }
        accessibilityEvent.setScrollable(z5);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z5;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (getPageCount() > 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        accessibilityNodeInfo.setScrollable(z5);
        if (getCurrentPage() < getPageCount() - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        if (getCurrentPage() > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        accessibilityNodeInfo.setClassName(getClass().getName());
        accessibilityNodeInfo.setLongClickable(false);
        if (f3.f18258k) {
            accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Launcher launcher;
        if (getContext() instanceof Launcher) {
            launcher = (Launcher) getContext();
        } else {
            launcher = null;
        }
        if (launcher != null && (launcher.showingFloatingMenu || launcher.isOpeningSearchView())) {
            if (this.f17220O == 1) {
                m0();
                b0();
                g0();
                return false;
            }
        } else {
            if (this.f17263z == null) {
                this.f17263z = VelocityTracker.obtain();
            }
            this.f17263z.addMovement(motionEvent);
            if (getChildCount() <= 0) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action != 2 || this.f17220O != 1) {
                int i6 = action & 255;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 != 3) {
                                if (i6 == 6) {
                                    c0(motionEvent);
                                    VelocityTracker velocityTracker = this.f17263z;
                                    if (velocityTracker != null) {
                                        velocityTracker.clear();
                                        this.f17263z.recycle();
                                        this.f17263z = null;
                                    }
                                }
                            }
                        } else if (this.f17229a0 != -1) {
                            A(motionEvent);
                        }
                    }
                    g0();
                } else {
                    float x2 = motionEvent.getX();
                    float y5 = motionEvent.getY();
                    this.f17209D = x2;
                    this.f17210E = y5;
                    this.f17211F = getScrollX();
                    this.f17213H = x2;
                    this.f17215J = y5;
                    float[] V5 = V(this, x2, y5);
                    this.f17207B = V5[0];
                    this.f17208C = V5[1];
                    this.f17214I = 0.0f;
                    this.f17216K = 0.0f;
                    this.f17229a0 = motionEvent.getPointerId(0);
                    C1669x2 c1669x2 = this.f17261x;
                    int abs = Math.abs(c1669x2.f19605d - c1669x2.f19607h);
                    boolean z5 = this.f17261x.f19614o;
                    if (!z5 && abs >= this.f17224S / 3) {
                        if (T((int) this.f17209D, (int) this.f17210E)) {
                            this.f17220O = 1;
                        } else {
                            this.f17220O = 0;
                        }
                    } else {
                        this.f17220O = 0;
                        if (!z5 && !this.f17238k) {
                            setCurrentPage(getNextPage());
                            if (this.f17231c0) {
                                this.f17231c0 = false;
                                Z();
                            }
                        }
                    }
                }
                if (this.f17220O != 0) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int paddingLeft;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int i15;
        int paddingLeft2;
        M2 m22;
        if (getChildCount() != 0) {
            int childCount = getChildCount();
            int viewportOffsetX = getViewportOffsetX();
            int viewportOffsetY = getViewportOffsetY();
            this.f17236i0.offset(viewportOffsetX, viewportOffsetY);
            boolean z7 = this.f17257t0;
            if (z7) {
                i10 = childCount - 1;
            } else {
                i10 = 0;
            }
            int i16 = -1;
            if (z7) {
                i11 = -1;
            } else {
                i11 = childCount;
            }
            if (!z7) {
                i16 = 1;
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            if (((M2) getChildAt(i10).getLayoutParams()).f17183a) {
                paddingLeft = 0;
            } else {
                paddingLeft = getPaddingLeft();
            }
            int i17 = paddingLeft + viewportOffsetX;
            if (this.f17219N == null || childCount != this.f17258u) {
                this.f17219N = new int[childCount];
            }
            while (i10 != i11) {
                View M5 = M(i10);
                if (M5.getVisibility() != 8) {
                    M2 m23 = (M2) M5.getLayoutParams();
                    if (m23.f17183a) {
                        i15 = viewportOffsetY;
                    } else {
                        int paddingTop = getPaddingTop() + viewportOffsetY;
                        Rect rect = this.f17255s0;
                        i15 = paddingTop + rect.top;
                        if (this.f17226U) {
                            i15 += ((((getViewportHeight() - rect.top) - rect.bottom) - paddingBottom) - M5.getMeasuredHeight()) / 2;
                        }
                    }
                    int measuredWidth = M5.getMeasuredWidth();
                    M5.layout(i17, i15, M5.getMeasuredWidth() + i17, M5.getMeasuredHeight() + i15);
                    if (m23.f17183a) {
                        paddingLeft2 = 0;
                    } else {
                        paddingLeft2 = getPaddingLeft();
                    }
                    this.f17219N[i10] = (i17 - paddingLeft2) - viewportOffsetX;
                    int i18 = this.f17206A;
                    int i19 = i10 + i16;
                    if (i19 != i11) {
                        m22 = (M2) M(i19).getLayoutParams();
                    } else {
                        m22 = null;
                    }
                    if (m23.f17183a) {
                        i18 = getPaddingLeft();
                    } else if (m22 != null && m22.f17183a) {
                        i18 = getPaddingRight();
                    }
                    i17 = getChildGap() + measuredWidth + i18 + i17;
                }
                i10 += i16;
            }
            LayoutTransition layoutTransition = getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isRunning()) {
                layoutTransition.addTransitionListener(new K2(this));
            } else {
                int childCount2 = getChildCount();
                if (childCount2 > 0) {
                    if (z7) {
                        i12 = 0;
                    } else {
                        i12 = childCount2 - 1;
                    }
                    this.f17260w = O(i12);
                } else {
                    z6 = false;
                    this.f17260w = 0;
                    if (this.f17250q && (i14 = this.f17254s) >= 0 && i14 < childCount) {
                        s0();
                        this.f17250q = z6;
                    }
                    if (this.f17261x.f19614o && (this.f17258u != childCount || this.f17222Q)) {
                        this.f17222Q = false;
                        i13 = this.f17256t;
                        if (i13 == -1001) {
                            setCurrentPage(i13);
                            this.f17256t = -1001;
                        } else {
                            setCurrentPage(getNextPage());
                        }
                    }
                    this.f17258u = childCount;
                    if (!R()) {
                        t0();
                        return;
                    }
                    return;
                }
            }
            z6 = false;
            if (this.f17250q) {
                s0();
                this.f17250q = z6;
            }
            if (this.f17261x.f19614o) {
                this.f17222Q = false;
                i13 = this.f17256t;
                if (i13 == -1001) {
                }
            }
            this.f17258u = childCount;
            if (!R()) {
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int viewportWidth;
        int viewportHeight;
        int i10;
        int i11;
        Rect rect = this.f17255s0;
        try {
            if (getChildCount() == 0) {
                super.onMeasure(i6, i7);
                return;
            }
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i7);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int max = (int) (Math.max(displayMetrics.widthPixels + rect.left + rect.right, displayMetrics.heightPixels + rect.top + rect.bottom) * 2.0f);
            if (this.f17239k0) {
                i8 = (int) (max / this.f17237j0);
                i9 = i8;
            } else {
                i8 = size;
                i9 = size2;
            }
            this.f17236i0.set(0, 0, size, size2);
            if (mode != 0 && mode2 != 0) {
                if (size > 0 && size2 > 0) {
                    int paddingTop = getPaddingTop() + getPaddingBottom();
                    int paddingLeft = getPaddingLeft() + getPaddingRight();
                    getPaddingLeft();
                    getPaddingRight();
                    int childCount = getChildCount();
                    int i12 = 0;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        View M5 = M(i13);
                        if (M5.getVisibility() != 8) {
                            M2 m22 = (M2) M5.getLayoutParams();
                            int i14 = 1073741824;
                            if (!m22.f17183a) {
                                if (((ViewGroup.LayoutParams) m22).width == -2) {
                                    i11 = Integer.MIN_VALUE;
                                } else {
                                    i11 = 1073741824;
                                }
                                if (((ViewGroup.LayoutParams) m22).height == -2) {
                                    i14 = Integer.MIN_VALUE;
                                }
                                getViewportWidth();
                                viewportWidth = ((getViewportWidth() - paddingLeft) - rect.left) - rect.right;
                                viewportHeight = ((getViewportHeight() - paddingTop) - rect.top) - rect.bottom;
                                this.f17252r = viewportHeight;
                                int i15 = i14;
                                i14 = i11;
                                i10 = i15;
                            } else {
                                viewportWidth = getViewportWidth();
                                viewportHeight = getViewportHeight();
                                i10 = 1073741824;
                            }
                            if (i12 == 0) {
                                i12 = viewportWidth;
                            }
                            M5.measure(View.MeasureSpec.makeMeasureSpec(viewportWidth, i14), View.MeasureSpec.makeMeasureSpec(viewportHeight, i10));
                        }
                    }
                    setMeasuredDimension(i8, i9);
                    return;
                }
                super.onMeasure(i6, i7);
                return;
            }
            super.onMeasure(i6, i7);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i6, Rect rect) {
        int i7 = this.f17259v;
        if (i7 == -1) {
            i7 = this.f17254s;
        }
        View M5 = M(i7);
        if (M5 != null && M5.requestFocus(i6, rect)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02cf  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Launcher launcher;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        float hypot;
        float f6;
        float currentAnimationTimeMillis;
        boolean z8;
        boolean z9;
        int i7;
        super.onTouchEvent(motionEvent);
        if (getContext() instanceof Launcher) {
            launcher = (Launcher) getContext();
        } else {
            launcher = null;
        }
        if (getChildCount() > 0 && (launcher == null || (!launcher.showingFloatingMenu && !launcher.isOpeningSearchView()))) {
            if (this.f17263z == null) {
                this.f17263z = VelocityTracker.obtain();
            }
            this.f17263z.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            boolean z10 = false;
            if (action != 0) {
                float f7 = 1.0f;
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            if (action == 6) {
                                c0(motionEvent);
                                VelocityTracker velocityTracker = this.f17263z;
                                if (velocityTracker != null) {
                                    velocityTracker.clear();
                                    this.f17263z.recycle();
                                    this.f17263z = null;
                                    return true;
                                }
                            }
                        } else {
                            if (this.f17220O == 1) {
                                m0();
                                b0();
                            }
                            g0();
                            return true;
                        }
                    } else {
                        int i8 = this.f17220O;
                        if (i8 == 1) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f17229a0);
                            if (findPointerIndex != -1) {
                                float x2 = motionEvent.getX(findPointerIndex);
                                float f8 = (this.f17213H + this.f17214I) - x2;
                                this.f17216K = Math.abs(f8) + this.f17216K;
                                if (Math.abs(f8) >= 1.0f) {
                                    int i9 = (int) f8;
                                    scrollBy(i9, 0);
                                    this.f17213H = x2;
                                    this.f17214I = f8 - i9;
                                    return true;
                                }
                                awakenScrollBars();
                                return true;
                            }
                        } else if (i8 == 4) {
                            this.f17213H = motionEvent.getX();
                            float y5 = motionEvent.getY();
                            this.f17215J = y5;
                            float[] V5 = V(this, this.f17213H, y5);
                            this.f17207B = V5[0];
                            this.f17208C = V5[1];
                            t0();
                            int indexOfChild = indexOfChild(this.f17241l0);
                            int nearestHoverOverPageIndex = getNearestHoverOverPageIndex();
                            if (nearestHoverOverPageIndex > -1 && nearestHoverOverPageIndex != indexOfChild(this.f17241l0)) {
                                int[] iArr = this.f17228W;
                                iArr[0] = 0;
                                iArr[1] = getPageCount() - 1;
                                K(iArr);
                                if (iArr[0] <= nearestHoverOverPageIndex && nearestHoverOverPageIndex <= iArr[1] && nearestHoverOverPageIndex != this.f17245n0 && this.f17261x.f19614o) {
                                    this.f17245n0 = nearestHoverOverPageIndex;
                                    L2 l2 = new L2(this, nearestHoverOverPageIndex, indexOfChild);
                                    this.f17243m0 = l2;
                                    postDelayed(l2, 80L);
                                    return true;
                                }
                            } else {
                                removeCallbacks(this.f17243m0);
                                this.f17245n0 = -1;
                                return true;
                            }
                        } else {
                            A(motionEvent);
                            return true;
                        }
                    }
                    return true;
                }
                int i10 = this.f17220O;
                if (i10 == 1) {
                    int i11 = this.f17229a0;
                    int findPointerIndex2 = motionEvent.findPointerIndex(i11);
                    if (findPointerIndex2 == -1) {
                        m0();
                        b0();
                        removeCallbacks(this.f17243m0);
                        g0();
                        return true;
                    }
                    float x5 = motionEvent.getX(findPointerIndex2);
                    VelocityTracker velocityTracker2 = this.f17263z;
                    velocityTracker2.computeCurrentVelocity(1000, this.f17225T);
                    int xVelocity = (int) velocityTracker2.getXVelocity(i11);
                    int i12 = (int) (x5 - this.f17209D);
                    float measuredWidth = M(this.f17254s).getMeasuredWidth();
                    if (Math.abs(i12) > 0.4f * measuredWidth) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    float abs = Math.abs((this.f17213H + this.f17214I) - x5) + this.f17216K;
                    this.f17216K = abs;
                    if (abs > 25.0f && Math.abs(xVelocity) > this.f17244n) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (!this.f17238k) {
                        if (Math.abs(i12) > measuredWidth * 0.33f && Math.signum(xVelocity) != Math.signum(i12) && z7) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z11 = this.f17257t0;
                        if (!z11 ? i12 < 0 : i12 > 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (!z11 ? xVelocity < 0 : xVelocity > 0) {
                            z10 = true;
                        }
                        if (((z6 && !z9 && !z7) || (z7 && !z10)) && (i7 = this.f17254s) > 0) {
                            if (!z8) {
                                i7--;
                            }
                            q0(i7, xVelocity);
                        } else if (((z6 && z9 && !z7) || (z7 && z10)) && this.f17254s < getChildCount() - 1) {
                            int i13 = this.f17254s;
                            if (!z8) {
                                i13++;
                            }
                            q0(i13, xVelocity);
                        } else {
                            m0();
                        }
                        z5 = true;
                    } else {
                        if (!this.f17261x.f19614o) {
                            a(true);
                        }
                        float scaleX = getScaleX();
                        int i14 = (int) ((-xVelocity) * scaleX);
                        int scrollX = (int) (getScrollX() * scaleX);
                        C1669x2 c1669x2 = this.f17261x;
                        c1669x2.f19615p = this.f17262y;
                        int scrollY = getScrollY();
                        if (c1669x2.f19616q && !c1669x2.f19614o) {
                            if (c1669x2.f19602a == 1) {
                                currentAnimationTimeMillis = c1669x2.f19618s;
                            } else {
                                currentAnimationTimeMillis = c1669x2.f19617r - ((c1669x2.f19621v * ((int) (AnimationUtils.currentAnimationTimeMillis() - c1669x2.f19609j))) / 2000.0f);
                            }
                            float f9 = c1669x2.f19605d - c1669x2.f19603b;
                            float f10 = c1669x2.e - c1669x2.f19604c;
                            float hypot2 = (float) Math.hypot(f9, f10);
                            float f11 = (f9 / hypot2) * currentAnimationTimeMillis;
                            float f12 = (f10 / hypot2) * currentAnimationTimeMillis;
                            float f13 = i14;
                            if (Math.signum(f13) == Math.signum(f11)) {
                                float f14 = 0;
                                if (Math.signum(f14) == Math.signum(f12)) {
                                    i14 = (int) (f13 + f11);
                                    i6 = (int) (f14 + f12);
                                    c1669x2.f19602a = 1;
                                    c1669x2.f19614o = false;
                                    hypot = (float) Math.hypot(i14, i6);
                                    c1669x2.f19617r = hypot;
                                    double log = Math.log((Math.abs(hypot) * 0.35f) / (c1669x2.f19620u * c1669x2.f19622w));
                                    double d6 = C1669x2.f19599x;
                                    double d7 = d6 - 1.0d;
                                    c1669x2.f19610k = (int) (Math.exp(log / d7) * 1000.0d);
                                    c1669x2.f19609j = AnimationUtils.currentAnimationTimeMillis();
                                    c1669x2.f19603b = scrollX;
                                    c1669x2.f19604c = scrollY;
                                    if (hypot != 0.0f) {
                                        f6 = 1.0f;
                                    } else {
                                        f6 = i14 / hypot;
                                    }
                                    if (hypot != 0.0f) {
                                        f7 = i6 / hypot;
                                    }
                                    z5 = true;
                                    double exp = Math.exp((d6 / d7) * Math.log((Math.abs(hypot) * 0.35f) / (c1669x2.f19620u * c1669x2.f19622w))) * c1669x2.f19620u * c1669x2.f19622w;
                                    c1669x2.f19619t = (int) (Math.signum(hypot) * exp);
                                    c1669x2.f19606f = Integer.MIN_VALUE;
                                    c1669x2.g = Integer.MAX_VALUE;
                                    int round = scrollX + ((int) Math.round(f6 * exp));
                                    c1669x2.f19605d = round;
                                    int min = Math.min(round, c1669x2.g);
                                    c1669x2.f19605d = min;
                                    c1669x2.f19605d = Math.max(min, c1669x2.f19606f);
                                    int round2 = scrollY + ((int) Math.round(exp * f7));
                                    c1669x2.e = round2;
                                    int min2 = Math.min(round2, 0);
                                    c1669x2.e = min2;
                                    c1669x2.e = Math.max(min2, 0);
                                    postInvalidateOnAnimation();
                                }
                            }
                        }
                        i6 = 0;
                        c1669x2.f19602a = 1;
                        c1669x2.f19614o = false;
                        hypot = (float) Math.hypot(i14, i6);
                        c1669x2.f19617r = hypot;
                        double log2 = Math.log((Math.abs(hypot) * 0.35f) / (c1669x2.f19620u * c1669x2.f19622w));
                        double d62 = C1669x2.f19599x;
                        double d72 = d62 - 1.0d;
                        c1669x2.f19610k = (int) (Math.exp(log2 / d72) * 1000.0d);
                        c1669x2.f19609j = AnimationUtils.currentAnimationTimeMillis();
                        c1669x2.f19603b = scrollX;
                        c1669x2.f19604c = scrollY;
                        if (hypot != 0.0f) {
                        }
                        if (hypot != 0.0f) {
                        }
                        z5 = true;
                        double exp2 = Math.exp((d62 / d72) * Math.log((Math.abs(hypot) * 0.35f) / (c1669x2.f19620u * c1669x2.f19622w))) * c1669x2.f19620u * c1669x2.f19622w;
                        c1669x2.f19619t = (int) (Math.signum(hypot) * exp2);
                        c1669x2.f19606f = Integer.MIN_VALUE;
                        c1669x2.g = Integer.MAX_VALUE;
                        int round3 = scrollX + ((int) Math.round(f6 * exp2));
                        c1669x2.f19605d = round3;
                        int min3 = Math.min(round3, c1669x2.g);
                        c1669x2.f19605d = min3;
                        c1669x2.f19605d = Math.max(min3, c1669x2.f19606f);
                        int round22 = scrollY + ((int) Math.round(exp2 * f7));
                        c1669x2.e = round22;
                        int min22 = Math.min(round22, 0);
                        c1669x2.e = min22;
                        c1669x2.e = Math.max(min22, 0);
                        postInvalidateOnAnimation();
                    }
                    b0();
                } else {
                    z5 = true;
                    if (i10 == 2) {
                        int max = Math.max(0, this.f17254s - 1);
                        if (max != this.f17254s) {
                            n0(max);
                        } else {
                            m0();
                        }
                    } else if (i10 == 3) {
                        int min4 = Math.min(getChildCount() - 1, this.f17254s + 1);
                        if (min4 != this.f17254s) {
                            n0(min4);
                        } else {
                            m0();
                        }
                    } else if (i10 == 4) {
                        this.f17213H = motionEvent.getX();
                        float y6 = motionEvent.getY();
                        this.f17215J = y6;
                        float[] V6 = V(this, this.f17213H, y6);
                        this.f17207B = V6[0];
                        this.f17208C = V6[1];
                        t0();
                    } else if (!this.f17218M) {
                        ((Launcher) getContext()).onClick(this);
                    }
                }
                removeCallbacks(this.f17243m0);
                g0();
                return z5;
            }
            if (!this.f17261x.f19614o) {
                a(false);
            }
            float x6 = motionEvent.getX();
            this.f17213H = x6;
            this.f17209D = x6;
            float y7 = motionEvent.getY();
            this.f17215J = y7;
            this.f17210E = y7;
            this.f17211F = getScrollX();
            float[] V7 = V(this, this.f17213H, this.f17215J);
            this.f17207B = V7[0];
            this.f17208C = V7[1];
            this.f17214I = 0.0f;
            this.f17216K = 0.0f;
            this.f17229a0 = motionEvent.getPointerId(0);
            if (this.f17220O != 1) {
                return true;
            }
            a0();
            if (this.f17231c0) {
                return true;
            }
            this.f17231c0 = true;
            Y();
            return true;
        }
        int i15 = this.f17220O;
        if (i15 == 1) {
            m0();
            b0();
            g0();
        } else if (i15 != 0) {
            g0();
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p0(int i6, int i7, int i8, boolean z5, TimeInterpolator timeInterpolator) {
        int i9;
        this.f17259v = v0(i6);
        if (!this.f17231c0) {
            this.f17231c0 = true;
            Y();
        }
        awakenScrollBars(i8);
        if (!z5 && (i7 != 0 || (i9 = this.f17233e0) > this.f17260w || i9 < 0)) {
            if (i8 == 0) {
                i8 = Math.abs(i7);
            }
        } else {
            i8 = 0;
        }
        if (!this.f17261x.f19614o) {
            a(false);
        }
        if (timeInterpolator != null) {
            this.f17261x.f19615p = timeInterpolator;
        } else {
            this.f17261x.f19615p = this.f17262y;
        }
        this.f17261x.a(getUnboundedScrollX(), i7, i8);
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f17235h0;
        if (pageIndicatorSpotlight != null) {
            pageIndicatorSpotlight.setContentDescription(getPageIndicatorDescription());
            if (!this.f17249p0) {
                this.f17235h0.setActiveMarker(getNextPage());
            }
        }
        if (z5 || i8 == 0) {
            computeScroll();
            if (this.f17261x.f19614o && this.f17259v != -1) {
                computeScroll();
            }
        }
        this.f17221P = true;
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i6, Bundle bundle) {
        if (super.performAccessibilityAction(i6, bundle)) {
            return true;
        }
        if (i6 != 4096) {
            if (i6 == 8192 && getCurrentPage() > 0) {
                i0();
                return true;
            }
            return false;
        }
        if (getCurrentPage() < getPageCount() - 1) {
            j0();
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        this.f17218M = true;
        return super.performLongClick();
    }

    public final void q0(int i6, int i7) {
        int v02 = v0(i6);
        int viewportWidth = getViewportWidth() / 2;
        int O5 = O(v02) - getUnboundedScrollX();
        if (Math.abs(i7) < this.f17246o) {
            o0(v02, 750);
            return;
        }
        float min = Math.min(1.0f, (Math.abs(O5) * 1.0f) / (viewportWidth * 2));
        float f6 = viewportWidth;
        p0(v02, O5, Math.round(Math.abs(((((float) Math.sin((float) ((min - 0.5f) * 0.4712389167638204d))) * f6) + f6) / Math.max(this.f17248p, Math.abs(i7))) * 1000.0f) * 4, false, null);
    }

    public final void r0(View view) {
        int indexOfChild = indexOfChild(view);
        if (this.f17220O == 0 && indexOfChild != -1) {
            int[] iArr = this.f17228W;
            iArr[0] = 0;
            iArr[1] = getPageCount() - 1;
            K(iArr);
            this.f17247o0 = true;
            if (iArr[0] <= indexOfChild && indexOfChild <= iArr[1]) {
                View childAt = getChildAt(indexOfChild);
                this.f17241l0 = childAt;
                childAt.animate().withLayer().scaleX(1.15f).scaleY(1.15f).setDuration(100L).start();
                this.f17212G = this.f17241l0.getLeft();
                n0(getPageNearestToCenterOfScreen());
                setEnableFreeScroll(false);
                d0();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        PageIndicatorSpotlight pageIndicatorSpotlight = this.f17235h0;
        if (pageIndicatorSpotlight != null) {
            int min = Math.min(pageIndicatorSpotlight.f17281R0, 5);
            pageIndicatorSpotlight.f17281R0 = 0;
            pageIndicatorSpotlight.f17282S0 = 0;
            pageIndicatorSpotlight.U0 = 0;
            pageIndicatorSpotlight.f17283T0 = 0;
            pageIndicatorSpotlight.l0(false);
            if (min != 0) {
                pageIndicatorSpotlight.requestLayout();
            }
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        f0(indexOfChild(view));
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i6) {
        f0(i6);
        super.removeViewAt(i6);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        f0(indexOfChild(view));
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0 && indexOfChild != getCurrentPage() && !isInTouchMode()) {
            n0(indexOfChild);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0 && indexOfChild < getChildCount() && !isInTouchMode() && hasWindowFocus() && this.f17261x.f19614o && indexOfChild != this.f17254s) {
            n0(indexOfChild);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        if (z5) {
            M(this.f17254s).cancelLongPress();
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    public final void s0() {
        int i6;
        int i7 = this.f17254s;
        if (i7 >= 0 && i7 < getPageCount()) {
            i6 = O(this.f17254s);
        } else {
            i6 = 0;
        }
        scrollTo(i6, 0);
        C1669x2 c1669x2 = this.f17261x;
        c1669x2.f19605d = i6;
        c1669x2.f19612m = i6 - c1669x2.f19603b;
        c1669x2.f19614o = false;
        c1669x2.f19614o = true;
        this.f17259v = -1;
    }

    @Override // android.view.View
    public final void scrollBy(int i6, int i7) {
        scrollTo(getUnboundedScrollX() + i6, getScrollY() + i7);
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        if (this.f17238k) {
            C1669x2 c1669x2 = this.f17261x;
            if (!c1669x2.f19614o && (i6 > this.f17242m || i6 < this.f17240l)) {
                c1669x2.f19614o = true;
            }
            i6 = Math.max(Math.min(i6, this.f17242m), this.f17240l);
        }
        this.f0 = i6;
        boolean z7 = this.f17257t0;
        if (!z7 ? i6 < 0 : i6 > this.f17260w) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z7 ? i6 > this.f17260w : i6 < 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5) {
            if (z7) {
                i9 = this.f17260w;
            } else {
                i9 = 0;
            }
            super.scrollTo(i9, i7);
            if (this.f17227V) {
                this.f17232d0 = true;
                if (z7) {
                    e0(i6 - this.f17260w);
                } else {
                    e0(i6);
                }
            }
        } else if (z6) {
            if (z7) {
                i8 = 0;
            } else {
                i8 = this.f17260w;
            }
            super.scrollTo(i8, i7);
            if (this.f17227V) {
                this.f17232d0 = true;
                if (z7) {
                    e0(i6);
                } else {
                    e0(i6 - this.f17260w);
                }
            }
        } else {
            if (this.f17232d0) {
                e0(0.0f);
                this.f17232d0 = false;
            }
            this.f17233e0 = i6;
            super.scrollTo(i6, i7);
        }
        if (R()) {
            float[] U5 = U(this, this.f17207B, this.f17208C);
            this.f17213H = U5[0];
            this.f17215J = U5[1];
            t0();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int i6) {
        if (i6 != 4096) {
            super.sendAccessibilityEvent(i6);
        }
    }

    public void setCurrentPage(int i6) {
        if (!this.f17261x.f19614o) {
            a(true);
        }
        if (getChildCount() == 0) {
            return;
        }
        this.f17221P = true;
        this.f17254s = v0(i6);
        s0();
        W();
        if (this.f17220O == 0 && this.f17231c0) {
            this.f17231c0 = false;
            Z();
        }
        invalidate();
    }

    public void setDefaultInterpolator(Interpolator interpolator) {
        this.f17262y = interpolator;
        this.f17261x.f19615p = interpolator;
    }

    public void setEnableOverscroll(boolean z5) {
        this.f17227V = z5;
    }

    public void setMinScale(float f6) {
        this.f17237j0 = f6;
        this.f17239k0 = true;
        requestLayout();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17223R = onLongClickListener;
        int pageCount = getPageCount();
        for (int i6 = 0; i6 < pageCount; i6++) {
            M(i6).setOnLongClickListener(onLongClickListener);
        }
        super.setOnLongClickListener(onLongClickListener);
    }

    public void setPageSpacing(int i6) {
        this.f17206A = i6;
        requestLayout();
    }

    public void setPageSwitchListener(N2 n2) {
        this.f17230b0 = n2;
        if (n2 != null) {
            n2.onPageSwitch(M(this.f17254s), this.f17254s);
        }
    }

    public void setRestorePage(int i6) {
        this.f17256t = i6;
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleX(f6);
            if (R()) {
                float[] U5 = U(this, this.f17207B, this.f17208C);
                this.f17213H = U5[0];
                this.f17215J = U5[1];
                t0();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleY(f6);
        }
    }

    public final void t0() {
        if (this.f17241l0 != null) {
            float left = (this.f17212G - this.f17241l0.getLeft()) + (getScrollX() - this.f17211F) + (this.f17213H - this.f17209D);
            float f6 = this.f17215J - this.f17210E;
            this.f17241l0.setTranslationX(left);
            this.f17241l0.setTranslationY(f6);
        }
    }

    public final void u0() {
        int[] iArr = this.f17228W;
        K(iArr);
        if (this.f17257t0) {
            this.f17240l = O(iArr[1]);
            this.f17242m = O(iArr[0]);
        } else {
            this.f17240l = O(iArr[0]);
            this.f17242m = O(iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.M2, android.view.ViewGroup$LayoutParams] */
    public final void v(CellLayout cellLayout, int i6) {
        int pageCount;
        ?? layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.f17183a = true;
        if (i6 == 0) {
            pageCount = 0;
        } else {
            pageCount = getPageCount();
        }
        super.addView(cellLayout, pageCount, (ViewGroup.LayoutParams) layoutParams);
    }

    public final int v0(int i6) {
        if (this.f17238k) {
            int[] iArr = this.f17228W;
            K(iArr);
            i6 = Math.max(iArr[0], Math.min(i6, iArr[1]));
        }
        return Math.max(0, Math.min(i6, getPageCount() - 1));
    }

    public final void y(float f6) {
        int round;
        if (Float.compare(f6, 0.0f) == 0) {
            return;
        }
        int viewportWidth = getViewportWidth();
        DecelerateInterpolator decelerateInterpolator = w3.Y.f24718a;
        if (Float.compare(f6, 0.0f) == 0) {
            round = 0;
        } else {
            float f7 = viewportWidth;
            float f8 = f6 / f7;
            float interpolation = w3.Y.f24718a.getInterpolation(Math.abs(f8)) * (f8 / Math.abs(f8));
            if (Math.abs(interpolation) >= 1.0f) {
                interpolation /= Math.abs(interpolation);
            }
            round = Math.round(interpolation * 0.36f * f7);
        }
        if (f6 < 0.0f) {
            this.f17233e0 = round;
            super.scrollTo(round, getScrollY());
        } else {
            int i6 = this.f17260w + round;
            this.f17233e0 = i6;
            super.scrollTo(i6, getScrollY());
        }
        invalidate();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.luutinhit.launcher6.M2, android.view.ViewGroup$LayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ?? layoutParams2 = new ViewGroup.LayoutParams(layoutParams);
        layoutParams2.f17183a = false;
        return layoutParams2;
    }
}
