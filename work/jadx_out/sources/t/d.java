package t;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class d extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24078o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24079p;

    /* renamed from: q, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24080q;

    /* renamed from: r, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24081r;

    /* renamed from: s, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f24082s;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f24078o = atomicReferenceFieldUpdater;
        this.f24079p = atomicReferenceFieldUpdater2;
        this.f24080q = atomicReferenceFieldUpdater3;
        this.f24081r = atomicReferenceFieldUpdater4;
        this.f24082s = atomicReferenceFieldUpdater5;
    }

    @Override // c2.a
    public final void W(f fVar, f fVar2) {
        this.f24079p.lazySet(fVar, fVar2);
    }

    @Override // c2.a
    public final void X(f fVar, Thread thread) {
        this.f24078o.lazySet(fVar, thread);
    }

    @Override // c2.a
    public final boolean e(g gVar, c cVar, c cVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24081r;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, cVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    @Override // c2.a
    public final boolean f(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24082s;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // c2.a
    public final boolean g(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f24080q;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }
}
