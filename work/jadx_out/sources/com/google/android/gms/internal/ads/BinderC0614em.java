package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.C0244m;
import com.google.android.gms.ads.internal.util.C0245n;

/* renamed from: com.google.android.gms.internal.ads.em, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0614em extends AbstractBinderC1423x5 implements InterfaceC0780ic {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AbstractC0702gm f12049k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0614em(AbstractC0702gm abstractC0702gm) {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
        this.f12049k = abstractC0702gm;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) AbstractC1467y5.a(parcel, ParcelFileDescriptor.CREATOR);
                C0910lc c0910lc = (C0910lc) AbstractC1467y5.a(parcel, C0910lc.CREATOR);
                AbstractC1467y5.b(parcel);
                q3(parcelFileDescriptor, c0910lc);
            } else {
                C0245n c0245n = (C0245n) AbstractC1467y5.a(parcel, C0245n.CREATOR);
                AbstractC1467y5.b(parcel);
                S(c0245n);
            }
        } else {
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) AbstractC1467y5.a(parcel, ParcelFileDescriptor.CREATOR);
            AbstractC1467y5.b(parcel);
            K(parcelFileDescriptor2);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void K(ParcelFileDescriptor parcelFileDescriptor) {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        AbstractC0702gm abstractC0702gm = this.f12049k;
        abstractC0702gm.f12280k.b(new C1052om(autoCloseInputStream, abstractC0702gm.f12284o));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void S(C0245n c0245n) {
        C0264Cd c0264Cd = this.f12049k.f12280k;
        c0245n.getClass();
        c0264Cd.c(new C0244m(c0245n.f7049k, c0245n.f7050l));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void q3(ParcelFileDescriptor parcelFileDescriptor, C0910lc c0910lc) {
        this.f12049k.f12280k.b(new C1052om(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), c0910lc));
    }
}
