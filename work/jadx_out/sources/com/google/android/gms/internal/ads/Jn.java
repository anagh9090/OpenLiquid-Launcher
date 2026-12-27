package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Jn extends AbstractBinderC1423x5 implements InterfaceC0516cb {

    /* renamed from: k, reason: collision with root package name */
    public final C0747hn f8932k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1536zn f8933l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jn(C1536zn c1536zn, C0747hn c0747hn) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        this.f8933l = c1536zn;
        this.f8932k = c0747hn;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        InterfaceC0326Ma c0314Ka;
        C0747hn c0747hn = this.f8932k;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                q(a02);
            } else {
                String readString = parcel.readString();
                AbstractC1467y5.b(parcel);
                ((Bn) c0747hn.f12394c).X0(0, readString);
            }
        } else {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                c0314Ka = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                if (queryLocalInterface instanceof InterfaceC0326Ma) {
                    c0314Ka = (InterfaceC0326Ma) queryLocalInterface;
                } else {
                    c0314Ka = new C0314Ka(readStrongBinder);
                }
            }
            AbstractC1467y5.b(parcel);
            this.f8933l.f15909d = c0314Ka;
            ((Bn) c0747hn.f12394c).n();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0516cb
    public final void q(B1.A0 a02) {
        ((Bn) this.f8932k.f12394c).n2(a02);
    }
}
