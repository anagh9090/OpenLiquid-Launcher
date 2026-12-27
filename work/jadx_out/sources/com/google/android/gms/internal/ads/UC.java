package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final /* synthetic */ class UC implements Ul {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10399k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1255tD f10400l;

    public /* synthetic */ UC(C1255tD c1255tD, int i6) {
        this.f10399k = 0;
        this.f10400l = c1255tD;
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public final void mo1k(Object obj) {
        DD e;
        C1389wF c1389wF;
        C1255tD c1255tD = this.f10400l;
        HD hd = (HD) obj;
        switch (this.f10399k) {
            case 0:
                int i6 = ZC.f11140g0;
                boolean z5 = c1255tD.f14249l;
                hd.i(hd.e(), 5, new FD(14));
                return;
            case 1:
                int i7 = ZC.f11140g0;
                c1255tD.getClass();
                hd.i(hd.e(), 7, new FD(8));
                return;
            case 2:
                int i8 = ZC.f11140g0;
                PC pc = c1255tD.f14244f;
                hd.getClass();
                if ((pc instanceof PC) && (c1389wF = pc.f9701r) != null) {
                    e = hd.j(c1389wF);
                } else {
                    e = hd.e();
                }
                hd.i(e, 10, new FD(13));
                return;
            case 3:
                int i9 = ZC.f11140g0;
                Object obj2 = c1255tD.f14246i.f13369n;
                hd.i(hd.e(), 2, new FD(9));
                return;
            default:
                int i10 = ZC.f11140g0;
                boolean z6 = c1255tD.f14249l;
                hd.i(hd.e(), -1, new FD(6));
                return;
        }
    }

    public /* synthetic */ UC(C1255tD c1255tD, int i6, byte b2) {
        this.f10399k = i6;
        this.f10400l = c1255tD;
    }
}
