package y4;

import H4.p;

/* renamed from: y4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2255a implements InterfaceC2260f {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC2261g f25135k;

    public AbstractC2255a(InterfaceC2261g interfaceC2261g) {
        this.f25135k = interfaceC2261g;
    }

    @Override // y4.h
    public final /* bridge */ h g(h hVar) {
        return c2.a.U(this, hVar);
    }

    @Override // y4.InterfaceC2260f
    public final InterfaceC2261g getKey() {
        return this.f25135k;
    }

    @Override // y4.h
    public InterfaceC2260f j(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        if (I4.d.a(getKey(), interfaceC2261g)) {
            return this;
        }
        return null;
    }

    @Override // y4.h
    public final Object l(Object obj, p pVar) {
        return pVar.e(obj, this);
    }

    @Override // y4.h
    public /* bridge */ h p(InterfaceC2261g interfaceC2261g) {
        return c2.a.R(this, interfaceC2261g);
    }
}
