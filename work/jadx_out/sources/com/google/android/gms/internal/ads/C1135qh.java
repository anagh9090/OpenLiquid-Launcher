package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.qh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1135qh {

    /* renamed from: a, reason: collision with root package name */
    public final int f13848a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13849b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13850c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13851d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13852f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13853h;

    /* renamed from: i, reason: collision with root package name */
    public final short[] f13854i;

    /* renamed from: j, reason: collision with root package name */
    public short[] f13855j;

    /* renamed from: k, reason: collision with root package name */
    public int f13856k;

    /* renamed from: l, reason: collision with root package name */
    public short[] f13857l;

    /* renamed from: m, reason: collision with root package name */
    public int f13858m;

    /* renamed from: n, reason: collision with root package name */
    public short[] f13859n;

    /* renamed from: o, reason: collision with root package name */
    public int f13860o;

    /* renamed from: p, reason: collision with root package name */
    public int f13861p;

    /* renamed from: q, reason: collision with root package name */
    public int f13862q;

    /* renamed from: r, reason: collision with root package name */
    public int f13863r;

    /* renamed from: s, reason: collision with root package name */
    public int f13864s;

    /* renamed from: t, reason: collision with root package name */
    public int f13865t;

    /* renamed from: u, reason: collision with root package name */
    public int f13866u;

    /* renamed from: v, reason: collision with root package name */
    public int f13867v;

    public C1135qh(float f6, float f7, int i6, int i7, int i8) {
        this.f13848a = i6;
        this.f13849b = i7;
        this.f13850c = f6;
        this.f13851d = f7;
        this.e = i6 / i8;
        this.f13852f = i6 / 400;
        int i9 = i6 / 65;
        this.g = i9;
        int i10 = i9 + i9;
        this.f13853h = i10;
        this.f13854i = new short[i10];
        int i11 = i10 * i7;
        this.f13855j = new short[i11];
        this.f13857l = new short[i11];
        this.f13859n = new short[i11];
    }

    public static void d(int i6, int i7, short[] sArr, int i8, short[] sArr2, int i9, short[] sArr3, int i10) {
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = (i9 * i7) + i11;
            int i13 = (i10 * i7) + i11;
            int i14 = (i8 * i7) + i11;
            for (int i15 = 0; i15 < i6; i15++) {
                sArr[i14] = (short) (((sArr3[i13] * i15) + ((i6 - i15) * sArr2[i12])) / i6);
                i14 += i7;
                i12 += i7;
                i13 += i7;
            }
        }
    }

    public final int a(short[] sArr, int i6, int i7, int i8) {
        int i9 = 1;
        int i10 = 255;
        int i11 = 0;
        int i12 = 0;
        while (i7 <= i8) {
            int i13 = 0;
            for (int i14 = 0; i14 < i7; i14++) {
                int i15 = this.f13849b * i6;
                i13 += Math.abs(sArr[i15 + i14] - sArr[(i15 + i7) + i14]);
            }
            int i16 = i13 * i11;
            int i17 = i9 * i7;
            if (i16 < i17) {
                i9 = i13;
            }
            if (i16 < i17) {
                i11 = i7;
            }
            int i18 = i13 * i10;
            int i19 = i12 * i7;
            if (i18 > i19) {
                i12 = i13;
            }
            if (i18 > i19) {
                i10 = i7;
            }
            i7++;
        }
        this.f13866u = i9 / i11;
        this.f13867v = i12 / i10;
        return i11;
    }

    public final void b(short[] sArr, int i6, int i7) {
        short[] f6 = f(this.f13857l, this.f13858m, i7);
        this.f13857l = f6;
        int i8 = this.f13858m;
        int i9 = this.f13849b;
        System.arraycopy(sArr, i6 * i9, f6, i8 * i9, i7 * i9);
        this.f13858m += i7;
    }

    public final void c(short[] sArr, int i6, int i7) {
        int i8;
        for (int i9 = 0; i9 < this.f13853h / i7; i9++) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = this.f13849b;
                i8 = i12 * i7;
                if (i10 < i8) {
                    i11 += sArr[(i8 * i9) + (i12 * i6) + i10];
                    i10++;
                }
            }
            this.f13854i[i9] = (short) (i11 / i8);
        }
    }

    public final void e() {
        int i6;
        float f6;
        float f7;
        float f8;
        double d6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f9;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z5;
        float f10 = this.f13850c;
        float f11 = this.f13851d;
        float f12 = f10 / f11;
        double d7 = f12;
        int i15 = this.f13848a;
        int i16 = this.f13849b;
        int i17 = 1;
        int i18 = this.f13858m;
        if (d7 <= 1.00001d && d7 >= 0.99999d) {
            b(this.f13855j, 0, this.f13856k);
            this.f13856k = 0;
        } else {
            int i19 = this.f13856k;
            int i20 = this.f13853h;
            if (i19 >= i20) {
                int i21 = 0;
                while (true) {
                    int i22 = this.f13863r;
                    if (i22 > 0) {
                        int min = Math.min(i20, i22);
                        b(this.f13855j, i21, min);
                        this.f13863r -= min;
                        i21 += min;
                        f7 = f12;
                        f8 = f11;
                        d6 = d7;
                        f6 = 1.0f;
                    } else {
                        short[] sArr = this.f13855j;
                        if (i15 > 4000) {
                            i6 = i15 / 4000;
                        } else {
                            i6 = 1;
                        }
                        f6 = 1.0f;
                        int i23 = this.g;
                        int i24 = this.f13852f;
                        if (i16 == i17 && i6 == i17) {
                            i7 = a(sArr, i21, i24, i23);
                            f7 = f12;
                            f8 = f11;
                            d6 = d7;
                        } else {
                            c(sArr, i21, i6);
                            f7 = f12;
                            f8 = f11;
                            short[] sArr2 = this.f13854i;
                            d6 = d7;
                            int a6 = a(sArr2, 0, i24 / i6, i23 / i6);
                            if (i6 != 1) {
                                int i25 = a6 * i6;
                                int i26 = i6 * 4;
                                int i27 = i25 - i26;
                                if (i27 >= i24) {
                                    i24 = i27;
                                }
                                int i28 = i25 + i26;
                                if (i28 <= i23) {
                                    i23 = i28;
                                }
                                if (i16 == 1) {
                                    i7 = a(sArr, i21, i24, i23);
                                } else {
                                    c(sArr, i21, 1);
                                    i7 = a(sArr2, 0, i24, i23);
                                }
                            } else {
                                i7 = a6;
                            }
                        }
                        int i29 = this.f13866u;
                        int i30 = this.f13867v;
                        if (i29 == 0 || (i8 = this.f13864s) == 0 || i30 > i29 * 3 || i29 + i29 <= this.f13865t * 3) {
                            i8 = i7;
                        }
                        int i31 = i21 + i8;
                        this.f13865t = i29;
                        this.f13864s = i7;
                        float f13 = i8;
                        if (d6 > 1.0d) {
                            short[] sArr3 = this.f13855j;
                            float f14 = f7 - 1.0f;
                            if (f7 >= 2.0f) {
                                i10 = (int) (f13 / f14);
                            } else {
                                this.f13863r = (int) (((2.0f - f7) * f13) / f14);
                                i10 = i8;
                            }
                            short[] f15 = f(this.f13857l, this.f13858m, i10);
                            this.f13857l = f15;
                            int i32 = i21;
                            int i33 = i10;
                            d(i33, this.f13849b, f15, this.f13858m, sArr3, i32, sArr3, i31);
                            this.f13858m += i33;
                            i21 = i8 + i33 + i32;
                        } else {
                            int i34 = i21;
                            short[] sArr4 = this.f13855j;
                            float f16 = 1.0f - f7;
                            if (f7 < 0.5f) {
                                i9 = (int) ((f13 * f7) / f16);
                            } else {
                                this.f13863r = (int) ((((f7 + f7) - 1.0f) * f13) / f16);
                                i9 = i8;
                            }
                            int i35 = i8 + i9;
                            short[] f17 = f(this.f13857l, this.f13858m, i35);
                            this.f13857l = f17;
                            System.arraycopy(sArr4, i34 * i16, f17, this.f13858m * i16, i8 * i16);
                            d(i9, this.f13849b, this.f13857l, this.f13858m + i8, sArr4, i31, sArr4, i34);
                            this.f13858m += i35;
                            i21 = i34 + i9;
                        }
                    }
                    if (i21 + i20 > i19) {
                        break;
                    }
                    f12 = f7;
                    f11 = f8;
                    d7 = d6;
                    i17 = 1;
                }
                int i36 = this.f13856k - i21;
                short[] sArr5 = this.f13855j;
                System.arraycopy(sArr5, i21 * i16, sArr5, 0, i36 * i16);
                this.f13856k = i36;
                f9 = this.e * f8;
                if (f9 == f6 && this.f13858m != i18) {
                    int i37 = (int) (i15 / f9);
                    while (true) {
                        if (i37 <= 16384 && i15 <= 16384) {
                            break;
                        }
                        i37 /= 2;
                        i15 /= 2;
                    }
                    int i38 = this.f13858m - i18;
                    short[] f18 = f(this.f13859n, this.f13860o, i38);
                    this.f13859n = f18;
                    System.arraycopy(this.f13857l, i18 * i16, f18, this.f13860o * i16, i38 * i16);
                    this.f13858m = i18;
                    this.f13860o += i38;
                    int i39 = 0;
                    while (true) {
                        i11 = this.f13860o;
                        i12 = i11 - 1;
                        if (i39 >= i12) {
                            break;
                        }
                        while (true) {
                            i13 = this.f13861p + 1;
                            int i40 = i13 * i37;
                            i14 = this.f13862q;
                            if (i40 <= i14 * i15) {
                                break;
                            }
                            this.f13857l = f(this.f13857l, this.f13858m, 1);
                            for (int i41 = 0; i41 < i16; i41++) {
                                short[] sArr6 = this.f13857l;
                                int i42 = this.f13858m * i16;
                                short[] sArr7 = this.f13859n;
                                int i43 = (i39 * i16) + i41;
                                short s4 = sArr7[i43];
                                short s5 = sArr7[i43 + i16];
                                int i44 = this.f13862q * i15;
                                int i45 = this.f13861p;
                                int i46 = i45 * i37;
                                int i47 = (i45 + 1) * i37;
                                int i48 = i47 - i44;
                                int i49 = i47 - i46;
                                sArr6[i42 + i41] = (short) ((((i49 - i48) * s5) + (s4 * i48)) / i49);
                            }
                            this.f13862q++;
                            this.f13858m++;
                        }
                        this.f13861p = i13;
                        if (i13 == i15) {
                            this.f13861p = 0;
                            if (i14 == i37) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            K.W(z5);
                            this.f13862q = 0;
                        }
                        i39++;
                    }
                    if (i12 != 0) {
                        short[] sArr8 = this.f13859n;
                        System.arraycopy(sArr8, i12 * i16, sArr8, 0, (i11 - i12) * i16);
                        this.f13860o -= i12;
                        return;
                    }
                    return;
                }
            }
        }
        f8 = f11;
        f6 = 1.0f;
        f9 = this.e * f8;
        if (f9 == f6) {
        }
    }

    public final short[] f(short[] sArr, int i6, int i7) {
        int length = sArr.length;
        int i8 = this.f13849b;
        int i9 = length / i8;
        if (i6 + i7 <= i9) {
            return sArr;
        }
        return Arrays.copyOf(sArr, (((i9 * 3) / 2) + i7) * i8);
    }
}
