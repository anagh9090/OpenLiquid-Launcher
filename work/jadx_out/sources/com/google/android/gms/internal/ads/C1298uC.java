package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.uC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1298uC {

    /* renamed from: j, reason: collision with root package name */
    public static final C1298uC f14712j = new C1298uC(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: k, reason: collision with root package name */
    public static final C1298uC f14713k = new C1298uC(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: l, reason: collision with root package name */
    public static final C1298uC f14714l = new C1298uC(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: m, reason: collision with root package name */
    public static final C1298uC f14715m = new C1298uC(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: a, reason: collision with root package name */
    public final double f14716a;

    /* renamed from: b, reason: collision with root package name */
    public final double f14717b;

    /* renamed from: c, reason: collision with root package name */
    public final double f14718c;

    /* renamed from: d, reason: collision with root package name */
    public final double f14719d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f14720f;
    public final double g;

    /* renamed from: h, reason: collision with root package name */
    public final double f14721h;

    /* renamed from: i, reason: collision with root package name */
    public final double f14722i;

    public C1298uC(double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        this.f14716a = d10;
        this.f14717b = d11;
        this.f14718c = d12;
        this.f14719d = d6;
        this.e = d7;
        this.f14720f = d8;
        this.g = d9;
        this.f14721h = d13;
        this.f14722i = d14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1298uC.class != obj.getClass()) {
            return false;
        }
        C1298uC c1298uC = (C1298uC) obj;
        if (Double.compare(c1298uC.f14719d, this.f14719d) == 0 && Double.compare(c1298uC.e, this.e) == 0 && Double.compare(c1298uC.f14720f, this.f14720f) == 0 && Double.compare(c1298uC.g, this.g) == 0 && Double.compare(c1298uC.f14721h, this.f14721h) == 0 && Double.compare(c1298uC.f14722i, this.f14722i) == 0 && Double.compare(c1298uC.f14716a, this.f14716a) == 0 && Double.compare(c1298uC.f14717b, this.f14717b) == 0 && Double.compare(c1298uC.f14718c, this.f14718c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f14716a);
        long j6 = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f14717b);
        long j7 = doubleToLongBits2 ^ (doubleToLongBits2 >>> 32);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f14718c);
        long j8 = doubleToLongBits3 ^ (doubleToLongBits3 >>> 32);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f14719d);
        long j9 = doubleToLongBits4 ^ (doubleToLongBits4 >>> 32);
        long doubleToLongBits5 = Double.doubleToLongBits(this.e);
        long j10 = doubleToLongBits5 ^ (doubleToLongBits5 >>> 32);
        long doubleToLongBits6 = Double.doubleToLongBits(this.f14720f);
        long j11 = doubleToLongBits6 ^ (doubleToLongBits6 >>> 32);
        long doubleToLongBits7 = Double.doubleToLongBits(this.g);
        long doubleToLongBits8 = Double.doubleToLongBits(this.f14721h);
        long j12 = doubleToLongBits8 ^ (doubleToLongBits8 >>> 32);
        long doubleToLongBits9 = Double.doubleToLongBits(this.f14722i);
        return (((((((((((((((((int) j6) * 31) + ((int) j7)) * 31) + ((int) j8)) * 31) + ((int) j9)) * 31) + ((int) j10)) * 31) + ((int) j11)) * 31) + ((int) (doubleToLongBits7 ^ (doubleToLongBits7 >>> 32)))) * 31) + ((int) j12)) * 31) + ((int) (doubleToLongBits9 ^ (doubleToLongBits9 >>> 32)));
    }

    public final String toString() {
        if (equals(f14712j)) {
            return "Rotate 0°";
        }
        if (equals(f14713k)) {
            return "Rotate 90°";
        }
        if (equals(f14714l)) {
            return "Rotate 180°";
        }
        if (equals(f14715m)) {
            return "Rotate 270°";
        }
        StringBuilder sb = new StringBuilder(260);
        sb.append("Matrix{u=");
        sb.append(this.f14716a);
        sb.append(", v=");
        sb.append(this.f14717b);
        sb.append(", w=");
        sb.append(this.f14718c);
        sb.append(", a=");
        sb.append(this.f14719d);
        sb.append(", b=");
        sb.append(this.e);
        sb.append(", c=");
        sb.append(this.f14720f);
        sb.append(", d=");
        sb.append(this.g);
        sb.append(", tx=");
        sb.append(this.f14721h);
        sb.append(", ty=");
        sb.append(this.f14722i);
        sb.append("}");
        return sb.toString();
    }
}
