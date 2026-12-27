package Z2;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements ParameterizedType, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Type f4335k;

    /* renamed from: l, reason: collision with root package name */
    public final Type f4336l;

    /* renamed from: m, reason: collision with root package name */
    public final Type[] f4337m;

    public b(Type type, Type type2, Type... typeArr) {
        Type a6;
        boolean z5;
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z6 = true;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (type == null && !z5) {
                z6 = false;
            }
            d.b(z6);
        }
        if (type == null) {
            a6 = null;
        } else {
            a6 = d.a(type);
        }
        this.f4335k = a6;
        this.f4336l = d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f4337m = typeArr2;
        int length = typeArr2.length;
        for (int i6 = 0; i6 < length; i6++) {
            Objects.requireNonNull(this.f4337m[i6]);
            d.c(this.f4337m[i6]);
            Type[] typeArr3 = this.f4337m;
            typeArr3[i6] = d.a(typeArr3[i6]);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && d.d(this, (ParameterizedType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f4337m.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f4335k;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f4336l;
    }

    public final int hashCode() {
        int i6;
        int hashCode = Arrays.hashCode(this.f4337m) ^ this.f4336l.hashCode();
        Type type = this.f4335k;
        if (type != null) {
            i6 = type.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        Type[] typeArr = this.f4337m;
        int length = typeArr.length;
        Type type = this.f4336l;
        if (length == 0) {
            return d.i(type);
        }
        StringBuilder sb = new StringBuilder((length + 1) * 30);
        sb.append(d.i(type));
        sb.append("<");
        sb.append(d.i(typeArr[0]));
        for (int i6 = 1; i6 < length; i6++) {
            sb.append(", ");
            sb.append(d.i(typeArr[i6]));
        }
        sb.append(">");
        return sb.toString();
    }
}
