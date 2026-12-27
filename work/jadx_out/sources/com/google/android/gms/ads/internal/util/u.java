package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class u extends AbstractC1379w5 implements v {
    @Override // com.google.android.gms.ads.internal.util.v
    public final void zze(InterfaceC1722a interfaceC1722a) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        s2(Q5, 2);
    }

    @Override // com.google.android.gms.ads.internal.util.v
    public final boolean zzf(InterfaceC1722a interfaceC1722a, String str, String str2) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Q5.writeString(str);
        Q5.writeString(str2);
        boolean z5 = true;
        Parcel f0 = f0(Q5, 1);
        if (f0.readInt() == 0) {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.ads.internal.util.v
    public final boolean zzg(InterfaceC1722a interfaceC1722a, C1.a aVar) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, aVar);
        Parcel f0 = f0(Q5, 3);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }
}
