package q4;

import h4.C1794a;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;

/* renamed from: q4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2031a extends f4.d {

    /* renamed from: k, reason: collision with root package name */
    public final C1794a f23491k;

    /* renamed from: l, reason: collision with root package name */
    public final C1794a f23492l;

    /* renamed from: m, reason: collision with root package name */
    public final C2033c f23493m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f23494n;

    public C2031a(C2033c c2033c) {
        this.f23493m = c2033c;
        C1794a c1794a = new C1794a(1);
        C1794a c1794a2 = new C1794a(0);
        this.f23491k = c1794a2;
        C1794a c1794a3 = new C1794a(1);
        this.f23492l = c1794a3;
        c1794a3.a(c1794a);
        c1794a3.a(c1794a2);
    }

    @Override // f4.d
    public final InterfaceC1795b a(f4.c cVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.f23494n) {
            return k4.b.f22097k;
        }
        return this.f23493m.c(cVar, this.f23491k);
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        if (!this.f23494n) {
            this.f23494n = true;
            this.f23492l.b();
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f23494n;
    }
}
