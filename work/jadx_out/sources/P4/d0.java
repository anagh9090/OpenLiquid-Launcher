package P4;

import y4.InterfaceC2260f;
import y4.InterfaceC2261g;

/* loaded from: classes.dex */
public final class d0 implements InterfaceC2260f, InterfaceC2261g {

    /* renamed from: k, reason: collision with root package name */
    public static final d0 f2628k = new Object();

    @Override // y4.h
    public final y4.h g(y4.h hVar) {
        return c2.a.U(this, hVar);
    }

    @Override // y4.h
    public final InterfaceC2260f j(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        if (I4.d.a(this, interfaceC2261g)) {
            return this;
        }
        return null;
    }

    @Override // y4.h
    public final Object l(Object obj, H4.p pVar) {
        return pVar.e(obj, this);
    }

    @Override // y4.h
    public final y4.h p(InterfaceC2261g interfaceC2261g) {
        return c2.a.R(this, interfaceC2261g);
    }

    @Override // y4.InterfaceC2260f
    public final InterfaceC2261g getKey() {
        return this;
    }
}
