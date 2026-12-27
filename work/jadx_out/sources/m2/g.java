package m2;

import r2.InterfaceC2092a;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements InterfaceC2092a {

    /* renamed from: k, reason: collision with root package name */
    public final r2.g f22685k;

    public /* synthetic */ g(r2.g gVar) {
        this.f22685k = gVar;
    }

    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        boolean f6 = lVar.f();
        r2.g gVar = this.f22685k;
        r2.l lVar2 = gVar.f23886a;
        if (!f6) {
            if (lVar.c() != null) {
                Exception c6 = lVar.c();
                if (c6 != null) {
                    gVar.a(c6);
                }
            } else {
                lVar2.j(null);
            }
        }
        return lVar2;
    }
}
