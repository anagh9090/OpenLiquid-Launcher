package G;

import android.graphics.Color;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public float f1206a;

    /* renamed from: b, reason: collision with root package name */
    public float f1207b;

    /* renamed from: c, reason: collision with root package name */
    public float f1208c;

    /* renamed from: d, reason: collision with root package name */
    public float f1209d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f1210f;

    public a(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f1206a = f6;
        this.f1207b = f7;
        this.f1208c = f8;
        this.f1209d = f9;
        this.e = f10;
        this.f1210f = f11;
    }

    public static a b(int i6) {
        float f6;
        o oVar = o.f1242k;
        float g = b.g(Color.red(i6));
        float g5 = b.g(Color.green(i6));
        float g6 = b.g(Color.blue(i6));
        float[][] fArr = b.f1214d;
        float[] fArr2 = fArr[0];
        float f7 = (fArr2[2] * g6) + (fArr2[1] * g5) + (fArr2[0] * g);
        float[] fArr3 = fArr[1];
        float f8 = (fArr3[2] * g6) + (fArr3[1] * g5) + (fArr3[0] * g);
        float[] fArr4 = fArr[2];
        float f9 = (g6 * fArr4[2]) + (g5 * fArr4[1]) + (g * fArr4[0]);
        float[][] fArr5 = b.f1211a;
        float[] fArr6 = fArr5[0];
        float f10 = (fArr6[2] * f9) + (fArr6[1] * f8) + (fArr6[0] * f7);
        float[] fArr7 = fArr5[1];
        float f11 = (fArr7[2] * f9) + (fArr7[1] * f8) + (fArr7[0] * f7);
        float[] fArr8 = fArr5[2];
        float f12 = (f9 * fArr8[2]) + (f8 * fArr8[1]) + (f7 * fArr8[0]);
        float[] fArr9 = oVar.g;
        float f13 = fArr9[0] * f10;
        float f14 = fArr9[1] * f11;
        float f15 = fArr9[2] * f12;
        float abs = Math.abs(f13);
        float f16 = oVar.f1248h;
        float pow = (float) Math.pow((abs * f16) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f14) * f16) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f15) * f16) / 100.0d, 0.42d);
        float signum = ((Math.signum(f13) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f14) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f15) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d6 = signum3;
        float f17 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d6)) / 11.0f;
        float f18 = ((float) ((signum + signum2) - (d6 * 2.0d))) / 9.0f;
        float f19 = signum2 * 20.0f;
        float f20 = ((21.0f * signum3) + ((signum * 20.0f) + f19)) / 20.0f;
        float f21 = (((signum * 40.0f) + f19) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f22 = atan2;
        float f23 = (3.1415927f * f22) / 180.0f;
        float f24 = f21 * oVar.f1244b;
        float f25 = oVar.f1243a;
        float f26 = oVar.f1246d;
        float pow4 = ((float) Math.pow(f24 / f25, oVar.f1250j * f26)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f27 = f25 + 4.0f;
        if (f22 < 20.14d) {
            f6 = f22 + 360.0f;
        } else {
            f6 = f22;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, oVar.f1247f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f6 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * oVar.e) * oVar.f1245c) * ((float) Math.sqrt((f18 * f18) + (f17 * f17)))) / (f20 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float f28 = oVar.f1249i * pow5;
        Math.sqrt((r3 * f26) / f27);
        float f29 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f28 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f23;
        return new a(f22, pow5, pow4, f29, log * ((float) Math.cos(d7)), log * ((float) Math.sin(d7)));
    }

    public static a c(float f6, float f7, float f8) {
        o oVar = o.f1242k;
        float f9 = oVar.f1246d;
        Math.sqrt(f6 / 100.0d);
        float f10 = oVar.f1243a + 4.0f;
        float f11 = oVar.f1249i * f7;
        Math.sqrt(((f7 / ((float) Math.sqrt(r1))) * oVar.f1246d) / f10);
        float f12 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float log = ((float) Math.log((f11 * 0.0228d) + 1.0d)) * 43.85965f;
        double d6 = (3.1415927f * f8) / 180.0f;
        return new a(f8, f7, f6, f12, log * ((float) Math.cos(d6)), log * ((float) Math.sin(d6)));
    }

    public void a(float f6, float f7, int i6, int i7, float[] fArr) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = (f7 - 0.5f) * 2.0f;
        float f11 = f8 + this.f1208c;
        float f12 = f9 + this.f1209d;
        float f13 = (this.f1206a * (f6 - 0.5f) * 2.0f) + f11;
        float f14 = (this.f1207b * f10) + f12;
        float radians = (float) Math.toRadians(this.f1210f);
        float radians2 = (float) Math.toRadians(this.e);
        double d6 = radians;
        double d7 = i7 * f10;
        float sin = (((float) ((Math.sin(d6) * ((-i6) * r7)) - (Math.cos(d6) * d7))) * radians2) + f13;
        float cos = (radians2 * ((float) ((Math.cos(d6) * (i6 * r7)) - (Math.sin(d6) * d7)))) + f14;
        fArr[0] = sin;
        fArr[1] = cos;
    }

    public int d(o oVar) {
        float f6;
        float f7 = this.f1207b;
        double d6 = f7;
        float f8 = this.f1208c;
        if (d6 != 0.0d) {
            double d7 = f8;
            if (d7 != 0.0d) {
                f6 = f7 / ((float) Math.sqrt(d7 / 100.0d));
                float pow = (float) Math.pow(f6 / Math.pow(1.64d - Math.pow(0.29d, oVar.f1247f), 0.73d), 1.1111111111111112d);
                double d8 = (this.f1206a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d8) + 3.8d)) * 0.25f;
                float pow2 = oVar.f1243a * ((float) Math.pow(f8 / 100.0d, (1.0d / oVar.f1246d) / oVar.f1250j));
                float f9 = cos * 3846.1538f * oVar.e * oVar.f1245c;
                float f10 = pow2 / oVar.f1244b;
                float sin = (float) Math.sin(d8);
                float cos2 = (float) Math.cos(d8);
                float f11 = (((0.305f + f10) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f9 * 23.0f)));
                float f12 = cos2 * f11;
                float f13 = f11 * sin;
                float f14 = f10 * 460.0f;
                float f15 = ((288.0f * f13) + ((451.0f * f12) + f14)) / 1403.0f;
                float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
                float f17 = ((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f15) * 27.13d) / (400.0d - Math.abs(f15)));
                float signum = Math.signum(f15);
                float f18 = 100.0f / oVar.f1248h;
                float pow3 = signum * f18 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f16) * f18 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
                float signum3 = Math.signum(f17) * f18 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f17) * 27.13d) / (400.0d - Math.abs(f17))), 2.380952380952381d));
                float[] fArr = oVar.g;
                float f19 = pow3 / fArr[0];
                float f20 = signum2 / fArr[1];
                float f21 = signum3 / fArr[2];
                float[][] fArr2 = b.f1212b;
                float[] fArr3 = fArr2[0];
                float f22 = (fArr3[2] * f21) + (fArr3[1] * f20) + (fArr3[0] * f19);
                float[] fArr4 = fArr2[1];
                float f23 = (fArr4[2] * f21) + (fArr4[1] * f20) + (fArr4[0] * f19);
                float[] fArr5 = fArr2[2];
                return H.a.b(f22, f23, (f21 * fArr5[2]) + (f20 * fArr5[1]) + (f19 * fArr5[0]));
            }
        }
        f6 = 0.0f;
        float pow4 = (float) Math.pow(f6 / Math.pow(1.64d - Math.pow(0.29d, oVar.f1247f), 0.73d), 1.1111111111111112d);
        double d82 = (this.f1206a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d82) + 3.8d)) * 0.25f;
        float pow22 = oVar.f1243a * ((float) Math.pow(f8 / 100.0d, (1.0d / oVar.f1246d) / oVar.f1250j));
        float f92 = cos3 * 3846.1538f * oVar.e * oVar.f1245c;
        float f102 = pow22 / oVar.f1244b;
        float sin2 = (float) Math.sin(d82);
        float cos22 = (float) Math.cos(d82);
        float f112 = (((0.305f + f102) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (f92 * 23.0f)));
        float f122 = cos22 * f112;
        float f132 = f112 * sin2;
        float f142 = f102 * 460.0f;
        float f152 = ((288.0f * f132) + ((451.0f * f122) + f142)) / 1403.0f;
        float f162 = ((f142 - (891.0f * f122)) - (261.0f * f132)) / 1403.0f;
        float f172 = ((f142 - (f122 * 220.0f)) - (f132 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f152) * 27.13d) / (400.0d - Math.abs(f152)));
        float signum4 = Math.signum(f152);
        float f182 = 100.0f / oVar.f1248h;
        float pow32 = signum4 * f182 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f162) * f182 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f162) * 27.13d) / (400.0d - Math.abs(f162))), 2.380952380952381d));
        float signum32 = Math.signum(f172) * f182 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f172) * 27.13d) / (400.0d - Math.abs(f172))), 2.380952380952381d));
        float[] fArr6 = oVar.g;
        float f192 = pow32 / fArr6[0];
        float f202 = signum22 / fArr6[1];
        float f212 = signum32 / fArr6[2];
        float[][] fArr22 = b.f1212b;
        float[] fArr32 = fArr22[0];
        float f222 = (fArr32[2] * f212) + (fArr32[1] * f202) + (fArr32[0] * f192);
        float[] fArr42 = fArr22[1];
        float f232 = (fArr42[2] * f212) + (fArr42[1] * f202) + (fArr42[0] * f192);
        float[] fArr52 = fArr22[2];
        return H.a.b(f222, f232, (f212 * fArr52[2]) + (f202 * fArr52[1]) + (f192 * fArr52[0]));
    }
}
