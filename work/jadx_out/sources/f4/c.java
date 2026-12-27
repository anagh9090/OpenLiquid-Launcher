package f4;

import h4.InterfaceC1795b;
import q4.j;

/* loaded from: classes.dex */
public final class c implements InterfaceC1795b, Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final Runnable f21366k;

    /* renamed from: l, reason: collision with root package name */
    public final d f21367l;

    /* renamed from: m, reason: collision with root package name */
    public Thread f21368m;

    public c(Runnable runnable, d dVar) {
        this.f21366k = runnable;
        this.f21367l = dVar;
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        if (this.f21368m == Thread.currentThread()) {
            d dVar = this.f21367l;
            if (dVar instanceof j) {
                j jVar = (j) dVar;
                if (!jVar.f23522l) {
                    jVar.f23522l = true;
                    jVar.f23521k.shutdown();
                    return;
                }
                return;
            }
        }
        this.f21367l.b();
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        return this.f21367l.e();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21368m = Thread.currentThread();
        try {
            this.f21366k.run();
        } finally {
            b();
            this.f21368m = null;
        }
    }
}
