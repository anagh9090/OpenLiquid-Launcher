package com.google.android.gms.internal.ads;

import android.os.Parcel;
import v1.InterfaceC2168b;

/* loaded from: classes.dex */
public final class I5 extends AbstractBinderC1423x5 implements B1.O {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f8707l = 0;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC2168b f8708k;

    public I5(InterfaceC2168b interfaceC2168b) {
        super("com.google.android.gms.ads.internal.client.IAppEventListener");
        this.f8708k = interfaceC2168b;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            AbstractC1467y5.b(parcel);
            X1(readString, readString2);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    @Override // B1.O
    public final void X1(String str, String str2) {
        this.f8708k.K(str, str2);
    }
}
