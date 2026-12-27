package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class DG {

    /* renamed from: a, reason: collision with root package name */
    public long f7629a;

    /* renamed from: b, reason: collision with root package name */
    public long f7630b;

    /* renamed from: c, reason: collision with root package name */
    public long f7631c;

    /* renamed from: d, reason: collision with root package name */
    public long f7632d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f7633f;
    public final boolean[] g = new boolean[15];

    /* renamed from: h, reason: collision with root package name */
    public int f7634h;

    public final void a(long j6) {
        long j7 = this.f7632d;
        if (j7 == 0) {
            this.f7629a = j6;
        } else if (j7 == 1) {
            long j8 = j6 - this.f7629a;
            this.f7630b = j8;
            this.f7633f = j8;
            this.e = 1L;
        } else {
            long j9 = j6 - this.f7631c;
            long abs = Math.abs(j9 - this.f7630b);
            boolean[] zArr = this.g;
            int i6 = (int) (j7 % 15);
            if (abs <= 1000000) {
                this.e++;
                this.f7633f += j9;
                if (zArr[i6]) {
                    zArr[i6] = false;
                    this.f7634h--;
                }
            } else if (!zArr[i6]) {
                zArr[i6] = true;
                this.f7634h++;
            }
        }
        this.f7632d++;
        this.f7631c = j6;
    }

    public final void b() {
        this.f7632d = 0L;
        this.e = 0L;
        this.f7633f = 0L;
        this.f7634h = 0;
        Arrays.fill(this.g, false);
    }

    public final boolean c() {
        return this.f7632d > 15 && this.f7634h == 0;
    }
}
