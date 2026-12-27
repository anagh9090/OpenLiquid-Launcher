package S4;

import B1.C0016f0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: s, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3131s = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");
    private volatile int indexInArray;

    /* renamed from: k, reason: collision with root package name */
    public final l f3132k;

    /* renamed from: l, reason: collision with root package name */
    public final I4.g f3133l;

    /* renamed from: m, reason: collision with root package name */
    public int f3134m;

    /* renamed from: n, reason: collision with root package name */
    public long f3135n;
    private volatile Object nextParkedWorker;

    /* renamed from: o, reason: collision with root package name */
    public long f3136o;

    /* renamed from: p, reason: collision with root package name */
    public int f3137p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3138q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ b f3139r;
    private volatile int workerCtl;

    /* JADX WARN: Type inference failed for: r1v3, types: [I4.g, java.lang.Object] */
    public a(b bVar, int i6) {
        this.f3139r = bVar;
        setDaemon(true);
        this.f3132k = new l();
        this.f3133l = new Object();
        this.f3134m = 4;
        this.nextParkedWorker = b.f3143u;
        J4.a aVar = J4.e.f1799k;
        this.f3137p = J4.e.f1799k.a().nextInt();
        f(i6);
    }

    public final h a(boolean z5) {
        h e;
        h e4;
        b bVar;
        long j6;
        int i6 = this.f3134m;
        boolean z6 = true;
        h hVar = null;
        l lVar = this.f3132k;
        b bVar2 = this.f3139r;
        if (i6 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f3141s;
            do {
                bVar = this.f3139r;
                j6 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j6) >> 42)) == 0) {
                    lVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f3166b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 == null || hVar2.f3157l.f1772l != 1) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                            if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                break;
                            }
                        }
                        hVar = hVar2;
                    }
                    int i7 = l.f3168d.get(lVar);
                    int i8 = l.f3167c.get(lVar);
                    while (true) {
                        if (i7 == i8 || l.e.get(lVar) == 0) {
                            break;
                        }
                        i8--;
                        h b2 = lVar.b(i8, true);
                        if (b2 != null) {
                            hVar = b2;
                            break;
                        }
                    }
                    if (hVar == null) {
                        h hVar3 = (h) bVar2.f3149p.d();
                        if (hVar3 == null) {
                            return i(1);
                        }
                        return hVar3;
                    }
                    return hVar;
                }
            } while (!b.f3141s.compareAndSet(bVar, j6, j6 - 4398046511104L));
            this.f3134m = 1;
        }
        if (z5) {
            if (d(bVar2.f3144k * 2) != 0) {
                z6 = false;
            }
            if (z6 && (e4 = e()) != null) {
                return e4;
            }
            lVar.getClass();
            h hVar4 = (h) l.f3166b.getAndSet(lVar, null);
            if (hVar4 == null) {
                hVar4 = lVar.a();
            }
            if (hVar4 != null) {
                return hVar4;
            }
            if (!z6 && (e = e()) != null) {
                return e;
            }
        } else {
            h e6 = e();
            if (e6 != null) {
                return e6;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i6) {
        int i7 = this.f3137p;
        int i8 = i7 ^ (i7 << 13);
        int i9 = i8 ^ (i8 >> 17);
        int i10 = i9 ^ (i9 << 5);
        this.f3137p = i10;
        int i11 = i6 - 1;
        if ((i11 & i6) == 0) {
            return i10 & i11;
        }
        return (i10 & Integer.MAX_VALUE) % i6;
    }

    public final h e() {
        int d6 = d(2);
        b bVar = this.f3139r;
        if (d6 == 0) {
            h hVar = (h) bVar.f3148o.d();
            if (hVar != null) {
                return hVar;
            }
            return (h) bVar.f3149p.d();
        }
        h hVar2 = (h) bVar.f3149p.d();
        if (hVar2 != null) {
            return hVar2;
        }
        return (h) bVar.f3148o.d();
    }

    public final void f(int i6) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3139r.f3147n);
        sb.append("-worker-");
        if (i6 == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i6);
        }
        sb.append(valueOf);
        setName(sb.toString());
        this.indexInArray = i6;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i6) {
        int i7 = this.f3134m;
        boolean z5 = true;
        if (i7 != 1) {
            z5 = false;
        }
        if (z5) {
            b.f3141s.addAndGet(this.f3139r, 4398046511104L);
        }
        if (i7 != i6) {
            this.f3134m = i6;
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r7 = -2;
        r23 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h i(int i6) {
        int i7;
        boolean z5;
        long j6;
        h hVar;
        long j7;
        long j8;
        int i8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f3141s;
        b bVar = this.f3139r;
        int i9 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar2 = null;
        if (i9 < 2) {
            return null;
        }
        int d6 = d(i9);
        int i10 = 0;
        long j9 = Long.MAX_VALUE;
        while (i10 < i9) {
            int i11 = d6 + 1;
            if (i11 > i9) {
                i11 = 1;
            }
            a aVar = (a) bVar.f3150q.b(i11);
            if (aVar != null && aVar != this) {
                l lVar = aVar.f3132k;
                if (i6 == 3) {
                    hVar = lVar.a();
                    j6 = 0;
                } else {
                    lVar.getClass();
                    int i12 = l.f3168d.get(lVar);
                    int i13 = l.f3167c.get(lVar);
                    if (i6 == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    while (true) {
                        if (i12 != i13) {
                            j6 = 0;
                            if (!z5 || l.e.get(lVar) != 0) {
                                int i14 = i12 + 1;
                                hVar = lVar.b(i12, z5);
                                if (hVar != null) {
                                    break;
                                }
                                i12 = i14;
                            } else {
                                break;
                            }
                        } else {
                            j6 = 0;
                            break;
                        }
                    }
                    hVar = hVar2;
                }
                I4.g gVar = this.f3133l;
                if (hVar != null) {
                    gVar.f1741k = hVar;
                    i7 = i11;
                    j8 = -1;
                    j7 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f3166b;
                        h hVar3 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar3 == null) {
                            j7 = -1;
                            break;
                        }
                        j7 = -1;
                        if (hVar3.f3157l.f1772l == 1) {
                            i8 = 1;
                        } else {
                            i8 = 2;
                        }
                        if ((i8 & i6) == 0) {
                            break;
                        }
                        j.f3163f.getClass();
                        i7 = i11;
                        long nanoTime = System.nanoTime() - hVar3.f3156k;
                        long j10 = j.f3160b;
                        if (nanoTime < j10) {
                            j8 = j10 - nanoTime;
                            hVar2 = null;
                            break;
                        }
                        do {
                            hVar2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar3, null)) {
                                gVar.f1741k = hVar3;
                                j8 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(lVar) == hVar3);
                        i11 = i7;
                        hVar2 = null;
                    }
                }
                if (j8 == j7) {
                    h hVar4 = (h) gVar.f1741k;
                    gVar.f1741k = hVar2;
                    return hVar4;
                }
                if (j8 > j6) {
                    j9 = Math.min(j9, j8);
                }
            } else {
                i7 = i11;
            }
            i10++;
            d6 = i7;
            hVar2 = null;
        }
        if (j9 == Long.MAX_VALUE) {
            j9 = 0;
        }
        this.f3136o = j9;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        int i6;
        long j7;
        boolean z6;
        loop0: while (true) {
            boolean z7 = false;
            while (true) {
                b bVar = this.f3139r;
                bVar.getClass();
                if (b.f3142t.get(bVar) == 0 && this.f3134m != 5) {
                    h a6 = a(this.f3138q);
                    if (a6 != null) {
                        this.f3136o = 0L;
                        int i7 = a6.f3157l.f1772l;
                        this.f3135n = 0L;
                        if (this.f3134m == 3) {
                            this.f3134m = 2;
                        }
                        b bVar2 = this.f3139r;
                        if (i7 != 0 && h(2) && !bVar2.l() && !bVar2.j(b.f3141s.get(bVar2))) {
                            bVar2.l();
                        }
                        bVar2.getClass();
                        try {
                            a6.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i7 != 0) {
                            b.f3141s.addAndGet(bVar2, -2097152L);
                            if (this.f3134m != 5) {
                                this.f3134m = 4;
                            }
                        }
                    } else {
                        this.f3138q = false;
                        if (this.f3136o != 0) {
                            if (!z7) {
                                z7 = true;
                            } else {
                                h(3);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f3136o);
                                this.f3136o = 0L;
                                break;
                            }
                        } else {
                            Object obj = this.nextParkedWorker;
                            C0016f0 c0016f0 = b.f3143u;
                            if (obj != c0016f0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            long j8 = 2097151;
                            if (!z5) {
                                b bVar3 = this.f3139r;
                                bVar3.getClass();
                                if (this.nextParkedWorker == c0016f0) {
                                    do {
                                        atomicLongFieldUpdater = b.f3140r;
                                        j6 = atomicLongFieldUpdater.get(bVar3);
                                        i6 = this.indexInArray;
                                        this.nextParkedWorker = bVar3.f3150q.b((int) (j6 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(bVar3, j6, ((j6 + 2097152) & (-2097152)) | i6));
                                }
                            } else {
                                f3131s.set(this, -1);
                                while (this.nextParkedWorker != b.f3143u) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3131s;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        b bVar4 = this.f3139r;
                                        bVar4.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f3142t;
                                        if (atomicIntegerFieldUpdater2.get(bVar4) == 0 && this.f3134m != 5) {
                                            h(3);
                                            Thread.interrupted();
                                            if (this.f3135n == 0) {
                                                j7 = j8;
                                                this.f3135n = System.nanoTime() + this.f3139r.f3146m;
                                            } else {
                                                j7 = j8;
                                            }
                                            LockSupport.parkNanos(this.f3139r.f3146m);
                                            if (System.nanoTime() - this.f3135n >= 0) {
                                                this.f3135n = 0L;
                                                b bVar5 = this.f3139r;
                                                synchronized (bVar5.f3150q) {
                                                    try {
                                                        if (atomicIntegerFieldUpdater2.get(bVar5) != 0) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        if (!z6) {
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f3141s;
                                                            if (((int) (atomicLongFieldUpdater2.get(bVar5) & j7)) > bVar5.f3144k) {
                                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                    int i8 = this.indexInArray;
                                                                    f(0);
                                                                    bVar5.g(this, i8, 0);
                                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar5) & j7);
                                                                    if (andDecrement != i8) {
                                                                        Object b2 = bVar5.f3150q.b(andDecrement);
                                                                        I4.d.b(b2);
                                                                        a aVar = (a) b2;
                                                                        bVar5.f3150q.c(i8, aVar);
                                                                        aVar.f(i8);
                                                                        bVar5.g(aVar, andDecrement, i8);
                                                                    }
                                                                    bVar5.f3150q.c(andDecrement, null);
                                                                    this.f3134m = 5;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            j8 = j7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        h(5);
    }
}
