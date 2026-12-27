package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class LC {

    /* renamed from: a, reason: collision with root package name */
    public final String f9152a;

    /* renamed from: b, reason: collision with root package name */
    public final A0 f9153b;

    /* renamed from: c, reason: collision with root package name */
    public final A0 f9154c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9155d;
    public final int e;

    public LC(String str, A0 a02, A0 a03, int i6, int i7) {
        boolean z5 = true;
        if (i6 != 0) {
            if (i7 == 0) {
                i7 = 0;
            } else {
                z5 = false;
            }
        }
        K.M(z5);
        if (!TextUtils.isEmpty(str)) {
            this.f9152a = str;
            this.f9153b = a02;
            a03.getClass();
            this.f9154c = a03;
            this.f9155d = i6;
            this.e = i7;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LC.class == obj.getClass()) {
            LC lc = (LC) obj;
            if (this.f9155d == lc.f9155d && this.e == lc.e && this.f9152a.equals(lc.f9152a) && this.f9153b.equals(lc.f9153b) && this.f9154c.equals(lc.f9154c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9154c.hashCode() + ((this.f9153b.hashCode() + ((this.f9152a.hashCode() + ((((this.f9155d + 527) * 31) + this.e) * 31)) * 31)) * 31);
    }
}
