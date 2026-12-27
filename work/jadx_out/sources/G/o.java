package G;

import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: k, reason: collision with root package name */
    public static final o f1242k;

    /* renamed from: a, reason: collision with root package name */
    public final float f1243a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1244b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1245c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1246d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1247f;
    public final float[] g;

    /* renamed from: h, reason: collision with root package name */
    public final float f1248h;

    /* renamed from: i, reason: collision with root package name */
    public final float f1249i;

    /* renamed from: j, reason: collision with root package name */
    public final float f1250j;

    static {
        float f6;
        float[] fArr = b.f1213c;
        float n2 = (float) ((b.n() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f1211a;
        float f7 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f8 = fArr3[0] * f7;
        float f9 = fArr[1];
        float f10 = (fArr3[1] * f9) + f8;
        float f11 = fArr[2];
        float f12 = (fArr3[2] * f11) + f10;
        float[] fArr4 = fArr2[1];
        float f13 = (fArr4[2] * f11) + (fArr4[1] * f9) + (fArr4[0] * f7);
        float[] fArr5 = fArr2[2];
        float f14 = (f11 * fArr5[2]) + (f9 * fArr5[1]) + (f7 * fArr5[0]);
        if (1.0f >= 0.9d) {
            f6 = 0.69f;
        } else {
            f6 = 0.655f;
        }
        float j6 = AbstractC1854a.j((float) Math.exp(((-n2) - 42.0f) / 92.0f), 0.2777778f, 1.0f, 1.0f);
        double d6 = j6;
        if (d6 > 1.0d) {
            j6 = 1.0f;
        } else if (d6 < 0.0d) {
            j6 = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f12) * j6) + 1.0f) - j6, (((100.0f / f13) * j6) + 1.0f) - j6, (((100.0f / f14) * j6) + 1.0f) - j6};
        float f15 = 1.0f / ((5.0f * n2) + 1.0f);
        float f16 = f15 * f15 * f15 * f15;
        float f17 = 1.0f - f16;
        float cbrt = (0.1f * f17 * f17 * ((float) Math.cbrt(n2 * 5.0d))) + (f16 * n2);
        float n5 = b.n() / fArr[1];
        double d7 = n5;
        float sqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f12) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f13) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f14) / 100.0d, 0.42d)};
        float f18 = fArr7[0];
        float f19 = (f18 * 400.0f) / (f18 + 27.13f);
        float f20 = fArr7[1];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr7[2];
        float[] fArr8 = {f19, f21, (400.0f * f22) / (f22 + 27.13f)};
        f1242k = new o(n5, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f6, 1.0f, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public o(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f1247f = f6;
        this.f1243a = f7;
        this.f1244b = f8;
        this.f1245c = f9;
        this.f1246d = f10;
        this.e = f11;
        this.g = fArr;
        this.f1248h = f12;
        this.f1249i = f13;
        this.f1250j = f14;
    }
}
