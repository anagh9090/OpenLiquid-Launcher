package H;

import android.graphics.Insets;

/* loaded from: classes.dex */
public final class b {
    public static final b e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f1411a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1412b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1413c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1414d;

    public b(int i6, int i7, int i8, int i9) {
        this.f1411a = i6;
        this.f1412b = i7;
        this.f1413c = i8;
        this.f1414d = i9;
    }

    public static b a(int i6, int i7, int i8, int i9) {
        if (i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return e;
        }
        return new b(i6, i7, i8, i9);
    }

    public static b b(Insets insets) {
        int i6;
        int i7;
        int i8;
        int i9;
        i6 = insets.left;
        i7 = insets.top;
        i8 = insets.right;
        i9 = insets.bottom;
        return a(i6, i7, i8, i9);
    }

    public final Insets c() {
        return D.h.c(this.f1411a, this.f1412b, this.f1413c, this.f1414d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f1414d == bVar.f1414d && this.f1411a == bVar.f1411a && this.f1413c == bVar.f1413c && this.f1412b == bVar.f1412b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f1411a * 31) + this.f1412b) * 31) + this.f1413c) * 31) + this.f1414d;
    }

    public final String toString() {
        return "Insets{left=" + this.f1411a + ", top=" + this.f1412b + ", right=" + this.f1413c + ", bottom=" + this.f1414d + '}';
    }
}
