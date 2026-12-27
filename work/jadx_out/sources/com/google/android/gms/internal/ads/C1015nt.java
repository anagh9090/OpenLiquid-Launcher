package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.nt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1015nt {

    /* renamed from: a, reason: collision with root package name */
    public final String f13304a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13305b;

    public C1015nt(String str, String str2) {
        this.f13304a = str;
        this.f13305b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1015nt) {
            C1015nt c1015nt = (C1015nt) obj;
            String str = this.f13304a;
            if (str != null ? str.equals(c1015nt.f13304a) : c1015nt.f13304a == null) {
                String str2 = this.f13305b;
                if (str2 != null ? str2.equals(c1015nt.f13305b) : c1015nt.f13305b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        String str = this.f13304a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        String str2 = this.f13305b;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return i6 ^ ((hashCode ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayUpdateRequest{sessionToken=");
        sb.append(this.f13304a);
        sb.append(", appId=");
        return Up.q(sb, this.f13305b, "}");
    }
}
