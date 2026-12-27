package o0;

/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1980a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f23247a;

    public C1980a(boolean z5) {
        this.f23247a = z5;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1980a) {
                C1980a c1980a = (C1980a) obj;
                c1980a.getClass();
                if (this.f23247a == c1980a.f23247a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        if (this.f23247a) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return 1169068184 + i6;
    }

    public final String toString() {
        return "GetTopicsRequest: adsSdkName=com.google.android.gms.ads, shouldRecordObservation=" + this.f23247a;
    }
}
