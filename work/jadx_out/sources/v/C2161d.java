package v;

/* renamed from: v.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2161d extends C2162e {

    /* renamed from: d, reason: collision with root package name */
    public final double f24310d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f24311f;
    public final double g;

    public C2161d(String str) {
        this.f24314a = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f24310d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i6 = indexOf2 + 1;
        int indexOf3 = str.indexOf(44, i6);
        this.e = Double.parseDouble(str.substring(i6, indexOf3).trim());
        int i7 = indexOf3 + 1;
        int indexOf4 = str.indexOf(44, i7);
        this.f24311f = Double.parseDouble(str.substring(i7, indexOf4).trim());
        int i8 = indexOf4 + 1;
        this.g = Double.parseDouble(str.substring(i8, str.indexOf(41, i8)).trim());
    }

    @Override // v.C2162e
    public final double a(double d6) {
        if (d6 <= 0.0d) {
            return 0.0d;
        }
        if (d6 >= 1.0d) {
            return 1.0d;
        }
        double d7 = 0.5d;
        double d8 = 0.5d;
        while (d7 > 0.01d) {
            d7 *= 0.5d;
            if (d(d8) < d6) {
                d8 += d7;
            } else {
                d8 -= d7;
            }
        }
        double d9 = d8 - d7;
        double d10 = d(d9);
        double d11 = d8 + d7;
        double d12 = d(d11);
        double e = e(d9);
        return (((d6 - d10) * (e(d11) - e)) / (d12 - d10)) + e;
    }

    @Override // v.C2162e
    public final double b(double d6) {
        double d7 = 0.5d;
        double d8 = 0.5d;
        while (d7 > 1.0E-4d) {
            d7 *= 0.5d;
            if (d(d8) < d6) {
                d8 += d7;
            } else {
                d8 -= d7;
            }
        }
        double d9 = d8 - d7;
        double d10 = d(d9);
        double d11 = d8 + d7;
        return (e(d11) - e(d9)) / (d(d11) - d10);
    }

    public final double d(double d6) {
        double d7 = 1.0d - d6;
        double d8 = 3.0d * d7;
        double d9 = d7 * d8 * d6;
        double d10 = d8 * d6 * d6;
        return (this.f24311f * d10) + (this.f24310d * d9) + (d6 * d6 * d6);
    }

    public final double e(double d6) {
        double d7 = 1.0d - d6;
        double d8 = 3.0d * d7;
        double d9 = d7 * d8 * d6;
        double d10 = d8 * d6 * d6;
        return (this.g * d10) + (this.e * d9) + (d6 * d6 * d6);
    }
}
