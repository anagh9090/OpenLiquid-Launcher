package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final /* synthetic */ class Eo implements Hh {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Ao f7929k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ P9 f7930l;

    public /* synthetic */ Eo(Ao ao, P9 p9) {
        this.f7929k = ao;
        this.f7930l = p9;
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        this.f7929k.z0(a02);
        P9 p9 = this.f7930l;
        if (p9 != null) {
            try {
                Parcel Q5 = p9.Q();
                AbstractC1467y5.c(Q5, a02);
                p9.s2(Q5, 3);
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
        if (p9 != null) {
            try {
                int i6 = a02.f289k;
                Parcel Q6 = p9.Q();
                Q6.writeInt(i6);
                p9.s2(Q6, 2);
            } catch (RemoteException e4) {
                E1.k.i("#007 Could not call remote method.", e4);
            }
        }
    }
}
