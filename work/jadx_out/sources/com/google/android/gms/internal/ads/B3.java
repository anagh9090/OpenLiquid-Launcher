package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class B3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7288a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7289b;

    public B3(String str, String str2) {
        this.f7288a = str;
        this.f7289b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && B3.class == obj.getClass()) {
            B3 b32 = (B3) obj;
            if (TextUtils.equals(this.f7288a, b32.f7288a) && TextUtils.equals(this.f7289b, b32.f7289b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7289b.hashCode() + (this.f7288a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Header[name=");
        sb.append(this.f7288a);
        sb.append(",value=");
        return Up.q(sb, this.f7289b, "]");
    }
}
