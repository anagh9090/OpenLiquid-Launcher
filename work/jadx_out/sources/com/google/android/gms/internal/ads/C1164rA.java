package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.rA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1164rA extends C1208sA {

    /* renamed from: n, reason: collision with root package name */
    public final int f13935n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13936o;

    public C1164rA(byte[] bArr, int i6, int i7) {
        super(bArr);
        AbstractC1296uA.p(i6, i6 + i7, bArr.length);
        this.f13935n = i6;
        this.f13936o = i7;
    }

    @Override // com.google.android.gms.internal.ads.C1208sA, com.google.android.gms.internal.ads.AbstractC1296uA
    public final byte d(int i6) {
        AbstractC1296uA.t(i6, this.f13936o);
        return this.f14074m[this.f13935n + i6];
    }

    @Override // com.google.android.gms.internal.ads.C1208sA, com.google.android.gms.internal.ads.AbstractC1296uA
    public final byte e(int i6) {
        return this.f14074m[this.f13935n + i6];
    }

    @Override // com.google.android.gms.internal.ads.C1208sA, com.google.android.gms.internal.ads.AbstractC1296uA
    public final int h() {
        return this.f13936o;
    }

    @Override // com.google.android.gms.internal.ads.C1208sA, com.google.android.gms.internal.ads.AbstractC1296uA
    public final void i(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f14074m, this.f13935n + i6, bArr, i7, i8);
    }

    @Override // com.google.android.gms.internal.ads.C1208sA
    public final int u() {
        return this.f13935n;
    }
}
