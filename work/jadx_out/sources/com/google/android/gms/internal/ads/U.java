package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final W f10361a;

    /* renamed from: b, reason: collision with root package name */
    public final W f10362b;

    public U(W w5, W w6) {
        this.f10361a = w5;
        this.f10362b = w6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U.class == obj.getClass()) {
            U u4 = (U) obj;
            if (this.f10361a.equals(u4.f10361a) && this.f10362b.equals(u4.f10362b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10362b.hashCode() + (this.f10361a.hashCode() * 31);
    }

    public final String toString() {
        String concat;
        W w5 = this.f10361a;
        String w6 = w5.toString();
        W w7 = this.f10362b;
        if (w5.equals(w7)) {
            concat = "";
        } else {
            concat = ", ".concat(w7.toString());
        }
        return "[" + w6 + concat + "]";
    }
}
