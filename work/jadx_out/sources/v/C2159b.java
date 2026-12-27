package v;

import java.util.Arrays;

/* renamed from: v.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2159b extends c2.a {

    /* renamed from: o, reason: collision with root package name */
    public final double[] f24306o;

    /* renamed from: p, reason: collision with root package name */
    public final C2158a[] f24307p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v.b] */
    /* JADX WARN: Type inference failed for: r8v2, types: [v.a, java.lang.Object] */
    public C2159b(int[] iArr, double[] dArr, double[][] dArr2) {
        double d6;
        double d7;
        int i6;
        int i7;
        int i8;
        double d8;
        double[] dArr3;
        boolean z5;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f24306o = dArr4;
        int i9 = 1;
        obj.f24307p = new C2158a[dArr4.length - 1];
        char c6 = 0;
        int i10 = 0;
        int i11 = 1;
        int i12 = 1;
        C2159b c2159b = obj;
        while (true) {
            C2158a[] c2158aArr = c2159b.f24307p;
            if (i10 < c2158aArr.length) {
                int i13 = iArr[i10];
                if (i13 != 0) {
                    if (i13 != i9) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 != 4) {
                                    if (i13 == 5) {
                                        i12 = 5;
                                    }
                                } else {
                                    i12 = 4;
                                }
                            } else {
                                if (i11 == i9) {
                                    i11 = 2;
                                } else {
                                    i11 = 1;
                                }
                                i12 = i11;
                            }
                        } else {
                            i11 = 2;
                            i12 = 2;
                        }
                    } else {
                        i11 = 1;
                        i12 = 1;
                    }
                } else {
                    i12 = 3;
                }
                double d9 = dArr4[i10];
                int i14 = i10 + 1;
                double d10 = dArr4[i14];
                double[] dArr5 = dArr2[i10];
                double d11 = dArr5[c6];
                int i15 = i10;
                double d12 = dArr5[1];
                double[] dArr6 = dArr2[i14];
                double d13 = dArr6[0];
                double d14 = dArr6[1];
                ?? obj2 = new Object();
                obj2.f24305r = false;
                int i16 = i11;
                double d15 = d13 - d11;
                double d16 = d14 - d12;
                boolean z6 = true;
                if (i12 != 1) {
                    if (i12 != 4) {
                        if (i12 != 5) {
                            obj2.f24304q = false;
                        } else {
                            obj2.f24304q = d16 < 0.0d;
                        }
                    } else {
                        if (d16 > 0.0d) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        obj2.f24304q = z5;
                    }
                    d6 = d15;
                    d7 = d9;
                    z6 = true;
                } else {
                    obj2.f24304q = true;
                    d6 = d15;
                    d7 = d9;
                }
                obj2.f24292c = d7;
                obj2.f24293d = d10;
                double d17 = d10 - d7;
                double d18 = 1.0d / d17;
                obj2.f24296i = d18;
                if (3 == i12) {
                    obj2.f24305r = z6;
                }
                if (obj2.f24305r || Math.abs(d6) < 0.001d || Math.abs(d16) < 0.001d) {
                    i6 = i12;
                    obj2.f24305r = true;
                    obj2.e = d11;
                    obj2.f24294f = d13;
                    obj2.g = d12;
                    obj2.f24295h = d14;
                    double d19 = d6;
                    double hypot = Math.hypot(d16, d19);
                    obj2.f24291b = hypot;
                    obj2.f24301n = hypot * d18;
                    obj2.f24299l = d19 / d17;
                    obj2.f24300m = d16 / d17;
                } else {
                    obj2.f24290a = new double[101];
                    boolean z7 = obj2.f24304q;
                    if (z7) {
                        i7 = -1;
                    } else {
                        i7 = 1;
                    }
                    obj2.f24297j = i7 * d6;
                    if (z7) {
                        i8 = 1;
                    } else {
                        i8 = -1;
                    }
                    obj2.f24298k = d16 * i8;
                    obj2.f24299l = z7 ? d13 : d11;
                    if (z7) {
                        d8 = d12;
                    } else {
                        d8 = d14;
                    }
                    obj2.f24300m = d8;
                    double d20 = d12 - d14;
                    double d21 = 0.0d;
                    double d22 = 0.0d;
                    double d23 = 0.0d;
                    int i17 = 0;
                    while (true) {
                        dArr3 = C2158a.f24289s;
                        if (i17 >= 91) {
                            break;
                        }
                        int i18 = i12;
                        double radians = Math.toRadians((i17 * 90.0d) / 90);
                        double sin = Math.sin(radians) * d6;
                        double cos = Math.cos(radians) * d20;
                        if (i17 > 0) {
                            d21 += Math.hypot(sin - d22, cos - d23);
                            dArr3[i17] = d21;
                        }
                        i17++;
                        d23 = cos;
                        d22 = sin;
                        i12 = i18;
                    }
                    i6 = i12;
                    obj2.f24291b = d21;
                    for (int i19 = 0; i19 < 91; i19++) {
                        dArr3[i19] = dArr3[i19] / d21;
                    }
                    int i20 = 0;
                    while (true) {
                        double[] dArr7 = obj2.f24290a;
                        if (i20 >= dArr7.length) {
                            break;
                        }
                        double length = i20 / (dArr7.length - 1);
                        int binarySearch = Arrays.binarySearch(dArr3, length);
                        if (binarySearch >= 0) {
                            dArr7[i20] = binarySearch / 90;
                        } else if (binarySearch == -1) {
                            dArr7[i20] = 0.0d;
                        } else {
                            int i21 = -binarySearch;
                            int i22 = i21 - 2;
                            double d24 = dArr3[i22];
                            dArr7[i20] = (((length - d24) / (dArr3[i21 - 1] - d24)) + i22) / 90;
                        }
                        i20++;
                    }
                    obj2.f24301n = obj2.f24291b * obj2.f24296i;
                }
                c2158aArr[i15] = obj2;
                c2159b = this;
                dArr4 = dArr;
                i10 = i14;
                i11 = i16;
                i12 = i6;
                c6 = 0;
                i9 = 1;
            } else {
                return;
            }
        }
    }

    @Override // c2.a
    public final void A(double d6, double[] dArr) {
        C2158a[] c2158aArr = this.f24307p;
        double d7 = c2158aArr[0].f24292c;
        if (d6 < d7) {
            d6 = d7;
        } else if (d6 > c2158aArr[c2158aArr.length - 1].f24293d) {
            d6 = c2158aArr[c2158aArr.length - 1].f24293d;
        }
        for (int i6 = 0; i6 < c2158aArr.length; i6++) {
            C2158a c2158a = c2158aArr[i6];
            if (d6 <= c2158a.f24293d) {
                if (c2158a.f24305r) {
                    dArr[0] = c2158a.f24299l;
                    dArr[1] = c2158a.f24300m;
                    return;
                } else {
                    c2158a.g(d6);
                    dArr[0] = c2158aArr[i6].a();
                    dArr[1] = c2158aArr[i6].b();
                    return;
                }
            }
        }
    }

    @Override // c2.a
    public final double[] B() {
        return this.f24306o;
    }

    @Override // c2.a
    public final double w(double d6) {
        C2158a[] c2158aArr = this.f24307p;
        C2158a c2158a = c2158aArr[0];
        double d7 = c2158a.f24292c;
        if (d6 < d7) {
            double d8 = d6 - d7;
            if (c2158a.f24305r) {
                return (d8 * c2158aArr[0].f24299l) + c2158a.c(d7);
            }
            c2158a.g(d7);
            return (c2158aArr[0].a() * d8) + c2158aArr[0].e();
        }
        if (d6 > c2158aArr[c2158aArr.length - 1].f24293d) {
            double d9 = c2158aArr[c2158aArr.length - 1].f24293d;
            double d10 = d6 - d9;
            int length = c2158aArr.length - 1;
            return (d10 * c2158aArr[length].f24299l) + c2158aArr[length].c(d9);
        }
        for (int i6 = 0; i6 < c2158aArr.length; i6++) {
            C2158a c2158a2 = c2158aArr[i6];
            if (d6 <= c2158a2.f24293d) {
                if (c2158a2.f24305r) {
                    return c2158a2.c(d6);
                }
                c2158a2.g(d6);
                return c2158aArr[i6].e();
            }
        }
        return Double.NaN;
    }

    @Override // c2.a
    public final void x(double d6, double[] dArr) {
        C2158a[] c2158aArr = this.f24307p;
        C2158a c2158a = c2158aArr[0];
        double d7 = c2158a.f24292c;
        if (d6 < d7) {
            double d8 = d6 - d7;
            if (c2158a.f24305r) {
                double c6 = c2158a.c(d7);
                C2158a c2158a2 = c2158aArr[0];
                dArr[0] = (c2158a2.f24299l * d8) + c6;
                dArr[1] = (d8 * c2158aArr[0].f24300m) + c2158a2.d(d7);
                return;
            }
            c2158a.g(d7);
            dArr[0] = (c2158aArr[0].a() * d8) + c2158aArr[0].e();
            dArr[1] = (c2158aArr[0].b() * d8) + c2158aArr[0].f();
            return;
        }
        if (d6 > c2158aArr[c2158aArr.length - 1].f24293d) {
            double d9 = c2158aArr[c2158aArr.length - 1].f24293d;
            double d10 = d6 - d9;
            int length = c2158aArr.length - 1;
            C2158a c2158a3 = c2158aArr[length];
            if (c2158a3.f24305r) {
                double c7 = c2158a3.c(d9);
                C2158a c2158a4 = c2158aArr[length];
                dArr[0] = (c2158a4.f24299l * d10) + c7;
                dArr[1] = (d10 * c2158aArr[length].f24300m) + c2158a4.d(d9);
                return;
            }
            c2158a3.g(d6);
            dArr[0] = (c2158aArr[length].a() * d10) + c2158aArr[length].e();
            dArr[1] = (c2158aArr[length].b() * d10) + c2158aArr[length].f();
            return;
        }
        for (int i6 = 0; i6 < c2158aArr.length; i6++) {
            C2158a c2158a5 = c2158aArr[i6];
            if (d6 <= c2158a5.f24293d) {
                if (c2158a5.f24305r) {
                    dArr[0] = c2158a5.c(d6);
                    dArr[1] = c2158aArr[i6].d(d6);
                    return;
                } else {
                    c2158a5.g(d6);
                    dArr[0] = c2158aArr[i6].e();
                    dArr[1] = c2158aArr[i6].f();
                    return;
                }
            }
        }
    }

    @Override // c2.a
    public final void y(double d6, float[] fArr) {
        C2158a[] c2158aArr = this.f24307p;
        C2158a c2158a = c2158aArr[0];
        double d7 = c2158a.f24292c;
        if (d6 < d7) {
            double d8 = d6 - d7;
            if (c2158a.f24305r) {
                double c6 = c2158a.c(d7);
                C2158a c2158a2 = c2158aArr[0];
                fArr[0] = (float) ((c2158a2.f24299l * d8) + c6);
                fArr[1] = (float) ((d8 * c2158aArr[0].f24300m) + c2158a2.d(d7));
                return;
            }
            c2158a.g(d7);
            fArr[0] = (float) ((c2158aArr[0].a() * d8) + c2158aArr[0].e());
            fArr[1] = (float) ((c2158aArr[0].b() * d8) + c2158aArr[0].f());
            return;
        }
        if (d6 > c2158aArr[c2158aArr.length - 1].f24293d) {
            double d9 = c2158aArr[c2158aArr.length - 1].f24293d;
            double d10 = d6 - d9;
            int length = c2158aArr.length - 1;
            C2158a c2158a3 = c2158aArr[length];
            if (c2158a3.f24305r) {
                double c7 = c2158a3.c(d9);
                C2158a c2158a4 = c2158aArr[length];
                fArr[0] = (float) ((c2158a4.f24299l * d10) + c7);
                fArr[1] = (float) ((d10 * c2158aArr[length].f24300m) + c2158a4.d(d9));
                return;
            }
            c2158a3.g(d6);
            fArr[0] = (float) c2158aArr[length].e();
            fArr[1] = (float) c2158aArr[length].f();
            return;
        }
        for (int i6 = 0; i6 < c2158aArr.length; i6++) {
            C2158a c2158a5 = c2158aArr[i6];
            if (d6 <= c2158a5.f24293d) {
                if (c2158a5.f24305r) {
                    fArr[0] = (float) c2158a5.c(d6);
                    fArr[1] = (float) c2158aArr[i6].d(d6);
                    return;
                } else {
                    c2158a5.g(d6);
                    fArr[0] = (float) c2158aArr[i6].e();
                    fArr[1] = (float) c2158aArr[i6].f();
                    return;
                }
            }
        }
    }

    @Override // c2.a
    public final double z(double d6) {
        C2158a[] c2158aArr = this.f24307p;
        double d7 = c2158aArr[0].f24292c;
        if (d6 < d7) {
            d6 = d7;
        }
        if (d6 > c2158aArr[c2158aArr.length - 1].f24293d) {
            d6 = c2158aArr[c2158aArr.length - 1].f24293d;
        }
        for (int i6 = 0; i6 < c2158aArr.length; i6++) {
            C2158a c2158a = c2158aArr[i6];
            if (d6 <= c2158a.f24293d) {
                if (c2158a.f24305r) {
                    return c2158a.f24299l;
                }
                c2158a.g(d6);
                return c2158aArr[i6].a();
            }
        }
        return Double.NaN;
    }
}
