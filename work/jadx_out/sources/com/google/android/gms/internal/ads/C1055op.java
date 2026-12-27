package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.op, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1055op {

    /* renamed from: a, reason: collision with root package name */
    public long f13439a;

    /* renamed from: b, reason: collision with root package name */
    public long f13440b;

    /* renamed from: c, reason: collision with root package name */
    public long f13441c;

    /* renamed from: d, reason: collision with root package name */
    public final ThreadLocal f13442d = new ThreadLocal();

    public C1055op() {
        f(0L);
    }

    public final synchronized long a(long j6) {
        try {
            if (!g()) {
                long j7 = this.f13439a;
                if (j7 == 9223372036854775806L) {
                    Long l2 = (Long) this.f13442d.get();
                    if (l2 != null) {
                        j7 = l2.longValue();
                    } else {
                        throw null;
                    }
                }
                this.f13440b = j7 - j6;
                notifyAll();
            }
            this.f13441c = j6;
        } catch (Throwable th) {
            throw th;
        }
        return j6 + this.f13440b;
    }

    public final synchronized long b(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j7 = this.f13441c;
            if (j7 != -9223372036854775807L) {
                long j8 = (j7 * 90000) / 1000000;
                long j9 = (4294967296L + j8) / 8589934592L;
                long j10 = (((-1) + j9) * 8589934592L) + j6;
                long j11 = (j9 * 8589934592L) + j6;
                if (Math.abs(j10 - j8) < Math.abs(j11 - j8)) {
                    j6 = j10;
                } else {
                    j6 = j11;
                }
            }
            return a((j6 * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long c(long j6) {
        long j7;
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j8 = this.f13441c;
        if (j8 != -9223372036854775807L) {
            long j9 = (j8 * 90000) / 1000000;
            long j10 = j9 / 8589934592L;
            Long.signum(j10);
            long j11 = (j10 * 8589934592L) + j6;
            j7 = ((j10 + 1) * 8589934592L) + j6;
            if (j11 >= j9) {
                j7 = j11;
            }
        } else {
            j7 = j6;
        }
        return a((j7 * 1000000) / 90000);
    }

    public final synchronized long d() {
        long j6 = this.f13439a;
        if (j6 == Long.MAX_VALUE || j6 == 9223372036854775806L) {
            return -9223372036854775807L;
        }
        return j6;
    }

    public final synchronized long e() {
        return this.f13440b;
    }

    public final synchronized void f(long j6) {
        this.f13439a = j6;
        this.f13440b = j6 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f13441c = -9223372036854775807L;
    }

    public final synchronized boolean g() {
        return this.f13440b != -9223372036854775807L;
    }
}
