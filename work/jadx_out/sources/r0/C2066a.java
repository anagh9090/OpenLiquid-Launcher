package r0;

/* renamed from: r0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2066a {

    /* renamed from: a, reason: collision with root package name */
    public int f23635a;

    /* renamed from: b, reason: collision with root package name */
    public int f23636b;

    /* renamed from: c, reason: collision with root package name */
    public Object f23637c;

    /* renamed from: d, reason: collision with root package name */
    public int f23638d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2066a) {
                C2066a c2066a = (C2066a) obj;
                int i6 = this.f23635a;
                if (i6 == c2066a.f23635a) {
                    if (i6 != 8 || Math.abs(this.f23638d - this.f23636b) != 1 || this.f23638d != c2066a.f23636b || this.f23636b != c2066a.f23638d) {
                        if (this.f23638d == c2066a.f23638d && this.f23636b == c2066a.f23636b) {
                            Object obj2 = this.f23637c;
                            if (obj2 != null) {
                                if (!obj2.equals(c2066a.f23637c)) {
                                    return false;
                                }
                            } else if (c2066a.f23637c != null) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f23635a * 31) + this.f23636b) * 31) + this.f23638d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i6 = this.f23635a;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 4) {
                    if (i6 != 8) {
                        str = "??";
                    } else {
                        str = "mv";
                    }
                } else {
                    str = "up";
                }
            } else {
                str = "rm";
            }
        } else {
            str = "add";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f23636b);
        sb.append("c:");
        sb.append(this.f23638d);
        sb.append(",p:");
        sb.append(this.f23637c);
        sb.append("]");
        return sb.toString();
    }
}
