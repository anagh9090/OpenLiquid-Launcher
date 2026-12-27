package O;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class b0 extends e0 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsets.Builder f2241a;

    public b0() {
        this.f2241a = B.a.d();
    }

    @Override // O.e0
    public p0 b() {
        WindowInsets build;
        a();
        build = this.f2241a.build();
        p0 h6 = p0.h(build, null);
        h6.f2283a.o(null);
        return h6;
    }

    @Override // O.e0
    public void c(H.b bVar) {
        this.f2241a.setStableInsets(bVar.c());
    }

    @Override // O.e0
    public void d(H.b bVar) {
        this.f2241a.setSystemWindowInsets(bVar.c());
    }

    public b0(p0 p0Var) {
        super(p0Var);
        WindowInsets.Builder d6;
        WindowInsets g = p0Var.g();
        if (g != null) {
            d6 = B.a.e(g);
        } else {
            d6 = B.a.d();
        }
        this.f2241a = d6;
    }
}
