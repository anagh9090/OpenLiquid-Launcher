package h5;

import java.util.concurrent.Executor;

/* renamed from: h5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1807k implements InterfaceC1799c {

    /* renamed from: k, reason: collision with root package name */
    public final Executor f21780k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC1799c f21781l;

    public C1807k(Executor executor, InterfaceC1799c interfaceC1799c) {
        this.f21780k = executor;
        this.f21781l = interfaceC1799c;
    }

    @Override // h5.InterfaceC1799c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1799c clone() {
        return new C1807k(this.f21780k, this.f21781l.clone());
    }

    @Override // h5.InterfaceC1799c
    public final void cancel() {
        this.f21781l.cancel();
    }

    @Override // h5.InterfaceC1799c
    public final void g(InterfaceC1802f interfaceC1802f) {
        this.f21781l.g(new g2.g(this, interfaceC1802f, 22, false));
    }

    @Override // h5.InterfaceC1799c
    public final M j() {
        return this.f21781l.j();
    }

    @Override // h5.InterfaceC1799c
    public final T4.B l() {
        return this.f21781l.l();
    }

    @Override // h5.InterfaceC1799c
    public final boolean p() {
        return this.f21781l.p();
    }
}
