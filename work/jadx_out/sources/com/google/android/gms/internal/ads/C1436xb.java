package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.xb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1436xb extends AbstractC1379w5 implements InterfaceC1524zb {
    public final InterfaceC1392wb d3(d2.b bVar, BinderC1479ya binderC1479ya) {
        InterfaceC1392wb c1348vb;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, bVar);
        AbstractC1467y5.e(Q5, binderC1479ya);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c1348vb = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            if (queryLocalInterface instanceof InterfaceC1392wb) {
                c1348vb = (InterfaceC1392wb) queryLocalInterface;
            } else {
                c1348vb = new C1348vb(readStrongBinder);
            }
        }
        f0.recycle();
        return c1348vb;
    }
}
