package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.C0244m;
import com.google.android.gms.ads.internal.util.C0245n;

/* renamed from: com.google.android.gms.internal.ads.um, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1315um extends AbstractBinderC1423x5 implements InterfaceC0692gc {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1271tm f14882k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1315um(C1271tm c1271tm) {
        super("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
        this.f14882k = c1271tm;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            C0245n c0245n = (C0245n) AbstractC1467y5.a(parcel, C0245n.CREATOR);
            AbstractC1467y5.b(parcel);
            S(c0245n);
        } else {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) AbstractC1467y5.a(parcel, ParcelFileDescriptor.CREATOR);
            AbstractC1467y5.b(parcel);
            K(parcelFileDescriptor);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0692gc
    public final void K(ParcelFileDescriptor parcelFileDescriptor) {
        this.f14882k.f14333k.b(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0692gc
    public final void S(C0245n c0245n) {
        C0264Cd c0264Cd = this.f14882k.f14333k;
        c0245n.getClass();
        c0264Cd.c(new C0244m(c0245n.f7049k, c0245n.f7050l));
    }
}
