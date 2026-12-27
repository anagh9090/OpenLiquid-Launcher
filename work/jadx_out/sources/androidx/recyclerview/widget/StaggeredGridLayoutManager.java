package androidx.recyclerview.widget;

import O.S;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.emoji2.text.e;
import com.google.android.gms.ads.internal.util.G;
import com.luutinhit.launcher6.s3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import m2.h;
import r.C2041g;
import r0.AbstractC2057L;
import r0.C2056K;
import r0.C2058M;
import r0.C2065U;
import r0.C2085t;
import r0.C2089x;
import r0.Z;
import r0.a0;
import r0.i0;
import r0.j0;
import r0.k0;
import r0.l0;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC2057L implements Z {

    /* renamed from: A, reason: collision with root package name */
    public int f6475A;

    /* renamed from: B, reason: collision with root package name */
    public final h f6476B;

    /* renamed from: C, reason: collision with root package name */
    public int f6477C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6478D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6479E;

    /* renamed from: F, reason: collision with root package name */
    public l0 f6480F;

    /* renamed from: G, reason: collision with root package name */
    public int f6481G;

    /* renamed from: H, reason: collision with root package name */
    public final Rect f6482H;

    /* renamed from: I, reason: collision with root package name */
    public final i0 f6483I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6484J;

    /* renamed from: K, reason: collision with root package name */
    public final boolean f6485K;

    /* renamed from: L, reason: collision with root package name */
    public int[] f6486L;

    /* renamed from: M, reason: collision with root package name */
    public final G f6487M;

    /* renamed from: p, reason: collision with root package name */
    public int f6488p;

    /* renamed from: q, reason: collision with root package name */
    public s3[] f6489q;

    /* renamed from: r, reason: collision with root package name */
    public final e f6490r;

    /* renamed from: s, reason: collision with root package name */
    public final e f6491s;

    /* renamed from: t, reason: collision with root package name */
    public final int f6492t;

    /* renamed from: u, reason: collision with root package name */
    public int f6493u;

    /* renamed from: v, reason: collision with root package name */
    public final C2085t f6494v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6495w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6496x;

    /* renamed from: y, reason: collision with root package name */
    public BitSet f6497y;

    /* renamed from: z, reason: collision with root package name */
    public int f6498z;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        this.f6488p = -1;
        this.f6495w = false;
        this.f6496x = false;
        this.f6498z = -1;
        this.f6475A = Integer.MIN_VALUE;
        this.f6476B = new h(27, false);
        this.f6477C = 2;
        this.f6482H = new Rect();
        this.f6483I = new i0(this);
        this.f6484J = false;
        this.f6485K = true;
        this.f6487M = new G(13, this);
        C2056K J2 = AbstractC2057L.J(context, attributeSet, i6, i7);
        int i8 = J2.f23594a;
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i8 != this.f6492t) {
            this.f6492t = i8;
            e eVar = this.f6490r;
            this.f6490r = this.f6491s;
            this.f6491s = eVar;
            o0();
        }
        d1(J2.f23595b);
        boolean z5 = J2.f23596c;
        c(null);
        l0 l0Var = this.f6480F;
        if (l0Var != null && l0Var.f23781r != z5) {
            l0Var.f23781r = z5;
        }
        this.f6495w = z5;
        o0();
        this.f6494v = new C2085t();
        this.f6490r = e.a(this, this.f6492t);
        this.f6491s = e.a(this, 1 - this.f6492t);
    }

    public static int h1(int i6, int i7, int i8) {
        int mode;
        if ((i7 == 0 && i8 == 0) || ((mode = View.MeasureSpec.getMode(i6)) != Integer.MIN_VALUE && mode != 1073741824)) {
            return i6;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i6) - i7) - i8), mode);
    }

    @Override // r0.AbstractC2057L
    public final void A0(RecyclerView recyclerView, int i6) {
        C2089x c2089x = new C2089x(recyclerView.getContext());
        c2089x.f23866a = i6;
        B0(c2089x);
    }

    @Override // r0.AbstractC2057L
    public final boolean C0() {
        if (this.f6480F == null) {
            return true;
        }
        return false;
    }

    public final boolean D0() {
        int M02;
        int N02;
        int i6;
        if (v() != 0 && this.f6477C != 0 && this.g) {
            if (this.f6496x) {
                M02 = N0();
                N02 = M0();
            } else {
                M02 = M0();
                N02 = N0();
            }
            h hVar = this.f6476B;
            if (M02 == 0 && R0() != null) {
                hVar.p();
                this.f23602f = true;
                o0();
                return true;
            }
            if (this.f6484J) {
                if (this.f6496x) {
                    i6 = -1;
                } else {
                    i6 = 1;
                }
                int i7 = N02 + 1;
                k0 R5 = hVar.R(M02, i7, i6);
                if (R5 == null) {
                    this.f6484J = false;
                    hVar.P(i7);
                    return false;
                }
                k0 R6 = hVar.R(M02, R5.f23770k, i6 * (-1));
                if (R6 == null) {
                    hVar.P(R5.f23770k);
                } else {
                    hVar.P(R6.f23770k + 1);
                }
                this.f23602f = true;
                o0();
                return true;
            }
        }
        return false;
    }

    public final int E0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        e eVar = this.f6490r;
        boolean z5 = !this.f6485K;
        return com.bumptech.glide.e.i(a0Var, eVar, J0(z5), I0(z5), this, this.f6485K);
    }

    public final int F0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        e eVar = this.f6490r;
        boolean z5 = !this.f6485K;
        return com.bumptech.glide.e.j(a0Var, eVar, J0(z5), I0(z5), this, this.f6485K, this.f6496x);
    }

    public final int G0(a0 a0Var) {
        if (v() == 0) {
            return 0;
        }
        e eVar = this.f6490r;
        boolean z5 = !this.f6485K;
        return com.bumptech.glide.e.k(a0Var, eVar, J0(z5), I0(z5), this, this.f6485K);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v55, types: [r0.k0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [r0.k0, java.lang.Object] */
    public final int H0(C2065U c2065u, C2085t c2085t, a0 a0Var) {
        int i6;
        int k5;
        boolean z5;
        int O02;
        int i7;
        boolean z6;
        s3 s3Var;
        boolean z7;
        int i8;
        int l2;
        int i9;
        int c6;
        int i10;
        int k6;
        int c7;
        boolean z8;
        int i11;
        int i12;
        int i13;
        C2065U c2065u2 = c2065u;
        char c8 = 0;
        int i14 = 1;
        this.f6497y.set(0, this.f6488p, true);
        C2085t c2085t2 = this.f6494v;
        if (c2085t2.f23848i) {
            if (c2085t.e == 1) {
                i6 = Integer.MAX_VALUE;
            } else {
                i6 = Integer.MIN_VALUE;
            }
        } else if (c2085t.e == 1) {
            i6 = c2085t.g + c2085t.f23843b;
        } else {
            i6 = c2085t.f23846f - c2085t.f23843b;
        }
        e1(c2085t.e, i6);
        if (this.f6496x) {
            k5 = this.f6490r.g();
        } else {
            k5 = this.f6490r.k();
        }
        boolean z9 = false;
        while (true) {
            int i15 = c2085t.f23844c;
            if (i15 >= 0 && i15 < a0Var.b()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5 || (!c2085t2.f23848i && this.f6497y.isEmpty())) {
                break;
            }
            View view = c2065u2.k(c2085t.f23844c, Long.MAX_VALUE).f23681k;
            c2085t.f23844c += c2085t.f23845d;
            j0 j0Var = (j0) view.getLayoutParams();
            int j6 = j0Var.f23611a.j();
            h hVar = this.f6476B;
            int[] iArr = (int[]) hVar.f22687l;
            if (iArr != null && j6 < iArr.length) {
                i7 = iArr[j6];
            } else {
                i7 = -1;
            }
            if (i7 == -1) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                if (j0Var.f23763f) {
                    s3Var = this.f6489q[c8];
                } else {
                    if (V0(c2085t.e)) {
                        i12 = this.f6488p - i14;
                        i11 = -1;
                        i13 = -1;
                    } else {
                        i11 = this.f6488p;
                        i12 = 0;
                        i13 = 1;
                    }
                    s3 s3Var2 = null;
                    if (c2085t.e == i14) {
                        int k7 = this.f6490r.k();
                        int i16 = Integer.MAX_VALUE;
                        while (i12 != i11) {
                            s3 s3Var3 = this.f6489q[i12];
                            int i17 = i12;
                            int i18 = s3Var3.i(k7);
                            if (i18 < i16) {
                                s3Var2 = s3Var3;
                                i16 = i18;
                            }
                            i12 = i17 + i13;
                        }
                    } else {
                        int g = this.f6490r.g();
                        int i19 = Integer.MIN_VALUE;
                        while (i12 != i11) {
                            s3 s3Var4 = this.f6489q[i12];
                            int i20 = i12;
                            int l5 = s3Var4.l(g);
                            if (l5 > i19) {
                                i19 = l5;
                                s3Var2 = s3Var4;
                            }
                            i12 = i20 + i13;
                        }
                    }
                    s3Var = s3Var2;
                }
                hVar.O(j6);
                ((int[]) hVar.f22687l)[j6] = s3Var.f19119o;
            } else {
                s3Var = this.f6489q[i7];
            }
            j0Var.e = s3Var;
            if (c2085t.e == 1) {
                b(-1, view, false);
            } else {
                b(0, view, false);
            }
            if (j0Var.f23763f) {
                if (this.f6492t == 1) {
                    z7 = z6;
                    T0(view, this.f6481G, AbstractC2057L.w(true, this.f23610o, this.f23608m, E() + H(), ((ViewGroup.MarginLayoutParams) j0Var).height));
                } else {
                    z7 = z6;
                    T0(view, AbstractC2057L.w(true, this.f23609n, this.f23607l, G() + F(), ((ViewGroup.MarginLayoutParams) j0Var).width), this.f6481G);
                }
                i8 = 1;
            } else {
                z7 = z6;
                if (this.f6492t == 1) {
                    i8 = 1;
                    T0(view, AbstractC2057L.w(false, this.f6493u, this.f23607l, 0, ((ViewGroup.MarginLayoutParams) j0Var).width), AbstractC2057L.w(true, this.f23610o, this.f23608m, E() + H(), ((ViewGroup.MarginLayoutParams) j0Var).height));
                } else {
                    i8 = 1;
                    T0(view, AbstractC2057L.w(true, this.f23609n, this.f23607l, G() + F(), ((ViewGroup.MarginLayoutParams) j0Var).width), AbstractC2057L.w(false, this.f6493u, this.f23608m, 0, ((ViewGroup.MarginLayoutParams) j0Var).height));
                }
            }
            if (c2085t.e == i8) {
                if (j0Var.f23763f) {
                    c6 = O0(k5);
                } else {
                    c6 = s3Var.i(k5);
                }
                i9 = this.f6490r.c(view) + c6;
                if (z7 && j0Var.f23763f) {
                    ?? obj = new Object();
                    obj.f23772m = new int[this.f6488p];
                    for (int i21 = 0; i21 < this.f6488p; i21++) {
                        obj.f23772m[i21] = c6 - this.f6489q[i21].i(c6);
                    }
                    obj.f23771l = -1;
                    obj.f23770k = j6;
                    hVar.k(obj);
                }
            } else {
                if (j0Var.f23763f) {
                    l2 = P0(k5);
                } else {
                    l2 = s3Var.l(k5);
                }
                i9 = l2;
                c6 = i9 - this.f6490r.c(view);
                if (z7 && j0Var.f23763f) {
                    ?? obj2 = new Object();
                    obj2.f23772m = new int[this.f6488p];
                    for (int i22 = 0; i22 < this.f6488p; i22++) {
                        obj2.f23772m[i22] = this.f6489q[i22].l(i9) - i9;
                    }
                    obj2.f23771l = 1;
                    obj2.f23770k = j6;
                    hVar.k(obj2);
                }
            }
            if (j0Var.f23763f && c2085t.f23845d == -1) {
                if (z7) {
                    i10 = 1;
                    this.f6484J = true;
                } else {
                    if (c2085t.e == 1) {
                        int i23 = this.f6489q[0].i(Integer.MIN_VALUE);
                        int i24 = 1;
                        while (true) {
                            if (i24 < this.f6488p) {
                                if (this.f6489q[i24].i(Integer.MIN_VALUE) != i23) {
                                    z8 = false;
                                    break;
                                }
                                i24++;
                            } else {
                                z8 = true;
                                break;
                            }
                        }
                    } else {
                        int l6 = this.f6489q[0].l(Integer.MIN_VALUE);
                        int i25 = 1;
                        while (true) {
                            if (i25 < this.f6488p) {
                                if (this.f6489q[i25].l(Integer.MIN_VALUE) != l6) {
                                    z8 = false;
                                    break;
                                }
                                i25++;
                            } else {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    i10 = 1;
                    if (!z8) {
                        k0 S5 = hVar.S(j6);
                        if (S5 != null) {
                            S5.f23773n = true;
                        }
                        this.f6484J = true;
                    }
                }
            } else {
                i10 = 1;
            }
            if (c2085t.e == i10) {
                if (j0Var.f23763f) {
                    for (int i26 = this.f6488p - i10; i26 >= 0; i26--) {
                        this.f6489q[i26].a(view);
                    }
                } else {
                    j0Var.e.a(view);
                }
            } else if (j0Var.f23763f) {
                for (int i27 = this.f6488p - 1; i27 >= 0; i27--) {
                    this.f6489q[i27].o(view);
                }
            } else {
                j0Var.e.o(view);
            }
            if (S0() && this.f6492t == 1) {
                if (j0Var.f23763f) {
                    c7 = this.f6491s.g();
                } else {
                    c7 = this.f6491s.g() - (((this.f6488p - 1) - s3Var.f19119o) * this.f6493u);
                }
                k6 = c7 - this.f6491s.c(view);
            } else {
                if (j0Var.f23763f) {
                    k6 = this.f6491s.k();
                } else {
                    k6 = this.f6491s.k() + (s3Var.f19119o * this.f6493u);
                }
                c7 = this.f6491s.c(view) + k6;
            }
            if (this.f6492t == 1) {
                AbstractC2057L.O(view, k6, c6, c7, i9);
            } else {
                AbstractC2057L.O(view, c6, k6, i9, c7);
            }
            if (j0Var.f23763f) {
                e1(c2085t2.e, i6);
            } else {
                g1(s3Var, c2085t2.e, i6);
            }
            c2065u2 = c2065u;
            X0(c2065u2, c2085t2);
            if (c2085t2.f23847h && view.hasFocusable()) {
                if (j0Var.f23763f) {
                    this.f6497y.clear();
                } else {
                    this.f6497y.set(s3Var.f19119o, false);
                }
            }
            c8 = 0;
            i14 = 1;
            z9 = true;
        }
        if (!z9) {
            X0(c2065u2, c2085t2);
        }
        if (c2085t2.e == -1) {
            O02 = this.f6490r.k() - P0(this.f6490r.k());
        } else {
            O02 = O0(this.f6490r.g()) - this.f6490r.g();
        }
        if (O02 > 0) {
            return Math.min(c2085t.f23843b, O02);
        }
        return 0;
    }

    public final View I0(boolean z5) {
        int k5 = this.f6490r.k();
        int g = this.f6490r.g();
        View view = null;
        for (int v5 = v() - 1; v5 >= 0; v5--) {
            View u4 = u(v5);
            int e = this.f6490r.e(u4);
            int b2 = this.f6490r.b(u4);
            if (b2 > k5 && e < g) {
                if (b2 > g && z5) {
                    if (view == null) {
                        view = u4;
                    }
                } else {
                    return u4;
                }
            }
        }
        return view;
    }

    public final View J0(boolean z5) {
        int k5 = this.f6490r.k();
        int g = this.f6490r.g();
        int v5 = v();
        View view = null;
        for (int i6 = 0; i6 < v5; i6++) {
            View u4 = u(i6);
            int e = this.f6490r.e(u4);
            if (this.f6490r.b(u4) > k5 && e < g) {
                if (e < k5 && z5) {
                    if (view == null) {
                        view = u4;
                    }
                } else {
                    return u4;
                }
            }
        }
        return view;
    }

    public final void K0(C2065U c2065u, a0 a0Var, boolean z5) {
        int g;
        int O02 = O0(Integer.MIN_VALUE);
        if (O02 != Integer.MIN_VALUE && (g = this.f6490r.g() - O02) > 0) {
            int i6 = g - (-b1(-g, c2065u, a0Var));
            if (z5 && i6 > 0) {
                this.f6490r.o(i6);
            }
        }
    }

    public final void L0(C2065U c2065u, a0 a0Var, boolean z5) {
        int k5;
        int P02 = P0(Integer.MAX_VALUE);
        if (P02 != Integer.MAX_VALUE && (k5 = P02 - this.f6490r.k()) > 0) {
            int b12 = k5 - b1(k5, c2065u, a0Var);
            if (z5 && b12 > 0) {
                this.f6490r.o(-b12);
            }
        }
    }

    @Override // r0.AbstractC2057L
    public final boolean M() {
        if (this.f6477C != 0) {
            return true;
        }
        return false;
    }

    public final int M0() {
        if (v() == 0) {
            return 0;
        }
        return AbstractC2057L.I(u(0));
    }

    public final int N0() {
        int v5 = v();
        if (v5 == 0) {
            return 0;
        }
        return AbstractC2057L.I(u(v5 - 1));
    }

    public final int O0(int i6) {
        int i7 = this.f6489q[0].i(i6);
        for (int i8 = 1; i8 < this.f6488p; i8++) {
            int i9 = this.f6489q[i8].i(i6);
            if (i9 > i7) {
                i7 = i9;
            }
        }
        return i7;
    }

    @Override // r0.AbstractC2057L
    public final void P(int i6) {
        super.P(i6);
        for (int i7 = 0; i7 < this.f6488p; i7++) {
            s3 s3Var = this.f6489q[i7];
            int i8 = s3Var.f19116l;
            if (i8 != Integer.MIN_VALUE) {
                s3Var.f19116l = i8 + i6;
            }
            int i9 = s3Var.f19117m;
            if (i9 != Integer.MIN_VALUE) {
                s3Var.f19117m = i9 + i6;
            }
        }
    }

    public final int P0(int i6) {
        int l2 = this.f6489q[0].l(i6);
        for (int i7 = 1; i7 < this.f6488p; i7++) {
            int l5 = this.f6489q[i7].l(i6);
            if (l5 < l2) {
                l2 = l5;
            }
        }
        return l2;
    }

    @Override // r0.AbstractC2057L
    public final void Q(int i6) {
        super.Q(i6);
        for (int i7 = 0; i7 < this.f6488p; i7++) {
            s3 s3Var = this.f6489q[i7];
            int i8 = s3Var.f19116l;
            if (i8 != Integer.MIN_VALUE) {
                s3Var.f19116l = i8 + i6;
            }
            int i9 = s3Var.f19117m;
            if (i9 != Integer.MIN_VALUE) {
                s3Var.f19117m = i9 + i6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(int i6, int i7, int i8) {
        int M02;
        int i9;
        int i10;
        int N02;
        if (this.f6496x) {
            M02 = N0();
        } else {
            M02 = M0();
        }
        if (i8 == 8) {
            if (i6 < i7) {
                i9 = i7 + 1;
            } else {
                i9 = i6 + 1;
                i10 = i7;
                h hVar = this.f6476B;
                hVar.V(i10);
                if (i8 == 1) {
                    if (i8 != 2) {
                        if (i8 == 8) {
                            hVar.X(i6, 1);
                            hVar.W(i7, 1);
                        }
                    } else {
                        hVar.X(i6, i7);
                    }
                } else {
                    hVar.W(i6, i7);
                }
                if (i9 <= M02) {
                    if (this.f6496x) {
                        N02 = M0();
                    } else {
                        N02 = N0();
                    }
                    if (i10 <= N02) {
                        o0();
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            i9 = i6 + i7;
        }
        i10 = i6;
        h hVar2 = this.f6476B;
        hVar2.V(i10);
        if (i8 == 1) {
        }
        if (i9 <= M02) {
        }
    }

    @Override // r0.AbstractC2057L
    public final void R() {
        this.f6476B.p();
        for (int i6 = 0; i6 < this.f6488p; i6++) {
            this.f6489q[i6].d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c5, code lost:
    
        if (r10 == r11) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d9, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d7, code lost:
    
        if (r10 == r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View R0() {
        char c6;
        int i6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int v5 = v();
        int i7 = v5 - 1;
        BitSet bitSet = new BitSet(this.f6488p);
        bitSet.set(0, this.f6488p, true);
        int i8 = -1;
        if (this.f6492t == 1 && S0()) {
            c6 = 1;
        } else {
            c6 = 65535;
        }
        if (this.f6496x) {
            v5 = -1;
        } else {
            i7 = 0;
        }
        if (i7 < v5) {
            i8 = 1;
        }
        while (i7 != v5) {
            View u4 = u(i7);
            j0 j0Var = (j0) u4.getLayoutParams();
            if (bitSet.get(j0Var.e.f19119o)) {
                s3 s3Var = j0Var.e;
                if (this.f6496x) {
                    int i9 = s3Var.f19117m;
                    if (i9 == Integer.MIN_VALUE) {
                        s3Var.b();
                        i9 = s3Var.f19117m;
                    }
                    if (i9 < this.f6490r.g()) {
                        ArrayList arrayList = (ArrayList) s3Var.f19120p;
                        z8 = ((j0) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).f23763f;
                        z9 = !z8;
                    }
                    z9 = false;
                } else {
                    int i10 = s3Var.f19116l;
                    if (i10 == Integer.MIN_VALUE) {
                        s3Var.c();
                        i10 = s3Var.f19116l;
                    }
                    if (i10 > this.f6490r.k()) {
                        z8 = ((j0) ((View) ((ArrayList) s3Var.f19120p).get(0)).getLayoutParams()).f23763f;
                        z9 = !z8;
                    }
                    z9 = false;
                }
                if (!z9) {
                    bitSet.clear(j0Var.e.f19119o);
                } else {
                    return u4;
                }
            }
            if (!j0Var.f23763f && (i6 = i7 + i8) != v5) {
                View u5 = u(i6);
                if (this.f6496x) {
                    int b2 = this.f6490r.b(u4);
                    int b6 = this.f6490r.b(u5);
                    if (b2 < b6) {
                        return u4;
                    }
                } else {
                    int e = this.f6490r.e(u4);
                    int e4 = this.f6490r.e(u5);
                    if (e > e4) {
                        return u4;
                    }
                }
                if (z5) {
                    if (j0Var.e.f19119o - ((j0) u5.getLayoutParams()).e.f19119o < 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (c6 < 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6 != z7) {
                        return u4;
                    }
                } else {
                    continue;
                }
            }
            i7 += i8;
        }
        return null;
    }

    @Override // r0.AbstractC2057L
    public final void S(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f23599b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f6487M);
        }
        for (int i6 = 0; i6 < this.f6488p; i6++) {
            this.f6489q[i6].d();
        }
        recyclerView.requestLayout();
    }

    public final boolean S0() {
        if (D() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0052, code lost:
    
        if (r9.f6492t == 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0058, code lost:
    
        if (r9.f6492t == 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0064, code lost:
    
        if (S0() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0070, code lost:
    
        if (S0() == false) goto L37;
     */
    @Override // r0.AbstractC2057L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View T(View view, int i6, C2065U c2065u, a0 a0Var) {
        View view2;
        int i7;
        int M02;
        boolean z5;
        boolean z6;
        int f6;
        int f7;
        int f8;
        View k5;
        if (v() != 0) {
            RecyclerView recyclerView = this.f23599b;
            if (recyclerView == null || (view2 = recyclerView.I(view)) == null || ((ArrayList) this.f23598a.e).contains(view2)) {
                view2 = null;
            }
            if (view2 != null) {
                a1();
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 17) {
                            if (i6 != 33) {
                                if (i6 == 66) {
                                }
                            }
                            i7 = Integer.MIN_VALUE;
                        }
                    } else {
                        if (this.f6492t != 1) {
                        }
                        i7 = 1;
                    }
                } else {
                    if (this.f6492t != 1) {
                    }
                    i7 = -1;
                }
                if (i7 != Integer.MIN_VALUE) {
                    j0 j0Var = (j0) view2.getLayoutParams();
                    boolean z7 = j0Var.f23763f;
                    s3 s3Var = j0Var.e;
                    if (i7 == 1) {
                        M02 = N0();
                    } else {
                        M02 = M0();
                    }
                    f1(M02, a0Var);
                    c1(i7);
                    C2085t c2085t = this.f6494v;
                    c2085t.f23844c = c2085t.f23845d + M02;
                    c2085t.f23843b = (int) (this.f6490r.l() * 0.33333334f);
                    c2085t.f23847h = true;
                    c2085t.f23842a = false;
                    H0(c2065u, c2085t, a0Var);
                    this.f6478D = this.f6496x;
                    if (!z7 && (k5 = s3Var.k(M02, i7)) != null && k5 != view2) {
                        return k5;
                    }
                    if (V0(i7)) {
                        for (int i8 = this.f6488p - 1; i8 >= 0; i8--) {
                            View k6 = this.f6489q[i8].k(M02, i7);
                            if (k6 != null && k6 != view2) {
                                return k6;
                            }
                        }
                    } else {
                        for (int i9 = 0; i9 < this.f6488p; i9++) {
                            View k7 = this.f6489q[i9].k(M02, i7);
                            if (k7 != null && k7 != view2) {
                                return k7;
                            }
                        }
                    }
                    boolean z8 = !this.f6495w;
                    if (i7 == -1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z8 == z5) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z7) {
                        if (z6) {
                            f8 = s3Var.e();
                        } else {
                            f8 = s3Var.f();
                        }
                        View q5 = q(f8);
                        if (q5 != null && q5 != view2) {
                            return q5;
                        }
                    }
                    if (V0(i7)) {
                        for (int i10 = this.f6488p - 1; i10 >= 0; i10--) {
                            if (i10 != s3Var.f19119o) {
                                if (z6) {
                                    f7 = this.f6489q[i10].e();
                                } else {
                                    f7 = this.f6489q[i10].f();
                                }
                                View q6 = q(f7);
                                if (q6 != null && q6 != view2) {
                                    return q6;
                                }
                            }
                        }
                    } else {
                        for (int i11 = 0; i11 < this.f6488p; i11++) {
                            if (z6) {
                                f6 = this.f6489q[i11].e();
                            } else {
                                f6 = this.f6489q[i11].f();
                            }
                            View q7 = q(f6);
                            if (q7 != null && q7 != view2) {
                                return q7;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void T0(View view, int i6, int i7) {
        RecyclerView recyclerView = this.f23599b;
        Rect rect = this.f6482H;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.U(view));
        }
        j0 j0Var = (j0) view.getLayoutParams();
        int h1 = h1(i6, ((ViewGroup.MarginLayoutParams) j0Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) j0Var).rightMargin + rect.right);
        int h12 = h1(i7, ((ViewGroup.MarginLayoutParams) j0Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) j0Var).bottomMargin + rect.bottom);
        if (x0(view, h1, h12, j0Var)) {
            view.measure(h1, h12);
        }
    }

    @Override // r0.AbstractC2057L
    public final void U(AccessibilityEvent accessibilityEvent) {
        super.U(accessibilityEvent);
        if (v() > 0) {
            View J02 = J0(false);
            View I02 = I0(false);
            if (J02 != null && I02 != null) {
                int I5 = AbstractC2057L.I(J02);
                int I6 = AbstractC2057L.I(I02);
                if (I5 < I6) {
                    accessibilityEvent.setFromIndex(I5);
                    accessibilityEvent.setToIndex(I6);
                } else {
                    accessibilityEvent.setFromIndex(I6);
                    accessibilityEvent.setToIndex(I5);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a6, code lost:
    
        if (r11 != r16.f6496x) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0432, code lost:
    
        if (D0() != false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0198, code lost:
    
        if (r16.f6496x != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a8, code lost:
    
        r11 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U0(C2065U c2065u, a0 a0Var, boolean z5) {
        boolean z6;
        l0 l0Var;
        int l2;
        int i6;
        int i7;
        boolean z7;
        boolean z8;
        int k5;
        int M02;
        int k6;
        int k7;
        l0 l0Var2 = this.f6480F;
        i0 i0Var = this.f6483I;
        if ((l0Var2 != null || this.f6498z != -1) && a0Var.b() == 0) {
            j0(c2065u);
            i0Var.a();
            return;
        }
        boolean z9 = true;
        if (i0Var.e && this.f6498z == -1 && this.f6480F == null) {
            z6 = false;
        } else {
            z6 = true;
        }
        h hVar = this.f6476B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = i0Var.g;
        if (z6) {
            i0Var.a();
            l0 l0Var3 = this.f6480F;
            if (l0Var3 != null) {
                int i8 = l0Var3.f23776m;
                if (i8 > 0) {
                    if (i8 == this.f6488p) {
                        for (int i9 = 0; i9 < this.f6488p; i9++) {
                            this.f6489q[i9].d();
                            l0 l0Var4 = this.f6480F;
                            int i10 = l0Var4.f23777n[i9];
                            if (i10 != Integer.MIN_VALUE) {
                                if (l0Var4.f23782s) {
                                    k7 = this.f6490r.g();
                                } else {
                                    k7 = this.f6490r.k();
                                }
                                i10 += k7;
                            }
                            s3 s3Var = this.f6489q[i9];
                            s3Var.f19116l = i10;
                            s3Var.f19117m = i10;
                        }
                    } else {
                        l0Var3.f23777n = null;
                        l0Var3.f23776m = 0;
                        l0Var3.f23778o = 0;
                        l0Var3.f23779p = null;
                        l0Var3.f23780q = null;
                        l0Var3.f23774k = l0Var3.f23775l;
                    }
                }
                l0 l0Var5 = this.f6480F;
                this.f6479E = l0Var5.f23783t;
                boolean z10 = l0Var5.f23781r;
                c(null);
                l0 l0Var6 = this.f6480F;
                if (l0Var6 != null && l0Var6.f23781r != z10) {
                    l0Var6.f23781r = z10;
                }
                this.f6495w = z10;
                o0();
                a1();
                l0 l0Var7 = this.f6480F;
                int i11 = l0Var7.f23774k;
                if (i11 != -1) {
                    this.f6498z = i11;
                    i0Var.f23756c = l0Var7.f23782s;
                } else {
                    i0Var.f23756c = this.f6496x;
                }
                if (l0Var7.f23778o > 1) {
                    hVar.f22687l = l0Var7.f23779p;
                    hVar.f22688m = l0Var7.f23780q;
                }
            } else {
                a1();
                i0Var.f23756c = this.f6496x;
            }
            if (!a0Var.g && (i7 = this.f6498z) != -1) {
                if (i7 >= 0 && i7 < a0Var.b()) {
                    l0 l0Var8 = this.f6480F;
                    if (l0Var8 != null && l0Var8.f23774k != -1 && l0Var8.f23776m >= 1) {
                        i0Var.f23755b = Integer.MIN_VALUE;
                        i0Var.f23754a = this.f6498z;
                    } else {
                        View q5 = q(this.f6498z);
                        if (q5 != null) {
                            if (this.f6496x) {
                                M02 = N0();
                            } else {
                                M02 = M0();
                            }
                            i0Var.f23754a = M02;
                            if (this.f6475A != Integer.MIN_VALUE) {
                                if (i0Var.f23756c) {
                                    i0Var.f23755b = (this.f6490r.g() - this.f6475A) - this.f6490r.b(q5);
                                } else {
                                    i0Var.f23755b = (this.f6490r.k() + this.f6475A) - this.f6490r.e(q5);
                                }
                            } else if (this.f6490r.c(q5) > this.f6490r.l()) {
                                if (i0Var.f23756c) {
                                    k6 = this.f6490r.g();
                                } else {
                                    k6 = this.f6490r.k();
                                }
                                i0Var.f23755b = k6;
                            } else {
                                int e = this.f6490r.e(q5) - this.f6490r.k();
                                if (e < 0) {
                                    i0Var.f23755b = -e;
                                } else {
                                    int g = this.f6490r.g() - this.f6490r.b(q5);
                                    if (g < 0) {
                                        i0Var.f23755b = g;
                                    } else {
                                        i0Var.f23755b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i12 = this.f6498z;
                            i0Var.f23754a = i12;
                            int i13 = this.f6475A;
                            if (i13 == Integer.MIN_VALUE) {
                                if (v() != 0) {
                                    if (i12 < M0()) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                i0Var.f23756c = z8;
                                if (z8) {
                                    k5 = staggeredGridLayoutManager.f6490r.g();
                                } else {
                                    k5 = staggeredGridLayoutManager.f6490r.k();
                                }
                                i0Var.f23755b = k5;
                            } else if (i0Var.f23756c) {
                                i0Var.f23755b = staggeredGridLayoutManager.f6490r.g() - i13;
                            } else {
                                i0Var.f23755b = staggeredGridLayoutManager.f6490r.k() + i13;
                            }
                            i0Var.f23757d = true;
                        }
                    }
                    i0Var.e = true;
                } else {
                    this.f6498z = -1;
                    this.f6475A = Integer.MIN_VALUE;
                }
            }
            if (this.f6478D) {
                int b2 = a0Var.b();
                for (int v5 = v() - 1; v5 >= 0; v5--) {
                    i6 = AbstractC2057L.I(u(v5));
                    if (i6 >= 0 && i6 < b2) {
                        break;
                    }
                }
                i6 = 0;
                i0Var.f23754a = i6;
                i0Var.f23755b = Integer.MIN_VALUE;
                i0Var.e = true;
            } else {
                int b6 = a0Var.b();
                int v6 = v();
                for (int i14 = 0; i14 < v6; i14++) {
                    int I5 = AbstractC2057L.I(u(i14));
                    if (I5 >= 0 && I5 < b6) {
                        i6 = I5;
                        break;
                    }
                }
                i6 = 0;
                i0Var.f23754a = i6;
                i0Var.f23755b = Integer.MIN_VALUE;
                i0Var.e = true;
            }
        }
        if (this.f6480F == null && this.f6498z == -1 && (i0Var.f23756c != this.f6478D || S0() != this.f6479E)) {
            hVar.p();
            i0Var.f23757d = true;
        }
        if (v() > 0 && ((l0Var = this.f6480F) == null || l0Var.f23776m < 1)) {
            if (i0Var.f23757d) {
                for (int i15 = 0; i15 < this.f6488p; i15++) {
                    this.f6489q[i15].d();
                    int i16 = i0Var.f23755b;
                    if (i16 != Integer.MIN_VALUE) {
                        s3 s3Var2 = this.f6489q[i15];
                        s3Var2.f19116l = i16;
                        s3Var2.f19117m = i16;
                    }
                }
            } else if (!z6 && i0Var.f23758f != null) {
                for (int i17 = 0; i17 < this.f6488p; i17++) {
                    s3 s3Var3 = this.f6489q[i17];
                    s3Var3.d();
                    int i18 = i0Var.f23758f[i17];
                    s3Var3.f19116l = i18;
                    s3Var3.f19117m = i18;
                }
            } else {
                for (int i19 = 0; i19 < this.f6488p; i19++) {
                    s3 s3Var4 = this.f6489q[i19];
                    boolean z11 = this.f6496x;
                    int i20 = i0Var.f23755b;
                    if (z11) {
                        l2 = s3Var4.i(Integer.MIN_VALUE);
                    } else {
                        l2 = s3Var4.l(Integer.MIN_VALUE);
                    }
                    s3Var4.d();
                    if (l2 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = (StaggeredGridLayoutManager) s3Var4.f19121q;
                        if ((!z11 || l2 >= staggeredGridLayoutManager2.f6490r.g()) && (z11 || l2 <= staggeredGridLayoutManager2.f6490r.k())) {
                            if (i20 != Integer.MIN_VALUE) {
                                l2 += i20;
                            }
                            s3Var4.f19117m = l2;
                            s3Var4.f19116l = l2;
                        }
                    }
                }
                s3[] s3VarArr = this.f6489q;
                int length = s3VarArr.length;
                int[] iArr = i0Var.f23758f;
                if (iArr == null || iArr.length < length) {
                    i0Var.f23758f = new int[staggeredGridLayoutManager.f6489q.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    i0Var.f23758f[i21] = s3VarArr[i21].l(Integer.MIN_VALUE);
                }
            }
        }
        p(c2065u);
        C2085t c2085t = this.f6494v;
        c2085t.f23842a = false;
        this.f6484J = false;
        int l5 = this.f6491s.l();
        this.f6493u = l5 / this.f6488p;
        this.f6481G = View.MeasureSpec.makeMeasureSpec(l5, this.f6491s.i());
        f1(i0Var.f23754a, a0Var);
        if (i0Var.f23756c) {
            c1(-1);
            H0(c2065u, c2085t, a0Var);
            c1(1);
            c2085t.f23844c = i0Var.f23754a + c2085t.f23845d;
            H0(c2065u, c2085t, a0Var);
        } else {
            c1(1);
            H0(c2065u, c2085t, a0Var);
            c1(-1);
            c2085t.f23844c = i0Var.f23754a + c2085t.f23845d;
            H0(c2065u, c2085t, a0Var);
        }
        if (this.f6491s.i() != 1073741824) {
            int v7 = v();
            float f6 = 0.0f;
            for (int i22 = 0; i22 < v7; i22++) {
                View u4 = u(i22);
                float c6 = this.f6491s.c(u4);
                if (c6 >= f6) {
                    if (((j0) u4.getLayoutParams()).f23763f) {
                        c6 = (c6 * 1.0f) / this.f6488p;
                    }
                    f6 = Math.max(f6, c6);
                }
            }
            int i23 = this.f6493u;
            int round = Math.round(f6 * this.f6488p);
            if (this.f6491s.i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.f6491s.l());
            }
            this.f6493u = round / this.f6488p;
            this.f6481G = View.MeasureSpec.makeMeasureSpec(round, this.f6491s.i());
            if (this.f6493u != i23) {
                for (int i24 = 0; i24 < v7; i24++) {
                    View u5 = u(i24);
                    j0 j0Var = (j0) u5.getLayoutParams();
                    if (!j0Var.f23763f) {
                        if (S0() && this.f6492t == 1) {
                            int i25 = -((this.f6488p - 1) - j0Var.e.f19119o);
                            u5.offsetLeftAndRight((this.f6493u * i25) - (i25 * i23));
                        } else {
                            int i26 = j0Var.e.f19119o;
                            int i27 = this.f6493u * i26;
                            int i28 = i26 * i23;
                            if (this.f6492t == 1) {
                                u5.offsetLeftAndRight(i27 - i28);
                            } else {
                                u5.offsetTopAndBottom(i27 - i28);
                            }
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f6496x) {
                K0(c2065u, a0Var, true);
                L0(c2065u, a0Var, false);
            } else {
                L0(c2065u, a0Var, true);
                K0(c2065u, a0Var, false);
            }
        }
        if (z5 && !a0Var.g && this.f6477C != 0 && v() > 0 && (this.f6484J || R0() != null)) {
            RecyclerView recyclerView = this.f23599b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.f6487M);
            }
        }
        z9 = false;
        if (a0Var.g) {
            i0Var.a();
        }
        this.f6478D = i0Var.f23756c;
        this.f6479E = S0();
        if (z9) {
            i0Var.a();
            U0(c2065u, a0Var, false);
        }
    }

    public final boolean V0(int i6) {
        boolean z5;
        boolean z6;
        boolean z7;
        if (this.f6492t == 0) {
            if (i6 == -1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7 == this.f6496x) {
                return false;
            }
            return true;
        }
        if (i6 == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 == this.f6496x) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 != S0()) {
            return false;
        }
        return true;
    }

    public final void W0(int i6, a0 a0Var) {
        int M02;
        int i7;
        if (i6 > 0) {
            M02 = N0();
            i7 = 1;
        } else {
            M02 = M0();
            i7 = -1;
        }
        C2085t c2085t = this.f6494v;
        c2085t.f23842a = true;
        f1(M02, a0Var);
        c1(i7);
        c2085t.f23844c = M02 + c2085t.f23845d;
        c2085t.f23843b = Math.abs(i6);
    }

    public final void X0(C2065U c2065u, C2085t c2085t) {
        int min;
        int min2;
        if (c2085t.f23842a && !c2085t.f23848i) {
            if (c2085t.f23843b == 0) {
                if (c2085t.e == -1) {
                    Y0(c2065u, c2085t.g);
                    return;
                } else {
                    Z0(c2065u, c2085t.f23846f);
                    return;
                }
            }
            int i6 = 1;
            if (c2085t.e == -1) {
                int i7 = c2085t.f23846f;
                int l2 = this.f6489q[0].l(i7);
                while (i6 < this.f6488p) {
                    int l5 = this.f6489q[i6].l(i7);
                    if (l5 > l2) {
                        l2 = l5;
                    }
                    i6++;
                }
                int i8 = i7 - l2;
                if (i8 < 0) {
                    min2 = c2085t.g;
                } else {
                    min2 = c2085t.g - Math.min(i8, c2085t.f23843b);
                }
                Y0(c2065u, min2);
                return;
            }
            int i9 = c2085t.g;
            int i10 = this.f6489q[0].i(i9);
            while (i6 < this.f6488p) {
                int i11 = this.f6489q[i6].i(i9);
                if (i11 < i10) {
                    i10 = i11;
                }
                i6++;
            }
            int i12 = i10 - c2085t.g;
            if (i12 < 0) {
                min = c2085t.f23846f;
            } else {
                min = Math.min(i12, c2085t.f23843b) + c2085t.f23846f;
            }
            Z0(c2065u, min);
        }
    }

    @Override // r0.AbstractC2057L
    public final void Y(int i6, int i7) {
        Q0(i6, i7, 1);
    }

    public final void Y0(C2065U c2065u, int i6) {
        for (int v5 = v() - 1; v5 >= 0; v5--) {
            View u4 = u(v5);
            if (this.f6490r.e(u4) >= i6 && this.f6490r.n(u4) >= i6) {
                j0 j0Var = (j0) u4.getLayoutParams();
                if (j0Var.f23763f) {
                    for (int i7 = 0; i7 < this.f6488p; i7++) {
                        if (((ArrayList) this.f6489q[i7].f19120p).size() == 1) {
                            return;
                        }
                    }
                    for (int i8 = 0; i8 < this.f6488p; i8++) {
                        this.f6489q[i8].m();
                    }
                } else if (((ArrayList) j0Var.e.f19120p).size() != 1) {
                    j0Var.e.m();
                } else {
                    return;
                }
                l0(u4, c2065u);
            } else {
                return;
            }
        }
    }

    @Override // r0.AbstractC2057L
    public final void Z() {
        this.f6476B.p();
        o0();
    }

    public final void Z0(C2065U c2065u, int i6) {
        while (v() > 0) {
            View u4 = u(0);
            if (this.f6490r.b(u4) <= i6 && this.f6490r.m(u4) <= i6) {
                j0 j0Var = (j0) u4.getLayoutParams();
                if (j0Var.f23763f) {
                    for (int i7 = 0; i7 < this.f6488p; i7++) {
                        if (((ArrayList) this.f6489q[i7].f19120p).size() == 1) {
                            return;
                        }
                    }
                    for (int i8 = 0; i8 < this.f6488p; i8++) {
                        this.f6489q[i8].n();
                    }
                } else if (((ArrayList) j0Var.e.f19120p).size() != 1) {
                    j0Var.e.n();
                } else {
                    return;
                }
                l0(u4, c2065u);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if (r4 != r3.f6496x) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3.f6496x != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        r1 = 1;
     */
    @Override // r0.Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF a(int i6) {
        boolean z5;
        int i7 = -1;
        if (v() != 0) {
            if (i6 < M0()) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        PointF pointF = new PointF();
        if (i7 == 0) {
            return null;
        }
        if (this.f6492t == 0) {
            pointF.x = i7;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i7;
        return pointF;
    }

    @Override // r0.AbstractC2057L
    public final void a0(int i6, int i7) {
        Q0(i6, i7, 8);
    }

    public final void a1() {
        if (this.f6492t != 1 && S0()) {
            this.f6496x = !this.f6495w;
        } else {
            this.f6496x = this.f6495w;
        }
    }

    @Override // r0.AbstractC2057L
    public final void b0(int i6, int i7) {
        Q0(i6, i7, 2);
    }

    public final int b1(int i6, C2065U c2065u, a0 a0Var) {
        if (v() == 0 || i6 == 0) {
            return 0;
        }
        W0(i6, a0Var);
        C2085t c2085t = this.f6494v;
        int H02 = H0(c2065u, c2085t, a0Var);
        if (c2085t.f23843b >= H02) {
            if (i6 < 0) {
                i6 = -H02;
            } else {
                i6 = H02;
            }
        }
        this.f6490r.o(-i6);
        this.f6478D = this.f6496x;
        c2085t.f23843b = 0;
        X0(c2065u, c2085t);
        return i6;
    }

    @Override // r0.AbstractC2057L
    public final void c(String str) {
        RecyclerView recyclerView;
        if (this.f6480F == null && (recyclerView = this.f23599b) != null) {
            recyclerView.n(str);
        }
    }

    @Override // r0.AbstractC2057L
    public final void c0(int i6, int i7) {
        Q0(i6, i7, 4);
    }

    public final void c1(int i6) {
        boolean z5;
        C2085t c2085t = this.f6494v;
        c2085t.e = i6;
        boolean z6 = this.f6496x;
        int i7 = 1;
        if (i6 == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z6 != z5) {
            i7 = -1;
        }
        c2085t.f23845d = i7;
    }

    @Override // r0.AbstractC2057L
    public final boolean d() {
        if (this.f6492t == 0) {
            return true;
        }
        return false;
    }

    @Override // r0.AbstractC2057L
    public void d0(C2065U c2065u, a0 a0Var) {
        U0(c2065u, a0Var, true);
    }

    public final void d1(int i6) {
        c(null);
        if (i6 != this.f6488p) {
            this.f6476B.p();
            o0();
            this.f6488p = i6;
            this.f6497y = new BitSet(this.f6488p);
            this.f6489q = new s3[this.f6488p];
            for (int i7 = 0; i7 < this.f6488p; i7++) {
                this.f6489q[i7] = new s3(this, i7);
            }
            o0();
        }
    }

    @Override // r0.AbstractC2057L
    public final boolean e() {
        if (this.f6492t == 1) {
            return true;
        }
        return false;
    }

    @Override // r0.AbstractC2057L
    public final void e0(a0 a0Var) {
        this.f6498z = -1;
        this.f6475A = Integer.MIN_VALUE;
        this.f6480F = null;
        this.f6483I.a();
    }

    public final void e1(int i6, int i7) {
        for (int i8 = 0; i8 < this.f6488p; i8++) {
            if (!((ArrayList) this.f6489q[i8].f19120p).isEmpty()) {
                g1(this.f6489q[i8], i6, i7);
            }
        }
    }

    @Override // r0.AbstractC2057L
    public final boolean f(C2058M c2058m) {
        return c2058m instanceof j0;
    }

    @Override // r0.AbstractC2057L
    public final void f0(Parcelable parcelable) {
        if (parcelable instanceof l0) {
            l0 l0Var = (l0) parcelable;
            this.f6480F = l0Var;
            if (this.f6498z != -1) {
                l0Var.f23777n = null;
                l0Var.f23776m = 0;
                l0Var.f23774k = -1;
                l0Var.f23775l = -1;
                l0Var.f23777n = null;
                l0Var.f23776m = 0;
                l0Var.f23778o = 0;
                l0Var.f23779p = null;
                l0Var.f23780q = null;
            }
            o0();
        }
    }

    public final void f1(int i6, a0 a0Var) {
        boolean z5;
        int i7;
        int i8;
        RecyclerView recyclerView;
        int i9;
        boolean z6;
        C2085t c2085t = this.f6494v;
        boolean z7 = false;
        c2085t.f23843b = 0;
        c2085t.f23844c = i6;
        C2089x c2089x = this.e;
        if (c2089x != null && c2089x.e) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && (i9 = a0Var.f23639a) != -1) {
            boolean z8 = this.f6496x;
            if (i9 < i6) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z8 == z6) {
                i7 = this.f6490r.l();
            } else {
                i8 = this.f6490r.l();
                i7 = 0;
                recyclerView = this.f23599b;
                if (recyclerView == null && recyclerView.f6457r) {
                    c2085t.f23846f = this.f6490r.k() - i8;
                    c2085t.g = this.f6490r.g() + i7;
                } else {
                    c2085t.g = this.f6490r.f() + i7;
                    c2085t.f23846f = -i8;
                }
                c2085t.f23847h = false;
                c2085t.f23842a = true;
                if (this.f6490r.i() == 0 && this.f6490r.f() == 0) {
                    z7 = true;
                }
                c2085t.f23848i = z7;
            }
        } else {
            i7 = 0;
        }
        i8 = 0;
        recyclerView = this.f23599b;
        if (recyclerView == null) {
        }
        c2085t.g = this.f6490r.f() + i7;
        c2085t.f23846f = -i8;
        c2085t.f23847h = false;
        c2085t.f23842a = true;
        if (this.f6490r.i() == 0) {
            z7 = true;
        }
        c2085t.f23848i = z7;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.os.Parcelable, r0.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v28, types: [android.os.Parcelable, r0.l0, java.lang.Object] */
    @Override // r0.AbstractC2057L
    public final Parcelable g0() {
        int M02;
        View J02;
        int l2;
        int k5;
        int[] iArr;
        l0 l0Var = this.f6480F;
        if (l0Var != null) {
            ?? obj = new Object();
            obj.f23776m = l0Var.f23776m;
            obj.f23774k = l0Var.f23774k;
            obj.f23775l = l0Var.f23775l;
            obj.f23777n = l0Var.f23777n;
            obj.f23778o = l0Var.f23778o;
            obj.f23779p = l0Var.f23779p;
            obj.f23781r = l0Var.f23781r;
            obj.f23782s = l0Var.f23782s;
            obj.f23783t = l0Var.f23783t;
            obj.f23780q = l0Var.f23780q;
            return obj;
        }
        ?? obj2 = new Object();
        obj2.f23781r = this.f6495w;
        obj2.f23782s = this.f6478D;
        obj2.f23783t = this.f6479E;
        h hVar = this.f6476B;
        if (hVar != null && (iArr = (int[]) hVar.f22687l) != null) {
            obj2.f23779p = iArr;
            obj2.f23778o = iArr.length;
            obj2.f23780q = (ArrayList) hVar.f22688m;
        } else {
            obj2.f23778o = 0;
        }
        int i6 = -1;
        if (v() > 0) {
            if (this.f6478D) {
                M02 = N0();
            } else {
                M02 = M0();
            }
            obj2.f23774k = M02;
            if (this.f6496x) {
                J02 = I0(true);
            } else {
                J02 = J0(true);
            }
            if (J02 != null) {
                i6 = AbstractC2057L.I(J02);
            }
            obj2.f23775l = i6;
            int i7 = this.f6488p;
            obj2.f23776m = i7;
            obj2.f23777n = new int[i7];
            for (int i8 = 0; i8 < this.f6488p; i8++) {
                if (this.f6478D) {
                    l2 = this.f6489q[i8].i(Integer.MIN_VALUE);
                    if (l2 != Integer.MIN_VALUE) {
                        k5 = this.f6490r.g();
                        l2 -= k5;
                        obj2.f23777n[i8] = l2;
                    } else {
                        obj2.f23777n[i8] = l2;
                    }
                } else {
                    l2 = this.f6489q[i8].l(Integer.MIN_VALUE);
                    if (l2 != Integer.MIN_VALUE) {
                        k5 = this.f6490r.k();
                        l2 -= k5;
                        obj2.f23777n[i8] = l2;
                    } else {
                        obj2.f23777n[i8] = l2;
                    }
                }
            }
            return obj2;
        }
        obj2.f23774k = -1;
        obj2.f23775l = -1;
        obj2.f23776m = 0;
        return obj2;
    }

    public final void g1(s3 s3Var, int i6, int i7) {
        int i8 = s3Var.f19118n;
        int i9 = s3Var.f19119o;
        if (i6 == -1) {
            int i10 = s3Var.f19116l;
            if (i10 == Integer.MIN_VALUE) {
                s3Var.c();
                i10 = s3Var.f19116l;
            }
            if (i10 + i8 <= i7) {
                this.f6497y.set(i9, false);
                return;
            }
            return;
        }
        int i11 = s3Var.f19117m;
        if (i11 == Integer.MIN_VALUE) {
            s3Var.b();
            i11 = s3Var.f19117m;
        }
        if (i11 - i8 >= i7) {
            this.f6497y.set(i9, false);
        }
    }

    @Override // r0.AbstractC2057L
    public final void h(int i6, int i7, a0 a0Var, C2041g c2041g) {
        C2085t c2085t;
        int i8;
        int i9;
        if (this.f6492t != 0) {
            i6 = i7;
        }
        if (v() != 0 && i6 != 0) {
            W0(i6, a0Var);
            int[] iArr = this.f6486L;
            if (iArr == null || iArr.length < this.f6488p) {
                this.f6486L = new int[this.f6488p];
            }
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = this.f6488p;
                c2085t = this.f6494v;
                if (i10 >= i12) {
                    break;
                }
                if (c2085t.f23845d == -1) {
                    i8 = c2085t.f23846f;
                    i9 = this.f6489q[i10].l(i8);
                } else {
                    i8 = this.f6489q[i10].i(c2085t.g);
                    i9 = c2085t.g;
                }
                int i13 = i8 - i9;
                if (i13 >= 0) {
                    this.f6486L[i11] = i13;
                    i11++;
                }
                i10++;
            }
            Arrays.sort(this.f6486L, 0, i11);
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = c2085t.f23844c;
                if (i15 >= 0 && i15 < a0Var.b()) {
                    c2041g.b(c2085t.f23844c, this.f6486L[i14]);
                    c2085t.f23844c += c2085t.f23845d;
                } else {
                    return;
                }
            }
        }
    }

    @Override // r0.AbstractC2057L
    public final void h0(int i6) {
        if (i6 == 0) {
            D0();
        }
    }

    @Override // r0.AbstractC2057L
    public final int j(a0 a0Var) {
        return E0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int k(a0 a0Var) {
        return F0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int l(a0 a0Var) {
        return G0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int m(a0 a0Var) {
        return E0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int n(a0 a0Var) {
        return F0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int o(a0 a0Var) {
        return G0(a0Var);
    }

    @Override // r0.AbstractC2057L
    public final int p0(int i6, C2065U c2065u, a0 a0Var) {
        return b1(i6, c2065u, a0Var);
    }

    @Override // r0.AbstractC2057L
    public final void q0(int i6) {
        l0 l0Var = this.f6480F;
        if (l0Var != null && l0Var.f23774k != i6) {
            l0Var.f23777n = null;
            l0Var.f23776m = 0;
            l0Var.f23774k = -1;
            l0Var.f23775l = -1;
        }
        this.f6498z = i6;
        this.f6475A = Integer.MIN_VALUE;
        o0();
    }

    @Override // r0.AbstractC2057L
    public final C2058M r() {
        if (this.f6492t == 0) {
            return new C2058M(-2, -1);
        }
        return new C2058M(-1, -2);
    }

    @Override // r0.AbstractC2057L
    public final int r0(int i6, C2065U c2065u, a0 a0Var) {
        return b1(i6, c2065u, a0Var);
    }

    @Override // r0.AbstractC2057L
    public final C2058M s(Context context, AttributeSet attributeSet) {
        return new C2058M(context, attributeSet);
    }

    @Override // r0.AbstractC2057L
    public final C2058M t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C2058M((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C2058M(layoutParams);
    }

    @Override // r0.AbstractC2057L
    public final void u0(int i6, int i7, Rect rect) {
        int g;
        int g5;
        int G4 = G() + F();
        int E5 = E() + H();
        if (this.f6492t == 1) {
            int height = rect.height() + E5;
            RecyclerView recyclerView = this.f23599b;
            WeakHashMap weakHashMap = S.f2213a;
            g5 = AbstractC2057L.g(i7, height, recyclerView.getMinimumHeight());
            g = AbstractC2057L.g(i6, (this.f6493u * this.f6488p) + G4, this.f23599b.getMinimumWidth());
        } else {
            int width = rect.width() + G4;
            RecyclerView recyclerView2 = this.f23599b;
            WeakHashMap weakHashMap2 = S.f2213a;
            g = AbstractC2057L.g(i6, width, recyclerView2.getMinimumWidth());
            g5 = AbstractC2057L.g(i7, (this.f6493u * this.f6488p) + E5, this.f23599b.getMinimumHeight());
        }
        this.f23599b.setMeasuredDimension(g, g5);
    }

    public StaggeredGridLayoutManager() {
        this.f6488p = -1;
        this.f6495w = false;
        this.f6496x = false;
        this.f6498z = -1;
        this.f6475A = Integer.MIN_VALUE;
        this.f6476B = new h(27, false);
        this.f6477C = 2;
        this.f6482H = new Rect();
        this.f6483I = new i0(this);
        this.f6484J = false;
        this.f6485K = true;
        this.f6487M = new G(13, this);
        this.f6492t = 1;
        d1(2);
        this.f6494v = new C2085t();
        this.f6490r = e.a(this, this.f6492t);
        this.f6491s = e.a(this, 1 - this.f6492t);
    }
}
