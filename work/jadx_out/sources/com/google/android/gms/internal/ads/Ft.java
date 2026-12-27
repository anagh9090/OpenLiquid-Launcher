package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public final class Ft implements Serializable, Et {

    /* renamed from: k, reason: collision with root package name */
    public final List f8229k;

    public final boolean equals(Object obj) {
        if (obj instanceof Ft) {
            return this.f8229k.equals(((Ft) obj).f8229k);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8229k.hashCode() + 306654252;
    }

    @Override // com.google.android.gms.internal.ads.Et
    public final boolean k(Object obj) {
        int i6 = 0;
        while (true) {
            List list = this.f8229k;
            if (i6 < list.size()) {
                if (!((Et) list.get(i6)).k(obj)) {
                    return false;
                }
                i6++;
            } else {
                return true;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z5 = true;
        for (Object obj : this.f8229k) {
            if (!z5) {
                sb.append(',');
            }
            sb.append(obj);
            z5 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
