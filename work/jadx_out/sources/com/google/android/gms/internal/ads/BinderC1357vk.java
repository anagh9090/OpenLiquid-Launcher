package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.Parcel;
import d2.InterfaceC1722a;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.vk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1357vk extends AbstractBinderC1423x5 implements H8 {

    /* renamed from: k, reason: collision with root package name */
    public final String f15024k;

    /* renamed from: l, reason: collision with root package name */
    public final Cj f15025l;

    /* renamed from: m, reason: collision with root package name */
    public final Gj f15026m;

    public BinderC1357vk(String str, Cj cj, Gj gj) {
        super("com.google.android.gms.ads.internal.formats.client.INativeContentAd");
        this.f15024k = str;
        this.f15025l = cj;
        this.f15026m = gj;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC1470y8 interfaceC1470y8;
        switch (i6) {
            case 2:
                d2.b bVar = new d2.b(this.f15025l);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, bVar);
                return true;
            case 3:
                String b2 = this.f15026m.b();
                parcel2.writeNoException();
                parcel2.writeString(b2);
                return true;
            case 4:
                List f6 = this.f15026m.f();
                parcel2.writeNoException();
                parcel2.writeList(f6);
                return true;
            case 5:
                String X5 = this.f15026m.X();
                parcel2.writeNoException();
                parcel2.writeString(X5);
                return true;
            case 6:
                Gj gj = this.f15026m;
                synchronized (gj) {
                    interfaceC1470y8 = gj.f8455t;
                }
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, interfaceC1470y8);
                return true;
            case 7:
                String Y5 = this.f15026m.Y();
                parcel2.writeNoException();
                parcel2.writeString(Y5);
                return true;
            case 8:
                String W3 = this.f15026m.W();
                parcel2.writeNoException();
                parcel2.writeString(W3);
                return true;
            case 9:
                Bundle E5 = this.f15026m.E();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, E5);
                return true;
            case 10:
                this.f15025l.x();
                parcel2.writeNoException();
                return true;
            case 11:
                InterfaceC0045u0 J2 = this.f15026m.J();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, J2);
                return true;
            case 12:
                Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                this.f15025l.f(bundle);
                parcel2.writeNoException();
                return true;
            case 13:
                Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                boolean o5 = this.f15025l.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(o5 ? 1 : 0);
                return true;
            case 14:
                Bundle bundle3 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                this.f15025l.i(bundle3);
                parcel2.writeNoException();
                return true;
            case 15:
                InterfaceC1250t8 L5 = this.f15026m.L();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, L5);
                return true;
            case 16:
                InterfaceC1722a U5 = this.f15026m.U();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, U5);
                return true;
            case 17:
                String str = this.f15024k;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            default:
                return false;
        }
    }
}
