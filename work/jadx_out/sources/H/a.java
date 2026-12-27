package H;

import android.graphics.Color;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1410a = new ThreadLocal();

    public static void a(int i6, int i7, int i8, float[] fArr) {
        float f6;
        float abs;
        float min;
        float min2;
        float f7 = i6 / 255.0f;
        float f8 = i7 / 255.0f;
        float f9 = i8 / 255.0f;
        float max = Math.max(f7, Math.max(f8, f9));
        float min3 = Math.min(f7, Math.min(f8, f9));
        float f10 = max - min3;
        float f11 = (max + min3) / 2.0f;
        float f12 = 0.0f;
        if (max == min3) {
            f6 = 0.0f;
            abs = 0.0f;
        } else {
            if (max == f7) {
                f6 = ((f8 - f9) / f10) % 6.0f;
            } else if (max == f8) {
                f6 = ((f9 - f7) / f10) + 2.0f;
            } else {
                f6 = 4.0f + ((f7 - f8) / f10);
            }
            abs = f10 / (1.0f - Math.abs((2.0f * f11) - 1.0f));
        }
        float f13 = (f6 * 60.0f) % 360.0f;
        if (f13 < 0.0f) {
            f13 += 360.0f;
        }
        if (f13 < 0.0f) {
            min = 0.0f;
        } else {
            min = Math.min(f13, 360.0f);
        }
        fArr[0] = min;
        if (abs < 0.0f) {
            min2 = 0.0f;
        } else {
            min2 = Math.min(abs, 1.0f);
        }
        fArr[1] = min2;
        if (f11 >= 0.0f) {
            f12 = Math.min(f11, 1.0f);
        }
        fArr[2] = f12;
    }

    public static int b(double d6, double d7, double d8) {
        double d9;
        double d10;
        double d11;
        int min;
        int min2;
        double d12 = (((-0.4986d) * d8) + (((-1.5372d) * d7) + (3.2406d * d6))) / 100.0d;
        double d13 = ((0.0415d * d8) + ((1.8758d * d7) + ((-0.9689d) * d6))) / 100.0d;
        double d14 = ((1.057d * d8) + (((-0.204d) * d7) + (0.0557d * d6))) / 100.0d;
        if (d12 > 0.0031308d) {
            d9 = (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d9 = d12 * 12.92d;
        }
        if (d13 > 0.0031308d) {
            d10 = (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d10 = d13 * 12.92d;
        }
        if (d14 > 0.0031308d) {
            d11 = (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d11 = 12.92d * d14;
        }
        int round = (int) Math.round(d9 * 255.0d);
        int i6 = 0;
        if (round < 0) {
            min = 0;
        } else {
            min = Math.min(round, 255);
        }
        int round2 = (int) Math.round(d10 * 255.0d);
        if (round2 < 0) {
            min2 = 0;
        } else {
            min2 = Math.min(round2, 255);
        }
        int round3 = (int) Math.round(d11 * 255.0d);
        if (round3 >= 0) {
            i6 = Math.min(round3, 255);
        }
        return Color.rgb(min, min2, i6);
    }

    public static int c(int i6, float f6, int i7) {
        float f7 = 1.0f - f6;
        return Color.argb((int) ((Color.alpha(i7) * f6) + (Color.alpha(i6) * f7)), (int) ((Color.red(i7) * f6) + (Color.red(i6) * f7)), (int) ((Color.green(i7) * f6) + (Color.green(i6) * f7)), (int) ((Color.blue(i7) * f6) + (Color.blue(i6) * f7)));
    }

    public static double d(int i6, int i7) {
        if (Color.alpha(i7) == 255) {
            if (Color.alpha(i6) < 255) {
                i6 = g(i6, i7);
            }
            double e = e(i6) + 0.05d;
            double e4 = e(i7) + 0.05d;
            return Math.max(e, e4) / Math.min(e, e4);
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i7));
    }

    public static double e(int i6) {
        double pow;
        double pow2;
        double pow3;
        ThreadLocal threadLocal = f1410a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i6);
        int green = Color.green(i6);
        int blue = Color.blue(i6);
        if (dArr.length == 3) {
            double d6 = red / 255.0d;
            if (d6 < 0.04045d) {
                pow = d6 / 12.92d;
            } else {
                pow = Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
            }
            double d7 = green / 255.0d;
            if (d7 < 0.04045d) {
                pow2 = d7 / 12.92d;
            } else {
                pow2 = Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
            }
            double d8 = blue / 255.0d;
            if (d8 < 0.04045d) {
                pow3 = d8 / 12.92d;
            } else {
                pow3 = Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
            }
            dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
            double d9 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
            dArr[1] = d9;
            dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
            return d9 / 100.0d;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    public static int f(int i6, float f6, int i7) {
        int i8 = 255;
        if (Color.alpha(i7) == 255) {
            double d6 = f6;
            if (d(i(i6, 255), i7) < d6) {
                return -1;
            }
            int i9 = 0;
            for (int i10 = 0; i10 <= 10 && i8 - i9 > 1; i10++) {
                int i11 = (i9 + i8) / 2;
                if (d(i(i6, i11), i7) < d6) {
                    i9 = i11;
                } else {
                    i8 = i11;
                }
            }
            return i8;
        }
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(i7));
    }

    public static int g(int i6, int i7) {
        int alpha = Color.alpha(i7);
        int alpha2 = Color.alpha(i6);
        int i8 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i8, h(Color.red(i6), alpha2, Color.red(i7), alpha, i8), h(Color.green(i6), alpha2, Color.green(i7), alpha, i8), h(Color.blue(i6), alpha2, Color.blue(i7), alpha, i8));
    }

    public static int h(int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        return (((255 - i7) * (i8 * i9)) + ((i6 * 255) * i7)) / (i10 * 255);
    }

    public static int i(int i6, int i7) {
        if (i7 >= 0 && i7 <= 255) {
            return (i6 & 16777215) | (i7 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
