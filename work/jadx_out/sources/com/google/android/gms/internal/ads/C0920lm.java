package com.google.android.gms.internal.ads;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.lm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0920lm implements InterfaceC0964mm {

    /* renamed from: a, reason: collision with root package name */
    public final Map f13019a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f13020b;

    /* renamed from: c, reason: collision with root package name */
    public final C0785ii f13021c;

    public C0920lm(Map map, C0250Ad c0250Ad, C0785ii c0785ii) {
        this.f13019a = map;
        this.f13020b = c0250Ad;
        this.f13021c = c0785ii;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0964mm
    public final W2.a a(C0910lc c0910lc) {
        this.f13021c.k0(c0910lc);
        InterfaceC1149qv N5 = At.N(new Xl(3));
        for (String str : ((String) B1.r.f441d.f444c.a(AbstractC1293u7.q7)).split(",")) {
            CC cc = (CC) this.f13019a.get(str.trim());
            if (cc != null) {
                N5 = At.L(N5, Xl.class, new C1215sa(7, cc, c0910lc), this.f13020b);
            }
        }
        N5.a(new Rv(0, N5, new Yi(8, this)), AbstractC0257Bd.f7313f);
        return N5;
    }
}
