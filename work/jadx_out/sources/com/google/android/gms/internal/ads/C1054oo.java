package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.oo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1054oo {

    /* renamed from: c, reason: collision with root package name */
    public static final C1054oo f13436c = new C1054oo(-1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f13437a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13438b;

    static {
        new C1054oo(0, 0);
    }

    public C1054oo(int i6, int i7) {
        boolean z5 = false;
        if ((i6 == -1 || i6 >= 0) && (i7 == -1 || i7 >= 0)) {
            z5 = true;
        }
        K.M(z5);
        this.f13437a = i6;
        this.f13438b = i7;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1054oo) {
            C1054oo c1054oo = (C1054oo) obj;
            if (this.f13437a == c1054oo.f13437a && this.f13438b == c1054oo.f13438b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f13437a;
        return ((i6 >>> 16) | (i6 << 16)) ^ this.f13438b;
    }

    public final String toString() {
        return this.f13437a + "x" + this.f13438b;
    }
}
