package H;

import android.graphics.Path;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public char f1416a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f1417b;

    public d(char c6, float[] fArr) {
        this.f1416a = c6;
        this.f1417b = fArr;
    }

    public static void a(Path path, float f6, float f7, float f8, float f9, float f10, float f11, float f12, boolean z5, boolean z6) {
        double d6;
        double d7;
        boolean z7;
        double radians = Math.toRadians(f12);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d8 = f6;
        double d9 = f7;
        double d10 = f10;
        double d11 = ((d9 * sin) + (d8 * cos)) / d10;
        double d12 = f11;
        double d13 = ((d9 * cos) + ((-f6) * sin)) / d12;
        double d14 = f9;
        double d15 = ((d14 * sin) + (f8 * cos)) / d10;
        double d16 = ((d14 * cos) + ((-f8) * sin)) / d12;
        double d17 = d11 - d15;
        double d18 = d13 - d16;
        double d19 = (d11 + d15) / 2.0d;
        double d20 = (d13 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 != 0.0d) {
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                float sqrt = (float) (Math.sqrt(d21) / 1.99999d);
                a(path, f6, f7, f8, f9, f10 * sqrt, sqrt * f11, f12, z5, z6);
                return;
            }
            double sqrt2 = Math.sqrt(d22);
            double d23 = d17 * sqrt2;
            double d24 = sqrt2 * d18;
            if (z5 == z6) {
                d6 = d19 - d24;
                d7 = d20 + d23;
            } else {
                d6 = d19 + d24;
                d7 = d20 - d23;
            }
            double atan2 = Math.atan2(d13 - d7, d11 - d6);
            double atan22 = Math.atan2(d16 - d7, d15 - d6) - atan2;
            if (atan22 >= 0.0d) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 != z7) {
                if (atan22 > 0.0d) {
                    atan22 -= 6.283185307179586d;
                } else {
                    atan22 += 6.283185307179586d;
                }
            }
            double d25 = d6 * d10;
            double d26 = d7 * d12;
            double d27 = (d25 * cos) - (d26 * sin);
            double d28 = (d26 * cos) + (d25 * sin);
            int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
            double cos2 = Math.cos(radians);
            double sin2 = Math.sin(radians);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            double d29 = d9;
            double d30 = -d10;
            double d31 = d30 * cos2;
            double d32 = d12 * sin2;
            double d33 = (d31 * sin3) - (d32 * cos3);
            double d34 = d30 * sin2;
            double d35 = d12 * cos2;
            double d36 = (cos3 * d35) + (sin3 * d34);
            double d37 = atan22 / ceil;
            double d38 = atan2;
            int i6 = 0;
            while (i6 < ceil) {
                double d39 = d38 + d37;
                double sin4 = Math.sin(d39);
                double cos4 = Math.cos(d39);
                double d40 = d37;
                double d41 = (((d10 * cos2) * cos4) + d27) - (d32 * sin4);
                int i7 = ceil;
                double d42 = d34;
                double d43 = (d35 * sin4) + (d10 * sin2 * cos4) + d28;
                double d44 = (d31 * sin4) - (d32 * cos4);
                double d45 = (cos4 * d35) + (sin4 * d42);
                double d46 = d39 - d38;
                double tan = Math.tan(d46 / 2.0d);
                double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d33 * sqrt3) + d8), (float) ((d36 * sqrt3) + d29), (float) (d41 - (sqrt3 * d44)), (float) (d43 - (sqrt3 * d45)), (float) d41, (float) d43);
                i6++;
                d8 = d41;
                d29 = d43;
                d27 = d27;
                d38 = d39;
                cos2 = cos2;
                d36 = d45;
                d33 = d44;
                d37 = d40;
                ceil = i7;
                d34 = d42;
            }
        }
    }

    public d(d dVar) {
        this.f1416a = dVar.f1416a;
        float[] fArr = dVar.f1417b;
        this.f1417b = com.bumptech.glide.d.k(fArr, fArr.length);
    }
}
