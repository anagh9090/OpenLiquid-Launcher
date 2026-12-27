package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.ak, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0438ak implements Oh {

    /* renamed from: k, reason: collision with root package name */
    public final Gj f11346k;

    /* renamed from: l, reason: collision with root package name */
    public final Hj f11347l;

    /* renamed from: m, reason: collision with root package name */
    public final Executor f11348m;

    /* renamed from: n, reason: collision with root package name */
    public final Wv f11349n;

    public C0438ak(Gj gj, Hj hj, Executor executor, Wv wv) {
        this.f11346k = gj;
        this.f11347l = hj;
        this.f11348m = executor;
        this.f11349n = wv;
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        W2.a aVar;
        if (this.f11347l.e) {
            Gj gj = this.f11346k;
            C0528cn T5 = gj.T();
            if (T5 == null) {
                synchronized (gj) {
                    aVar = gj.f8448m;
                }
                if (aVar != null && ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
                    W2.a V5 = gj.V();
                    C0264Cd O5 = gj.O();
                    if (V5 != null && O5 != null) {
                        Hv hv = new Hv(AbstractC1191ru.n(new W2.a[]{V5, O5}), false);
                        hv.a(new Rv(0, hv, new Yi(2, this)), this.f11349n);
                        return;
                    }
                    return;
                }
            }
            if (T5 != null) {
                InterfaceC0306Ie Q5 = gj.Q();
                InterfaceC0306Ie R5 = gj.R();
                if (Q5 == null) {
                    if (R5 != null) {
                        Q5 = R5;
                    } else {
                        Q5 = null;
                    }
                }
                if (Q5 != null) {
                    this.f11348m.execute(new RunnableC0481bj(Q5, 1));
                }
            }
        }
    }
}
