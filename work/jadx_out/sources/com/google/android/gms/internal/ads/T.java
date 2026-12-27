package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class T implements V {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10258a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f10259b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10260c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10261d;

    public T(long j6, long[] jArr, long[] jArr2) {
        boolean z5;
        boolean z6;
        int length = jArr.length;
        int length2 = jArr2.length;
        if (length == length2) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        if (length2 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f10261d = z6;
        if (z6 && jArr2[0] > 0) {
            int i6 = length2 + 1;
            long[] jArr3 = new long[i6];
            this.f10258a = jArr3;
            long[] jArr4 = new long[i6];
            this.f10259b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length2);
            System.arraycopy(jArr2, 0, jArr4, 1, length2);
        } else {
            this.f10258a = jArr;
            this.f10259b = jArr2;
        }
        this.f10260c = j6;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f10260c;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        if (!this.f10261d) {
            W w5 = W.f10748c;
            return new U(w5, w5);
        }
        long[] jArr = this.f10259b;
        int l2 = AbstractC1230sp.l(jArr, j6, true);
        long j7 = jArr[l2];
        long[] jArr2 = this.f10258a;
        W w6 = new W(j7, jArr2[l2]);
        if (j7 != j6 && l2 != jArr.length - 1) {
            int i6 = l2 + 1;
            return new U(w6, new W(jArr[i6], jArr2[i6]));
        }
        return new U(w6, w6);
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        return this.f10261d;
    }
}
