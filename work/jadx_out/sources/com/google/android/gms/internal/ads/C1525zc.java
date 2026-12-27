package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.zc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525zc extends AbstractC1379w5 implements InterfaceC0249Ac {
    public C1525zc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0249Ac
    public final int a() {
        Parcel f0 = f0(Q(), 2);
        int readInt = f0.readInt();
        f0.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0249Ac
    public final String c() {
        Parcel f0 = f0(Q(), 1);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }
}
