package Q0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public String f2674a;

    /* renamed from: b, reason: collision with root package name */
    public int f2675b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f2675b != hVar.f2675b) {
                return false;
            }
            return this.f2674a.equals(hVar.f2674a);
        }
        return false;
    }

    public final int hashCode() {
        return u.f.a(this.f2675b) + (this.f2674a.hashCode() * 31);
    }
}
