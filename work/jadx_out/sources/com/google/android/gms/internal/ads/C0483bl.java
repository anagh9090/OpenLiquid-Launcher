package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;

/* renamed from: com.google.android.gms.internal.ads.bl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0483bl implements InterfaceC0828ji, Vh, Hh, Oh, InterfaceC0005a, InterfaceC1399wi {

    /* renamed from: k, reason: collision with root package name */
    public final C1073p6 f11500k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11501l = false;

    public C0483bl(C1073p6 c1073p6, C0924lq c0924lq) {
        this.f11500k = c1073p6;
        c1073p6.b(2);
        if (c0924lq != null) {
            c1073p6.b(1101);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void U(T6 t6) {
        C1073p6 c1073p6 = this.f11500k;
        synchronized (c1073p6) {
            if (c1073p6.f13515c) {
                try {
                    c1073p6.f13514b.f(t6);
                } catch (NullPointerException e) {
                    A1.r.f67A.g.i("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.f11500k.b(1102);
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        this.f11500k.b(3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void g() {
        this.f11500k.b(1109);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        this.f11500k.a(new C0922lo(29, eq));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void l(boolean z5) {
        int i6;
        if (true != z5) {
            i6 = 1108;
        } else {
            i6 = 1107;
        }
        this.f11500k.b(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void n0(boolean z5) {
        int i6;
        if (true != z5) {
            i6 = 1106;
        } else {
            i6 = 1105;
        }
        this.f11500k.b(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void r0(T6 t6) {
        C1073p6 c1073p6 = this.f11500k;
        synchronized (c1073p6) {
            if (c1073p6.f13515c) {
                try {
                    c1073p6.f13514b.f(t6);
                } catch (NullPointerException e) {
                    A1.r.f67A.g.i("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.f11500k.b(1103);
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final synchronized void s() {
        this.f11500k.b(6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void s0(T6 t6) {
        C1073p6 c1073p6 = this.f11500k;
        synchronized (c1073p6) {
            if (c1073p6.f13515c) {
                try {
                    c1073p6.f13514b.f(t6);
                } catch (NullPointerException e) {
                    A1.r.f67A.g.i("AdMobClearcutLogger.modify", e);
                }
            }
        }
        this.f11500k.b(1104);
    }

    @Override // B1.InterfaceC0005a
    public final synchronized void y() {
        if (!this.f11501l) {
            this.f11500k.b(7);
            this.f11501l = true;
        } else {
            this.f11500k.b(8);
        }
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        int i6 = a02.f289k;
        C1073p6 c1073p6 = this.f11500k;
        switch (i6) {
            case 1:
                c1073p6.b(101);
                return;
            case 2:
                c1073p6.b(102);
                return;
            case 3:
                c1073p6.b(5);
                return;
            case 4:
                c1073p6.b(103);
                return;
            case 5:
                c1073p6.b(104);
                return;
            case 6:
                c1073p6.b(105);
                return;
            case 7:
                c1073p6.b(106);
                return;
            default:
                c1073p6.b(4);
                return;
        }
    }
}
