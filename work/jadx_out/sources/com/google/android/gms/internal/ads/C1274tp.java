package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.tp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1274tp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14348a;

    public /* synthetic */ C1274tp(int i6) {
        this.f14348a = i6;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        switch (this.f14348a) {
            case 0:
                return 52;
            case 1:
                return 47;
            default:
                return 0;
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.Bv, W2.a, com.google.android.gms.internal.ads.Kv] */
    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        switch (this.f14348a) {
            case 0:
                return At.Q(new So(4));
            case 1:
                Tv tv = Tv.f10353l;
                ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14612i5)).getClass();
                Iu n2 = AbstractC1191ru.n(new W2.a[]{tv, tv});
                CallableC1262td callableC1262td = new CallableC1262td(tv);
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                ?? bv = new Bv(n2, true, false);
                bv.f9115z = new Jv(bv, callableC1262td, c0250Ad);
                bv.v();
                return bv;
            default:
                return At.Q(new So(7));
        }
    }
}
