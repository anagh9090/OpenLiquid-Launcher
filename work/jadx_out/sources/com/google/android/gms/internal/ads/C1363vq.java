package com.google.android.gms.internal.ads;

import B1.C0026k0;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.vq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1363vq implements N1.a {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15049k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC1379w5 f15050l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AbstractBinderC1423x5 f15051m;

    public /* synthetic */ C1363vq(AbstractBinderC1423x5 abstractBinderC1423x5, AbstractC1379w5 abstractC1379w5, int i6) {
        this.f15049k = i6;
        this.f15050l = abstractC1379w5;
        this.f15051m = abstractBinderC1423x5;
    }

    @Override // N1.a
    public final void e() {
        switch (this.f15049k) {
            case 0:
                if (((BinderC1407wq) this.f15051m).f15224t != null) {
                    try {
                        C0026k0 c0026k0 = (C0026k0) this.f15050l;
                        c0026k0.s2(c0026k0.Q(), 1);
                        return;
                    } catch (RemoteException e) {
                        E1.k.i("#007 Could not call remote method.", e);
                        return;
                    }
                }
                return;
            default:
                if (((BinderC1451xq) this.f15051m).f15453n != null) {
                    try {
                        B1.L l2 = (B1.L) this.f15050l;
                        l2.s2(l2.Q(), 1);
                        return;
                    } catch (RemoteException e4) {
                        E1.k.i("#007 Could not call remote method.", e4);
                        return;
                    }
                }
                return;
        }
    }
}
