package P4;

import B1.C0016f0;
import y4.InterfaceC2257c;

/* renamed from: P4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0093a extends V implements InterfaceC2257c, r {

    /* renamed from: m, reason: collision with root package name */
    public final y4.h f2618m;

    public AbstractC0093a(y4.h hVar, boolean z5) {
        super(z5);
        u((M) hVar.j(C0109q.f2646l));
        this.f2618m = hVar.g(this);
    }

    @Override // y4.InterfaceC2257c
    public final void d(Object obj) {
        Object C2;
        C0102j c0102j;
        Throwable a6 = v4.d.a(obj);
        if (a6 != null) {
            obj = new C0102j(a6, false);
        }
        do {
            C2 = C(s(), obj);
            if (C2 == AbstractC0111t.f2648b) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0102j) {
                    c0102j = (C0102j) obj;
                } else {
                    c0102j = null;
                }
                if (c0102j != null) {
                    th = c0102j.f2637a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (C2 == AbstractC0111t.f2650d);
        C0016f0 c0016f0 = AbstractC0111t.f2649c;
    }

    @Override // y4.InterfaceC2257c
    public final y4.h getContext() {
        return this.f2618m;
    }

    @Override // P4.V
    public final String i() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // P4.V
    public final void t(C0104l c0104l) {
        AbstractC0111t.d(this.f2618m, c0104l);
    }

    @Override // P4.V
    public final void y(Object obj) {
        if (obj instanceof C0102j) {
            C0102j c0102j = (C0102j) obj;
            Throwable th = c0102j.f2637a;
            c0102j.getClass();
            C0102j.f2636b.get(c0102j);
        }
    }
}
