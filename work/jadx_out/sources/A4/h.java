package A4;

import I4.i;
import y4.InterfaceC2257c;

/* loaded from: classes.dex */
public abstract class h extends c implements I4.c {

    /* renamed from: n, reason: collision with root package name */
    public final int f173n;

    public h(InterfaceC2257c interfaceC2257c) {
        super(interfaceC2257c);
        this.f173n = 2;
    }

    @Override // I4.c
    public final int b() {
        return this.f173n;
    }

    @Override // A4.a
    public final String toString() {
        if (this.f164k == null) {
            I4.h.f1742a.getClass();
            String a6 = i.a(this);
            I4.d.d(a6, "renderLambdaToString(...)");
            return a6;
        }
        return super.toString();
    }
}
