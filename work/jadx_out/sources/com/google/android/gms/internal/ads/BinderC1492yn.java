package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.yn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1492yn extends AbstractBinderC1423x5 implements InterfaceC0392Xa {

    /* renamed from: k, reason: collision with root package name */
    public final C0747hn f15631k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1536zn f15632l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1492yn(C1536zn c1536zn, C0747hn c0747hn) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        this.f15632l = c1536zn;
        this.f15631k = c0747hn;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        C0289Ga c0289Ga;
        C1536zn c1536zn = this.f15632l;
        C0747hn c0747hn = this.f15631k;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return false;
                    }
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder == null) {
                        c0289Ga = null;
                    } else {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
                        if (queryLocalInterface instanceof C0289Ga) {
                            c0289Ga = (C0289Ga) queryLocalInterface;
                        } else {
                            c0289Ga = new C0289Ga(readStrongBinder);
                        }
                    }
                    AbstractC1467y5.b(parcel);
                    c1536zn.e = c0289Ga;
                    ((Bn) c0747hn.f12394c).n();
                } else {
                    B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                    AbstractC1467y5.b(parcel);
                    q(a02);
                }
            } else {
                String readString = parcel.readString();
                AbstractC1467y5.b(parcel);
                ((Bn) c0747hn.f12394c).X0(0, readString);
            }
        } else {
            InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
            AbstractC1467y5.b(parcel);
            c1536zn.f15909d = (View) d2.b.U2(A22);
            ((Bn) c0747hn.f12394c).n();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0392Xa
    public final void q(B1.A0 a02) {
        ((Bn) this.f15631k.f12394c).n2(a02);
    }
}
