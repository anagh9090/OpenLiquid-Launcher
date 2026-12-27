package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.jt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839jt {

    /* renamed from: a, reason: collision with root package name */
    public final String f12716a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12717b;

    public C0839jt(String str, String str2) {
        this.f12716a = str;
        this.f12717b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0839jt) {
            C0839jt c0839jt = (C0839jt) obj;
            String str = this.f12716a;
            if (str != null ? str.equals(c0839jt.f12716a) : c0839jt.f12716a == null) {
                String str2 = this.f12717b;
                if (str2 != null ? str2.equals(c0839jt.f12717b) : c0839jt.f12717b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        String str = this.f12716a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        String str2 = this.f12717b;
        if (str2 != null) {
            i6 = str2.hashCode();
        }
        return i6 ^ ((hashCode ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayDisplayDismissRequest{sessionToken=");
        sb.append(this.f12716a);
        sb.append(", appId=");
        return Up.q(sb, this.f12717b, "}");
    }
}
