package O;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class f0 extends l0 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f2249i = false;

    /* renamed from: j, reason: collision with root package name */
    public static Method f2250j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f2251k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f2252l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f2253m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f2254c;

    /* renamed from: d, reason: collision with root package name */
    public H.b[] f2255d;
    public H.b e;

    /* renamed from: f, reason: collision with root package name */
    public p0 f2256f;
    public H.b g;

    /* renamed from: h, reason: collision with root package name */
    public int f2257h;

    public f0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var);
        this.e = null;
        this.f2254c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private H.b s(int i6, boolean z5) {
        H.b bVar = H.b.e;
        for (int i7 = 1; i7 <= 512; i7 <<= 1) {
            if ((i6 & i7) != 0) {
                H.b t5 = t(i7, z5);
                bVar = H.b.a(Math.max(bVar.f1411a, t5.f1411a), Math.max(bVar.f1412b, t5.f1412b), Math.max(bVar.f1413c, t5.f1413c), Math.max(bVar.f1414d, t5.f1414d));
            }
        }
        return bVar;
    }

    private H.b u() {
        p0 p0Var = this.f2256f;
        if (p0Var != null) {
            return p0Var.f2283a.h();
        }
        return H.b.e;
    }

    private H.b v(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f2249i) {
                w();
            }
            Method method = f2250j;
            if (method != null && f2251k != null && f2252l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke != null) {
                        Rect rect = (Rect) f2252l.get(f2253m.get(invoke));
                        if (rect != null) {
                            return H.b.a(rect.left, rect.top, rect.right, rect.bottom);
                        }
                    }
                } catch (ReflectiveOperationException e) {
                    e.getMessage();
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @SuppressLint({"PrivateApi"})
    private static void w() {
        try {
            f2250j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f2251k = cls;
            f2252l = cls.getDeclaredField("mVisibleInsets");
            f2253m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f2252l.setAccessible(true);
            f2253m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        f2249i = true;
    }

    public static boolean y(int i6, int i7) {
        if ((i6 & 6) == (i7 & 6)) {
            return true;
        }
        return false;
    }

    @Override // O.l0
    public void d(View view) {
        H.b v5 = v(view);
        if (v5 == null) {
            v5 = H.b.e;
        }
        x(v5);
    }

    @Override // O.l0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (!Objects.equals(this.g, f0Var.g) || !y(this.f2257h, f0Var.f2257h)) {
            return false;
        }
        return true;
    }

    @Override // O.l0
    public H.b f(int i6) {
        return s(i6, false);
    }

    @Override // O.l0
    public final H.b j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.f2254c;
            this.e = H.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // O.l0
    public p0 l(int i6, int i7, int i8, int i9) {
        e0 a0Var;
        p0 h6 = p0.h(this.f2254c, null);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            a0Var = new d0(h6);
        } else if (i10 >= 30) {
            a0Var = new c0(h6);
        } else if (i10 >= 29) {
            a0Var = new b0(h6);
        } else {
            a0Var = new a0(h6);
        }
        a0Var.d(p0.e(j(), i6, i7, i8, i9));
        a0Var.c(p0.e(h(), i6, i7, i8, i9));
        return a0Var.b();
    }

    @Override // O.l0
    public boolean n() {
        return this.f2254c.isRound();
    }

    @Override // O.l0
    public void o(H.b[] bVarArr) {
        this.f2255d = bVarArr;
    }

    @Override // O.l0
    public void p(p0 p0Var) {
        this.f2256f = p0Var;
    }

    @Override // O.l0
    public void r(int i6) {
        this.f2257h = i6;
    }

    public H.b t(int i6, boolean z5) {
        int i7;
        C0077j e;
        int i8;
        int i9;
        int i10;
        H.b bVar = H.b.e;
        int i11 = 0;
        if (i6 != 1) {
            H.b bVar2 = null;
            if (i6 != 2) {
                if (i6 != 8) {
                    if (i6 != 16) {
                        if (i6 != 32) {
                            if (i6 != 64) {
                                if (i6 == 128) {
                                    p0 p0Var = this.f2256f;
                                    if (p0Var != null) {
                                        e = p0Var.f2283a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        int i12 = Build.VERSION.SDK_INT;
                                        if (i12 >= 28) {
                                            i8 = D.x.g(e.f2270a);
                                        } else {
                                            i8 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i9 = D.x.i(e.f2270a);
                                        } else {
                                            i9 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i10 = D.x.h(e.f2270a);
                                        } else {
                                            i10 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i11 = D.x.f(e.f2270a);
                                        }
                                        return H.b.a(i8, i9, i10, i11);
                                    }
                                }
                            } else {
                                return k();
                            }
                        } else {
                            return g();
                        }
                    } else {
                        return i();
                    }
                } else {
                    H.b[] bVarArr = this.f2255d;
                    if (bVarArr != null) {
                        bVar2 = bVarArr[3];
                    }
                    if (bVar2 != null) {
                        return bVar2;
                    }
                    H.b j6 = j();
                    H.b u4 = u();
                    int i13 = j6.f1414d;
                    if (i13 > u4.f1414d) {
                        return H.b.a(0, 0, 0, i13);
                    }
                    H.b bVar3 = this.g;
                    if (bVar3 != null && !bVar3.equals(bVar) && (i7 = this.g.f1414d) > u4.f1414d) {
                        return H.b.a(0, 0, 0, i7);
                    }
                }
            } else {
                if (z5) {
                    H.b u5 = u();
                    H.b h6 = h();
                    return H.b.a(Math.max(u5.f1411a, h6.f1411a), 0, Math.max(u5.f1413c, h6.f1413c), Math.max(u5.f1414d, h6.f1414d));
                }
                if ((this.f2257h & 2) == 0) {
                    H.b j7 = j();
                    p0 p0Var2 = this.f2256f;
                    if (p0Var2 != null) {
                        bVar2 = p0Var2.f2283a.h();
                    }
                    int i14 = j7.f1414d;
                    if (bVar2 != null) {
                        i14 = Math.min(i14, bVar2.f1414d);
                    }
                    return H.b.a(j7.f1411a, 0, j7.f1413c, i14);
                }
            }
        } else {
            if (z5) {
                return H.b.a(0, Math.max(u().f1412b, j().f1412b), 0, 0);
            }
            if ((this.f2257h & 4) == 0) {
                return H.b.a(0, j().f1412b, 0, 0);
            }
        }
        return bVar;
    }

    public void x(H.b bVar) {
        this.g = bVar;
    }
}
