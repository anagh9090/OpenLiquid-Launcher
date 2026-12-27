package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.emoji2.text.e;
import com.google.android.gms.internal.ads.C0414a3;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.List;
import r.C2041g;
import r0.AbstractC2057L;
import r0.C2056K;
import r0.C2058M;
import r0.C2065U;
import r0.C2086u;
import r0.C2087v;
import r0.C2088w;
import r0.C2089x;
import r0.Z;
import r0.a0;
import r0.e0;

/* loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC2057L implements Z {

    /* renamed from: A, reason: collision with root package name */
    public final C0414a3 f6376A;

    /* renamed from: B, reason: collision with root package name */
    public final C2086u f6377B;

    /* renamed from: C, reason: collision with root package name */
    public final int f6378C;

    /* renamed from: D, reason: collision with root package name */
    public final int[] f6379D;

    /* renamed from: p, reason: collision with root package name */
    public int f6380p;

    /* renamed from: q, reason: collision with root package name */
    public C2087v f6381q;

    /* renamed from: r, reason: collision with root package name */
    public e f6382r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f6383s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6384t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f6385u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6386v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f6387w;

    /* renamed from: x, reason: collision with root package name */
    public int f6388x;

    /* renamed from: y, reason: collision with root package name */
    public int f6389y;

    /* renamed from: z, reason: collision with root package name */
    public C2088w f6390z;

    /* JADX WARN: Type inference failed for: r2v1, types: [r0.u, java.lang.Object] */
    public LinearLayoutManager(int i6) {
        this.f6380p = 1;
        this.f6384t = false;
        this.f6385u = false;
        this.f6386v = false;
        this.f6387w = true;
        this.f6388x = -1;
        this.f6389y = Integer.MIN_VALUE;
        this.f6390z = null;
        this.f6376A = new C0414a3();
        this.f6377B = new Object();
        this.f6378C = 2;
        this.f6379D = new int[2];
        e1(i6);
        c(null);
        if (this.f6384t) {
            this.f6384t = false;
            o0();
        }
    }

    @Override // r0.AbstractC2057L
    public void A0(RecyclerView recyclerView, int i6) {
        C2089x c2089x = new C2089x(recyclerView.getContext());
        c2089x.f23866a = i6;
        B0(c2089x);
    }

    @Override // r0.AbstractC2057L
    public boolean C0() {
        if (this.f6390z == null && this.f6383s == this.f6386v) {
            return true;
        }
        return false;
    }

    public void D0(a0 a0Var, int[] iArr) {
        int i6;
        int i7;
        if (a0Var.f23639a != -1) {
            i6 = this.f6382r.l();
        } else {
            i6 = 0;
        }
        if (this.f6381q.f23857f == -1) {
            i7 = 0;
        } else {
            i7 = i6;
            i6 = 0;
        }
        iArr[0] = i6;
        iArr[1] = i7;
    }

    public void E0(a0 a0Var, C2087v c2087v, C2041g c2041g) {
        int i6 = c2087v.f23856d;
        if (i6 >= 0 && i6 < a0Var.b()) {
            c2041g.b(i6, Math.max(0, c2087v.g));
        }
    }

    public final int F0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        e eVar = this.f6382r;
        boolean z5 = !this.f6387w;
        return com.bumptech.glide.e.i(a0Var, eVar, M0(z5), L0(z5), this, this.f6387w);
    }

    public final int G0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        e eVar = this.f6382r;
        boolean z5 = !this.f6387w;
        return com.bumptech.glide.e.j(a0Var, eVar, M0(z5), L0(z5), this, this.f6387w, this.f6385u);
    }

    public final int H0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        J0();
        e eVar = this.f6382r;
        boolean z5 = !this.f6387w;
        return com.bumptech.glide.e.k(a0Var, eVar, M0(z5), L0(z5), this, this.f6387w);
    }

    public final int I0(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 17) {
                    if (i6 != 33) {
                        if (i6 != 66) {
                            if (i6 == 130 && this.f6380p == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.f6380p == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.f6380p == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.f6380p == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.f6380p != 1 && W0()) {
                return -1;
            }
            return 1;
        }
        if (this.f6380p == 1 || !W0()) {
            return -1;
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r0.v, java.lang.Object] */
    public final void J0() {
        if (this.f6381q == null) {
            ?? obj = new Object();
            obj.f23853a = true;
            obj.f23858h = 0;
            obj.f23859i = 0;
            obj.f23861k = null;
            this.f6381q = obj;
        }
    }

    public final int K0(C2065U c2065u, C2087v c2087v, a0 a0Var, boolean z5) {
        int i6;
        int i7 = c2087v.f23855c;
        int i8 = c2087v.g;
        if (i8 != Integer.MIN_VALUE) {
            if (i7 < 0) {
                c2087v.g = i8 + i7;
            }
            Z0(c2065u, c2087v);
        }
        int i9 = c2087v.f23855c + c2087v.f23858h;
        while (true) {
            if ((!c2087v.f23862l && i9 <= 0) || (i6 = c2087v.f23856d) < 0 || i6 >= a0Var.b()) {
                break;
            }
            C2086u c2086u = this.f6377B;
            c2086u.f23849a = 0;
            c2086u.f23850b = false;
            c2086u.f23851c = false;
            c2086u.f23852d = false;
            X0(c2065u, a0Var, c2087v, c2086u);
            if (!c2086u.f23850b) {
                int i10 = c2087v.f23854b;
                int i11 = c2086u.f23849a;
                c2087v.f23854b = (c2087v.f23857f * i11) + i10;
                if (!c2086u.f23851c || c2087v.f23861k != null || !a0Var.g) {
                    c2087v.f23855c -= i11;
                    i9 -= i11;
                }
                int i12 = c2087v.g;
                if (i12 != Integer.MIN_VALUE) {
                    int i13 = i12 + i11;
                    c2087v.g = i13;
                    int i14 = c2087v.f23855c;
                    if (i14 < 0) {
                        c2087v.g = i13 + i14;
                    }
                    Z0(c2065u, c2087v);
                }
                if (z5 && c2086u.f23852d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i7 - c2087v.f23855c;
    }

    public final View L0(boolean z5) {
        if (this.f6385u) {
            return Q0(0, v(), z5, true);
        }
        return Q0(v() - 1, -1, z5, true);
    }

    @Override // r0.AbstractC2057L
    public final boolean M() {
        return true;
    }

    public final View M0(boolean z5) {
        if (this.f6385u) {
            return Q0(v() - 1, -1, z5, true);
        }
        return Q0(0, v(), z5, true);
    }

    public final int N0() {
        View Q02 = Q0(0, v(), false, true);
        if (Q02 == null) {
            return -1;
        }
        return AbstractC2057L.I(Q02);
    }

    public final int O0() {
        View Q02 = Q0(v() - 1, -1, false, true);
        if (Q02 == null) {
            return -1;
        }
        return AbstractC2057L.I(Q02);
    }

    public final View P0(int i6, int i7) {
        int i8;
        int i9;
        J0();
        if (i7 > i6 || i7 < i6) {
            if (this.f6382r.e(u(i6)) < this.f6382r.k()) {
                i8 = 16644;
                i9 = 16388;
            } else {
                i8 = 4161;
                i9 = 4097;
            }
            if (this.f6380p == 0) {
                return this.f23600c.C(i6, i7, i8, i9);
            }
            return this.f23601d.C(i6, i7, i8, i9);
        }
        return u(i6);
    }

    public final View Q0(int i6, int i7, boolean z5, boolean z6) {
        int i8;
        J0();
        int i9 = 320;
        if (z5) {
            i8 = 24579;
        } else {
            i8 = 320;
        }
        if (!z6) {
            i9 = 0;
        }
        if (this.f6380p == 0) {
            return this.f23600c.C(i6, i7, i8, i9);
        }
        return this.f23601d.C(i6, i7, i8, i9);
    }

    public View R0(C2065U c2065u, a0 a0Var, boolean z5, boolean z6) {
        int i6;
        int i7;
        int i8;
        boolean z7;
        boolean z8;
        J0();
        int v5 = v();
        if (z6) {
            i7 = v() - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = v5;
            i7 = 0;
            i8 = 1;
        }
        int b2 = a0Var.b();
        int k5 = this.f6382r.k();
        int g = this.f6382r.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i7 != i6) {
            View u4 = u(i7);
            int I5 = AbstractC2057L.I(u4);
            int e = this.f6382r.e(u4);
            int b6 = this.f6382r.b(u4);
            if (I5 >= 0 && I5 < b2) {
                if (((C2058M) u4.getLayoutParams()).f23611a.w()) {
                    if (view3 == null) {
                        view3 = u4;
                    }
                } else {
                    if (b6 <= k5 && e < k5) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (e >= g && b6 > g) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (!z7 && !z8) {
                        return u4;
                    }
                    if (z5) {
                        if (!z8) {
                            if (view != null) {
                            }
                            view = u4;
                        }
                        view2 = u4;
                    } else {
                        if (!z7) {
                            if (view != null) {
                            }
                            view = u4;
                        }
                        view2 = u4;
                    }
                }
            }
            i7 += i8;
        }
        if (view != null) {
            return view;
        }
        if (view2 != null) {
            return view2;
        }
        return view3;
    }

    public final int S0(int i6, C2065U c2065u, a0 a0Var, boolean z5) {
        int g;
        int g5 = this.f6382r.g() - i6;
        if (g5 > 0) {
            int i7 = -c1(-g5, c2065u, a0Var);
            int i8 = i6 + i7;
            if (z5 && (g = this.f6382r.g() - i8) > 0) {
                this.f6382r.o(g);
                return g + i7;
            }
            return i7;
        }
        return 0;
    }

    @Override // r0.AbstractC2057L
    public View T(View view, int i6, C2065U c2065u, a0 a0Var) {
        int I02;
        View P02;
        View U0;
        b1();
        if (v() != 0 && (I02 = I0(i6)) != Integer.MIN_VALUE) {
            J0();
            g1(I02, (int) (this.f6382r.l() * 0.33333334f), false, a0Var);
            C2087v c2087v = this.f6381q;
            c2087v.g = Integer.MIN_VALUE;
            c2087v.f23853a = false;
            K0(c2065u, c2087v, a0Var, true);
            if (I02 == -1) {
                if (this.f6385u) {
                    P02 = P0(v() - 1, -1);
                } else {
                    P02 = P0(0, v());
                }
            } else if (this.f6385u) {
                P02 = P0(0, v());
            } else {
                P02 = P0(v() - 1, -1);
            }
            if (I02 == -1) {
                U0 = V0();
            } else {
                U0 = U0();
            }
            if (U0.hasFocusable()) {
                if (P02 != null) {
                    return U0;
                }
            } else {
                return P02;
            }
        }
        return null;
    }

    public final int T0(int i6, C2065U c2065u, a0 a0Var, boolean z5) {
        int k5;
        int k6 = i6 - this.f6382r.k();
        if (k6 > 0) {
            int i7 = -c1(k6, c2065u, a0Var);
            int i8 = i6 + i7;
            if (z5 && (k5 = i8 - this.f6382r.k()) > 0) {
                this.f6382r.o(-k5);
                return i7 - k5;
            }
            return i7;
        }
        return 0;
    }

    @Override // r0.AbstractC2057L
    public void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(N0());
            accessibilityEvent.setToIndex(O0());
        }
    }

    public final View U0() {
        int v5;
        if (this.f6385u) {
            v5 = 0;
        } else {
            v5 = v() - 1;
        }
        return u(v5);
    }

    public final View V0() {
        int i6;
        if (this.f6385u) {
            i6 = v() - 1;
        } else {
            i6 = 0;
        }
        return u(i6);
    }

    public final boolean W0() {
        if (D() == 1) {
            return true;
        }
        return false;
    }

    public void X0(C2065U c2065u, a0 a0Var, C2087v c2087v, C2086u c2086u) {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z6;
        View b2 = c2087v.b(c2065u);
        if (b2 == null) {
            c2086u.f23850b = true;
            return;
        }
        C2058M c2058m = (C2058M) b2.getLayoutParams();
        if (c2087v.f23861k == null) {
            boolean z7 = this.f6385u;
            if (c2087v.f23857f == -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z7 == z6) {
                b(-1, b2, false);
            } else {
                b(0, b2, false);
            }
        } else {
            boolean z8 = this.f6385u;
            if (c2087v.f23857f == -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z8 == z5) {
                b(-1, b2, true);
            } else {
                b(0, b2, true);
            }
        }
        C2058M c2058m2 = (C2058M) b2.getLayoutParams();
        Rect U5 = this.f23599b.U(b2);
        int i10 = U5.left + U5.right;
        int i11 = U5.top + U5.bottom;
        int w5 = AbstractC2057L.w(d(), this.f23609n, this.f23607l, G() + F() + ((ViewGroup.MarginLayoutParams) c2058m2).leftMargin + ((ViewGroup.MarginLayoutParams) c2058m2).rightMargin + i10, ((ViewGroup.MarginLayoutParams) c2058m2).width);
        int w6 = AbstractC2057L.w(e(), this.f23610o, this.f23608m, E() + H() + ((ViewGroup.MarginLayoutParams) c2058m2).topMargin + ((ViewGroup.MarginLayoutParams) c2058m2).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) c2058m2).height);
        if (x0(b2, w5, w6, c2058m2)) {
            b2.measure(w5, w6);
        }
        c2086u.f23849a = this.f6382r.c(b2);
        if (this.f6380p == 1) {
            if (W0()) {
                i9 = this.f23609n - G();
                i6 = i9 - this.f6382r.d(b2);
            } else {
                i6 = F();
                i9 = this.f6382r.d(b2) + i6;
            }
            if (c2087v.f23857f == -1) {
                i7 = c2087v.f23854b;
                i8 = i7 - c2086u.f23849a;
            } else {
                i8 = c2087v.f23854b;
                i7 = c2086u.f23849a + i8;
            }
        } else {
            int H5 = H();
            int d6 = this.f6382r.d(b2) + H5;
            if (c2087v.f23857f == -1) {
                int i12 = c2087v.f23854b;
                int i13 = i12 - c2086u.f23849a;
                i9 = i12;
                i7 = d6;
                i6 = i13;
                i8 = H5;
            } else {
                int i14 = c2087v.f23854b;
                int i15 = c2086u.f23849a + i14;
                i6 = i14;
                i7 = d6;
                i8 = H5;
                i9 = i15;
            }
        }
        AbstractC2057L.O(b2, i6, i8, i9, i7);
        if (c2058m.f23611a.w() || c2058m.f23611a.z()) {
            c2086u.f23851c = true;
        }
        c2086u.f23852d = b2.hasFocusable();
    }

    public final void Z0(C2065U c2065u, C2087v c2087v) {
        if (c2087v.f23853a && !c2087v.f23862l) {
            int i6 = c2087v.g;
            int i7 = c2087v.f23859i;
            if (c2087v.f23857f == -1) {
                int v5 = v();
                if (i6 >= 0) {
                    int f6 = (this.f6382r.f() - i6) + i7;
                    if (this.f6385u) {
                        for (int i8 = 0; i8 < v5; i8++) {
                            View u4 = u(i8);
                            if (this.f6382r.e(u4) < f6 || this.f6382r.n(u4) < f6) {
                                a1(c2065u, 0, i8);
                                return;
                            }
                        }
                        return;
                    }
                    int i9 = v5 - 1;
                    for (int i10 = i9; i10 >= 0; i10--) {
                        View u5 = u(i10);
                        if (this.f6382r.e(u5) < f6 || this.f6382r.n(u5) < f6) {
                            a1(c2065u, i9, i10);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i6 >= 0) {
                int i11 = i6 - i7;
                int v6 = v();
                if (this.f6385u) {
                    int i12 = v6 - 1;
                    for (int i13 = i12; i13 >= 0; i13--) {
                        View u6 = u(i13);
                        if (this.f6382r.b(u6) > i11 || this.f6382r.m(u6) > i11) {
                            a1(c2065u, i12, i13);
                            return;
                        }
                    }
                    return;
                }
                for (int i14 = 0; i14 < v6; i14++) {
                    View u7 = u(i14);
                    if (this.f6382r.b(u7) > i11 || this.f6382r.m(u7) > i11) {
                        a1(c2065u, 0, i14);
                        return;
                    }
                }
            }
        }
    }

    @Override // r0.Z
    public final PointF a(int i6) {
        if (v() == 0) {
            return null;
        }
        boolean z5 = false;
        int i7 = 1;
        if (i6 < AbstractC2057L.I(u(0))) {
            z5 = true;
        }
        if (z5 != this.f6385u) {
            i7 = -1;
        }
        if (this.f6380p == 0) {
            return new PointF(i7, 0.0f);
        }
        return new PointF(0.0f, i7);
    }

    public final void a1(C2065U c2065u, int i6, int i7) {
        if (i6 != i7) {
            if (i7 > i6) {
                for (int i8 = i7 - 1; i8 >= i6; i8--) {
                    View u4 = u(i8);
                    m0(i8);
                    c2065u.h(u4);
                }
                return;
            }
            while (i6 > i7) {
                View u5 = u(i6);
                m0(i6);
                c2065u.h(u5);
                i6--;
            }
        }
    }

    public final void b1() {
        if (this.f6380p != 1 && W0()) {
            this.f6385u = !this.f6384t;
        } else {
            this.f6385u = this.f6384t;
        }
    }

    @Override // r0.AbstractC2057L
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.f6390z == null && (recyclerView = this.f23599b) != null) {
            recyclerView.n(str);
        }
    }

    public final int c1(int i6, C2065U c2065u, a0 a0Var) {
        int i7;
        if (v() != 0 && i6 != 0) {
            J0();
            this.f6381q.f23853a = true;
            if (i6 > 0) {
                i7 = 1;
            } else {
                i7 = -1;
            }
            int abs = Math.abs(i6);
            g1(i7, abs, true, a0Var);
            C2087v c2087v = this.f6381q;
            int K02 = K0(c2065u, c2087v, a0Var, false) + c2087v.g;
            if (K02 >= 0) {
                if (abs > K02) {
                    i6 = i7 * K02;
                }
                this.f6382r.o(-i6);
                this.f6381q.f23860j = i6;
                return i6;
            }
        }
        return 0;
    }

    @Override // r0.AbstractC2057L
    public final boolean d() {
        if (this.f6380p == 0) {
            return true;
        }
        return false;
    }

    @Override // r0.AbstractC2057L
    public void d0(C2065U c2065u, a0 a0Var) {
        View view;
        int i6;
        View view2;
        View R02;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        int e;
        int l2;
        int i8;
        boolean z9;
        int i9;
        int i10;
        List list;
        boolean z10;
        int i11;
        int i12;
        int S02;
        int i13;
        View q5;
        int e4;
        int i14;
        int i15;
        int i16 = -1;
        if ((this.f6390z != null || this.f6388x != -1) && a0Var.b() == 0) {
            j0(c2065u);
            return;
        }
        C2088w c2088w = this.f6390z;
        if (c2088w != null && (i15 = c2088w.f23863k) >= 0) {
            this.f6388x = i15;
        }
        J0();
        this.f6381q.f23853a = false;
        b1();
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView == null || (view = recyclerView.getFocusedChild()) == null || ((ArrayList) this.f23598a.e).contains(view)) {
            view = null;
        }
        C0414a3 c0414a3 = this.f6376A;
        if (c0414a3.e && this.f6388x == -1 && this.f6390z == null) {
            if (view != null && (this.f6382r.e(view) >= this.f6382r.g() || this.f6382r.b(view) <= this.f6382r.k())) {
                c0414a3.c(AbstractC2057L.I(view), view);
            }
        } else {
            c0414a3.d();
            c0414a3.f11295d = this.f6385u ^ this.f6386v;
            if (!a0Var.g && (i7 = this.f6388x) != -1) {
                if (i7 >= 0 && i7 < a0Var.b()) {
                    int i17 = this.f6388x;
                    c0414a3.f11293b = i17;
                    C2088w c2088w2 = this.f6390z;
                    if (c2088w2 != null && c2088w2.f23863k >= 0) {
                        boolean z11 = c2088w2.f23865m;
                        c0414a3.f11295d = z11;
                        if (z11) {
                            c0414a3.f11294c = this.f6382r.g() - this.f6390z.f23864l;
                        } else {
                            c0414a3.f11294c = this.f6382r.k() + this.f6390z.f23864l;
                        }
                    } else if (this.f6389y == Integer.MIN_VALUE) {
                        View q6 = q(i17);
                        if (q6 != null) {
                            if (this.f6382r.c(q6) > this.f6382r.l()) {
                                c0414a3.a();
                            } else if (this.f6382r.e(q6) - this.f6382r.k() < 0) {
                                c0414a3.f11294c = this.f6382r.k();
                                c0414a3.f11295d = false;
                            } else if (this.f6382r.g() - this.f6382r.b(q6) < 0) {
                                c0414a3.f11294c = this.f6382r.g();
                                c0414a3.f11295d = true;
                            } else {
                                if (c0414a3.f11295d) {
                                    int b2 = this.f6382r.b(q6);
                                    e eVar = this.f6382r;
                                    if (Integer.MIN_VALUE == eVar.f5955a) {
                                        l2 = 0;
                                    } else {
                                        l2 = eVar.l() - eVar.f5955a;
                                    }
                                    e = l2 + b2;
                                } else {
                                    e = this.f6382r.e(q6);
                                }
                                c0414a3.f11294c = e;
                            }
                        } else {
                            if (v() > 0) {
                                if (this.f6388x < AbstractC2057L.I(u(0))) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7 == this.f6385u) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                c0414a3.f11295d = z8;
                            }
                            c0414a3.a();
                        }
                    } else {
                        boolean z12 = this.f6385u;
                        c0414a3.f11295d = z12;
                        if (z12) {
                            c0414a3.f11294c = this.f6382r.g() - this.f6389y;
                        } else {
                            c0414a3.f11294c = this.f6382r.k() + this.f6389y;
                        }
                    }
                    c0414a3.e = true;
                } else {
                    this.f6388x = -1;
                    this.f6389y = Integer.MIN_VALUE;
                }
            }
            if (v() != 0) {
                RecyclerView recyclerView2 = this.f23599b;
                if (recyclerView2 == null || (view2 = recyclerView2.getFocusedChild()) == null || ((ArrayList) this.f23598a.e).contains(view2)) {
                    view2 = null;
                }
                if (view2 != null) {
                    C2058M c2058m = (C2058M) view2.getLayoutParams();
                    if (!c2058m.f23611a.w() && c2058m.f23611a.j() >= 0 && c2058m.f23611a.j() < a0Var.b()) {
                        c0414a3.c(AbstractC2057L.I(view2), view2);
                        c0414a3.e = true;
                    }
                }
                boolean z13 = this.f6383s;
                boolean z14 = this.f6386v;
                if (z13 == z14 && (R02 = R0(c2065u, a0Var, c0414a3.f11295d, z14)) != null) {
                    c0414a3.b(AbstractC2057L.I(R02), R02);
                    if (!a0Var.g && C0()) {
                        int e6 = this.f6382r.e(R02);
                        int b6 = this.f6382r.b(R02);
                        int k5 = this.f6382r.k();
                        int g = this.f6382r.g();
                        if (b6 <= k5 && e6 < k5) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (e6 >= g && b6 > g) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5 || z6) {
                            if (c0414a3.f11295d) {
                                k5 = g;
                            }
                            c0414a3.f11294c = k5;
                        }
                    }
                    c0414a3.e = true;
                }
            }
            c0414a3.a();
            if (this.f6386v) {
                i6 = a0Var.b() - 1;
            } else {
                i6 = 0;
            }
            c0414a3.f11293b = i6;
            c0414a3.e = true;
        }
        C2087v c2087v = this.f6381q;
        if (c2087v.f23860j >= 0) {
            i8 = 1;
        } else {
            i8 = -1;
        }
        c2087v.f23857f = i8;
        int[] iArr = this.f6379D;
        iArr[0] = 0;
        iArr[1] = 0;
        D0(a0Var, iArr);
        int k6 = this.f6382r.k() + Math.max(0, iArr[0]);
        int h6 = this.f6382r.h() + Math.max(0, iArr[1]);
        if (a0Var.g && (i13 = this.f6388x) != -1 && this.f6389y != Integer.MIN_VALUE && (q5 = q(i13)) != null) {
            if (this.f6385u) {
                i14 = this.f6382r.g() - this.f6382r.b(q5);
                e4 = this.f6389y;
            } else {
                e4 = this.f6382r.e(q5) - this.f6382r.k();
                i14 = this.f6389y;
            }
            int i18 = i14 - e4;
            if (i18 > 0) {
                k6 += i18;
            } else {
                h6 -= i18;
            }
        }
        if (!c0414a3.f11295d ? !this.f6385u : this.f6385u) {
            i16 = 1;
        }
        Y0(c2065u, a0Var, c0414a3, i16);
        p(c2065u);
        C2087v c2087v2 = this.f6381q;
        if (this.f6382r.i() == 0 && this.f6382r.f() == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        c2087v2.f23862l = z9;
        this.f6381q.getClass();
        this.f6381q.f23859i = 0;
        if (c0414a3.f11295d) {
            i1(c0414a3.f11293b, c0414a3.f11294c);
            C2087v c2087v3 = this.f6381q;
            c2087v3.f23858h = k6;
            K0(c2065u, c2087v3, a0Var, false);
            C2087v c2087v4 = this.f6381q;
            i10 = c2087v4.f23854b;
            int i19 = c2087v4.f23856d;
            int i20 = c2087v4.f23855c;
            if (i20 > 0) {
                h6 += i20;
            }
            h1(c0414a3.f11293b, c0414a3.f11294c);
            C2087v c2087v5 = this.f6381q;
            c2087v5.f23858h = h6;
            c2087v5.f23856d += c2087v5.e;
            K0(c2065u, c2087v5, a0Var, false);
            C2087v c2087v6 = this.f6381q;
            i9 = c2087v6.f23854b;
            int i21 = c2087v6.f23855c;
            if (i21 > 0) {
                i1(i19, i10);
                C2087v c2087v7 = this.f6381q;
                c2087v7.f23858h = i21;
                K0(c2065u, c2087v7, a0Var, false);
                i10 = this.f6381q.f23854b;
            }
        } else {
            h1(c0414a3.f11293b, c0414a3.f11294c);
            C2087v c2087v8 = this.f6381q;
            c2087v8.f23858h = h6;
            K0(c2065u, c2087v8, a0Var, false);
            C2087v c2087v9 = this.f6381q;
            i9 = c2087v9.f23854b;
            int i22 = c2087v9.f23856d;
            int i23 = c2087v9.f23855c;
            if (i23 > 0) {
                k6 += i23;
            }
            i1(c0414a3.f11293b, c0414a3.f11294c);
            C2087v c2087v10 = this.f6381q;
            c2087v10.f23858h = k6;
            c2087v10.f23856d += c2087v10.e;
            K0(c2065u, c2087v10, a0Var, false);
            C2087v c2087v11 = this.f6381q;
            int i24 = c2087v11.f23854b;
            int i25 = c2087v11.f23855c;
            if (i25 > 0) {
                h1(i22, i9);
                C2087v c2087v12 = this.f6381q;
                c2087v12.f23858h = i25;
                K0(c2065u, c2087v12, a0Var, false);
                i9 = this.f6381q.f23854b;
            }
            i10 = i24;
        }
        if (v() > 0) {
            if (this.f6385u ^ this.f6386v) {
                int S03 = S0(i9, c2065u, a0Var, true);
                i11 = i10 + S03;
                i12 = i9 + S03;
                S02 = T0(i11, c2065u, a0Var, false);
            } else {
                int T02 = T0(i10, c2065u, a0Var, true);
                i11 = i10 + T02;
                i12 = i9 + T02;
                S02 = S0(i12, c2065u, a0Var, false);
            }
            i10 = i11 + S02;
            i9 = i12 + S02;
        }
        if (a0Var.f23647k && v() != 0 && !a0Var.g && C0()) {
            List list2 = c2065u.f23625d;
            int size = list2.size();
            int I5 = AbstractC2057L.I(u(0));
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < size; i28++) {
                e0 e0Var = (e0) list2.get(i28);
                if (!e0Var.w()) {
                    if (e0Var.j() < I5) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z15 = this.f6385u;
                    View view3 = e0Var.f23681k;
                    if (z10 != z15) {
                        i26 += this.f6382r.c(view3);
                    } else {
                        i27 += this.f6382r.c(view3);
                    }
                }
            }
            this.f6381q.f23861k = list2;
            if (i26 > 0) {
                i1(AbstractC2057L.I(V0()), i10);
                C2087v c2087v13 = this.f6381q;
                c2087v13.f23858h = i26;
                c2087v13.f23855c = 0;
                c2087v13.a(null);
                K0(c2065u, this.f6381q, a0Var, false);
            }
            if (i27 > 0) {
                h1(AbstractC2057L.I(U0()), i9);
                C2087v c2087v14 = this.f6381q;
                c2087v14.f23858h = i27;
                c2087v14.f23855c = 0;
                list = null;
                c2087v14.a(null);
                K0(c2065u, this.f6381q, a0Var, false);
            } else {
                list = null;
            }
            this.f6381q.f23861k = list;
        }
        if (!a0Var.g) {
            e eVar2 = this.f6382r;
            eVar2.f5955a = eVar2.l();
        } else {
            c0414a3.d();
        }
        this.f6383s = this.f6386v;
    }

    public final void d1(int i6, int i7) {
        this.f6388x = i6;
        this.f6389y = i7;
        C2088w c2088w = this.f6390z;
        if (c2088w != null) {
            c2088w.f23863k = -1;
        }
        o0();
    }

    @Override // r0.AbstractC2057L
    public final boolean e() {
        if (this.f6380p == 1) {
            return true;
        }
        return false;
    }

    @Override // r0.AbstractC2057L
    public void e0(a0 a0Var) {
        this.f6390z = null;
        this.f6388x = -1;
        this.f6389y = Integer.MIN_VALUE;
        this.f6376A.d();
    }

    public final void e1(int i6) {
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException(Up.j(i6, "invalid orientation:"));
        }
        c(null);
        if (i6 == this.f6380p && this.f6382r != null) {
            return;
        }
        e a6 = e.a(this, i6);
        this.f6382r = a6;
        this.f6376A.f11296f = a6;
        this.f6380p = i6;
        o0();
    }

    @Override // r0.AbstractC2057L
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof C2088w) {
            C2088w c2088w = (C2088w) parcelable;
            this.f6390z = c2088w;
            if (this.f6388x != -1) {
                c2088w.f23863k = -1;
            }
            o0();
        }
    }

    public void f1(boolean z5) {
        c(null);
        if (this.f6386v == z5) {
            return;
        }
        this.f6386v = z5;
        o0();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r0.w, android.os.Parcelable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [r0.w, android.os.Parcelable, java.lang.Object] */
    @Override // r0.AbstractC2057L
    public final Parcelable g0() {
        C2088w c2088w = this.f6390z;
        if (c2088w != null) {
            ?? obj = new Object();
            obj.f23863k = c2088w.f23863k;
            obj.f23864l = c2088w.f23864l;
            obj.f23865m = c2088w.f23865m;
            return obj;
        }
        ?? obj2 = new Object();
        if (v() > 0) {
            J0();
            boolean z5 = this.f6383s ^ this.f6385u;
            obj2.f23865m = z5;
            if (z5) {
                View U0 = U0();
                obj2.f23864l = this.f6382r.g() - this.f6382r.b(U0);
                obj2.f23863k = AbstractC2057L.I(U0);
                return obj2;
            }
            View V02 = V0();
            obj2.f23863k = AbstractC2057L.I(V02);
            obj2.f23864l = this.f6382r.e(V02) - this.f6382r.k();
            return obj2;
        }
        obj2.f23863k = -1;
        return obj2;
    }

    public final void g1(int i6, int i7, boolean z5, a0 a0Var) {
        boolean z6;
        int i8;
        int k5;
        C2087v c2087v = this.f6381q;
        boolean z7 = false;
        int i9 = 1;
        if (this.f6382r.i() == 0 && this.f6382r.f() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        c2087v.f23862l = z6;
        this.f6381q.f23857f = i6;
        int[] iArr = this.f6379D;
        iArr[0] = 0;
        iArr[1] = 0;
        D0(a0Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i6 == 1) {
            z7 = true;
        }
        C2087v c2087v2 = this.f6381q;
        if (z7) {
            i8 = max2;
        } else {
            i8 = max;
        }
        c2087v2.f23858h = i8;
        if (!z7) {
            max = max2;
        }
        c2087v2.f23859i = max;
        if (z7) {
            c2087v2.f23858h = this.f6382r.h() + i8;
            View U0 = U0();
            C2087v c2087v3 = this.f6381q;
            if (this.f6385u) {
                i9 = -1;
            }
            c2087v3.e = i9;
            int I5 = AbstractC2057L.I(U0);
            C2087v c2087v4 = this.f6381q;
            c2087v3.f23856d = I5 + c2087v4.e;
            c2087v4.f23854b = this.f6382r.b(U0);
            k5 = this.f6382r.b(U0) - this.f6382r.g();
        } else {
            View V02 = V0();
            C2087v c2087v5 = this.f6381q;
            c2087v5.f23858h = this.f6382r.k() + c2087v5.f23858h;
            C2087v c2087v6 = this.f6381q;
            if (!this.f6385u) {
                i9 = -1;
            }
            c2087v6.e = i9;
            int I6 = AbstractC2057L.I(V02);
            C2087v c2087v7 = this.f6381q;
            c2087v6.f23856d = I6 + c2087v7.e;
            c2087v7.f23854b = this.f6382r.e(V02);
            k5 = (-this.f6382r.e(V02)) + this.f6382r.k();
        }
        C2087v c2087v8 = this.f6381q;
        c2087v8.f23855c = i7;
        if (z5) {
            c2087v8.f23855c = i7 - k5;
        }
        c2087v8.g = k5;
    }

    @Override // r0.AbstractC2057L
    public final void h(int i6, int i7, a0 a0Var, C2041g c2041g) {
        int i8;
        if (this.f6380p != 0) {
            i6 = i7;
        }
        if (v() != 0 && i6 != 0) {
            J0();
            if (i6 > 0) {
                i8 = 1;
            } else {
                i8 = -1;
            }
            g1(i8, Math.abs(i6), true, a0Var);
            E0(a0Var, this.f6381q, c2041g);
        }
    }

    public final void h1(int i6, int i7) {
        int i8;
        this.f6381q.f23855c = this.f6382r.g() - i7;
        C2087v c2087v = this.f6381q;
        if (this.f6385u) {
            i8 = -1;
        } else {
            i8 = 1;
        }
        c2087v.e = i8;
        c2087v.f23856d = i6;
        c2087v.f23857f = 1;
        c2087v.f23854b = i7;
        c2087v.g = Integer.MIN_VALUE;
    }

    @Override // r0.AbstractC2057L
    public final void i(int i6, C2041g c2041g) {
        boolean z5;
        int i7;
        C2088w c2088w = this.f6390z;
        int i8 = -1;
        if (c2088w != null && (i7 = c2088w.f23863k) >= 0) {
            z5 = c2088w.f23865m;
        } else {
            b1();
            z5 = this.f6385u;
            i7 = this.f6388x;
            if (i7 == -1) {
                i7 = z5 ? i6 - 1 : 0;
            }
        }
        if (!z5) {
            i8 = 1;
        }
        for (int i9 = 0; i9 < this.f6378C && i7 >= 0 && i7 < i6; i9++) {
            c2041g.b(i7, 0);
            i7 += i8;
        }
    }

    public final void i1(int i6, int i7) {
        int i8;
        this.f6381q.f23855c = i7 - this.f6382r.k();
        C2087v c2087v = this.f6381q;
        c2087v.f23856d = i6;
        if (this.f6385u) {
            i8 = 1;
        } else {
            i8 = -1;
        }
        c2087v.e = i8;
        c2087v.f23857f = -1;
        c2087v.f23854b = i7;
        c2087v.g = Integer.MIN_VALUE;
    }

    @Override // r0.AbstractC2057L
    public final int j(a0 a0Var) {
        return F0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public int k(a0 a0Var) {
        return G0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public int l(a0 a0Var) {
        return H0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int m(a0 a0Var) {
        return F0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public int n(a0 a0Var) {
        return G0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public int o(a0 a0Var) {
        return H0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public int p0(int i6, C2065U c2065u, a0 a0Var) {
        if (this.f6380p == 1) {
            return 0;
        }
        return c1(i6, c2065u, a0Var);
    }

    @Override // r0.AbstractC2057L
    public final View q(int i6) {
        int v5 = v();
        if (v5 == 0) {
            return null;
        }
        int I5 = i6 - AbstractC2057L.I(u(0));
        if (I5 >= 0 && I5 < v5) {
            View u4 = u(I5);
            if (AbstractC2057L.I(u4) == i6) {
                return u4;
            }
        }
        return super.q(i6);
    }

    @Override // r0.AbstractC2057L
    public final void q0(int i6) {
        this.f6388x = i6;
        this.f6389y = Integer.MIN_VALUE;
        C2088w c2088w = this.f6390z;
        if (c2088w != null) {
            c2088w.f23863k = -1;
        }
        o0();
    }

    @Override // r0.AbstractC2057L
    public C2058M r() {
        return new C2058M(-2, -2);
    }

    @Override // r0.AbstractC2057L
    public int r0(int i6, C2065U c2065u, a0 a0Var) {
        if (this.f6380p == 0) {
            return 0;
        }
        return c1(i6, c2065u, a0Var);
    }

    @Override // r0.AbstractC2057L
    public final boolean y0() {
        if (this.f23608m != 1073741824 && this.f23607l != 1073741824) {
            int v5 = v();
            for (int i6 = 0; i6 < v5; i6++) {
                ViewGroup.LayoutParams layoutParams = u(i6).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [r0.u, java.lang.Object] */
    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f6380p = 1;
        this.f6384t = false;
        this.f6385u = false;
        this.f6386v = false;
        this.f6387w = true;
        this.f6388x = -1;
        this.f6389y = Integer.MIN_VALUE;
        this.f6390z = null;
        this.f6376A = new C0414a3();
        this.f6377B = new Object();
        this.f6378C = 2;
        this.f6379D = new int[2];
        C2056K J2 = AbstractC2057L.J(context, attributeSet, i6, i7);
        e1(J2.f23594a);
        boolean z5 = J2.f23596c;
        c(null);
        if (z5 != this.f6384t) {
            this.f6384t = z5;
            o0();
        }
        f1(J2.f23597d);
    }

    @Override // r0.AbstractC2057L
    public final void S(RecyclerView recyclerView) {
    }

    public void Y0(C2065U c2065u, a0 a0Var, C0414a3 c0414a3, int i6) {
    }
}
