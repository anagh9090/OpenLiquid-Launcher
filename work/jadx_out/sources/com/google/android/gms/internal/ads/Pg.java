package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Pg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9735a;

    /* renamed from: b, reason: collision with root package name */
    public final C1049oj f9736b;

    public /* synthetic */ Pg(C1049oj c1049oj, int i6) {
        this.f9735a = i6;
        this.f9736b = c1049oj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Oi oi;
        switch (this.f9735a) {
            case 0:
                C1223si c1223si = (C1223si) this.f9736b.f13420m;
                if (c1223si != null) {
                    oi = new Oi(c1223si, AbstractC0257Bd.f7313f);
                } else {
                    oi = new Oi(new Object(), AbstractC0257Bd.f7313f);
                }
                return oi;
            case 1:
                return (C1223si) this.f9736b.f13420m;
            default:
                return (C0742hi) this.f9736b.f13419l;
        }
    }
}
