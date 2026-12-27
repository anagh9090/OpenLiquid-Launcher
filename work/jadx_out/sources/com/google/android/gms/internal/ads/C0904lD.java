package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.lD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0904lD {

    /* renamed from: a, reason: collision with root package name */
    public final C1389wF f12918a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12919b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12920c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12921d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f12922f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f12923h;

    public C0904lD(C1389wF c1389wF, long j6, long j7, long j8, long j9, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        if (!z7 || z5) {
            z8 = true;
        } else {
            z8 = false;
        }
        K.M(z8);
        K.M(!z6 || z5);
        this.f12918a = c1389wF;
        this.f12919b = j6;
        this.f12920c = j7;
        this.f12921d = j8;
        this.e = j9;
        this.f12922f = z5;
        this.g = z6;
        this.f12923h = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0904lD.class == obj.getClass()) {
            C0904lD c0904lD = (C0904lD) obj;
            if (this.f12919b == c0904lD.f12919b && this.f12920c == c0904lD.f12920c && this.f12921d == c0904lD.f12921d && this.e == c0904lD.e && this.f12922f == c0904lD.f12922f && this.g == c0904lD.g && this.f12923h == c0904lD.f12923h && AbstractC1230sp.c(this.f12918a, c0904lD.f12918a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.f12918a.hashCode() + 527) * 31) + ((int) this.f12919b)) * 31) + ((int) this.f12920c)) * 31) + ((int) this.f12921d)) * 31) + ((int) this.e)) * 961) + (this.f12922f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f12923h ? 1 : 0);
    }
}
