package h5;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* loaded from: classes.dex */
public final class T implements WildcardType {

    /* renamed from: k, reason: collision with root package name */
    public final Type f21767k;

    /* renamed from: l, reason: collision with root package name */
    public final Type f21768l;

    public T(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length <= 1) {
            if (typeArr.length == 1) {
                if (typeArr2.length == 1) {
                    typeArr2[0].getClass();
                    U.b(typeArr2[0]);
                    if (typeArr[0] == Object.class) {
                        this.f21768l = typeArr2[0];
                        this.f21767k = Object.class;
                        return;
                    }
                    throw new IllegalArgumentException();
                }
                typeArr[0].getClass();
                U.b(typeArr[0]);
                this.f21768l = null;
                this.f21767k = typeArr[0];
                return;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WildcardType) && U.c(this, (WildcardType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f21768l;
        if (type != null) {
            return new Type[]{type};
        }
        return U.f21769a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f21767k};
    }

    public final int hashCode() {
        int i6;
        Type type = this.f21768l;
        if (type != null) {
            i6 = type.hashCode() + 31;
        } else {
            i6 = 1;
        }
        return i6 ^ (this.f21767k.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f21768l;
        if (type != null) {
            return "? super " + U.p(type);
        }
        Type type2 = this.f21767k;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + U.p(type2);
    }
}
