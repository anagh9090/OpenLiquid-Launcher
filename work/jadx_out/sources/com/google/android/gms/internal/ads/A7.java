package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.view.View;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class A7 extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final A1.f f7155k;

    /* renamed from: l, reason: collision with root package name */
    public final String f7156l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7157m;

    public A7(A1.f fVar, String str, String str2) {
        super("com.google.android.gms.ads.internal.customrenderedad.client.ICustomRenderedAd");
        this.f7155k = fVar;
        this.f7156l = str;
        this.f7157m = str2;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                A1.f fVar = this.f7155k;
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return false;
                        }
                        fVar.f();
                        parcel2.writeNoException();
                        return true;
                    }
                    fVar.mo8e();
                    parcel2.writeNoException();
                    return true;
                }
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                if (A22 != null) {
                    fVar.p((View) d2.b.U2(A22));
                }
                parcel2.writeNoException();
                return true;
            }
            parcel2.writeNoException();
            parcel2.writeString(this.f7157m);
            return true;
        }
        parcel2.writeNoException();
        parcel2.writeString(this.f7156l);
        return true;
    }
}
