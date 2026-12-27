package Z2;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c implements WildcardType, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Type f4338k;

    /* renamed from: l, reason: collision with root package name */
    public final Type f4339l;

    public c(Type[] typeArr, Type[] typeArr2) {
        boolean z5;
        boolean z6;
        if (typeArr2.length <= 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        d.b(z5);
        if (typeArr.length == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        d.b(z6);
        if (typeArr2.length == 1) {
            Objects.requireNonNull(typeArr2[0]);
            d.c(typeArr2[0]);
            d.b(typeArr[0] == Object.class);
            this.f4339l = d.a(typeArr2[0]);
            this.f4338k = Object.class;
            return;
        }
        Objects.requireNonNull(typeArr[0]);
        d.c(typeArr[0]);
        this.f4339l = null;
        this.f4338k = d.a(typeArr[0]);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WildcardType) && d.d(this, (WildcardType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f4339l;
        if (type != null) {
            return new Type[]{type};
        }
        return d.f4340a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f4338k};
    }

    public final int hashCode() {
        int i6;
        Type type = this.f4339l;
        if (type != null) {
            i6 = type.hashCode() + 31;
        } else {
            i6 = 1;
        }
        return i6 ^ (this.f4338k.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f4339l;
        if (type != null) {
            return "? super " + d.i(type);
        }
        Type type2 = this.f4338k;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + d.i(type2);
    }
}
