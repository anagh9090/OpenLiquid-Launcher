package O;

import android.view.View;
import l.MenuC1884k;
import l.SubMenuC1873C;
import m.C1922k;

/* renamed from: O.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0070c {

    /* renamed from: a, reason: collision with root package name */
    public C1922k f2242a;

    public abstract boolean a();

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(l.m mVar) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public abstract void f(SubMenuC1873C subMenuC1873C);

    public boolean g() {
        return false;
    }

    public final void i(boolean z5) {
        C1922k c1922k = this.f2242a;
        if (c1922k != null) {
            if (z5) {
                l.v vVar = c1922k.f22541o;
                if (vVar != null) {
                    vVar.q(c1922k.f22539m);
                    return;
                }
                return;
            }
            MenuC1884k menuC1884k = c1922k.f22539m;
            if (menuC1884k != null) {
                menuC1884k.c(false);
            }
        }
    }

    public void h(androidx.media.j jVar) {
    }
}
