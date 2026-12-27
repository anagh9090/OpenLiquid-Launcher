package h5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class S implements ParameterizedType {

    /* renamed from: k, reason: collision with root package name */
    public final Type f21764k;

    /* renamed from: l, reason: collision with root package name */
    public final Type f21765l;

    /* renamed from: m, reason: collision with root package name */
    public final Type[] f21766m;

    public S(Type type, Type type2, Type... typeArr) {
        boolean z5;
        if (type2 instanceof Class) {
            if (type == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            U.b(type3);
        }
        this.f21764k = type;
        this.f21765l = type2;
        this.f21766m = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && U.c(this, (ParameterizedType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f21766m.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f21764k;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f21765l;
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f21766m) ^ this.f21765l.hashCode();
        Type type = this.f21764k;
        if (type != null) {
            i6 = type.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        Type[] typeArr = this.f21766m;
        int length = typeArr.length;
        Type type = this.f21765l;
        if (length == 0) {
            return U.p(type);
        }
        StringBuilder sb = new StringBuilder((typeArr.length + 1) * 30);
        sb.append(U.p(type));
        sb.append("<");
        sb.append(U.p(typeArr[0]));
        for (int i6 = 1; i6 < typeArr.length; i6++) {
            sb.append(", ");
            sb.append(U.p(typeArr[i6]));
        }
        sb.append(">");
        return sb.toString();
    }
}
