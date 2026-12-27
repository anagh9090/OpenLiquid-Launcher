package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Kg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9083a;

    /* renamed from: b, reason: collision with root package name */
    public final C0339Ob f9084b;

    public /* synthetic */ Kg(C0339Ob c0339Ob, int i6) {
        this.f9083a = i6;
        this.f9084b = c0339Ob;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f9083a) {
            case 0:
                return (RunnableC1022o) this.f9084b.f9614m;
            default:
                W8 w8 = (W8) this.f9084b.f9613l;
                Ct.C(w8);
                return w8;
        }
    }
}
