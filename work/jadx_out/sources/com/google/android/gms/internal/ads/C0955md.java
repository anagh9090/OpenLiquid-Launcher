package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.md, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0955md extends AbstractC1379w5 implements InterfaceC1043od {
    public final InterfaceC0911ld d3(d2.b bVar, BinderC1479ya binderC1479ya) {
        InterfaceC0911ld c0823jd;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        AbstractC1467y5.e(Q5, binderC1479ya);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 2);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0823jd = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            if (queryLocalInterface instanceof InterfaceC0911ld) {
                c0823jd = (InterfaceC0911ld) queryLocalInterface;
            } else {
                c0823jd = new C0823jd(readStrongBinder);
            }
        }
        f0.recycle();
        return c0823jd;
    }
}
