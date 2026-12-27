package J0;

import android.os.Build;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: i, reason: collision with root package name */
    public static final c f1751i;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1753b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1754c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1755d;
    public boolean e;

    /* renamed from: a, reason: collision with root package name */
    public int f1752a = 1;

    /* renamed from: f, reason: collision with root package name */
    public long f1756f = -1;
    public long g = -1;

    /* renamed from: h, reason: collision with root package name */
    public e f1757h = new e();

    /* JADX WARN: Type inference failed for: r1v0, types: [J0.c, java.lang.Object] */
    static {
        e eVar = new e();
        ?? obj = new Object();
        obj.f1752a = 1;
        obj.f1756f = -1L;
        obj.g = -1L;
        obj.f1757h = new e();
        obj.f1753b = false;
        int i6 = Build.VERSION.SDK_INT;
        obj.f1754c = false;
        obj.f1752a = 1;
        obj.f1755d = false;
        obj.e = false;
        if (i6 >= 24) {
            obj.f1757h = eVar;
            obj.f1756f = -1L;
            obj.g = -1L;
        }
        f1751i = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f1753b == cVar.f1753b && this.f1754c == cVar.f1754c && this.f1755d == cVar.f1755d && this.e == cVar.e && this.f1756f == cVar.f1756f && this.g == cVar.g && this.f1752a == cVar.f1752a) {
                return this.f1757h.equals(cVar.f1757h);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int a6 = ((((((((u.f.a(this.f1752a) * 31) + (this.f1753b ? 1 : 0)) * 31) + (this.f1754c ? 1 : 0)) * 31) + (this.f1755d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j6 = this.f1756f;
        int i6 = (a6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.g;
        return this.f1757h.f1760a.hashCode() + ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31);
    }
}
