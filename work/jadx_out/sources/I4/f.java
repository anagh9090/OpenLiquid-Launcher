package I4;

/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f1740a;

    public f(Class cls) {
        this.f1740a = cls;
    }

    @Override // I4.a
    public final Class a() {
        return this.f1740a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (d.a(this.f1740a, ((f) obj).f1740a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1740a.hashCode();
    }

    public final String toString() {
        return this.f1740a.toString() + " (Kotlin reflection is not available)";
    }
}
