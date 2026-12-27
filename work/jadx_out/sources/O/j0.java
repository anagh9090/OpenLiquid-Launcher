package O;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class j0 extends i0 {

    /* renamed from: r, reason: collision with root package name */
    public static final p0 f2271r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f2271r = p0.h(windowInsets, null);
    }

    public j0(p0 p0Var, WindowInsets windowInsets) {
        super(p0Var, windowInsets);
    }

    @Override // O.f0, O.l0
    public H.b f(int i6) {
        Insets insets;
        insets = this.f2254c.getInsets(m0.a(i6));
        return H.b.b(insets);
    }

    @Override // O.f0, O.l0
    public final void d(View view) {
    }
}
