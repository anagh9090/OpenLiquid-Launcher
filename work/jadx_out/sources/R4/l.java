package R4;

import B1.C0016f0;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class l {
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f2995f = AtomicLongFieldUpdater.newUpdater(l.class, "_state");
    public static final C0016f0 g = new C0016f0("REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a, reason: collision with root package name */
    public final int f2996a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2997b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2998c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceArray f2999d;

    public l(int i6, boolean z5) {
        this.f2996a = i6;
        this.f2997b = z5;
        int i7 = i6 - 1;
        this.f2998c = i7;
        this.f2999d = new AtomicReferenceArray(i6);
        if (i7 <= 1073741823) {
            if ((i6 & i7) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2995f;
            long j6 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j6) != 0) {
                if ((2305843009213693952L & j6) != 0) {
                    return 2;
                }
                return 1;
            }
            int i6 = (int) (1073741823 & j6);
            int i7 = (int) ((1152921503533105152L & j6) >> 30);
            int i8 = this.f2998c;
            if (((i7 + 2) & i8) != (i6 & i8)) {
                AtomicReferenceArray atomicReferenceArray = this.f2999d;
                if (!this.f2997b && atomicReferenceArray.get(i7 & i8) != null) {
                    int i9 = this.f2996a;
                    if (i9 < 1024 || ((i7 - i6) & 1073741823) > (i9 >> 1)) {
                        return 1;
                    }
                } else if (atomicLongFieldUpdater.compareAndSet(this, j6, ((-1152921503533105153L) & j6) | (((i7 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i7 & i8, runnable);
                    l lVar = this;
                    while ((atomicLongFieldUpdater.get(lVar) & 1152921504606846976L) != 0) {
                        lVar = lVar.c();
                        AtomicReferenceArray atomicReferenceArray2 = lVar.f2999d;
                        int i10 = lVar.f2998c & i7;
                        Object obj = atomicReferenceArray2.get(i10);
                        if ((obj instanceof k) && ((k) obj).f2994a == i7) {
                            atomicReferenceArray2.set(i10, runnable);
                        } else {
                            lVar = null;
                        }
                        if (lVar == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        do {
            atomicLongFieldUpdater = f2995f;
            j6 = atomicLongFieldUpdater.get(this);
            if ((j6 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j6) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, 2305843009213693952L | j6));
        return true;
    }

    public final l c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j6;
        l lVar;
        while (true) {
            atomicLongFieldUpdater = f2995f;
            j6 = atomicLongFieldUpdater.get(this);
            if ((j6 & 1152921504606846976L) != 0) {
                lVar = this;
                break;
            }
            long j7 = 1152921504606846976L | j6;
            lVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lVar, j6, j7)) {
                j6 = j7;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(this);
            if (lVar2 != null) {
                return lVar2;
            }
            l lVar3 = new l(lVar.f2996a * 2, lVar.f2997b);
            int i6 = (int) (1073741823 & j6);
            int i7 = (int) ((1152921503533105152L & j6) >> 30);
            while (true) {
                int i8 = lVar.f2998c;
                int i9 = i6 & i8;
                if (i9 == (i8 & i7)) {
                    break;
                }
                Object obj = lVar.f2999d.get(i9);
                if (obj == null) {
                    obj = new k(i6);
                }
                lVar3.f2999d.set(lVar3.f2998c & i6, obj);
                i6++;
            }
            atomicLongFieldUpdater.set(lVar3, (-1152921504606846977L) & j6);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, lVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        l lVar = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f2995f;
            long j6 = atomicLongFieldUpdater.get(lVar);
            if ((j6 & 1152921504606846976L) != 0) {
                return g;
            }
            int i6 = (int) (j6 & 1073741823);
            int i7 = lVar.f2998c;
            int i8 = ((int) ((1152921503533105152L & j6) >> 30)) & i7;
            int i9 = i7 & i6;
            if (i8 == i9) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = lVar.f2999d;
            Object obj = atomicReferenceArray.get(i9);
            boolean z5 = lVar.f2997b;
            if (obj == null) {
                if (z5) {
                    break;
                }
            } else {
                if (obj instanceof k) {
                    break;
                }
                long j7 = (i6 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(lVar, j6, (j6 & (-1073741824)) | j7)) {
                    atomicReferenceArray.set(i9, null);
                    return obj;
                }
                lVar = this;
                if (z5) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f2995f;
                        long j8 = atomicLongFieldUpdater2.get(lVar);
                        int i10 = (int) (j8 & 1073741823);
                        if ((j8 & 1152921504606846976L) != 0) {
                            lVar = lVar.c();
                        } else {
                            l lVar2 = lVar;
                            lVar = lVar2;
                            if (atomicLongFieldUpdater2.compareAndSet(lVar2, j8, (j8 & (-1073741824)) | j7)) {
                                lVar.f2999d.set(lVar.f2998c & i10, null);
                                lVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (lVar == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
