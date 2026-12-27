package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1329v implements V {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1417x f14918a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14919b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14920c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14921d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14922f;

    public C1329v(InterfaceC1417x interfaceC1417x, long j6, long j7, long j8, long j9, long j10) {
        this.f14918a = interfaceC1417x;
        this.f14919b = j6;
        this.f14920c = j7;
        this.f14921d = j8;
        this.e = j9;
        this.f14922f = j10;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f14919b;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        W w5 = new W(j6, C1373w.a(this.f14918a.f(j6), 0L, this.f14920c, this.f14921d, this.e, this.f14922f));
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }
}
