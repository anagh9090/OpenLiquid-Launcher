package P4;

import B1.C0016f0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w4.C2209f;

/* loaded from: classes.dex */
public abstract class D extends E implements InterfaceC0115x {

    /* renamed from: p, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2589p = AtomicReferenceFieldUpdater.newUpdater(D.class, Object.class, "_queue");

    /* renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2590q = AtomicReferenceFieldUpdater.newUpdater(D.class, Object.class, "_delayed");

    /* renamed from: r, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2591r = AtomicIntegerFieldUpdater.newUpdater(D.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        r6 = A();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (java.lang.Thread.currentThread() == r6) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        java.util.concurrent.locks.LockSupport.unpark(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D(Runnable runnable) {
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2589p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f2591r.get(this) != 0) {
                break;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            }
            if (obj instanceof R4.l) {
                R4.l lVar = (R4.l) obj;
                int a6 = lVar.a(runnable);
                if (a6 == 0) {
                    break;
                }
                if (a6 != 1) {
                    if (a6 == 2) {
                        break;
                    }
                } else {
                    R4.l c6 = lVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                }
            } else {
                if (obj != AbstractC0111t.f2647a) {
                    R4.l lVar2 = new R4.l(8, true);
                    lVar2.a((Runnable) obj);
                    lVar2.a(runnable);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        RunnableC0112u.f2653s.D(runnable);
    }

    public final long E() {
        long j6;
        C2209f c2209f = this.f2594o;
        if (c2209f == null || c2209f.isEmpty()) {
            j6 = Long.MAX_VALUE;
        } else {
            j6 = 0;
        }
        if (j6 != 0) {
            Object obj = f2589p.get(this);
            if (obj != null) {
                if (obj instanceof R4.l) {
                    long j7 = R4.l.f2995f.get((R4.l) obj);
                    if (((int) (1073741823 & j7)) != ((int) ((j7 & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (obj == AbstractC0111t.f2647a) {
                    return Long.MAX_VALUE;
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public final boolean F() {
        boolean z5;
        C2209f c2209f = this.f2594o;
        if (c2209f != null) {
            z5 = c2209f.isEmpty();
        } else {
            z5 = true;
        }
        if (z5) {
            Object obj = f2589p.get(this);
            if (obj != null) {
                if (obj instanceof R4.l) {
                    long j6 = R4.l.f2995f.get((R4.l) obj);
                    if (((int) (1073741823 & j6)) == ((int) ((j6 & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                }
                if (obj == AbstractC0111t.f2647a) {
                }
            }
            return true;
        }
        return false;
    }

    public final long G() {
        Runnable runnable;
        if (C()) {
            return 0L;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2589p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            runnable = null;
            if (obj == null) {
                break;
            }
            if (obj instanceof R4.l) {
                R4.l lVar = (R4.l) obj;
                Object d6 = lVar.d();
                if (d6 != R4.l.g) {
                    runnable = (Runnable) d6;
                    break;
                }
                R4.l c6 = lVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c6) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == AbstractC0111t.f2647a) {
                    break;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                runnable = (Runnable) obj;
                break loop0;
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        return E();
    }

    @Override // P4.AbstractC0108p
    public final void c(y4.h hVar, Runnable runnable) {
        D(runnable);
    }

    @Override // P4.E
    public void shutdown() {
        b0.f2620a.set(null);
        f2591r.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2589p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            C0016f0 c0016f0 = AbstractC0111t.f2647a;
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0016f0)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else {
                if (obj instanceof R4.l) {
                    ((R4.l) obj).b();
                    break;
                }
                if (obj != c0016f0) {
                    R4.l lVar = new R4.l(8, true);
                    lVar.a((Runnable) obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, lVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        do {
        } while (G() <= 0);
        System.nanoTime();
    }
}
