package S0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class e extends com.bumptech.glide.e {
    public final AtomicReferenceFieldUpdater e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3028f;
    public final AtomicReferenceFieldUpdater g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3029h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3030i;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.e = atomicReferenceFieldUpdater;
        this.f3028f = atomicReferenceFieldUpdater2;
        this.g = atomicReferenceFieldUpdater3;
        this.f3029h = atomicReferenceFieldUpdater4;
        this.f3030i = atomicReferenceFieldUpdater5;
    }

    @Override // com.bumptech.glide.e
    public final void O(h hVar, h hVar2) {
        this.f3028f.lazySet(hVar, hVar2);
    }

    @Override // com.bumptech.glide.e
    public final void P(h hVar, Thread thread) {
        this.e.lazySet(hVar, thread);
    }

    @Override // com.bumptech.glide.e
    public final boolean b(i iVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3029h;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == dVar);
        return false;
    }

    @Override // com.bumptech.glide.e
    public final boolean c(i iVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3030i;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == obj);
        return false;
    }

    @Override // com.bumptech.glide.e
    public final boolean d(i iVar, h hVar, h hVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.g;
            if (atomicReferenceFieldUpdater.compareAndSet(iVar, hVar, hVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(iVar) == hVar);
        return false;
    }
}
