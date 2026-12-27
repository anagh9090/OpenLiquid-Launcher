package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.jm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0832jm extends AbstractC0702gm {

    /* renamed from: q, reason: collision with root package name */
    public String f12704q;

    /* renamed from: r, reason: collision with root package name */
    public int f12705r;

    @Override // W1.InterfaceC0137b
    public final void Q() {
        synchronized (this.f12281l) {
            try {
                if (!this.f12283n) {
                    this.f12283n = true;
                    try {
                        int i6 = this.f12705r;
                        if (i6 == 2) {
                            ((InterfaceC0474bc) this.f12285p.u()).B2(this.f12284o, new BinderC0614em(this));
                        } else if (i6 == 3) {
                            ((InterfaceC0474bc) this.f12285p.u()).A0(this.f12704q, new BinderC0614em(this));
                        } else {
                            this.f12280k.c(new Xl(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.f12280k.c(new Xl(1));
                    } catch (Throwable th) {
                        A1.r.f67A.g.i("RemoteUrlAndCacheKeyClientTask.onConnected", th);
                        this.f12280k.c(new Xl(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0702gm, W1.InterfaceC0138c
    public final void f0(T1.b bVar) {
        E1.k.d("Cannot connect to remote service, fallback to local instance.");
        this.f12280k.c(new Xl(1));
    }
}
