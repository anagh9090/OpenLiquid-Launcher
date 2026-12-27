package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public float[] f5555a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f5556b;

    /* renamed from: c, reason: collision with root package name */
    public final float[] f5557c;

    /* renamed from: d, reason: collision with root package name */
    public Path f5558d;
    public final Paint e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f5559f;
    public final Paint g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f5560h;

    /* renamed from: i, reason: collision with root package name */
    public final Paint f5561i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f5562j;

    /* renamed from: k, reason: collision with root package name */
    public int f5563k;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f5564l = new Rect();

    /* renamed from: m, reason: collision with root package name */
    public final int f5565m = 1;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f5566n;

    public t(MotionLayout motionLayout) {
        this.f5566n = motionLayout;
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f5559f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f5560h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f5562j = new float[8];
        Paint paint5 = new Paint();
        this.f5561i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f5557c = new float[100];
        this.f5556b = new int[50];
    }

    public final void a(Canvas canvas, int i6, int i7, p pVar) {
        Canvas canvas2;
        int i8;
        int i9;
        float f6;
        int[] iArr = this.f5556b;
        int i10 = 4;
        if (i6 == 4) {
            boolean z5 = false;
            boolean z6 = false;
            for (int i11 = 0; i11 < this.f5563k; i11++) {
                int i12 = iArr[i11];
                if (i12 == 1) {
                    z5 = true;
                }
                if (i12 == 0) {
                    z6 = true;
                }
            }
            if (z5) {
                float[] fArr = this.f5555a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
            }
            if (z6) {
                b(canvas);
            }
        }
        if (i6 == 2) {
            float[] fArr2 = this.f5555a;
            canvas2 = canvas;
            canvas2.drawLine(fArr2[0], fArr2[1], fArr2[fArr2.length - 2], fArr2[fArr2.length - 1], this.g);
        } else {
            canvas2 = canvas;
        }
        if (i6 == 3) {
            b(canvas);
        }
        canvas2.drawLines(this.f5555a, this.e);
        View view = pVar.f5526b;
        if (view != null) {
            i8 = view.getWidth();
            i9 = pVar.f5526b.getHeight();
        } else {
            i8 = 0;
            i9 = 0;
        }
        int i13 = 1;
        while (i13 < i7 - 1) {
            if (i6 != i10 || iArr[i13 - 1] != 0) {
                int i14 = i13 * 2;
                float[] fArr3 = this.f5557c;
                float f7 = fArr3[i14];
                float f8 = fArr3[i14 + 1];
                this.f5558d.reset();
                this.f5558d.moveTo(f7, f8 + 10.0f);
                this.f5558d.lineTo(f7 + 10.0f, f8);
                this.f5558d.lineTo(f7, f8 - 10.0f);
                this.f5558d.lineTo(f7 - 10.0f, f8);
                this.f5558d.close();
                int i15 = i13 - 1;
                Paint paint = this.f5561i;
                if (i6 == i10) {
                    int i16 = iArr[i15];
                    if (i16 == 1) {
                        d(canvas2, f7 - 0.0f, f8 - 0.0f);
                    } else if (i16 == 0) {
                        c(canvas2, f7 - 0.0f, f8 - 0.0f);
                    } else if (i16 == 2) {
                        f6 = f8;
                        e(canvas2, f7 - 0.0f, f6 - 0.0f, i8, i9);
                        canvas2.drawPath(this.f5558d, paint);
                    }
                    f6 = f8;
                    canvas2.drawPath(this.f5558d, paint);
                } else {
                    f6 = f8;
                }
                if (i6 == 2) {
                    d(canvas2, f7 - 0.0f, f6 - 0.0f);
                }
                if (i6 == 3) {
                    c(canvas2, f7 - 0.0f, f6 - 0.0f);
                }
                if (i6 == 6) {
                    e(canvas2, f7 - 0.0f, f6 - 0.0f, i8, i9);
                }
                canvas2.drawPath(this.f5558d, paint);
            }
            i13++;
            i10 = 4;
        }
        float[] fArr4 = this.f5555a;
        if (fArr4.length > 1) {
            float f9 = fArr4[0];
            float f10 = fArr4[1];
            Paint paint2 = this.f5559f;
            canvas2.drawCircle(f9, f10, 8.0f, paint2);
            float[] fArr5 = this.f5555a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
        }
    }

    public final void b(Canvas canvas) {
        float[] fArr = this.f5555a;
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[fArr.length - 2];
        float f9 = fArr[fArr.length - 1];
        float min = Math.min(f6, f8);
        float max = Math.max(f7, f9);
        float max2 = Math.max(f6, f8);
        float max3 = Math.max(f7, f9);
        Paint paint = this.g;
        canvas.drawLine(min, max, max2, max3, paint);
        canvas.drawLine(Math.min(f6, f8), Math.min(f7, f9), Math.min(f6, f8), Math.max(f7, f9), paint);
    }

    public final void c(Canvas canvas, float f6, float f7) {
        float[] fArr = this.f5555a;
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[fArr.length - 2];
        float f11 = fArr[fArr.length - 1];
        float min = Math.min(f8, f10);
        float max = Math.max(f9, f11);
        float min2 = f6 - Math.min(f8, f10);
        float max2 = Math.max(f9, f11) - f7;
        String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f10 - f8)) + 0.5d)) / 100.0f);
        Paint paint = this.f5560h;
        paint.getTextBounds(str, 0, str.length(), this.f5564l);
        Rect rect = this.f5564l;
        canvas.drawText(str, ((min2 / 2.0f) - (rect.width() / 2)) + min, f7 - 20.0f, paint);
        float min3 = Math.min(f8, f10);
        Paint paint2 = this.g;
        canvas.drawLine(f6, f7, min3, f7, paint2);
        String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f11 - f9)) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), this.f5564l);
        canvas.drawText(str2, f6 + 5.0f, max - ((max2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f6, f7, f6, Math.max(f9, f11), paint2);
    }

    public final void d(Canvas canvas, float f6, float f7) {
        float[] fArr = this.f5555a;
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[fArr.length - 2];
        float f11 = fArr[fArr.length - 1];
        float hypot = (float) Math.hypot(f8 - f10, f9 - f11);
        float f12 = f10 - f8;
        float f13 = f11 - f9;
        float f14 = (((f7 - f9) * f13) + ((f6 - f8) * f12)) / (hypot * hypot);
        float f15 = (f12 * f14) + f8;
        float f16 = (f14 * f13) + f9;
        Path path = new Path();
        path.moveTo(f6, f7);
        path.lineTo(f15, f16);
        float hypot2 = (float) Math.hypot(f15 - f6, f16 - f7);
        String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
        Paint paint = this.f5560h;
        paint.getTextBounds(str, 0, str.length(), this.f5564l);
        canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f5564l.width() / 2), -20.0f, paint);
        canvas.drawLine(f6, f7, f15, f16, this.g);
    }

    public final void e(Canvas canvas, float f6, float f7, int i6, int i7) {
        StringBuilder sb = new StringBuilder("");
        MotionLayout motionLayout = this.f5566n;
        sb.append(((int) ((((f6 - (i6 / 2)) * 100.0f) / (motionLayout.getWidth() - i6)) + 0.5d)) / 100.0f);
        String sb2 = sb.toString();
        Paint paint = this.f5560h;
        paint.getTextBounds(sb2, 0, sb2.length(), this.f5564l);
        Rect rect = this.f5564l;
        canvas.drawText(sb2, ((f6 / 2.0f) - (rect.width() / 2)) + 0.0f, f7 - 20.0f, paint);
        float min = Math.min(0.0f, 1.0f);
        Paint paint2 = this.g;
        canvas.drawLine(f6, f7, min, f7, paint2);
        String str = "" + (((int) ((((f7 - (i7 / 2)) * 100.0f) / (motionLayout.getHeight() - i7)) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), this.f5564l);
        canvas.drawText(str, f6 + 5.0f, 0.0f - ((f7 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f6, f7, f6, Math.max(0.0f, 1.0f), paint2);
    }
}
