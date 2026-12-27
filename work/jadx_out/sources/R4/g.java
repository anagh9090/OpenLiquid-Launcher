package R4;

import P4.AbstractC0108p;
import P4.AbstractC0113v;
import P4.InterfaceC0115x;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class g extends AbstractC0108p implements InterfaceC0115x {

    /* renamed from: q, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2978q = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers");

    /* renamed from: m, reason: collision with root package name */
    public final S4.k f2979m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2980n;

    /* renamed from: o, reason: collision with root package name */
    public final j f2981o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f2982p;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public g(S4.k kVar, int i6) {
        InterfaceC0115x interfaceC0115x;
        this.f2979m = kVar;
        this.f2980n = i6;
        if (kVar instanceof InterfaceC0115x) {
            interfaceC0115x = (InterfaceC0115x) kVar;
        } else {
            interfaceC0115x = null;
        }
        if (interfaceC0115x == null) {
            int i7 = AbstractC0113v.f2655a;
        }
        this.f2981o = new j();
        this.f2982p = new Object();
    }

    @Override // P4.AbstractC0108p
    public final void c(y4.h hVar, Runnable runnable) {
        this.f2981o.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2978q;
        if (atomicIntegerFieldUpdater.get(this) < this.f2980n) {
            synchronized (this.f2982p) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f2980n) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable z5 = z();
                if (z5 != null) {
                    this.f2979m.c(this, new A1.d(this, z5, 14, false));
                }
            }
        }
    }

    public final Runnable z() {
        while (true) {
            Runnable runnable = (Runnable) this.f2981o.d();
            if (runnable == null) {
                synchronized (this.f2982p) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2978q;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.f2981o.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }
}
