package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ss, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1233ss {

    /* renamed from: a, reason: collision with root package name */
    public final String f14170a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14171b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14172c;

    public C1233ss(String str, boolean z5, boolean z6) {
        this.f14170a = str;
        this.f14171b = z5;
        this.f14172c = z6;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C1233ss) {
                C1233ss c1233ss = (C1233ss) obj;
                if (this.f14170a.equals(c1233ss.f14170a) && this.f14171b == c1233ss.f14171b && this.f14172c == c1233ss.f14172c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f14170a.hashCode() ^ 1000003;
        int i7 = 1231;
        if (true != this.f14171b) {
            i6 = 1237;
        } else {
            i6 = 1231;
        }
        int i8 = ((hashCode * 1000003) ^ i6) * 1000003;
        if (true != this.f14172c) {
            i7 = 1237;
        }
        return i8 ^ i7;
    }

    public final String toString() {
        return "AdShield2Options{clientVersion=" + this.f14170a + ", shouldGetAdvertisingId=" + this.f14171b + ", isGooglePlayServicesAvailable=" + this.f14172c + "}";
    }
}
