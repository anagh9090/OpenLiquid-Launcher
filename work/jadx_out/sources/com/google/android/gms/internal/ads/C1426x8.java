package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import d2.InterfaceC1722a;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.x8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1426x8 extends AbstractC1379w5 implements InterfaceC1470y8 {
    public C1426x8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdImage", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final Uri a() {
        Parcel f0 = f0(Q(), 2);
        Uri uri = (Uri) AbstractC1467y5.a(f0, Uri.CREATOR);
        f0.recycle();
        return uri;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final InterfaceC1722a c() {
        return AbstractC1854a.k(f0(Q(), 1));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final double e() {
        Parcel f0 = f0(Q(), 3);
        double readDouble = f0.readDouble();
        f0.recycle();
        return readDouble;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final int f() {
        Parcel f0 = f0(Q(), 5);
        int readInt = f0.readInt();
        f0.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1470y8
    public final int j() {
        Parcel f0 = f0(Q(), 4);
        int readInt = f0.readInt();
        f0.recycle();
        return readInt;
    }
}
