package P4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class P extends V {

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2602m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P() {
        super(true);
        C0100h c0100h;
        C0100h c0100h2;
        boolean z5 = true;
        u(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V.f2616l;
        InterfaceC0099g interfaceC0099g = (InterfaceC0099g) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0099g instanceof C0100h) {
            c0100h = (C0100h) interfaceC0099g;
        } else {
            c0100h = null;
        }
        if (c0100h != null) {
            V k5 = c0100h.k();
            while (!k5.q()) {
                InterfaceC0099g interfaceC0099g2 = (InterfaceC0099g) atomicReferenceFieldUpdater.get(k5);
                if (interfaceC0099g2 instanceof C0100h) {
                    c0100h2 = (C0100h) interfaceC0099g2;
                } else {
                    c0100h2 = null;
                }
                if (c0100h2 != null) {
                    k5 = c0100h2.k();
                }
            }
            this.f2602m = z5;
        }
        z5 = false;
        this.f2602m = z5;
    }

    @Override // P4.V
    public final boolean q() {
        return this.f2602m;
    }
}
