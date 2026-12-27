package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class A implements V {

    /* renamed from: a, reason: collision with root package name */
    public final int f7107a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f7108b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f7109c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f7110d;
    public final long[] e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7111f;

    public A(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f7108b = iArr;
        this.f7109c = jArr;
        this.f7110d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.f7107a = length;
        if (length > 0) {
            int i6 = length - 1;
            this.f7111f = jArr2[i6] + jArr3[i6];
        } else {
            this.f7111f = 0L;
        }
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f7111f;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        long[] jArr = this.e;
        int l2 = AbstractC1230sp.l(jArr, j6, true);
        long j7 = jArr[l2];
        long[] jArr2 = this.f7109c;
        W w5 = new W(j7, jArr2[l2]);
        if (j7 < j6 && l2 != this.f7107a - 1) {
            int i6 = l2 + 1;
            return new U(w5, new W(jArr[i6], jArr2[i6]));
        }
        return new U(w5, w5);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return true;
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f7108b);
        String arrays2 = Arrays.toString(this.f7109c);
        String arrays3 = Arrays.toString(this.e);
        String arrays4 = Arrays.toString(this.f7110d);
        StringBuilder sb = new StringBuilder("ChunkIndex(length=");
        sb.append(this.f7107a);
        sb.append(", sizes=");
        sb.append(arrays);
        sb.append(", offsets=");
        sb.append(arrays2);
        sb.append(", timeUs=");
        sb.append(arrays3);
        sb.append(", durationsUs=");
        return Up.q(sb, arrays4, ")");
    }
}
