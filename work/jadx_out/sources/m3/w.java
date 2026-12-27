package m3;

import android.graphics.Path;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final v f22992a = new v();

    public static double a(double d6, double d7, double d8, double d9) {
        double d10 = d6 * d6;
        double d11 = (((d8 * 3.0d) / d6) - ((d7 * d7) / d10)) / 3.0d;
        double d12 = (((d9 * 27.0d) / d6) + (((((d7 * 2.0d) * d7) * d7) / (d10 * d6)) - (((9.0d * d7) * d8) / d10))) / 27.0d;
        double sqrt = Math.sqrt((((d11 * d11) * d11) / 27.0d) + ((d12 * d12) / 4.0d));
        double d13 = (-d12) / 2.0d;
        return (Math.cbrt(d13 - sqrt) + Math.cbrt(d13 + sqrt)) - (d7 / (d6 * 3.0d));
    }

    public static void b(Path path, float f6, float f7, float f8, float f9, float f10, float f11) {
        float min = Math.min(f10, f11);
        c(path, f6, f7, f8, f9, min, min, min, min);
    }

    public static void c(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        char c6;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        if (path != null) {
            path.reset();
            double d19 = f8 - f6;
            double d20 = f9 - f7;
            if (d19 > 0.0d && d20 > 0.0d) {
                double min = Math.min(d19, d20) * 0.5d;
                double d21 = d(f10, min);
                double d22 = d(f11, min);
                double d23 = d(f12, min);
                double d24 = d(f13, min);
                if (d21 == 0.0d && d22 == 0.0d && d23 == 0.0d && d24 == 0.0d) {
                    path.addRect(f6, f7, f8, f9, Path.Direction.CW);
                    return;
                }
                if (d22 > 0.0d) {
                    d6 = d20;
                    d7 = d(((d19 * 0.5d) - d22) / d22, 1.0d);
                } else {
                    d6 = d20;
                    d7 = 0.0d;
                }
                if (d22 > 0.0d) {
                    d8 = d24;
                    d9 = d(((d6 * 0.5d) - d22) / d22, 1.0d);
                } else {
                    d8 = d24;
                    d9 = 0.0d;
                }
                v vVar = f22992a;
                double[] c7 = vVar.c(d7, d9);
                double d25 = f6;
                double d26 = d25 + d19;
                double d27 = d26 - d22;
                double d28 = f7;
                path.moveTo((float) ((c7[0] * d22) + d27), (float) ((c7[1] * d22) + d28));
                path.cubicTo((float) ((c7[2] * d22) + d27), (float) ((c7[3] * d22) + d28), (float) ((c7[4] * d22) + d27), (float) ((c7[5] * d22) + d28), (float) ((c7[6] * d22) + d27), (float) ((c7[7] * d22) + d28));
                path.cubicTo((float) ((c7[8] * d22) + d27), (float) ((c7[9] * d22) + d28), (float) ((c7[10] * d22) + d27), (float) ((c7[11] * d22) + d28), (float) ((c7[12] * d22) + d27), (float) ((c7[13] * d22) + d28));
                path.cubicTo((float) ((c7[14] * d22) + d27), (float) ((c7[15] * d22) + d28), (float) ((c7[16] * d22) + d27), (float) ((c7[17] * d22) + d28), (float) ((c7[18] * d22) + d27), (float) ((c7[19] * d22) + d28));
                if (d23 > 0.0d) {
                    d10 = 1.0d;
                    d11 = d(((d19 * 0.5d) - d23) / d23, 1.0d);
                } else {
                    d10 = 1.0d;
                    d11 = 0.0d;
                }
                if (d23 > 0.0d) {
                    c6 = 15;
                    d12 = d(((d6 * 0.5d) - d23) / d23, d10);
                } else {
                    c6 = 15;
                    d12 = 0.0d;
                }
                double[] c8 = vVar.c(d11, d12);
                double d29 = d26 - d23;
                double d30 = d28 + d6;
                path.lineTo((float) ((c8[18] * d23) + d29), (float) (d30 - (c8[19] * d23)));
                path.cubicTo((float) ((c8[16] * d23) + d29), (float) (d30 - (c8[17] * d23)), (float) ((c8[14] * d23) + d29), (float) (d30 - (c8[c6] * d23)), (float) ((c8[12] * d23) + d29), (float) (d30 - (c8[13] * d23)));
                path.cubicTo((float) ((c8[10] * d23) + d29), (float) (d30 - (c8[11] * d23)), (float) ((c8[8] * d23) + d29), (float) (d30 - (c8[9] * d23)), (float) ((c8[6] * d23) + d29), (float) (d30 - (c8[7] * d23)));
                path.cubicTo((float) ((c8[4] * d23) + d29), (float) (d30 - (c8[5] * d23)), (float) ((c8[2] * d23) + d29), (float) (d30 - (c8[3] * d23)), (float) ((c8[0] * d23) + d29), (float) (d30 - (c8[1] * d23)));
                if (d8 > 0.0d) {
                    d13 = 1.0d;
                    d14 = d(((d19 * 0.5d) - d8) / d8, 1.0d);
                } else {
                    d13 = 1.0d;
                    d14 = 0.0d;
                }
                if (d8 > 0.0d) {
                    d15 = d(((d6 * 0.5d) - d8) / d8, d13);
                } else {
                    d15 = 0.0d;
                }
                double[] c9 = vVar.c(d14, d15);
                double d31 = d25 + d8;
                path.lineTo((float) (d31 - (c9[0] * d8)), (float) (d30 - (c9[1] * d8)));
                path.cubicTo((float) (d31 - (c9[2] * d8)), (float) (d30 - (c9[3] * d8)), (float) (d31 - (c9[4] * d8)), (float) (d30 - (c9[5] * d8)), (float) (d31 - (c9[6] * d8)), (float) (d30 - (c9[7] * d8)));
                path.cubicTo((float) (d31 - (c9[8] * d8)), (float) (d30 - (c9[9] * d8)), (float) (d31 - (c9[10] * d8)), (float) (d30 - (c9[11] * d8)), (float) (d31 - (c9[12] * d8)), (float) (d30 - (c9[13] * d8)));
                path.cubicTo((float) (d31 - (c9[14] * d8)), (float) (d30 - (c9[c6] * d8)), (float) (d31 - (c9[16] * d8)), (float) (d30 - (c9[17] * d8)), (float) (d31 - (c9[18] * d8)), (float) (d30 - (c9[19] * d8)));
                if (d21 > 0.0d) {
                    d16 = 1.0d;
                    d17 = d(((d19 * 0.5d) - d21) / d21, 1.0d);
                } else {
                    d16 = 1.0d;
                    d17 = 0.0d;
                }
                if (d21 > 0.0d) {
                    d18 = d(((d6 * 0.5d) - d21) / d21, d16);
                } else {
                    d18 = 0.0d;
                }
                double[] c10 = vVar.c(d17, d18);
                double d32 = d25 + d21;
                path.lineTo((float) (d32 - (c10[18] * d21)), (float) ((c10[19] * d21) + d28));
                path.cubicTo((float) (d32 - (c10[16] * d21)), (float) ((c10[17] * d21) + d28), (float) (d32 - (c10[14] * d21)), (float) ((c10[c6] * d21) + d28), (float) (d32 - (c10[12] * d21)), (float) ((c10[13] * d21) + d28));
                path.cubicTo((float) (d32 - (c10[10] * d21)), (float) ((c10[11] * d21) + d28), (float) (d32 - (c10[8] * d21)), (float) ((c10[9] * d21) + d28), (float) (d32 - (c10[6] * d21)), (float) ((c10[7] * d21) + d28));
                path.cubicTo((float) (d32 - (c10[4] * d21)), (float) ((c10[5] * d21) + d28), (float) (d32 - (c10[2] * d21)), (float) ((c10[3] * d21) + d28), (float) (d32 - (c10[0] * d21)), (float) ((c10[1] * d21) + d28));
                path.close();
            }
        }
    }

    public static double d(double d6, double d7) {
        return Math.max(0.0d, Math.min(d7, d6));
    }
}
