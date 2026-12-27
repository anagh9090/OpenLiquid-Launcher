package androidx.recyclerview.widget;

import O.S;
import P.g;
import R0.f;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.google.android.gms.internal.ads.C0414a3;
import com.google.android.gms.internal.ads.Up;
import java.util.Arrays;
import java.util.WeakHashMap;
import r.C2041g;
import r0.AbstractC2057L;
import r0.AbstractC2079n;
import r0.C2058M;
import r0.C2065U;
import r0.C2078m;
import r0.C2086u;
import r0.C2087v;
import r0.a0;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E, reason: collision with root package name */
    public boolean f6368E;

    /* renamed from: F, reason: collision with root package name */
    public int f6369F;

    /* renamed from: G, reason: collision with root package name */
    public int[] f6370G;

    /* renamed from: H, reason: collision with root package name */
    public View[] f6371H;

    /* renamed from: I, reason: collision with root package name */
    public final SparseIntArray f6372I;

    /* renamed from: J, reason: collision with root package name */
    public final SparseIntArray f6373J;

    /* renamed from: K, reason: collision with root package name */
    public AbstractC2079n f6374K;

    /* renamed from: L, reason: collision with root package name */
    public final Rect f6375L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f6368E = false;
        this.f6369F = -1;
        this.f6372I = new SparseIntArray();
        this.f6373J = new SparseIntArray();
        this.f6374K = new AbstractC2079n();
        this.f6375L = new Rect();
        q1(AbstractC2057L.J(context, attributeSet, i6, i7).f23595b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final boolean C0() {
        if (this.f6390z == null && !this.f6368E) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void E0(a0 a0Var, C2087v c2087v, C2041g c2041g) {
        int i6;
        int i7 = this.f6369F;
        for (int i8 = 0; i8 < this.f6369F && (i6 = c2087v.f23856d) >= 0 && i6 < a0Var.b() && i7 > 0; i8++) {
            int i9 = c2087v.f23856d;
            c2041g.b(i9, Math.max(0, c2087v.g));
            i7 -= this.f6374K.e(i9);
            c2087v.f23856d += c2087v.e;
        }
    }

    @Override // r0.AbstractC2057L
    public int K(C2065U c2065u, a0 a0Var) {
        if (this.f6380p == 0) {
            return this.f6369F;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return m1(a0Var.b() - 1, c2065u, a0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View R0(C2065U c2065u, a0 a0Var, boolean z5, boolean z6) {
        int i6;
        int i7;
        int v5 = v();
        int i8 = 1;
        if (z6) {
            i7 = v() - 1;
            i6 = -1;
            i8 = -1;
        } else {
            i6 = v5;
            i7 = 0;
        }
        int b2 = a0Var.b();
        J0();
        int k5 = this.f6382r.k();
        int g = this.f6382r.g();
        View view = null;
        View view2 = null;
        while (i7 != i6) {
            View u4 = u(i7);
            int I5 = AbstractC2057L.I(u4);
            if (I5 >= 0 && I5 < b2 && n1(I5, c2065u, a0Var) == 0) {
                if (((C2058M) u4.getLayoutParams()).f23611a.w()) {
                    if (view2 == null) {
                        view2 = u4;
                    }
                } else {
                    if (this.f6382r.e(u4) < g && this.f6382r.b(u4) >= k5) {
                        return u4;
                    }
                    if (view == null) {
                        view = u4;
                    }
                }
            }
            i7 += i8;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        if (r13 == r10) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        if (r13 == r9) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0021, code lost:
    
        if (((java.util.ArrayList) r22.f23598a.e).contains(r3) != false) goto L10;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View T(View view, int i6, C2065U c2065u, a0 a0Var) {
        View I5;
        boolean z5;
        int v5;
        int i7;
        int i8;
        boolean z6;
        View view2;
        View view3;
        int i9;
        int i10;
        boolean z7;
        boolean z8;
        C2065U c2065u2 = c2065u;
        a0 a0Var2 = a0Var;
        RecyclerView recyclerView = this.f23599b;
        if (recyclerView != null) {
            I5 = recyclerView.I(view);
            if (I5 != null) {
            }
        }
        I5 = null;
        if (I5 != null) {
            C2078m c2078m = (C2078m) I5.getLayoutParams();
            int i11 = c2078m.e;
            int i12 = c2078m.f23784f + i11;
            if (super.T(view, i6, c2065u, a0Var) != null) {
                if (I0(i6) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != this.f6385u) {
                    i7 = v() - 1;
                    v5 = -1;
                    i8 = -1;
                } else {
                    v5 = v();
                    i7 = 0;
                    i8 = 1;
                }
                if (this.f6380p == 1 && W0()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                int m1 = m1(i7, c2065u2, a0Var2);
                View view4 = null;
                int i13 = i7;
                int i14 = -1;
                int i15 = 0;
                int i16 = -1;
                View view5 = null;
                int i17 = 0;
                while (true) {
                    view2 = view5;
                    if (i13 == v5) {
                        break;
                    }
                    int m12 = m1(i13, c2065u2, a0Var2);
                    View u4 = u(i13);
                    if (u4 == I5) {
                        break;
                    }
                    if (u4.hasFocusable() && m12 != m1) {
                        if (view4 != null) {
                            break;
                        }
                        view3 = I5;
                        i10 = i15;
                        i9 = v5;
                    } else {
                        C2078m c2078m2 = (C2078m) u4.getLayoutParams();
                        int i18 = c2078m2.e;
                        view3 = I5;
                        int i19 = c2078m2.f23784f + i18;
                        if (u4.hasFocusable() && i18 == i11 && i19 == i12) {
                            return u4;
                        }
                        if ((u4.hasFocusable() && view4 == null) || (!u4.hasFocusable() && view2 == null)) {
                            i10 = i15;
                            i9 = v5;
                        } else {
                            i9 = v5;
                            int min = Math.min(i19, i12) - Math.max(i18, i11);
                            if (u4.hasFocusable()) {
                                if (min <= i15) {
                                    if (min == i15) {
                                        if (i18 > i16) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                    }
                                    i10 = i15;
                                }
                                i10 = i15;
                            } else {
                                if (view4 == null) {
                                    i10 = i15;
                                    if (!this.f23600c.L(u4) || !this.f23601d.L(u4)) {
                                        if (min <= i17) {
                                            if (min == i17) {
                                                if (i18 > i14) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i15;
                            }
                        }
                        if (u4.hasFocusable()) {
                            int i20 = c2078m2.e;
                            i15 = Math.min(i19, i12) - Math.max(i18, i11);
                            view4 = u4;
                            i16 = i20;
                            view5 = view2;
                        } else {
                            int i21 = c2078m2.e;
                            view5 = u4;
                            i14 = i21;
                            i15 = i10;
                            i17 = Math.min(i19, i12) - Math.max(i18, i11);
                        }
                        i13 += i8;
                        c2065u2 = c2065u;
                        a0Var2 = a0Var;
                        I5 = view3;
                        v5 = i9;
                    }
                    view5 = view2;
                    i15 = i10;
                    i13 += i8;
                    c2065u2 = c2065u;
                    a0Var2 = a0Var;
                    I5 = view3;
                    v5 = i9;
                }
                if (view4 != null) {
                    return view4;
                }
                return view2;
            }
        }
        return null;
    }

    @Override // r0.AbstractC2057L
    public final void V(C2065U c2065u, a0 a0Var, g gVar) {
        super.V(c2065u, a0Var, gVar);
        gVar.i(GridView.class.getName());
    }

    @Override // r0.AbstractC2057L
    public void X(C2065U c2065u, a0 a0Var, View view, g gVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C2078m)) {
            W(view, gVar);
            return;
        }
        C2078m c2078m = (C2078m) layoutParams;
        int m1 = m1(c2078m.f23611a.j(), c2065u, a0Var);
        if (this.f6380p == 0) {
            gVar.j(f.z(c2078m.e, c2078m.f23784f, m1, 1, false, false));
        } else {
            gVar.j(f.z(m1, 1, c2078m.e, c2078m.f23784f, false, false));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        r22.f23850b = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(C2065U c2065u, a0 a0Var, C2087v c2087v, C2086u c2086u) {
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int w5;
        int i14;
        ?? r8;
        int i15;
        View b2;
        int j6 = this.f6382r.j();
        if (j6 != 1073741824) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (v() > 0) {
            i6 = this.f6370G[this.f6369F];
        } else {
            i6 = 0;
        }
        if (z5) {
            r1();
        }
        if (c2087v.e == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i16 = this.f6369F;
        if (!z6) {
            i16 = n1(c2087v.f23856d, c2065u, a0Var) + o1(c2087v.f23856d, c2065u, a0Var);
        }
        int i17 = 0;
        while (i17 < this.f6369F && (i15 = c2087v.f23856d) >= 0 && i15 < a0Var.b() && i16 > 0) {
            int i18 = c2087v.f23856d;
            int o12 = o1(i18, c2065u, a0Var);
            if (o12 <= this.f6369F) {
                i16 -= o12;
                if (i16 < 0 || (b2 = c2087v.b(c2065u)) == null) {
                    break;
                }
                this.f6371H[i17] = b2;
                i17++;
            } else {
                throw new IllegalArgumentException(Up.p(Up.r("Item at position ", i18, " requires ", o12, " spans but GridLayoutManager has only "), this.f6369F, " spans."));
            }
        }
        if (z6) {
            i8 = i17;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = i17 - 1;
            i8 = -1;
            i9 = -1;
        }
        int i19 = 0;
        while (i7 != i8) {
            View view = this.f6371H[i7];
            C2078m c2078m = (C2078m) view.getLayoutParams();
            int o13 = o1(AbstractC2057L.I(view), c2065u, a0Var);
            c2078m.f23784f = o13;
            c2078m.e = i19;
            i19 += o13;
            i7 += i9;
        }
        float f6 = 0.0f;
        int i20 = 0;
        for (int i21 = 0; i21 < i17; i21++) {
            View view2 = this.f6371H[i21];
            if (c2087v.f23861k == null) {
                if (z6) {
                    r8 = 0;
                    b(-1, view2, false);
                } else {
                    r8 = 0;
                    b(0, view2, false);
                }
            } else {
                r8 = 0;
                r8 = 0;
                if (z6) {
                    b(-1, view2, true);
                } else {
                    b(0, view2, true);
                }
            }
            RecyclerView recyclerView = this.f23599b;
            Rect rect = this.f6375L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.U(view2));
            }
            p1(j6, view2, r8);
            int c6 = this.f6382r.c(view2);
            if (c6 > i20) {
                i20 = c6;
            }
            float d6 = (this.f6382r.d(view2) * 1.0f) / ((C2078m) view2.getLayoutParams()).f23784f;
            if (d6 > f6) {
                f6 = d6;
            }
        }
        if (z5) {
            j1(Math.max(Math.round(f6 * this.f6369F), i6));
            i20 = 0;
            for (int i22 = 0; i22 < i17; i22++) {
                View view3 = this.f6371H[i22];
                p1(1073741824, view3, true);
                int c7 = this.f6382r.c(view3);
                if (c7 > i20) {
                    i20 = c7;
                }
            }
        }
        for (int i23 = 0; i23 < i17; i23++) {
            View view4 = this.f6371H[i23];
            if (this.f6382r.c(view4) != i20) {
                C2078m c2078m2 = (C2078m) view4.getLayoutParams();
                Rect rect2 = c2078m2.f23612b;
                int i24 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c2078m2).topMargin + ((ViewGroup.MarginLayoutParams) c2078m2).bottomMargin;
                int i25 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c2078m2).leftMargin + ((ViewGroup.MarginLayoutParams) c2078m2).rightMargin;
                int l12 = l1(c2078m2.e, c2078m2.f23784f);
                if (this.f6380p == 1) {
                    i14 = AbstractC2057L.w(false, l12, 1073741824, i25, ((ViewGroup.MarginLayoutParams) c2078m2).width);
                    w5 = View.MeasureSpec.makeMeasureSpec(i20 - i24, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i20 - i25, 1073741824);
                    w5 = AbstractC2057L.w(false, l12, 1073741824, i24, ((ViewGroup.MarginLayoutParams) c2078m2).height);
                    i14 = makeMeasureSpec;
                }
                if (z0(view4, i14, w5, (C2058M) view4.getLayoutParams())) {
                    view4.measure(i14, w5);
                }
            }
        }
        c2086u.f23849a = i20;
        if (this.f6380p == 1) {
            if (c2087v.f23857f == -1) {
                i13 = c2087v.f23854b;
                i12 = i13 - i20;
                i11 = 0;
                i10 = 0;
            } else {
                int i26 = c2087v.f23854b;
                i12 = i26;
                i10 = 0;
                i13 = i26 + i20;
                i11 = 0;
            }
        } else {
            if (c2087v.f23857f == -1) {
                int i27 = c2087v.f23854b;
                i11 = i27 - i20;
                i10 = i27;
            } else {
                int i28 = c2087v.f23854b;
                i10 = i28 + i20;
                i11 = i28;
            }
            i12 = 0;
            i13 = 0;
        }
        for (int i29 = 0; i29 < i17; i29++) {
            View view5 = this.f6371H[i29];
            C2078m c2078m3 = (C2078m) view5.getLayoutParams();
            if (this.f6380p == 1) {
                if (W0()) {
                    int F4 = F() + this.f6370G[this.f6369F - c2078m3.e];
                    i10 = F4;
                    i11 = F4 - this.f6382r.d(view5);
                } else {
                    i11 = F() + this.f6370G[c2078m3.e];
                    i10 = this.f6382r.d(view5) + i11;
                }
            } else {
                i12 = H() + this.f6370G[c2078m3.e];
                i13 = this.f6382r.d(view5) + i12;
            }
            AbstractC2057L.O(view5, i11, i12, i10, i13);
            if (c2078m3.f23611a.w() || c2078m3.f23611a.z()) {
                c2086u.f23851c = true;
            }
            c2086u.f23852d = view5.hasFocusable() | c2086u.f23852d;
        }
        Arrays.fill(this.f6371H, (Object) null);
    }

    @Override // r0.AbstractC2057L
    public final void Y(int i6, int i7) {
        this.f6374K.f();
        ((SparseIntArray) this.f6374K.f23787c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Y0(C2065U c2065u, a0 a0Var, C0414a3 c0414a3, int i6) {
        boolean z5;
        r1();
        if (a0Var.b() > 0 && !a0Var.g) {
            if (i6 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            int n12 = n1(c0414a3.f11293b, c2065u, a0Var);
            if (z5) {
                while (n12 > 0) {
                    int i7 = c0414a3.f11293b;
                    if (i7 <= 0) {
                        break;
                    }
                    int i8 = i7 - 1;
                    c0414a3.f11293b = i8;
                    n12 = n1(i8, c2065u, a0Var);
                }
            } else {
                int b2 = a0Var.b() - 1;
                int i9 = c0414a3.f11293b;
                while (i9 < b2) {
                    int i10 = i9 + 1;
                    int n13 = n1(i10, c2065u, a0Var);
                    if (n13 <= n12) {
                        break;
                    }
                    i9 = i10;
                    n12 = n13;
                }
                c0414a3.f11293b = i9;
            }
        }
        k1();
    }

    @Override // r0.AbstractC2057L
    public final void Z() {
        this.f6374K.f();
        ((SparseIntArray) this.f6374K.f23787c).clear();
    }

    @Override // r0.AbstractC2057L
    public final void a0(int i6, int i7) {
        this.f6374K.f();
        ((SparseIntArray) this.f6374K.f23787c).clear();
    }

    @Override // r0.AbstractC2057L
    public final void b0(int i6, int i7) {
        this.f6374K.f();
        ((SparseIntArray) this.f6374K.f23787c).clear();
    }

    @Override // r0.AbstractC2057L
    public final void c0(int i6, int i7) {
        this.f6374K.f();
        ((SparseIntArray) this.f6374K.f23787c).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final void d0(C2065U c2065u, a0 a0Var) {
        boolean z5 = a0Var.g;
        SparseIntArray sparseIntArray = this.f6373J;
        SparseIntArray sparseIntArray2 = this.f6372I;
        if (z5) {
            int v5 = v();
            for (int i6 = 0; i6 < v5; i6++) {
                C2078m c2078m = (C2078m) u(i6).getLayoutParams();
                int j6 = c2078m.f23611a.j();
                sparseIntArray2.put(j6, c2078m.f23784f);
                sparseIntArray.put(j6, c2078m.e);
            }
        }
        super.d0(c2065u, a0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final void e0(a0 a0Var) {
        super.e0(a0Var);
        this.f6368E = false;
    }

    @Override // r0.AbstractC2057L
    public final boolean f(C2058M c2058m) {
        return c2058m instanceof C2078m;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(boolean z5) {
        if (!z5) {
            super.f1(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final void j1(int i6) {
        int i7;
        int[] iArr = this.f6370G;
        int i8 = this.f6369F;
        if (iArr == null || iArr.length != i8 + 1 || iArr[iArr.length - 1] != i6) {
            iArr = new int[i8 + 1];
        }
        int i9 = 0;
        iArr[0] = 0;
        int i10 = i6 / i8;
        int i11 = i6 % i8;
        int i12 = 0;
        for (int i13 = 1; i13 <= i8; i13++) {
            i9 += i11;
            if (i9 > 0 && i8 - i9 < i11) {
                i7 = i10 + 1;
                i9 -= i8;
            } else {
                i7 = i10;
            }
            i12 += i7;
            iArr[i13] = i12;
        }
        this.f6370G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int k(a0 a0Var) {
        return G0(a0Var);
    }

    public final void k1() {
        View[] viewArr = this.f6371H;
        if (viewArr != null && viewArr.length == this.f6369F) {
            return;
        }
        this.f6371H = new View[this.f6369F];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int l(a0 a0Var) {
        return H0(a0Var);
    }

    public final int l1(int i6, int i7) {
        if (this.f6380p == 1 && W0()) {
            int[] iArr = this.f6370G;
            int i8 = this.f6369F;
            return iArr[i8 - i6] - iArr[(i8 - i6) - i7];
        }
        int[] iArr2 = this.f6370G;
        return iArr2[i7 + i6] - iArr2[i6];
    }

    public final int m1(int i6, C2065U c2065u, a0 a0Var) {
        if (!a0Var.g) {
            return this.f6374K.c(i6, this.f6369F);
        }
        int b2 = c2065u.b(i6);
        if (b2 == -1) {
            return 0;
        }
        return this.f6374K.c(b2, this.f6369F);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int n(a0 a0Var) {
        return G0(a0Var);
    }

    public final int n1(int i6, C2065U c2065u, a0 a0Var) {
        if (!a0Var.g) {
            AbstractC2079n abstractC2079n = this.f6374K;
            int i7 = this.f6369F;
            if (!abstractC2079n.f23785a) {
                return abstractC2079n.d(i6, i7);
            }
            SparseIntArray sparseIntArray = (SparseIntArray) abstractC2079n.f23786b;
            int i8 = sparseIntArray.get(i6, -1);
            if (i8 != -1) {
                return i8;
            }
            int d6 = abstractC2079n.d(i6, i7);
            sparseIntArray.put(i6, d6);
            return d6;
        }
        int i9 = this.f6373J.get(i6, -1);
        if (i9 != -1) {
            return i9;
        }
        int b2 = c2065u.b(i6);
        if (b2 == -1) {
            return 0;
        }
        AbstractC2079n abstractC2079n2 = this.f6374K;
        int i10 = this.f6369F;
        if (!abstractC2079n2.f23785a) {
            return abstractC2079n2.d(b2, i10);
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) abstractC2079n2.f23786b;
        int i11 = sparseIntArray2.get(b2, -1);
        if (i11 != -1) {
            return i11;
        }
        int d7 = abstractC2079n2.d(b2, i10);
        sparseIntArray2.put(b2, d7);
        return d7;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int o(a0 a0Var) {
        return H0(a0Var);
    }

    public final int o1(int i6, C2065U c2065u, a0 a0Var) {
        if (!a0Var.g) {
            return this.f6374K.e(i6);
        }
        int i7 = this.f6372I.get(i6, -1);
        if (i7 != -1) {
            return i7;
        }
        int b2 = c2065u.b(i6);
        if (b2 == -1) {
            return 1;
        }
        return this.f6374K.e(b2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int p0(int i6, C2065U c2065u, a0 a0Var) {
        r1();
        k1();
        return super.p0(i6, c2065u, a0Var);
    }

    public final void p1(int i6, View view, boolean z5) {
        int i7;
        int i8;
        boolean x02;
        C2078m c2078m = (C2078m) view.getLayoutParams();
        Rect rect = c2078m.f23612b;
        int i9 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c2078m).topMargin + ((ViewGroup.MarginLayoutParams) c2078m).bottomMargin;
        int i10 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c2078m).leftMargin + ((ViewGroup.MarginLayoutParams) c2078m).rightMargin;
        int l12 = l1(c2078m.e, c2078m.f23784f);
        if (this.f6380p == 1) {
            i8 = AbstractC2057L.w(false, l12, i6, i10, ((ViewGroup.MarginLayoutParams) c2078m).width);
            i7 = AbstractC2057L.w(true, this.f6382r.l(), this.f23608m, i9, ((ViewGroup.MarginLayoutParams) c2078m).height);
        } else {
            int w5 = AbstractC2057L.w(false, l12, i6, i9, ((ViewGroup.MarginLayoutParams) c2078m).height);
            int w6 = AbstractC2057L.w(true, this.f6382r.l(), this.f23607l, i10, ((ViewGroup.MarginLayoutParams) c2078m).width);
            i7 = w5;
            i8 = w6;
        }
        C2058M c2058m = (C2058M) view.getLayoutParams();
        if (z5) {
            x02 = z0(view, i8, i7, c2058m);
        } else {
            x02 = x0(view, i8, i7, c2058m);
        }
        if (x02) {
            view.measure(i8, i7);
        }
    }

    public final void q1(int i6) {
        if (i6 == this.f6369F) {
            return;
        }
        this.f6368E = true;
        if (i6 >= 1) {
            this.f6369F = i6;
            this.f6374K.f();
            o0();
            return;
        }
        throw new IllegalArgumentException(Up.j(i6, "Span count should be at least 1. Provided "));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final C2058M r() {
        if (this.f6380p == 0) {
            return new C2078m(-2, -1);
        }
        return new C2078m(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, r0.AbstractC2057L
    public final int r0(int i6, C2065U c2065u, a0 a0Var) {
        r1();
        k1();
        return super.r0(i6, c2065u, a0Var);
    }

    public final void r1() {
        int E5;
        int H5;
        if (this.f6380p == 1) {
            E5 = this.f23609n - G();
            H5 = F();
        } else {
            E5 = this.f23610o - E();
            H5 = H();
        }
        j1(E5 - H5);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [r0.M, r0.m] */
    @Override // r0.AbstractC2057L
    public final C2058M s(Context context, AttributeSet attributeSet) {
        ?? c2058m = new C2058M(context, attributeSet);
        c2058m.e = -1;
        c2058m.f23784f = 0;
        return c2058m;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r0.M, r0.m] */
    /* JADX WARN: Type inference failed for: r0v2, types: [r0.M, r0.m] */
    @Override // r0.AbstractC2057L
    public final C2058M t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ?? c2058m = new C2058M((ViewGroup.MarginLayoutParams) layoutParams);
            c2058m.e = -1;
            c2058m.f23784f = 0;
            return c2058m;
        }
        ?? c2058m2 = new C2058M(layoutParams);
        c2058m2.e = -1;
        c2058m2.f23784f = 0;
        return c2058m2;
    }

    @Override // r0.AbstractC2057L
    public final void u0(int i6, int i7, Rect rect) {
        int g;
        int g5;
        if (this.f6370G == null) {
            super.u0(i6, i7, rect);
        }
        int G4 = G() + F();
        int E5 = E() + H();
        if (this.f6380p == 1) {
            int height = rect.height() + E5;
            RecyclerView recyclerView = this.f23599b;
            WeakHashMap weakHashMap = S.f2213a;
            g5 = AbstractC2057L.g(i7, height, recyclerView.getMinimumHeight());
            int[] iArr = this.f6370G;
            g = AbstractC2057L.g(i6, iArr[iArr.length - 1] + G4, this.f23599b.getMinimumWidth());
        } else {
            int width = rect.width() + G4;
            RecyclerView recyclerView2 = this.f23599b;
            WeakHashMap weakHashMap2 = S.f2213a;
            g = AbstractC2057L.g(i6, width, recyclerView2.getMinimumWidth());
            int[] iArr2 = this.f6370G;
            g5 = AbstractC2057L.g(i7, iArr2[iArr2.length - 1] + E5, this.f23599b.getMinimumHeight());
        }
        this.f23599b.setMeasuredDimension(g, g5);
    }

    @Override // r0.AbstractC2057L
    public final int x(C2065U c2065u, a0 a0Var) {
        if (this.f6380p == 1) {
            return this.f6369F;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return m1(a0Var.b() - 1, c2065u, a0Var) + 1;
    }

    public GridLayoutManager(int i6, int i7) {
        super(1);
        this.f6368E = false;
        this.f6369F = -1;
        this.f6372I = new SparseIntArray();
        this.f6373J = new SparseIntArray();
        this.f6374K = new AbstractC2079n();
        this.f6375L = new Rect();
        q1(i6);
    }

    public GridLayoutManager(int i6) {
        super(1);
        this.f6368E = false;
        this.f6369F = -1;
        this.f6372I = new SparseIntArray();
        this.f6373J = new SparseIntArray();
        this.f6374K = new AbstractC2079n();
        this.f6375L = new Rect();
        q1(i6);
    }
}
