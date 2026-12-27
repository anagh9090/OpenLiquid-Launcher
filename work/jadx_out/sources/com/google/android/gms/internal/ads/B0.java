package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class B0 extends O {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f7261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A1.e f7262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(A1.e eVar, V v5, V v6) {
        super(v5);
        this.f7261b = v6;
        this.f7262c = eVar;
    }

    @Override // com.google.android.gms.internal.ads.O, com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        U d6 = this.f7261b.d(j6);
        W w5 = d6.f10361a;
        long j7 = w5.f10750b;
        long j8 = this.f7262c.f14l;
        W w6 = new W(w5.f10749a, j7 + j8);
        W w7 = d6.f10362b;
        return new U(w6, new W(w7.f10749a, w7.f10750b + j8));
    }
}
