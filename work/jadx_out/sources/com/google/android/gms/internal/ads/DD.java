package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class DD {

    /* renamed from: a, reason: collision with root package name */
    public final long f7613a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0519ce f7614b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7615c;

    /* renamed from: d, reason: collision with root package name */
    public final C1389wF f7616d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0519ce f7617f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final C1389wF f7618h;

    /* renamed from: i, reason: collision with root package name */
    public final long f7619i;

    /* renamed from: j, reason: collision with root package name */
    public final long f7620j;

    public DD(long j6, AbstractC0519ce abstractC0519ce, int i6, C1389wF c1389wF, long j7, AbstractC0519ce abstractC0519ce2, int i7, C1389wF c1389wF2, long j8, long j9) {
        this.f7613a = j6;
        this.f7614b = abstractC0519ce;
        this.f7615c = i6;
        this.f7616d = c1389wF;
        this.e = j7;
        this.f7617f = abstractC0519ce2;
        this.g = i7;
        this.f7618h = c1389wF2;
        this.f7619i = j8;
        this.f7620j = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DD.class == obj.getClass()) {
            DD dd = (DD) obj;
            if (this.f7613a == dd.f7613a && this.f7615c == dd.f7615c && this.e == dd.e && this.g == dd.g && this.f7619i == dd.f7619i && this.f7620j == dd.f7620j && Ct.u(this.f7614b, dd.f7614b) && Ct.u(this.f7616d, dd.f7616d) && Ct.u(this.f7617f, dd.f7617f) && Ct.u(this.f7618h, dd.f7618h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f7613a), this.f7614b, Integer.valueOf(this.f7615c), this.f7616d, Long.valueOf(this.e), this.f7617f, Integer.valueOf(this.g), this.f7618h, Long.valueOf(this.f7619i), Long.valueOf(this.f7620j)});
    }
}
