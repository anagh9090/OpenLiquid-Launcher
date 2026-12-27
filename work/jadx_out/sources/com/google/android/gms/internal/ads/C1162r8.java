package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.r8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1162r8 extends AbstractC1379w5 implements InterfaceC1250t8 {
    public C1162r8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IAttributionInfo", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1250t8
    public final ArrayList g() {
        Parcel f0 = f0(Q(), 3);
        ArrayList readArrayList = f0.readArrayList(AbstractC1467y5.f15509a);
        f0.recycle();
        return readArrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1250t8
    public final String h() {
        Parcel f0 = f0(Q(), 2);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }
}
