package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.ads.dm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0571dm extends AbstractC0702gm {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11895q;

    /* renamed from: r, reason: collision with root package name */
    public final Context f11896r;

    /* renamed from: s, reason: collision with root package name */
    public final Wv f11897s;

    public C0571dm(Context context, Wv wv, int i6) {
        this.f11895q = i6;
        switch (i6) {
            case 1:
                this.f11896r = context;
                this.f11897s = wv;
                this.f12285p = new C0767i6(context, A1.r.f67A.f83r.e(), (AbstractC0702gm) this, (AbstractC0702gm) this);
                return;
            default:
                this.f11896r = context;
                this.f11897s = wv;
                this.f12285p = new C0767i6(context, A1.r.f67A.f83r.e(), (AbstractC0702gm) this, (AbstractC0702gm) this);
                return;
        }
    }

    private final void c() {
        synchronized (this.f12281l) {
            try {
                if (!this.f12283n) {
                    this.f12283n = true;
                    try {
                        try {
                            ((InterfaceC0474bc) this.f12285p.u()).Y0(this.f12284o, new BinderC0614em(this));
                        } catch (RemoteException | IllegalArgumentException unused) {
                            this.f12280k.c(new Xl(1));
                        }
                    } catch (Throwable th) {
                        A1.r.f67A.g.i("RemoteAdRequestClientTask.onConnected", th);
                        this.f12280k.c(new Xl(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // W1.InterfaceC0137b
    public final void Q() {
        switch (this.f11895q) {
            case 0:
                c();
                return;
            default:
                synchronized (this.f12281l) {
                    try {
                        if (!this.f12283n) {
                            this.f12283n = true;
                            try {
                                ((InterfaceC0474bc) this.f12285p.u()).M1(this.f12284o, new BinderC0614em(this));
                            } catch (RemoteException | IllegalArgumentException unused) {
                                this.f12280k.c(new Xl(1));
                            } catch (Throwable th) {
                                A1.r.f67A.g.i("RemoteSignalsClientTask.onConnected", th);
                                this.f12280k.c(new Xl(1));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public W2.a d(C0910lc c0910lc) {
        synchronized (this.f12281l) {
            try {
                if (this.f12282m) {
                    return this.f12280k;
                }
                this.f12282m = true;
                this.f12284o = c0910lc;
                this.f12285p.n();
                C0264Cd c0264Cd = this.f12280k;
                c0264Cd.f7474k.a(new RunnableC0746hm(0, this), AbstractC0257Bd.f7313f);
                AbstractC0702gm.b(this.f11896r, this.f12280k, this.f11897s);
                return this.f12280k;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0702gm, W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        switch (this.f11895q) {
            case 0:
                E1.k.d("Cannot connect to remote service, fallback to local instance.");
                this.f12280k.c(new Xl(1));
                return;
            default:
                super.f0(bVar);
                return;
        }
    }
}
