package D3;

import com.google.android.gms.internal.ads.Up;

/* renamed from: D3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0056a {

    /* renamed from: a, reason: collision with root package name */
    public final int f888a;

    /* renamed from: b, reason: collision with root package name */
    public final int f889b;

    /* renamed from: c, reason: collision with root package name */
    public final int f890c;

    public C0056a(int i6, int i7, int i8) {
        this.f888a = i6;
        this.f889b = i7;
        this.f890c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0056a)) {
            return false;
        }
        C0056a c0056a = (C0056a) obj;
        if (this.f888a == c0056a.f888a && this.f889b == c0056a.f889b && this.f890c == c0056a.f890c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f888a * 31) + this.f889b) * 31) + this.f890c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeometryKey(widthPx=");
        sb.append(this.f888a);
        sb.append(", heightPx=");
        sb.append(this.f889b);
        sb.append(", radiusPx=");
        return Up.p(sb, this.f890c, ")");
    }
}
