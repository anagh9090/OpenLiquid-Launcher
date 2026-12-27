package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.Jc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0310Jc extends AbstractBinderC1423x5 implements InterfaceC0316Kc {
    public AbstractBinderC0310Jc() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                B1.A0 a02 = (B1.A0) AbstractC1467y5.a(parcel, B1.A0.CREATOR);
                AbstractC1467y5.b(parcel);
                q(a02);
            } else {
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                D(readInt);
            }
        } else {
            h();
        }
        parcel2.writeNoException();
        return true;
    }
}
