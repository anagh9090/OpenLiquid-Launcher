package N;

import java.util.Objects;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2164a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2165b;

    public a(Object obj, Object obj2) {
        this.f2164a = obj;
        this.f2165b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Objects.equals(aVar.f2164a, this.f2164a) || !Objects.equals(aVar.f2165b, this.f2165b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f2164a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        Object obj2 = this.f2165b;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i6 ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f2164a + " " + this.f2165b + "}";
    }
}
