package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.Oa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0338Oa implements G1.c {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9608k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0282Fa f9609l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BinderC0350Qa f9610m;

    public /* synthetic */ C0338Oa(BinderC0350Qa binderC0350Qa, InterfaceC0282Fa interfaceC0282Fa, int i6) {
        this.f9608k = i6;
        this.f9609l = interfaceC0282Fa;
        this.f9610m = binderC0350Qa;
    }

    @Override // G1.c
    public final void d(D1.g gVar) {
        switch (this.f9608k) {
            case 0:
                InterfaceC0282Fa interfaceC0282Fa = this.f9609l;
                try {
                    String canonicalName = this.f9610m.f9833k.getClass().getCanonicalName();
                    int i6 = gVar.f861b;
                    String str = (String) gVar.f862c;
                    E1.k.d(canonicalName + "failed to loaded mediation ad: ErrorCode = " + i6 + ". ErrorMessage = " + str + ". ErrorDomain = " + ((String) gVar.f863d));
                    interfaceC0282Fa.n2(gVar.d());
                    interfaceC0282Fa.X0(i6, str);
                    interfaceC0282Fa.y(i6);
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            case 1:
                InterfaceC0282Fa interfaceC0282Fa2 = this.f9609l;
                try {
                    String canonicalName2 = this.f9610m.f9833k.getClass().getCanonicalName();
                    int i7 = gVar.f861b;
                    String str2 = (String) gVar.f862c;
                    E1.k.d(canonicalName2 + "failed to load mediation ad: ErrorCode = " + i7 + ". ErrorMessage = " + str2 + ". ErrorDomain = " + ((String) gVar.f863d));
                    interfaceC0282Fa2.n2(gVar.d());
                    interfaceC0282Fa2.X0(i7, str2);
                    interfaceC0282Fa2.y(i7);
                    return;
                } catch (RemoteException unused2) {
                    E1.k.f();
                    return;
                }
            default:
                InterfaceC0282Fa interfaceC0282Fa3 = this.f9609l;
                try {
                    String canonicalName3 = this.f9610m.f9833k.getClass().getCanonicalName();
                    int i8 = gVar.f861b;
                    String str3 = (String) gVar.f862c;
                    E1.k.d(canonicalName3 + "failed to load mediation ad: ErrorCode = " + i8 + ". ErrorMessage = " + str3 + ". ErrorDomain = " + ((String) gVar.f863d));
                    interfaceC0282Fa3.n2(gVar.d());
                    interfaceC0282Fa3.X0(i8, str3);
                    interfaceC0282Fa3.y(i8);
                    return;
                } catch (RemoteException unused3) {
                    E1.k.f();
                    return;
                }
        }
    }
}
