package O;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public abstract class J {
    public static p0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        p0 h6 = p0.h(rootWindowInsets, null);
        l0 l0Var = h6.f2283a;
        l0Var.p(h6);
        l0Var.d(view.getRootView());
        return h6;
    }

    public static void b(View view, int i6, int i7) {
        view.setScrollIndicators(i6, i7);
    }
}
