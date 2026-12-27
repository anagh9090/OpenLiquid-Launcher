package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class U5 extends AbstractBinderC1423x5 implements InterfaceC0417a6 {

    /* renamed from: k, reason: collision with root package name */
    public final Rl f10380k;

    public U5(Rl rl, String str) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
        this.f10380k = rl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void F1(B1.A0 a02) {
        Rl rl = this.f10380k;
        if (rl != null) {
            rl.c(a02.c());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        Y5 abstractC1379w5;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                F1(a02);
            } else {
                parcel.readInt();
                AbstractC1467y5.b(parcel);
            }
        } else {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                abstractC1379w5 = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                if (queryLocalInterface instanceof Y5) {
                    abstractC1379w5 = (Y5) queryLocalInterface;
                } else {
                    abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd", 0);
                }
            }
            AbstractC1467y5.b(parcel);
            K2(abstractC1379w5);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void K2(Y5 y5) {
        Rl rl = this.f10380k;
        if (rl != null) {
            rl.f(new V5(y5));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0417a6
    public final void v(int i6) {
    }
}
