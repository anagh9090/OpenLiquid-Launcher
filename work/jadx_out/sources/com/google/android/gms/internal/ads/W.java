package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: c, reason: collision with root package name */
    public static final W f10748c = new W(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f10749a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10750b;

    public W(long j6, long j7) {
        this.f10749a = j6;
        this.f10750b = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && W.class == obj.getClass()) {
            W w5 = (W) obj;
            if (this.f10749a == w5.f10749a && this.f10750b == w5.f10750b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f10749a) * 31) + ((int) this.f10750b);
    }

    public final String toString() {
        return "[timeUs=" + this.f10749a + ", position=" + this.f10750b + "]";
    }
}
