package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import android.app.Activity;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.vg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1353vg extends AbstractBinderC1423x5 implements Y5 {

    /* renamed from: k, reason: collision with root package name */
    public final C1309ug f15011k;

    /* renamed from: l, reason: collision with root package name */
    public final B1.J f15012l;

    /* renamed from: m, reason: collision with root package name */
    public final Vp f15013m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f15014n;

    /* renamed from: o, reason: collision with root package name */
    public final C0875kl f15015o;

    public BinderC1353vg(C1309ug c1309ug, B1.J j6, Vp vp, C0875kl c0875kl) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        this.f15014n = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14697y0)).booleanValue();
        this.f15011k = c1309ug;
        this.f15012l = j6;
        this.f15013m = vp;
        this.f15015o = c0875kl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0548d6 abstractC1379w5;
        switch (i6) {
            case 2:
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, this.f15012l);
                return true;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                    if (queryLocalInterface instanceof InterfaceC0461b6) {
                    }
                }
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    if (queryLocalInterface2 instanceof InterfaceC0548d6) {
                        abstractC1379w5 = (InterfaceC0548d6) queryLocalInterface2;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                t0(A22, abstractC1379w5);
                parcel2.writeNoException();
                return true;
            case 5:
                InterfaceC0039r0 c6 = c();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, c6);
                return true;
            case 6:
                boolean f6 = AbstractC1467y5.f(parcel);
                AbstractC1467y5.b(parcel);
                this.f15014n = f6;
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC0030m0 G32 = B1.P0.G3(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                W1.w.b("setOnPaidEventListener must be called on the main UI thread.");
                Vp vp = this.f15013m;
                if (vp != null) {
                    try {
                        if (!G32.c()) {
                            this.f15015o.b();
                        }
                    } catch (RemoteException unused) {
                        E1.k.j(3);
                    }
                    vp.f10732q.set(G32);
                }
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.Y5
    public final InterfaceC0039r0 c() {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.c6)).booleanValue()) {
            return null;
        }
        return this.f15011k.f10207f;
    }

    @Override // com.google.android.gms.internal.ads.Y5
    public final void t0(InterfaceC1722a interfaceC1722a, InterfaceC0548d6 interfaceC0548d6) {
        try {
            this.f15013m.f10729n.set(interfaceC0548d6);
            this.f15011k.c((Activity) d2.b.U2(interfaceC1722a), this.f15014n);
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}
