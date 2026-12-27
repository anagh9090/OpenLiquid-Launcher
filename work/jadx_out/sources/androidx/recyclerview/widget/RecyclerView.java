package androidx.recyclerview.widget;

import A3.g;
import D.w;
import K.i;
import O.C0080m;
import O.C0083p;
import O.I;
import O.L;
import O.S;
import O.T;
import T.a;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.emoji2.text.e;
import androidx.media.j;
import com.google.android.gms.ads.internal.util.p;
import com.google.android.gms.internal.ads.Up;
import com.google.android.material.datepicker.c;
import d1.C1708b;
import e5.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import m2.h;
import q0.AbstractC2021a;
import r.C2041g;
import r.C2042h;
import r.C2044j;
import r0.AbstractC2049D;
import r0.AbstractC2053H;
import r0.AbstractC2054I;
import r0.AbstractC2055J;
import r0.AbstractC2057L;
import r0.AbstractC2060O;
import r0.AbstractC2062Q;
import r0.C2046A;
import r0.C2048C;
import r0.C2058M;
import r0.C2064T;
import r0.C2065U;
import r0.C2066a;
import r0.C2073h;
import r0.C2074i;
import r0.C2089x;
import r0.C2091z;
import r0.InterfaceC2052G;
import r0.InterfaceC2059N;
import r0.InterfaceC2061P;
import r0.RunnableC2047B;
import r0.RunnableC2076k;
import r0.V;
import r0.W;
import r0.X;
import r0.Z;
import r0.a0;
import r0.b0;
import r0.c0;
import r0.d0;
import r0.e0;
import r0.g0;
import r0.n0;
import u.f;
import w4.AbstractC2212i;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* renamed from: K0, reason: collision with root package name */
    public static boolean f6391K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public static boolean f6392L0 = false;

    /* renamed from: M0, reason: collision with root package name */
    public static final int[] f6393M0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: N0, reason: collision with root package name */
    public static final float f6394N0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: O0, reason: collision with root package name */
    public static final boolean f6395O0;

    /* renamed from: P0, reason: collision with root package name */
    public static final boolean f6396P0;

    /* renamed from: Q0, reason: collision with root package name */
    public static final boolean f6397Q0;

    /* renamed from: R0, reason: collision with root package name */
    public static final Class[] f6398R0;

    /* renamed from: S0, reason: collision with root package name */
    public static final g f6399S0;

    /* renamed from: T0, reason: collision with root package name */
    public static final b0 f6400T0;

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f6401A;

    /* renamed from: A0, reason: collision with root package name */
    public C0080m f6402A0;

    /* renamed from: B, reason: collision with root package name */
    public InterfaceC2061P f6403B;

    /* renamed from: B0, reason: collision with root package name */
    public final int[] f6404B0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f6405C;

    /* renamed from: C0, reason: collision with root package name */
    public final int[] f6406C0;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6407D;

    /* renamed from: D0, reason: collision with root package name */
    public final int[] f6408D0;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6409E;

    /* renamed from: E0, reason: collision with root package name */
    public final ArrayList f6410E0;

    /* renamed from: F, reason: collision with root package name */
    public int f6411F;

    /* renamed from: F0, reason: collision with root package name */
    public final RunnableC2047B f6412F0;

    /* renamed from: G, reason: collision with root package name */
    public boolean f6413G;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f6414G0;

    /* renamed from: H, reason: collision with root package name */
    public boolean f6415H;

    /* renamed from: H0, reason: collision with root package name */
    public int f6416H0;

    /* renamed from: I, reason: collision with root package name */
    public boolean f6417I;

    /* renamed from: I0, reason: collision with root package name */
    public int f6418I0;

    /* renamed from: J, reason: collision with root package name */
    public int f6419J;

    /* renamed from: J0, reason: collision with root package name */
    public final C2048C f6420J0;

    /* renamed from: K, reason: collision with root package name */
    public boolean f6421K;

    /* renamed from: L, reason: collision with root package name */
    public final AccessibilityManager f6422L;

    /* renamed from: M, reason: collision with root package name */
    public ArrayList f6423M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f6424N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6425O;

    /* renamed from: P, reason: collision with root package name */
    public int f6426P;

    /* renamed from: Q, reason: collision with root package name */
    public int f6427Q;

    /* renamed from: R, reason: collision with root package name */
    public AbstractC2053H f6428R;

    /* renamed from: S, reason: collision with root package name */
    public EdgeEffect f6429S;

    /* renamed from: T, reason: collision with root package name */
    public EdgeEffect f6430T;

    /* renamed from: U, reason: collision with root package name */
    public EdgeEffect f6431U;

    /* renamed from: V, reason: collision with root package name */
    public EdgeEffect f6432V;

    /* renamed from: W, reason: collision with root package name */
    public AbstractC2054I f6433W;

    /* renamed from: a0, reason: collision with root package name */
    public int f6434a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f6435b0;

    /* renamed from: c0, reason: collision with root package name */
    public VelocityTracker f6436c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f6437d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f6438e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f6439g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f6440h0;

    /* renamed from: i0, reason: collision with root package name */
    public AbstractC2060O f6441i0;

    /* renamed from: j0, reason: collision with root package name */
    public final int f6442j0;

    /* renamed from: k, reason: collision with root package name */
    public final float f6443k;

    /* renamed from: k0, reason: collision with root package name */
    public final int f6444k0;

    /* renamed from: l, reason: collision with root package name */
    public final W f6445l;

    /* renamed from: l0, reason: collision with root package name */
    public final float f6446l0;

    /* renamed from: m, reason: collision with root package name */
    public final C2065U f6447m;

    /* renamed from: m0, reason: collision with root package name */
    public final float f6448m0;

    /* renamed from: n, reason: collision with root package name */
    public X f6449n;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f6450n0;

    /* renamed from: o, reason: collision with root package name */
    public final c f6451o;

    /* renamed from: o0, reason: collision with root package name */
    public final d0 f6452o0;

    /* renamed from: p, reason: collision with root package name */
    public final p f6453p;

    /* renamed from: p0, reason: collision with root package name */
    public RunnableC2076k f6454p0;

    /* renamed from: q, reason: collision with root package name */
    public final h f6455q;

    /* renamed from: q0, reason: collision with root package name */
    public final C2041g f6456q0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6457r;

    /* renamed from: r0, reason: collision with root package name */
    public final a0 f6458r0;

    /* renamed from: s, reason: collision with root package name */
    public final RunnableC2047B f6459s;

    /* renamed from: s0, reason: collision with root package name */
    public AbstractC2062Q f6460s0;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f6461t;

    /* renamed from: t0, reason: collision with root package name */
    public ArrayList f6462t0;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f6463u;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f6464u0;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f6465v;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f6466v0;

    /* renamed from: w, reason: collision with root package name */
    public AbstractC2049D f6467w;

    /* renamed from: w0, reason: collision with root package name */
    public final C2048C f6468w0;

    /* renamed from: x, reason: collision with root package name */
    public AbstractC2057L f6469x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f6470x0;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList f6471y;

    /* renamed from: y0, reason: collision with root package name */
    public g0 f6472y0;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f6473z;

    /* renamed from: z0, reason: collision with root package name */
    public final int[] f6474z0;

    /* JADX WARN: Type inference failed for: r0v4, types: [r0.b0, java.lang.Object] */
    static {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            z5 = true;
        } else {
            z5 = false;
        }
        f6395O0 = z5;
        f6396P0 = true;
        f6397Q0 = true;
        Class cls = Integer.TYPE;
        f6398R0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f6399S0 = new g(7);
        f6400T0 = new Object();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.renderscript.R.attr.recyclerViewStyle);
    }

    public static RecyclerView L(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            RecyclerView L5 = L(viewGroup.getChildAt(i6));
            if (L5 != null) {
                return L5;
            }
        }
        return null;
    }

    public static int Q(View view) {
        e0 S5 = S(view);
        if (S5 != null) {
            return S5.f();
        }
        return -1;
    }

    public static e0 S(View view) {
        if (view == null) {
            return null;
        }
        return ((C2058M) view.getLayoutParams()).f23611a;
    }

    public static void T(View view, Rect rect) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        Rect rect2 = c2058m.f23612b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c2058m).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c2058m).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c2058m).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c2058m).bottomMargin);
    }

    private C0080m getScrollingChildHelper() {
        if (this.f6402A0 == null) {
            this.f6402A0 = new C0080m(this);
        }
        return this.f6402A0;
    }

    public static void o(e0 e0Var) {
        WeakReference weakReference = e0Var.f23682l;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view != e0Var.f23681k) {
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                } else {
                    return;
                }
            }
            e0Var.f23682l = null;
        }
    }

    public static int r(int i6, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i7) {
        if (i6 > 0 && edgeEffect != null && b.y(edgeEffect) != 0.0f) {
            int round = Math.round(b.D(edgeEffect, ((-i6) * 4.0f) / i7, 0.5f) * ((-i7) / 4.0f));
            if (round != i6) {
                edgeEffect.finish();
            }
            return i6 - round;
        }
        if (i6 < 0 && edgeEffect2 != null && b.y(edgeEffect2) != 0.0f) {
            float f6 = i7;
            int round2 = Math.round(b.D(edgeEffect2, (i6 * 4.0f) / f6, 0.5f) * (f6 / 4.0f));
            if (round2 != i6) {
                edgeEffect2.finish();
            }
            return i6 - round2;
        }
        return i6;
    }

    public static void setDebugAssertionsEnabled(boolean z5) {
        f6391K0 = z5;
    }

    public static void setVerboseLoggingEnabled(boolean z5) {
        f6392L0 = z5;
    }

    public final void A(int i6, int i7) {
        this.f6427Q++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i6, scrollY - i7);
        AbstractC2062Q abstractC2062Q = this.f6460s0;
        if (abstractC2062Q != null) {
            abstractC2062Q.b(this, i6, i7);
        }
        ArrayList arrayList = this.f6462t0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC2062Q) this.f6462t0.get(size)).b(this, i6, i7);
            }
        }
        this.f6427Q--;
    }

    public final void B() {
        if (this.f6432V != null) {
            return;
        }
        EdgeEffect a6 = this.f6428R.a(this, 3);
        this.f6432V = a6;
        if (this.f6457r) {
            a6.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a6.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void C() {
        if (this.f6429S != null) {
            return;
        }
        EdgeEffect a6 = this.f6428R.a(this, 0);
        this.f6429S = a6;
        if (this.f6457r) {
            a6.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a6.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void E() {
        if (this.f6431U != null) {
            return;
        }
        EdgeEffect a6 = this.f6428R.a(this, 2);
        this.f6431U = a6;
        if (this.f6457r) {
            a6.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            a6.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void F() {
        if (this.f6430T != null) {
            return;
        }
        EdgeEffect a6 = this.f6428R.a(this, 1);
        this.f6430T = a6;
        if (this.f6457r) {
            a6.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            a6.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String G() {
        return " " + super.toString() + ", adapter:" + this.f6467w + ", layout:" + this.f6469x + ", context:" + getContext();
    }

    public final void H(a0 a0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f6452o0.f23667m;
            overScroller.getFinalX();
            overScroller.getCurrX();
            a0Var.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        a0Var.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View I(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public final boolean J(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f6401A;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            InterfaceC2061P interfaceC2061P = (InterfaceC2061P) arrayList.get(i6);
            if (interfaceC2061P.d(motionEvent) && action != 3) {
                this.f6403B = interfaceC2061P;
                return true;
            }
        }
        return false;
    }

    public final void K(int[] iArr) {
        int g = this.f6453p.g();
        if (g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i6 = Integer.MAX_VALUE;
        int i7 = Integer.MIN_VALUE;
        for (int i8 = 0; i8 < g; i8++) {
            e0 S5 = S(this.f6453p.f(i8));
            if (!S5.D()) {
                int j6 = S5.j();
                if (j6 < i6) {
                    i6 = j6;
                }
                if (j6 > i7) {
                    i7 = j6;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    public final e0 M(int i6) {
        e0 e0Var = null;
        if (this.f6424N) {
            return null;
        }
        int k5 = this.f6453p.k();
        for (int i7 = 0; i7 < k5; i7++) {
            e0 S5 = S(this.f6453p.j(i7));
            if (S5 != null && !S5.w() && O(S5) == i6) {
                if (((ArrayList) this.f6453p.e).contains(S5.f23681k)) {
                    e0Var = S5;
                } else {
                    return S5;
                }
            }
        }
        return e0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0220, code lost:
    
        if (r0 < r2) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0226  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        d0 d0Var;
        int i12;
        float f6;
        float f7;
        boolean z5;
        int i13;
        boolean z6;
        int i14;
        int minFlingVelocity;
        boolean z7;
        C2091z c2091z;
        AbstractC2049D abstractC2049D;
        int i15;
        e eVar;
        boolean z8;
        boolean z9;
        AbstractC2049D abstractC2049D2;
        int i16;
        boolean z10;
        int i17;
        int i18;
        PointF a6;
        int i19;
        int i20;
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && !this.f6415H) {
            boolean d6 = abstractC2057L.d();
            boolean e = this.f6469x.e();
            int i21 = this.f6442j0;
            if (d6 != 0 && Math.abs(i6) >= i21) {
                i8 = i6;
            } else {
                i8 = 0;
            }
            if (e && Math.abs(i7) >= i21) {
                i9 = i7;
            } else {
                i9 = 0;
            }
            if (i8 != 0 || i9 != 0) {
                if (i8 != 0) {
                    EdgeEffect edgeEffect = this.f6429S;
                    if (edgeEffect != null && b.y(edgeEffect) != 0.0f) {
                        int i22 = -i8;
                        if (q0(this.f6429S, i22, getWidth())) {
                            this.f6429S.onAbsorb(i22);
                            i8 = 0;
                        }
                        i10 = i8;
                        i8 = 0;
                    } else {
                        EdgeEffect edgeEffect2 = this.f6431U;
                        if (edgeEffect2 != null && b.y(edgeEffect2) != 0.0f) {
                            if (q0(this.f6431U, i8, getWidth())) {
                                this.f6431U.onAbsorb(i8);
                                i8 = 0;
                            }
                            i10 = i8;
                            i8 = 0;
                        }
                    }
                    if (i9 != 0) {
                        EdgeEffect edgeEffect3 = this.f6430T;
                        if (edgeEffect3 != null && b.y(edgeEffect3) != 0.0f) {
                            int i23 = -i9;
                            if (q0(this.f6430T, i23, getHeight())) {
                                this.f6430T.onAbsorb(i23);
                                i9 = 0;
                            }
                            i11 = 0;
                        } else {
                            EdgeEffect edgeEffect4 = this.f6432V;
                            if (edgeEffect4 != null && b.y(edgeEffect4) != 0.0f) {
                                if (q0(this.f6432V, i9, getHeight())) {
                                    this.f6432V.onAbsorb(i9);
                                    i9 = 0;
                                }
                                i11 = 0;
                            }
                        }
                        d0Var = this.f6452o0;
                        i12 = this.f6444k0;
                        if (i10 == 0 || i9 != 0) {
                            int i24 = -i12;
                            i10 = Math.max(i24, Math.min(i10, i12));
                            i9 = Math.max(i24, Math.min(i9, i12));
                            d0Var.a(i10, i9);
                        }
                        if (i8 != 0 && i11 == 0) {
                            if (i10 != 0 || i9 != 0) {
                                return true;
                            }
                        } else {
                            f6 = i8;
                            f7 = i11;
                            if (!dispatchNestedPreFling(f6, f7)) {
                                if (d6 == 0 && !e) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                dispatchNestedFling(f6, f7, z5);
                                AbstractC2060O abstractC2060O = this.f6441i0;
                                if (abstractC2060O != null) {
                                    C2046A c2046a = (C2046A) abstractC2060O;
                                    AbstractC2057L layoutManager = c2046a.f23579a.getLayoutManager();
                                    if (layoutManager != 0 && c2046a.f23579a.getAdapter() != null && ((Math.abs(i11) > (minFlingVelocity = c2046a.f23579a.getMinFlingVelocity()) || Math.abs(i8) > minFlingVelocity) && ((z7 = layoutManager instanceof Z)))) {
                                        if (!z7) {
                                            c2091z = null;
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                            c2091z = new C2091z(c2046a, c2046a.f23579a.getContext());
                                        }
                                        if (c2091z == null) {
                                            i13 = d6 ? 1 : 0;
                                            if (!z5) {
                                                if (e) {
                                                    i14 = i13 | 2;
                                                } else {
                                                    i14 = i13;
                                                }
                                                getScrollingChildHelper().g(i14, 1);
                                                int i25 = -i12;
                                                d0Var.a(Math.max(i25, Math.min(i8, i12)), Math.max(i25, Math.min(i11, i12)));
                                                return true;
                                            }
                                            return z6;
                                        }
                                        RecyclerView recyclerView = layoutManager.f23599b;
                                        if (recyclerView != null) {
                                            abstractC2049D = recyclerView.getAdapter();
                                        } else {
                                            abstractC2049D = null;
                                        }
                                        if (abstractC2049D != null) {
                                            i15 = abstractC2049D.c();
                                        } else {
                                            i15 = 0;
                                        }
                                        if (i15 != 0) {
                                            if (layoutManager.e()) {
                                                eVar = c2046a.g(layoutManager);
                                            } else if (layoutManager.d()) {
                                                eVar = c2046a.f(layoutManager);
                                            } else {
                                                eVar = null;
                                            }
                                            if (eVar != null) {
                                                int v5 = layoutManager.v();
                                                int i26 = 0;
                                                int i27 = Integer.MAX_VALUE;
                                                int i28 = Integer.MIN_VALUE;
                                                View view = null;
                                                z8 = true;
                                                View view2 = null;
                                                int i29 = d6;
                                                while (i26 < v5) {
                                                    int i30 = i29;
                                                    View u4 = layoutManager.u(i26);
                                                    if (u4 == null) {
                                                        i20 = i26;
                                                    } else {
                                                        i20 = i26;
                                                        int c6 = C2046A.c(u4, eVar);
                                                        if (c6 <= 0 && c6 > i28) {
                                                            i28 = c6;
                                                            view2 = u4;
                                                        }
                                                        if (c6 >= 0 && c6 < i27) {
                                                            i27 = c6;
                                                            view = u4;
                                                        }
                                                    }
                                                    i26 = i20 + 1;
                                                    i29 = i30;
                                                }
                                                i13 = i29;
                                                if (!layoutManager.d() ? i11 > 0 : i8 > 0) {
                                                    z9 = true;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (z9 && view != null) {
                                                    i18 = AbstractC2057L.I(view);
                                                } else if (!z9 && view2 != null) {
                                                    i18 = AbstractC2057L.I(view2);
                                                } else {
                                                    if (z9) {
                                                        view = view2;
                                                    }
                                                    if (view != null) {
                                                        int I5 = AbstractC2057L.I(view);
                                                        RecyclerView recyclerView2 = layoutManager.f23599b;
                                                        if (recyclerView2 != null) {
                                                            abstractC2049D2 = recyclerView2.getAdapter();
                                                        } else {
                                                            abstractC2049D2 = null;
                                                        }
                                                        if (abstractC2049D2 != null) {
                                                            i16 = abstractC2049D2.c();
                                                        } else {
                                                            i16 = 0;
                                                        }
                                                        if (!z7 || (a6 = ((Z) layoutManager).a(i16 - 1)) == null || (a6.x >= 0.0f && a6.y >= 0.0f)) {
                                                            z10 = false;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        if (z10 == z9) {
                                                            i17 = -1;
                                                        } else {
                                                            i17 = 1;
                                                        }
                                                        i18 = i17 + I5;
                                                        if (i18 >= 0) {
                                                        }
                                                    }
                                                    i18 = -1;
                                                }
                                                i19 = -1;
                                                if (i18 != i19) {
                                                    c2091z.f23866a = i18;
                                                    layoutManager.B0(c2091z);
                                                    return z8;
                                                }
                                                if (!z5) {
                                                }
                                            }
                                        }
                                        i13 = d6 ? 1 : 0;
                                        i18 = -1;
                                        i19 = -1;
                                        z8 = true;
                                        if (i18 != i19) {
                                        }
                                        if (!z5) {
                                        }
                                    }
                                }
                                i13 = d6 ? 1 : 0;
                                z6 = false;
                                if (!z5) {
                                }
                            }
                        }
                    }
                    i11 = i9;
                    i9 = 0;
                    d0Var = this.f6452o0;
                    i12 = this.f6444k0;
                    if (i10 == 0) {
                    }
                    int i242 = -i12;
                    i10 = Math.max(i242, Math.min(i10, i12));
                    i9 = Math.max(i242, Math.min(i9, i12));
                    d0Var.a(i10, i9);
                    if (i8 != 0) {
                    }
                    f6 = i8;
                    f7 = i11;
                    if (!dispatchNestedPreFling(f6, f7)) {
                    }
                }
                i10 = 0;
                if (i9 != 0) {
                }
                i11 = i9;
                i9 = 0;
                d0Var = this.f6452o0;
                i12 = this.f6444k0;
                if (i10 == 0) {
                }
                int i2422 = -i12;
                i10 = Math.max(i2422, Math.min(i10, i12));
                i9 = Math.max(i2422, Math.min(i9, i12));
                d0Var.a(i10, i9);
                if (i8 != 0) {
                }
                f6 = i8;
                f7 = i11;
                if (!dispatchNestedPreFling(f6, f7)) {
                }
            }
        }
        return false;
    }

    public final int O(e0 e0Var) {
        boolean z5;
        if ((e0Var.f23690t & 524) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5 && e0Var.t()) {
            c cVar = this.f6451o;
            int i6 = e0Var.f23683m;
            ArrayList arrayList = (ArrayList) cVar.f16173c;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                C2066a c2066a = (C2066a) arrayList.get(i7);
                int i8 = c2066a.f23635a;
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 == 8) {
                            int i9 = c2066a.f23636b;
                            if (i9 == i6) {
                                i6 = c2066a.f23638d;
                            } else {
                                if (i9 < i6) {
                                    i6--;
                                }
                                if (c2066a.f23638d <= i6) {
                                    i6++;
                                }
                            }
                        }
                    } else {
                        int i10 = c2066a.f23636b;
                        if (i10 <= i6) {
                            int i11 = c2066a.f23638d;
                            if (i10 + i11 <= i6) {
                                i6 -= i11;
                            } else {
                                return -1;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (c2066a.f23636b <= i6) {
                    i6 += c2066a.f23638d;
                }
            }
            return i6;
        }
        return -1;
    }

    public final long P(e0 e0Var) {
        if (this.f6467w.f23587l) {
            return e0Var.f23685o;
        }
        return e0Var.f23683m;
    }

    public final e0 R(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return S(view);
    }

    public final Rect U(View view) {
        C2058M c2058m = (C2058M) view.getLayoutParams();
        boolean z5 = c2058m.f23613c;
        Rect rect = c2058m.f23612b;
        if (!z5 || (this.f6458r0.g && (c2058m.f23611a.z() || c2058m.f23611a.u()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f6473z;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Rect rect2 = this.f6461t;
            rect2.set(0, 0, 0, 0);
            ((AbstractC2055J) arrayList.get(i6)).f(rect2, view, this);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c2058m.f23613c = false;
        return rect;
    }

    public final AbstractC2055J V(int i6) {
        int itemDecorationCount = getItemDecorationCount();
        if (i6 >= 0 && i6 < itemDecorationCount) {
            return (AbstractC2055J) this.f6473z.get(i6);
        }
        throw new IndexOutOfBoundsException(i6 + " is an invalid index for size " + itemDecorationCount);
    }

    public final boolean W() {
        if (this.f6409E && !this.f6424N && !this.f6451o.k()) {
            return false;
        }
        return true;
    }

    public final boolean X() {
        if (this.f6426P > 0) {
            return true;
        }
        return false;
    }

    public final void Y(int i6) {
        if (this.f6469x == null) {
            return;
        }
        setScrollState(2);
        this.f6469x.q0(i6);
        awakenScrollBars();
    }

    public final void Z() {
        int k5 = this.f6453p.k();
        for (int i6 = 0; i6 < k5; i6++) {
            ((C2058M) this.f6453p.j(i6).getLayoutParams()).f23613c = true;
        }
        ArrayList arrayList = this.f6447m.f23624c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2058M c2058m = (C2058M) ((e0) arrayList.get(i7)).f23681k.getLayoutParams();
            if (c2058m != null) {
                c2058m.f23613c = true;
            }
        }
    }

    public final void a0(int i6, int i7, boolean z5) {
        int i8 = i6 + i7;
        int k5 = this.f6453p.k();
        for (int i9 = 0; i9 < k5; i9++) {
            e0 S5 = S(this.f6453p.j(i9));
            if (S5 != null && !S5.D()) {
                int i10 = S5.f23683m;
                a0 a0Var = this.f6458r0;
                if (i10 >= i8) {
                    if (f6392L0) {
                        S5.toString();
                    }
                    S5.A(-i7, z5);
                    a0Var.f23643f = true;
                } else if (i10 >= i6) {
                    if (f6392L0) {
                        S5.toString();
                    }
                    S5.e(8);
                    S5.A(-i7, z5);
                    S5.f23683m = i6 - 1;
                    a0Var.f23643f = true;
                }
            }
        }
        C2065U c2065u = this.f6447m;
        ArrayList arrayList = c2065u.f23624c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e0 e0Var = (e0) arrayList.get(size);
            if (e0Var != null) {
                int i11 = e0Var.f23683m;
                if (i11 >= i8) {
                    if (f6392L0) {
                        e0Var.toString();
                    }
                    e0Var.A(-i7, z5);
                } else if (i11 >= i6) {
                    e0Var.e(8);
                    c2065u.g(size);
                }
            }
        }
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i6, int i7) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.getClass();
        }
        super.addFocusables(arrayList, i6, i7);
    }

    public final void b0() {
        this.f6426P++;
    }

    public final void c0(boolean z5) {
        int i6;
        AccessibilityManager accessibilityManager;
        int i7 = this.f6426P - 1;
        this.f6426P = i7;
        if (i7 < 1) {
            if (f6391K0 && i7 < 0) {
                throw new IllegalStateException(Up.l(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.f6426P = 0;
            if (z5) {
                int i8 = this.f6419J;
                this.f6419J = 0;
                if (i8 != 0 && (accessibilityManager = this.f6422L) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i8);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.f6410E0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    e0 e0Var = (e0) arrayList.get(size);
                    if (e0Var.f23681k.getParent() == this && !e0Var.D() && (i6 = e0Var.f23678A) != -1) {
                        WeakHashMap weakHashMap = S.f2213a;
                        e0Var.f23681k.setImportantForAccessibility(i6);
                        e0Var.f23678A = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C2058M) && this.f6469x.f((C2058M) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.d()) {
            return this.f6469x.j(this.f6458r0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.d()) {
            return this.f6469x.k(this.f6458r0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.d()) {
            return this.f6469x.l(this.f6458r0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.e()) {
            return this.f6469x.m(this.f6458r0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.e()) {
            return this.f6469x.n(this.f6458r0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && abstractC2057L.e()) {
            return this.f6469x.o(this.f6458r0);
        }
        return 0;
    }

    public final void d0(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6435b0) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f6435b0 = motionEvent.getPointerId(i6);
            int x2 = (int) (motionEvent.getX(i6) + 0.5f);
            this.f0 = x2;
            this.f6437d0 = x2;
            int y5 = (int) (motionEvent.getY(i6) + 0.5f);
            this.f6439g0 = y5;
            this.f6438e0 = y5;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f6, float f7, boolean z5) {
        return getScrollingChildHelper().a(f6, f7, z5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f6, float f7) {
        return getScrollingChildHelper().b(f6, f7);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return getScrollingChildHelper().d(i6, i7, i8, i9, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z5;
        int i6;
        boolean z6;
        boolean z7;
        int i7;
        boolean z8 = true;
        super.draw(canvas);
        ArrayList arrayList = this.f6473z;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC2055J) arrayList.get(i8)).h(canvas, this);
        }
        EdgeEffect edgeEffect = this.f6429S;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.f6457r) {
                i7 = getPaddingBottom();
            } else {
                i7 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i7, 0.0f);
            EdgeEffect edgeEffect2 = this.f6429S;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z5 = true;
            } else {
                z5 = false;
            }
            canvas.restoreToCount(save);
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect3 = this.f6430T;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f6457r) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f6430T;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z7 = true;
            } else {
                z7 = false;
            }
            z5 |= z7;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f6431U;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f6457r) {
                i6 = getPaddingTop();
            } else {
                i6 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(i6, -width);
            EdgeEffect edgeEffect6 = this.f6431U;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z6 = true;
            } else {
                z6 = false;
            }
            z5 |= z6;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f6432V;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6457r) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f6432V;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z5 |= z9;
            canvas.restoreToCount(save4);
        }
        if (z5 || this.f6433W == null || arrayList.size() <= 0 || !this.f6433W.f()) {
            z8 = z5;
        }
        if (z8) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j6) {
        return super.drawChild(canvas, view, j6);
    }

    public final void e0() {
        if (!this.f6470x0 && this.f6405C) {
            WeakHashMap weakHashMap = S.f2213a;
            postOnAnimation(this.f6412F0);
            this.f6470x0 = true;
        }
    }

    public final void f0() {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if (this.f6424N) {
            c cVar = this.f6451o;
            cVar.r((ArrayList) cVar.f16173c);
            cVar.r((ArrayList) cVar.f16174d);
            cVar.f16171a = 0;
            if (this.f6425O) {
                this.f6469x.Z();
            }
        }
        if (this.f6433W != null && this.f6469x.C0()) {
            this.f6451o.q();
        } else {
            this.f6451o.d();
        }
        if (!this.f6464u0 && !this.f6466v0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (this.f6409E && this.f6433W != null && (((z7 = this.f6424N) || z5 || this.f6469x.f23602f) && (!z7 || this.f6467w.f23587l))) {
            z6 = true;
        } else {
            z6 = false;
        }
        a0 a0Var = this.f6458r0;
        a0Var.f23646j = z6;
        if (z6 && z5 && !this.f6424N && this.f6433W != null && this.f6469x.C0()) {
            z8 = true;
        }
        a0Var.f23647k = z8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0190, code lost:
    
        if ((r5 * r6) >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0161, code lost:
    
        if (r7 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0178, code lost:
    
        if (r5 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017b, code lost:
    
        if (r7 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x017e, code lost:
    
        if (r5 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0187, code lost:
    
        if ((r5 * r6) <= 0) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i6) {
        boolean z5;
        View view2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        char c6;
        boolean z6;
        boolean z7;
        boolean z8;
        int i13;
        int i14;
        this.f6469x.getClass();
        boolean z9 = true;
        if (this.f6467w != null && this.f6469x != null && !X() && !this.f6415H) {
            z5 = true;
        } else {
            z5 = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        a0 a0Var = this.f6458r0;
        C2065U c2065u = this.f6447m;
        if (z5 && (i6 == 2 || i6 == 1)) {
            if (this.f6469x.e()) {
                if (i6 == 2) {
                    i14 = 130;
                } else {
                    i14 = 33;
                }
                if (focusFinder.findNextFocus(this, view, i14) == null) {
                    z6 = true;
                    if (!z6 && this.f6469x.d()) {
                        if (this.f6469x.D() != 1) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i6 != 2) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (!(z7 ^ z8)) {
                            i13 = 66;
                        } else {
                            i13 = 17;
                        }
                        if (focusFinder.findNextFocus(this, view, i13) != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                    if (z6) {
                        s();
                        if (I(view) != null) {
                            t0();
                            this.f6469x.T(view, i6, c2065u, a0Var);
                            u0(false);
                        }
                        return null;
                    }
                    view2 = focusFinder.findNextFocus(this, view, i6);
                    if (view2 == null) {
                    }
                    if (view2 != null) {
                        if (view != null) {
                            int width = view.getWidth();
                            int height = view.getHeight();
                            Rect rect = this.f6461t;
                            rect.set(0, 0, width, height);
                            int width2 = view2.getWidth();
                            int height2 = view2.getHeight();
                            Rect rect2 = this.f6463u;
                            rect2.set(0, 0, width2, height2);
                            offsetDescendantRectToMyCoords(view, rect);
                            offsetDescendantRectToMyCoords(view2, rect2);
                            if (this.f6469x.D() != 1) {
                            }
                            i8 = rect.left;
                            i9 = rect2.left;
                            if (i8 >= i9) {
                            }
                            i10 = 1;
                            i11 = rect.top;
                            i12 = rect2.top;
                            if (i11 >= i12) {
                            }
                            c6 = 1;
                            if (i6 == 1) {
                            }
                        }
                        if (z9) {
                        }
                    }
                    z9 = false;
                    if (z9) {
                    }
                }
            }
            z6 = false;
            if (!z6) {
                if (this.f6469x.D() != 1) {
                }
                if (i6 != 2) {
                }
                if (!(z7 ^ z8)) {
                }
                if (focusFinder.findNextFocus(this, view, i13) != null) {
                }
            }
            if (z6) {
            }
            view2 = focusFinder.findNextFocus(this, view, i6);
            if (view2 == null) {
            }
            if (view2 != null) {
            }
            z9 = false;
            if (z9) {
            }
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i6);
            if (findNextFocus == null && z5) {
                s();
                if (I(view) != null) {
                    t0();
                    view2 = this.f6469x.T(view, i6, c2065u, a0Var);
                    u0(false);
                }
                return null;
            }
            view2 = findNextFocus;
            if (view2 == null && !view2.hasFocusable()) {
                if (getFocusedChild() == null) {
                    return super.focusSearch(view, i6);
                }
                l0(view2, null);
                return view;
            }
            if (view2 != null && view2 != this && view2 != view && I(view2) != null) {
                if (view != null && I(view) != null) {
                    int width3 = view.getWidth();
                    int height3 = view.getHeight();
                    Rect rect3 = this.f6461t;
                    rect3.set(0, 0, width3, height3);
                    int width22 = view2.getWidth();
                    int height22 = view2.getHeight();
                    Rect rect22 = this.f6463u;
                    rect22.set(0, 0, width22, height22);
                    offsetDescendantRectToMyCoords(view, rect3);
                    offsetDescendantRectToMyCoords(view2, rect22);
                    if (this.f6469x.D() != 1) {
                        i7 = -1;
                    } else {
                        i7 = 1;
                    }
                    i8 = rect3.left;
                    i9 = rect22.left;
                    if ((i8 >= i9 || rect3.right <= i9) && rect3.right < rect22.right) {
                        i10 = 1;
                    } else {
                        int i15 = rect3.right;
                        int i16 = rect22.right;
                        if ((i15 > i16 || i8 >= i16) && i8 > i9) {
                            i10 = -1;
                        } else {
                            i10 = 0;
                        }
                    }
                    i11 = rect3.top;
                    i12 = rect22.top;
                    if ((i11 >= i12 || rect3.bottom <= i12) && rect3.bottom < rect22.bottom) {
                        c6 = 1;
                    } else {
                        int i17 = rect3.bottom;
                        int i18 = rect22.bottom;
                        if ((i17 > i18 || i11 >= i18) && i11 > i12) {
                            c6 = 65535;
                        } else {
                            c6 = 0;
                        }
                    }
                    if (i6 == 1) {
                        if (i6 != 2) {
                            if (i6 != 17) {
                                if (i6 != 33) {
                                    if (i6 != 66) {
                                        if (i6 != 130) {
                                            StringBuilder sb = new StringBuilder("Invalid direction: ");
                                            sb.append(i6);
                                            throw new IllegalArgumentException(Up.l(this, sb));
                                        }
                                    }
                                }
                            }
                        } else if (c6 <= 0) {
                            if (c6 == 0) {
                            }
                        }
                    } else if (c6 >= 0) {
                        if (c6 == 0) {
                        }
                    }
                }
                if (z9) {
                    return view2;
                }
                return super.focusSearch(view, i6);
            }
            z9 = false;
            if (z9) {
            }
        }
    }

    public final void g0(boolean z5) {
        this.f6425O = z5 | this.f6425O;
        this.f6424N = true;
        int k5 = this.f6453p.k();
        for (int i6 = 0; i6 < k5; i6++) {
            e0 S5 = S(this.f6453p.j(i6));
            if (S5 != null && !S5.D()) {
                S5.e(6);
            }
        }
        Z();
        C2065U c2065u = this.f6447m;
        ArrayList arrayList = c2065u.f23624c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            e0 e0Var = (e0) arrayList.get(i7);
            if (e0Var != null) {
                e0Var.e(6);
                e0Var.e(1024);
            }
        }
        AbstractC2049D abstractC2049D = c2065u.f23627h.f6467w;
        if (abstractC2049D != null && abstractC2049D.f23587l) {
            return;
        }
        c2065u.f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            return abstractC2057L.r();
        }
        throw new IllegalStateException(Up.l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            return abstractC2057L.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(Up.l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC2049D getAdapter() {
        return this.f6467w;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.getClass();
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i6, int i7) {
        return super.getChildDrawingOrder(i6, i7);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6457r;
    }

    public g0 getCompatAccessibilityDelegate() {
        return this.f6472y0;
    }

    public AbstractC2053H getEdgeEffectFactory() {
        return this.f6428R;
    }

    public AbstractC2054I getItemAnimator() {
        return this.f6433W;
    }

    public int getItemDecorationCount() {
        return this.f6473z.size();
    }

    public AbstractC2057L getLayoutManager() {
        return this.f6469x;
    }

    public int getMaxFlingVelocity() {
        return this.f6444k0;
    }

    public int getMinFlingVelocity() {
        return this.f6442j0;
    }

    public long getNanoTime() {
        if (f6397Q0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC2060O getOnFlingListener() {
        return this.f6441i0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6450n0;
    }

    public C2064T getRecycledViewPool() {
        return this.f6447m.c();
    }

    public int getScrollState() {
        return this.f6434a0;
    }

    public final void h0(e0 e0Var, C0083p c0083p) {
        e0Var.f23690t &= -8193;
        boolean z5 = this.f6458r0.f23644h;
        h hVar = this.f6455q;
        if (z5 && e0Var.z() && !e0Var.w() && !e0Var.D()) {
            ((C2042h) hVar.f22688m).i(P(e0Var), e0Var);
        }
        C2044j c2044j = (C2044j) hVar.f22687l;
        n0 n0Var = (n0) c2044j.get(e0Var);
        if (n0Var == null) {
            n0Var = n0.a();
            c2044j.put(e0Var, n0Var);
        }
        n0Var.f23790b = c0083p;
        n0Var.f23789a |= 4;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final int i0(int i6, float f6) {
        float height = f6 / getHeight();
        float width = i6 / getWidth();
        EdgeEffect edgeEffect = this.f6429S;
        float f7 = 0.0f;
        if (edgeEffect != null && b.y(edgeEffect) != 0.0f) {
            if (canScrollHorizontally(-1)) {
                this.f6429S.onRelease();
            } else {
                float f8 = -b.D(this.f6429S, -width, 1.0f - height);
                if (b.y(this.f6429S) == 0.0f) {
                    this.f6429S.onRelease();
                }
                f7 = f8;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.f6431U;
            if (edgeEffect2 != null && b.y(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f6431U.onRelease();
                } else {
                    float D5 = b.D(this.f6431U, width, height);
                    if (b.y(this.f6431U) == 0.0f) {
                        this.f6431U.onRelease();
                    }
                    f7 = D5;
                }
                invalidate();
            }
        }
        return Math.round(f7 * getWidth());
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f6405C;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f6415H;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f2279d;
    }

    public final int j0(int i6, float f6) {
        float width = f6 / getWidth();
        float height = i6 / getHeight();
        EdgeEffect edgeEffect = this.f6430T;
        float f7 = 0.0f;
        if (edgeEffect != null && b.y(edgeEffect) != 0.0f) {
            if (canScrollVertically(-1)) {
                this.f6430T.onRelease();
            } else {
                float f8 = -b.D(this.f6430T, -height, width);
                if (b.y(this.f6430T) == 0.0f) {
                    this.f6430T.onRelease();
                }
                f7 = f8;
            }
            invalidate();
        } else {
            EdgeEffect edgeEffect2 = this.f6432V;
            if (edgeEffect2 != null && b.y(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f6432V.onRelease();
                } else {
                    float D5 = b.D(this.f6432V, height, 1.0f - width);
                    if (b.y(this.f6432V) == 0.0f) {
                        this.f6432V.onRelease();
                    }
                    f7 = D5;
                }
                invalidate();
            }
        }
        return Math.round(f7 * getHeight());
    }

    public final void k(e0 e0Var) {
        boolean z5;
        View view = e0Var.f23681k;
        if (view.getParent() == this) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f6447m.l(R(view));
        if (e0Var.y()) {
            this.f6453p.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z5) {
            this.f6453p.b(-1, view, true);
            return;
        }
        p pVar = this.f6453p;
        int indexOfChild = ((RecyclerView) ((j) pVar.f7057c).f6352l).indexOfChild(view);
        if (indexOfChild >= 0) {
            ((A1.e) pVar.f7058d).s(indexOfChild);
            pVar.m(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void k0(AbstractC2055J abstractC2055J) {
        boolean z5;
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.c("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f6473z;
        arrayList.remove(abstractC2055J);
        if (arrayList.isEmpty()) {
            if (getOverScrollMode() == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            setWillNotDraw(z5);
        }
        Z();
        requestLayout();
    }

    public final void l(AbstractC2055J abstractC2055J) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f6473z;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC2055J);
        Z();
        requestLayout();
    }

    public final void l0(View view, View view2) {
        View view3;
        boolean z5;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f6461t;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C2058M) {
            C2058M c2058m = (C2058M) layoutParams;
            if (!c2058m.f23613c) {
                int i6 = rect.left;
                Rect rect2 = c2058m.f23612b;
                rect.left = i6 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        AbstractC2057L abstractC2057L = this.f6469x;
        boolean z6 = !this.f6409E;
        if (view2 == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        abstractC2057L.n0(this, view, this.f6461t, z6, z5);
    }

    public final void m(AbstractC2062Q abstractC2062Q) {
        if (this.f6462t0 == null) {
            this.f6462t0 = new ArrayList();
        }
        this.f6462t0.add(abstractC2062Q);
    }

    public final void m0() {
        VelocityTracker velocityTracker = this.f6436c0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z5 = false;
        v0(0);
        EdgeEffect edgeEffect = this.f6429S;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = this.f6429S.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6430T;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 |= this.f6430T.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6431U;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 |= this.f6431U.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6432V;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z5 |= this.f6432V.isFinished();
        }
        if (z5) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    public final void n(String str) {
        if (X()) {
            if (str == null) {
                throw new IllegalStateException(Up.l(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        }
        if (this.f6427Q > 0) {
            new IllegalStateException(Up.l(this, new StringBuilder("")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n0(int i6, int i7, int i8, MotionEvent motionEvent) {
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z5;
        boolean z6;
        boolean z7;
        s();
        AbstractC2049D abstractC2049D = this.f6467w;
        int[] iArr = this.f6408D0;
        if (abstractC2049D != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            o0(i6, i7, iArr);
            i9 = iArr[0];
            i10 = iArr[1];
            i11 = i6 - i9;
            i12 = i7 - i10;
        } else {
            i9 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (!this.f6473z.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        z(i9, i10, i11, i12, this.f6404B0, i8, iArr);
        int i13 = iArr[0];
        int i14 = i11 - i13;
        int i15 = iArr[1];
        int i16 = i12 - i15;
        if (i13 == 0 && i15 == 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        int i17 = this.f0;
        int[] iArr2 = this.f6404B0;
        int i18 = iArr2[0];
        this.f0 = i17 - i18;
        int i19 = this.f6439g0;
        int i20 = iArr2[1];
        this.f6439g0 = i19 - i20;
        int[] iArr3 = this.f6406C0;
        iArr3[0] = iArr3[0] + i18;
        iArr3[1] = iArr3[1] + i20;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z6 = true;
            } else {
                float x2 = motionEvent.getX();
                float f6 = i14;
                float y5 = motionEvent.getY();
                float f7 = i16;
                if (f6 < 0.0f) {
                    C();
                    z6 = true;
                    b.D(this.f6429S, (-f6) / getWidth(), 1.0f - (y5 / getHeight()));
                } else {
                    z6 = true;
                    if (f6 > 0.0f) {
                        E();
                        b.D(this.f6431U, f6 / getWidth(), y5 / getHeight());
                    } else {
                        z7 = false;
                        if (f7 >= 0.0f) {
                            F();
                            b.D(this.f6430T, (-f7) / getHeight(), x2 / getWidth());
                        } else {
                            if (f7 > 0.0f) {
                                B();
                                b.D(this.f6432V, f7 / getHeight(), 1.0f - (x2 / getWidth()));
                            }
                            if (!z7 || f6 != 0.0f || f7 != 0.0f) {
                                WeakHashMap weakHashMap = S.f2213a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z7 = true;
                        if (!z7) {
                        }
                        WeakHashMap weakHashMap2 = S.f2213a;
                        postInvalidateOnAnimation();
                    }
                }
                z7 = true;
                if (f7 >= 0.0f) {
                }
                z7 = true;
                if (!z7) {
                }
                WeakHashMap weakHashMap22 = S.f2213a;
                postInvalidateOnAnimation();
            }
            q(i6, i7);
        } else {
            z6 = true;
        }
        if (i9 != 0 || i10 != 0) {
            A(i9, i10);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z5 && i9 == 0 && i10 == 0) {
            return false;
        }
        return z6;
    }

    public final void o0(int i6, int i7, int[] iArr) {
        int i8;
        int i9;
        e0 e0Var;
        p pVar = this.f6453p;
        t0();
        b0();
        int i10 = i.f1809a;
        Trace.beginSection("RV Scroll");
        a0 a0Var = this.f6458r0;
        H(a0Var);
        C2065U c2065u = this.f6447m;
        if (i6 != 0) {
            i8 = this.f6469x.p0(i6, c2065u, a0Var);
        } else {
            i8 = 0;
        }
        if (i7 != 0) {
            i9 = this.f6469x.r0(i7, c2065u, a0Var);
        } else {
            i9 = 0;
        }
        Trace.endSection();
        int g = pVar.g();
        for (int i11 = 0; i11 < g; i11++) {
            View f6 = pVar.f(i11);
            e0 R5 = R(f6);
            if (R5 != null && (e0Var = R5.f23689s) != null) {
                int left = f6.getLeft();
                int top = f6.getTop();
                View view = e0Var.f23681k;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        c0(true);
        u0(false);
        if (iArr != null) {
            iArr[0] = i8;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, r0.k] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttachedToWindow() {
        boolean z5;
        float f6;
        super.onAttachedToWindow();
        this.f6426P = 0;
        this.f6405C = true;
        if (this.f6409E && !isLayoutRequested()) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f6409E = z5;
        this.f6447m.d();
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.g = true;
        }
        this.f6470x0 = false;
        if (f6397Q0) {
            ThreadLocal threadLocal = RunnableC2076k.f23764o;
            RunnableC2076k runnableC2076k = (RunnableC2076k) threadLocal.get();
            this.f6454p0 = runnableC2076k;
            if (runnableC2076k == null) {
                ?? obj = new Object();
                obj.f23766k = new ArrayList();
                obj.f23769n = new ArrayList();
                this.f6454p0 = obj;
                WeakHashMap weakHashMap = S.f2213a;
                Display display = getDisplay();
                if (!isInEditMode() && display != null) {
                    f6 = display.getRefreshRate();
                }
                f6 = 60.0f;
                RunnableC2076k runnableC2076k2 = this.f6454p0;
                runnableC2076k2.f23768m = 1.0E9f / f6;
                threadLocal.set(runnableC2076k2);
            }
            RunnableC2076k runnableC2076k3 = this.f6454p0;
            runnableC2076k3.getClass();
            boolean z6 = f6391K0;
            ArrayList arrayList = runnableC2076k3.f23766k;
            if (z6 && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C2065U c2065u;
        RunnableC2076k runnableC2076k;
        super.onDetachedFromWindow();
        AbstractC2054I abstractC2054I = this.f6433W;
        if (abstractC2054I != null) {
            abstractC2054I.e();
        }
        w0();
        int i6 = 0;
        this.f6405C = false;
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            abstractC2057L.g = false;
            abstractC2057L.S(this);
        }
        this.f6410E0.clear();
        removeCallbacks(this.f6412F0);
        this.f6455q.getClass();
        do {
        } while (n0.f23788d.a() != null);
        int i7 = 0;
        while (true) {
            c2065u = this.f6447m;
            ArrayList arrayList = c2065u.f23624c;
            if (i7 >= arrayList.size()) {
                break;
            }
            e2.e.c(((e0) arrayList.get(i7)).f23681k);
            i7++;
        }
        c2065u.e(c2065u.f23627h.f6467w, false);
        while (i6 < getChildCount()) {
            int i8 = i6 + 1;
            View childAt = getChildAt(i6);
            if (childAt != null) {
                a aVar = (a) childAt.getTag(com.google.android.renderscript.R.id.pooling_container_listener_holder_tag);
                if (aVar == null) {
                    aVar = new a();
                    childAt.setTag(com.google.android.renderscript.R.id.pooling_container_listener_holder_tag, aVar);
                }
                ArrayList arrayList2 = aVar.f3170a;
                int p02 = AbstractC2212i.p0(arrayList2);
                if (-1 >= p02) {
                    i6 = i8;
                } else {
                    throw AbstractC1854a.l(p02, arrayList2);
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        }
        if (f6397Q0 && (runnableC2076k = this.f6454p0) != null) {
            boolean remove = runnableC2076k.f23766k.remove(this);
            if (f6391K0 && !remove) {
                throw new IllegalStateException("RecyclerView removal failed!");
            }
            this.f6454p0 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f6473z;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((AbstractC2055J) arrayList.get(i6)).g(canvas, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f6;
        float f7;
        int i6;
        int i7;
        AbstractC2057L abstractC2057L;
        boolean d6;
        boolean e;
        int i8;
        int i02;
        int j02;
        int i9;
        int i10;
        int i11;
        int i12;
        RunnableC2076k runnableC2076k;
        if (this.f6469x != null && !this.f6415H && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f6469x.e()) {
                    f6 = -motionEvent.getAxisValue(9);
                } else {
                    f6 = 0.0f;
                }
                if (this.f6469x.d()) {
                    f7 = motionEvent.getAxisValue(10);
                    if (f6 == 0.0f || f7 != 0.0f) {
                        i6 = (int) (f7 * this.f6446l0);
                        i7 = (int) (f6 * this.f6448m0);
                        abstractC2057L = this.f6469x;
                        if (abstractC2057L != null && !this.f6415H) {
                            int[] iArr = this.f6408D0;
                            iArr[0] = 0;
                            iArr[1] = 0;
                            d6 = abstractC2057L.d();
                            e = this.f6469x.e();
                            if (!e) {
                                i8 = (d6 ? 1 : 0) | 2;
                            } else {
                                i8 = d6 ? 1 : 0;
                            }
                            float y5 = motionEvent.getY();
                            float x2 = motionEvent.getX();
                            i02 = i6 - i0(i6, y5);
                            j02 = i7 - j0(i7, x2);
                            getScrollingChildHelper().g(i8, 1);
                            if (!d6) {
                                i9 = i02;
                            } else {
                                i9 = 0;
                            }
                            if (!e) {
                                i10 = j02;
                            } else {
                                i10 = 0;
                            }
                            if (y(i9, i10, 1, this.f6408D0, this.f6404B0)) {
                                i02 -= iArr[0];
                                j02 -= iArr[1];
                            }
                            if (!d6) {
                                i11 = i02;
                            } else {
                                i11 = 0;
                            }
                            if (!e) {
                                i12 = j02;
                            } else {
                                i12 = 0;
                            }
                            n0(i11, i12, 1, motionEvent);
                            runnableC2076k = this.f6454p0;
                            if (runnableC2076k != null && (i02 != 0 || j02 != 0)) {
                                runnableC2076k.a(this, i02, j02);
                            }
                            v0(1);
                        }
                    }
                }
                f7 = 0.0f;
                if (f6 == 0.0f) {
                }
                i6 = (int) (f7 * this.f6446l0);
                i7 = (int) (f6 * this.f6448m0);
                abstractC2057L = this.f6469x;
                if (abstractC2057L != null) {
                    int[] iArr2 = this.f6408D0;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    d6 = abstractC2057L.d();
                    e = this.f6469x.e();
                    if (!e) {
                    }
                    float y52 = motionEvent.getY();
                    float x22 = motionEvent.getX();
                    i02 = i6 - i0(i6, y52);
                    j02 = i7 - j0(i7, x22);
                    getScrollingChildHelper().g(i8, 1);
                    if (!d6) {
                    }
                    if (!e) {
                    }
                    if (y(i9, i10, 1, this.f6408D0, this.f6404B0)) {
                    }
                    if (!d6) {
                    }
                    if (!e) {
                    }
                    n0(i11, i12, 1, motionEvent);
                    runnableC2076k = this.f6454p0;
                    if (runnableC2076k != null) {
                        runnableC2076k.a(this, i02, j02);
                    }
                    v0(1);
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    float axisValue = motionEvent.getAxisValue(26);
                    if (this.f6469x.e()) {
                        f6 = -axisValue;
                        f7 = 0.0f;
                        if (f6 == 0.0f) {
                        }
                        i6 = (int) (f7 * this.f6446l0);
                        i7 = (int) (f6 * this.f6448m0);
                        abstractC2057L = this.f6469x;
                        if (abstractC2057L != null) {
                        }
                    } else if (this.f6469x.d()) {
                        f7 = axisValue;
                        f6 = 0.0f;
                        if (f6 == 0.0f) {
                        }
                        i6 = (int) (f7 * this.f6446l0);
                        i7 = (int) (f6 * this.f6448m0);
                        abstractC2057L = this.f6469x;
                        if (abstractC2057L != null) {
                        }
                    }
                }
                f6 = 0.0f;
                f7 = 0.0f;
                if (f6 == 0.0f) {
                }
                i6 = (int) (f7 * this.f6446l0);
                i7 = (int) (f6 * this.f6448m0);
                abstractC2057L = this.f6469x;
                if (abstractC2057L != null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        if (!this.f6415H) {
            this.f6403B = null;
            if (J(motionEvent)) {
                m0();
                setScrollState(0);
                return true;
            }
            AbstractC2057L abstractC2057L = this.f6469x;
            if (abstractC2057L != null) {
                boolean d6 = abstractC2057L.d();
                boolean e = this.f6469x.e();
                if (this.f6436c0 == null) {
                    this.f6436c0 = VelocityTracker.obtain();
                }
                this.f6436c0.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        d0(motionEvent);
                                    }
                                } else {
                                    this.f6435b0 = motionEvent.getPointerId(actionIndex);
                                    int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.f0 = x2;
                                    this.f6437d0 = x2;
                                    int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.f6439g0 = y5;
                                    this.f6438e0 = y5;
                                }
                            } else {
                                m0();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f6435b0);
                            if (findPointerIndex >= 0) {
                                int x5 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                                int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                                if (this.f6434a0 != 1) {
                                    int i6 = x5 - this.f6437d0;
                                    int i7 = y6 - this.f6438e0;
                                    if (d6 != 0 && Math.abs(i6) > this.f6440h0) {
                                        this.f0 = x5;
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (e && Math.abs(i7) > this.f6440h0) {
                                        this.f6439g0 = y6;
                                        z6 = true;
                                    }
                                    if (z6) {
                                        setScrollState(1);
                                    }
                                }
                            }
                        }
                    } else {
                        this.f6436c0.clear();
                        v0(0);
                    }
                } else {
                    if (this.f6417I) {
                        this.f6417I = false;
                    }
                    this.f6435b0 = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.f0 = x6;
                    this.f6437d0 = x6;
                    int y7 = (int) (motionEvent.getY() + 0.5f);
                    this.f6439g0 = y7;
                    this.f6438e0 = y7;
                    EdgeEffect edgeEffect = this.f6429S;
                    if (edgeEffect != null && b.y(edgeEffect) != 0.0f && !canScrollHorizontally(-1)) {
                        b.D(this.f6429S, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    EdgeEffect edgeEffect2 = this.f6431U;
                    if (edgeEffect2 != null && b.y(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        b.D(this.f6431U, 0.0f, motionEvent.getY() / getHeight());
                        z5 = true;
                    }
                    EdgeEffect edgeEffect3 = this.f6430T;
                    if (edgeEffect3 != null && b.y(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        b.D(this.f6430T, 0.0f, motionEvent.getX() / getWidth());
                        z5 = true;
                    }
                    EdgeEffect edgeEffect4 = this.f6432V;
                    if (edgeEffect4 != null && b.y(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                        b.D(this.f6432V, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z5 = true;
                    }
                    if (z5 || this.f6434a0 == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        v0(1);
                    }
                    int[] iArr = this.f6406C0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i8 = d6;
                    if (e) {
                        i8 = (d6 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i8, 0);
                }
                if (this.f6434a0 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10 = i.f1809a;
        Trace.beginSection("RV OnLayout");
        v();
        Trace.endSection();
        this.f6409E = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L == null) {
            t(i6, i7);
            return;
        }
        boolean M5 = abstractC2057L.M();
        boolean z5 = false;
        a0 a0Var = this.f6458r0;
        if (M5) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            this.f6469x.f23599b.t(i6, i7);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z5 = true;
            }
            this.f6414G0 = z5;
            if (!z5 && this.f6467w != null) {
                if (a0Var.f23642d == 1) {
                    w();
                }
                this.f6469x.t0(i6, i7);
                a0Var.f23645i = true;
                x();
                this.f6469x.v0(i6, i7);
                if (this.f6469x.y0()) {
                    this.f6469x.t0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    a0Var.f23645i = true;
                    x();
                    this.f6469x.v0(i6, i7);
                }
                this.f6416H0 = getMeasuredWidth();
                this.f6418I0 = getMeasuredHeight();
                return;
            }
            return;
        }
        if (this.f6407D) {
            this.f6469x.f23599b.t(i6, i7);
            return;
        }
        if (this.f6421K) {
            t0();
            b0();
            f0();
            c0(true);
            if (a0Var.f23647k) {
                a0Var.g = true;
            } else {
                this.f6451o.d();
                a0Var.g = false;
            }
            this.f6421K = false;
            u0(false);
        } else if (a0Var.f23647k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC2049D abstractC2049D = this.f6467w;
        if (abstractC2049D != null) {
            a0Var.e = abstractC2049D.c();
        } else {
            a0Var.e = 0;
        }
        t0();
        this.f6469x.f23599b.t(i6, i7);
        u0(false);
        a0Var.g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i6, Rect rect) {
        if (X()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i6, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof X)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        X x2 = (X) parcelable;
        this.f6449n = x2;
        super.onRestoreInstanceState(x2.f3533k);
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, U.b, r0.X] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new U.b(super.onSaveInstanceState());
        X x2 = this.f6449n;
        if (x2 != null) {
            bVar.f23629m = x2.f23629m;
            return bVar;
        }
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            bVar.f23629m = abstractC2057L.g0();
            return bVar;
        }
        bVar.f23629m = null;
        return bVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 == i8 && i7 == i9) {
            return;
        }
        this.f6432V = null;
        this.f6430T = null;
        this.f6431U = null;
        this.f6429S = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        float f6;
        float f7;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z6;
        if (!this.f6415H && !this.f6417I) {
            InterfaceC2061P interfaceC2061P = this.f6403B;
            if (interfaceC2061P == null) {
                if (motionEvent.getAction() == 0) {
                    z5 = false;
                } else {
                    z5 = J(motionEvent);
                }
            } else {
                interfaceC2061P.b(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f6403B = null;
                }
                z5 = true;
            }
            if (z5) {
                m0();
                setScrollState(0);
                return true;
            }
            AbstractC2057L abstractC2057L = this.f6469x;
            if (abstractC2057L != null) {
                boolean d6 = abstractC2057L.d();
                boolean e = this.f6469x.e();
                if (this.f6436c0 == null) {
                    this.f6436c0 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.f6406C0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked != 3) {
                                if (actionMasked != 5) {
                                    if (actionMasked == 6) {
                                        d0(motionEvent);
                                    }
                                } else {
                                    this.f6435b0 = motionEvent.getPointerId(actionIndex);
                                    int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                                    this.f0 = x2;
                                    this.f6437d0 = x2;
                                    int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                                    this.f6439g0 = y5;
                                    this.f6438e0 = y5;
                                }
                            } else {
                                m0();
                                setScrollState(0);
                            }
                        } else {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f6435b0);
                            if (findPointerIndex >= 0) {
                                int x5 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                                int y6 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                                int i10 = this.f0 - x5;
                                int i11 = this.f6439g0 - y6;
                                if (this.f6434a0 != 1) {
                                    if (d6 != 0) {
                                        if (i10 > 0) {
                                            i10 = Math.max(0, i10 - this.f6440h0);
                                        } else {
                                            i10 = Math.min(0, i10 + this.f6440h0);
                                        }
                                        if (i10 != 0) {
                                            z6 = true;
                                            if (e) {
                                                if (i11 > 0) {
                                                    i11 = Math.max(0, i11 - this.f6440h0);
                                                } else {
                                                    i11 = Math.min(0, i11 + this.f6440h0);
                                                }
                                                if (i11 != 0) {
                                                    z6 = true;
                                                }
                                            }
                                            if (z6) {
                                                setScrollState(1);
                                            }
                                        }
                                    }
                                    z6 = false;
                                    if (e) {
                                    }
                                    if (z6) {
                                    }
                                }
                                if (this.f6434a0 == 1) {
                                    int[] iArr2 = this.f6408D0;
                                    iArr2[0] = 0;
                                    iArr2[1] = 0;
                                    int i02 = i10 - i0(i10, motionEvent.getY());
                                    int j02 = i11 - j0(i11, motionEvent.getX());
                                    if (d6 != 0) {
                                        i6 = i02;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (e) {
                                        i7 = j02;
                                    } else {
                                        i7 = 0;
                                    }
                                    boolean y7 = y(i6, i7, 0, this.f6408D0, this.f6404B0);
                                    int[] iArr3 = this.f6404B0;
                                    if (y7) {
                                        i02 -= iArr2[0];
                                        j02 -= iArr2[1];
                                        iArr[0] = iArr[0] + iArr3[0];
                                        iArr[1] = iArr[1] + iArr3[1];
                                        getParent().requestDisallowInterceptTouchEvent(true);
                                    }
                                    int i12 = i02;
                                    int i13 = j02;
                                    this.f0 = x5 - iArr3[0];
                                    this.f6439g0 = y6 - iArr3[1];
                                    if (d6 != 0) {
                                        i8 = i12;
                                    } else {
                                        i8 = 0;
                                    }
                                    if (e) {
                                        i9 = i13;
                                    } else {
                                        i9 = 0;
                                    }
                                    if (n0(i8, i9, 0, motionEvent)) {
                                        getParent().requestDisallowInterceptTouchEvent(true);
                                    }
                                    RunnableC2076k runnableC2076k = this.f6454p0;
                                    if (runnableC2076k != null && (i12 != 0 || i13 != 0)) {
                                        runnableC2076k.a(this, i12, i13);
                                    }
                                }
                            }
                        }
                    } else {
                        this.f6436c0.addMovement(obtain);
                        this.f6436c0.computeCurrentVelocity(1000, this.f6444k0);
                        if (d6 != 0) {
                            f6 = -this.f6436c0.getXVelocity(this.f6435b0);
                        } else {
                            f6 = 0.0f;
                        }
                        if (e) {
                            f7 = -this.f6436c0.getYVelocity(this.f6435b0);
                        } else {
                            f7 = 0.0f;
                        }
                        if ((f6 == 0.0f && f7 == 0.0f) || !N((int) f6, (int) f7)) {
                            setScrollState(0);
                        }
                        m0();
                        obtain.recycle();
                        return true;
                    }
                } else {
                    this.f6435b0 = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.f0 = x6;
                    this.f6437d0 = x6;
                    int y8 = (int) (motionEvent.getY() + 0.5f);
                    this.f6439g0 = y8;
                    this.f6438e0 = y8;
                    int i14 = d6;
                    if (e) {
                        i14 = (d6 ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i14, 0);
                }
                this.f6436c0.addMovement(obtain);
                obtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        int k5 = this.f6453p.k();
        for (int i6 = 0; i6 < k5; i6++) {
            e0 S5 = S(this.f6453p.j(i6));
            if (!S5.D()) {
                S5.f23684n = -1;
                S5.f23687q = -1;
            }
        }
        C2065U c2065u = this.f6447m;
        ArrayList arrayList = c2065u.f23624c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            e0 e0Var = (e0) arrayList.get(i7);
            e0Var.f23684n = -1;
            e0Var.f23687q = -1;
        }
        ArrayList arrayList2 = c2065u.f23622a;
        int size2 = arrayList2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            e0 e0Var2 = (e0) arrayList2.get(i8);
            e0Var2.f23684n = -1;
            e0Var2.f23687q = -1;
        }
        ArrayList arrayList3 = c2065u.f23623b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i9 = 0; i9 < size3; i9++) {
                e0 e0Var3 = (e0) c2065u.f23623b.get(i9);
                e0Var3.f23684n = -1;
                e0Var3.f23687q = -1;
            }
        }
    }

    public final void p0(int i6) {
        if (!this.f6415H) {
            w0();
            AbstractC2057L abstractC2057L = this.f6469x;
            if (abstractC2057L == null) {
                return;
            }
            abstractC2057L.q0(i6);
            awakenScrollBars();
        }
    }

    public final void q(int i6, int i7) {
        boolean z5;
        EdgeEffect edgeEffect = this.f6429S;
        if (edgeEffect != null && !edgeEffect.isFinished() && i6 > 0) {
            this.f6429S.onRelease();
            z5 = this.f6429S.isFinished();
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = this.f6431U;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i6 < 0) {
            this.f6431U.onRelease();
            z5 |= this.f6431U.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6430T;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i7 > 0) {
            this.f6430T.onRelease();
            z5 |= this.f6430T.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6432V;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i7 < 0) {
            this.f6432V.onRelease();
            z5 |= this.f6432V.isFinished();
        }
        if (z5) {
            WeakHashMap weakHashMap = S.f2213a;
            postInvalidateOnAnimation();
        }
    }

    public final boolean q0(EdgeEffect edgeEffect, int i6, int i7) {
        if (i6 > 0) {
            return true;
        }
        float y5 = b.y(edgeEffect) * i7;
        float abs = Math.abs(-i6) * 0.35f;
        float f6 = this.f6443k * 0.015f;
        double log = Math.log(abs / f6);
        double d6 = f6394N0;
        if (((float) (Math.exp((d6 / (d6 - 1.0d)) * log) * f6)) < y5) {
            return true;
        }
        return false;
    }

    public final void r0(int i6, int i7, boolean z5) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && !this.f6415H) {
            int i8 = 0;
            if (!abstractC2057L.d()) {
                i6 = 0;
            }
            if (!this.f6469x.e()) {
                i7 = 0;
            }
            if (i6 == 0 && i7 == 0) {
                return;
            }
            if (z5) {
                if (i6 != 0) {
                    i8 = 1;
                }
                if (i7 != 0) {
                    i8 |= 2;
                }
                getScrollingChildHelper().g(i8, 1);
            }
            this.f6452o0.c(i6, i7, Integer.MIN_VALUE, null);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z5) {
        e0 S5 = S(view);
        if (S5 != null) {
            if (S5.y()) {
                S5.f23690t &= -257;
            } else if (!S5.D()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(S5);
                throw new IllegalArgumentException(Up.l(this, sb));
            }
        } else if (f6391K0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(Up.l(this, sb2));
        }
        view.clearAnimation();
        u(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C2089x c2089x = this.f6469x.e;
        if ((c2089x == null || !c2089x.e) && !X() && view2 != null) {
            l0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.f6469x.n0(this, view, rect, z5, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        ArrayList arrayList = this.f6401A;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((InterfaceC2061P) arrayList.get(i6)).e(z5);
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f6411F == 0 && !this.f6415H) {
            super.requestLayout();
        } else {
            this.f6413G = true;
        }
    }

    public final void s() {
        p pVar = this.f6453p;
        c cVar = this.f6451o;
        if (this.f6409E && !this.f6424N) {
            if (cVar.k()) {
                int i6 = cVar.f16171a;
                if ((i6 & 4) != 0 && (i6 & 11) == 0) {
                    int i7 = i.f1809a;
                    Trace.beginSection("RV PartialInvalidate");
                    t0();
                    b0();
                    cVar.q();
                    if (!this.f6413G) {
                        int g = pVar.g();
                        int i8 = 0;
                        while (true) {
                            if (i8 < g) {
                                e0 S5 = S(pVar.f(i8));
                                if (S5 != null && !S5.D() && S5.z()) {
                                    v();
                                    break;
                                }
                                i8++;
                            } else {
                                cVar.c();
                                break;
                            }
                        }
                    }
                    u0(true);
                    c0(true);
                    Trace.endSection();
                    return;
                }
                if (cVar.k()) {
                    int i9 = i.f1809a;
                    Trace.beginSection("RV FullInvalidate");
                    v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            return;
        }
        int i10 = i.f1809a;
        Trace.beginSection("RV FullInvalidate");
        v();
        Trace.endSection();
    }

    public final void s0(int i6) {
        AbstractC2057L abstractC2057L;
        if (this.f6415H || (abstractC2057L = this.f6469x) == null) {
            return;
        }
        abstractC2057L.A0(this, i6);
    }

    @Override // android.view.View
    public final void scrollBy(int i6, int i7) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && !this.f6415H) {
            boolean d6 = abstractC2057L.d();
            boolean e = this.f6469x.e();
            if (!d6 && !e) {
                return;
            }
            if (!d6) {
                i6 = 0;
            }
            if (!e) {
                i7 = 0;
            }
            n0(i6, i7, 0, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i6, int i7) {
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i6;
        if (X()) {
            int i7 = 0;
            if (accessibilityEvent != null) {
                i6 = accessibilityEvent.getContentChangeTypes();
            } else {
                i6 = 0;
            }
            if (i6 != 0) {
                i7 = i6;
            }
            this.f6419J |= i7;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(g0 g0Var) {
        this.f6472y0 = g0Var;
        S.p(this, g0Var);
    }

    public void setAdapter(AbstractC2049D abstractC2049D) {
        setLayoutFrozen(false);
        AbstractC2049D abstractC2049D2 = this.f6467w;
        W w5 = this.f6445l;
        if (abstractC2049D2 != null) {
            abstractC2049D2.f23586k.unregisterObserver(w5);
            this.f6467w.m();
        }
        AbstractC2054I abstractC2054I = this.f6433W;
        if (abstractC2054I != null) {
            abstractC2054I.e();
        }
        AbstractC2057L abstractC2057L = this.f6469x;
        C2065U c2065u = this.f6447m;
        if (abstractC2057L != null) {
            abstractC2057L.j0(c2065u);
            this.f6469x.k0(c2065u);
        }
        c2065u.f23622a.clear();
        c2065u.f();
        c cVar = this.f6451o;
        cVar.r((ArrayList) cVar.f16173c);
        cVar.r((ArrayList) cVar.f16174d);
        cVar.f16171a = 0;
        AbstractC2049D abstractC2049D3 = this.f6467w;
        this.f6467w = abstractC2049D;
        if (abstractC2049D != null) {
            abstractC2049D.f23586k.registerObserver(w5);
            abstractC2049D.i(this);
        }
        AbstractC2057L abstractC2057L2 = this.f6469x;
        if (abstractC2057L2 != null) {
            abstractC2057L2.R();
        }
        AbstractC2049D abstractC2049D4 = this.f6467w;
        c2065u.f23622a.clear();
        c2065u.f();
        c2065u.e(abstractC2049D3, true);
        C2064T c6 = c2065u.c();
        if (abstractC2049D3 != null) {
            c6.f23620b--;
        }
        if (c6.f23620b == 0) {
            c6.a();
        }
        if (abstractC2049D4 != null) {
            c6.f23620b++;
        }
        c2065u.d();
        this.f6458r0.f23643f = true;
        g0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC2052G interfaceC2052G) {
        boolean z5;
        if (interfaceC2052G == null) {
            return;
        }
        if (interfaceC2052G != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        setChildrenDrawingOrderEnabled(z5);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f6457r) {
            this.f6432V = null;
            this.f6430T = null;
            this.f6431U = null;
            this.f6429S = null;
        }
        this.f6457r = z5;
        super.setClipToPadding(z5);
        if (this.f6409E) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC2053H abstractC2053H) {
        abstractC2053H.getClass();
        this.f6428R = abstractC2053H;
        this.f6432V = null;
        this.f6430T = null;
        this.f6431U = null;
        this.f6429S = null;
    }

    public void setHasFixedSize(boolean z5) {
        this.f6407D = z5;
    }

    public void setItemAnimator(AbstractC2054I abstractC2054I) {
        AbstractC2054I abstractC2054I2 = this.f6433W;
        if (abstractC2054I2 != null) {
            abstractC2054I2.e();
            this.f6433W.f23589a = null;
        }
        this.f6433W = abstractC2054I;
        if (abstractC2054I != null) {
            abstractC2054I.f23589a = this.f6468w0;
        }
    }

    public void setItemViewCacheSize(int i6) {
        C2065U c2065u = this.f6447m;
        c2065u.e = i6;
        c2065u.m();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    public void setLayoutManager(AbstractC2057L abstractC2057L) {
        RecyclerView recyclerView;
        if (abstractC2057L == this.f6469x) {
            return;
        }
        w0();
        AbstractC2057L abstractC2057L2 = this.f6469x;
        C2065U c2065u = this.f6447m;
        if (abstractC2057L2 != null) {
            AbstractC2054I abstractC2054I = this.f6433W;
            if (abstractC2054I != null) {
                abstractC2054I.e();
            }
            this.f6469x.j0(c2065u);
            this.f6469x.k0(c2065u);
            c2065u.f23622a.clear();
            c2065u.f();
            if (this.f6405C) {
                AbstractC2057L abstractC2057L3 = this.f6469x;
                abstractC2057L3.g = false;
                abstractC2057L3.S(this);
            }
            this.f6469x.w0(null);
            this.f6469x = null;
        } else {
            c2065u.f23622a.clear();
            c2065u.f();
        }
        p pVar = this.f6453p;
        ((A1.e) pVar.f7058d).p();
        ArrayList arrayList = (ArrayList) pVar.e;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = (RecyclerView) ((j) pVar.f7057c).f6352l;
            if (size < 0) {
                break;
            }
            e0 S5 = S((View) arrayList.get(size));
            if (S5 != null) {
                int i6 = S5.f23696z;
                if (recyclerView.X()) {
                    S5.f23678A = i6;
                    recyclerView.f6410E0.add(S5);
                } else {
                    WeakHashMap weakHashMap = S.f2213a;
                    S5.f23681k.setImportantForAccessibility(i6);
                }
                S5.f23696z = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = recyclerView.getChildAt(i7);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f6469x = abstractC2057L;
        if (abstractC2057L != null) {
            if (abstractC2057L.f23599b == null) {
                abstractC2057L.w0(this);
                if (this.f6405C) {
                    this.f6469x.g = true;
                }
            } else {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(abstractC2057L);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(Up.l(abstractC2057L.f23599b, sb));
            }
        }
        c2065u.m();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        C0080m scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f2279d) {
            WeakHashMap weakHashMap = S.f2213a;
            I.n(scrollingChildHelper.f2278c);
        }
        scrollingChildHelper.f2279d = z5;
    }

    public void setOnFlingListener(AbstractC2060O abstractC2060O) {
        this.f6441i0 = abstractC2060O;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC2062Q abstractC2062Q) {
        this.f6460s0 = abstractC2062Q;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.f6450n0 = z5;
    }

    public void setRecycledViewPool(C2064T c2064t) {
        C2065U c2065u = this.f6447m;
        RecyclerView recyclerView = c2065u.f23627h;
        c2065u.e(recyclerView.f6467w, false);
        if (c2065u.g != null) {
            r2.f23620b--;
        }
        c2065u.g = c2064t;
        if (c2064t != null && recyclerView.getAdapter() != null) {
            c2065u.g.f23620b++;
        }
        c2065u.d();
    }

    public void setScrollState(int i6) {
        C2089x c2089x;
        if (i6 != this.f6434a0) {
            if (f6392L0) {
                new Exception();
            }
            this.f6434a0 = i6;
            if (i6 != 2) {
                d0 d0Var = this.f6452o0;
                d0Var.f23671q.removeCallbacks(d0Var);
                d0Var.f23667m.abortAnimation();
                AbstractC2057L abstractC2057L = this.f6469x;
                if (abstractC2057L != null && (c2089x = abstractC2057L.e) != null) {
                    c2089x.g();
                }
            }
            AbstractC2057L abstractC2057L2 = this.f6469x;
            if (abstractC2057L2 != null) {
                abstractC2057L2.h0(i6);
            }
            AbstractC2062Q abstractC2062Q = this.f6460s0;
            if (abstractC2062Q != null) {
                abstractC2062Q.a(this, i6);
            }
            ArrayList arrayList = this.f6462t0;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((AbstractC2062Q) this.f6462t0.get(size)).a(this, i6);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i6 != 1) {
            this.f6440h0 = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f6440h0 = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(c0 c0Var) {
        this.f6447m.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i6) {
        return getScrollingChildHelper().g(i6, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        if (z5 != this.f6415H) {
            n("Do not suppressLayout in layout or scroll");
            if (!z5) {
                this.f6415H = false;
                if (this.f6413G && this.f6469x != null && this.f6467w != null) {
                    requestLayout();
                }
                this.f6413G = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6415H = true;
            this.f6417I = true;
            w0();
        }
    }

    public final void t(int i6, int i7) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = S.f2213a;
        setMeasuredDimension(AbstractC2057L.g(i6, paddingRight, getMinimumWidth()), AbstractC2057L.g(i7, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void t0() {
        int i6 = this.f6411F + 1;
        this.f6411F = i6;
        if (i6 == 1 && !this.f6415H) {
            this.f6413G = false;
        }
    }

    public final void u(View view) {
        e0 S5 = S(view);
        AbstractC2049D abstractC2049D = this.f6467w;
        if (abstractC2049D != null && S5 != null) {
            abstractC2049D.p(S5);
        }
        ArrayList arrayList = this.f6423M;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC2059N) this.f6423M.get(size)).c(view);
            }
        }
    }

    public final void u0(boolean z5) {
        if (this.f6411F < 1) {
            if (!f6391K0) {
                this.f6411F = 1;
            } else {
                throw new IllegalStateException(Up.l(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
        }
        if (!z5 && !this.f6415H) {
            this.f6413G = false;
        }
        if (this.f6411F == 1) {
            if (z5 && this.f6413G && !this.f6415H && this.f6469x != null && this.f6467w != null) {
                v();
            }
            if (!this.f6415H) {
                this.f6413G = false;
            }
        }
        this.f6411F--;
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0319, code lost:
    
        if (((java.util.ArrayList) r19.f6453p.e).contains(getFocusedChild()) == false) goto L223;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03c5  */
    /* JADX WARN: Type inference failed for: r12v12, types: [O.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r8v0, types: [m2.h] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        boolean z5;
        boolean z6;
        e0 e0Var;
        View findViewById;
        boolean z7;
        C0083p c0083p;
        ?? r22;
        boolean g;
        boolean z8;
        boolean z9;
        if (this.f6467w == null || this.f6469x == null) {
            return;
        }
        a0 a0Var = this.f6458r0;
        boolean z10 = false;
        a0Var.f23645i = false;
        int i6 = 1;
        if (this.f6414G0 && (this.f6416H0 != getWidth() || this.f6418I0 != getHeight())) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f6416H0 = 0;
        this.f6418I0 = 0;
        this.f6414G0 = false;
        if (a0Var.f23642d == 1) {
            w();
            this.f6469x.s0(this);
            x();
        } else {
            c cVar = this.f6451o;
            if ((((ArrayList) cVar.f16174d).isEmpty() || ((ArrayList) cVar.f16173c).isEmpty()) && !z5 && this.f6469x.f23609n == getWidth() && this.f6469x.f23610o == getHeight()) {
                this.f6469x.s0(this);
            } else {
                this.f6469x.s0(this);
                x();
            }
        }
        a0Var.a(4);
        t0();
        b0();
        a0Var.f23642d = 1;
        boolean z11 = a0Var.f23646j;
        C2065U c2065u = this.f6447m;
        ?? r8 = this.f6455q;
        if (z11) {
            int g5 = this.f6453p.g() - 1;
            while (g5 >= 0) {
                e0 S5 = S(this.f6453p.f(g5));
                if (!S5.D()) {
                    long P5 = P(S5);
                    this.f6433W.getClass();
                    ?? obj = new Object();
                    obj.a(S5);
                    e0 e0Var2 = (e0) ((C2042h) r8.f22688m).e(P5);
                    if (e0Var2 != null && !e0Var2.D()) {
                        C2044j c2044j = (C2044j) r8.f22687l;
                        n0 n0Var = (n0) c2044j.get(e0Var2);
                        if (n0Var != null && (n0Var.f23789a & i6) != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        n0 n0Var2 = (n0) c2044j.get(S5);
                        if (n0Var2 != null && (n0Var2.f23789a & i6) != 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z8 && e0Var2 == S5) {
                            r8.m(S5, obj);
                        } else {
                            C0083p Z5 = r8.Z(e0Var2, 4);
                            r8.m(S5, obj);
                            C0083p Z6 = r8.Z(S5, 8);
                            if (Z5 == null) {
                                int g6 = this.f6453p.g();
                                for (int i7 = 0; i7 < g6; i7++) {
                                    e0 S6 = S(this.f6453p.f(i7));
                                    if (S6 != S5 && P(S6) == P5) {
                                        AbstractC2049D abstractC2049D = this.f6467w;
                                        if (abstractC2049D != null && abstractC2049D.f23587l) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                            sb.append(S6);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(S5);
                                            throw new IllegalStateException(Up.l(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                        sb2.append(S6);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(S5);
                                        throw new IllegalStateException(Up.l(this, sb2));
                                    }
                                }
                                Objects.toString(e0Var2);
                                Objects.toString(S5);
                                G();
                            } else {
                                e0Var2.C(false);
                                if (z8) {
                                    k(e0Var2);
                                }
                                if (e0Var2 != S5) {
                                    if (z9) {
                                        k(S5);
                                    }
                                    e0Var2.f23688r = S5;
                                    k(e0Var2);
                                    c2065u.l(e0Var2);
                                    S5.C(false);
                                    S5.f23689s = e0Var2;
                                }
                                if (this.f6433W.a(e0Var2, S5, Z5, Z6)) {
                                    e0();
                                }
                            }
                        }
                    } else {
                        r8.m(S5, obj);
                    }
                    g5--;
                    i6 = 1;
                }
                g5--;
                i6 = 1;
            }
            C2044j c2044j2 = (C2044j) r8.f22687l;
            int i8 = c2044j2.f23575m - 1;
            while (i8 >= 0) {
                e0 e0Var3 = (e0) c2044j2.f(i8);
                n0 n0Var3 = (n0) c2044j2.h(i8);
                int i9 = n0Var3.f23789a;
                int i10 = i9 & 3;
                C2048C c2048c = this.f6420J0;
                if (i10 == 3) {
                    RecyclerView recyclerView = c2048c.f23585a;
                    recyclerView.f6469x.l0(e0Var3.f23681k, recyclerView.f6447m);
                    r22 = z10;
                } else if ((i9 & 1) != 0) {
                    C0083p c0083p2 = n0Var3.f23790b;
                    if (c0083p2 == null) {
                        RecyclerView recyclerView2 = c2048c.f23585a;
                        recyclerView2.f6469x.l0(e0Var3.f23681k, recyclerView2.f6447m);
                        r22 = z10;
                    } else {
                        c2048c.b(e0Var3, c0083p2, n0Var3.f23791c);
                        r22 = z10;
                    }
                } else if ((i9 & 14) == 14) {
                    c2048c.a(e0Var3, n0Var3.f23790b, n0Var3.f23791c);
                    r22 = z10;
                } else if ((i9 & 12) == 12) {
                    C0083p c0083p3 = n0Var3.f23790b;
                    C0083p c0083p4 = n0Var3.f23791c;
                    c2048c.getClass();
                    e0Var3.C(z10);
                    RecyclerView recyclerView3 = c2048c.f23585a;
                    if (recyclerView3.f6424N) {
                        if (recyclerView3.f6433W.a(e0Var3, e0Var3, c0083p3, c0083p4)) {
                            recyclerView3.e0();
                        }
                    } else {
                        C2073h c2073h = (C2073h) recyclerView3.f6433W;
                        c2073h.getClass();
                        int i11 = c0083p3.f2280a;
                        int i12 = c0083p4.f2280a;
                        if (i11 == i12 && c0083p3.f2281b == c0083p4.f2281b) {
                            c2073h.c(e0Var3);
                            g = false;
                        } else {
                            g = c2073h.g(e0Var3, i11, c0083p3.f2281b, i12, c0083p4.f2281b);
                        }
                        if (g) {
                            recyclerView3.e0();
                        }
                    }
                    r22 = 0;
                } else {
                    if ((i9 & 4) != 0) {
                        c0083p = null;
                        c2048c.b(e0Var3, n0Var3.f23790b, null);
                    } else {
                        c0083p = null;
                        if ((i9 & 8) != 0) {
                            c2048c.a(e0Var3, n0Var3.f23790b, n0Var3.f23791c);
                        }
                    }
                    r22 = 0;
                    n0Var3.f23789a = r22;
                    n0Var3.f23790b = c0083p;
                    n0Var3.f23791c = c0083p;
                    n0.f23788d.c(n0Var3);
                    i8--;
                    z10 = false;
                }
                c0083p = null;
                n0Var3.f23789a = r22;
                n0Var3.f23790b = c0083p;
                n0Var3.f23791c = c0083p;
                n0.f23788d.c(n0Var3);
                i8--;
                z10 = false;
            }
        }
        View view = null;
        this.f6469x.k0(c2065u);
        a0Var.f23640b = a0Var.e;
        int i13 = 0;
        this.f6424N = false;
        this.f6425O = false;
        a0Var.f23646j = false;
        a0Var.f23647k = false;
        this.f6469x.f23602f = false;
        ArrayList arrayList = c2065u.f23623b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L.f23606k) {
            abstractC2057L.f23605j = 0;
            abstractC2057L.f23606k = false;
            c2065u.m();
        }
        this.f6469x.e0(a0Var);
        c0(true);
        u0(false);
        ((C2044j) r8.f22687l).clear();
        ((C2042h) r8.f22688m).b();
        int[] iArr = this.f6474z0;
        int i14 = iArr[0];
        int i15 = iArr[1];
        K(iArr);
        if (iArr[0] == i14 && iArr[1] == i15) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            A(0, 0);
        }
        if (this.f6450n0 && this.f6467w != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j6 = a0Var.f23649m;
            if (j6 != -1 && (z7 = this.f6467w.f23587l) && z7) {
                int k5 = this.f6453p.k();
                e0Var = null;
                int i16 = 0;
                while (true) {
                    if (i16 >= k5) {
                        break;
                    }
                    e0 S7 = S(this.f6453p.j(i16));
                    if (S7 != null && !S7.w() && S7.f23685o == j6) {
                        if (((ArrayList) this.f6453p.e).contains(S7.f23681k)) {
                            e0Var = S7;
                        } else {
                            e0Var = S7;
                            break;
                        }
                    }
                    i16++;
                }
            } else {
                e0Var = null;
            }
            if (e0Var != null) {
                ArrayList arrayList2 = (ArrayList) this.f6453p.e;
                View view2 = e0Var.f23681k;
                if (!arrayList2.contains(view2) && view2.hasFocusable()) {
                    view = view2;
                    if (view != null) {
                        int i17 = a0Var.f23650n;
                        if (i17 != -1 && (findViewById = view.findViewById(i17)) != null && findViewById.isFocusable()) {
                            view = findViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
            if (this.f6453p.g() > 0) {
                int i18 = a0Var.f23648l;
                if (i18 != -1) {
                    i13 = i18;
                }
                int b2 = a0Var.b();
                for (int i19 = i13; i19 < b2; i19++) {
                    e0 M5 = M(i19);
                    if (M5 == null) {
                        break;
                    }
                    View view3 = M5.f23681k;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                }
                int min = Math.min(b2, i13) - 1;
                while (true) {
                    if (min < 0) {
                        break;
                    }
                    e0 M6 = M(min);
                    if (M6 == null) {
                        break;
                    }
                    View view4 = M6.f23681k;
                    if (view4.hasFocusable()) {
                        view = view4;
                        break;
                    }
                    min--;
                }
            }
            if (view != null) {
            }
        }
        a0Var.f23649m = -1L;
        a0Var.f23648l = -1;
        a0Var.f23650n = -1;
    }

    public final void v0(int i6) {
        getScrollingChildHelper().h(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [O.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11, types: [O.p, java.lang.Object] */
    public final void w() {
        View view;
        int f6;
        boolean z5;
        n0 n0Var;
        boolean z6;
        View I5;
        a0 a0Var = this.f6458r0;
        a0Var.a(1);
        H(a0Var);
        a0Var.f23645i = false;
        t0();
        h hVar = this.f6455q;
        ((C2044j) hVar.f22687l).clear();
        C2042h c2042h = (C2042h) hVar.f22688m;
        c2042h.b();
        b0();
        f0();
        e0 e0Var = null;
        if (this.f6450n0 && hasFocus() && this.f6467w != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view != null && (I5 = I(view)) != null) {
            e0Var = R(I5);
        }
        long j6 = -1;
        if (e0Var == null) {
            a0Var.f23649m = -1L;
            a0Var.f23648l = -1;
            a0Var.f23650n = -1;
        } else {
            if (this.f6467w.f23587l) {
                j6 = e0Var.f23685o;
            }
            a0Var.f23649m = j6;
            if (this.f6424N) {
                f6 = -1;
            } else if (e0Var.w()) {
                f6 = e0Var.f23684n;
            } else {
                f6 = e0Var.f();
            }
            a0Var.f23648l = f6;
            View view2 = e0Var.f23681k;
            int id = view2.getId();
            while (!view2.isFocused() && (view2 instanceof ViewGroup) && view2.hasFocus()) {
                view2 = ((ViewGroup) view2).getFocusedChild();
                if (view2.getId() != -1) {
                    id = view2.getId();
                }
            }
            a0Var.f23650n = id;
        }
        if (a0Var.f23646j && this.f6466v0) {
            z5 = true;
        } else {
            z5 = false;
        }
        a0Var.f23644h = z5;
        this.f6466v0 = false;
        this.f6464u0 = false;
        a0Var.g = a0Var.f23647k;
        a0Var.e = this.f6467w.c();
        K(this.f6474z0);
        boolean z7 = a0Var.f23646j;
        C2044j c2044j = (C2044j) hVar.f22687l;
        if (z7) {
            int g = this.f6453p.g();
            for (int i6 = 0; i6 < g; i6++) {
                e0 S5 = S(this.f6453p.f(i6));
                if (!S5.D() && (!S5.u() || this.f6467w.f23587l)) {
                    AbstractC2054I abstractC2054I = this.f6433W;
                    AbstractC2054I.b(S5);
                    S5.r();
                    abstractC2054I.getClass();
                    ?? obj = new Object();
                    obj.a(S5);
                    n0 n0Var2 = (n0) c2044j.get(S5);
                    if (n0Var2 == null) {
                        n0Var2 = n0.a();
                        c2044j.put(S5, n0Var2);
                    }
                    n0Var2.f23790b = obj;
                    n0Var2.f23789a |= 4;
                    if (a0Var.f23644h && S5.z() && !S5.w() && !S5.D() && !S5.u()) {
                        c2042h.i(P(S5), S5);
                    }
                }
            }
        }
        if (a0Var.f23647k) {
            int k5 = this.f6453p.k();
            for (int i7 = 0; i7 < k5; i7++) {
                e0 S6 = S(this.f6453p.j(i7));
                if (f6391K0 && S6.f23683m == -1 && !S6.w()) {
                    throw new IllegalStateException(Up.l(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!S6.D() && S6.f23684n == -1) {
                    S6.f23684n = S6.f23683m;
                }
            }
            boolean z8 = a0Var.f23643f;
            a0Var.f23643f = false;
            this.f6469x.d0(this.f6447m, a0Var);
            a0Var.f23643f = z8;
            for (int i8 = 0; i8 < this.f6453p.g(); i8++) {
                e0 S7 = S(this.f6453p.f(i8));
                if (!S7.D() && ((n0Var = (n0) c2044j.get(S7)) == null || (n0Var.f23789a & 4) == 0)) {
                    AbstractC2054I.b(S7);
                    if ((S7.f23690t & 8192) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    AbstractC2054I abstractC2054I2 = this.f6433W;
                    S7.r();
                    abstractC2054I2.getClass();
                    ?? obj2 = new Object();
                    obj2.a(S7);
                    if (z6) {
                        h0(S7, obj2);
                    } else {
                        n0 n0Var3 = (n0) c2044j.get(S7);
                        if (n0Var3 == null) {
                            n0Var3 = n0.a();
                            c2044j.put(S7, n0Var3);
                        }
                        n0Var3.f23789a |= 2;
                        n0Var3.f23790b = obj2;
                    }
                }
            }
            p();
        } else {
            p();
        }
        c0(true);
        u0(false);
        a0Var.f23642d = 2;
    }

    public final void w0() {
        C2089x c2089x;
        setScrollState(0);
        d0 d0Var = this.f6452o0;
        d0Var.f23671q.removeCallbacks(d0Var);
        d0Var.f23667m.abortAnimation();
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null && (c2089x = abstractC2057L.e) != null) {
            c2089x.g();
        }
    }

    public final void x() {
        boolean z5;
        t0();
        b0();
        a0 a0Var = this.f6458r0;
        a0Var.a(6);
        this.f6451o.d();
        a0Var.e = this.f6467w.c();
        a0Var.f23641c = 0;
        if (this.f6449n != null) {
            AbstractC2049D abstractC2049D = this.f6467w;
            int a6 = f.a(abstractC2049D.f23588m);
            if (a6 == 1 ? abstractC2049D.c() > 0 : a6 != 2) {
                Parcelable parcelable = this.f6449n.f23629m;
                if (parcelable != null) {
                    this.f6469x.f0(parcelable);
                }
                this.f6449n = null;
            }
        }
        a0Var.g = false;
        this.f6469x.d0(this.f6447m, a0Var);
        a0Var.f23643f = false;
        if (a0Var.f23646j && this.f6433W != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        a0Var.f23646j = z5;
        a0Var.f23642d = 4;
        c0(true);
        u0(false);
    }

    public final boolean y(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i6, i7, i8, iArr, iArr2);
    }

    public final void z(int i6, int i7, int i8, int i9, int[] iArr, int i10, int[] iArr2) {
        getScrollingChildHelper().d(i6, i7, i8, i9, iArr, i10, iArr2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, r0.h, r0.I] */
    /* JADX WARN: Type inference failed for: r3v18, types: [r0.a0, java.lang.Object] */
    public RecyclerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        float a6;
        float a7;
        int i7;
        TypedArray typedArray;
        int i8;
        char c6;
        char c7;
        char c8;
        ClassLoader classLoader;
        Constructor constructor;
        Object[] objArr;
        int i9 = 1;
        this.f6445l = new W(this);
        this.f6447m = new C2065U(this);
        this.f6455q = new h(28);
        this.f6459s = new RunnableC2047B(this, 0);
        this.f6461t = new Rect();
        this.f6463u = new Rect();
        this.f6465v = new RectF();
        this.f6471y = new ArrayList();
        this.f6473z = new ArrayList();
        this.f6401A = new ArrayList();
        this.f6411F = 0;
        this.f6424N = false;
        this.f6425O = false;
        this.f6426P = 0;
        this.f6427Q = 0;
        this.f6428R = f6400T0;
        ?? obj = new Object();
        obj.f23589a = null;
        obj.f23590b = new ArrayList();
        obj.f23591c = 120L;
        obj.f23592d = 120L;
        obj.e = 250L;
        obj.f23593f = 250L;
        obj.g = true;
        obj.f23711h = new ArrayList();
        obj.f23712i = new ArrayList();
        obj.f23713j = new ArrayList();
        obj.f23714k = new ArrayList();
        obj.f23715l = new ArrayList();
        obj.f23716m = new ArrayList();
        obj.f23717n = new ArrayList();
        obj.f23718o = new ArrayList();
        obj.f23719p = new ArrayList();
        obj.f23720q = new ArrayList();
        obj.f23721r = new ArrayList();
        this.f6433W = obj;
        this.f6434a0 = 0;
        this.f6435b0 = -1;
        this.f6446l0 = Float.MIN_VALUE;
        this.f6448m0 = Float.MIN_VALUE;
        this.f6450n0 = true;
        this.f6452o0 = new d0(this);
        this.f6456q0 = f6397Q0 ? new Object() : null;
        ?? obj2 = new Object();
        obj2.f23639a = -1;
        obj2.f23640b = 0;
        obj2.f23641c = 0;
        obj2.f23642d = 1;
        obj2.e = 0;
        obj2.f23643f = false;
        obj2.g = false;
        obj2.f23644h = false;
        obj2.f23645i = false;
        obj2.f23646j = false;
        obj2.f23647k = false;
        this.f6458r0 = obj2;
        this.f6464u0 = false;
        this.f6466v0 = false;
        C2048C c2048c = new C2048C(this);
        this.f6468w0 = c2048c;
        this.f6470x0 = false;
        this.f6474z0 = new int[2];
        this.f6404B0 = new int[2];
        this.f6406C0 = new int[2];
        this.f6408D0 = new int[2];
        this.f6410E0 = new ArrayList();
        this.f6412F0 = new RunnableC2047B(this, i9);
        this.f6416H0 = 0;
        this.f6418I0 = 0;
        this.f6420J0 = new C2048C(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6440h0 = viewConfiguration.getScaledTouchSlop();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            Method method = T.f2218a;
            a6 = w.c(viewConfiguration);
        } else {
            a6 = T.a(viewConfiguration, context);
        }
        this.f6446l0 = a6;
        if (i10 >= 26) {
            a7 = w.d(viewConfiguration);
        } else {
            a7 = T.a(viewConfiguration, context);
        }
        this.f6448m0 = a7;
        this.f6442j0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6444k0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f6443k = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f6433W.f23589a = c2048c;
        this.f6451o = new c(new C1708b(15, this));
        this.f6453p = new p(new j(18, this));
        WeakHashMap weakHashMap = S.f2213a;
        if ((i10 >= 26 ? L.a(this) : 0) == 0 && i10 >= 26) {
            L.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f6422L = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new g0(this));
        int[] iArr = AbstractC2021a.f23470a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        S.o(this, context, iArr, attributeSet, obtainStyledAttributes, i6);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f6457r = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                c6 = 3;
                c7 = 2;
                c8 = 1;
                typedArray = obtainStyledAttributes;
                i7 = i6;
                i8 = 4;
                new C2074i(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.google.android.renderscript.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.google.android.renderscript.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.google.android.renderscript.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException(Up.l(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
        } else {
            i7 = i6;
            typedArray = obtainStyledAttributes;
            i8 = 4;
            c6 = 3;
            c7 = 2;
            c8 = 1;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(str, false, classLoader).asSubclass(AbstractC2057L.class);
                    try {
                        constructor = asSubclass.getConstructor(f6398R0);
                        Object[] objArr2 = new Object[i8];
                        objArr2[0] = context;
                        objArr2[c8] = attributeSet;
                        objArr2[c7] = Integer.valueOf(i7);
                        objArr2[c6] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e4) {
                            e4.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e4);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC2057L) constructor.newInstance(objArr));
                } catch (ClassCastException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e6);
                } catch (ClassNotFoundException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e7);
                } catch (IllegalAccessException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e8);
                } catch (InstantiationException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e9);
                } catch (InvocationTargetException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e10);
                }
            }
        }
        int[] iArr2 = f6393M0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i7, 0);
        S.o(this, context, iArr2, attributeSet, obtainStyledAttributes2, i7);
        boolean z5 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z5);
        setTag(com.google.android.renderscript.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC2057L abstractC2057L = this.f6469x;
        if (abstractC2057L != null) {
            return abstractC2057L.t(layoutParams);
        }
        throw new IllegalStateException(Up.l(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Deprecated
    public void setRecyclerListener(V v5) {
    }
}
