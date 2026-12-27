package Z2;

import java.io.Serializable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Objects;

/* loaded from: classes.dex */
public final class a implements GenericArrayType, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Type f4334k;

    public a(Type type) {
        Objects.requireNonNull(type);
        this.f4334k = d.a(type);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof GenericArrayType) && d.d(this, (GenericArrayType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f4334k;
    }

    public final int hashCode() {
        return this.f4334k.hashCode();
    }

    public final String toString() {
        return d.i(this.f4334k) + "[]";
    }
}
