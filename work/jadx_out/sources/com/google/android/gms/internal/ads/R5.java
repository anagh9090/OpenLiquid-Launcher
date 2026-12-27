package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class R5 {

    /* renamed from: a, reason: collision with root package name */
    public final long f9950a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9951b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9952c;

    public R5(int i6, long j6, String str) {
        this.f9950a = j6;
        this.f9951b = str;
        this.f9952c = i6;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof R5)) {
            R5 r5 = (R5) obj;
            if (r5.f9950a == this.f9950a && r5.f9952c == this.f9952c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (int) this.f9950a;
    }
}
