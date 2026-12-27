package v4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class b implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Object f24392k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f24393l;

    public b(Object obj, Object obj2) {
        this.f24392k = obj;
        this.f24393l = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (I4.d.a(this.f24392k, bVar.f24392k) && I4.d.a(this.f24393l, bVar.f24393l)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6 = 0;
        Object obj = this.f24392k;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        Object obj2 = this.f24393l;
        if (obj2 != null) {
            i6 = obj2.hashCode();
        }
        return i7 + i6;
    }

    public final String toString() {
        return "(" + this.f24392k + ", " + this.f24393l + ')';
    }
}
