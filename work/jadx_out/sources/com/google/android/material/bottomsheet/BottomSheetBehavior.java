package com.google.android.material.bottomsheet;

import B.c;
import B.f;
import D.b;
import E1.h;
import I3.a;
import O.C0068a;
import O.C0069b;
import O.G;
import O.I;
import O.S;
import P2.g;
import P2.k;
import V.e;
import V1.l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.appslibrary.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import s2.AbstractC2111a;
import y2.C2252a;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends c {

    /* renamed from: A, reason: collision with root package name */
    public final int f16056A;

    /* renamed from: B, reason: collision with root package name */
    public int f16057B;

    /* renamed from: C, reason: collision with root package name */
    public int f16058C;

    /* renamed from: D, reason: collision with root package name */
    public final float f16059D;

    /* renamed from: E, reason: collision with root package name */
    public int f16060E;

    /* renamed from: F, reason: collision with root package name */
    public final float f16061F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f16062G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f16063H;

    /* renamed from: I, reason: collision with root package name */
    public final boolean f16064I;

    /* renamed from: J, reason: collision with root package name */
    public int f16065J;

    /* renamed from: K, reason: collision with root package name */
    public e f16066K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f16067L;

    /* renamed from: M, reason: collision with root package name */
    public int f16068M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f16069N;

    /* renamed from: O, reason: collision with root package name */
    public int f16070O;

    /* renamed from: P, reason: collision with root package name */
    public int f16071P;

    /* renamed from: Q, reason: collision with root package name */
    public int f16072Q;

    /* renamed from: R, reason: collision with root package name */
    public WeakReference f16073R;

    /* renamed from: S, reason: collision with root package name */
    public WeakReference f16074S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f16075T;

    /* renamed from: U, reason: collision with root package name */
    public VelocityTracker f16076U;

    /* renamed from: V, reason: collision with root package name */
    public int f16077V;

    /* renamed from: W, reason: collision with root package name */
    public int f16078W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f16079X;

    /* renamed from: Y, reason: collision with root package name */
    public HashMap f16080Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f16081Z;

    /* renamed from: a, reason: collision with root package name */
    public final int f16082a;

    /* renamed from: a0, reason: collision with root package name */
    public final o f16083a0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16084b;

    /* renamed from: c, reason: collision with root package name */
    public final float f16085c;

    /* renamed from: d, reason: collision with root package name */
    public int f16086d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public int f16087f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final g f16088h;

    /* renamed from: i, reason: collision with root package name */
    public final ColorStateList f16089i;

    /* renamed from: j, reason: collision with root package name */
    public final int f16090j;

    /* renamed from: k, reason: collision with root package name */
    public final int f16091k;

    /* renamed from: l, reason: collision with root package name */
    public int f16092l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f16093m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f16094n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f16095o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f16096p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f16097q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f16098r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f16099s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f16100t;

    /* renamed from: u, reason: collision with root package name */
    public int f16101u;

    /* renamed from: v, reason: collision with root package name */
    public int f16102v;

    /* renamed from: w, reason: collision with root package name */
    public final k f16103w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16104x;

    /* renamed from: y, reason: collision with root package name */
    public final l f16105y;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f16106z;

    public BottomSheetBehavior() {
        this.f16082a = 0;
        this.f16084b = true;
        this.f16090j = -1;
        this.f16091k = -1;
        this.f16105y = new l(this);
        this.f16059D = 0.5f;
        this.f16061F = -1.0f;
        this.f16064I = true;
        this.f16065J = 4;
        this.f16075T = new ArrayList();
        this.f16081Z = -1;
        this.f16083a0 = new o(2, this);
    }

    public static View v(View view) {
        WeakHashMap weakHashMap = S.f2213a;
        if (I.i(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View v5 = v(viewGroup.getChildAt(i6));
                if (v5 != null) {
                    return v5;
                }
            }
            return null;
        }
        return null;
    }

    public static int w(int i6, int i7, int i8, int i9) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, i7, i9);
        if (i8 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i8 = Math.min(size, i8);
            }
            return View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i8), 1073741824);
    }

    public final void A(int i6) {
        String str;
        int i7;
        if (i6 != 1 && i6 != 2) {
            if (!this.f16062G && i6 == 5) {
                return;
            }
            if (i6 == 6 && this.f16084b && y(i6) <= this.f16057B) {
                i7 = 3;
            } else {
                i7 = i6;
            }
            WeakReference weakReference = this.f16073R;
            if (weakReference != null && weakReference.get() != null) {
                View view = (View) this.f16073R.get();
                b bVar = new b(this, view, i7, 8, false);
                ViewParent parent = view.getParent();
                if (parent != null && parent.isLayoutRequested()) {
                    WeakHashMap weakHashMap = S.f2213a;
                    if (view.isAttachedToWindow()) {
                        view.post(bVar);
                        return;
                    }
                }
                bVar.run();
                return;
            }
            B(i6);
            return;
        }
        StringBuilder sb = new StringBuilder("STATE_");
        if (i6 == 1) {
            str = "DRAGGING";
        } else {
            str = "SETTLING";
        }
        throw new IllegalArgumentException(Up.q(sb, str, " should not be set externally."));
    }

    public final void B(int i6) {
        if (this.f16065J != i6) {
            this.f16065J = i6;
            if (i6 != 4 && i6 != 3 && i6 != 6) {
                boolean z5 = this.f16062G;
            }
            WeakReference weakReference = this.f16073R;
            if (weakReference == null || ((View) weakReference.get()) == null) {
                return;
            }
            if (i6 == 3) {
                G(true);
            } else if (i6 == 6 || i6 == 5 || i6 == 4) {
                G(false);
            }
            F(i6);
            ArrayList arrayList = this.f16075T;
            if (arrayList.size() <= 0) {
                E();
                return;
            }
            throw AbstractC1854a.l(0, arrayList);
        }
    }

    public final boolean C(View view, float f6) {
        if (this.f16063H) {
            return true;
        }
        if (view.getTop() < this.f16060E) {
            return false;
        }
        if (Math.abs(((f6 * 0.1f) + view.getTop()) - this.f16060E) / t() > 0.5f) {
            return true;
        }
        return false;
    }

    public final void D(int i6, View view, boolean z5) {
        int y5 = y(i6);
        e eVar = this.f16066K;
        if (eVar != null && (!z5 ? eVar.s(view, view.getLeft(), y5) : eVar.q(view.getLeft(), y5))) {
            B(2);
            F(i6);
            this.f16105y.d(i6);
            return;
        }
        B(i6);
    }

    public final void E() {
        View view;
        int i6;
        boolean z5;
        C0069b c0069b;
        WeakReference weakReference = this.f16073R;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            S.m(524288, view);
            S.h(0, view);
            S.m(262144, view);
            S.h(0, view);
            S.m(1048576, view);
            S.h(0, view);
            int i7 = this.f16081Z;
            if (i7 != -1) {
                S.m(i7, view);
                S.h(0, view);
            }
            int i8 = 6;
            if (!this.f16084b && this.f16065J != 6) {
                String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
                h hVar = new h(i8, this);
                ArrayList e = S.e(view);
                int i9 = 0;
                while (true) {
                    if (i9 < e.size()) {
                        if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((P.e) e.get(i9)).f2377a).getLabel())) {
                            i6 = ((P.e) e.get(i9)).a();
                            break;
                        }
                        i9++;
                    } else {
                        int i10 = -1;
                        for (int i11 = 0; i11 < 32 && i10 == -1; i11++) {
                            int i12 = S.e[i11];
                            boolean z6 = true;
                            for (int i13 = 0; i13 < e.size(); i13++) {
                                if (((P.e) e.get(i13)).a() != i12) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                z6 &= z5;
                            }
                            if (z6) {
                                i10 = i12;
                            }
                        }
                        i6 = i10;
                    }
                }
                if (i6 != -1) {
                    P.e eVar = new P.e(null, i6, string, hVar, null);
                    View.AccessibilityDelegate d6 = S.d(view);
                    if (d6 == null) {
                        c0069b = null;
                    } else if (d6 instanceof C0068a) {
                        c0069b = ((C0068a) d6).f2232a;
                    } else {
                        c0069b = new C0069b(d6);
                    }
                    if (c0069b == null) {
                        c0069b = new C0069b();
                    }
                    S.p(view, c0069b);
                    S.m(eVar.a(), view);
                    S.e(view).add(eVar);
                    S.h(0, view);
                }
                this.f16081Z = i6;
            }
            if (this.f16062G) {
                int i14 = 5;
                if (this.f16065J != 5) {
                    S.n(view, P.e.f2374l, new h(i14, this));
                }
            }
            int i15 = this.f16065J;
            int i16 = 4;
            int i17 = 3;
            if (i15 != 3) {
                if (i15 != 4) {
                    if (i15 != 6) {
                        return;
                    }
                    S.n(view, P.e.f2373k, new h(i16, this));
                    S.n(view, P.e.f2372j, new h(i17, this));
                    return;
                }
                if (this.f16084b) {
                    i8 = 3;
                }
                S.n(view, P.e.f2372j, new h(i8, this));
                return;
            }
            if (this.f16084b) {
                i8 = 4;
            }
            S.n(view, P.e.f2373k, new h(i8, this));
        }
    }

    public final void F(int i6) {
        boolean z5;
        float f6;
        ValueAnimator valueAnimator = this.f16106z;
        if (i6 != 2) {
            if (i6 == 3) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (this.f16104x != z5) {
                this.f16104x = z5;
                if (this.f16088h != null && valueAnimator != null) {
                    if (valueAnimator.isRunning()) {
                        valueAnimator.reverse();
                        return;
                    }
                    if (z5) {
                        f6 = 0.0f;
                    } else {
                        f6 = 1.0f;
                    }
                    valueAnimator.setFloatValues(1.0f - f6, f6);
                    valueAnimator.start();
                }
            }
        }
    }

    public final void G(boolean z5) {
        WeakReference weakReference = this.f16073R;
        if (weakReference != null) {
            ViewParent parent = ((View) weakReference.get()).getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z5) {
                    if (this.f16080Y == null) {
                        this.f16080Y = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = coordinatorLayout.getChildAt(i6);
                    if (childAt != this.f16073R.get() && z5) {
                        this.f16080Y.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z5) {
                    this.f16080Y = null;
                }
            }
        }
    }

    public final void H() {
        View view;
        if (this.f16073R != null) {
            s();
            if (this.f16065J == 4 && (view = (View) this.f16073R.get()) != null) {
                view.requestLayout();
            }
        }
    }

    @Override // B.c
    public final void c(f fVar) {
        this.f16073R = null;
        this.f16066K = null;
    }

    @Override // B.c
    public final void e() {
        this.f16073R = null;
        this.f16066K = null;
    }

    @Override // B.c
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5;
        View view2;
        e eVar;
        if (view.isShown() && this.f16064I) {
            int actionMasked = motionEvent.getActionMasked();
            View view3 = null;
            if (actionMasked == 0) {
                this.f16077V = -1;
                VelocityTracker velocityTracker = this.f16076U;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f16076U = null;
                }
            }
            if (this.f16076U == null) {
                this.f16076U = VelocityTracker.obtain();
            }
            this.f16076U.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.f16079X = false;
                    this.f16077V = -1;
                    if (this.f16067L) {
                        this.f16067L = false;
                        return false;
                    }
                }
            } else {
                int x2 = (int) motionEvent.getX();
                this.f16078W = (int) motionEvent.getY();
                if (this.f16065J != 2) {
                    WeakReference weakReference = this.f16074S;
                    if (weakReference != null) {
                        view2 = (View) weakReference.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null && coordinatorLayout.h(view2, x2, this.f16078W)) {
                        this.f16077V = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.f16079X = true;
                    }
                }
                if (this.f16077V == -1 && !coordinatorLayout.h(view, x2, this.f16078W)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f16067L = z5;
            }
            if (this.f16067L || (eVar = this.f16066K) == null || !eVar.r(motionEvent)) {
                WeakReference weakReference2 = this.f16074S;
                if (weakReference2 != null) {
                    view3 = (View) weakReference2.get();
                }
                if (actionMasked != 2 || view3 == null || this.f16067L || this.f16065J == 1 || coordinatorLayout.h(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f16066K == null || Math.abs(this.f16078W - motionEvent.getY()) <= this.f16066K.f3615b) {
                    return false;
                }
            }
            return true;
        }
        this.f16067L = true;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [I2.F, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, android.view.View$OnAttachStateChangeListener] */
    @Override // B.c
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        boolean z5;
        boolean z6;
        float f6;
        int i7 = 2;
        g gVar = this.f16088h;
        WeakHashMap weakHashMap = S.f2213a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f16073R == null) {
            this.f16087f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            if (Build.VERSION.SDK_INT >= 29 && !this.f16093m && !this.e) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (this.f16094n || this.f16095o || this.f16096p || this.f16098r || this.f16099s || this.f16100t || z5) {
                M.f fVar = new M.f(this, z5);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                ?? obj = new Object();
                obj.f1553a = paddingStart;
                obj.f1554b = paddingEnd;
                obj.f1555c = paddingBottom;
                I.m(view, new g2.g(i7, fVar, (Object) obj));
                if (view.isAttachedToWindow()) {
                    G.c(view);
                } else {
                    view.addOnAttachStateChangeListener(new Object());
                }
            }
            this.f16073R = new WeakReference(view);
            if (gVar != null) {
                view.setBackground(gVar);
                float f7 = this.f16061F;
                if (f7 == -1.0f) {
                    f7 = I.e(view);
                }
                gVar.j(f7);
                if (this.f16065J == 3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f16104x = z6;
                if (z6) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                P2.f fVar2 = gVar.f2426k;
                if (fVar2.f2410i != f6) {
                    fVar2.f2410i = f6;
                    gVar.f2430o = true;
                    gVar.invalidateSelf();
                }
            } else {
                ColorStateList colorStateList = this.f16089i;
                if (colorStateList != null) {
                    S.r(view, colorStateList);
                }
            }
            E();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f16066K == null) {
            this.f16066K = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f16083a0);
        }
        int top = view.getTop();
        coordinatorLayout.j(i6, view);
        this.f16071P = coordinatorLayout.getWidth();
        this.f16072Q = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f16070O = height;
        int i8 = this.f16072Q;
        int i9 = i8 - height;
        int i10 = this.f16102v;
        if (i9 < i10) {
            if (this.f16097q) {
                this.f16070O = i8;
            } else {
                this.f16070O = i8 - i10;
            }
        }
        this.f16057B = Math.max(0, i8 - this.f16070O);
        this.f16058C = (int) ((1.0f - this.f16059D) * this.f16072Q);
        s();
        int i11 = this.f16065J;
        if (i11 == 3) {
            S.j(x(), view);
        } else if (i11 == 6) {
            S.j(this.f16058C, view);
        } else if (this.f16062G && i11 == 5) {
            S.j(this.f16072Q, view);
        } else if (i11 == 4) {
            S.j(this.f16060E, view);
        } else if (i11 == 1 || i11 == 2) {
            S.j(top - view.getTop(), view);
        }
        this.f16074S = new WeakReference(v(view));
        ArrayList arrayList = this.f16075T;
        if (arrayList.size() <= 0) {
            return true;
        }
        throw AbstractC1854a.l(0, arrayList);
    }

    @Override // B.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(w(i6, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, this.f16090j, marginLayoutParams.width), w(i8, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f16091k, marginLayoutParams.height));
        return true;
    }

    @Override // B.c
    public final boolean i(View view, View view2, float f6) {
        WeakReference weakReference = this.f16074S;
        if (weakReference != null && view2 == weakReference.get() && this.f16065J != 3) {
            return true;
        }
        return false;
    }

    @Override // B.c
    public final void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
        View view3;
        if (i8 != 1) {
            WeakReference weakReference = this.f16074S;
            if (weakReference != null) {
                view3 = (View) weakReference.get();
            } else {
                view3 = null;
            }
            if (view2 == view3) {
                int top = view.getTop();
                int i9 = top - i7;
                if (i7 > 0) {
                    if (i9 < x()) {
                        int x2 = top - x();
                        iArr[1] = x2;
                        S.j(-x2, view);
                        B(3);
                    } else if (this.f16064I) {
                        iArr[1] = i7;
                        S.j(-i7, view);
                        B(1);
                    } else {
                        return;
                    }
                } else if (i7 < 0 && !view2.canScrollVertically(-1)) {
                    int i10 = this.f16060E;
                    if (i9 > i10 && !this.f16062G) {
                        int i11 = top - i10;
                        iArr[1] = i11;
                        S.j(-i11, view);
                        B(4);
                    } else {
                        if (!this.f16064I) {
                            return;
                        }
                        iArr[1] = i7;
                        S.j(-i7, view);
                        B(1);
                    }
                }
                u(view.getTop());
                this.f16068M = i7;
                this.f16069N = true;
            }
        }
    }

    @Override // B.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
    }

    @Override // B.c
    public final void n(View view, Parcelable parcelable) {
        C2252a c2252a = (C2252a) parcelable;
        int i6 = this.f16082a;
        if (i6 != 0) {
            if (i6 == -1 || (i6 & 1) == 1) {
                this.f16086d = c2252a.f25127n;
            }
            if (i6 == -1 || (i6 & 2) == 2) {
                this.f16084b = c2252a.f25128o;
            }
            if (i6 == -1 || (i6 & 4) == 4) {
                this.f16062G = c2252a.f25129p;
            }
            if (i6 == -1 || (i6 & 8) == 8) {
                this.f16063H = c2252a.f25130q;
            }
        }
        int i7 = c2252a.f25126m;
        if (i7 != 1 && i7 != 2) {
            this.f16065J = i7;
        } else {
            this.f16065J = 4;
        }
    }

    @Override // B.c
    public final Parcelable o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C2252a(this);
    }

    @Override // B.c
    public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        this.f16068M = 0;
        this.f16069N = false;
        if ((i6 & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.getTop() <= r2.f16058C) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f16057B) < java.lang.Math.abs(r3 - r2.f16060E)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r3 < java.lang.Math.abs(r3 - r2.f16060E)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f16060E)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f16058C) < java.lang.Math.abs(r3 - r2.f16060E)) goto L50;
     */
    @Override // B.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
        float yVelocity;
        int i7 = 3;
        if (view.getTop() == x()) {
            B(3);
            return;
        }
        WeakReference weakReference = this.f16074S;
        if (weakReference != null && view2 == weakReference.get() && this.f16069N) {
            if (this.f16068M > 0) {
                if (!this.f16084b) {
                }
                D(i7, view, false);
                this.f16069N = false;
            }
            if (this.f16062G) {
                VelocityTracker velocityTracker = this.f16076U;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f16085c);
                    yVelocity = this.f16076U.getYVelocity(this.f16077V);
                }
                if (C(view, yVelocity)) {
                    i7 = 5;
                    D(i7, view, false);
                    this.f16069N = false;
                }
            }
            if (this.f16068M == 0) {
                int top = view.getTop();
                if (!this.f16084b) {
                    int i8 = this.f16058C;
                    if (top < i8) {
                    }
                    i7 = 6;
                }
            } else {
                if (!this.f16084b) {
                    int top2 = view.getTop();
                }
                i7 = 4;
            }
            D(i7, view, false);
            this.f16069N = false;
        }
    }

    @Override // B.c
    public final boolean r(View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i6 = this.f16065J;
        if (i6 == 1 && actionMasked == 0) {
            return true;
        }
        e eVar = this.f16066K;
        if (eVar != null && (this.f16064I || i6 == 1)) {
            eVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.f16077V = -1;
            VelocityTracker velocityTracker = this.f16076U;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f16076U = null;
            }
        }
        if (this.f16076U == null) {
            this.f16076U = VelocityTracker.obtain();
        }
        this.f16076U.addMovement(motionEvent);
        if (this.f16066K != null && ((this.f16064I || this.f16065J == 1) && actionMasked == 2 && !this.f16067L)) {
            float abs = Math.abs(this.f16078W - motionEvent.getY());
            e eVar2 = this.f16066K;
            if (abs > eVar2.f3615b) {
                eVar2.b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f16067L;
    }

    public final void s() {
        int t5 = t();
        if (this.f16084b) {
            this.f16060E = Math.max(this.f16072Q - t5, this.f16057B);
        } else {
            this.f16060E = this.f16072Q - t5;
        }
    }

    public final int t() {
        int i6;
        if (this.e) {
            return Math.min(Math.max(this.f16087f, this.f16072Q - ((this.f16071P * 9) / 16)), this.f16070O) + this.f16101u;
        }
        if (!this.f16093m && !this.f16094n && (i6 = this.f16092l) > 0) {
            return Math.max(this.f16086d, i6 + this.g);
        }
        return this.f16086d + this.f16101u;
    }

    public final void u(int i6) {
        if (((View) this.f16073R.get()) != null) {
            ArrayList arrayList = this.f16075T;
            if (!arrayList.isEmpty()) {
                int i7 = this.f16060E;
                if (i6 <= i7 && i7 != x()) {
                    x();
                }
                if (arrayList.size() > 0) {
                    throw AbstractC1854a.l(0, arrayList);
                }
            }
        }
    }

    public final int x() {
        int i6;
        if (this.f16084b) {
            return this.f16057B;
        }
        int i7 = this.f16056A;
        if (this.f16097q) {
            i6 = 0;
        } else {
            i6 = this.f16102v;
        }
        return Math.max(i7, i6);
    }

    public final int y(int i6) {
        if (i6 != 3) {
            if (i6 != 4) {
                if (i6 != 5) {
                    if (i6 == 6) {
                        return this.f16058C;
                    }
                    throw new IllegalArgumentException(Up.j(i6, "Invalid state to get top offset: "));
                }
                return this.f16072Q;
            }
            return this.f16060E;
        }
        return x();
    }

    public final void z(int i6) {
        if (i6 == -1) {
            if (!this.e) {
                this.e = true;
            } else {
                return;
            }
        } else {
            if (!this.e && this.f16086d == i6) {
                return;
            }
            this.e = false;
            this.f16086d = Math.max(0, i6);
        }
        H();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i6;
        int i7 = 6;
        this.f16082a = 0;
        this.f16084b = true;
        this.f16090j = -1;
        this.f16091k = -1;
        this.f16105y = new l(this);
        this.f16059D = 0.5f;
        this.f16061F = -1.0f;
        this.f16064I = true;
        this.f16065J = 4;
        this.f16075T = new ArrayList();
        this.f16081Z = -1;
        this.f16083a0 = new o(2, this);
        this.g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f24007b);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f16089i = e5.b.v(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(20)) {
            this.f16103w = k.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        k kVar = this.f16103w;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f16088h = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f16089i;
            if (colorStateList != null) {
                this.f16088h.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f16088h.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16106z = ofFloat;
        ofFloat.setDuration(500L);
        this.f16106z.addUpdateListener(new a(i7, this));
        this.f16061F = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f16090j = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f16091k = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue != null && (i6 = peekValue.data) == -1) {
            z(i6);
        } else {
            z(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z5 = obtainStyledAttributes.getBoolean(8, false);
        if (this.f16062G != z5) {
            this.f16062G = z5;
            if (!z5 && this.f16065J == 5) {
                A(4);
            }
            E();
        }
        this.f16093m = obtainStyledAttributes.getBoolean(12, false);
        boolean z6 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f16084b != z6) {
            this.f16084b = z6;
            if (this.f16073R != null) {
                s();
            }
            B((this.f16084b && this.f16065J == 6) ? 3 : this.f16065J);
            E();
        }
        this.f16063H = obtainStyledAttributes.getBoolean(11, false);
        this.f16064I = obtainStyledAttributes.getBoolean(4, true);
        this.f16082a = obtainStyledAttributes.getInt(10, 0);
        float f6 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f6 > 0.0f && f6 < 1.0f) {
            this.f16059D = f6;
            if (this.f16073R != null) {
                this.f16058C = (int) ((1.0f - f6) * this.f16072Q);
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
            if (peekValue2 != null && peekValue2.type == 16) {
                int i8 = peekValue2.data;
                if (i8 >= 0) {
                    this.f16056A = i8;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f16056A = dimensionPixelOffset;
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f16094n = obtainStyledAttributes.getBoolean(16, false);
            this.f16095o = obtainStyledAttributes.getBoolean(17, false);
            this.f16096p = obtainStyledAttributes.getBoolean(18, false);
            this.f16097q = obtainStyledAttributes.getBoolean(19, true);
            this.f16098r = obtainStyledAttributes.getBoolean(13, false);
            this.f16099s = obtainStyledAttributes.getBoolean(14, false);
            this.f16100t = obtainStyledAttributes.getBoolean(15, false);
            obtainStyledAttributes.recycle();
            this.f16085c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
