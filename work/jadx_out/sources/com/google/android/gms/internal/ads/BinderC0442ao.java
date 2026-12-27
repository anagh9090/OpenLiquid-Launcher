package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.ao, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0442ao extends AbstractBinderC1423x5 implements InterfaceC0603eb {

    /* renamed from: k, reason: collision with root package name */
    public final C0747hn f11356k;

    public BinderC0442ao(C0747hn c0747hn) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback");
        this.f11356k = c0747hn;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        C0747hn c0747hn = this.f11356k;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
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
            ((Bn) c0747hn.f12394c).n();
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0603eb
    public final void q(B1.A0 a02) {
        ((Bn) this.f11356k.f12394c).n2(a02);
    }
}
