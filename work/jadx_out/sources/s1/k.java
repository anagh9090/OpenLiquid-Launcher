package s1;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public Class f23990a;

    /* renamed from: b, reason: collision with root package name */
    public Class f23991b;

    /* renamed from: c, reason: collision with root package name */
    public Class f23992c;

    public k(Class cls, Class cls2, Class cls3) {
        this.f23990a = cls;
        this.f23991b = cls2;
        this.f23992c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f23990a.equals(kVar.f23990a) && this.f23991b.equals(kVar.f23991b) && m.b(this.f23992c, kVar.f23992c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f23991b.hashCode() + (this.f23990a.hashCode() * 31)) * 31;
        Class cls = this.f23992c;
        if (cls != null) {
            i6 = cls.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f23990a + ", second=" + this.f23991b + '}';
    }
}
