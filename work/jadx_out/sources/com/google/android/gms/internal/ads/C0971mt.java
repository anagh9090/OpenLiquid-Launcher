package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.mt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0971mt {

    /* renamed from: a, reason: collision with root package name */
    public final int f13173a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13174b;

    public C0971mt(int i6, String str) {
        this.f13173a = i6;
        this.f13174b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0971mt) {
            C0971mt c0971mt = (C0971mt) obj;
            if (this.f13173a == c0971mt.f13173a) {
                String str = c0971mt.f13174b;
                String str2 = this.f13174b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f13174b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode ^ ((this.f13173a ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayState{statusCode=");
        sb.append(this.f13173a);
        sb.append(", sessionToken=");
        return Up.q(sb, this.f13174b, "}");
    }
}
