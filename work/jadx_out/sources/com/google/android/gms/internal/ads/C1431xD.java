package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1431xD extends AbstractC0906lF {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15286c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Object f15287d;

    public C1431xD(AbstractC0519ce abstractC0519ce) {
        super(abstractC0519ce);
        this.f15287d = new C0353Qd();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public C0292Gd d(int i6, C0292Gd c0292Gd, boolean z5) {
        switch (this.f15286c) {
            case 0:
                AbstractC0519ce abstractC0519ce = this.f12924b;
                C0292Gd d6 = abstractC0519ce.d(i6, c0292Gd, z5);
                if (abstractC0519ce.e(d6.f8333c, (C0353Qd) this.f15287d, 0L).b()) {
                    Integer num = c0292Gd.f8331a;
                    Object obj = c0292Gd.f8332b;
                    int i7 = c0292Gd.f8333c;
                    long j6 = c0292Gd.f8334d;
                    C0591e6 c0591e6 = C0591e6.f11984b;
                    d6.b(num, obj, i7, j6, true);
                } else {
                    d6.e = true;
                }
                return d6;
            default:
                return super.d(i6, c0292Gd, z5);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0906lF, com.google.android.gms.internal.ads.AbstractC0519ce
    public C0353Qd e(int i6, C0353Qd c0353Qd, long j6) {
        switch (this.f15286c) {
            case 1:
                this.f12924b.e(i6, c0353Qd, j6);
                C1337v7 c1337v7 = (C1337v7) this.f15287d;
                c0353Qd.f9841b = c1337v7;
                C1072p5 c1072p5 = c1337v7.f14941b;
                return c0353Qd;
            default:
                return super.e(i6, c0353Qd, j6);
        }
    }

    public C1431xD(AbstractC0519ce abstractC0519ce, C1337v7 c1337v7) {
        super(abstractC0519ce);
        this.f15287d = c1337v7;
    }
}
