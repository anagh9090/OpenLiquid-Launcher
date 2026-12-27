package S4;

import B1.C0016f0;
import J0.n;
import P4.AbstractC0111t;
import R4.p;
import com.google.android.gms.internal.ads.Up;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class b implements Executor, Closeable, AutoCloseable {

    /* renamed from: r, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f3140r = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* renamed from: s, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f3141s = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* renamed from: t, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3142t = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* renamed from: u, reason: collision with root package name */
    public static final C0016f0 f3143u = new C0016f0("NOT_IN_STACK");
    private volatile int _isTerminated;
    private volatile long controlState;

    /* renamed from: k, reason: collision with root package name */
    public final int f3144k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3145l;

    /* renamed from: m, reason: collision with root package name */
    public final long f3146m;

    /* renamed from: n, reason: collision with root package name */
    public final String f3147n;

    /* renamed from: o, reason: collision with root package name */
    public final e f3148o;

    /* renamed from: p, reason: collision with root package name */
    public final e f3149p;
    private volatile long parkedWorkersStack;

    /* renamed from: q, reason: collision with root package name */
    public final p f3150q;

    /* JADX WARN: Type inference failed for: r4v10, types: [R4.j, S4.e] */
    /* JADX WARN: Type inference failed for: r4v9, types: [R4.j, S4.e] */
    public b(int i6, int i7, long j6, String str) {
        this.f3144k = i6;
        this.f3145l = i7;
        this.f3146m = j6;
        this.f3147n = str;
        if (i6 >= 1) {
            if (i7 >= i6) {
                if (i7 <= 2097150) {
                    if (j6 > 0) {
                        this.f3148o = new R4.j();
                        this.f3149p = new R4.j();
                        this.f3150q = new p((i6 + 1) * 2);
                        this.controlState = i6 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j6 + " must be positive").toString());
                }
                throw new IllegalArgumentException(AbstractC1854a.n(i7, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(Up.i(i7, i6, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        throw new IllegalArgumentException(AbstractC1854a.n(i6, "Core pool size ", " should be at least 1").toString());
    }

    public final int a() {
        boolean z5;
        synchronized (this.f3150q) {
            try {
                if (f3142t.get(this) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f3141s;
                long j6 = atomicLongFieldUpdater.get(this);
                int i6 = (int) (j6 & 2097151);
                int i7 = i6 - ((int) ((j6 & 4398044413952L) >> 21));
                if (i7 < 0) {
                    i7 = 0;
                }
                if (i7 >= this.f3144k) {
                    return 0;
                }
                if (i6 >= this.f3145l) {
                    return 0;
                }
                int i8 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i8 > 0 && this.f3150q.b(i8) == null) {
                    a aVar = new a(this, i8);
                    this.f3150q.c(i8, aVar);
                    if (i8 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i9 = i7 + 1;
                        aVar.start();
                        return i9;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Runnable runnable, n nVar) {
        h iVar;
        boolean z5;
        long j6;
        a aVar;
        boolean a6;
        int i6;
        AtomicReferenceArray atomicReferenceArray;
        j.f3163f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.f3156k = nanoTime;
            iVar.f3157l = nVar;
        } else {
            iVar = new i(runnable, nanoTime, nVar);
        }
        if (iVar.f3157l.f1772l == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3141s;
        if (z5) {
            j6 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j6 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar = (a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !I4.d.a(aVar.f3139r, this)) {
            aVar = null;
        }
        if (aVar != null && (i6 = aVar.f3134m) != 5 && (iVar.f3157l.f1772l != 0 || i6 != 2)) {
            aVar.f3138q = true;
            l lVar = aVar.f3132k;
            lVar.getClass();
            iVar = (h) l.f3166b.getAndSet(lVar, iVar);
            if (iVar == null) {
                iVar = null;
            } else {
                lVar.getClass();
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l.f3167c;
                if (atomicIntegerFieldUpdater.get(lVar) - l.f3168d.get(lVar) != 127) {
                    if (iVar.f3157l.f1772l == 1) {
                        l.e.incrementAndGet(lVar);
                    }
                    int i7 = atomicIntegerFieldUpdater.get(lVar) & 127;
                    while (true) {
                        atomicReferenceArray = lVar.f3169a;
                        if (atomicReferenceArray.get(i7) == null) {
                            break;
                        } else {
                            Thread.yield();
                        }
                    }
                    atomicReferenceArray.lazySet(i7, iVar);
                    atomicIntegerFieldUpdater.incrementAndGet(lVar);
                    iVar = null;
                }
            }
        }
        if (iVar != null) {
            if (iVar.f3157l.f1772l == 1) {
                a6 = this.f3149p.a(iVar);
            } else {
                a6 = this.f3148o.a(iVar);
            }
            if (!a6) {
                throw new RejectedExecutionException(Up.q(new StringBuilder(), this.f3147n, " was terminated"));
            }
        }
        if (z5) {
            if (!l() && !j(j6)) {
                l();
                return;
            }
            return;
        }
        if (l() || j(atomicLongFieldUpdater.get(this))) {
            return;
        }
        l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        a aVar;
        int i6;
        h hVar;
        if (!f3142t.compareAndSet(this, 0, 1)) {
            return;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar = (a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !I4.d.a(aVar.f3139r, this)) {
            aVar = null;
        }
        synchronized (this.f3150q) {
            i6 = (int) (f3141s.get(this) & 2097151);
        }
        if (1 <= i6) {
            int i7 = 1;
            while (true) {
                Object b2 = this.f3150q.b(i7);
                I4.d.b(b2);
                a aVar2 = (a) b2;
                if (aVar2 != aVar) {
                    while (aVar2.isAlive()) {
                        LockSupport.unpark(aVar2);
                        aVar2.join(10000L);
                    }
                    l lVar = aVar2.f3132k;
                    e eVar = this.f3149p;
                    lVar.getClass();
                    h hVar2 = (h) l.f3166b.getAndSet(lVar, null);
                    if (hVar2 != null) {
                        eVar.a(hVar2);
                    }
                    while (true) {
                        h a6 = lVar.a();
                        if (a6 == null) {
                            break;
                        } else {
                            eVar.a(a6);
                        }
                    }
                }
                if (i7 == i6) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f3149p.b();
        this.f3148o.b();
        while (true) {
            if (aVar != null) {
                hVar = aVar.a(true);
            }
            hVar = (h) this.f3148o.d();
            if (hVar == null && (hVar = (h) this.f3149p.d()) == null) {
                break;
            }
            try {
                hVar.run();
            } catch (Throwable th) {
                Thread currentThread2 = Thread.currentThread();
                currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
            }
        }
        if (aVar != null) {
            aVar.h(5);
        }
        f3140r.set(this, 0L);
        f3141s.set(this, 0L);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(runnable, j.g);
    }

    public final void g(a aVar, int i6, int i7) {
        while (true) {
            long j6 = f3140r.get(this);
            int i8 = (int) (2097151 & j6);
            long j7 = (2097152 + j6) & (-2097152);
            if (i8 == i6) {
                if (i7 == 0) {
                    Object c6 = aVar.c();
                    while (true) {
                        if (c6 == f3143u) {
                            i8 = -1;
                            break;
                        }
                        if (c6 == null) {
                            i8 = 0;
                            break;
                        }
                        a aVar2 = (a) c6;
                        i8 = aVar2.b();
                        if (i8 != 0) {
                            break;
                        } else {
                            c6 = aVar2.c();
                        }
                    }
                } else {
                    i8 = i7;
                }
            }
            if (i8 >= 0) {
                if (f3140r.compareAndSet(this, j6, j7 | i8)) {
                    return;
                }
            }
        }
    }

    public final boolean j(long j6) {
        int i6 = ((int) (2097151 & j6)) - ((int) ((j6 & 4398044413952L) >> 21));
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = this.f3144k;
        if (i6 < i7) {
            int a6 = a();
            if (a6 == 1 && i7 > 1) {
                a();
            }
            if (a6 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        C0016f0 c0016f0;
        int i6;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3140r;
            long j6 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f3150q.b((int) (2097151 & j6));
            if (aVar == null) {
                aVar = null;
            } else {
                long j7 = (2097152 + j6) & (-2097152);
                Object c6 = aVar.c();
                while (true) {
                    c0016f0 = f3143u;
                    if (c6 == c0016f0) {
                        i6 = -1;
                        break;
                    }
                    if (c6 == null) {
                        i6 = 0;
                        break;
                    }
                    a aVar2 = (a) c6;
                    i6 = aVar2.b();
                    if (i6 != 0) {
                        break;
                    }
                    c6 = aVar2.c();
                }
                if (i6 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j6, j7 | i6)) {
                    aVar.g(c0016f0);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f3131s.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        int i6;
        ArrayList arrayList = new ArrayList();
        p pVar = this.f3150q;
        int a6 = pVar.a();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i12 < a6; i12++) {
            a aVar = (a) pVar.b(i12);
            if (aVar != null) {
                l lVar = aVar.f3132k;
                lVar.getClass();
                if (l.f3166b.get(lVar) != null) {
                    i6 = (l.f3167c.get(lVar) - l.f3168d.get(lVar)) + 1;
                } else {
                    i6 = l.f3167c.get(lVar) - l.f3168d.get(lVar);
                }
                int a7 = u.f.a(aVar.f3134m);
                if (a7 != 0) {
                    if (a7 != 1) {
                        if (a7 != 2) {
                            if (a7 != 3) {
                                if (a7 == 4) {
                                    i11++;
                                }
                            } else {
                                i10++;
                                if (i6 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i6);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i9++;
                        }
                    } else {
                        i8++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i6);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i7++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i6);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j6 = f3141s.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f3147n);
        sb4.append('@');
        sb4.append(AbstractC0111t.c(this));
        sb4.append("[Pool Size {core = ");
        int i13 = this.f3144k;
        sb4.append(i13);
        sb4.append(", max = ");
        sb4.append(this.f3145l);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i7);
        sb4.append(", blocking = ");
        sb4.append(i8);
        sb4.append(", parked = ");
        sb4.append(i9);
        sb4.append(", dormant = ");
        sb4.append(i10);
        sb4.append(", terminated = ");
        sb4.append(i11);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f3148o.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f3149p.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j6));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j6) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i13 - ((int) ((j6 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
