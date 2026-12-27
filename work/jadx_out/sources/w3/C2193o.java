package w3;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.SweepGradient;
import android.graphics.Typeface;

/* renamed from: w3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2193o {

    /* renamed from: a, reason: collision with root package name */
    public final Path f24847a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f24848b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f24849c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f24850d;
    public final float[] e = new float[240];

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f24851f = new boolean[60];
    public final float[] g = new float[60];

    /* renamed from: h, reason: collision with root package name */
    public final float[] f24852h = new float[4];

    /* renamed from: i, reason: collision with root package name */
    public final float[] f24853i = new float[4];

    /* renamed from: j, reason: collision with root package name */
    public final float f24854j;

    public C2193o(float f6, float f7, float f8, float f9, int i6, float f10, Typeface typeface) {
        float f11;
        float f12;
        float f13;
        Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f7);
        this.f24847a = e;
        float max = Math.max(2.0f, Math.min(f6, f7) * 0.0026f);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(max);
        int[] iArr = C2194p.f24856Y;
        float[] fArr = C2194p.f24858a0;
        paint.setShader(new SweepGradient(f8, f9, iArr, fArr));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
        this.f24849c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(max);
        paint2.setShader(new SweepGradient(f8, f9, C2194p.f24857Z, fArr));
        this.f24850d = paint2;
        Matrix matrix = new Matrix();
        matrix.setScale(Math.max(0.01f, (f6 - 3.0f) / f6), Math.max(0.01f, (f7 - 3.0f) / f7), f8, f9);
        Path path = new Path();
        e.transform(matrix, path);
        this.f24848b = path;
        float f14 = i6;
        float f15 = f14 * 2.0f;
        float f16 = 4.0f * f14;
        float f17 = 2.5f * f14;
        float f18 = 1.5f * f14;
        float hypot = (float) Math.hypot(f6, f7);
        Region region = new Region();
        region.setPath(e, new Region(0, 0, (int) f6, (int) f7));
        int i7 = 0;
        for (int i8 = 60; i7 < i8; i8 = 60) {
            double radians = Math.toRadians(i7 * 6);
            float cos = (float) Math.cos(radians);
            float sin = (float) Math.sin(radians);
            float f19 = 0.0f;
            float f20 = -1.0f;
            float f21 = -1.0f;
            while (true) {
                if (f19 <= hypot) {
                    float f22 = (cos * f19) + f8;
                    f11 = -1.0f;
                    float f23 = (sin * f19) + f9;
                    if (!region.contains((int) f22, (int) f23)) {
                        break;
                    }
                    f19 += 0.5f;
                    f20 = f22;
                    f21 = f23;
                } else {
                    f11 = -1.0f;
                    break;
                }
            }
            if (f20 != f11) {
                float f24 = f20 - (cos * f18);
                float f25 = f21 - (sin * f18);
                int i9 = i7 % 5;
                if (i9 == 0) {
                    if (i7 % 15 == 0) {
                        f12 = f17;
                    } else {
                        f12 = f16;
                    }
                } else {
                    f12 = f15;
                }
                int i10 = i7 * 4;
                float[] fArr2 = this.e;
                fArr2[i10] = f24;
                fArr2[i10 + 1] = f25;
                fArr2[i10 + 2] = f24 - (cos * f12);
                fArr2[i10 + 3] = f25 - (sin * f12);
                float[] fArr3 = this.g;
                if (i9 == 0) {
                    f13 = 0.39f;
                } else {
                    f13 = 0.3f;
                }
                fArr3[i7] = f13 * f14;
                this.f24851f[i7] = true;
            }
            i7++;
        }
        float f26 = f6 / 6.99f;
        this.f24854j = f26;
        Paint paint3 = new Paint(1);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTypeface(typeface);
        paint3.setTextSize(f26);
        Rect rect = new Rect();
        float f27 = f10 - (f26 * 1.2f);
        int i11 = 0;
        while (i11 < 4) {
            String str = C2194p.f24855X[i11];
            paint3.getTextBounds(str, 0, str.length(), rect);
            double d6 = i11 * 1.5707963267948966d;
            int i12 = i11;
            double d7 = f27;
            this.f24852h[i12] = (float) (f8 + (Math.cos(d6) * d7));
            this.f24853i[i12] = (float) ((Math.sin(d6) * d7) + f9 + (rect.height() / 2.0f));
            i11 = i12 + 1;
        }
    }
}
