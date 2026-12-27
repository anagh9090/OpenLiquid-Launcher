package com.google.android.gms.internal.ads;

import B1.C0010c0;
import B1.InterfaceC0014e0;
import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0045u0;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import d2.InterfaceC1722a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.xk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1445xk extends AbstractBinderC1423x5 implements InterfaceC0420a9 {

    /* renamed from: k, reason: collision with root package name */
    public final String f15440k;

    /* renamed from: l, reason: collision with root package name */
    public final Cj f15441l;

    /* renamed from: m, reason: collision with root package name */
    public final Gj f15442m;

    /* renamed from: n, reason: collision with root package name */
    public final C0875kl f15443n;

    public BinderC1445xk(String str, Cj cj, Gj gj, C0875kl c0875kl) {
        super("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
        this.f15440k = str;
        this.f15441l = cj;
        this.f15442m = gj;
        this.f15443n = c0875kl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String F() {
        return this.f15442m.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        X8 x8 = null;
        C0010c0 c0010c0 = null;
        switch (i6) {
            case 2:
                String b2 = this.f15442m.b();
                parcel2.writeNoException();
                parcel2.writeString(b2);
                return true;
            case 3:
                List f6 = this.f15442m.f();
                parcel2.writeNoException();
                parcel2.writeList(f6);
                return true;
            case 4:
                String X5 = this.f15442m.X();
                parcel2.writeNoException();
                parcel2.writeString(X5);
                return true;
            case 5:
                InterfaceC1470y8 N5 = this.f15442m.N();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, N5);
                return true;
            case 6:
                String Y5 = this.f15442m.Y();
                parcel2.writeNoException();
                parcel2.writeString(Y5);
                return true;
            case 7:
                String W3 = this.f15442m.W();
                parcel2.writeNoException();
                parcel2.writeString(W3);
                return true;
            case 8:
                double v5 = this.f15442m.v();
                parcel2.writeNoException();
                parcel2.writeDouble(v5);
                return true;
            case 9:
                String d6 = this.f15442m.d();
                parcel2.writeNoException();
                parcel2.writeString(d6);
                return true;
            case 10:
                String c6 = this.f15442m.c();
                parcel2.writeNoException();
                parcel2.writeString(c6);
                return true;
            case 11:
                InterfaceC0045u0 J2 = this.f15442m.J();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, J2);
                return true;
            case 12:
                String str = this.f15440k;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                this.f15441l.x();
                parcel2.writeNoException();
                return true;
            case 14:
                InterfaceC1250t8 L5 = this.f15442m.L();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, L5);
                return true;
            case 15:
                Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                this.f15441l.f(bundle);
                parcel2.writeNoException();
                return true;
            case 16:
                Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                boolean o5 = this.f15441l.o(bundle2);
                parcel2.writeNoException();
                parcel2.writeInt(o5 ? 1 : 0);
                return true;
            case 17:
                Bundle bundle3 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                this.f15441l.i(bundle3);
                parcel2.writeNoException();
                return true;
            case 18:
                InterfaceC1722a o6 = o();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, o6);
                return true;
            case 19:
                InterfaceC1722a U5 = this.f15442m.U();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, U5);
                return true;
            case 20:
                Bundle E5 = this.f15442m.E();
                parcel2.writeNoException();
                AbstractC1467y5.d(parcel2, E5);
                return true;
            case C0898l7.zzm /* 21 */:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
                    if (queryLocalInterface instanceof X8) {
                        x8 = (X8) queryLocalInterface;
                    } else {
                        x8 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                I3(x8);
                parcel2.writeNoException();
                return true;
            case 22:
                this.f15441l.B();
                parcel2.writeNoException();
                return true;
            case 23:
                List x2 = x();
                parcel2.writeNoException();
                parcel2.writeList(x2);
                return true;
            case 24:
                boolean t22 = t2();
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(t22 ? 1 : 0);
                return true;
            case 25:
                InterfaceC0014e0 G32 = B1.F0.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                K3(G32);
                parcel2.writeNoException();
                return true;
            case 26:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IMuteThisAdListener");
                    if (queryLocalInterface2 instanceof C0010c0) {
                        c0010c0 = (C0010c0) queryLocalInterface2;
                    } else {
                        c0010c0 = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.client.IMuteThisAdListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                H3(c0010c0);
                parcel2.writeNoException();
                return true;
            case 27:
                G3();
                parcel2.writeNoException();
                return true;
            case 28:
                I();
                parcel2.writeNoException();
                return true;
            case 29:
                InterfaceC1382w8 a6 = this.f15441l.f7518C.a();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, a6);
                return true;
            case 30:
                boolean J32 = J3();
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeInt(J32 ? 1 : 0);
                return true;
            case 31:
                InterfaceC0039r0 h6 = h();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, h6);
                return true;
            case 32:
                InterfaceC0030m0 G33 = B1.P0.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                try {
                    if (!G33.c()) {
                        this.f15443n.b();
                    }
                } catch (RemoteException unused) {
                    E1.k.j(3);
                }
                Cj cj = this.f15441l;
                synchronized (cj) {
                    cj.f7519D.f7391k.set(G33);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    public final void G3() {
        Cj cj = this.f15441l;
        synchronized (cj) {
            cj.f7524l.x();
        }
    }

    public final void H3(C0010c0 c0010c0) {
        Cj cj = this.f15441l;
        synchronized (cj) {
            cj.f7524l.o(c0010c0);
        }
    }

    public final void I() {
        Cj cj = this.f15441l;
        synchronized (cj) {
            AbstractBinderC1423x5 abstractBinderC1423x5 = cj.f7533u;
            if (abstractBinderC1423x5 == null) {
                E1.k.d("Ad should be associated with an ad view before calling recordCustomClickGesture()");
            } else {
                cj.f7522j.execute(new A1.g(cj, abstractBinderC1423x5 instanceof Mj, 5));
            }
        }
    }

    public final void I3(X8 x8) {
        Cj cj = this.f15441l;
        synchronized (cj) {
            cj.f7524l.l(x8);
        }
    }

    public final boolean J3() {
        boolean C2;
        Cj cj = this.f15441l;
        synchronized (cj) {
            C2 = cj.f7524l.C();
        }
        return C2;
    }

    public final void K3(InterfaceC0014e0 interfaceC0014e0) {
        Cj cj = this.f15441l;
        synchronized (cj) {
            cj.f7524l.j(interfaceC0014e0);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final double a() {
        return this.f15442m.v();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1250t8 d() {
        return this.f15442m.L();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC0045u0 g() {
        return this.f15442m.J();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC0039r0 h() {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue()) {
            return null;
        }
        return this.f15441l.f10207f;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1470y8 k() {
        return this.f15442m.N();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1722a l() {
        return this.f15442m.U();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String m() {
        return this.f15442m.W();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String n() {
        return this.f15442m.X();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final InterfaceC1722a o() {
        return new d2.b(this.f15441l);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String p() {
        return this.f15442m.Y();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final List t() {
        return this.f15442m.f();
    }

    public final boolean t2() {
        List list;
        Gj gj = this.f15442m;
        synchronized (gj) {
            list = gj.f8442f;
        }
        if (!list.isEmpty() && gj.K() != null) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String u() {
        return this.f15442m.b();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final String w() {
        return this.f15442m.d();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0420a9
    public final List x() {
        List list;
        Gj gj = this.f15442m;
        synchronized (gj) {
            list = gj.f8442f;
        }
        if (!list.isEmpty() && gj.K() != null) {
            return this.f15442m.g();
        }
        return Collections.EMPTY_LIST;
    }
}
