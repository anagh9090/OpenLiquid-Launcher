package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.hd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0737hd extends AbstractC1379w5 implements InterfaceC0781id {
    @Override // com.google.android.gms.internal.ads.InterfaceC0781id
    public final void B1(String str, String str2, Bundle bundle) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        Q5.writeString(str2);
        AbstractC1467y5.c(Q5, bundle);
        s2(Q5, 3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0781id
    public final void E(String str) {
        Parcel Q5 = Q();
        Q5.writeString(str);
        s2(Q5, 2);
    }
}
