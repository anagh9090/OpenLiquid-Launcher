package R4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2993a = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_cur");
    private volatile Object _cur = new l(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2993a;
            l lVar = (l) atomicReferenceFieldUpdater.get(this);
            int a6 = lVar.a(runnable);
            if (a6 == 0) {
                return true;
            }
            if (a6 != 1) {
                if (a6 == 2) {
                    return false;
                }
            } else {
                l c6 = lVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, lVar, c6) && atomicReferenceFieldUpdater.get(this) == lVar) {
                }
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2993a;
            l lVar = (l) atomicReferenceFieldUpdater.get(this);
            if (lVar.b()) {
                return;
            }
            l c6 = lVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, lVar, c6) && atomicReferenceFieldUpdater.get(this) == lVar) {
            }
        }
    }

    public final int c() {
        l lVar = (l) f2993a.get(this);
        lVar.getClass();
        long j6 = l.f2995f.get(lVar);
        return 1073741823 & (((int) ((j6 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j6)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2993a;
            l lVar = (l) atomicReferenceFieldUpdater.get(this);
            Object d6 = lVar.d();
            if (d6 != l.g) {
                return d6;
            }
            l c6 = lVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, lVar, c6) && atomicReferenceFieldUpdater.get(this) == lVar) {
            }
        }
    }
}
