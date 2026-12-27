package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.q1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1112q1 implements P1 {

    /* renamed from: k, reason: collision with root package name */
    public long f13741k;

    /* renamed from: l, reason: collision with root package name */
    public long f13742l;

    /* renamed from: m, reason: collision with root package name */
    public Object f13743m;

    /* renamed from: n, reason: collision with root package name */
    public Object f13744n;

    public C1112q1(String str, byte[] bArr, long j6, long j7) {
        this.f13743m = str;
        this.f13744n = bArr;
        this.f13741k = j6;
        this.f13742l = j7;
    }

    @Override // com.google.android.gms.internal.ads.P1
    public V a() {
        boolean z5;
        if (this.f13741k != -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        return new M((N) this.f13743m, this.f13741k, 0);
    }

    @Override // com.google.android.gms.internal.ads.P1
    public void d(long j6) {
        long[] jArr = (long[]) ((C0339Ob) this.f13744n).f9613l;
        this.f13742l = jArr[AbstractC1230sp.l(jArr, j6, true)];
    }

    @Override // com.google.android.gms.internal.ads.P1
    public long g(B b2) {
        long j6 = this.f13742l;
        if (j6 < 0) {
            return -1L;
        }
        this.f13742l = -1L;
        return -(j6 + 2);
    }

    public C1112q1(long j6) {
        K.W(((C1083pG) this.f13743m) == null);
        this.f13741k = j6;
        this.f13742l = j6 + 65536;
    }
}
