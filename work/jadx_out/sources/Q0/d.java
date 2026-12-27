package Q0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f2668a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2669b;

    public d(String str, int i6) {
        this.f2668a = str;
        this.f2669b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f2669b != dVar.f2669b) {
            return false;
        }
        return this.f2668a.equals(dVar.f2668a);
    }

    public final int hashCode() {
        return (this.f2668a.hashCode() * 31) + this.f2669b;
    }
}
