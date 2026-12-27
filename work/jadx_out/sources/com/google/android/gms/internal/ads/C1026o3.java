package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* renamed from: com.google.android.gms.internal.ads.o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1026o3 implements InterfaceC0982n3 {

    /* renamed from: a, reason: collision with root package name */
    public final H f13335a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0455b0 f13336b;

    /* renamed from: c, reason: collision with root package name */
    public final C1243t1 f13337c;

    /* renamed from: d, reason: collision with root package name */
    public final A0 f13338d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public long f13339f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public long f13340h;

    public C1026o3(H h6, InterfaceC0455b0 interfaceC0455b0, C1243t1 c1243t1, String str, int i6) {
        this.f13335a = h6;
        this.f13336b = interfaceC0455b0;
        this.f13337c = c1243t1;
        int i7 = c1243t1.f14190n;
        int i8 = c1243t1.f14187k;
        int i9 = (i7 * i8) / 8;
        int i10 = c1243t1.f14189m;
        if (i10 == i9) {
            int i11 = c1243t1.f14188l;
            int i12 = i11 * i9;
            int i13 = i12 * 8;
            int max = Math.max(i9, i12 / 10);
            this.e = max;
            S s4 = new S();
            s4.b(str);
            s4.g = i13;
            s4.f10048h = i13;
            s4.f10053m = max;
            s4.f10065y = i8;
            s4.f10066z = i11;
            s4.f10037A = i6;
            this.f13338d = new A0(s4);
            return;
        }
        throw C1303ua.a(null, "Expected block size: " + i9 + "; got: " + i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    public final void b(long j6) {
        this.f13339f = j6;
        this.g = 0;
        this.f13340h = 0L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    public final void e(int i6, long j6) {
        this.f13335a.t(new C1157r3(this.f13337c, 1, i6, j6));
        this.f13336b.c(this.f13338d);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0982n3
    public final boolean f(B b2, long j6) {
        int i6;
        int i7;
        long j7 = j6;
        while (j7 > 0 && (i6 = this.g) < (i7 = this.e)) {
            int d6 = this.f13336b.d(b2, (int) Math.min(i7 - i6, j7), true);
            if (d6 == -1) {
                j7 = 0;
            } else {
                this.g += d6;
                j7 -= d6;
            }
        }
        int i8 = this.g;
        int i9 = this.f13337c.f14189m;
        int i10 = i8 / i9;
        if (i10 > 0) {
            long w5 = this.f13339f + AbstractC1230sp.w(this.f13340h, 1000000L, r2.f14188l, RoundingMode.FLOOR);
            int i11 = i10 * i9;
            int i12 = this.g - i11;
            this.f13336b.e(w5, 1, i11, i12, null);
            this.f13340h += i10;
            this.g = i12;
        }
        if (j7 <= 0) {
            return true;
        }
        return false;
    }
}
