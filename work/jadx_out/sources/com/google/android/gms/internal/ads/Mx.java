package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Mx {

    /* renamed from: a, reason: collision with root package name */
    public final C0974mw f9393a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9394b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9395c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9396d;

    public /* synthetic */ Mx(C0974mw c0974mw, int i6, String str, String str2) {
        this.f9393a = c0974mw;
        this.f9394b = i6;
        this.f9395c = str;
        this.f9396d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Mx)) {
            return false;
        }
        Mx mx = (Mx) obj;
        if (this.f9393a != mx.f9393a || this.f9394b != mx.f9394b || !this.f9395c.equals(mx.f9395c) || !this.f9396d.equals(mx.f9396d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f9393a, Integer.valueOf(this.f9394b), this.f9395c, this.f9396d);
    }

    public final String toString() {
        return "(status=" + this.f9393a + ", keyId=" + this.f9394b + ", keyType='" + this.f9395c + "', keyPrefix='" + this.f9396d + "')";
    }
}
