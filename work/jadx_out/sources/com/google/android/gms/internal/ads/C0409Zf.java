package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.Zf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0409Zf implements Ph {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11208k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11209l;

    public /* synthetic */ C0409Zf(int i6, Object obj) {
        this.f11208k = i6;
        this.f11209l = obj;
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void B(Context context) {
        switch (this.f11208k) {
            case 0:
                try {
                    try {
                        ((Rq) this.f11209l).f10023a.n();
                        return;
                    } catch (Throwable th) {
                        throw new Exception(th);
                    }
                } catch (Kq unused) {
                    E1.k.j(5);
                    return;
                }
            default:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f11209l;
                if (interfaceC0306Ie != null) {
                    interfaceC0306Ie.destroy();
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void U(Context context) {
        switch (this.f11208k) {
            case 0:
                InterfaceC0261Ca interfaceC0261Ca = ((Rq) this.f11209l).f10023a;
                try {
                    try {
                        interfaceC0261Ca.L();
                        if (context != null) {
                            try {
                                interfaceC0261Ca.R0(new d2.b(context));
                                return;
                            } catch (Throwable th) {
                                throw new Exception(th);
                            }
                        }
                        return;
                    } finally {
                        Exception exc = new Exception(th);
                    }
                } catch (Kq unused) {
                    E1.k.j(5);
                    return;
                }
            default:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f11209l;
                if (interfaceC0306Ie != null) {
                    interfaceC0306Ie.onResume();
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ph
    public final void l(Context context) {
        switch (this.f11208k) {
            case 0:
                try {
                    try {
                        ((Rq) this.f11209l).f10023a.n1();
                        return;
                    } catch (Throwable th) {
                        throw new Exception(th);
                    }
                } catch (Kq unused) {
                    E1.k.j(5);
                    return;
                }
            default:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f11209l;
                if (interfaceC0306Ie != null) {
                    interfaceC0306Ie.onPause();
                    return;
                }
                return;
        }
    }
}
