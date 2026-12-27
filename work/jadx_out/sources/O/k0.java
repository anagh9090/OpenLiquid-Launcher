package O;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public final class k0 extends j0 {

    /* renamed from: s, reason: collision with root package name */
    public static final p0 f2273s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f2273s = p0.h(windowInsets, null);
    }

    public k0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var, windowInsets);
    }

    @Override // O.j0, O.f0, O.l0
    public H.b f(int i6) {
        Insets insets;
        insets = this.f2254c.getInsets(o0.a(i6));
        return H.b.b(insets);
    }
}
