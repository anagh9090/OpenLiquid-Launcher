package m;

import android.view.View;
import l.InterfaceC1882i;
import l.MenuC1884k;

/* renamed from: m.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1916h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final C1912f f22521k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1922k f22522l;

    public RunnableC1916h(C1922k c1922k, C1912f c1912f) {
        this.f22522l = c1922k;
        this.f22521k = c1912f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1882i interfaceC1882i;
        C1922k c1922k = this.f22522l;
        MenuC1884k menuC1884k = c1922k.f22539m;
        if (menuC1884k != null && (interfaceC1882i = menuC1884k.f22193o) != null) {
            interfaceC1882i.u(menuC1884k);
        }
        View view = (View) c1922k.f22544r;
        if (view != null && view.getWindowToken() != null) {
            C1912f c1912f = this.f22521k;
            if (!c1912f.b()) {
                if (c1912f.e != null) {
                    c1912f.d(0, 0, false, false);
                }
            }
            c1922k.f22531D = c1912f;
        }
        c1922k.f22533F = null;
    }
}
