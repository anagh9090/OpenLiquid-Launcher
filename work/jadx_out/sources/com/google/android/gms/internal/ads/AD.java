package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class AD {

    /* renamed from: c, reason: collision with root package name */
    public static final AD f7170c;

    /* renamed from: a, reason: collision with root package name */
    public final long f7171a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7172b;

    static {
        AD ad = new AD(0L, 0L);
        new AD(Long.MAX_VALUE, Long.MAX_VALUE);
        new AD(Long.MAX_VALUE, 0L);
        new AD(0L, Long.MAX_VALUE);
        f7170c = ad;
    }

    public AD(long j6, long j7) {
        boolean z5;
        if (j6 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        K.M(j7 >= 0);
        this.f7171a = j6;
        this.f7172b = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AD.class == obj.getClass()) {
            AD ad = (AD) obj;
            if (this.f7171a == ad.f7171a && this.f7172b == ad.f7172b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f7171a) * 31) + ((int) this.f7172b);
    }
}
