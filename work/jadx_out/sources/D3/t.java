package D3;

import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f1013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1014b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1015c;

    public t(int i6, int i7, int i8) {
        this.f1013a = i6;
        this.f1014b = i7;
        this.f1015c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f1013a == tVar.f1013a && this.f1014b == tVar.f1014b && this.f1015c == tVar.f1015c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f1013a * 31) + this.f1014b) * 31) + this.f1015c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeometryKey(widthPx=");
        sb.append(this.f1013a);
        sb.append(", heightPx=");
        sb.append(this.f1014b);
        sb.append(", radiusPx=");
        return Up.p(sb, this.f1015c, ")");
    }
}
