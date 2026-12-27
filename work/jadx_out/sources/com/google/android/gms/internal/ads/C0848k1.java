package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848k1 implements InterfaceC0804j1 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f12739a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f12740b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12741c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12742d;
    public final int e;

    public C0848k1(long[] jArr, long[] jArr2, long j6, long j7, int i6) {
        this.f12739a = jArr;
        this.f12740b = jArr2;
        this.f12741c = j6;
        this.f12742d = j7;
        this.e = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long a(long j6) {
        return this.f12739a[AbstractC1230sp.l(this.f12740b, j6, true)];
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f12741c;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        long[] jArr = this.f12739a;
        int l2 = AbstractC1230sp.l(jArr, j6, true);
        long j7 = jArr[l2];
        long[] jArr2 = this.f12740b;
        W w5 = new W(j7, jArr2[l2]);
        if (j7 < j6 && l2 != jArr.length - 1) {
            int i6 = l2 + 1;
            return new U(w5, new W(jArr[i6], jArr2[i6]));
        }
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final int f() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long j() {
        return this.f12742d;
    }
}
