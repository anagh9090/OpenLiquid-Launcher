package O;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public class l0 {

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f2274b;

    /* renamed from: a, reason: collision with root package name */
    public final p0 f2275a;

    static {
        e0 a0Var;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            a0Var = new d0();
        } else if (i6 >= 30) {
            a0Var = new c0();
        } else if (i6 >= 29) {
            a0Var = new b0();
        } else {
            a0Var = new a0();
        }
        f2274b = a0Var.b().f2283a.a().f2283a.b().f2283a.c();
    }

    public l0(p0 p0Var) {
        this.f2275a = p0Var;
    }

    public p0 a() {
        return this.f2275a;
    }

    public p0 b() {
        return this.f2275a;
    }

    public p0 c() {
        return this.f2275a;
    }

    public C0077j e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        if (n() == l0Var.n() && m() == l0Var.m() && Objects.equals(j(), l0Var.j()) && Objects.equals(h(), l0Var.h()) && Objects.equals(e(), l0Var.e())) {
            return true;
        }
        return false;
    }

    public H.b f(int i6) {
        return H.b.e;
    }

    public H.b g() {
        return j();
    }

    public H.b h() {
        return H.b.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public H.b i() {
        return j();
    }

    public H.b j() {
        return H.b.e;
    }

    public H.b k() {
        return j();
    }

    public p0 l(int i6, int i7, int i8, int i9) {
        return f2274b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void d(View view) {
    }

    public void o(H.b[] bVarArr) {
    }

    public void p(p0 p0Var) {
    }

    public void q(H.b bVar) {
    }

    public void r(int i6) {
    }
}
