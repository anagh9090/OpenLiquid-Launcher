package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* renamed from: com.google.android.gms.internal.ads.hu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0754hu extends Hu implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final B2 f12408k;

    public C0754hu(B2 b2) {
        this.f12408k = b2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f12408k.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0754hu) {
            return this.f12408k.equals(((C0754hu) obj).f12408k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12408k.hashCode();
    }

    public final String toString() {
        return this.f12408k.toString();
    }
}
