package N0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2169a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2170b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2171c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2172d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2169a == aVar.f2169a && this.f2170b == aVar.f2170b && this.f2171c == aVar.f2171c && this.f2172d == aVar.f2172d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, boolean] */
    public final int hashCode() {
        boolean z5 = this.f2170b;
        ?? r12 = this.f2169a;
        int i6 = r12;
        if (z5) {
            i6 = r12 + 16;
        }
        int i7 = i6;
        if (this.f2171c) {
            i7 = i6 + 256;
        }
        if (this.f2172d) {
            return i7 + 4096;
        }
        return i7;
    }

    public final String toString() {
        return "[ Connected=" + this.f2169a + " Validated=" + this.f2170b + " Metered=" + this.f2171c + " NotRoaming=" + this.f2172d + " ]";
    }
}
