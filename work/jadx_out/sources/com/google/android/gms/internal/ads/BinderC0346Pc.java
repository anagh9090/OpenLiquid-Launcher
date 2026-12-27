package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Pc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0346Pc extends AbstractBinderC1423x5 implements InterfaceC0249Ac {

    /* renamed from: k, reason: collision with root package name */
    public final String f9714k;

    /* renamed from: l, reason: collision with root package name */
    public final int f9715l;

    public BinderC0346Pc(String str, int i6) {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        this.f9714k = str;
        this.f9715l = i6;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f9715l);
            return true;
        }
        parcel2.writeNoException();
        parcel2.writeString(this.f9714k);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0249Ac
    public final int a() {
        return this.f9715l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0249Ac
    public final String c() {
        return this.f9714k;
    }
}
