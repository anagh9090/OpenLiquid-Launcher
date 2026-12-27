package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0630f1 implements InterfaceC0804j1, V {

    /* renamed from: a, reason: collision with root package name */
    public final long f12090a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12091b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12092c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12093d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12094f;
    public final int g;

    public C0630f1(int i6, int i7, long j6, long j7) {
        long max;
        this.f12090a = j6;
        this.f12091b = j7;
        this.f12092c = i7 == -1 ? 1 : i7;
        this.e = i6;
        if (j6 == -1) {
            this.f12093d = -1L;
            max = -9223372036854775807L;
        } else {
            long j8 = j6 - j7;
            this.f12093d = j8;
            max = (Math.max(0L, j8) * 8000000) / i6;
        }
        this.f12094f = max;
        this.g = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long a(long j6) {
        return (Math.max(0L, j6 - this.f12091b) * 8000000) / this.e;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final long b() {
        return this.f12094f;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final U d(long j6) {
        long j7 = this.f12091b;
        long j8 = this.f12093d;
        if (j8 != -1) {
            int i6 = this.e;
            long j9 = this.f12092c;
            long j10 = (((i6 * j6) / 8000000) / j9) * j9;
            if (j8 != -1) {
                j10 = Math.min(j10, j8 - j9);
            }
            long max = Math.max(j10, 0L) + j7;
            long max2 = (Math.max(0L, max - j7) * 8000000) / i6;
            W w5 = new W(max2, max);
            if (j8 != -1 && max2 < j6) {
                long j11 = max + j9;
                if (j11 < this.f12090a) {
                    return new U(w5, new W((Math.max(0L, j11 - j7) * 8000000) / i6, j11));
                }
            }
            return new U(w5, w5);
        }
        W w6 = new W(0L, j7);
        return new U(w6, w6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final int f() {
        return this.g;
    }

    @Override // com.google.android.gms.internal.ads.V
    public final boolean g() {
        if (this.f12093d == -1) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0804j1
    public final long j() {
        return -1L;
    }
}
