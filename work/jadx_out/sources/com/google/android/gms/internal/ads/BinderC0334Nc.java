package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Nc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0334Nc extends AbstractBinderC0310Jc {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9456k;

    /* renamed from: l, reason: collision with root package name */
    public final u1.p f9457l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f9458m;

    public /* synthetic */ BinderC0334Nc(u1.p pVar, Object obj, int i6) {
        this.f9456k = i6;
        this.f9457l = pVar;
        this.f9458m = obj;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void D(int i6) {
        int i7 = this.f9456k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void h() {
        C0358Rc c0358Rc;
        switch (this.f9456k) {
            case 0:
                Rl rl = (Rl) this.f9457l;
                if (rl != null) {
                    rl.f((C0328Mc) this.f9458m);
                    return;
                }
                return;
            default:
                Rl rl2 = (Rl) this.f9457l;
                if (rl2 != null && (c0358Rc = (C0358Rc) this.f9458m) != null) {
                    rl2.f(c0358Rc);
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void q(B1.A0 a02) {
        switch (this.f9456k) {
            case 0:
                Rl rl = (Rl) this.f9457l;
                if (rl != null) {
                    rl.c(a02.c());
                    return;
                }
                return;
            default:
                Rl rl2 = (Rl) this.f9457l;
                if (rl2 != null) {
                    rl2.c(a02.c());
                    return;
                }
                return;
        }
    }

    private final void G3(int i6) {
    }

    private final void H3(int i6) {
    }
}
