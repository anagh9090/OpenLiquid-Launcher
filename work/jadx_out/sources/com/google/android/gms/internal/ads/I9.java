package com.google.android.gms.internal.ads;

import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public final class I9 extends AbstractC1379w5 implements J9 {
    @Override // com.google.android.gms.internal.ads.J9
    public final void I1(List list) {
        Parcel Q5 = Q();
        Q5.writeTypedList(list);
        s2(Q5, 1);
    }
}
