package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.FE;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.Launcher;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import w3.AbstractC2180b;
import w3.M;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: F, reason: collision with root package name */
    public static final boolean f17674F;

    /* renamed from: G, reason: collision with root package name */
    public static final ExecutorService f17675G;

    /* renamed from: A, reason: collision with root package name */
    public int f17676A;

    /* renamed from: B, reason: collision with root package name */
    public int f17677B;

    /* renamed from: C, reason: collision with root package name */
    public float f17678C;

    /* renamed from: D, reason: collision with root package name */
    public float f17679D;

    /* renamed from: E, reason: collision with root package name */
    public final B3.l f17680E;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f17681a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final m3.x f17682b;

    /* renamed from: c, reason: collision with root package name */
    public final float f17683c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f17684d;
    public WeakReference e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f17685f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f17686h;

    /* renamed from: i, reason: collision with root package name */
    public int f17687i;

    /* renamed from: j, reason: collision with root package name */
    public float f17688j;

    /* renamed from: k, reason: collision with root package name */
    public int f17689k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17690l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17691m;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f17692n;

    /* renamed from: o, reason: collision with root package name */
    public int f17693o;

    /* renamed from: p, reason: collision with root package name */
    public int f17694p;

    /* renamed from: q, reason: collision with root package name */
    public int f17695q;

    /* renamed from: r, reason: collision with root package name */
    public int f17696r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f17697s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f17698t;

    /* renamed from: u, reason: collision with root package name */
    public volatile int f17699u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17700v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17701w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17702x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f17703y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f17704z;

    static {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 33) {
            z5 = true;
        } else {
            z5 = false;
        }
        f17674F = z5;
        f17675G = Executors.newSingleThreadExecutor(new b(0));
    }

    public e(Context context) {
        m3.x xVar;
        if (f17674F) {
            xVar = null;
        } else {
            xVar = new m3.x();
        }
        this.f17682b = xVar;
        this.f17684d = new WeakReference(null);
        this.e = new WeakReference(null);
        this.f17692n = new float[14];
        this.f17693o = 0;
        this.f17694p = 0;
        this.f17695q = 0;
        this.f17696r = 0;
        this.f17699u = 0;
        this.f17700v = true;
        this.f17701w = false;
        this.f17702x = false;
        this.f17703y = false;
        this.f17704z = false;
        this.f17676A = -1;
        this.f17677B = 0;
        this.f17678C = 0.0f;
        this.f17679D = -1.0f;
        this.f17680E = new B3.l(7, this);
        this.f17683c = context.getApplicationContext().getResources().getDisplayMetrics().density;
    }

    public static void a(Canvas canvas, FE fe, float f6, float f7, float f8, float f9, Paint paint, Paint paint2, RectF rectF, Path path, Matrix matrix) {
        Bitmap bitmap;
        if (fe != null && (bitmap = (Bitmap) fe.f8162m) != null && !bitmap.isRecycled()) {
            rectF.set(f6, f7, f6 + f8, f7 + f8);
            int i6 = fe.f8160k;
            if (i6 != 0) {
                paint2.setColor(i6);
                canvas.drawRoundRect(rectF, f9, f9, paint2);
            }
            if (fe.f8161l) {
                paint2.setColor(1442840575);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(Math.max(1.25f, 0.03f * f8));
                canvas.drawRoundRect(rectF, f9, f9, paint2);
                paint2.setStyle(Paint.Style.FILL);
            }
            ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) fe.f8164o;
            if (colorMatrixColorFilter == null) {
                colorMatrixColorFilter = (ColorMatrixColorFilter) fe.f8163n;
            }
            paint.setColorFilter(colorMatrixColorFilter);
            matrix.reset();
            matrix.setScale(f8 / Math.max(1.0f, bitmap.getWidth()), f8 / Math.max(1.0f, bitmap.getHeight()));
            matrix.postTranslate(f6, f7);
            if (f9 > 0.5f) {
                canvas.save();
                path.reset();
                path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
                canvas.clipPath(path);
                canvas.drawBitmap(bitmap, matrix, paint);
                canvas.restore();
            } else {
                canvas.drawBitmap(bitmap, matrix, paint);
            }
            paint.setColorFilter(null);
        }
    }

    public static FE e(C1558c c1558c, int i6, boolean z5, int i7) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap e;
        Bitmap bitmap3;
        Bitmap e4;
        int i8;
        if (c1558c != null && (bitmap = c1558c.f17840C) != null && !bitmap.isRecycled()) {
            Bitmap bitmap4 = c1558c.f17840C;
            if (((i6 == 3 && M.K()) || (i6 == 2 && M.L())) && AbstractC2180b.q() && AbstractC2180b.p(bitmap4)) {
                if (i6 == 2) {
                    Bitmap A5 = M.A(bitmap4);
                    if (A5 != null && !A5.isRecycled()) {
                        return new FE(A5, null, i7, M.D(bitmap4), true);
                    }
                } else {
                    Bitmap v5 = M.v(bitmap4, z5);
                    if (v5 != null && !v5.isRecycled()) {
                        if (z5) {
                            i8 = 939524096;
                        } else {
                            i8 = 1224736767;
                        }
                        return new FE(v5, null, i8, null, true);
                    }
                }
            }
            if (i6 == 0) {
                Bitmap r5 = M.r(bitmap4);
                if (r5 != null && !r5.isRecycled()) {
                    bitmap4 = r5;
                }
                if (Launcher.isUseLiquidGlass && (e4 = FastBitmapDrawable.e(bitmap4)) != null && !e4.isRecycled()) {
                    bitmap3 = e4;
                } else {
                    bitmap3 = bitmap4;
                }
                return new FE(bitmap3, null, 0, null, false);
            }
            if (i6 == 2) {
                return new FE(bitmap4, M.p(bitmap4), 0, null, false);
            }
            if (i6 == 1 && Launcher.isUseLiquidGlass && (e = FastBitmapDrawable.e(bitmap4)) != null && !e.isRecycled()) {
                bitmap2 = e;
            } else {
                bitmap2 = bitmap4;
            }
            return new FE(bitmap2, null, 0, null, false);
        }
        return null;
    }

    public final void b(boolean z5, boolean z6) {
        int i6;
        if (!this.f17702x) {
            int i7 = M.f24670x;
            RecyclerView recyclerView = (RecyclerView) this.f17684d.get();
            if (recyclerView != null) {
                i6 = recyclerView.getWidth();
            } else {
                i6 = 0;
            }
            if (!this.f17700v && c() && this.f17703y == z5 && this.f17704z == z6 && this.f17676A == i7 && Float.compare(this.f17679D, this.f17678C) == 0 && (i6 <= 0 || this.f17677B == i6)) {
                return;
            }
            this.f17690l = z5;
            this.f17691m = z6;
            this.f17700v = true;
            f(0L);
        }
    }

    public final boolean c() {
        Bitmap bitmap;
        if (!this.f17702x && this.f17694p > 0 && this.f17695q > 0 && (bitmap = this.f17698t) != null && !bitmap.isRecycled()) {
            if (f17674F) {
                Bitmap bitmap2 = this.f17697s;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    return true;
                }
                return false;
            }
            m3.x xVar = this.f17682b;
            if (xVar != null && xVar.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d() {
        this.f17702x = true;
        h();
        this.f17681a.removeCallbacksAndMessages(null);
        this.f17685f = null;
        this.f17684d = new WeakReference(null);
        this.e = new WeakReference(null);
    }

    public final void f(long j6) {
        if (!this.f17702x) {
            Handler handler = this.f17681a;
            B3.l lVar = this.f17680E;
            if (j6 <= 0 && this.f17701w) {
                handler.removeCallbacks(lVar);
                this.f17701w = false;
            }
            if (this.f17701w) {
                return;
            }
            this.f17701w = true;
            if (j6 <= 0) {
                handler.post(lVar);
            } else {
                handler.postDelayed(lVar, j6);
            }
        }
    }

    public final void g(float f6) {
        float max = Math.max(0.0f, f6);
        if (Math.abs(max - this.f17678C) > 0.25f || this.f17679D < 0.0f) {
            this.f17678C = max;
            if (Math.abs(max - this.f17679D) > 0.25f) {
                this.f17700v = true;
            }
        }
    }

    public final void h() {
        Bitmap bitmap;
        this.f17699u++;
        this.f17681a.removeCallbacks(this.f17680E);
        this.f17701w = false;
        this.f17700v = true;
        m3.x xVar = this.f17682b;
        if (xVar != null) {
            xVar.d();
        }
        if (Build.VERSION.SDK_INT < 31 && (bitmap = this.f17698t) != null && !bitmap.isRecycled()) {
            this.f17698t.recycle();
        }
        this.f17697s = null;
        this.f17698t = null;
    }

    public final void i(ArrayList arrayList, boolean z5, boolean z6) {
        ArrayList arrayList2;
        if (arrayList != null) {
            arrayList2 = new ArrayList(arrayList);
        } else {
            arrayList2 = null;
        }
        this.f17685f = arrayList2;
        this.f17690l = z5;
        this.f17691m = z6;
        if (this.f17702x) {
            return;
        }
        this.f17700v = true;
        f(100L);
    }
}
