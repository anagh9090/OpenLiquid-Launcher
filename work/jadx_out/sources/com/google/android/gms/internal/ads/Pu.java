package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class Pu extends Hu implements Serializable {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return C0863kG.f12781j.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Pu) {
            C0754hu c0754hu = C0863kG.f12781j;
            ((Pu) obj).getClass();
            return c0754hu.equals(c0754hu);
        }
        return false;
    }

    public final int hashCode() {
        return -C0863kG.f12781j.hashCode();
    }

    public final String toString() {
        return C0863kG.f12781j.toString().concat(".reverse()");
    }
}
