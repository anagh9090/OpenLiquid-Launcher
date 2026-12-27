package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public class M implements V {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9267a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9268b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9269c;

    public /* synthetic */ M(Object obj, long j6, int i6) {
        this.f9267a = i6;
        this.f9269c = obj;
        this.f9268b = j6;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        switch (this.f9267a) {
            case 0:
                return ((N) this.f9269c).a();
            case 1:
                return this.f9268b;
            default:
                return this.f9268b;
        }
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        long j7;
        switch (this.f9267a) {
            case 0:
                N n2 = (N) this.f9269c;
                K.w(n2.f9405k);
                C0339Ob c0339Ob = n2.f9405k;
                long[] jArr = (long[]) c0339Ob.f9613l;
                long j8 = 0;
                int l2 = AbstractC1230sp.l(jArr, Math.max(0L, Math.min((n2.e * j6) / 1000000, n2.f9404j - 1)), false);
                if (l2 == -1) {
                    j7 = 0;
                } else {
                    j7 = jArr[l2];
                }
                long[] jArr2 = (long[]) c0339Ob.f9614m;
                if (l2 != -1) {
                    j8 = jArr2[l2];
                }
                int i6 = n2.e;
                long j9 = (j7 * 1000000) / i6;
                long j10 = this.f9268b;
                W w5 = new W(j9, j8 + j10);
                if (j9 != j6 && l2 != jArr.length - 1) {
                    int i7 = l2 + 1;
                    return new U(w5, new W((jArr[i7] * 1000000) / i6, j10 + jArr2[i7]));
                }
                return new U(w5, w5);
            case 1:
                return (U) this.f9269c;
            default:
                C0761i0 c0761i0 = (C0761i0) this.f9269c;
                U a6 = c0761i0.f12429i[0].a(j6);
                int i8 = 1;
                while (true) {
                    C0891l0[] c0891l0Arr = c0761i0.f12429i;
                    if (i8 < c0891l0Arr.length) {
                        U a7 = c0891l0Arr[i8].a(j6);
                        if (a7.f10361a.f10750b < a6.f10361a.f10750b) {
                            a6 = a7;
                        }
                        i8++;
                    } else {
                        return a6;
                    }
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        switch (this.f9267a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    public M(long j6, long j7) {
        this.f9267a = 1;
        this.f9268b = j6;
        W w5 = j7 == 0 ? W.f10748c : new W(0L, j7);
        this.f9269c = new U(w5, w5);
    }
}
