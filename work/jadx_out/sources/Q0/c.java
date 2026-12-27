package Q0;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f2666a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f2667b;

    public c(String str, long j6) {
        this.f2666a = str;
        this.f2667b = Long.valueOf(j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!this.f2666a.equals(cVar.f2666a)) {
            return false;
        }
        Long l2 = cVar.f2667b;
        Long l5 = this.f2667b;
        if (l5 != null) {
            return l5.equals(l2);
        }
        if (l2 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f2666a.hashCode() * 31;
        Long l2 = this.f2667b;
        if (l2 != null) {
            i6 = l2.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }
}
