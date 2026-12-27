package h4;

import java.util.concurrent.atomic.AtomicReference;
import k4.EnumC1870a;

/* renamed from: h4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1796c extends AtomicReference implements InterfaceC1795b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21693k = 1;

    public /* synthetic */ C1796c() {
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        Object andSet;
        switch (this.f21693k) {
            case 0:
                if (get() != null && (andSet = getAndSet(null)) != null) {
                    ((Runnable) andSet).run();
                    return;
                }
                return;
            default:
                EnumC1870a.a(this);
                return;
        }
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        switch (this.f21693k) {
            case 0:
                if (get() == null) {
                    return true;
                }
                return false;
            default:
                return EnumC1870a.c((InterfaceC1795b) get());
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.f21693k) {
            case 0:
                return "RunnableDisposable(disposed=" + e() + ", " + get() + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C1796c(Object obj) {
        super(obj);
    }
}
