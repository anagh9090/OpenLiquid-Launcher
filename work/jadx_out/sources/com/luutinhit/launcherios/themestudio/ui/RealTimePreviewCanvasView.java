package com.luutinhit.launcherios.themestudio.ui;

import D3.k;
import H.a;
import P3.c;
import P3.d;
import P3.n;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcher6.ioslauncher.j;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Locale;
import k0.AbstractC1854a;
import l3.C1893f;
import m3.w;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.G;
import w3.M;

/* loaded from: classes.dex */
public class RealTimePreviewCanvasView extends View {

    /* renamed from: E0, reason: collision with root package name */
    public static final /* synthetic */ int f20593E0 = 0;

    /* renamed from: A, reason: collision with root package name */
    public final RectF f20594A;

    /* renamed from: A0, reason: collision with root package name */
    public Bitmap f20595A0;

    /* renamed from: B, reason: collision with root package name */
    public final RectF f20596B;

    /* renamed from: B0, reason: collision with root package name */
    public float f20597B0;

    /* renamed from: C, reason: collision with root package name */
    public final RectF f20598C;

    /* renamed from: C0, reason: collision with root package name */
    public float f20599C0;

    /* renamed from: D, reason: collision with root package name */
    public final Path f20600D;

    /* renamed from: D0, reason: collision with root package name */
    public final IdentityHashMap f20601D0;

    /* renamed from: E, reason: collision with root package name */
    public final Path f20602E;

    /* renamed from: F, reason: collision with root package name */
    public final Path f20603F;

    /* renamed from: G, reason: collision with root package name */
    public final Path f20604G;

    /* renamed from: H, reason: collision with root package name */
    public final String f20605H;

    /* renamed from: I, reason: collision with root package name */
    public final float f20606I;

    /* renamed from: J, reason: collision with root package name */
    public int f20607J;

    /* renamed from: K, reason: collision with root package name */
    public int f20608K;

    /* renamed from: L, reason: collision with root package name */
    public int f20609L;

    /* renamed from: M, reason: collision with root package name */
    public int f20610M;

    /* renamed from: N, reason: collision with root package name */
    public int f20611N;

    /* renamed from: O, reason: collision with root package name */
    public int f20612O;

    /* renamed from: P, reason: collision with root package name */
    public int f20613P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f20614Q;

    /* renamed from: R, reason: collision with root package name */
    public int f20615R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f20616S;

    /* renamed from: T, reason: collision with root package name */
    public int f20617T;

    /* renamed from: U, reason: collision with root package name */
    public int f20618U;

    /* renamed from: V, reason: collision with root package name */
    public int f20619V;

    /* renamed from: W, reason: collision with root package name */
    public int f20620W;

    /* renamed from: a0, reason: collision with root package name */
    public int f20621a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f20622b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f20623c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f20624d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f20625e0;
    public boolean f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f20626g0;

    /* renamed from: h0, reason: collision with root package name */
    public d f20627h0;

    /* renamed from: i0, reason: collision with root package name */
    public Bitmap f20628i0;

    /* renamed from: j0, reason: collision with root package name */
    public Bitmap f20629j0;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f20630k;

    /* renamed from: k0, reason: collision with root package name */
    public Bitmap f20631k0;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f20632l;

    /* renamed from: l0, reason: collision with root package name */
    public float f20633l0;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f20634m;

    /* renamed from: m0, reason: collision with root package name */
    public ValueAnimator f20635m0;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f20636n;

    /* renamed from: n0, reason: collision with root package name */
    public float f20637n0;

    /* renamed from: o, reason: collision with root package name */
    public final TextPaint f20638o;

    /* renamed from: o0, reason: collision with root package name */
    public int f20639o0;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f20640p;

    /* renamed from: p0, reason: collision with root package name */
    public float f20641p0;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f20642q;

    /* renamed from: q0, reason: collision with root package name */
    public int f20643q0;

    /* renamed from: r, reason: collision with root package name */
    public final Paint f20644r;

    /* renamed from: r0, reason: collision with root package name */
    public float f20645r0;

    /* renamed from: s, reason: collision with root package name */
    public final Paint f20646s;

    /* renamed from: s0, reason: collision with root package name */
    public float f20647s0;

    /* renamed from: t, reason: collision with root package name */
    public final Paint f20648t;

    /* renamed from: t0, reason: collision with root package name */
    public float f20649t0;

    /* renamed from: u, reason: collision with root package name */
    public final Matrix f20650u;

    /* renamed from: u0, reason: collision with root package name */
    public float f20651u0;

    /* renamed from: v, reason: collision with root package name */
    public final Matrix f20652v;

    /* renamed from: v0, reason: collision with root package name */
    public float f20653v0;

    /* renamed from: w, reason: collision with root package name */
    public final Matrix f20654w;

    /* renamed from: w0, reason: collision with root package name */
    public int f20655w0;

    /* renamed from: x, reason: collision with root package name */
    public final Matrix f20656x;

    /* renamed from: x0, reason: collision with root package name */
    public LinearGradient f20657x0;

    /* renamed from: y, reason: collision with root package name */
    public final Matrix f20658y;

    /* renamed from: y0, reason: collision with root package name */
    public LinearGradient f20659y0;

    /* renamed from: z, reason: collision with root package name */
    public final Rect f20660z;

    /* renamed from: z0, reason: collision with root package name */
    public BitmapShader f20661z0;

