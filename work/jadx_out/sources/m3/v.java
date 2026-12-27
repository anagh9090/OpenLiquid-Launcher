package m3;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public static final double f22982c;

    /* renamed from: d, reason: collision with root package name */
    public static final double f22983d;
    public static final double e;

    /* renamed from: f, reason: collision with root package name */
    public static final double f22984f;
    public static final double g;

    /* renamed from: h, reason: collision with root package name */
    public static final double f22985h;

    /* renamed from: i, reason: collision with root package name */
    public static final double f22986i;

    /* renamed from: j, reason: collision with root package name */
    public static final double f22987j;

    /* renamed from: k, reason: collision with root package name */
    public static final double f22988k;

    /* renamed from: l, reason: collision with root package name */
    public static final double f22989l;

    /* renamed from: a, reason: collision with root package name */
    public final double[][][] f22990a;

    /* renamed from: b, reason: collision with root package name */
    public final J4.b f22991b;

    static {
        double cos = Math.cos(0.39269908169872414d);
        f22982c = cos;
        double sin = Math.sin(0.39269908169872414d);
        f22983d = sin;
        double tan = 1.0d / Math.tan(0.39269908169872414d);
        e = tan;
        double d6 = cos * cos;
        f22984f = d6;
        double d7 = sin * sin;
        g = d7;
        double d8 = d7 * sin;
        f22985h = d8;
        double d9 = d7 + 9.0d;
        f22986i = (((((2.8284271247461903d * cos) * d9) + ((((1.4142135623730951d - r20) * 2.0d) * d8) - 9.0d)) - (((d7 * 2.0d) + 9.0d) * (d6 * 2.0d))) * sin * 2.0d) + ((((8.485281374238571d * d6) + (1.4142135623730951d - (6.0d * cos))) - ((d6 * cos) * 4.0d)) * 27.0d * tan);
        f22987j = ((((d6 * (-1.1715728752538097d)) + ((1.6568542494923806d * cos) - 0.5857864376269049d)) * (-81.0d)) * tan) - (((((-0.5857864376269049d) * cos) * d9) + ((d8 * 1.4142135623730951d) + 3.727922061357857d)) * (4.0d * sin));
        f22988k = ((sin * (-0.3431457505076194d)) + (((cos * (-0.3431457505076194d)) + 0.24264068711928566d) * 9.0d * tan)) * 9.0d;
        f22989l = tan * 2.7136367114850355d;
    }

    public v() {
        double[] dArr = new double[20];
        a(0.0d, dArr);
        double[] dArr2 = new double[20];
        b(0.0d, 1.0d, dArr2);
        double[][] dArr3 = {dArr, dArr2};
        double[] dArr4 = new double[20];
        b(1.0d, 0.0d, dArr4);
        double[] dArr5 = new double[20];
        a(1.0d, dArr5);
        this.f22990a = new double[][][]{dArr3, new double[][]{dArr4, dArr5}};
        this.f22991b = new J4.b(16);
    }

    public static void a(double d6, double[] dArr) {
        double d7 = -(0.6666666666666666d * d6);
        double d8 = f22985h;
        double d9 = f22983d;
        double a6 = w.a(f22989l, f22988k, (8.0d * d7 * d8 * d9) + f22987j, f22986i);
        double d10 = (((-0.7071067811865476d) + d9) / a6) + 0.7071067811865476d;
        double d11 = f22982c;
        double d12 = ((0.7071067811865476d - d11) / a6) + 0.2928932188134524d;
        double d13 = d10 - (e * d12);
        double d14 = a6 * 1.5d;
        double d15 = d13 - (((d14 * d12) * d12) / d8);
        double d16 = 1.0d - d12;
        double d17 = 1.0d - d10;
        double d18 = 1.0d - d7;
        double d19 = f22984f - g;
        double d20 = -d19;
        double sqrt = (Math.sqrt((d19 * d19) - ((4.0d * d14) * (-(((d17 - d12) * d11) - ((d16 - d10) * d9))))) + d20) / (2.0d * d14);
        double d21 = d11 * sqrt;
        double d22 = sqrt * d9;
        dArr[0] = d7;
        dArr[1] = 0.0d;
        dArr[2] = d15;
        dArr[3] = 0.0d;
        dArr[4] = d13;
        dArr[5] = 0.0d;
        dArr[6] = d10;
        dArr[7] = d12;
        dArr[8] = d21 + d10;
        dArr[9] = d22 + d12;
        dArr[10] = d16 - d22;
        dArr[11] = d17 - d21;
        dArr[12] = d16;
        dArr[13] = d17;
        dArr[14] = 1.0d;
        dArr[15] = 1.0d - d13;
        dArr[16] = 1.0d;
        dArr[17] = 1.0d - d15;
        dArr[18] = 1.0d;
        dArr[19] = d18;
    }

    public static void b(double d6, double d7, double[] dArr) {
        double d8 = -(d6 * 0.6666666666666666d);
        double d9 = f22985h;
        double d10 = f22983d;
        double d11 = f22987j;
        double d12 = f22989l;
        double d13 = f22988k;
        double d14 = f22986i;
        double a6 = w.a(d12, d13, (d8 * 8.0d * d9 * d10) + d11, d14);
        double d15 = -(0.6666666666666666d * d7);
        double a7 = w.a(d12, d13, (d15 * 8.0d * d9 * d10) + d11, d14);
        double d16 = (-0.7071067811865476d) + d10;
        double d17 = (d16 / a6) + 0.7071067811865476d;
        double d18 = f22982c;
        double d19 = 0.7071067811865476d - d18;
        double d20 = (d19 / a6) + 0.2928932188134524d;
        double d21 = e;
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
        double d33 = f22984f - g;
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
        double acos = Math.acos((-d46) / (Math.sqrt(((d47 * d45) * d45) / 27.0d) * 2.0d));
        double cos = (Math.cos(acos / 3.0d) * (Math.sqrt(d47 / 3.0d) * 2.0d)) - (d42 / 3.0d);
        double sqrt = Math.sqrt((cos * 2.0d) - d38);
        double sqrt2 = (sqrt - Math.sqrt((sqrt * sqrt) - (((d40 / (sqrt * 2.0d)) + cos) * 4.0d))) / 2.0d;
        double d48 = ((-d37) - ((d28 * sqrt2) * sqrt2)) / d33;
        double d49 = (d48 * d18) + d17;
        dArr[0] = d8;
        dArr[1] = 0.0d;
        dArr[2] = d24;
        dArr[3] = 0.0d;
        dArr[4] = d22;
        dArr[5] = 0.0d;
        dArr[6] = d17;
        dArr[7] = d20;
        dArr[8] = d49;
        dArr[9] = (d48 * d10) + d20;
        dArr[10] = d30 - (d10 * sqrt2);
        dArr[11] = d31 - (sqrt2 * d18);
        dArr[12] = d30;
        dArr[13] = d31;
        dArr[14] = 1.0d;
        dArr[15] = 1.0d - d27;
        dArr[16] = 1.0d;
        dArr[17] = 1.0d - d29;
        dArr[18] = 1.0d;
        dArr[19] = d32;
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
            return this.f22990a[c6][c7];
        }
        double[] dArr = (double[]) this.f22991b.get();
        if (d6 == d7) {
            a(d6, dArr);
            return dArr;
        }
        b(d6, d7, dArr);
        return dArr;
    }
}
