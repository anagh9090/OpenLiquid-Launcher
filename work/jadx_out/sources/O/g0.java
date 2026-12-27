package O;

import android.view.WindowInsets;

/* loaded from: classes.dex */
public class g0 extends f0 {

    /* renamed from: n, reason: collision with root package name */
    public H.b f2259n;

    public g0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var, windowInsets);
        this.f2259n = null;
    }

    @Override // O.l0
    public p0 b() {
        return p0.h(this.f2254c.consumeStableInsets(), null);
    }

    @Override // O.l0
    public p0 c() {
        return p0.h(this.f2254c.consumeSystemWindowInsets(), null);
    }

    @Override // O.l0
    public final H.b h() {
        if (this.f2259n == null) {
            WindowInsets windowInsets = this.f2254c;
            this.f2259n = H.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f2259n;
    }

    @Override // O.l0
    public boolean m() {
        return this.f2254c.isConsumed();
    }

    @Override // O.l0
    public void q(H.b bVar) {
        this.f2259n = bVar;
    }
}