    public RealTimePreviewCanvasView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f20630k = new Paint(3);
        this.f20632l = new Paint(3);
        this.f20634m = new Paint(1);
        Paint paint = new Paint(1);
        this.f20636n = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f20638o = textPaint;
        Paint paint2 = new Paint(1);
        this.f20640p = paint2;
        this.f20642q = new Paint(1);
        Paint paint3 = new Paint(1);
        this.f20644r = paint3;
        Paint paint4 = new Paint(1);
        this.f20646s = paint4;
        Paint paint5 = new Paint(1);
        this.f20648t = paint5;
        this.f20650u = new Matrix();
        this.f20652v = new Matrix();
        this.f20654w = new Matrix();
        this.f20656x = new Matrix();
        this.f20658y = new Matrix();
        this.f20660z = new Rect();
        this.f20594A = new RectF();
        this.f20596B = new RectF();
        this.f20598C = new RectF();
        this.f20600D = new Path();
        this.f20602E = new Path();
        this.f20603F = new Path();
        this.f20604G = new Path();
        this.f20607J = 1;
        this.f20608K = 0;
        this.f20609L = -10508056;
        this.f20610M = 0;
        this.f20611N = 0;
        this.f20612O = 45;
        this.f20613P = 100;
        this.f20614Q = true;
        this.f20615R = 100;
        this.f20616S = true;
        this.f20617T = -1;
        this.f20618U = -1;
        this.f20619V = 20;
        this.f20620W = 50;
        this.f20621a0 = 62;
        this.f20622b0 = 45;
        this.f20623c0 = 5;
        this.f20624d0 = 0;
        this.f20625e0 = true;
        this.f0 = true;
        this.f20626g0 = false;
        this.f20633l0 = 1.0f;
        this.f20637n0 = -1.0f;
        this.f20639o0 = -1;
        this.f20641p0 = -1.0f;
        this.f20643q0 = -1;
        this.f20645r0 = -1.0f;
        this.f20647s0 = -1.0f;
        this.f20649t0 = -1.0f;
        this.f20651u0 = -1.0f;
        this.f20653v0 = Float.NaN;
        this.f20655w0 = -1;
        this.f20597B0 = -1.0f;
        this.f20599C0 = -1.0f;
        this.f20601D0 = new IdentityHashMap(24);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f20606I = f6;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint3.setStyle(style);
        paint3.setStrokeWidth(Math.max(0.85f, 0.75f * f6));
        paint4.setStyle(style);
        paint4.setStrokeWidth(Math.max(1.0f, 0.9f * f6));
        paint5.setStyle(Paint.Style.FILL);
        textPaint.setColor(-1);
        textPaint.setTextAlign(Paint.Align.CENTER);
        Typeface typeface = Typeface.DEFAULT;
        textPaint.setTypeface(Typeface.create(typeface, 0));
        textPaint.setShadowLayer(2.0f * f6, 0.0f, f6 * 0.8f, -1879048192);
        paint2.setColor(-1);
        paint2.setTypeface(Typeface.create(typeface, 1));
        this.f20605H = new SimpleDateFormat("H:mm", Locale.getDefault()).format(new Date());
    }

    public static void b(Bitmap bitmap, int i6, int i7, Matrix matrix) {
        matrix.reset();
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                float f6 = i6;
                float f7 = width;
                float f8 = i7;
                float f9 = height;
                float max = Math.max(f6 / f7, f8 / f9);
                float j6 = AbstractC1854a.j(f7, max, f6, 0.5f);
                float j7 = AbstractC1854a.j(f9, max, f8, 0.5f);
                matrix.setScale(max, max);
                matrix.postTranslate(j6, j7);
            }
        }
    }

    public final void a(n nVar, int i6) {
        if ((i6 & 2) != 0) {
            this.f20607J = nVar.f2568f;
            this.f20609L = nVar.f2569h;
            this.f20610M = nVar.e();
            this.f20611N = nVar.f2576o;
            this.f20612O = nVar.f2573l;
            this.f20613P = nVar.f2577p;
            this.f20614Q = nVar.f2578q;
            this.f20615R = nVar.f2579r;
            this.f20616S = nVar.f2580s;
            this.f20617T = nVar.f2581t;
            m();
            this.f20639o0 = -1;
            this.f20643q0 = -1;
            this.f20645r0 = -1.0f;
        }
        if ((i6 & 4) != 0) {
            this.f20608K = nVar.f2582u;
            this.f20610M = nVar.e();
            this.f20619V = nVar.f2583v;
            this.f20620W = nVar.f2584w;
            this.f20621a0 = nVar.f2585x;
            this.f20622b0 = nVar.f2586y;
            this.f20653v0 = Float.NaN;
        }
        if ((i6 & 8) != 0) {
            this.f20623c0 = nVar.f2560A;
            this.f20624d0 = nVar.f2561B;
            this.f20625e0 = nVar.f2562C;
            this.f0 = nVar.f2563D;
            this.f20613P = nVar.f2577p;
            this.f20614Q = nVar.f2578q;
            this.f20637n0 = -1.0f;
            this.f20641p0 = -1.0f;
            this.f20647s0 = -1.0f;
        }
        invalidate();
    }

    public final void c(Canvas canvas, float f6, float f7, float f8, float f9) {
        Canvas canvas2;
        float f10;
        float f11;
        boolean z5;
        int round;
        int argb;
        Bitmap bitmap;
        float f12;
        int i6 = this.f20608K;
        Paint paint = this.f20634m;
        if (i6 != 2 && this.f20661z0 != null && (bitmap = this.f20595A0) != null && !bitmap.isRecycled()) {
            float max = Math.max(1.0f, this.f20595A0.getWidth());
            float max2 = Math.max(1.0f, this.f20595A0.getHeight());
            float max3 = Math.max(this.f20597B0 / max, this.f20599C0 / max2);
            float j6 = AbstractC1854a.j(max, max3, this.f20597B0, 0.5f);
            float j7 = AbstractC1854a.j(max2, max3, this.f20599C0, 0.5f);
            if (this.f20608K == 0) {
                f12 = ((((this.f20620W * 0.4f) + (this.f20621a0 * 0.6f)) / 100.0f) * 0.06f) + 1.0f;
            } else {
                f12 = 1.0f;
            }
            Matrix matrix = this.f20654w;
            float f13 = max3 * f12;
            matrix.setScale(f13, f13);
            float f14 = f12 - 1.0f;
            matrix.postTranslate(j6 - (f14 * f6), j7 - (f14 * f7));
            this.f20661z0.setLocalMatrix(matrix);
            paint.setShader(this.f20661z0);
            canvas2 = canvas;
            f10 = f6;
            f11 = f7;
            canvas2.drawRect(f10, f11, f6 + f8, f7 + f9, paint);
            paint.setShader(null);
        } else {
            canvas2 = canvas;
            f10 = f6;
            f11 = f7;
        }
        if (this.f20607J == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int i7 = this.f20608K;
        if (i7 == 2) {
            round = 48;
        } else if (i7 == 1) {
            round = Math.round(((this.f20619V / 100.0f) * 52.0f) + 44.0f);
        } else {
            round = Math.round((this.f20619V / 100.0f) * 36.0f);
        }
        if (round > 0) {
            if (z5) {
                argb = Color.argb(Math.min(185, round + 24), 24, 24, 30);
            } else {
                argb = Color.argb(round, 255, 255, 255);
            }
            paint.setColor(argb);
            canvas2.drawRect(f10, f11, f10 + f8, f11 + f9, paint);
        }
        int i8 = this.f20610M;
        if (i8 != 0) {
            paint.setColor(i8);
            canvas2.drawRect(f10, f11, f10 + f8, f11 + f9, paint);
        }
    }

    public final void d(Canvas canvas, float f6, float f7, float f8) {
        Bitmap bitmap;
        float f9;
        int i6 = this.f20608K;
        Paint paint = this.f20634m;
        if (i6 == 2) {
            paint.setShader(null);
            paint.setColor(922746879);
            canvas.drawRect(0.0f, 0.0f, f8, f8, paint);
            return;
        }
        if (this.f20661z0 != null && (bitmap = this.f20595A0) != null && !bitmap.isRecycled()) {
            float max = Math.max(1.0f, this.f20595A0.getWidth());
            float max2 = Math.max(1.0f, this.f20595A0.getHeight());
            float max3 = Math.max(this.f20597B0 / max, this.f20599C0 / max2);
            float j6 = AbstractC1854a.j(max, max3, this.f20597B0, 0.5f);
            float j7 = AbstractC1854a.j(max2, max3, this.f20599C0, 0.5f);
            if (this.f20608K == 0) {
                f9 = ((((this.f20620W * 0.4f) + (this.f20621a0 * 0.6f)) / 100.0f) * 0.09f) + 1.0f;
            } else {
                f9 = 1.0f;
            }
            Matrix matrix = this.f20654w;
            float f10 = max3 * f9;
            matrix.setScale(f10, f10);
            float f11 = j6 - (f6 * f9);
            float f12 = (f9 - 1.0f) * f8 * 0.5f;
            matrix.postTranslate(f11 - f12, (j7 - (f7 * f9)) - f12);
            this.f20661z0.setLocalMatrix(matrix);
            paint.setShader(this.f20661z0);
            canvas.drawRect(0.0f, 0.0f, f8, f8, paint);
            paint.setShader(null);
        }
    }

    public final void e(Canvas canvas, float f6, float f7, float f8, Path path, Bitmap bitmap, float f9, float f10, int i6) {
        boolean z5;
        boolean z6;
        Bitmap bitmap2;
        Canvas canvas2 = canvas;
        float f11 = f8;
        if (this.f20607J == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        int save = canvas2.save();
        canvas.translate(f6, f7);
        canvas2.clipPath(path);
        int i7 = this.f20607J;
        Paint paint = this.f20634m;
        Paint paint2 = this.f20632l;
        RectF rectF = this.f20594A;
        Bitmap bitmap3 = null;
        Rect rect = this.f20660z;
        if (i7 == 3) {
            d(canvas2, f9, f10, f11);
            paint.setShader(null);
            int i8 = this.f20610M;
            if (i8 != 0) {
                paint.setColor(i8);
                canvas2.drawRect(0.0f, 0.0f, f11, f8, paint);
            }
            if (AbstractC2180b.p(bitmap)) {
                bitmap2 = M.v(bitmap, z5);
            } else {
                bitmap2 = null;
            }
            if (bitmap2 == null || bitmap2.isRecycled()) {
                bitmap2 = bitmap;
            }
            paint2.setColorFilter(null);
            rect.set(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            rectF.set(0.0f, 0.0f, f11, f11);
            canvas2.drawBitmap(bitmap2, rect, rectF, paint2);
        } else if (i7 == 2) {
            d(canvas2, f9, f10, f11);
            paint.setShader(null);
            paint.setColor(M.G(this.f20609L));
            canvas2.drawRect(0.0f, 0.0f, f11, f8, paint);
            int i9 = this.f20610M;
            if (i9 != 0) {
                paint.setColor(i9);
                canvas2 = canvas;
                f11 = f8;
                canvas2.drawRect(0.0f, 0.0f, f11, f8, paint);
            } else {
                canvas2 = canvas;
                f11 = f8;
            }
            if (AbstractC2180b.p(bitmap)) {
                bitmap3 = M.A(bitmap);
            }
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                C2179a l2 = AbstractC2180b.l(bitmap);
                if (l2 != null && l2.b()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                paint2.setColorFilter(M.C(this.f20609L, z6));
                rect.set(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
                rectF.set(0.0f, 0.0f, f11, f11);
                canvas2.drawBitmap(bitmap3, rect, rectF, paint2);
            } else {
                paint2.setColorFilter(M.q(bitmap, this.f20609L));
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                rectF.set(0.0f, 0.0f, f11, f11);
                canvas2.drawBitmap(bitmap, rect, rectF, paint2);
            }
        } else if (i7 == 0) {
            Bitmap r5 = M.r(bitmap);
            if (r5 == null || r5.isRecycled()) {
                r5 = bitmap;
            }
            Bitmap k5 = k(r5);
            paint2.setColorFilter(null);
            rect.set(0, 0, k5.getWidth(), k5.getHeight());
            rectF.set(0.0f, 0.0f, f11, f11);
            canvas2.drawBitmap(k5, rect, rectF, paint2);
        } else {
            Bitmap k6 = k(bitmap);
            paint2.setColorFilter(null);
            rect.set(0, 0, k6.getWidth(), k6.getHeight());
            rectF.set(0.0f, 0.0f, f11, f11);
            canvas2.drawBitmap(k6, rect, rectF, paint2);
        }
        if (this.f20611N > 0) {
            rectF.set(0.0f, 0.0f, f11, f11);
            G.d(canvas2, rectF, this.f20611N, j.f(this.f20612O), G.r(this.f20611N, this.f20607J), System.identityHashCode(bitmap) ^ (i6 * 31));
        }
        canvas2.restoreToCount(save);
    }

    public final void f(Canvas canvas, float f6, float f7, float f8, Bitmap[] bitmapArr, boolean z5, int i6) {
        Path path;
        Path path2;
        int i7;
        RealTimePreviewCanvasView realTimePreviewCanvasView;
        if (z5) {
            path = this.f20602E;
        } else {
            path = this.f20600D;
        }
        Path path3 = path;
        int save = canvas.save();
        canvas.translate(f6, f7);
        canvas.clipPath(path3);
        c(canvas, 0.0f, 0.0f, f8, f8);
        RealTimePreviewCanvasView realTimePreviewCanvasView2 = this;
        int i8 = realTimePreviewCanvasView2.f20611N;
        int i9 = G.f24578a;
        if (i8 != 1 && i8 != 3) {
            path2 = path3;
        } else {
            G.f(canvas, path3, Math.round(f8), Math.round(f8), realTimePreviewCanvasView2.f20606I * 0.45f, i6 + 701, realTimePreviewCanvasView2.f20611N, 0.9f);
            path2 = path3;
        }
        if (bitmapArr != null && bitmapArr.length > 0) {
            float f9 = f8 * 0.14f;
            float f10 = f8 * 0.08f;
            float f11 = ((f8 - (2.0f * f9)) - f10) * 0.5f;
            float abs = Math.abs(realTimePreviewCanvasView2.f20645r0 - f11);
            Path path4 = realTimePreviewCanvasView2.f20604G;
            if (abs > 0.25f) {
                realTimePreviewCanvasView2.f20645r0 = f11;
                j.a(path4, f11, f11, j.f(realTimePreviewCanvasView2.f20612O));
            }
            int i10 = 0;
            while (i10 < Math.min(4, bitmapArr.length)) {
                Bitmap bitmap = bitmapArr[i10];
                if (bitmap == null || bitmap.isRecycled()) {
                    i7 = i10;
                    realTimePreviewCanvasView = realTimePreviewCanvasView2;
                } else {
                    float f12 = f11 + f10;
                    float f13 = ((i10 % 2) * f12) + f9;
                    float f14 = ((i10 / 2) * f12) + f9;
                    int i11 = (i6 * 7) + i10;
                    i7 = i10;
                    realTimePreviewCanvasView = this;
                    realTimePreviewCanvasView.e(canvas, f13, f14, f11, path4, bitmap, f6 + f13, f7 + f14, i11);
                }
                realTimePreviewCanvasView2 = realTimePreviewCanvasView;
                i10 = i7 + 1;
            }
        }
        RealTimePreviewCanvasView realTimePreviewCanvasView3 = realTimePreviewCanvasView2;
        canvas.restoreToCount(save);
        if (realTimePreviewCanvasView3.f20608K == 0) {
            int save2 = canvas.save();
            canvas.translate(f6, f7);
            Paint paint = realTimePreviewCanvasView3.f20644r;
            paint.setAlpha(195);
            canvas.drawPath(path2, paint);
            canvas.restoreToCount(save2);
        }
    }

    public final void g(Canvas canvas, float f6, float f7, float f8, Bitmap bitmap, boolean z5, int i6) {
        Path path;
        boolean z6;
        int i7;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (z5) {
                path = this.f20602E;
            } else {
                path = this.f20600D;
            }
            Path path2 = path;
            e(canvas, f6, f7, f8, path2, bitmap, f6, f7, i6);
            int i8 = this.f20607J;
            if (i8 != 3 && i8 != 2) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (this.f20608K == 0) {
                int save = canvas.save();
                canvas.translate(f6, f7);
                Paint paint = this.f20644r;
                if (z6) {
                    i7 = 235;
                } else {
                    i7 = 95;
                }
                paint.setAlpha(i7);
                canvas.drawPath(path2, paint);
                canvas.restoreToCount(save);
            }
        }
    }

    public final void h() {
        Bitmap bitmap;
        if (this.f20608K == 2) {
            bitmap = this.f20628i0;
        } else {
            bitmap = this.f20631k0;
        }
        if (bitmap != null && !bitmap.isRecycled() && this.f20595A0 != bitmap) {
            this.f20595A0 = bitmap;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f20661z0 = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    public final void i(Path path, float f6, boolean z5) {
        float f7;
        int i6;
        if (z5) {
            f7 = this.f20641p0;
        } else {
            f7 = this.f20637n0;
        }
        if (z5) {
            i6 = this.f20643q0;
        } else {
            i6 = this.f20639o0;
        }
        if (Math.abs(f7 - f6) < 0.25f && i6 == this.f20612O) {
            return;
        }
        if (z5) {
            this.f20641p0 = f6;
            this.f20643q0 = this.f20612O;
        } else {
            this.f20637n0 = f6;
            this.f20639o0 = this.f20612O;
        }
        j.a(path, f6, f6, j.f(this.f20612O));
    }

    public final void j(float f6) {
        if (this.f20657x0 == null || this.f20653v0 != this.f20622b0 || this.f20655w0 != this.f20621a0) {
            int i6 = this.f20622b0;
            this.f20653v0 = i6;
            this.f20655w0 = this.f20621a0;
            double radians = Math.toRadians(i6);
            float cos = ((float) Math.cos(radians)) * 0.5f;
            float sin = ((float) Math.sin(radians)) * 0.5f;
            float f7 = ((this.f20621a0 / 100.0f) * 0.35f) + 0.65f;
            LinearGradient linearGradient = new LinearGradient(0.5f - cos, 0.5f - sin, cos + 0.5f, sin + 0.5f, new int[]{Color.argb(Math.min(255, Math.round(235.0f * f7)), 255, 255, 255), Color.argb(Math.min(255, Math.round(52.0f * f7)), 255, 255, 255), Color.argb(Math.min(255, Math.round(f7 * 165.0f)), 255, 255, 255)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            this.f20657x0 = linearGradient;
            this.f20644r.setShader(linearGradient);
            this.f20646s.setShader(this.f20657x0);
        }
        Matrix matrix = this.f20656x;
        matrix.setScale(f6, f6);
        this.f20657x0.setLocalMatrix(matrix);
    }

    public final Bitmap k(Bitmap bitmap) {
        if (this.f20612O < 45 && !bitmap.isRecycled()) {
            IdentityHashMap identityHashMap = this.f20601D0;
            Bitmap bitmap2 = (Bitmap) identityHashMap.get(bitmap);
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                return bitmap2;
            }
            Bitmap p5 = f3.p(bitmap);
            if (p5 != null && !p5.isRecycled()) {
                identityHashMap.put(bitmap, p5);
                return p5;
            }
        }
        return bitmap;
    }

    public final void l(Bitmap bitmap, Bitmap bitmap2, boolean z5) {
        Bitmap bitmap3;
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap4 = this.f20628i0;
            if (bitmap4 != null && !bitmap4.isRecycled() && (bitmap3 = this.f20628i0) != bitmap && z5) {
                this.f20629j0 = bitmap3;
                this.f20633l0 = 0.0f;
                ValueAnimator valueAnimator = this.f20635m0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(260L);
                ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                ofFloat.addUpdateListener(new k(3, this));
                this.f20635m0 = ofFloat;
                ofFloat.start();
            } else {
                this.f20629j0 = null;
                this.f20633l0 = 1.0f;
            }
            this.f20628i0 = bitmap;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                bitmap2 = bitmap;
            }
            this.f20631k0 = bitmap2;
            this.f20595A0 = null;
            this.f20618U = C1893f.e(bitmap);
            m();
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                b(this.f20628i0, width, height, this.f20650u);
                b(this.f20629j0, width, height, this.f20652v);
            }
            invalidate();
        }
    }

    public final void m() {
        int i6;
        boolean z5;
        float f6;
        float f7;
        int i7;
        if (this.f20616S) {
            i6 = this.f20618U;
        } else {
            i6 = this.f20617T | (-16777216);
        }
        TextPaint textPaint = this.f20638o;
        textPaint.setColor(i6);
        if (a.e(i6) < 0.35d) {
            z5 = true;
        } else {
            z5 = false;
        }
        float f8 = this.f20606I;
        if (z5) {
            f6 = 1.2f;
        } else {
            f6 = 2.0f;
        }
        float f9 = f6 * f8;
        if (z5) {
            f7 = 0.4f;
        } else {
            f7 = 0.8f;
        }
        float f10 = f8 * f7;
        if (z5) {
            i7 = 1174405119;
        } else {
            i7 = -1879048192;
        }
        textPaint.setShadowLayer(f9, 0.0f, f10, i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x034a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f6;
        RealTimePreviewCanvasView realTimePreviewCanvasView;
        float f7;
        d dVar;
        float f8;
        int i6;
        float f9;
        int i7;
        int i8;
        float f10;
        int i9;
        int i10;
        boolean z5;
        float f11;
        float min;
        float f12;
        float f13;
        float f14;
        float f15;
        Canvas canvas2;
        float f16;
        float f17;
        float f18;
        float f19;
        RectF rectF;
        float f20;
        float f21;
        float f22;
        float f23;
        int i11;
        LinearGradient linearGradient;
        int i12;
        float f24;
        float f25;
        ArrayList arrayList;
        int i13;
        float f26;
        int i14;
        d dVar2;
        RealTimePreviewCanvasView realTimePreviewCanvasView2;
        float f27;
        TextPaint textPaint;
        float f28;
        int i15;
        float f29;
        c cVar;
        TextPaint textPaint2;
        RealTimePreviewCanvasView realTimePreviewCanvasView3 = this;
        Canvas canvas3 = canvas;
        int width = realTimePreviewCanvasView3.getWidth();
        int height = realTimePreviewCanvasView3.getHeight();
        if (width > 0 && height > 0) {
            Bitmap bitmap = realTimePreviewCanvasView3.f20629j0;
            Paint paint = realTimePreviewCanvasView3.f20630k;
            if (bitmap != null && !bitmap.isRecycled() && realTimePreviewCanvasView3.f20633l0 < 0.99f) {
                paint.setAlpha(255);
                canvas3.drawBitmap(realTimePreviewCanvasView3.f20629j0, realTimePreviewCanvasView3.f20652v, paint);
            }
            Bitmap bitmap2 = realTimePreviewCanvasView3.f20628i0;
            Paint paint2 = realTimePreviewCanvasView3.f20634m;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                paint.setAlpha(Math.round(realTimePreviewCanvasView3.f20633l0 * 255.0f));
                canvas3.drawBitmap(realTimePreviewCanvasView3.f20628i0, realTimePreviewCanvasView3.f20650u, paint);
                paint.setAlpha(255);
            } else {
                paint2.setShader(null);
                paint2.setColor(-15066068);
                canvas3.drawRect(0.0f, 0.0f, width, height, paint2);
            }
            float f30 = height;
            float f31 = 0.044f * f30;
            float f32 = width;
            float max = Math.max(7.0f, 0.05f * f32);
            Paint paint3 = realTimePreviewCanvasView3.f20640p;
            paint3.setTextSize(max);
            paint3.setColor(-1);
            paint3.setTextAlign(Paint.Align.LEFT);
            canvas3.drawText(realTimePreviewCanvasView3.f20605H, 0.09f * f32, (0.35f * max) + f31, paint3);
            float f33 = 0.91f * f32;
            float f34 = max * 0.62f;
            float f35 = f31 - (f34 * 0.5f);
            Paint paint4 = realTimePreviewCanvasView3.f20636n;
            paint4.setColor(-1);
            paint4.setStrokeWidth(Math.max(0.8f, f32 * 0.0045f));
            RectF rectF2 = realTimePreviewCanvasView3.f20596B;
            float f36 = f33 - (1.9f * f34);
            float f37 = f35 + f34;
            rectF2.set(f36, f35, f33, f37);
            float f38 = f34 * 0.25f;
            canvas3.drawRoundRect(rectF2, f38, f38, paint4);
            paint2.setShader(null);
            paint2.setColor(-1);
            float max2 = Math.max(1.0f, 0.16f * f34);
            rectF2.set(f36 + max2, f35 + max2, f33 - max2, f37 - max2);
            float f39 = 0.15f * f34;
            canvas3.drawRoundRect(rectF2, f39, f39, paint2);
            float f40 = f36 - (0.032f * f32);
            float max3 = Math.max(1.2f, 0.01f * f32);
            float f41 = 0.65f * max3;
            for (int i16 = 0; i16 < 4; i16++) {
                float f42 = (f40 - ((max3 + f41) * (3 - i16))) - max3;
                rectF2.set(f42, f37 - (((i16 * 0.2f) + 0.38f) * f34), f42 + max3, f37);
                float f43 = 0.4f * max3;
                canvas3.drawRoundRect(rectF2, f43, f43, paint2);
            }
            float f44 = f32 * 0.062f;
            float f45 = f30 * 0.108f;
            float f46 = f30 * 0.104f;
            if (realTimePreviewCanvasView3.f20624d0 == 1) {
                f6 = 0.0f;
            } else {
                f6 = 0.022f * f30;
            }
            float f47 = (f30 - f46) - f6;
            float f48 = (f32 - (2.0f * f44)) / 4.0f;
            float max4 = Math.max(1.0f, ((f47 - (0.052f * f30)) - f45) / realTimePreviewCanvasView3.f20623c0);
            float f49 = realTimePreviewCanvasView3.f20613P / 100.0f;
            float max5 = Math.max(12.0f, Math.min(0.88f * f48, Math.min(f48 * 0.72f, 0.6f * max4) * f49));
            realTimePreviewCanvasView3.i(realTimePreviewCanvasView3.f20600D, max5, false);
            realTimePreviewCanvasView3.j(max5);
            realTimePreviewCanvasView3.h();
            float max6 = Math.max(5.5f, (realTimePreviewCanvasView3.f20615R / 100.0f) * 0.041f * f32);
            TextPaint textPaint3 = realTimePreviewCanvasView3.f20638o;
            textPaint3.setTextSize(max6);
            d dVar3 = realTimePreviewCanvasView3.f20627h0;
            if (dVar3 != null) {
                ArrayList arrayList2 = dVar3.f2511a;
                if (!arrayList2.isEmpty()) {
                    f9 = 0.0f;
                    int min2 = Math.min(12, arrayList2.size());
                    float f50 = 0.94f * f48;
                    int i17 = 0;
                    while (i17 < min2) {
                        d dVar4 = dVar3;
                        c cVar2 = (c) arrayList2.get(i17);
                        int i18 = cVar2.f2507b;
                        if (i18 >= 0) {
                            float f51 = max5;
                            if (i18 < 4 && (i15 = cVar2.f2508c) >= 0) {
                                float f52 = f49;
                                if (i15 >= realTimePreviewCanvasView3.f20623c0) {
                                    canvas3 = canvas;
                                    arrayList = arrayList2;
                                    f26 = f30;
                                    i14 = i17;
                                    f24 = f51;
                                    f27 = f52;
                                    realTimePreviewCanvasView2 = realTimePreviewCanvasView3;
                                    f25 = max6;
                                    textPaint = textPaint3;
                                    i13 = min2;
                                    dVar2 = dVar4;
                                    f28 = f44;
                                    float f53 = f27;
                                    i17 = i14 + 1;
                                    f49 = f53;
                                    textPaint3 = textPaint;
                                    realTimePreviewCanvasView3 = realTimePreviewCanvasView2;
                                    dVar3 = dVar2;
                                    max6 = f25;
                                    f44 = f28;
                                    min2 = i13;
                                    arrayList2 = arrayList;
                                    f30 = f26;
                                    max5 = f24;
                                } else {
                                    float f54 = ((i18 + 0.5f) * f48) + f44;
                                    float f55 = ((i15 + 0.36f) * max4) + f45;
                                    float f56 = f51 * 0.5f;
                                    float f57 = f54 - f56;
                                    float f58 = f55 - f56;
                                    if (cVar2.f2506a == 1) {
                                        f25 = max6;
                                        f29 = f51;
                                        arrayList = arrayList2;
                                        f26 = f30;
                                        int i19 = i17;
                                        f27 = f52;
                                        cVar = cVar2;
                                        i13 = min2;
                                        dVar2 = dVar4;
                                        f28 = f44;
                                        textPaint2 = textPaint3;
                                        f(canvas, f57, f58, f29, cVar2.f2510f, false, i19);
                                        i14 = i19;
                                        realTimePreviewCanvasView2 = this;
                                    } else {
                                        f25 = max6;
                                        f29 = f51;
                                        arrayList = arrayList2;
                                        f26 = f30;
                                        int i20 = i17;
                                        f27 = f52;
                                        cVar = cVar2;
                                        i13 = min2;
                                        dVar2 = dVar4;
                                        f28 = f44;
                                        textPaint2 = textPaint3;
                                        g(canvas, f57, f58, f29, cVar.e, false, i20);
                                        i14 = i20;
                                        realTimePreviewCanvasView2 = this;
                                    }
                                    f24 = f29;
                                    if (realTimePreviewCanvasView2.f20614Q) {
                                        String str = cVar.f2509d;
                                        if (!TextUtils.isEmpty(str)) {
                                            CharSequence ellipsize = TextUtils.ellipsize(str, textPaint2, f50, TextUtils.TruncateAt.END);
                                            TextPaint textPaint4 = textPaint2;
                                            canvas.drawText(ellipsize, 0, ellipsize.length(), f54, (f25 * 1.28f) + f58 + f24, textPaint4);
                                            canvas3 = canvas;
                                            textPaint = textPaint4;
                                            float f532 = f27;
                                            i17 = i14 + 1;
                                            f49 = f532;
                                            textPaint3 = textPaint;
                                            realTimePreviewCanvasView3 = realTimePreviewCanvasView2;
                                            dVar3 = dVar2;
                                            max6 = f25;
                                            f44 = f28;
                                            min2 = i13;
                                            arrayList2 = arrayList;
                                            f30 = f26;
                                            max5 = f24;
                                        }
                                    }
                                    canvas3 = canvas;
                                    textPaint = textPaint2;
                                    float f5322 = f27;
                                    i17 = i14 + 1;
                                    f49 = f5322;
                                    textPaint3 = textPaint;
                                    realTimePreviewCanvasView3 = realTimePreviewCanvasView2;
                                    dVar3 = dVar2;
                                    max6 = f25;
                                    f44 = f28;
                                    min2 = i13;
                                    arrayList2 = arrayList;
                                    f30 = f26;
                                    max5 = f24;
                                }
                            } else {
                                canvas3 = canvas;
                                arrayList = arrayList2;
                                i13 = min2;
                                f26 = f30;
                                i14 = i17;
                                f24 = f51;
                                dVar2 = dVar4;
                                realTimePreviewCanvasView2 = realTimePreviewCanvasView3;
                                f27 = f49;
                                f25 = max6;
                            }
                        } else {
                            canvas3 = canvas;
                            f24 = max5;
                            f25 = max6;
                            arrayList = arrayList2;
                            i13 = min2;
                            f26 = f30;
                            i14 = i17;
                            dVar2 = dVar4;
                            realTimePreviewCanvasView2 = realTimePreviewCanvasView3;
                            f27 = f49;
                        }
                        textPaint = textPaint3;
                        f28 = f44;
                        float f53222 = f27;
                        i17 = i14 + 1;
                        f49 = f53222;
                        textPaint3 = textPaint;
                        realTimePreviewCanvasView3 = realTimePreviewCanvasView2;
                        dVar3 = dVar2;
                        max6 = f25;
                        f44 = f28;
                        min2 = i13;
                        arrayList2 = arrayList;
                        f30 = f26;
                        max5 = f24;
                    }
                    realTimePreviewCanvasView = realTimePreviewCanvasView3;
                    f7 = f49;
                    dVar = dVar3;
                    f8 = f30;
                    i6 = 1;
                    if (dVar == null) {
                        i7 = Math.max(i6, Math.min(4, dVar.f2513c));
                    } else {
                        i7 = 2;
                    }
                    boolean z6 = realTimePreviewCanvasView.f0;
                    i8 = i7 + (z6 ? 1 : 0) + (realTimePreviewCanvasView.f20625e0 ? 1 : 0);
                    int i21 = i8 - 1;
                    int max7 = Math.max(0, Math.min(i21, z6 ? 1 : 0));
                    float max8 = Math.max(1.8f, 0.011f * f32);
                    float f59 = 3.4f * max8;
                    float j6 = AbstractC1854a.j(i21, f59, f32, 0.5f);
                    if (realTimePreviewCanvasView.f20624d0 != 2) {
                        f10 = f8 - (0.045f * f8);
                    } else {
                        f10 = f47 - (0.024f * f8);
                    }
                    for (i9 = 0; i9 < i8; i9++) {
                        Paint paint5 = realTimePreviewCanvasView.f20642q;
                        if (i9 == max7) {
                            i12 = -1;
                        } else {
                            i12 = 2063597567;
                        }
                        paint5.setColor(i12);
                        canvas3.drawCircle((i9 * f59) + j6, f10, max8, paint5);
                    }
                    i10 = realTimePreviewCanvasView.f20624d0;
                    if (i10 == 2 && !realTimePreviewCanvasView.f20626g0) {
                        if (i10 == 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            f11 = 0.0f;
                        } else {
                            f11 = 0.042f * f32;
                        }
                        float f60 = f32 - f11;
                        float f61 = f8 - f6;
                        float f62 = f61 - f46;
                        RectF rectF3 = realTimePreviewCanvasView.f20598C;
                        rectF3.set(f11, f62, f60, f61);
                        float width2 = rectF3.width();
                        float f63 = realTimePreviewCanvasView.f20606I;
                        if (z5) {
                            min = 0.0f;
                        } else {
                            min = Math.min(f46 * 0.36f, 22.0f * f63);
                        }
                        float abs = Math.abs(realTimePreviewCanvasView.f20647s0 - width2);
                        Path path = realTimePreviewCanvasView.f20603F;
                        if (abs <= 0.25f && Math.abs(realTimePreviewCanvasView.f20649t0 - f46) <= 0.25f && Math.abs(realTimePreviewCanvasView.f20651u0 - min) <= 0.25f) {
                            f12 = f62;
                            f13 = f11;
                            f15 = f60;
                        } else {
                            realTimePreviewCanvasView.f20647s0 = width2;
                            realTimePreviewCanvasView.f20649t0 = f46;
                            realTimePreviewCanvasView.f20651u0 = min;
                            if (min > f9) {
                                f12 = f62;
                                f13 = f11;
                                f14 = f60;
                                w.b(path, f13, f12, f14, f61, min, min);
                            } else {
                                f12 = f62;
                                f13 = f11;
                                f14 = f60;
                                path.reset();
                                path.addRect(f13, f12, f14, f61, Path.Direction.CW);
                            }
                            f15 = f14;
                            realTimePreviewCanvasView.f20659y0 = new LinearGradient(f13, f12, f13, f61, new int[]{1191182335, 184549375, 520093695}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
                        }
                        int save = canvas3.save();
                        canvas3.clipPath(path);
                        RealTimePreviewCanvasView realTimePreviewCanvasView4 = realTimePreviewCanvasView;
                        realTimePreviewCanvasView4.c(canvas3, f13, f12, width2, f46);
                        RealTimePreviewCanvasView realTimePreviewCanvasView5 = realTimePreviewCanvasView4;
                        if (realTimePreviewCanvasView5.f20608K == 0 && (linearGradient = realTimePreviewCanvasView5.f20659y0) != null) {
                            Paint paint6 = realTimePreviewCanvasView5.f20648t;
                            paint6.setShader(linearGradient);
                            paint6.setAlpha(Math.min(255, Math.round((realTimePreviewCanvasView5.f20621a0 * 1.35f) + 120.0f)));
                            float f64 = f15;
                            float f65 = f13;
                            f18 = f12;
                            f16 = width2;
                            canvas.drawRect(f65, f18, f64, f61, paint6);
                            canvas2 = canvas;
                            f17 = f65;
                        } else {
                            canvas2 = canvas;
                            f16 = width2;
                            f17 = f13;
                            f18 = f12;
                        }
                        int i22 = realTimePreviewCanvasView5.f20611N;
                        int i23 = G.f24578a;
                        if (i22 != 1 && i22 != 3) {
                            f23 = f17;
                            f19 = f46;
                            rectF = rectF3;
                            f20 = f7;
                            f21 = f18;
                            f22 = f16;
                        } else {
                            canvas2.save();
                            canvas2.translate(f17, f18);
                            f19 = f46;
                            rectF = rectF3;
                            f20 = f7;
                            f21 = f18;
                            f22 = f16;
                            f23 = f17;
                            G.f(canvas, null, Math.round(f16), Math.round(f46), f63 * 0.55f, 991, realTimePreviewCanvasView5.f20611N, 1.0f);
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                        canvas2.restoreToCount(save);
                        if (realTimePreviewCanvasView5.f20657x0 != null) {
                            Matrix matrix = realTimePreviewCanvasView5.f20658y;
                            matrix.setScale(Math.max(1.0f, f22), Math.max(1.0f, f19));
                            matrix.postTranslate(f23, f21);
                            realTimePreviewCanvasView5.f20657x0.setLocalMatrix(matrix);
                            int i24 = realTimePreviewCanvasView5.f20608K;
                            if (i24 == 0) {
                                i11 = 230;
                            } else if (i24 == 1) {
                                i11 = 130;
                            } else {
                                i11 = 85;
                            }
                            Paint paint7 = realTimePreviewCanvasView5.f20646s;
                            paint7.setAlpha(i11);
                            canvas2.drawPath(path, paint7);
                        }
                        if (dVar != null) {
                            ArrayList arrayList3 = dVar.f2512b;
                            if (!arrayList3.isEmpty()) {
                                int min3 = Math.min(4, arrayList3.size());
                                float min4 = Math.min(1.06f, f20) * Math.min(f19 * 0.72f, (f22 / 4.0f) * 0.7f);
                                realTimePreviewCanvasView5.i(realTimePreviewCanvasView5.f20602E, min4, true);
                                realTimePreviewCanvasView5.j(min4);
                                float f66 = (f22 - (0.24f * f19)) / min3;
                                float f67 = f23 + (0.12f * f19);
                                float centerY = rectF.centerY();
                                int i25 = 0;
                                while (i25 < min3) {
                                    float f68 = min4 * 0.5f;
                                    float f69 = (((i25 + 0.5f) * f66) + f67) - f68;
                                    float f70 = centerY - f68;
                                    c cVar3 = (c) arrayList3.get(i25);
                                    if (cVar3.f2506a == 1) {
                                        realTimePreviewCanvasView5.f(canvas2, f69, f70, min4, cVar3.f2510f, true, i25 + 100);
                                    } else {
                                        g(canvas, f69, f70, min4, cVar3.e, true, i25 + 100);
                                    }
                                    i25++;
                                    realTimePreviewCanvasView5 = this;
                                    canvas2 = canvas;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            realTimePreviewCanvasView = realTimePreviewCanvasView3;
            f7 = f49;
            dVar = dVar3;
            f8 = f30;
            i6 = 1;
            f9 = 0.0f;
            if (dVar == null) {
            }
            boolean z62 = realTimePreviewCanvasView.f0;
            i8 = i7 + (z62 ? 1 : 0) + (realTimePreviewCanvasView.f20625e0 ? 1 : 0);
            int i212 = i8 - 1;
            int max72 = Math.max(0, Math.min(i212, z62 ? 1 : 0));
            float max82 = Math.max(1.8f, 0.011f * f32);
            float f592 = 3.4f * max82;
            float j62 = AbstractC1854a.j(i212, f592, f32, 0.5f);
            if (realTimePreviewCanvasView.f20624d0 != 2) {
            }
            while (i9 < i8) {
            }
            i10 = realTimePreviewCanvasView.f20624d0;
            if (i10 == 2) {
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f20597B0 = i6;
        this.f20599C0 = i7;
        if (i6 > 0 && i7 > 0) {
            b(this.f20628i0, i6, i7, this.f20650u);
            b(this.f20629j0, i6, i7, this.f20652v);
        }
        this.f20637n0 = -1.0f;
        this.f20641p0 = -1.0f;
        this.f20647s0 = -1.0f;
        this.f20653v0 = Float.NaN;
    }

    public void setExternalDockGlassEnabled(boolean z5) {
        this.f20626g0 = z5;
        invalidate();
    }

    public void setHomeScreenSnapshot(d dVar) {
        this.f20627h0 = dVar;
        invalidate();
    }
}
