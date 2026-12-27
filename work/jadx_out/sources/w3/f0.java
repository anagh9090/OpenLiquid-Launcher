package w3;

import android.graphics.Path;

/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f24768a = new e0();

    public static double a(double d6, double d7, double d8, double d9) {
        double d10 = d6 * d6;
        double d11 = (((d8 * 3.0d) / d6) - ((d7 * d7) / d10)) / 3.0d;
        double d12 = (((d9 * 27.0d) / d6) + (((((d7 * 2.0d) * d7) * d7) / (d10 * d6)) - (((9.0d * d7) * d8) / d10))) / 27.0d;
        double sqrt = Math.sqrt((((d11 * d11) * d11) / 27.0d) + ((d12 * d12) / 4.0d));
        double d13 = (-d12) / 2.0d;
        return (Math.cbrt(d13 - sqrt) + Math.cbrt(d13 + sqrt)) - (d7 / (d6 * 3.0d));
    }

    public static double b(double d6, double d7) {
        return Math.max(0.0d, Math.min(d7, d6));
    }

    public static Path c(float f6, float f7, float f8, float f9, float f10, float f11) {
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        e0 e0Var;
        double d16;
        Path path = new Path();
        double d17 = f6 - 0.0f;
        double d18 = f7 - 0.0f;
        double d19 = 0.0d;
        if (d17 > 0.0d && d18 > 0.0d) {
            double min = Math.min(d17, d18) * 0.5d;
            double b2 = b(f8, min);
            double b6 = b(f9, min);
            double b7 = b(f10, min);
            double b8 = b(f11, min);
            if (b2 == 0.0d && b6 == 0.0d && b7 == 0.0d && b8 == 0.0d) {
                path.addRect(0.0f, 0.0f, f6, f7, Path.Direction.CW);
                return path;
            }
            if (b6 > 0.0d) {
                d6 = b(((d17 * 0.5d) - b6) / b6, 1.0d);
            } else {
                d6 = 0.0d;
            }
            if (b6 > 0.0d) {
                d7 = 0.0d;
                d19 = b(((d18 * 0.5d) - b6) / b6, 1.0d);
            } else {
                d7 = 0.0d;
            }
            e0 e0Var2 = f24768a;
            double[] c6 = e0Var2.c(d6, d19);
            double d20 = 0.0f;
            double d21 = d20 + d17;
            double d22 = d21 - b6;
            path.moveTo((float) ((c6[0] * b6) + d22), (float) ((c6[1] * b6) + d20));
            path.cubicTo((float) ((c6[2] * b6) + d22), (float) ((c6[3] * b6) + d20), (float) ((c6[4] * b6) + d22), (float) ((c6[5] * b6) + d20), (float) ((c6[6] * b6) + d22), (float) ((c6[7] * b6) + d20));
            path.cubicTo((float) ((c6[8] * b6) + d22), (float) ((c6[9] * b6) + d20), (float) ((c6[10] * b6) + d22), (float) ((c6[11] * b6) + d20), (float) ((c6[12] * b6) + d22), (float) ((c6[13] * b6) + d20));
            path.cubicTo((float) ((c6[14] * b6) + d22), (float) ((c6[15] * b6) + d20), (float) ((c6[16] * b6) + d22), (float) ((c6[17] * b6) + d20), (float) ((c6[18] * b6) + d22), (float) ((c6[19] * b6) + d20));
            if (b7 > d7) {
                d8 = 1.0d;
                d9 = b(((d17 * 0.5d) - b7) / b7, 1.0d);
            } else {
                d8 = 1.0d;
                d9 = d7;
            }
            if (b7 > d7) {
                d10 = b(((d18 * 0.5d) - b7) / b7, d8);
            } else {
                d10 = d7;
            }
            double[] c7 = e0Var2.c(d9, d10);
            double d23 = d21 - b7;
            double d24 = d20 + d18;
            path.lineTo((float) ((c7[18] * b7) + d23), (float) (d24 - (c7[19] * b7)));
            path.cubicTo((float) ((c7[16] * b7) + d23), (float) (d24 - (c7[17] * b7)), (float) ((c7[14] * b7) + d23), (float) (d24 - (c7[15] * b7)), (float) ((c7[12] * b7) + d23), (float) (d24 - (c7[13] * b7)));
            path.cubicTo((float) ((c7[10] * b7) + d23), (float) (d24 - (c7[11] * b7)), (float) ((c7[8] * b7) + d23), (float) (d24 - (c7[9] * b7)), (float) ((c7[6] * b7) + d23), (float) (d24 - (c7[7] * b7)));
            path.cubicTo((float) ((c7[4] * b7) + d23), (float) (d24 - (c7[5] * b7)), (float) ((c7[2] * b7) + d23), (float) (d24 - (c7[3] * b7)), (float) ((c7[0] * b7) + d23), (float) (d24 - (c7[1] * b7)));
            if (b8 > d7) {
                d11 = 1.0d;
                d12 = b(((d17 * 0.5d) - b8) / b8, 1.0d);
            } else {
                d11 = 1.0d;
                d12 = d7;
            }
            if (b8 > d7) {
                d13 = b(((d18 * 0.5d) - b8) / b8, d11);
            } else {
                d13 = d7;
            }
            double[] c8 = e0Var2.c(d12, d13);
            double d25 = d20 + b8;
            path.lineTo((float) (d25 - (c8[0] * b8)), (float) (d24 - (c8[1] * b8)));
            path.cubicTo((float) (d25 - (c8[2] * b8)), (float) (d24 - (c8[3] * b8)), (float) (d25 - (c8[4] * b8)), (float) (d24 - (c8[5] * b8)), (float) (d25 - (c8[6] * b8)), (float) (d24 - (c8[7] * b8)));
            path.cubicTo((float) (d25 - (c8[8] * b8)), (float) (d24 - (c8[9] * b8)), (float) (d25 - (c8[10] * b8)), (float) (d24 - (c8[11] * b8)), (float) (d25 - (c8[12] * b8)), (float) (d24 - (c8[13] * b8)));
            path.cubicTo((float) (d25 - (c8[14] * b8)), (float) (d24 - (c8[15] * b8)), (float) (d25 - (c8[16] * b8)), (float) (d24 - (c8[17] * b8)), (float) (d25 - (c8[18] * b8)), (float) (d24 - (c8[19] * b8)));
            if (b2 > 0.0d) {
                d14 = 1.0d;
                d15 = b(((d17 * 0.5d) - b2) / b2, 1.0d);
            } else {
                d14 = 1.0d;
                d15 = d7;
            }
            if (b2 > 0.0d) {
                e0Var = e0Var2;
                d16 = b(((d18 * 0.5d) - b2) / b2, d14);
            } else {
                e0Var = e0Var2;
                d16 = d7;
            }
            double[] c9 = e0Var.c(d15, d16);
            double d26 = d20 + b2;
            path.lineTo((float) (d26 - (c9[18] * b2)), (float) ((c9[19] * b2) + d20));
            path.cubicTo((float) (d26 - (c9[16] * b2)), (float) ((c9[17] * b2) + d20), (float) (d26 - (c9[14] * b2)), (float) ((c9[15] * b2) + d20), (float) (d26 - (c9[12] * b2)), (float) ((c9[13] * b2) + d20));
            path.cubicTo((float) (d26 - (c9[10] * b2)), (float) ((c9[11] * b2) + d20), (float) (d26 - (c9[8] * b2)), (float) ((c9[9] * b2) + d20), (float) (d26 - (c9[6] * b2)), (float) ((c9[7] * b2) + d20));
            path.cubicTo((float) (d26 - (c9[4] * b2)), (float) ((c9[5] * b2) + d20), (float) (d26 - (c9[2] * b2)), (float) ((c9[3] * b2) + d20), (float) (d26 - (c9[0] * b2)), (float) ((c9[1] * b2) + d20));
            path.close();
        }
        return path;
    }
}
