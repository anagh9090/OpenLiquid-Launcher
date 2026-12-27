package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class To implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10338a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10339b;

    /* renamed from: c, reason: collision with root package name */
    public final Wv f10340c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10341d;

    public /* synthetic */ To(C1394wd c1394wd, ScheduledExecutorService scheduledExecutorService, Wv wv, int i6) {
        this.f10338a = i6;
        this.f10339b = c1394wd;
        this.f10341d = scheduledExecutorService;
        this.f10340c = wv;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f10338a) {
            case 0:
                return 6;
            case 1:
                return 34;
            case 2:
                return 43;
            default:
                return 44;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f10338a) {
            case 0:
                C0373Tf c0373Tf = new C0373Tf(16);
                W2.a aVar = (W2.a) this.f10339b;
                Wv wv = this.f10340c;
                W2.a Z5 = At.Z(aVar, c0373Tf, wv);
                if (((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.wb)).intValue() > 0) {
                    Z5 = At.a0(Z5, ((Integer) r3.f444c.a(r1)).intValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f10341d);
                }
                return At.L(Z5, Throwable.class, new C0373Tf(17), wv);
            case 1:
                return ((C0250Ad) this.f10340c).c(new CallableC1262td(22, this));
            case 2:
                C1161r7 c1161r7 = AbstractC1293u7.f14688w2;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14419B2)).booleanValue()) {
                        r2.l lVar = new r2.l();
                        lVar.h(null);
                        C0577dt k5 = K.k(lVar);
                        C0373Tf c0373Tf2 = new C0373Tf(20);
                        C0250Ad c0250Ad = (C0250Ad) this.f10340c;
                        W2.a Z6 = At.Z(k5, c0373Tf2, c0250Ad);
                        if (((Boolean) J7.f8848a.t()).booleanValue()) {
                            Z6 = At.a0(Z6, ((Long) J7.f8849b.t()).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f10341d);
                        }
                        return At.I(Z6, Exception.class, new C0822jc(6, this), c0250Ad);
                    }
                }
                return At.Q(new C0573dp(null, -1, 2));
            default:
                Si si = new Si(22, (byte) 0);
                Wv wv2 = this.f10340c;
                return At.I((Ov) At.a0(At.X(Ov.r(At.V(si, wv2)), new C1375w1(15), wv2), ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14478M0)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) this.f10341d), Exception.class, new C0822jc(7, this), Lv.f9260k);
        }
    }

    public /* synthetic */ To(Object obj, Wv wv, Object obj2, int i6) {
        this.f10338a = i6;
        this.f10339b = obj;
        this.f10340c = wv;
        this.f10341d = obj2;
    }
}
