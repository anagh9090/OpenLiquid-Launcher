package P4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class Q extends R4.i implements A, H, H4.l {

    /* renamed from: n, reason: collision with root package name */
    public V f2603n;

    @Override // P4.H
    public final boolean a() {
        return true;
    }

    @Override // P4.A
    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        V k5 = k();
        while (true) {
            Object s4 = k5.s();
            if (s4 instanceof Q) {
                if (s4 == this) {
                    B b2 = AbstractC0111t.f2652h;
                    do {
                        atomicReferenceFieldUpdater2 = V.f2615k;
                        if (atomicReferenceFieldUpdater2.compareAndSet(k5, s4, b2)) {
                            return;
                        }
                    } while (atomicReferenceFieldUpdater2.get(k5) == s4);
                } else {
                    return;
                }
            } else {
                if (!(s4 instanceof H) || ((H) s4).e() == null) {
                    return;
                }
                while (true) {
                    Object h6 = h();
                    if (h6 instanceof R4.o) {
                        R4.i iVar = ((R4.o) h6).f3001a;
                        return;
                    }
                    if (h6 == this) {
                        return;
                    }
                    I4.d.c(h6, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    R4.i iVar2 = (R4.i) h6;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = R4.i.f2992m;
                    R4.o oVar = (R4.o) atomicReferenceFieldUpdater3.get(iVar2);
                    if (oVar == null) {
                        oVar = new R4.o(iVar2);
                        atomicReferenceFieldUpdater3.lazySet(iVar2, oVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = R4.i.f2990k;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, h6, oVar)) {
                            iVar2.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == h6);
                }
            }
        }
    }

    @Override // P4.H
    public final W e() {
        return null;
    }

    public final V k() {
        V v5 = this.f2603n;
        if (v5 != null) {
            return v5;
        }
        I4.d.i("job");
        throw null;
    }

    public abstract void l(Throwable th);

    @Override // R4.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0111t.c(this) + "[job@" + AbstractC0111t.c(k()) + ']';
    }
}
