package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.vl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1358vl implements InterfaceC1226sl {

    /* renamed from: a, reason: collision with root package name */
    public final long f15027a;

    /* renamed from: b, reason: collision with root package name */
    public final Do f15028b;

    public C1358vl(long j6, Context context, Yi yi, C1308uf c1308uf, String str) {
        this.f15027a = j6;
        C1308uf c1308uf2 = c1308uf.f14827b;
        B1.Y0 y02 = new B1.Y0();
        str.getClass();
        Do r12 = (Do) ((C1430xC) new C0922lo(c1308uf2, context, str, y02).f13024l).e();
        this.f15028b = r12;
        r12.C1(new BinderC1314ul(this, yi));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void a(B1.V0 v02) {
        this.f15028b.W2(v02);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void b() {
        this.f15028b.z();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1226sl
    public final void f() {
        this.f15028b.M2(new d2.b(null));
    }
}
