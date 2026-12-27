package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class TC implements Ul {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10292k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1255tD f10293l;

    public /* synthetic */ TC(C1255tD c1255tD, int i6) {
        this.f10292k = 0;
        this.f10293l = c1255tD;
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public final void mo1k(Object obj) {
        C1255tD c1255tD = this.f10293l;
        HD hd = (HD) obj;
        switch (this.f10292k) {
            case 0:
                int i6 = ZC.f11140g0;
                AbstractC0519ce abstractC0519ce = c1255tD.f14240a;
                BD bd = hd.f8553q;
                bd.getClass();
                C0679g6 c0679g6 = hd.f8550n;
                c0679g6.f12241n = C0679g6.w(bd, (AbstractC1191ru) c0679g6.f12239l, (C1389wF) c0679g6.f12242o, (C0292Gd) c0679g6.f12238k);
                c0679g6.z(bd.e1());
                hd.i(hd.e(), 0, new FD(0));
                return;
            case 1:
                int i7 = ZC.f11140g0;
                int i8 = c1255tD.f14250m;
                hd.i(hd.e(), 6, new FD(11));
                return;
            case 2:
                int i9 = ZC.f11140g0;
                C0398Ya c0398Ya = c1255tD.f14251n;
                hd.i(hd.e(), 12, new Gy(23));
                return;
            case 3:
                int i10 = ZC.f11140g0;
                hd.m(c1255tD.f14244f);
                return;
            case 4:
                int i11 = ZC.f11140g0;
                boolean z5 = c1255tD.g;
                hd.i(hd.e(), 3, new Gy(26));
                return;
            default:
                int i12 = ZC.f11140g0;
                int i13 = c1255tD.e;
                DD e = hd.e();
                hd.i(e, 4, new J0.n(e, i13));
                return;
        }
    }

    public /* synthetic */ TC(C1255tD c1255tD, int i6, byte b2) {
        this.f10292k = i6;
        this.f10293l = c1255tD;
    }
}
