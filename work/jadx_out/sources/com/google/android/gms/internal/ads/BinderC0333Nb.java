package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Nb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0333Nb extends AbstractBinderC1423x5 implements InterfaceC0781id {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ M1.a f9455k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0333Nb(M1.a aVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
        this.f9455k = aVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0781id
    public final void B1(String str, String str2, Bundle bundle) {
        this.f9455k.b(new I0.j(10, new B1.G0(str)));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0781id
    public final void E(String str) {
        this.f9455k.a(str);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                AbstractC1467y5.b(parcel);
                B1(readString, readString2, bundle);
            } else {
                String readString3 = parcel.readString();
                AbstractC1467y5.b(parcel);
                E(readString3);
            }
        } else {
            parcel.readString();
            parcel.readString();
            AbstractC1467y5.b(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
