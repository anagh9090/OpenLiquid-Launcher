package o0;

import com.google.android.gms.internal.ads.Up;

/* renamed from: o0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1982c {

    /* renamed from: a, reason: collision with root package name */
    public final long f23249a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23250b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23251c;

    public C1982c(int i6, long j6, long j7) {
        this.f23249a = j6;
        this.f23250b = j7;
        this.f23251c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1982c)) {
            return false;
        }
        C1982c c1982c = (C1982c) obj;
        if (this.f23249a == c1982c.f23249a && this.f23250b == c1982c.f23250b && this.f23251c == c1982c.f23251c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f23249a;
        int i6 = ((int) (j6 ^ (j6 >>> 32))) * 31;
        long j7 = this.f23250b;
        return ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f23251c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaxonomyVersion=");
        sb.append(this.f23249a);
        sb.append(", ModelVersion=");
        sb.append(this.f23250b);
        sb.append(", TopicCode=");
        return "Topic { " + Up.p(sb, this.f23251c, " }");
    }
}
