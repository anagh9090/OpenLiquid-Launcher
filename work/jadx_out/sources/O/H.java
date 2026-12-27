package O;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class H implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public p0 f2206a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2207b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0084q f2208c;

    public H(View view, InterfaceC0084q interfaceC0084q) {
        this.f2207b = view;
        this.f2208c = interfaceC0084q;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        p0 h6 = p0.h(windowInsets, view);
        int i6 = Build.VERSION.SDK_INT;
        InterfaceC0084q interfaceC0084q = this.f2208c;
        if (i6 < 30) {
            I.a(windowInsets, this.f2207b);
            if (h6.equals(this.f2206a)) {
                return interfaceC0084q.j(view, h6).g();
            }
        }
        this.f2206a = h6;
        p0 j6 = interfaceC0084q.j(view, h6);
        if (i6 >= 30) {
            return j6.g();
        }
        WeakHashMap weakHashMap = S.f2213a;
        G.c(view);
        return j6.g();
    }
}
