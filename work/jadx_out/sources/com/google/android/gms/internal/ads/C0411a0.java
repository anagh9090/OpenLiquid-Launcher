package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0411a0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f11282a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f11283b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11284c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11285d;

    public C0411a0(int i6, int i7, int i8, byte[] bArr) {
        this.f11282a = i6;
        this.f11283b = bArr;
        this.f11284c = i7;
        this.f11285d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0411a0.class == obj.getClass()) {
            C0411a0 c0411a0 = (C0411a0) obj;
            if (this.f11282a == c0411a0.f11282a && this.f11284c == c0411a0.f11284c && this.f11285d == c0411a0.f11285d && Arrays.equals(this.f11283b, c0411a0.f11283b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f11283b) + (this.f11282a * 31)) * 31) + this.f11284c) * 31) + this.f11285d;
    }
}
