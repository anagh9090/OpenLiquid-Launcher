package P4;

import java.util.concurrent.CancellationException;

/* renamed from: P4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0100h extends O implements InterfaceC0099g {

    /* renamed from: o, reason: collision with root package name */
    public final V f2631o;

    public C0100h(V v5) {
        this.f2631o = v5;
    }

    @Override // H4.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        l((Throwable) obj);
        return v4.f.f24398b;
    }

    @Override // P4.InterfaceC0099g
    public final boolean d(Throwable th) {
        V k5 = k();
        if (!(th instanceof CancellationException)) {
            if (k5.f(th) && k5.q()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // P4.Q
    public final void l(Throwable th) {
        this.f2631o.f(k());
    }
}
