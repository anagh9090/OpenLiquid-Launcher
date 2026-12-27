package O;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f2282b;

    /* renamed from: a, reason: collision with root package name */
    public final l0 f2283a;

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f2282b = k0.f2273s;
        } else if (i6 >= 30) {
            f2282b = j0.f2271r;
        } else {
            f2282b = l0.f2274b;
        }
    }

    public p0(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            this.f2283a = new k0(this, windowInsets);
            return;
        }
        if (i6 >= 30) {
            this.f2283a = new j0(this, windowInsets);
            return;
        }
        if (i6 >= 29) {
            this.f2283a = new i0(this, windowInsets);
        } else if (i6 >= 28) {
            this.f2283a = new h0(this, windowInsets);
        } else {
            this.f2283a = new g0(this, windowInsets);
        }
    }

    public static H.b e(H.b bVar, int i6, int i7, int i8, int i9) {
        int max = Math.max(0, bVar.f1411a - i6);
        int max2 = Math.max(0, bVar.f1412b - i7);
        int max3 = Math.max(0, bVar.f1413c - i8);
        int max4 = Math.max(0, bVar.f1414d - i9);
        if (max == i6 && max2 == i7 && max3 == i8 && max4 == i9) {
            return bVar;
        }
        return H.b.a(max, max2, max3, max4);
    }

    public static p0 h(WindowInsets windowInsets, View view) {
        p0 f6;
        windowInsets.getClass();
        p0 p0Var = new p0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = S.f2213a;
            if (Build.VERSION.SDK_INT >= 23) {
                f6 = J.a(view);
            } else {
                f6 = I.f(view);
            }
            l0 l0Var = p0Var.f2283a;
            l0Var.p(f6);
            l0Var.d(view.getRootView());
            l0Var.r(view.getWindowSystemUiVisibility());
        }
        return p0Var;
    }

    public final int a() {
        return this.f2283a.j().f1414d;
    }

    public final int b() {
        return this.f2283a.j().f1411a;
    }

    public final int c() {
        return this.f2283a.j().f1413c;
    }

    public final int d() {
        return this.f2283a.j().f1412b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        return Objects.equals(this.f2283a, ((p0) obj).f2283a);
    }

    public final p0 f(int i6, int i7, int i8, int i9) {
        e0 a0Var;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            a0Var = new d0(this);
        } else if (i10 >= 30) {
            a0Var = new c0(this);
        } else if (i10 >= 29) {
            a0Var = new b0(this);
        } else {
            a0Var = new a0(this);
        }
        a0Var.d(H.b.a(i6, i7, i8, i9));
        return a0Var.b();
    }

    public final WindowInsets g() {
        l0 l0Var = this.f2283a;
        if (l0Var instanceof f0) {
            return ((f0) l0Var).f2254c;
        }
        return null;
    }

    public final int hashCode() {
        l0 l0Var = this.f2283a;
        if (l0Var == null) {
            return 0;
        }
        return l0Var.hashCode();
    }

    public p0() {
        this.f2283a = new l0(this);
    }
}
