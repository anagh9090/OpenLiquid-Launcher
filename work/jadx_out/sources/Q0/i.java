package Q0;

import J0.n;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f2676a;

    /* renamed from: b, reason: collision with root package name */
    public int f2677b = 1;

    /* renamed from: c, reason: collision with root package name */
    public String f2678c;

    /* renamed from: d, reason: collision with root package name */
    public String f2679d;
    public J0.g e;

    /* renamed from: f, reason: collision with root package name */
    public J0.g f2680f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public long f2681h;

    /* renamed from: i, reason: collision with root package name */
    public long f2682i;

    /* renamed from: j, reason: collision with root package name */
    public J0.c f2683j;

    /* renamed from: k, reason: collision with root package name */
    public int f2684k;

    /* renamed from: l, reason: collision with root package name */
    public int f2685l;

    /* renamed from: m, reason: collision with root package name */
    public long f2686m;

    /* renamed from: n, reason: collision with root package name */
    public long f2687n;

    /* renamed from: o, reason: collision with root package name */
    public long f2688o;

    /* renamed from: p, reason: collision with root package name */
    public long f2689p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2690q;

    /* renamed from: r, reason: collision with root package name */
    public int f2691r;

    static {
        n.e("WorkSpec");
    }

    public i(String str, String str2) {
        J0.g gVar = J0.g.f1762b;
        this.e = gVar;
        this.f2680f = gVar;
        this.f2683j = J0.c.f1751i;
        this.f2685l = 1;
        this.f2686m = 30000L;
        this.f2689p = -1L;
        this.f2691r = 1;
        this.f2676a = str;
        this.f2678c = str2;
    }

    public final long a() {
        int i6;
        long scalb;
        if (this.f2677b == 1 && (i6 = this.f2684k) > 0) {
            if (this.f2685l == 2) {
                scalb = this.f2686m * i6;
            } else {
                scalb = Math.scalb((float) this.f2686m, i6 - 1);
            }
            return Math.min(18000000L, scalb) + this.f2687n;
        }
        long j6 = 0;
        if (c()) {
            long currentTimeMillis = System.currentTimeMillis();
            long j7 = this.f2687n;
            if (j7 == 0) {
                j7 = this.g + currentTimeMillis;
            }
            long j8 = this.f2682i;
            long j9 = this.f2681h;
            if (j8 != j9) {
                if (j7 == 0) {
                    j6 = j8 * (-1);
                }
                return j7 + j9 + j6;
            }
            if (j7 != 0) {
                j6 = j9;
            }
            return j7 + j6;
        }
        long j10 = this.f2687n;
        if (j10 == 0) {
            j10 = System.currentTimeMillis();
        }
        return j10 + this.g;
    }

    public final boolean b() {
        return !J0.c.f1751i.equals(this.f2683j);
    }

    public final boolean c() {
        if (this.f2681h != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i.class == obj.getClass()) {
                i iVar = (i) obj;
                if (this.g == iVar.g && this.f2681h == iVar.f2681h && this.f2682i == iVar.f2682i && this.f2684k == iVar.f2684k && this.f2686m == iVar.f2686m && this.f2687n == iVar.f2687n && this.f2688o == iVar.f2688o && this.f2689p == iVar.f2689p && this.f2690q == iVar.f2690q && this.f2676a.equals(iVar.f2676a) && this.f2677b == iVar.f2677b && this.f2678c.equals(iVar.f2678c)) {
                    String str = this.f2679d;
                    if (str != null) {
                        if (!str.equals(iVar.f2679d)) {
                            return false;
                        }
                    } else if (iVar.f2679d != null) {
                        return false;
                    }
                    if (this.e.equals(iVar.e) && this.f2680f.equals(iVar.f2680f) && this.f2683j.equals(iVar.f2683j) && this.f2685l == iVar.f2685l && this.f2691r == iVar.f2691r) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f2678c.hashCode() + ((u.f.a(this.f2677b) + (this.f2676a.hashCode() * 31)) * 31)) * 31;
        String str = this.f2679d;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int hashCode2 = (this.f2680f.hashCode() + ((this.e.hashCode() + ((hashCode + i6) * 31)) * 31)) * 31;
        long j6 = this.g;
        int i7 = (hashCode2 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f2681h;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f2682i;
        int a6 = (u.f.a(this.f2685l) + ((((this.f2683j.hashCode() + ((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31)) * 31) + this.f2684k) * 31)) * 31;
        long j9 = this.f2686m;
        int i9 = (a6 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f2687n;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f2688o;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f2689p;
        return u.f.a(this.f2691r) + ((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f2690q ? 1 : 0)) * 31);
    }

    public final String toString() {
        return Up.q(new StringBuilder("{WorkSpec: "), this.f2676a, "}");
    }
}
