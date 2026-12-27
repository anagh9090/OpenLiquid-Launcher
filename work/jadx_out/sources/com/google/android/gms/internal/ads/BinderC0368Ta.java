package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.Parcel;
import android.view.View;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Ta, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0368Ta extends AbstractBinderC1423x5 implements InterfaceC0326Ma {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.ads.mediation.a f10301k;

    public BinderC0368Ta(com.google.ads.mediation.a aVar) {
        super("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
        this.f10301k = aVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final boolean C() {
        return this.f10301k.f6914m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String F() {
        return this.f10301k.f6904a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 2:
                String str = this.f10301k.f6904a;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 3:
                List x2 = x();
                parcel2.writeNoException();
                parcel2.writeList(x2);
                return true;
            case 4:
                String str2 = this.f10301k.f6906c;
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 5:
                InterfaceC1470y8 l2 = l();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, l2);
                return true;
            case 6:
                String str3 = this.f10301k.e;
                parcel2.writeNoException();
                parcel2.writeString(str3);
                return true;
            case 7:
                String str4 = this.f10301k.f6908f;
                parcel2.writeNoException();
                parcel2.writeString(str4);
                return true;
            case 8:
                double a6 = a();
                parcel2.writeNoException();
                parcel2.writeDouble(a6);
                return true;
            case 9:
                String str5 = this.f10301k.f6909h;
                parcel2.writeNoException();
                parcel2.writeString(str5);
                return true;
            case 10:
                String str6 = this.f10301k.f6910i;
                parcel2.writeNoException();
                parcel2.writeString(str6);
                return true;
            case 11:
                InterfaceC0045u0 i7 = i();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, i7);
                return true;
            case 12:
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 13:
                o();
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 14:
                m();
                parcel2.writeNoException();
                ClassLoader classLoader3 = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 15:
                InterfaceC1722a n2 = n();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, n2);
                return true;
            case 16:
                Bundle bundle = this.f10301k.f6913l;
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, bundle);
                return true;
            case 17:
                boolean z5 = this.f10301k.f6914m;
                parcel2.writeNoException();
                ClassLoader classLoader4 = AbstractC1467y5.f15509a;
                parcel2.writeInt(z5 ? 1 : 0);
                return true;
            case 18:
                boolean z6 = this.f10301k.f6915n;
                parcel2.writeNoException();
                ClassLoader classLoader5 = AbstractC1467y5.f15509a;
                parcel2.writeInt(z6 ? 1 : 0);
                return true;
            case 19:
                z();
                parcel2.writeNoException();
                return true;
            case 20:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                h1(A22);
                parcel2.writeNoException();
                return true;
            case C0898l7.zzm /* 21 */:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                P0(A23, A24, A25);
                parcel2.writeNoException();
                return true;
            case 22:
                InterfaceC1722a A26 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                o2(A26);
                parcel2.writeNoException();
                return true;
            case 23:
                c();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case 24:
                g();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            case 25:
                h();
                parcel2.writeNoException();
                parcel2.writeFloat(0.0f);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final boolean I() {
        return this.f10301k.f6915n;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void P0(InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2, InterfaceC1722a interfaceC1722a3) {
        View view = (View) d2.b.U2(interfaceC1722a);
        this.f10301k.getClass();
        if (x1.f.f25028a.get(view) == null) {
        } else {
            throw new ClassCastException();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final double a() {
        Double d6 = this.f10301k.g;
        if (d6 != null) {
            return d6.doubleValue();
        }
        return -1.0d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float c() {
        this.f10301k.getClass();
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final Bundle d() {
        return this.f10301k.f6913l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float g() {
        this.f10301k.getClass();
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final float h() {
        this.f10301k.getClass();
        return 0.0f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void h1(InterfaceC1722a interfaceC1722a) {
        this.f10301k.getClass();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC0045u0 i() {
        InterfaceC0045u0 interfaceC0045u0;
        m2.h hVar = this.f10301k.f6911j;
        if (hVar != null) {
            synchronized (hVar.f22687l) {
                interfaceC0045u0 = (InterfaceC0045u0) hVar.f22688m;
            }
            return interfaceC0045u0;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1250t8 k() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1470y8 l() {
        C1514z8 c1514z8 = this.f10301k.f6907d;
        if (c1514z8 != null) {
            return new BinderC1031o8(c1514z8.f15748b, c1514z8.f15749c, c1514z8.f15750d, c1514z8.e, c1514z8.f15751f);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a m() {
        this.f10301k.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a n() {
        Object obj = this.f10301k.f6912k;
        if (obj == null) {
            return null;
        }
        return new d2.b(obj);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final InterfaceC1722a o() {
        this.f10301k.getClass();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void o2(InterfaceC1722a interfaceC1722a) {
        this.f10301k.getClass();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String p() {
        return this.f10301k.f6908f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String s() {
        return this.f10301k.e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String t() {
        return this.f10301k.f6909h;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String u() {
        return this.f10301k.f6906c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final String w() {
        return this.f10301k.f6910i;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final List x() {
        ArrayList arrayList = this.f10301k.f6905b;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                C1514z8 c1514z8 = (C1514z8) obj;
                arrayList2.add(new BinderC1031o8(c1514z8.f15748b, c1514z8.f15749c, c1514z8.f15750d, c1514z8.e, c1514z8.f15751f));
            }
        }
        return arrayList2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0326Ma
    public final void z() {
        this.f10301k.getClass();
    }
}
