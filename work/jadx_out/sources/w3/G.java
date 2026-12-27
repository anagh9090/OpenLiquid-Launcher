package w3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.LruCache;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final int f24578a = Math.round(153.0f);

    /* renamed from: b, reason: collision with root package name */
    public static final int f24579b = Math.round(229.5f);

    /* renamed from: c, reason: collision with root package name */
    public static final LruCache f24580c = new LruCache(48);

    /* renamed from: d, reason: collision with root package name */
    public static final Bitmap[] f24581d = new Bitmap[3];
    public static final Object e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final J4.b f24582f = new J4.b(17);
    public static final J4.b g = new J4.b(18);

    /* renamed from: h, reason: collision with root package name */
    public static final float[][][] f24583h = {new float[][]{new float[]{1.0f, 0.14f}, new float[]{0.84f, 0.23f}, new float[]{0.67f, 0.13f}, new float[]{0.5f, 0.19f}, new float[]{0.33f, 0.12f}, new float[]{0.17f, 0.25f}, new float[]{0.0f, 0.15f}}, new float[][]{new float[]{1.0f, 0.16f}, new float[]{0.82f, 0.13f}, new float[]{0.62f, 0.26f}, new float[]{0.42f, 0.13f}, new float[]{0.24f, 0.2f}, new float[]{0.09f, 0.14f}, new float[]{0.0f, 0.18f}}, new float[][]{new float[]{1.0f, 0.21f}, new float[]{0.85f, 0.25f}, new float[]{0.66f, 0.12f}, new float[]{0.48f, 0.11f}, new float[]{0.3f, 0.14f}, new float[]{0.14f, 0.26f}, new float[]{0.0f, 0.19f}}, new float[][]{new float[]{1.0f, 0.17f}, new float[]{0.8f, 0.24f}, new float[]{0.61f, 0.15f}, new float[]{0.42f, 0.25f}, new float[]{0.23f, 0.13f}, new float[]{0.1f, 0.19f}, new float[]{0.0f, 0.13f}}, new float[][]{new float[]{1.0f, 0.12f}, new float[]{0.83f, 0.19f}, new float[]{0.65f, 0.13f}, new float[]{0.47f, 0.21f}, new float[]{0.29f, 0.14f}, new float[]{0.15f, 0.27f}, new float[]{0.0f, 0.21f}}, new float[][]{new float[]{1.0f, 0.15f}, new float[]{0.84f, 0.24f}, new float[]{0.66f, 0.12f}, new float[]{0.49f, 0.23f}, new float[]{0.31f, 0.13f}, new float[]{0.15f, 0.23f}, new float[]{0.0f, 0.15f}}};

    /* renamed from: i, reason: collision with root package name */
    public static final float[][][] f24584i = {new float[][]{new float[]{0.16f, 0.46f, 0.048f}, new float[]{0.82f, 0.39f, 0.054f}, new float[]{0.13f, 0.74f, 0.042f}, new float[]{0.85f, 0.69f, 0.046f}, new float[]{0.22f, 0.86f, 0.048f}, new float[]{0.75f, 0.85f, 0.04f}}, new float[][]{new float[]{0.21f, 0.42f, 0.05f}, new float[]{0.84f, 0.46f, 0.044f}, new float[]{0.15f, 0.67f, 0.048f}, new float[]{0.79f, 0.76f, 0.052f}, new float[]{0.29f, 0.85f, 0.038f}, new float[]{0.87f, 0.6f, 0.036f}}, new float[][]{new float[]{0.15f, 0.52f, 0.044f}, new float[]{0.78f, 0.36f, 0.05f}, new float[]{0.24f, 0.78f, 0.05f}, new float[]{0.86f, 0.65f, 0.042f}, new float[]{0.71f, 0.86f, 0.046f}, new float[]{0.14f, 0.38f, 0.038f}}, new float[][]{new float[]{0.18f, 0.44f, 0.046f}, new float[]{0.85f, 0.42f, 0.05f}, new float[]{0.14f, 0.71f, 0.048f}, new float[]{0.82f, 0.79f, 0.044f}, new float[]{0.31f, 0.87f, 0.04f}, new float[]{0.76f, 0.58f, 0.036f}}, new float[][]{new float[]{0.14f, 0.49f, 0.05f}, new float[]{0.8f, 0.41f, 0.042f}, new float[]{0.21f, 0.76f, 0.044f}, new float[]{0.86f, 0.72f, 0.048f}, new float[]{0.68f, 0.86f, 0.042f}, new float[]{0.18f, 0.87f, 0.038f}}, new float[][]{new float[]{0.2f, 0.48f, 0.042f}, new float[]{0.83f, 0.38f, 0.05f}, new float[]{0.14f, 0.69f, 0.046f}, new float[]{0.79f, 0.73f, 0.048f}, new float[]{0.25f, 0.85f, 0.048f}, new float[]{0.86f, 0.55f, 0.038f}}};

    /* renamed from: j, reason: collision with root package name */
    public static final float[][][] f24585j = {new float[][]{new float[]{0.16f, 0.22f, 0.05f, 0.068f}, new float[]{0.35f, 0.14f, 0.03f, 0.036f}, new float[]{0.78f, 0.19f, 0.046f, 0.058f}, new float[]{0.85f, 0.44f, 0.038f, 0.05f}, new float[]{0.15f, 0.6f, 0.042f, 0.056f}, new float[]{0.28f, 0.82f, 0.052f, 0.064f}, new float[]{0.76f, 0.78f, 0.048f, 0.062f}, new float[]{0.54f, 0.88f, 0.032f, 0.038f}, new float[]{0.62f, 0.28f, 0.028f, 0.034f}, new float[]{0.19f, 0.39f, 0.026f, 0.03f}}, new float[][]{new float[]{0.22f, 0.18f, 0.044f, 0.058f}, new float[]{0.72f, 0.15f, 0.052f, 0.066f}, new float[]{0.86f, 0.33f, 0.034f, 0.044f}, new float[]{0.14f, 0.48f, 0.048f, 0.062f}, new float[]{0.82f, 0.65f, 0.046f, 0.06f}, new float[]{0.2f, 0.78f, 0.036f, 0.046f}, new float[]{0.64f, 0.85f, 0.042f, 0.052f}, new float[]{0.42f, 0.22f, 0.028f, 0.034f}, new float[]{0.87f, 0.82f, 0.028f, 0.034f}}, new float[][]{new float[]{0.15f, 0.28f, 0.046f, 0.062f}, new float[]{0.48f, 0.15f, 0.04f, 0.052f}, new float[]{0.82f, 0.24f, 0.048f, 0.064f}, new float[]{0.2f, 0.68f, 0.05f, 0.064f}, new float[]{0.85f, 0.54f, 0.036f, 0.048f}, new float[]{0.74f, 0.84f, 0.046f, 0.058f}, new float[]{0.38f, 0.86f, 0.034f, 0.042f}, new float[]{0.68f, 0.38f, 0.026f, 0.032f}, new float[]{0.14f, 0.14f, 0.026f, 0.032f}}};

    /* renamed from: k, reason: collision with root package name */
    public static final float[][][] f24586k = {new float[][]{new float[]{0.15f, 0.15f, 0.185f, -32.0f, 0.0f, 1.0f}, new float[]{0.34f, 0.08f, 0.125f, 22.0f, 1.0f, 2.0f}, new float[]{0.86f, 0.16f, 0.165f, 38.0f, 0.0f, 0.0f}, new float[]{0.84f, 0.88f, 0.115f, 128.0f, 1.0f, 4.0f}}, new float[][]{new float[]{0.83f, 0.14f, 0.195f, 42.0f, 0.0f, 0.0f}, new float[]{0.66f, 0.08f, 0.12f, -18.0f, 1.0f, 4.0f}, new float[]{0.91f, 0.33f, 0.115f, 76.0f, 1.0f, 2.0f}, new float[]{0.14f, 0.85f, 0.15f, -135.0f, 0.0f, 3.0f}}, new float[][]{new float[]{0.14f, 0.18f, 0.175f, -45.0f, 0.0f, 2.0f}, new float[]{0.09f, 0.37f, 0.12f, -72.0f, 1.0f, 1.0f}, new float[]{0.85f, 0.12f, 0.135f, 28.0f, 0.0f, 3.0f}, new float[]{0.72f, 0.9f, 0.125f, 152.0f, 0.0f, 0.0f}}, new float[][]{new float[]{0.24f, 0.1f, 0.155f, -16.0f, 0.0f, 0.0f}, new float[]{0.76f, 0.11f, 0.165f, 24.0f, 0.0f, 2.0f}, new float[]{0.9f, 0.25f, 0.11f, 64.0f, 1.0f, 1.0f}, new float[]{0.16f, 0.88f, 0.115f, -112.0f, 1.0f, 4.0f}}, new float[][]{new float[]{0.16f, 0.14f, 0.18f, -24.0f, 0.0f, 2.0f}, new float[]{0.11f, 0.78f, 0.13f, -148.0f, 1.0f, 0.0f}, new float[]{0.86f, 0.84f, 0.175f, 142.0f, 0.0f, 3.0f}, new float[]{0.72f, 0.91f, 0.115f, 165.0f, 1.0f, 4.0f}}, new float[][]{new float[]{0.85f, 0.19f, 0.18f, 34.0f, 0.0f, 1.0f}, new float[]{0.9f, 0.42f, 0.125f, 84.0f, 1.0f, 2.0f}, new float[]{0.82f, 0.85f, 0.14f, 134.0f, 0.0f, 0.0f}, new float[]{0.15f, 0.12f, 0.135f, -38.0f, 1.0f, 4.0f}}};

    /* renamed from: l, reason: collision with root package name */
    public static final int[][] f24587l = {new int[]{-37573, -2546138, -7597036, -1996500608}, new int[]{-18611, -765666, -5427702, -1996496766}, new int[]{-6785, -26624, -2604267, -1996491363}, new int[]{-36797, -4776932, -9760998, -1996501888}, new int[]{-3722, -19712, -1683200, -1996490300}};

    public static void a(Canvas canvas, Path path, float f6, float f7, int i6) {
        boolean z5;
        float[][] fArr;
        int i7;
        int i8;
        Canvas canvas2 = canvas;
        char c6 = 3;
        canvas2.save();
        canvas.clipPath(path);
        float[][][] fArr2 = f24586k;
        int i9 = 1;
        int i10 = 0;
        float[][] fArr3 = fArr2[Math.max(0, Math.min(fArr2.length - 1, i6))];
        int length = fArr3.length;
        int i11 = 0;
        while (i11 < length) {
            float[] fArr4 = fArr3[i11];
            float f8 = (fArr4[i10] * f7) + f6;
            float f9 = (fArr4[i9] * f7) + f6;
            float f10 = fArr4[2] * f7;
            float f11 = fArr4[c6];
            if (fArr4[4] > 0.5f) {
                z5 = true;
            } else {
                z5 = false;
            }
            int[][] iArr = f24587l;
            int[] iArr2 = iArr[Math.max(i10, Math.min(iArr.length - i9, (int) fArr4[5]))];
            if (z5) {
                canvas2.save();
                canvas2.translate(f8, f9);
                canvas2.rotate(f11);
                Paint paint = new Paint(i9);
                Paint.Style style = Paint.Style.STROKE;
                paint.setStyle(style);
                Paint.Cap cap = Paint.Cap.ROUND;
                paint.setStrokeCap(cap);
                paint.setStrokeWidth(Math.max(0.8f, 0.065f * f10));
                paint.setColor(iArr2[2]);
                float f12 = f10 * 0.52f;
                float f13 = 0.08f * f10;
                canvas2.drawLine(0.0f, f12, f13, 0.88f * f10, paint);
                Path path2 = new Path();
                float f14 = -f10;
                float f15 = f14 * 0.04f;
                float f16 = f14 * 0.96f;
                path2.moveTo(f15, f16);
                float f17 = f10 * 0.56f;
                path2.cubicTo(f10 * 0.44f, f14 * 0.54f, f17, f10 * 0.16f, 0.0f, f17);
                float f18 = f10 * 0.2f;
                path2.cubicTo(f14 * 0.52f, f18, f14 * 0.46f, f14 * 0.5f, f15, f16);
                path2.close();
                Paint paint2 = new Paint(i9);
                paint2.setColor(1107296256);
                canvas2.save();
                float f19 = f10 * 0.04f;
                canvas2.translate(Math.max(0.5f, f19), Math.max(0.9f, f13));
                canvas2.drawPath(path2, paint2);
                canvas2.restore();
                Paint paint3 = new Paint(1);
                paint3.setShader(new LinearGradient(f14 * 0.2f, f14 * 0.95f, f18, f10 * 0.55f, new int[]{iArr2[0], iArr2[1], iArr2[2]}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                canvas2.drawPath(path2, paint3);
                Paint paint4 = new Paint(1);
                paint4.setStyle(style);
                paint4.setStrokeWidth(Math.max(0.55f, f10 * 0.03f));
                paint4.setColor(1010700288);
                canvas2.drawPath(path2, paint4);
                Paint paint5 = new Paint(1);
                paint5.setStyle(style);
                paint5.setStrokeCap(cap);
                paint5.setStrokeWidth(Math.max(0.6f, f19));
                paint5.setColor(iArr2[3]);
                Path path3 = new Path();
                path3.moveTo(0.0f, f12);
                path3.quadTo(f19, 0.15f * f14, f14 * 0.03f, f14 * 0.78f);
                canvas2.drawPath(path3, paint5);
                paint5.setStrokeWidth(Math.max(0.45f, 0.025f * f10));
                float f20 = 0.01f * f10;
                float f21 = 0.18f * f10;
                canvas2.drawLine(f20, f21, f10 * 0.3f, f15, paint5);
                canvas.drawLine(f20, f21, f14 * 0.28f, f14 * 0.02f, paint5);
                float f22 = f10 * 0.02f;
                float f23 = f14 * 0.14f;
                canvas.drawLine(f22, f23, f10 * 0.24f, f14 * 0.36f, paint5);
                canvas.drawLine(f22, f23, f14 * 0.24f, f14 * 0.34f, paint5);
                canvas.restore();
                fArr = fArr3;
                i7 = length;
                i8 = i11;
            } else {
                canvas2.save();
                canvas2.translate(f8, f9);
                canvas2.rotate(f11);
                Paint paint6 = new Paint(1);
                Paint.Style style2 = Paint.Style.STROKE;
                paint6.setStyle(style2);
                Paint.Cap cap2 = Paint.Cap.ROUND;
                paint6.setStrokeCap(cap2);
                paint6.setStrokeWidth(Math.max(0.9f, 0.075f * f10));
                paint6.setColor(iArr2[2]);
                Path path4 = new Path();
                path4.moveTo(0.0f, 0.4f * f10);
                float f24 = f10 * 0.68f;
                float f25 = -f10;
                float f26 = f10 * 0.92f;
                path4.quadTo(0.06f * f10, f24, f25 * 0.05f, f26);
                canvas2.drawPath(path4, paint6);
                Path path5 = new Path();
                path5.moveTo(0.0f, f25);
                float f27 = 0.72f * f25;
                path5.lineTo(f10 * 0.14f, f27);
                float f28 = f10 * 0.25f;
                float f29 = f25 * 0.77f;
                path5.lineTo(f28, f29);
                float f30 = f10 * 0.24f;
                float f31 = f25 * 0.54f;
                float f32 = f10 * 0.22f;
                fArr = fArr3;
                float f33 = f25 * 0.36f;
                path5.quadTo(f30, f31, f32, f33);
                i7 = length;
                float f34 = f25 * 0.62f;
                path5.lineTo(f10 * 0.58f, f34);
                i8 = i11;
                float f35 = f25 * 0.46f;
                path5.lineTo(f10 * 0.56f, f35);
                float f36 = f25 * 0.38f;
                path5.lineTo(f26, f36);
                float f37 = f25 * 0.14f;
                path5.lineTo(f10 * 0.7f, f37);
                float f38 = f10 * 0.78f;
                float f39 = f25 * 0.04f;
                path5.lineTo(f38, f39);
                float f40 = f10 * 0.04f;
                float f41 = f10 * 0.38f;
                float f42 = f10 * 0.08f;
                path5.quadTo(f10 * 0.52f, f40, f41, f42);
                float f43 = f10 * 0.28f;
                path5.lineTo(f10 * 0.66f, f43);
                float f44 = f10 * 0.42f;
                float f45 = f10 * 0.34f;
                path5.lineTo(f44, f45);
                float f46 = f10 * 0.44f;
                path5.quadTo(f32, f46, 0.0f, f44);
                float f47 = f25 * 0.22f;
                path5.quadTo(f47, f46, f25 * 0.42f, f45);
                path5.lineTo(f25 * 0.66f, f43);
                path5.quadTo(f25 * 0.52f, f40, f36, f42);
                float f48 = f25 * 0.78f;
                path5.lineTo(f48, f39);
                path5.lineTo(f25 * 0.7f, f37);
                path5.lineTo(f25 * 0.92f, f36);
                path5.lineTo(f25 * 0.56f, f35);
                path5.lineTo(f25 * 0.58f, f34);
                path5.quadTo(f25 * 0.24f, f31, f47, f33);
                path5.lineTo(f25 * 0.25f, f29);
                path5.lineTo(f37, f27);
                path5.close();
                Paint paint7 = new Paint(1);
                paint7.setColor(1174405120);
                canvas.save();
                canvas.translate(Math.max(0.6f, f40), Math.max(1.0f, f10 * 0.09f));
                canvas.drawPath(path5, paint7);
                canvas.restore();
                Paint paint8 = new Paint(1);
                paint8.setShader(new LinearGradient(f25 * 0.35f, f25, f28, f10 * 0.45f, new int[]{iArr2[0], iArr2[1], iArr2[2]}, new float[]{0.0f, 0.54f, 1.0f}, Shader.TileMode.CLAMP));
                canvas.drawPath(path5, paint8);
                Paint paint9 = new Paint(1);
                paint9.setStyle(style2);
                paint9.setStrokeWidth(Math.max(0.6f, f10 * 0.032f));
                paint9.setColor(1111363584);
                canvas.drawPath(path5, paint9);
                Paint paint10 = new Paint(1);
                paint10.setStyle(style2);
                paint10.setStrokeCap(cap2);
                paint10.setStrokeWidth(Math.max(0.65f, f10 * 0.042f));
                paint10.setColor(iArr2[3]);
                canvas.drawLine(0.0f, f41, 0.0f, f48, paint10);
                float f49 = f10 * 0.2f;
                float f50 = f25 * 0.28f;
                canvas.drawLine(0.0f, f49, f24, f50, paint10);
                canvas.drawLine(0.0f, f49, f25 * 0.68f, f50, paint10);
                paint10.setStrokeWidth(Math.max(0.5f, f10 * 0.028f));
                float f51 = f10 * 0.3f;
                canvas.drawLine(0.0f, f51, f10 * 0.48f, f30, paint10);
                canvas.drawLine(0.0f, f51, f25 * 0.48f, f30, paint10);
                float f52 = f25 * 0.5f;
                canvas.drawLine(0.0f, f47, f10 * 0.18f, f52, paint10);
                canvas.drawLine(0.0f, f47, f25 * 0.18f, f52, paint10);
                canvas.restore();
            }
            i11 = i8 + 1;
            fArr3 = fArr;
            length = i7;
            c6 = 3;
            i9 = 1;
            i10 = 0;
            canvas2 = canvas;
        }
        canvas.restore();
    }

    public static void b(Canvas canvas, float f6, float f7, int i6) {
        float f8;
        float f9;
        float max = Math.max(0.0f, Math.min(1.0f, f7));
        float max2 = Math.max(1.5f, 0.026f * f6);
        float max3 = Math.max(1.0f, f6 - (2.0f * max2));
        float max4 = Math.max(0.0f, ((f6 * 0.5f) * max) - max2);
        Path path = new Path();
        if (max4 <= 0.5f) {
            float f10 = f6 - max2;
            path.addRect(max2, max2, f10, f10, Path.Direction.CW);
            f8 = max4;
        } else {
            float f11 = f6 - max2;
            f8 = max4;
            m3.w.b(path, max2, max2, f11, f11, f8, max4);
        }
        canvas.save();
        canvas.clipPath(path);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-553648129);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-754974721);
        float[][][] fArr = f24584i;
        char c6 = 0;
        float[][] fArr2 = fArr[Math.max(0, Math.min(fArr.length - 1, i6))];
        int length = fArr2.length;
        int i7 = 0;
        while (i7 < length) {
            float[] fArr3 = fArr2[i7];
            float f12 = fArr3[c6];
            if ((f12 > 0.36f && fArr3[1] < 0.58f) || (f12 > 0.68f && fArr3[1] > 0.72f)) {
                f9 = max3;
            } else {
                f9 = max3;
                p(canvas, (f12 * max3) + max2, (fArr3[1] * max3) + max2, Math.max(1.8f, fArr3[2] * max3), paint, paint2);
            }
            i7++;
            max3 = f9;
            c6 = 0;
        }
        float f13 = max3;
        float f14 = f6 - max2;
        float f15 = f14 - (f8 * 0.25f);
        float f16 = f15 - (0.092f * f13);
        float f17 = f15 - (f13 * 0.088f);
        float f18 = 0.135f * f13;
        Paint paint3 = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint3.setStyle(style);
        paint3.setColor(1006632960);
        canvas.save();
        canvas.translate(0.0f, Math.max(0.8f, 0.014f * f13));
        float f19 = f16 - (f13 * 0.072f);
        float f20 = (f13 * 0.022f) + f17;
        j(canvas, f19, f20, f18, -14.0f, paint3);
        float f21 = (f13 * 0.028f) + f16;
        float f22 = f17 - (0.07f * f13);
        j(canvas, f21, f22, f18, 76.0f, paint3);
        canvas.restore();
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        float f23 = f16 - f18;
        float f24 = f17 - f18;
        float f25 = f18 * 0.6f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint4.setShader(new LinearGradient(f23, f24, f16 + f25, f17 + f25, new int[]{-13393059, -15375562}, (float[]) null, tileMode));
        j(canvas, f19, f20, f18, -14.0f, paint4);
        j(canvas, f21, f22, f18, 76.0f, paint4);
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        float max5 = Math.max(1.8f, 0.036f * f13);
        float f26 = f16 - (max5 * 0.78f);
        float f27 = (0.34f * max5) + f17;
        float f28 = (0.72f * max5) + f16;
        float f29 = (max5 * 0.42f) + f17;
        float f30 = (0.02f * max5) + f16;
        float f31 = f17 - (0.52f * max5);
        paint5.setColor(1073741824);
        float f32 = max5 * 0.25f;
        canvas.drawCircle(f26, f27 + f32, max5, paint5);
        canvas.drawCircle(f28, f29 + f32, max5, paint5);
        canvas.drawCircle(f30, f32 + f31, max5, paint5);
        paint5.setColor(-2090204);
        canvas.drawCircle(f26, f27, max5, paint5);
        canvas.drawCircle(f28, f29, max5, paint5);
        canvas.drawCircle(f30, f31, max5, paint5);
        paint5.setColor(-922746881);
        float max6 = Math.max(0.7f, 0.3f * max5);
        float f33 = max5 * 0.28f;
        canvas.drawCircle(f26 - f33, f27 - f33, max6, paint5);
        canvas.drawCircle(f28 - f33, f29 - f33, max6, paint5);
        canvas.drawCircle(f30 - f33, f31 - f33, max6, paint5);
        float max7 = Math.max(0.0f, Math.min(1.0f, 1.0f - max));
        float f34 = max * max;
        float f35 = 0.095f * f34;
        float j6 = AbstractC1854a.j(f34, 0.14f, 0.78f, f13);
        float j7 = AbstractC1854a.j(f34, 0.11f, 0.68f, f13);
        float f36 = (f14 - (0.905f * j6)) - (f13 * f35);
        float f37 = (f35 * 0.6f * f13) + (max2 - (j7 * 0.032f));
        float f38 = max7 * 0.04f;
        Path path2 = new Path();
        float f39 = (j6 * 0.285f) + f36;
        float f40 = (0.282f * j7) + f37;
        path2.moveTo(f39, f40);
        float f41 = f38 * 0.5f;
        path2.cubicTo((0.382f * j6) + f36, a0.a(0.14f, f41, j7, f37), (j6 * 0.562f) + f36, a0.a(0.062f, f38, j7, f37), (0.672f * j6) + f36, a0.a(0.066f, f38, j7, f37));
        float f42 = (0.782f * j6) + f36;
        float f43 = (j7 * 0.342f) + f37;
        path2.cubicTo(f42, a0.a(0.072f, f41, j7, f37), (0.892f * j6) + f36, (0.19f * j7) + f37, (0.888f * j6) + f36, f43);
        float f44 = (0.838f * j6) + f36;
        float f45 = (j7 * 0.542f) + f37;
        float f46 = (0.668f * j7) + f37;
        path2.cubicTo((0.88f * j6) + f36, (j7 * 0.455f) + f37, f44, f45, f44, f46);
        float f47 = (0.805f * j7) + f37;
        path2.cubicTo(f44, (0.745f * j7) + f37, (0.844f * j6) + f36, (j7 * 0.8f) + f37, (0.816f * j6) + f36, f47);
        float f48 = (0.79f * j6) + f36;
        float f49 = (0.678f * j7) + f37;
        path2.cubicTo(f48, f47, (0.792f * j6) + f36, (0.752f * j7) + f37, (0.788f * j6) + f36, f49);
        float f50 = (0.51f * j7) + f37;
        path2.cubicTo((0.784f * j6) + f36, (j7 * 0.602f) + f37, (0.776f * j6) + f36, (j7 * 0.55f) + f37, (0.746f * j6) + f36, f50);
        float f51 = (0.455f * j6) + f36;
        path2.cubicTo((0.648f * j6) + f36, (0.405f * j7) + f37, f51, (0.308f * j7) + f37, f39, f40);
        path2.close();
        Path path3 = new Path();
        float f52 = (0.274f * j7) + f37;
        path3.moveTo(f39, f52);
        float f53 = (0.388f * j7) + f37;
        path3.cubicTo((j6 * 0.16f) + f36, (0.276f * j7) + f37, (0.032f * j6) + f36, f53, (0.038f * j6) + f36, (0.495f * j7) + f37);
        path3.cubicTo((0.044f * j6) + f36, (0.556f * j7) + f37, (0.118f * j6) + f36, (0.54f * j7) + f37, (0.18f * j6) + f36, f45);
        float f54 = (0.352f * j6) + f36;
        path3.cubicTo(f54, (j7 * 0.562f) + f37, (0.545f * j6) + f36, f49, (0.606f * j6) + f36, (0.798f * j7) + f37);
        path3.cubicTo((0.622f * j6) + f36, (0.84f * j7) + f37, (0.63f * j6) + f36, (0.876f * j7) + f37, (0.674f * j6) + f36, (0.872f * j7) + f37);
        float f55 = (j6 * 0.742f) + f36;
        path3.cubicTo(f55, (0.862f * j7) + f37, (0.796f * j6) + f36, (j7 * 0.728f) + f37, f48, (0.624f * j7) + f37);
        float f56 = (0.77f * j6) + f36;
        path3.cubicTo((0.786f * j6) + f36, (0.57f * j7) + f37, f56, (0.532f * j7) + f37, f55, (0.502f * j7) + f37);
        float f57 = (0.642f * j6) + f36;
        float f58 = (0.296f * j7) + f37;
        path3.cubicTo(f57, (0.396f * j7) + f37, f51, f58, f39, f52);
        path3.close();
        float f59 = (0.826f * j6) + f36;
        float f60 = (0.842f * j7) + f37;
        float max8 = Math.max(2.6f, Math.min(j6, j7) * 0.084f);
        Paint paint6 = new Paint(1);
        paint6.setStyle(style);
        paint6.setColor(1107296256);
        canvas.save();
        canvas.translate(-Math.max(0.6f, 0.008f * f6), Math.max(1.2f, f6 * 0.022f));
        canvas.drawCircle(f59, f60, max8, paint6);
        canvas.drawPath(path2, paint6);
        canvas.drawPath(path3, paint6);
        canvas.restore();
        Paint paint7 = new Paint(1);
        paint7.setStyle(style);
        paint7.setColor(-4866873);
        canvas.drawCircle(f59, f60, max8, paint7);
        Paint paint8 = new Paint(1);
        paint8.setStyle(style);
        paint8.setColor(-1);
        canvas.drawCircle(f59, f60 - (0.16f * max8), max8 * 0.78f, paint8);
        Paint paint9 = new Paint(1);
        paint9.setStyle(style);
        float f61 = (j6 * 0.5f) + f36;
        paint9.setShader(new LinearGradient(f61, (j7 * 0.08f) + f37, (0.82f * j6) + f36, (j7 * 0.78f) + f37, new int[]{-1376256, -2555904, -3932160}, new float[]{0.0f, 0.62f, 1.0f}, tileMode));
        canvas.drawPath(path2, paint9);
        Path path4 = new Path();
        float f62 = (j6 * 0.342f) + f36;
        float f63 = (0.255f * j7) + f37;
        path4.moveTo(f62, f63);
        float f64 = 0.4f * f38;
        path4.cubicTo((j6 * 0.42f) + f36, a0.a(0.165f, f64, j7, f37), (0.56f * j6) + f36, ((0.105f - (f38 * 0.8f)) * j7) + f37, (0.715f * j6) + f36, a0.a(0.125f, f64, j7, f37));
        path4.cubicTo((0.732f * j6) + f36, (0.158f * j7) + f37, (0.692f * j6) + f36, (0.162f * j7) + f37, f57, (0.175f * j7) + f37);
        float f65 = (j7 * 0.312f) + f37;
        path4.cubicTo((0.558f * j6) + f36, (0.205f * j7) + f37, (j6 * 0.542f) + f36, f65, (0.498f * j6) + f36, (0.326f * j7) + f37);
        float f66 = (j7 * 0.278f) + f37;
        path4.cubicTo((0.435f * j6) + f36, f65, f54, f66, f62, f63);
        path4.close();
        Paint paint10 = new Paint(1);
        paint10.setStyle(style);
        paint10.setColor(-56284);
        canvas.drawPath(path4, paint10);
        Path path5 = new Path();
        float f67 = (j6 * 0.415f) + f36;
        float f68 = (0.242f * j7) + f37;
        path5.moveTo(f67, f68);
        path5.cubicTo(f51, ((0.178f - (0.35f * f38)) * j7) + f37, (0.548f * j6) + f36, ((0.145f - (f38 * 0.55f)) * j7) + f37, (j6 * 0.602f) + f36, ((0.148f - (0.45f * f38)) * j7) + f37);
        path5.cubicTo((0.614f * j6) + f36, (0.168f * j7) + f37, (0.552f * j6) + f36, (0.208f * j7) + f37, f61, (0.268f * j7) + f37);
        path5.cubicTo((0.468f * j6) + f36, f58, (0.422f * j6) + f36, (0.275f * j7) + f37, f67, f68);
        path5.close();
        Paint paint11 = new Paint(1);
        paint11.setStyle(style);
        paint11.setColor(-44462);
        canvas.drawPath(path5, paint11);
        Path path6 = new Path();
        float f69 = (j6 * 0.728f) + f36;
        float f70 = (0.252f * j7) + f37;
        path6.moveTo(f69, f70);
        path6.cubicTo((0.778f * j6) + f36, f65, f44, f53, (0.818f * j6) + f36, (0.515f * j7) + f37);
        float f71 = (0.806f * j6) + f36;
        float f72 = (0.592f * j7) + f37;
        path6.cubicTo(f71, f72, f71, (0.662f * j7) + f37, (j6 * 0.8f) + f36, (0.708f * j7) + f37);
        float f73 = (0.398f * j7) + f37;
        path6.cubicTo((0.785f * j6) + f36, (0.615f * j7) + f37, f42, (0.485f * j7) + f37, f56, f73);
        float f74 = (0.758f * j6) + f36;
        float f75 = (0.738f * j6) + f36;
        path6.cubicTo(f74, (0.325f * j7) + f37, f75, (j7 * 0.285f) + f37, f69, f70);
        path6.close();
        Paint paint12 = new Paint(1);
        paint12.setStyle(style);
        paint12.setColor(-5046272);
        canvas.drawPath(path6, paint12);
        Paint paint13 = new Paint(1);
        paint13.setStyle(style);
        paint13.setColor(-4866873);
        canvas.drawPath(path3, paint13);
        Path path7 = new Path();
        float f76 = (j6 * 0.278f) + f36;
        path7.moveTo(f76, f66);
        path7.cubicTo((0.172f * j6) + f36, (0.295f * j7) + f37, (j6 * 0.08f) + f36, (0.39f * j7) + f37, (j6 * 0.088f) + f36, (0.47f * j7) + f37);
        path7.cubicTo((0.096f * j6) + f36, (0.512f * j7) + f37, (j6 * 0.165f) + f36, (0.518f * j7) + f37, (0.248f * j6) + f36, f50);
        path7.lineTo(f76, f66);
        path7.close();
        Paint paint14 = new Paint(1);
        paint14.setStyle(style);
        paint14.setColor(-2761757);
        canvas.drawPath(path7, paint14);
        Path path8 = new Path();
        float f77 = (0.286f * j6) + f36;
        path8.moveTo(f77, f52);
        path8.cubicTo((0.195f * j6) + f36, f43, (0.166f * j6) + f36, (0.44f * j7) + f37, (0.21f * j6) + f36, (0.488f * j7) + f37);
        path8.cubicTo((j6 * 0.312f) + f36, (0.53f * j7) + f37, (0.492f * j6) + f36, f72, (0.618f * j6) + f36, (0.722f * j7) + f37);
        path8.cubicTo((0.666f * j6) + f36, (0.764f * j7) + f37, (0.726f * j6) + f36, (0.742f * j7) + f37, (0.744f * j6) + f36, f46);
        path8.cubicTo(f74, (0.612f * j7) + f37, (0.756f * j6) + f36, f45, f75, (0.504f * j7) + f37);
        path8.cubicTo((0.638f * j6) + f36, f73, (0.452f * j6) + f36, (j7 * 0.298f) + f37, f77, f52);
        path8.close();
        Paint paint15 = new Paint(1);
        paint15.setStyle(style);
        paint15.setColor(-1);
        canvas.drawPath(path8, paint15);
        canvas.restore();
    }

    public static void c(Canvas canvas, float f6, float f7, float f8, float f9, float f10, Paint paint) {
        int i6 = 4;
        float f11 = 4;
        float f12 = (f10 - f9) / f11;
        for (int i7 = 0; i7 < 5; i7++) {
            double radians = Math.toRadians((i7 * f12) + f9);
            canvas.drawLine(f6, f7, (((float) Math.cos(radians)) * f8) + f6, (((float) Math.sin(radians)) * f8) + f7, paint);
        }
        int i8 = 1;
        while (i8 <= i6) {
            float f13 = (i8 / f11) * f8;
            Path path = new Path();
            int i9 = 0;
            while (i9 < i6) {
                double radians2 = Math.toRadians((i9 * f12) + f9);
                int i10 = i9 + 1;
                double radians3 = Math.toRadians((i10 * f12) + f9);
                double d6 = (radians2 + radians3) * 0.5d;
                float f14 = f11;
                float cos = (((float) Math.cos(radians2)) * f13) + f6;
                float sin = (((float) Math.sin(radians2)) * f13) + f7;
                float cos2 = (((float) Math.cos(radians3)) * f13) + f6;
                float sin2 = (((float) Math.sin(radians3)) * f13) + f7;
                float f15 = 0.84f * f13;
                float cos3 = (((float) Math.cos(d6)) * f15) + f6;
                float sin3 = (((float) Math.sin(d6)) * f15) + f7;
                if (i9 == 0) {
                    path.moveTo(cos, sin);
                }
                path.quadTo(cos3, sin3, cos2, sin2);
                i9 = i10;
                f11 = f14;
                i6 = 4;
            }
            canvas.drawPath(path, paint);
            i8++;
            i6 = 4;
        }
    }

    public static void d(Canvas canvas, RectF rectF, int i6, float f6, int i7, int i8) {
        int i9;
        Paint paint;
        if (i6 > 0 && i6 <= 8) {
            float width = rectF.width();
            float height = rectF.height();
            if (width > 4.0f && height > 4.0f) {
                if (i7 < 0) {
                    i7 = 255;
                }
                if (i7 > 0) {
                    int round = Math.round(Math.max(width, height));
                    if (round <= 48) {
                        i9 = 64;
                    } else if (round <= 96) {
                        i9 = 96;
                    } else if (round <= 144) {
                        i9 = 144;
                    } else {
                        i9 = 192;
                    }
                    Bitmap s4 = s(i6, i9, -(Math.round(Math.max(0.0f, Math.min(1.0f, f6)) * 100.0f) + 1000), f6, t(i6, i8));
                    if (s4 != null && !s4.isRecycled() && (paint = (Paint) f24582f.get()) != null) {
                        paint.setAlpha(i7);
                        canvas.drawBitmap(s4, (Rect) null, rectF, paint);
                    }
                }
            }
        }
    }

    public static void e(Canvas canvas, Rect rect, int i6, int i7, int i8) {
        int i9;
        Paint paint;
        int i10;
        int width = rect.width();
        int height = rect.height();
        int r5 = r(i6, M.u());
        if (width > 4 && height > 4 && i7 > 0 && r5 > 0) {
            int max = Math.max(width, height);
            if (max <= 48) {
                i9 = 64;
            } else if (max <= 96) {
                i9 = 96;
            } else if (max <= 144) {
                i9 = 144;
            } else {
                i9 = 192;
            }
            Bitmap s4 = s(i6, i9, com.luutinhit.launcher6.ioslauncher.j.e, com.luutinhit.launcher6.ioslauncher.j.f18400c, t(i6, i8));
            if (s4 != null && !s4.isRecycled() && (paint = (Paint) f24582f.get()) != null && (i10 = (r5 * i7) / 255) > 0) {
                paint.setAlpha(i10);
                canvas.drawBitmap(s4, (Rect) null, rect, paint);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x01ac, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x01bc, code lost:
    
        if ((r4 % 5) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x01a8, code lost:
    
        if ((r4 % 3) == 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0478  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:? -> B:136:0x0305). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(Canvas canvas, Path path, int i6, int i7, float f6, int i8, int i9, float f7) {
        boolean z5;
        int i10;
        Object obj;
        float f8;
        int i11;
        float f9;
        int i12;
        float f10;
        Bitmap bitmap;
        Object obj2;
        int i13;
        int i14;
        float f11;
        float f12;
        int i15;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        if ((i9 == 1 || i9 == 3) && i6 > 0 && i7 > 0 && f7 > 0.01f) {
            float max = Math.max(0.75f, f6);
            float f18 = i6;
            float f19 = i7;
            float f20 = f19 / max;
            if (f18 / max >= 36.0f && f20 >= 20.0f) {
                float max2 = Math.max(0.0f, Math.min(1.0f, f7)) * (r(i9, M.u()) / 255.0f) * 0.82f;
                if (max2 > 0.02f) {
                    int max3 = Math.max(3, Math.min(15, ((int) Math.round(Math.sqrt(r9 * f20) / 28.0d)) + 3));
                    float min = Math.min(i6, i7);
                    float min2 = Math.min(min * 0.18f, Math.max(5.5f, max * 7.0f));
                    float f21 = 2.0f * min2;
                    float max4 = Math.max(4.0f, f18 - f21);
                    float max5 = Math.max(4.0f, f19 - f21);
                    if (f20 >= 78.0f) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    float max6 = Math.max(2.6f, ((0.44f * min) - min2) / 1.18f);
                    float max7 = Math.max(2.4f, Math.min(0.65f * max6, max * 3.6f));
                    float max8 = Math.max(max7 + 1.0f, Math.min(max6, Math.min(min * 0.23f, max * 12.2f)));
                    float min3 = Math.min(min * 0.34f, max * 24.0f);
                    Paint paint = (Paint) f24582f.get();
                    RectF rectF = (RectF) g.get();
                    if (paint != null && rectF != null) {
                        int save = canvas.save();
                        if (path != null && !path.isEmpty()) {
                            canvas.clipPath(path);
                        }
                        int i16 = ((i8 ^ (73856093 * i6)) ^ (19349663 * i7)) ^ (83492791 * i9);
                        if (i16 == 0) {
                            i16 = 1597463007;
                        }
                        float f22 = max4 / max3;
                        int i17 = 0;
                        while (i17 < max3) {
                            float f23 = ((r14 >>> 16) & 32767) / 32767.0f;
                            float f24 = ((r14 >>> 16) & 32767) / 32767.0f;
                            float f25 = ((r14 >>> 16) & 32767) / 32767.0f;
                            float f26 = ((r14 >>> 16) & 32767) / 32767.0f;
                            i16 = (((((((((i16 * 1664525) + 1013904223) * 1664525) + 1013904223) * 1664525) + 1013904223) * 1664525) + 1013904223) * 1664525) + 1013904223;
                            float f27 = max5;
                            int i18 = (i16 >>> 24) & 255;
                            float f28 = f25 * f25;
                            float a6 = a0.a(max8, max7, f28, max7);
                            float f29 = max7;
                            if (f28 <= 0.62f) {
                                if (f28 < 0.25f) {
                                    if (i18 % 2 == 0) {
                                        i10 = 2;
                                    }
                                }
                                i10 = 0;
                            }
                            Bitmap[] bitmapArr = f24581d;
                            float f30 = max8;
                            int length = ((i10 % bitmapArr.length) + bitmapArr.length) % bitmapArr.length;
                            Object obj3 = e;
                            synchronized (obj3) {
                                try {
                                    Bitmap bitmap2 = bitmapArr[length];
                                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                                        bitmap = bitmap2;
                                        i11 = i17;
                                        f8 = f28;
                                        f9 = f18;
                                        i12 = max3;
                                        f10 = f19;
                                    } else {
                                        try {
                                            f8 = f28;
                                        } catch (OutOfMemoryError unused) {
                                            f8 = f28;
                                        }
                                        try {
                                            Bitmap createBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
                                            Canvas canvas2 = new Canvas(createBitmap);
                                            Paint paint2 = new Paint(1);
                                            paint2.setStyle(Paint.Style.STROKE);
                                            paint2.setStrokeCap(Paint.Cap.ROUND);
                                            paint2.setStrokeJoin(Paint.Join.ROUND);
                                            paint2.setColor(-218103809);
                                            Paint paint3 = new Paint(1);
                                            paint3.setStyle(Paint.Style.FILL);
                                            paint3.setColor(-385875969);
                                            float f31 = 24.0f;
                                            if (length == 0) {
                                                p(canvas2, 24.0f, 24.0f, 20.16f, paint2, paint3);
                                                obj2 = obj3;
                                                i11 = i17;
                                                i13 = length;
                                                f9 = f18;
                                                i12 = max3;
                                                f10 = f19;
                                            } else {
                                                Paint paint4 = paint2;
                                                f9 = f18;
                                                if (length == 1) {
                                                    i13 = length;
                                                    paint4.setStrokeWidth(Math.max(1.5f, 2.8224f));
                                                    int i19 = 0;
                                                    while (true) {
                                                        if (i19 >= 6) {
                                                            break;
                                                        }
                                                        Paint paint5 = paint4;
                                                        obj = obj3;
                                                        try {
                                                            double radians = Math.toRadians(i19 * 60.0d);
                                                            float cos = (float) Math.cos(radians);
                                                            float sin = (float) Math.sin(radians);
                                                            Paint paint6 = paint5;
                                                            canvas2.drawLine(f31, f31, (cos * 20.16f) + f31, (sin * 20.16f) + f31, paint6);
                                                            int i20 = 0;
                                                            while (i20 < 2) {
                                                                if (i20 == 0) {
                                                                    f11 = 0.52f;
                                                                } else {
                                                                    f11 = 0.76f;
                                                                }
                                                                if (i20 == 0) {
                                                                    f12 = 0.28f;
                                                                } else {
                                                                    f12 = 0.19f;
                                                                }
                                                                float f32 = 20.16f * f12;
                                                                float f33 = 20.16f * f11;
                                                                float f34 = (cos * f33) + 24.0f;
                                                                float f35 = (sin * f33) + 24.0f;
                                                                double radians2 = radians + Math.toRadians(48.0d);
                                                                double radians3 = radians - Math.toRadians(48.0d);
                                                                canvas2.drawLine(f34, f35, (((float) Math.cos(radians2)) * f32) + f34, (((float) Math.sin(radians2)) * f32) + f35, paint6);
                                                                canvas2.drawLine(f34, f35, (((float) Math.cos(radians3)) * f32) + f34, (((float) Math.sin(radians3)) * f32) + f35, paint6);
                                                                i20++;
                                                                canvas2 = canvas2;
                                                                paint6 = paint6;
                                                                i17 = i17;
                                                            }
                                                            i19++;
                                                            paint4 = paint6;
                                                            obj3 = obj;
                                                            i17 = i17;
                                                            f31 = 24.0f;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            throw th;
                                                        }
                                                    }
                                                    obj2 = obj3;
                                                    i11 = i17;
                                                    Canvas canvas3 = canvas2;
                                                    Paint paint7 = paint4;
                                                    Path path2 = new Path();
                                                    int i21 = 0;
                                                    for (i14 = 6; i21 < i14; i14 = 6) {
                                                        int i22 = max3;
                                                        double radians4 = Math.toRadians(i21 * 60.0d);
                                                        float cos2 = (((float) Math.cos(radians4)) * 6.0480003f) + 24.0f;
                                                        float f36 = f19;
                                                        float sin2 = (((float) Math.sin(radians4)) * 6.0480003f) + 24.0f;
                                                        if (i21 == 0) {
                                                            path2.moveTo(cos2, sin2);
                                                        } else {
                                                            path2.lineTo(cos2, sin2);
                                                        }
                                                        i21++;
                                                        max3 = i22;
                                                        f19 = f36;
                                                    }
                                                    i12 = max3;
                                                    f10 = f19;
                                                    path2.close();
                                                    paint7.setStrokeWidth(Math.max(1.2f, 2.016f));
                                                    paint7.setColor(-922746881);
                                                    canvas3.drawPath(path2, paint7);
                                                    canvas3.drawCircle(24.0f, 24.0f, 2.6207998f, paint3);
                                                } else {
                                                    obj2 = obj3;
                                                    i11 = i17;
                                                    i13 = length;
                                                    i12 = max3;
                                                    f10 = f19;
                                                    Canvas canvas4 = canvas2;
                                                    Paint paint8 = paint4;
                                                    paint8.setStrokeWidth(Math.max(1.6f, 3.2256f));
                                                    int i23 = 0;
                                                    while (i23 < 3) {
                                                        double radians5 = Math.toRadians(i23 * 60.0d);
                                                        Canvas canvas5 = canvas4;
                                                        float cos3 = ((float) Math.cos(radians5)) * 20.16f;
                                                        float sin3 = ((float) Math.sin(radians5)) * 20.16f;
                                                        Paint paint9 = paint8;
                                                        canvas5.drawLine(24.0f - cos3, 24.0f - sin3, 24.0f + cos3, 24.0f + sin3, paint9);
                                                        double radians6 = radians5 + Math.toRadians(52.0d);
                                                        double radians7 = radians5 - Math.toRadians(52.0d);
                                                        float f37 = cos3 * 0.64f;
                                                        float f38 = sin3 * 0.64f;
                                                        float f39 = 24.0f + f37;
                                                        float f40 = 24.0f + f38;
                                                        canvas5.drawLine(f39, f40, (((float) Math.cos(radians6)) * 4.4351997f) + f39, (((float) Math.sin(radians6)) * 4.4351997f) + f40, paint9);
                                                        canvas5.drawLine(f39, f40, (((float) Math.cos(radians7)) * 4.4351997f) + f39, (((float) Math.sin(radians7)) * 4.4351997f) + f40, paint9);
                                                        float f41 = 24.0f - f37;
                                                        float f42 = 24.0f - f38;
                                                        canvas5.drawLine(f41, f42, f41 - (((float) Math.cos(radians6)) * 4.4351997f), f42 - (((float) Math.sin(radians6)) * 4.4351997f), paint9);
                                                        canvas5.drawLine(f41, f42, f41 - (((float) Math.cos(radians7)) * 4.4351997f), f42 - (((float) Math.sin(radians7)) * 4.4351997f), paint9);
                                                        canvas4 = canvas5;
                                                        i23++;
                                                        paint8 = paint9;
                                                    }
                                                    canvas4.drawCircle(24.0f, 24.0f, 4.032f, paint3);
                                                }
                                            }
                                            f24581d[i13] = createBitmap;
                                            bitmap = createBitmap;
                                        } catch (OutOfMemoryError unused2) {
                                            i11 = i17;
                                            f9 = f18;
                                            i12 = max3;
                                            f10 = f19;
                                            bitmap = null;
                                            if (bitmap != null) {
                                            }
                                            i17 = i15 + 1;
                                            max5 = f27;
                                            max8 = f30;
                                            max7 = f29;
                                            f18 = f9;
                                            max3 = i12;
                                            f19 = f10;
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    obj = obj3;
                                    throw th;
                                }
                            }
                            if (bitmap != null) {
                                i15 = i11;
                            } else {
                                float f43 = (a6 * 1.18f) + min2;
                                float min4 = Math.min(f9 * 0.45f, f43);
                                float min5 = Math.min(f10 * 0.45f, f43);
                                i15 = i11;
                                float max9 = Math.max(min4, Math.min(f9 - min4, (((f23 * 0.64f) + i15 + 0.18f) * f22) + min2));
                                if (z5) {
                                    int i24 = i15 % 3;
                                    if (i24 == 0) {
                                        f17 = (0.24f * f24) + 0.1f;
                                        f13 = 0.5f;
                                    } else {
                                        f13 = 0.5f;
                                        if (i24 == 1) {
                                            f17 = (0.24f * f24) + 0.66f;
                                        } else {
                                            if (i15 >= i12 / 3 && i15 < (i12 * 2) / 3) {
                                                f15 = 0.12f;
                                                f16 = f24 * 0.18f;
                                                f17 = f16 + f15;
                                            }
                                            f14 = (0.36f * f24) + 0.32f;
                                            f17 = f14;
                                        }
                                    }
                                } else {
                                    f13 = 0.5f;
                                    if ((i15 & 1) == 0) {
                                        f15 = 0.2f;
                                        f16 = f24 * 0.28f;
                                        f17 = f16 + f15;
                                    } else {
                                        f14 = (f24 * 0.28f) + 0.5f;
                                        f17 = f14;
                                    }
                                }
                                float max10 = Math.max(min5, Math.min(f10 - min5, (f17 * f27) + min2));
                                if (min3 > f43 * f13) {
                                    if (max9 < min3) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    float f44 = f9 - min3;
                                    if (max9 > f44) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (max10 < min3) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    float f45 = f10 - min3;
                                    if (max10 > f45) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    if ((z6 || z7) && (z8 || z9)) {
                                        if (z6) {
                                            f44 = min3;
                                        }
                                        if (z8) {
                                            f45 = min3;
                                        }
                                        float f46 = max9 - f44;
                                        float f47 = max10 - f45;
                                        float max11 = Math.max(0.0f, min3 - f43);
                                        float f48 = (f47 * f47) + (f46 * f46);
                                        if (f48 > max11 * max11) {
                                            if (max11 > f13 && f48 > 1.0E-4f) {
                                                float sqrt = max11 / ((float) Math.sqrt(f48));
                                                max9 = (f46 * sqrt) + f44;
                                                max10 = (f47 * sqrt) + f45;
                                            } else {
                                                max9 = f44;
                                                max10 = f45;
                                            }
                                        }
                                    }
                                }
                                paint.setAlpha(Math.max(36, Math.min(235, Math.round((((1.0f - (f8 * 0.28f)) * 0.38f) + 0.56f) * max2 * 255.0f))));
                                rectF.set(max9 - a6, max10 - a6, max9 + a6, max10 + a6);
                                canvas.save();
                                canvas.rotate(60.0f * f26, max9, max10);
                                canvas.drawBitmap(bitmap, (Rect) null, rectF, paint);
                                canvas.restore();
                            }
                            i17 = i15 + 1;
                            max5 = f27;
                            max8 = f30;
                            max7 = f29;
                            f18 = f9;
                            max3 = i12;
                            f19 = f10;
                        }
                        paint.setAlpha(255);
                        canvas.restoreToCount(save);
                    }
                }
            }
        }
    }

    public static void g(Canvas canvas, Path path, float f6, float f7, float f8) {
        canvas.save();
        canvas.clipPath(path);
        Path path2 = new Path();
        path2.moveTo(f7, f7);
        float f9 = f6 - f7;
        path2.lineTo(f9, f7);
        float f10 = (0.36f * f8) + f7;
        path2.lineTo(f9, f10);
        path2.quadTo(f6 * 0.5f, (0.52f * f8) + f7, f7, f10);
        path2.close();
        Paint paint = new Paint(1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, f7, 0.0f, (0.48f * f8) + f7, new int[]{-1124073473, 1493172223, 318767103}, new float[]{0.0f, 0.55f, 1.0f}, tileMode));
        canvas.drawPath(path2, paint);
        Paint paint2 = new Paint(1);
        float f11 = f9 - (0.24f * f8);
        paint2.setShader(new LinearGradient(0.0f, f11, 0.0f, f9, new int[]{16777215, 1560281087}, (float[]) null, tileMode));
        canvas.drawRect(f7, f11, f9, f9, paint2);
        canvas.restore();
    }

    public static void h(Canvas canvas, float f6, float f7, float f8) {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new RadialGradient(f6, f7, Math.max(1.0f, f8), new int[]{-2659, -13784, -688361}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP));
        float f9 = 0.48f * f8;
        float f10 = 0.52f * f8;
        for (int i6 = 0; i6 < 5; i6++) {
            double radians = Math.toRadians((i6 * 72.0d) - 90.0d);
            canvas.drawCircle((((float) Math.cos(radians)) * f10) + f6, (((float) Math.sin(radians)) * f10) + f7, f9, paint);
        }
        Paint paint2 = new Paint(1);
        paint2.setColor(-2604267);
        canvas.drawCircle(f6, f7, f8 * 0.22f, paint2);
    }

    public static void i(Canvas canvas, Path path, float f6, float f7, float f8) {
        canvas.save();
        canvas.clipPath(path);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(0.8f, 0.011f * f6));
        paint.setColor(-1191182337);
        c(canvas, f7, f7, f8 * 0.44f, 0.0f, 90.0f, paint);
        float f9 = f6 - f7;
        c(canvas, f9, f9, f8 * 0.36f, 180.0f, 270.0f, paint);
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-401337316);
        float f10 = (0.78f * f8) + f7;
        q(canvas, f10, (0.19f * f8) + f7, 0.11f * f8, paint2);
        q(canvas, (0.87f * f8) + f7, (0.31f * f8) + f7, 0.07f * f8, paint2);
        float f11 = (0.84f * f8) + f7;
        float max = Math.max(3.0f, 0.095f * f8);
        Paint paint3 = new Paint(1);
        float f12 = 0.2f * max;
        float f13 = max * 1.2f;
        paint3.setShader(new RadialGradient(f10 - f12, f11 - f12, f13, new int[]{-18611, -37632, -2604267}, (float[]) null, Shader.TileMode.CLAMP));
        float f14 = 1.15f * max;
        float f15 = 0.85f * max;
        canvas.drawOval(new RectF(f10 - f14, f11 - f15, f14 + f10, f15 + f11), paint3);
        Paint paint4 = new Paint(1);
        paint4.setColor(-13730510);
        paint4.setStrokeWidth(Math.max(1.0f, 0.24f * max));
        paint4.setStrokeCap(Paint.Cap.ROUND);
        float f16 = max * 0.15f;
        canvas.drawLine(f10, f11 - (max * 0.8f), f10 + f16, f11 - f13, paint4);
        Paint paint5 = new Paint(1);
        paint5.setColor(-15069440);
        float f17 = 0.36f * max;
        float f18 = f11 - (0.14f * max);
        float f19 = 0.17f * max;
        canvas.drawCircle(f10 - f17, f18, Math.max(0.9f, f19), paint5);
        canvas.drawCircle(f10 + f17, f18, Math.max(0.9f, f19), paint5);
        paint5.setStyle(style);
        paint5.setStrokeWidth(Math.max(0.8f, 0.16f * max));
        float f20 = 0.5f * max;
        canvas.drawArc(new RectF(f10 - f20, f11 - f16, f10 + f20, (max * 0.48f) + f11), 15.0f, 150.0f, false, paint5);
        canvas.restore();
    }

    public static void j(Canvas canvas, float f6, float f7, float f8, float f9, Paint paint) {
        canvas.save();
        canvas.translate(f6, f7);
        canvas.rotate(f9);
        Path path = new Path();
        float f10 = -f8;
        float f11 = f10 * 0.5f;
        path.moveTo(f11, 0.0f);
        path.quadTo(0.0f, f10 * 0.42f, 0.5f * f8, 0.0f);
        path.quadTo(0.0f, f8 * 0.42f, f11, 0.0f);
        path.close();
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    public static void k(Canvas canvas, Rect rect, int i6, int i7) {
        int i8 = P.f24692b.f24690q;
        if (i8 > 0 && i8 <= 8) {
            e(canvas, rect, i8, i6, i7);
        }
    }

    public static void l(Canvas canvas, Path path, float f6, float f7, float f8, float f9) {
        float f10;
        canvas.save();
        canvas.clipPath(path);
        float max = Math.max(1.5f, 0.028f * f6) + f7;
        float max2 = Math.max(0.0f, f9 - (0.025f * f6));
        Path path2 = new Path();
        if (max2 <= 0.5f) {
            float f11 = f6 - max;
            path2.addRect(max, max, f11, f11, Path.Direction.CW);
            f10 = max2;
        } else {
            float f12 = f6 - max;
            f10 = max2;
            m3.w.b(path2, max, max, f12, f12, f10, max2);
        }
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(2.5f, 0.068f * f6));
        paint.setColor(-391636968);
        canvas.drawPath(path2, paint);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(Math.max(1.2f, 0.026f * f6));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, f6, f6, new int[]{-6785, -19712, -2659, -1668608}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawPath(path2, paint2);
        float max3 = Math.max(2.0f, 0.044f * f6) + max;
        float max4 = Math.max(0.0f, f10 - (0.04f * f6));
        Path path3 = new Path();
        if (max4 <= 0.5f) {
            float f13 = f6 - max3;
            path3.addRect(max3, max3, f13, f13, Path.Direction.CW);
        } else {
            float f14 = f6 - max3;
            m3.w.b(path3, max3, max3, f14, f14, max4, max4);
        }
        paint2.setStrokeWidth(Math.max(0.8f, 0.012f * f6));
        canvas.drawPath(path3, paint2);
        float f15 = (0.16f * f8) + f7;
        float max5 = Math.max(3.0f, 0.095f * f8);
        Paint paint3 = new Paint(1);
        paint3.setColor(-4776932);
        canvas.drawCircle(f15, f15, max5, paint3);
        paint2.setStrokeWidth(Math.max(1.0f, 0.016f * f6));
        canvas.drawCircle(f15, f15, max5, paint2);
        float f16 = max5 * 0.65f;
        float f17 = f15 - f16;
        float f18 = f16 + f15;
        canvas.drawLine(f17, f15, f18, f15, paint2);
        canvas.drawLine(f15, f17, f15, f18, paint2);
        float f19 = (0.83f * f8) + f7;
        h(canvas, f19, (0.17f * f8) + f7, 0.088f * f8);
        h(canvas, (0.7f * f8) + f7, (0.1f * f8) + f7, 0.056f * f8);
        float f20 = (0.9f * f8) + f7;
        float f21 = 0.052f * f8;
        h(canvas, f20, (0.3f * f8) + f7, f21);
        h(canvas, f15, f19, 0.082f * f8);
        h(canvas, (0.28f * f8) + f7, f20, f21);
        canvas.restore();
    }

    public static void m(Canvas canvas, float f6, float f7, float f8) {
        float max = Math.max(1.8f, 0.032f * f6) + f7;
        float max2 = Math.max(0.0f, f8 - (0.025f * f6));
        Path path = new Path();
        if (max2 <= 0.5f) {
            float f9 = f6 - max;
            path.addRect(max, max, f9, f9, Path.Direction.CW);
        } else {
            float f10 = f6 - max;
            m3.w.b(path, max, max, f10, f10, max2, max2);
        }
        float f11 = 0.5f * f6;
        SweepGradient sweepGradient = new SweepGradient(f11, f11, new int[]{-16714241, -8691201, -53564, -16718337, -16714241}, new float[]{0.0f, 0.28f, 0.56f, 0.84f, 1.0f});
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setShader(sweepGradient);
        paint.setAlpha(72);
        paint.setStrokeWidth(Math.max(4.0f, 0.088f * f6));
        canvas.drawPath(path, paint);
        paint.setAlpha(140);
        paint.setStrokeWidth(Math.max(2.4f, 0.05f * f6));
        canvas.drawPath(path, paint);
        paint.setAlpha(255);
        paint.setStrokeWidth(Math.max(1.3f, 0.024f * f6));
        canvas.drawPath(path, paint);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(-855638017);
        paint2.setStrokeWidth(Math.max(0.7f, f6 * 0.01f));
        canvas.drawPath(path, paint2);
    }

    public static void n(Canvas canvas, Path path, float f6, float f7, int i6) {
        char c6 = 3;
        canvas.save();
        canvas.clipPath(path);
        char c7 = 1;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        paint4.setColor(-251658241);
        float[][][] fArr = f24585j;
        char c8 = 0;
        float[][] fArr2 = fArr[Math.max(0, Math.min(fArr.length - 1, i6))];
        RectF rectF = new RectF();
        int length = fArr2.length;
        int i7 = 0;
        while (i7 < length) {
            float[] fArr3 = fArr2[i7];
            float f8 = (fArr3[c8] * f7) + f6;
            float f9 = (fArr3[c7] * f7) + f6;
            float max = Math.max(1.8f, fArr3[2] * f7);
            float max2 = Math.max(2.0f, fArr3[c6] * f7);
            paint.setColor(1157627904);
            float f10 = 0.92f * max;
            float[][] fArr4 = fArr2;
            rectF.set(f8 - f10, (0.36f * max2) + (f9 - (0.65f * max2)), f10 + f8, (max2 * 1.15f) + f9);
            canvas.drawOval(rectF, paint);
            rectF.set(f8 - max, f9 - max2, f8 + max, f9 + max2);
            float f11 = max2 * 0.32f;
            paint2.setShader(new RadialGradient((0.2f * max) + f8, f9 + f11, Math.max(max, max2) * 1.15f, new int[]{-1761607681, 953741567, 638593088}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawOval(rectF, paint2);
            paint3.setStrokeWidth(Math.max(0.7f, 0.14f * max));
            paint3.setColor(1728053247);
            canvas.drawOval(rectF, paint3);
            canvas.drawCircle(f8 - (0.32f * max), f9 - f11, Math.max(0.8f, max * 0.28f), paint4);
            i7++;
            fArr2 = fArr4;
            c6 = 3;
            c7 = 1;
            c8 = 0;
        }
        canvas.restore();
    }

    public static void o(Canvas canvas, Path path, float f6, float f7, float f8, int i6) {
        canvas.save();
        canvas.clipPath(path);
        Paint paint = new Paint(1);
        float f9 = f6 - f7;
        float f10 = f8 * 0.45f;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(f7, f9, f10, new int[]{1491334399, 14939391}, (float[]) null, tileMode));
        canvas.drawRect(f7, f7, f9, f9, paint);
        paint.setShader(new RadialGradient(f9, f9, f10, new int[]{1491334399, 14939391}, (float[]) null, tileMode));
        canvas.drawRect(f7, f7, f9, f9, paint);
        Canvas canvas2 = canvas;
        float[][][] fArr = f24583h;
        float[][] fArr2 = fArr[Math.max(0, Math.min(fArr.length - 1, i6))];
        Path path2 = new Path();
        path2.moveTo(f7, f7);
        path2.lineTo(f9, f7);
        float[] fArr3 = fArr2[0];
        path2.lineTo((fArr3[0] * f8) + f7, (fArr3[1] * f8) + f7);
        int i7 = 0;
        while (i7 < fArr2.length - 1) {
            float[] fArr4 = fArr2[i7];
            float f11 = (fArr4[0] * f8) + f7;
            float f12 = (fArr4[1] * f8) + f7;
            i7++;
            float[] fArr5 = fArr2[i7];
            float f13 = (fArr5[0] * f8) + f7;
            float f14 = (fArr5[1] * f8) + f7;
            float f15 = (f11 - f13) * 0.48f;
            path2.cubicTo(f11 - f15, f12, f13 + f15, f14, f13, f14);
        }
        path2.close();
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(1082175700);
        canvas2.save();
        canvas2.translate(0.0f, Math.max(1.0f, 0.015f * f6));
        canvas2.drawPath(path2, paint2);
        canvas2.restore();
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setShader(new LinearGradient(0.0f, f7, 0.0f, (0.28f * f8) + f7, new int[]{-1, -459521, -1510148}, new float[]{0.0f, 0.62f, 1.0f}, Shader.TileMode.CLAMP));
        canvas2.drawPath(path2, paint3);
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeCap(Paint.Cap.ROUND);
        paint4.setColor(-285212673);
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setColor(-520093697);
        float[][][] fArr6 = f24584i;
        float[][] fArr7 = fArr6[Math.max(0, Math.min(fArr6.length - 1, i6))];
        int length = fArr7.length;
        int i8 = 0;
        while (i8 < length) {
            float[] fArr8 = fArr7[i8];
            p(canvas2, (fArr8[0] * f8) + f7, (fArr8[1] * f8) + f7, Math.max(1.8f, fArr8[2] * f8), paint4, paint5);
            i8++;
            canvas2 = canvas;
        }
        canvas.restore();
    }

    public static void p(Canvas canvas, float f6, float f7, float f8, Paint paint, Paint paint2) {
        Paint paint3 = paint;
        paint3.setStrokeWidth(Math.max(1.0f, 0.18f * f8));
        int i6 = 0;
        while (i6 < 3) {
            double radians = Math.toRadians(i6 * 60.0d);
            float cos = ((float) Math.cos(radians)) * f8;
            float sin = ((float) Math.sin(radians)) * f8;
            canvas.drawLine(f6 - cos, f7 - sin, f6 + cos, f7 + sin, paint3);
            if (f8 >= 5.0f) {
                float f9 = cos * 0.58f;
                float f10 = sin * 0.58f;
                float f11 = 0.28f * f8;
                double radians2 = Math.toRadians(45.0d) + radians;
                double radians3 = radians - Math.toRadians(45.0d);
                float cos2 = ((float) Math.cos(radians2)) * f11;
                float sin2 = ((float) Math.sin(radians2)) * f11;
                float cos3 = ((float) Math.cos(radians3)) * f11;
                float sin3 = ((float) Math.sin(radians3)) * f11;
                float f12 = f6 + f9;
                float f13 = f7 + f10;
                canvas.drawLine(f12, f13, f12 + cos2, f13 + sin2, paint);
                canvas.drawLine(f12, f13, f12 + cos3, f13 + sin3, paint);
                float f14 = f6 - f9;
                float f15 = f7 - f10;
                canvas.drawLine(f14, f15, f14 - cos2, f15 - sin2, paint);
                canvas.drawLine(f14, f15, f14 - cos3, f15 - sin3, paint);
            }
            i6++;
            paint3 = paint;
        }
        canvas.drawCircle(f6, f7, Math.max(0.8f, 0.17f * f8), paint2);
    }

    public static void q(Canvas canvas, float f6, float f7, float f8, Paint paint) {
        Path path = new Path();
        float f9 = 0.25f * f8;
        float f10 = f7 - f9;
        path.moveTo(f6, f10);
        float f11 = 0.45f * f8;
        float f12 = 0.55f * f8;
        float f13 = f7 - f12;
        float f14 = f7 - (0.05f * f8);
        path.quadTo(f6 + f11, f13, f6 + f8, f14);
        float f15 = (0.15f * f8) + f7;
        float f16 = 0.22f * f8;
        float f17 = f9 + f7;
        path.quadTo(f6 + f12, f15, f6 + f16, f17);
        path.lineTo(f6, (0.12f * f8) + f7);
        path.lineTo(f6 - f16, f17);
        path.quadTo(f6 - f12, f15, f6 - f8, f14);
        path.quadTo(f6 - f11, f13, f6, f10);
        path.close();
        canvas.drawPath(path, paint);
    }

    public static int r(int i6, int i7) {
        if (i7 != 3 && i7 != 2) {
            return 255;
        }
        if (i6 == 1) {
            return f24578a;
        }
        if (i6 == 2) {
            return Math.round(239.7f);
        }
        if (i6 == 6) {
            return Math.round(216.75f);
        }
        return f24579b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Bitmap s(int i6, int i7, int i8, float f6, int i9) {
        float f7;
        Canvas canvas;
        long j6 = (i7 & 65535) | ((i6 & 15) << 56) | ((i8 & 16777215) << 32) | ((i9 & 255) << 16);
        LruCache lruCache = f24580c;
        synchronized (lruCache) {
            try {
                Bitmap bitmap = (Bitmap) lruCache.get(Long.valueOf(j6));
                if (bitmap != null && !bitmap.isRecycled()) {
                    return bitmap;
                }
                Bitmap bitmap2 = null;
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    float f8 = i7;
                    float max = Math.max(1.0f, 0.014f * f8);
                    float max2 = Math.max(1.0f, f8 - (2.0f * max));
                    float max3 = Math.max(0.0f, ((f8 * 0.5f) * Math.max(0.0f, Math.min(1.0f, f6))) - max);
                    Path path = new Path();
                    if (max3 <= 0.5f) {
                        float f9 = f8 - max;
                        path.addRect(max, max, f9, f9, Path.Direction.CW);
                        f7 = max3;
                    } else {
                        float f10 = f8 - max;
                        f7 = max3;
                        m3.w.b(path, max, max, f10, f10, f7, max3);
                    }
                    switch (i6) {
                        case 1:
                            canvas = canvas2;
                            o(canvas, path, f8, max, max2, i9);
                            break;
                        case 2:
                            canvas = canvas2;
                            g(canvas, path, f8, max, max2);
                            break;
                        case 3:
                            canvas = canvas2;
                            b(canvas, f8, f6, i9);
                            break;
                        case 4:
                            canvas = canvas2;
                            l(canvas, path, f8, max, max2, f7);
                            break;
                        case 5:
                            a(canvas2, path, max, max2, i9);
                            canvas = canvas2;
                            break;
                        case 6:
                            n(canvas2, path, max, max2, i9);
                            canvas = canvas2;
                            break;
                        case 7:
                            m(canvas2, f8, max, f7);
                            canvas = canvas2;
                            break;
                        case 8:
                            i(canvas2, path, f8, max, max2);
                            canvas = canvas2;
                            break;
                        default:
                            canvas = canvas2;
                            break;
                    }
                    canvas.setBitmap(null);
                    bitmap2 = createBitmap;
                } catch (Throwable unused) {
                }
                if (bitmap2 != null) {
                    LruCache lruCache2 = f24580c;
                    synchronized (lruCache2) {
                        lruCache2.put(Long.valueOf(j6), bitmap2);
                    }
                }
                return bitmap2;
            } finally {
            }
        }
    }

    public static int t(int i6, int i7) {
        if (i6 != 1 && i6 != 3) {
            if (i6 == 5) {
                return (((i7 >>> 16) ^ ((-1640531535) * i7)) & Integer.MAX_VALUE) % 6;
            }
            if (i6 == 6) {
                return (((i7 >>> 16) ^ ((-1640531535) * i7)) & Integer.MAX_VALUE) % f24585j.length;
            }
            return 0;
        }
        return (((i7 >>> 16) ^ ((-1640531535) * i7)) & Integer.MAX_VALUE) % 6;
    }

    public static void u() {
        LruCache lruCache = f24580c;
        synchronized (lruCache) {
            lruCache.evictAll();
        }
        synchronized (e) {
            int i6 = 0;
            while (true) {
                try {
                    Bitmap[] bitmapArr = f24581d;
                    if (i6 < bitmapArr.length) {
                        Bitmap bitmap = bitmapArr[i6];
                        if (bitmap != null && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        bitmapArr[i6] = null;
                        i6++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
