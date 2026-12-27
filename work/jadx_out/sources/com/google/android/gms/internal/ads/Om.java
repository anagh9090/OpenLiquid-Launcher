package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class Om {

    /* renamed from: a, reason: collision with root package name */
    public final String f9639a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9640b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f9641c;

    public Om(String str, String str2, Drawable drawable) {
        if (str != null) {
            this.f9639a = str;
            if (str2 != null) {
                this.f9640b = str2;
                this.f9641c = drawable;
                return;
            }
            throw new NullPointerException("Null imageUrl");
        }
        throw new NullPointerException("Null advertiserName");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Om) {
            Om om = (Om) obj;
            if (this.f9639a.equals(om.f9639a) && this.f9640b.equals(om.f9640b)) {
                Drawable drawable = om.f9641c;
                Drawable drawable2 = this.f9641c;
                if (drawable2 != null ? drawable2.equals(drawable) : drawable == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((this.f9639a.hashCode() ^ 1000003) * 1000003) ^ this.f9640b.hashCode();
        Drawable drawable = this.f9641c;
        if (drawable == null) {
            hashCode = 0;
        } else {
            hashCode = drawable.hashCode();
        }
        return (hashCode2 * 1000003) ^ hashCode;
    }

    public final String toString() {
        return "OfflineAdAssets{advertiserName=" + this.f9639a + ", imageUrl=" + this.f9640b + ", icon=" + String.valueOf(this.f9641c) + "}";
    }
}
