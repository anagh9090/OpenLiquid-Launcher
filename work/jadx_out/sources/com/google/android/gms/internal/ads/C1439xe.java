package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1439xe implements InterfaceC0686gD {

    /* renamed from: a, reason: collision with root package name */
    public final Im f15313a = new Im();

    /* renamed from: b, reason: collision with root package name */
    public long f15314b = 15000000;

    /* renamed from: c, reason: collision with root package name */
    public long f15315c = 30000000;

    /* renamed from: d, reason: collision with root package name */
    public long f15316d = 2500000;
    public long e = 5000000;

    /* renamed from: f, reason: collision with root package name */
    public int f15317f;
    public boolean g;

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final boolean a(C0642fD c0642fD) {
        long j6 = c0642fD.f12108d ? this.e : this.f15316d;
        return j6 <= 0 || c0642fD.f12106b >= j6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void b(OD od, VE[] veArr, InterfaceC0951mG[] interfaceC0951mGArr) {
        int i6;
        int i7 = 0;
        this.f15317f = 0;
        while (true) {
            int length = veArr.length;
            if (i7 < 2) {
                if (interfaceC0951mGArr[i7] != null) {
                    int i8 = this.f15317f;
                    if (veArr[i7].f10581l != 1) {
                        i6 = 131072000;
                    } else {
                        i6 = 13107200;
                    }
                    this.f15317f = i8 + i6;
                }
                i7++;
            } else {
                this.f15313a.x(this.f15317f);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void c(OD od) {
        this.f15317f = 0;
        this.g = false;
        Im im = this.f15313a;
        synchronized (im) {
            im.x(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final boolean d(C0642fD c0642fD) {
        char c6;
        int i6;
        long j6 = c0642fD.f12106b;
        boolean z5 = true;
        if (j6 > this.f15315c) {
            c6 = 0;
        } else if (j6 < this.f15314b) {
            c6 = 2;
        } else {
            c6 = 1;
        }
        Im im = this.f15313a;
        synchronized (im) {
            i6 = im.f8763b * 65536;
        }
        int i7 = this.f15317f;
        if (c6 != 2 && (c6 != 1 || !this.g || i6 >= i7)) {
            z5 = false;
        }
        this.g = z5;
        return z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final long e() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void f(OD od) {
        this.f15317f = 0;
        this.g = false;
        Im im = this.f15313a;
        synchronized (im) {
            im.x(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final void g(OD od) {
        this.f15317f = 0;
        this.g = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0686gD
    public final Im i() {
        return this.f15313a;
    }
}
