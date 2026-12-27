package V1;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final m2.h f3704a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3705b;

    public g(m2.h hVar, String str) {
        this.f3704a = hVar;
        this.f3705b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g) {
                g gVar = (g) obj;
                if (this.f3704a == gVar.f3704a && this.f3705b.equals(gVar.f3705b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3705b.hashCode() + (System.identityHashCode(this.f3704a) * 31);
    }
}
