package X2;

import e3.C1732a;
import e3.C1733b;

/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: a, reason: collision with root package name */
    public j f4049a;

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        j jVar = this.f4049a;
        if (jVar != null) {
            return jVar.a(c1732a);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        j jVar = this.f4049a;
        if (jVar != null) {
            jVar.b(c1733b, obj);
            return;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
