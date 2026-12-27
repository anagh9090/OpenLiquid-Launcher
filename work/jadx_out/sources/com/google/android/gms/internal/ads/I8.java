package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class I8 extends AbstractC1379w5 implements J8 {
    public I8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd", 0);
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final boolean N(InterfaceC1722a interfaceC1722a) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Parcel f0 = f0(Q5, 10);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final boolean U(InterfaceC1722a interfaceC1722a) {
        boolean z5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Parcel f0 = f0(Q5, 17);
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final String d() {
        Parcel f0 = f0(Q(), 4);
        String readString = f0.readString();
        f0.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final InterfaceC1722a g() {
        return AbstractC1854a.k(f0(Q(), 9));
    }
}
