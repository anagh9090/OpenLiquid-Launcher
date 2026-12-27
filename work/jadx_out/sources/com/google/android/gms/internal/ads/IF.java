package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class IF {

    /* renamed from: a, reason: collision with root package name */
    public final int f8733a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8734b;

    public IF(int i6, boolean z5) {
        this.f8733a = i6;
        this.f8734b = z5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && IF.class == obj.getClass()) {
                IF r32 = (IF) obj;
                if (this.f8733a == r32.f8733a && this.f8734b == r32.f8734b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.f8733a * 31) + (this.f8734b ? 1 : 0);
    }
}
