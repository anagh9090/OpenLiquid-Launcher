package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.C0245n;

/* renamed from: com.google.android.gms.internal.ads.hc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0736hc extends AbstractC1379w5 implements InterfaceC0780ic {
    public C0736hc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void K(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, parcelFileDescriptor);
        s2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void S(C0245n c0245n) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, c0245n);
        s2(Q5, 2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0780ic
    public final void q3(ParcelFileDescriptor parcelFileDescriptor, C0910lc c0910lc) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, parcelFileDescriptor);
        AbstractC1467y5.c(Q5, c0910lc);
        s2(Q5, 3);
    }
}
