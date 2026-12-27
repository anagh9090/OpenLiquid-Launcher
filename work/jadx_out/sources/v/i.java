package v;

import java.lang.reflect.Array;

/* loaded from: classes.dex */
public final class i extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final double[] f24323o;

    /* renamed from: p, reason: collision with root package name */
    public final double[][] f24324p;

    /* renamed from: q, reason: collision with root package name */
    public final double[][] f24325q;

    /* renamed from: r, reason: collision with root package name */
    public final double[] f24326r;

    public i(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f24326r = new double[length2];
        int i6 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i6, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i7 = 0; i7 < length2; i7++) {
            int i8 = 0;
            while (i8 < i6) {
                int i9 = i8 + 1;
                double d6 = dArr[i9] - dArr[i8];
                double[] dArr5 = dArr3[i8];
                double d7 = (dArr2[i9][i7] - dArr2[i8][i7]) / d6;
                dArr5[i7] = d7;
                if (i8 == 0) {
                    dArr4[i8][i7] = d7;
                } else {
                    dArr4[i8][i7] = (dArr3[i8 - 1][i7] + d7) * 0.5d;
                }
                i8 = i9;
            }
            dArr4[i6][i7] = dArr3[length - 2][i7];
        }
        for (int i10 = 0; i10 < i6; i10++) {
            for (int i11 = 0; i11 < length2; i11++) {
                double d8 = dArr3[i10][i11];
                if (d8 == 0.0d) {
                    dArr4[i10][i11] = 0.0d;
                    dArr4[i10 + 1][i11] = 0.0d;
                } else {
                    double d9 = dArr4[i10][i11] / d8;
                    int i12 = i10 + 1;
                    double d10 = dArr4[i12][i11] / d8;
                    double hypot = Math.hypot(d9, d10);
                    if (hypot > 9.0d) {
                        double d11 = 3.0d / hypot;
                        double[] dArr6 = dArr4[i10];
                        double[] dArr7 = dArr3[i10];
                        dArr6[i11] = d9 * d11 * dArr7[i11];
                        dArr4[i12][i11] = d11 * d10 * dArr7[i11];
                    }
                }
            }
        }
        this.f24323o = dArr;
        this.f24324p = dArr2;
        this.f24325q = dArr4;
    }

    public static double o0(double d6, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d7 * 6.0d;
        double d14 = 6.0d * d12 * d8;
        double d15 = (d14 + ((d13 * d9) + (((-6.0d) * d12) * d9))) - (d13 * d8);
        double d16 = 3.0d * d6;
        return (d6 * d10) + (((((d16 * d10) * d12) + (((d16 * d11) * d12) + d15)) - (((2.0d * d6) * d11) * d7)) - (((4.0d * d6) * d10) * d7));
    }

    public static double p0(double d6, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d12 * d7;
        double d14 = 3.0d * d12;
        double d15 = d13 * 2.0d * d8;
        double d16 = ((d15 + ((d14 * d9) + (((-2.0d) * d13) * d9))) - (d14 * d8)) + d8;
        double d17 = d6 * d11;
        double d18 = (d17 * d13) + d16;
        double d19 = d6 * d10;
        return (d19 * d7) + ((((d13 * d19) + d18) - (d17 * d12)) - (((d6 * 2.0d) * d10) * d12));
    }

    @Override // c2.a
    public final void A(double d6, double[] dArr) {
        double[] dArr2 = this.f24323o;
        int length = dArr2.length;
        double[][] dArr3 = this.f24324p;
        int length2 = dArr3[0].length;
        double d7 = dArr2[0];
        if (d6 > d7) {
            d7 = dArr2[length - 1];
            if (d6 < d7) {
                d7 = d6;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            int i7 = i6 + 1;
            double d8 = dArr2[i7];
            if (d7 <= d8) {
                double d9 = dArr2[i6];
                double d10 = d8 - d9;
                double d11 = (d7 - d9) / d10;
                for (int i8 = 0; i8 < length2; i8++) {
                    double d12 = dArr3[i6][i8];
                    double d13 = dArr3[i7][i8];
                    double[][] dArr4 = this.f24325q;
                    dArr[i8] = o0(d10, d11, d12, d13, dArr4[i6][i8], dArr4[i7][i8]) / d10;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // c2.a
    public final double[] B() {
        return this.f24323o;
    }

    @Override // c2.a
    public final double w(double d6) {
        double d7;
        double d8;
        double z5;
        double[] dArr = this.f24323o;
        int length = dArr.length;
        double d9 = dArr[0];
        double[][] dArr2 = this.f24324p;
        if (d6 <= d9) {
            d7 = dArr2[0][0];
            d8 = d6 - d9;
            z5 = z(d9);
        } else {
            int i6 = length - 1;
            double d10 = dArr[i6];
            if (d6 >= d10) {
                d7 = dArr2[i6][0];
                d8 = d6 - d10;
                z5 = z(d10);
            } else {
                int i7 = 0;
                while (i7 < i6) {
                    double d11 = dArr[i7];
                    if (d6 == d11) {
                        return dArr2[i7][0];
                    }
                    int i8 = i7 + 1;
                    double d12 = dArr[i8];
                    if (d6 < d12) {
                        double d13 = d12 - d11;
                        double d14 = (d6 - d11) / d13;
                        double d15 = dArr2[i7][0];
                        double d16 = dArr2[i8][0];
                        double[][] dArr3 = this.f24325q;
                        return p0(d13, d14, d15, d16, dArr3[i7][0], dArr3[i8][0]);
                    }
                    i7 = i8;
                }
                return 0.0d;
            }
        }
        return (z5 * d8) + d7;
    }

    @Override // c2.a
    public final void x(double d6, double[] dArr) {
        double[] dArr2 = this.f24323o;
        int length = dArr2.length;
        double[][] dArr3 = this.f24324p;
        int i6 = 0;
        int length2 = dArr3[0].length;
        double d7 = dArr2[0];
        double[] dArr4 = this.f24326r;
        if (d6 <= d7) {
            A(d7, dArr4);
            for (int i7 = 0; i7 < length2; i7++) {
                dArr[i7] = ((d6 - dArr2[0]) * dArr4[i7]) + dArr3[0][i7];
            }
            return;
        }
        int i8 = length - 1;
        double d8 = dArr2[i8];
        if (d6 >= d8) {
            A(d8, dArr4);
            while (i6 < length2) {
                dArr[i6] = ((d6 - dArr2[i8]) * dArr4[i6]) + dArr3[i8][i6];
                i6++;
            }
            return;
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d6 == dArr2[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = dArr3[i9][i10];
                }
            }
            int i11 = i9 + 1;
            double d9 = dArr2[i11];
            if (d6 < d9) {
                double d10 = dArr2[i9];
                double d11 = d9 - d10;
                double d12 = (d6 - d10) / d11;
                while (i6 < length2) {
                    double d13 = dArr3[i9][i6];
                    double d14 = dArr3[i11][i6];
                    double[][] dArr5 = this.f24325q;
                    dArr[i6] = p0(d11, d12, d13, d14, dArr5[i9][i6], dArr5[i11][i6]);
                    i6++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // c2.a
    public final void y(double d6, float[] fArr) {
        double[] dArr = this.f24323o;
        int length = dArr.length;
        double[][] dArr2 = this.f24324p;
        int i6 = 0;
        int length2 = dArr2[0].length;
        double d7 = dArr[0];
        double[] dArr3 = this.f24326r;
        if (d6 <= d7) {
            A(d7, dArr3);
            for (int i7 = 0; i7 < length2; i7++) {
                fArr[i7] = (float) (((d6 - dArr[0]) * dArr3[i7]) + dArr2[0][i7]);
            }
            return;
        }
        int i8 = length - 1;
        double d8 = dArr[i8];
        if (d6 >= d8) {
            A(d8, dArr3);
            while (i6 < length2) {
                fArr[i6] = (float) (((d6 - dArr[i8]) * dArr3[i6]) + dArr2[i8][i6]);
                i6++;
            }
            return;
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d6 == dArr[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) dArr2[i9][i10];
                }
            }
            int i11 = i9 + 1;
            double d9 = dArr[i11];
            if (d6 < d9) {
                double d10 = dArr[i9];
                double d11 = d9 - d10;
                double d12 = (d6 - d10) / d11;
                while (i6 < length2) {
                    double d13 = dArr2[i9][i6];
                    double d14 = dArr2[i11][i6];
                    double[][] dArr4 = this.f24325q;
                    fArr[i6] = (float) p0(d11, d12, d13, d14, dArr4[i9][i6], dArr4[i11][i6]);
                    i6++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // c2.a
    public final double z(double d6) {
        double[] dArr = this.f24323o;
        int length = dArr.length;
        double d7 = dArr[0];
        if (d6 >= d7) {
            d7 = dArr[length - 1];
            if (d6 < d7) {
                d7 = d6;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            int i7 = i6 + 1;
            double d8 = dArr[i7];
            if (d7 <= d8) {
                double d9 = dArr[i6];
                double d10 = d8 - d9;
                double[][] dArr2 = this.f24324p;
                double d11 = dArr2[i6][0];
                double d12 = dArr2[i7][0];
                double[][] dArr3 = this.f24325q;
                return o0(d10, (d7 - d9) / d10, d11, d12, dArr3[i6][0], dArr3[i7][0]) / d10;
            }
            i6 = i7;
        }
        return 0.0d;
    }
}
