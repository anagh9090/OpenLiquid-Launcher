package v;

/* renamed from: v.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2158a {

    /* renamed from: s, reason: collision with root package name */
    public static final double[] f24289s = new double[91];

    /* renamed from: a, reason: collision with root package name */
    public double[] f24290a;

    /* renamed from: b, reason: collision with root package name */
    public double f24291b;

    /* renamed from: c, reason: collision with root package name */
    public double f24292c;

    /* renamed from: d, reason: collision with root package name */
    public double f24293d;
    public double e;

    /* renamed from: f, reason: collision with root package name */
    public double f24294f;
    public double g;

    /* renamed from: h, reason: collision with root package name */
    public double f24295h;

    /* renamed from: i, reason: collision with root package name */
    public double f24296i;

    /* renamed from: j, reason: collision with root package name */
    public double f24297j;

    /* renamed from: k, reason: collision with root package name */
    public double f24298k;

    /* renamed from: l, reason: collision with root package name */
    public double f24299l;

    /* renamed from: m, reason: collision with root package name */
    public double f24300m;

    /* renamed from: n, reason: collision with root package name */
    public double f24301n;

    /* renamed from: o, reason: collision with root package name */
    public double f24302o;

    /* renamed from: p, reason: collision with root package name */
    public double f24303p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f24304q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f24305r;

    public final double a() {
        double d6 = this.f24297j * this.f24303p;
        double hypot = this.f24301n / Math.hypot(d6, (-this.f24298k) * this.f24302o);
        if (this.f24304q) {
            return (-d6) * hypot;
        }
        return d6 * hypot;
    }

    public final double b() {
        double d6 = this.f24297j * this.f24303p;
        double d7 = (-this.f24298k) * this.f24302o;
        double hypot = this.f24301n / Math.hypot(d6, d7);
        if (this.f24304q) {
            return (-d7) * hypot;
        }
        return d7 * hypot;
    }

    public final double c(double d6) {
        double d7 = (d6 - this.f24292c) * this.f24296i;
        double d8 = this.f24294f;
        double d9 = this.e;
        return ((d8 - d9) * d7) + d9;
    }

    public final double d(double d6) {
        double d7 = (d6 - this.f24292c) * this.f24296i;
        double d8 = this.f24295h;
        double d9 = this.g;
        return ((d8 - d9) * d7) + d9;
    }

    public final double e() {
        return (this.f24297j * this.f24302o) + this.f24299l;
    }

    public final double f() {
        return (this.f24298k * this.f24303p) + this.f24300m;
    }

    public final void g(double d6) {
        double d7;
        if (this.f24304q) {
            d7 = this.f24293d - d6;
        } else {
            d7 = d6 - this.f24292c;
        }
        double d8 = d7 * this.f24296i;
        double d9 = 0.0d;
        if (d8 > 0.0d) {
            d9 = 1.0d;
            if (d8 < 1.0d) {
                double[] dArr = this.f24290a;
                double length = d8 * (dArr.length - 1);
                int i6 = (int) length;
                double d10 = dArr[i6];
                d9 = ((dArr[i6 + 1] - d10) * (length - i6)) + d10;
            }
        }
        double d11 = d9 * 1.5707963267948966d;
        this.f24302o = Math.sin(d11);
        this.f24303p = Math.cos(d11);
    }
}
