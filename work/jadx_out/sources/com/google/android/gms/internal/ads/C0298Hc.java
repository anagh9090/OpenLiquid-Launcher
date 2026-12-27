package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Hc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0298Hc extends AbstractC1379w5 {
    public final IBinder d3(d2.b bVar, String str, BinderC1479ya binderC1479ya) {
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, binderC1479ya);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        f0.recycle();
        return readStrongBinder;
    }
}
