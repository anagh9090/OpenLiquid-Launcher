package h5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class Q implements GenericArrayType {

    /* renamed from: k, reason: collision with root package name */
    public final Type f21763k;

    public Q(Type type) {
        this.f21763k = type;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof GenericArrayType) && U.c(this, (GenericArrayType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f21763k;
    }

    public final int hashCode() {
        return this.f21763k.hashCode();
    }

    public final String toString() {
        return U.p(this.f21763k) + "[]";
    }
}
