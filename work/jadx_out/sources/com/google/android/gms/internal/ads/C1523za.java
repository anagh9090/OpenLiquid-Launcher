package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.za, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1523za extends AbstractC1379w5 implements InterfaceC0247Aa {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.gb] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final InterfaceC0691gb B(String str) {
        ?? abstractC1379w5;
        Parcel Q5 = Q();
        Q5.writeString(str);
        Parcel f0 = f0(Q5, 3);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i6 = BinderC0865kb.f12789l;
        if (readStrongBinder == null) {
            abstractC1379w5 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
            if (queryLocalInterface instanceof InterfaceC0691gb) {
                abstractC1379w5 = (InterfaceC0691gb) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter", 0);
            }
        }
        f0.recycle();
        return abstractC1379w5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.Ca] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final InterfaceC0261Ca E(String str) {
        ?? abstractC1379w5;
        Parcel Q5 = Q();
        Q5.writeString(str);
        Parcel f0 = f0(Q5, 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            abstractC1379w5 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            if (queryLocalInterface instanceof InterfaceC0261Ca) {
                abstractC1379w5 = (InterfaceC0261Ca) queryLocalInterface;
            } else {
                abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter", 0);
            }
        }
        f0.recycle();
        return abstractC1379w5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final boolean H(String str) {
        boolean z5;
        Parcel Q5 = Q();
        Q5.writeString(str);
        Parcel f0 = f0(Q5, 4);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final boolean a0(String str) {
        boolean z5;
        Parcel Q5 = Q();
        Q5.writeString(str);
        Parcel f0 = f0(Q5, 2);
        ClassLoader classLoader = AbstractC1467y5.f15509a;
        if (f0.readInt() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        f0.recycle();
        return z5;
    }
}
