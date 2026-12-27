package o4;

import f4.e;
import h4.C1796c;
import h4.InterfaceC1795b;
import h5.RunnableC1812p;
import k4.EnumC1870a;
import m4.C1964a;

/* renamed from: o4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1992c extends e5.b {

    /* renamed from: k, reason: collision with root package name */
    public final e5.b f23349k;

    /* renamed from: l, reason: collision with root package name */
    public final e f23350l;

    public C1992c(e5.b bVar, e eVar) {
        this.f23349k = bVar;
        this.f23350l = eVar;
    }

    @Override // e5.b
    public final void S(f4.b bVar) {
        C1964a c1964a = new C1964a(bVar);
        bVar.c(c1964a);
        InterfaceC1795b b2 = this.f23350l.b(new RunnableC1812p(1, c1964a, this.f23349k));
        C1796c c1796c = (C1796c) c1964a.f23106l;
        c1796c.getClass();
        EnumC1870a.d(c1796c, b2);
    }
}
