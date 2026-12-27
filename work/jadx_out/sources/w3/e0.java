package w3;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: b, reason: collision with root package name */
    public static final double f24756b;

    /* renamed from: c, reason: collision with root package name */
    public static final double f24757c;

    /* renamed from: d, reason: collision with root package name */
    public static final double f24758d;
    public static final double e;

    /* renamed from: f, reason: collision with root package name */
    public static final double f24759f;
    public static final double g;

    /* renamed from: h, reason: collision with root package name */
    public static final double f24760h;

    /* renamed from: i, reason: collision with root package name */
    public static final double f24761i;

    /* renamed from: j, reason: collision with root package name */
    public static final double f24762j;

    /* renamed from: k, reason: collision with root package name */
    public static final double f24763k;

    /* renamed from: a, reason: collision with root package name */
    public final double[][][] f24764a = {new double[][]{a(0.0d), b(0.0d, 1.0d)}, new double[][]{b(1.0d, 0.0d), a(1.0d)}};

    static {
        double cos = Math.cos(0.39269908169872414d);
        f24756b = cos;
        double sin = Math.sin(0.39269908169872414d);
        f24757c = sin;
        double tan = 1.0d / Math.tan(0.39269908169872414d);
        f24758d = tan;
        double d6 = cos * cos;
        e = d6;
        double d7 = sin * sin;
        f24759f = d7;
        double d8 = d7 * sin;
        g = d8;
        double d9 = d7 + 9.0d;
        f24760h = (((((2.8284271247461903d * cos) * d9) + ((((1.4142135623730951d - r20) * 2.0d) * d8) - 9.0d)) - (((d7 * 2.0d) + 9.0d) * (d6 * 2.0d))) * sin * 2.0d) + ((((8.485281374238571d * d6) + (1.4142135623730951d - (6.0d * cos))) - ((d6 * cos) * 4.0d)) * 27.0d * tan);
        f24761i = ((((d6 * (-1.1715728752538097d)) + ((1.6568542494923806d * cos) - 0.5857864376269049d)) * (-81.0d)) * tan) - (((((-0.5857864376269049d) * cos) * d9) + ((d8 * 1.4142135623730951d) + 3.727922061357857d)) * (4.0d * sin));
        f24762j = ((sin * (-0.3431457505076194d)) + (((cos * (-0.3431457505076194d)) + 0.24264068711928566d) * 9.0d * tan)) * 9.0d;
        f24763k = tan * 2.7136367114850355d;
    }

    public static double[] a(double d6) {
        double d7 = -(0.6666666666666666d * d6);
        double d8 = g;
        double d9 = f24757c;
        double a6 = f0.a(f24763k, f24762j, (8.0d * d7 * d8 * d9) + f24761i, f24760h);
        double d10 = (((-0.7071067811865476d) + d9) / a6) + 0.7071067811865476d;
        double d11 = f24756b;
        double d12 = ((0.7071067811865476d - d11) / a6) + 0.2928932188134524d;
        double d13 = d10 - (f24758d * d12);
        double d14 = a6 * 1.5d;
        double d15 = d13 - (((d14 * d12) * d12) / d8);
        double d16 = 1.0d - d12;
        double d17 = 1.0d - d10;
        double d18 = 1.0d - d7;
        double d19 = e - f24759f;
        double sqrt = (Math.sqrt((d19 * d19) - ((4.0d * d14) * (-(((d17 - d12) * d11) - ((d16 - d10) * d9))))) + (-d19)) / (2.0d * d14);
        double d20 = d11 * sqrt;
        double d21 = sqrt * d9;
        return new double[]{d7, 0.0d, d15, 0.0d, d13, 0.0d, d10, d12, d20 + d10, d21 + d12, d16 - d21, d17 - d20, d16, d17, 1.0d, 1.0d - d13, 1.0d, 1.0d - d15, 1.0d, d18};
    }

    public static double[] b(double d6, double d7) {
        double d8 = -(d6 * 0.6666666666666666d);
        double d9 = g;
        double d10 = f24757c;
        double d11 = f24761i;
        double d12 = f24763k;
        double d13 = f24762j;
        double d14 = f24760h;
        double a6 = f0.a(d12, d13, (d8 * 8.0d * d9 * d10) + d11, d14);
        double d15 = -(0.6666666666666666d * d7);
        double a7 = f0.a(d12, d13, (d15 * 8.0d * d9 * d10) + d11, d14);
        double d16 = d10 - 0.7071067811865476d;
        double d17 = (d16 / a6) + 0.7071067811865476d;
        double d18 = f24756b;
        double d19 = 0.7071067811865476d - d18;
        double d20 = (d19 / a6) + 0.2928932188134524d;
        double d21 = f24758d;
        double d22 = d17 - (d20 * d21);
        double d23 = a6 * 1.5d;
        double d24 = d22 - (((d23 * d20) * d20) / d9);
        double d25 = (d16 / a7) + 0.7071067811865476d;
        double d26 = (d19 / a7) + 0.2928932188134524d;
        double d27 = d25 - (d21 * d26);
        double d28 = a7 * 1.5d;
        double d29 = d27 - (((d28 * d26) * d26) / d9);
        double d30 = 1.0d - d26;
        double d31 = 1.0d - d25;
        double d32 = 1.0d - d15;
        double d33 = e - f24759f;
        double d34 = d30 - d17;
        double d35 = d31 - d20;
        double d36 = -((d18 * d35) - (d10 * d34));
        double d37 = (d35 * d10) - (d34 * d18);
        double d38 = (d37 / d28) * 2.0d;
        double d39 = d23 * d28 * d28;
        double d40 = ((d33 * d33) * d33) / d39;
        double d41 = (((d36 * d33) * d33) + ((d23 * d37) * d37)) / d39;
        double d42 = (-d38) / 2.0d;
        double d43 = -d41;
        double d44 = ((d41 * d38) / 2.0d) - ((d40 * d40) / 8.0d);
        double d45 = ((d43 * 3.0d) - (d42 * d42)) / 3.0d;
        double d46 = ((d44 * 27.0d) + ((((d42 * 2.0d) * d42) * d42) - ((9.0d * d42) * d43))) / 27.0d;
        double d47 = -d45;
        double cos = (Math.cos(Math.acos((-d46) / (Math.sqrt(((d47 * d45) * d45) / 27.0d) * 2.0d)) / 3.0d) * (Math.sqrt(d47 / 3.0d) * 2.0d)) - (d42 / 3.0d);
        double sqrt = Math.sqrt((cos * 2.0d) - d38);
        double sqrt2 = (sqrt - Math.sqrt((sqrt * sqrt) - (((d40 / (sqrt * 2.0d)) + cos) * 4.0d))) / 2.0d;
        double d48 = ((-d37) - ((d28 * sqrt2) * sqrt2)) / d33;
        return new double[]{d8, 0.0d, d24, 0.0d, d22, 0.0d, d17, d20, (d48 * d18) + d17, (d48 * d10) + d20, d30 - (d10 * sqrt2), d31 - (sqrt2 * d18), d30, d31, 1.0d, 1.0d - d27, 1.0d, 1.0d - d29, 1.0d, d32};
    }

    public final double[] c(double d6, double d7) {
        char c6;
        char c7 = 1;
        if (d6 == 0.0d) {
            c6 = 0;
        } else if (d6 == 1.0d) {
            c6 = 1;
        } else {
            c6 = 65535;
        }
        if (d7 == 0.0d) {
            c7 = 0;
        } else if (d7 != 1.0d) {
            c7 = 65535;
        }
        if (c6 != 65535 && c7 != 65535) {
            return this.f24764a[c6][c7];
        }
        if (d6 == d7) {
            return a(d6);
        }
        return b(d6, d7);
    }
}
