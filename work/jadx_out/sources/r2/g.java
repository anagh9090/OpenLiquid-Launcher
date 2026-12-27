package r2;

import W1.w;
import d1.C1708b;
import m2.o;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final l f23886a = new l();

    public g() {
    }

    public final void a(Exception exc) {
        this.f23886a.g(exc);
    }

    public final void b(Object obj) {
        this.f23886a.h(obj);
    }

    public final void c(Exception exc) {
        l lVar = this.f23886a;
        lVar.getClass();
        w.f(exc, "Exception must not be null");
        synchronized (lVar.f23895a) {
            try {
                if (lVar.f23897c) {
                    return;
                }
                lVar.f23897c = true;
                lVar.f23899f = exc;
                lVar.f23896b.k(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public g(C1708b c1708b) {
        o oVar = new o(this);
        c1708b.getClass();
        androidx.media.j jVar = new androidx.media.j(20, oVar);
        T0.b bVar = h.f23887a;
        l lVar = (l) c1708b.f21053l;
        lVar.getClass();
        lVar.f23896b.h(new i(bVar, jVar));
        lVar.l();
    }
}
