package P4;

import B1.C0016f0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import y4.InterfaceC2257c;

/* renamed from: P4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0098f extends O {

    /* renamed from: o, reason: collision with root package name */
    public final C0096d f2630o;

    public C0098f(C0096d c0096d) {
        this.f2630o = c0096d;
    }

    @Override // H4.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        l((Throwable) obj);
        return v4.f.f24398b;
    }

    @Override // P4.Q
    public final void l(Throwable th) {
        V k5 = k();
        C0096d c0096d = this.f2630o;
        c0096d.getClass();
        CancellationException o5 = k5.o();
        if (c0096d.p()) {
            InterfaceC2257c interfaceC2257c = c0096d.f2626n;
            I4.d.c(interfaceC2257c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            R4.f fVar = (R4.f) interfaceC2257c;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R4.f.f2973r;
                Object obj = atomicReferenceFieldUpdater.get(fVar);
                C0016f0 c0016f0 = R4.a.f2967c;
                if (I4.d.a(obj, c0016f0)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, c0016f0, o5)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != c0016f0) {
                            break;
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
            }
        }
        c0096d.j(o5);
        if (!c0096d.p()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0096d.f2625r;
            A a6 = (A) atomicReferenceFieldUpdater2.get(c0096d);
            if (a6 != null) {
                a6.b();
                atomicReferenceFieldUpdater2.set(c0096d, X.f2617k);
            }
        }
    }
}
