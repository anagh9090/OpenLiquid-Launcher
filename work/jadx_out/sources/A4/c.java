package A4;

import P4.A;
import P4.C0096d;
import P4.X;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import y4.C2258d;
import y4.InterfaceC2257c;
import y4.InterfaceC2260f;

/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: l, reason: collision with root package name */
    public final y4.h f166l;

    /* renamed from: m, reason: collision with root package name */
    public transient InterfaceC2257c f167m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        y4.h hVar;
        if (interfaceC2257c != null) {
            hVar = interfaceC2257c.getContext();
        } else {
            hVar = null;
        }
        this.f166l = hVar;
    }

    @Override // A4.a
    public final void g() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0096d c0096d;
        InterfaceC2257c interfaceC2257c = this.f167m;
        if (interfaceC2257c != null && interfaceC2257c != this) {
            y4.h hVar = this.f166l;
            I4.d.b(hVar);
            InterfaceC2260f j6 = hVar.j(C2258d.f25138k);
            I4.d.b(j6);
            R4.f fVar = (R4.f) interfaceC2257c;
            do {
                atomicReferenceFieldUpdater = R4.f.f2973r;
            } while (atomicReferenceFieldUpdater.get(fVar) == R4.a.f2967c);
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            if (obj instanceof C0096d) {
                c0096d = (C0096d) obj;
            } else {
                c0096d = null;
            }
            if (c0096d != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0096d.f2625r;
                A a6 = (A) atomicReferenceFieldUpdater2.get(c0096d);
                if (a6 != null) {
                    a6.b();
                    atomicReferenceFieldUpdater2.set(c0096d, X.f2617k);
                }
            }
        }
        this.f167m = b.f165k;
    }

    @Override // y4.InterfaceC2257c
    public final y4.h getContext() {
        y4.h hVar = this.f166l;
        I4.d.b(hVar);
        return hVar;
    }
}
