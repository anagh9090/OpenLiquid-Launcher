package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.Parcel;
import d2.InterfaceC1722a;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.tk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1269tk extends AbstractBinderC1423x5 implements G8 {

    /* renamed from: k, reason: collision with root package name */
    public final String f14327k;

    /* renamed from: l, reason: collision with root package name */
    public final Cj f14328l;

    /* renamed from: m, reason: collision with root package name */
    public final Gj f14329m;

    public BinderC1269tk(String str, Cj cj, Gj gj) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAppInstallAd");
        this.f14327k = str;
        this.f14328l = cj;
        this.f14329m = gj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        Cj cj = this.f14328l;
        Gj gj = this.f14329m;
        switch (i6) {
            case 2:
                d2.b bVar = new d2.b(cj);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, bVar);
                return true;
            case 3:
                String b2 = gj.b();
                parcel2.writeNoException();
                parcel2.writeString(b2);
                return true;
            case 4:
                List f6 = gj.f();
                parcel2.writeNoException();
                parcel2.writeList(f6);
                return true;
            case 5:
                String X5 = gj.X();
                parcel2.writeNoException();
                parcel2.writeString(X5);
                return true;
            case 6:
                InterfaceC1470y8 N5 = gj.N();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, N5);
                return true;
            case 7:
                String Y5 = gj.Y();
                parcel2.writeNoException();
                parcel2.writeString(Y5);
                return true;
            case 8:
                double v5 = gj.v();
                parcel2.writeNoException();
                parcel2.writeDouble(v5);
                return true;
            case 9:
                String d6 = gj.d();
                parcel2.writeNoException();
                parcel2.writeString(d6);
                return true;
            case 10:
                String c6 = gj.c();
                parcel2.writeNoException();
                parcel2.writeString(c6);
                return true;
            case 11:
                Bundle E5 = gj.E();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, E5);
                return true;
            case 12:
                cj.x();
                parcel2.writeNoException();
                return true;
            case 13:
                InterfaceC0045u0 J2 = gj.J();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, J2);
                return true;
            case 14:
                Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                cj.f(bundle);
                parcel2.writeNoException();
                return true;
            case 15:
                Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                boolean o5 = cj.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(o5 ? 1 : 0);
                return true;
            case 16:
                Bundle bundle3 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                cj.i(bundle3);
                parcel2.writeNoException();
                return true;
            case 17:
                InterfaceC1250t8 L5 = gj.L();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, L5);
                return true;
            case 18:
                InterfaceC1722a U5 = gj.U();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, U5);
                return true;
            case 19:
                parcel2.writeNoException();
                parcel2.writeString(this.f14327k);
                return true;
            default:
                return false;
        }
    }
}
