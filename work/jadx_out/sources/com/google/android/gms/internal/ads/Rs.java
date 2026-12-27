package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class Rs extends AbstractC1379w5 implements Ss {
    @Override // com.google.android.gms.internal.ads.Ss
    public final void C2(byte[] bArr) {
        Parcel Q5 = Q();
        Q5.writeByteArray(bArr);
        s2(Q5, 5);
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void L0(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 6);
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void Q2() {
        Parcel Q5 = Q();
        Q5.writeIntArray(null);
        s2(Q5, 4);
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void c() {
        s2(Q(), 3);
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void t1(d2.b bVar, String str) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        Q5.writeString(str);
        Q5.writeString(null);
        s2(Q5, 8);
    }

    @Override // com.google.android.gms.internal.ads.Ss
    public final void y(int i6) {
        Parcel Q5 = Q();
        Q5.writeInt(i6);
        s2(Q5, 7);
    }
}
