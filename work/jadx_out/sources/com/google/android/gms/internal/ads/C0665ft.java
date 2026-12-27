package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.ft, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0665ft extends AbstractC1379w5 implements InterfaceC0753ht {
    @Override // com.google.android.gms.internal.ads.InterfaceC0753ht
    public final void R1(String str, Bundle bundle, BinderC1147qt binderC1147qt) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        AbstractC1467y5.c(Q5, bundle);
        AbstractC1467y5.e(Q5, binderC1147qt);
        v2(Q5, 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0753ht
    public final void a1(Bundle bundle, BinderC1147qt binderC1147qt) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, bundle);
        AbstractC1467y5.e(Q5, binderC1147qt);
        v2(Q5, 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0753ht
    public final void j3(Bundle bundle, BinderC1147qt binderC1147qt) {
        Parcel Q5 = Q();
        AbstractC1467y5.c(Q5, bundle);
        AbstractC1467y5.e(Q5, binderC1147qt);
        v2(Q5, 2);
    }
}
