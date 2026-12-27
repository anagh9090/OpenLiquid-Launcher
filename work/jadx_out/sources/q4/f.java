package q4;

import h4.C1794a;
import h4.InterfaceC1795b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class f extends f4.d implements Runnable {

    /* renamed from: l, reason: collision with root package name */
    public final e f23509l;

    /* renamed from: m, reason: collision with root package name */
    public final g f23510m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f23511n = new AtomicBoolean();

    /* renamed from: k, reason: collision with root package name */
    public final C1794a f23508k = new C1794a(0);

    public f(e eVar) {
        g gVar;
        g gVar2;
        this.f23509l = eVar;
        if (eVar.f23504m.f21691l) {
            gVar2 = h.f23516f;
            this.f23510m = gVar2;
        }
        while (true) {
            if (!eVar.f23503l.isEmpty()) {
                gVar = (g) eVar.f23503l.poll();
                if (gVar != null) {
                    break;
                }
            } else {
                gVar = new g(eVar.f23507p);
                eVar.f23504m.a(gVar);
                break;
            }
        }
        gVar2 = gVar;
        this.f23510m = gVar2;
    }

    @Override // f4.d
    public final InterfaceC1795b a(f4.c cVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.f23508k.f21691l) {
            return k4.b.f22097k;
        }
        return this.f23510m.c(cVar, this.f23508k);
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        if (this.f23511n.compareAndSet(false, true)) {
            this.f23508k.b();
            boolean z5 = h.g;
            g gVar = this.f23510m;
            if (z5) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                gVar.c(this, null);
            } else {
                e eVar = this.f23509l;
                eVar.getClass();
                gVar.f23512m = System.nanoTime() + eVar.f23502k;
                eVar.f23503l.offer(gVar);
            }
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f23511n.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f23509l;
        eVar.getClass();
        long nanoTime = System.nanoTime() + eVar.f23502k;
        g gVar = this.f23510m;
        gVar.f23512m = nanoTime;
        eVar.f23503l.offer(gVar);
    }
}
