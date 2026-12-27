package v;

/* loaded from: classes.dex */
public final class h extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public double[] f24320o;

    /* renamed from: p, reason: collision with root package name */
    public double[][] f24321p;

    /* renamed from: q, reason: collision with root package name */
    public double[] f24322q;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0017, code lost:
    
        if (r12 >= r5) goto L4;
     */
    @Override // c2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(double d6, double[] dArr) {
        double[] dArr2 = this.f24320o;
        int length = dArr2.length;
        double[][] dArr3 = this.f24321p;
        int length2 = dArr3[0].length;
        double d7 = dArr2[0];
        if (d6 > d7) {
            d7 = dArr2[length - 1];
        }
        d6 = d7;
        int i6 = 0;
        while (i6 < length - 1) {
            int i7 = i6 + 1;
            double d8 = dArr2[i7];
            if (d6 <= d8) {
                double d9 = d8 - dArr2[i6];
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = (dArr3[i7][i8] - dArr3[i6][i8]) / d9;
                }
                return;
            }
            i6 = i7;
        }
    }

    @Override // c2.a
    public final double[] B() {
        return this.f24320o;
    }

    @Override // c2.a
    public final double w(double d6) {
        double d7;
        double d8;
        double z5;
        double[] dArr = this.f24320o;
        int length = dArr.length;
        double d9 = dArr[0];
        double[][] dArr2 = this.f24321p;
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
                        double d13 = (d6 - d11) / (d12 - d11);
                        return (dArr2[i8][0] * d13) + ((1.0d - d13) * dArr2[i7][0]);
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
        double[] dArr2 = this.f24320o;
        int length = dArr2.length;
        double[][] dArr3 = this.f24321p;
        int i6 = 0;
        int length2 = dArr3[0].length;
        double d7 = dArr2[0];
        double[] dArr4 = this.f24322q;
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
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    dArr[i6] = (dArr3[i11][i6] * d11) + ((1.0d - d11) * dArr3[i9][i6]);
                    i6++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // c2.a
    public final void y(double d6, float[] fArr) {
        double[] dArr = this.f24320o;
        int length = dArr.length;
        double[][] dArr2 = this.f24321p;
        int i6 = 0;
        int length2 = dArr2[0].length;
        double d7 = dArr[0];
        double[] dArr3 = this.f24322q;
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
                double d11 = (d6 - d10) / (d9 - d10);
                while (i6 < length2) {
                    fArr[i6] = (float) ((dArr2[i11][i6] * d11) + ((1.0d - d11) * dArr2[i9][i6]));
                    i6++;
                }
                return;
            }
            i9 = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0012, code lost:
    
        if (r9 >= r3) goto L4;
     */
    @Override // c2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double z(double d6) {
        double[] dArr = this.f24320o;
        int length = dArr.length;
        double d7 = dArr[0];
        if (d6 >= d7) {
            d7 = dArr[length - 1];
        }
        d6 = d7;
        int i6 = 0;
        while (i6 < length - 1) {
            int i7 = i6 + 1;
            double d8 = dArr[i7];
            if (d6 <= d8) {
                double d9 = d8 - dArr[i6];
                double[][] dArr2 = this.f24321p;
                return (dArr2[i7][0] - dArr2[i6][0]) / d9;
            }
            i6 = i7;
        }
        return 0.0d;
    }
}
