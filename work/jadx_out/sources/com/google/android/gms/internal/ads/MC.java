package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class MC {

    /* renamed from: a, reason: collision with root package name */
    public final long f9290a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9291b;

    /* renamed from: c, reason: collision with root package name */
    public long f9292c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public long f9293d = -9223372036854775807L;

    /* renamed from: f, reason: collision with root package name */
    public long f9294f = -9223372036854775807L;
    public long g = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public float f9296i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    public long f9297j = -9223372036854775807L;
    public long e = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f9295h = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public long f9298k = -9223372036854775807L;

    /* renamed from: l, reason: collision with root package name */
    public long f9299l = -9223372036854775807L;

    public /* synthetic */ MC(long j6, long j7) {
        this.f9290a = j6;
        this.f9291b = j7;
    }

    public final long a() {
        return this.f9295h;
    }

    public final void b() {
        long j6 = this.f9295h;
        if (j6 == -9223372036854775807L) {
            return;
        }
        long j7 = j6 + this.f9291b;
        this.f9295h = j7;
        long j8 = this.g;
        if (j8 != -9223372036854775807L && j7 > j8) {
            this.f9295h = j8;
        }
        this.f9297j = -9223372036854775807L;
    }

    public final void c() {
        long j6;
        long j7 = this.f9292c;
        if (j7 != -9223372036854775807L) {
            j6 = this.f9293d;
            if (j6 == -9223372036854775807L) {
                long j8 = this.f9294f;
                if (j8 != -9223372036854775807L && j7 < j8) {
                    j7 = j8;
                }
                j6 = this.g;
                if (j6 == -9223372036854775807L || j7 <= j6) {
                    j6 = j7;
                }
            }
        } else {
            j6 = -9223372036854775807L;
        }
        if (this.e == j6) {
            return;
        }
        this.e = j6;
        this.f9295h = j6;
        this.f9298k = -9223372036854775807L;
        this.f9299l = -9223372036854775807L;
        this.f9297j = -9223372036854775807L;
    }
}
