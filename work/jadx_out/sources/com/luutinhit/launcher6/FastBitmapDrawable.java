package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.google.android.renderscript.R;
import java.util.Objects;
import java.util.WeakHashMap;
import w3.AbstractC2180b;

/* loaded from: classes.dex */
public class FastBitmapDrawable extends Drawable {

    /* renamed from: G, reason: collision with root package name */
    public static final C1647s0 f16775G = new Object();

    /* renamed from: H, reason: collision with root package name */
    public static final SparseArray f16776H = new SparseArray();

    /* renamed from: I, reason: collision with root package name */
    public static final PorterDuffXfermode f16777I = new PorterDuffXfermode(PorterDuff.Mode.OVERLAY);

    /* renamed from: J, reason: collision with root package name */
    public static final ColorMatrixColorFilter f16778J;

    /* renamed from: K, reason: collision with root package name */
    public static final int[] f16779K;

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f16780L;

    /* renamed from: M, reason: collision with root package name */
    public static final int[] f16781M;

    /* renamed from: N, reason: collision with root package name */
    public static final float[] f16782N;

    /* renamed from: O, reason: collision with root package name */
    public static final Object f16783O;

    /* renamed from: P, reason: collision with root package name */
    public static final Paint f16784P;

    /* renamed from: Q, reason: collision with root package name */
    public static final Paint f16785Q;

    /* renamed from: R, reason: collision with root package name */
    public static final LruCache f16786R;

    /* renamed from: S, reason: collision with root package name */
    public static final WeakHashMap f16787S;

    /* renamed from: T, reason: collision with root package name */
    public static final WeakHashMap f16788T;

    /* renamed from: U, reason: collision with root package name */
    public static final WeakHashMap f16789U;

    /* renamed from: A, reason: collision with root package name */
    public boolean f16790A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f16791B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f16792C;

    /* renamed from: D, reason: collision with root package name */
    public int f16793D;

    /* renamed from: E, reason: collision with root package name */
    public int f16794E;

    /* renamed from: F, reason: collision with root package name */
    public Bitmap f16795F;

    /* renamed from: a, reason: collision with root package name */
    public final Paint f16796a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f16797b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16798c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC1655u0 f16799d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f16800f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f16801h;

    /* renamed from: i, reason: collision with root package name */
    public AnimatorSet f16802i;

    /* renamed from: j, reason: collision with root package name */
    public final float f16803j;

    /* renamed from: k, reason: collision with root package name */
    public final RectF f16804k;

    /* renamed from: l, reason: collision with root package name */
    public final RectF f16805l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f16806m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f16807n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f16808o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f16809p;

    /* renamed from: q, reason: collision with root package name */
    public int f16810q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16811r;

    /* renamed from: s, reason: collision with root package name */
    public int f16812s;

    /* renamed from: t, reason: collision with root package name */
    public Paint f16813t;

    /* renamed from: u, reason: collision with root package name */
    public Bitmap f16814u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f16815v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f16816w;

    /* renamed from: x, reason: collision with root package name */
    public ColorMatrixColorFilter f16817x;

    /* renamed from: y, reason: collision with root package name */
    public ColorFilter f16818y;

    /* renamed from: z, reason: collision with root package name */
    public ColorFilter f16819z;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, com.luutinhit.launcher6.s0] */
    static {
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(new float[]{1.0567062f, -0.13055901f, -0.013147202f, 0.0f, -12.800003f, -0.038893808f, 0.96504104f, -0.013147202f, 0.0f, -12.800003f, -0.038893808f, -0.13055901f, 1.0824528f, 0.0f, -12.800003f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        f16778J = colorMatrixColorFilter;
        f16779K = new int[]{452984831, 1308622847, -1, 1308622847, 452984831, 1308622847, -1, 1308622847, 452984831};
        f16780L = new int[]{419430399, 654311423, 1560281087, 654311423, 419430399, 654311423, 1560281087, 654311423, 419430399};
        f16781M = new int[]{452984831, 788529151, -2130706433, 1006632959, 452984831, 1006632959, -2130706433, 1006632959, 452984831};
        f16782N = new float[]{0.0f, 0.1f, 0.23f, 0.4f, 0.5f, 0.6f, 0.77f, 0.9f, 1.0f};
        f16783O = new Object();
        Paint paint = new Paint(2);
        paint.setColorFilter(colorMatrixColorFilter);
        f16784P = paint;
        f16785Q = new Paint(2);
        f16786R = new LruCache(24);
        f16787S = new WeakHashMap();
        f16788T = new WeakHashMap();
        f16789U = new WeakHashMap();
    }

    public FastBitmapDrawable(Launcher launcher, Bitmap bitmap) {
        this.f16796a = new Paint(3);
        this.f16799d = EnumC1655u0.NORMAL;
        this.e = 0;
        this.f16800f = 0;
        this.g = 255;
        this.f16801h = Integer.MAX_VALUE;
        this.f16804k = new RectF();
        this.f16805l = new RectF();
        this.f16806m = false;
        this.f16810q = -1;
        this.f16811r = false;
        this.f16812s = 2;
        this.f16815v = false;
        this.f16816w = false;
        this.f16790A = false;
        this.f16791B = false;
        this.f16792C = false;
        this.f16793D = 0;
        this.f16794E = -1;
        Objects.requireNonNull(bitmap, "bitmap");
        this.f16797b = bitmap;
        this.f16798c = System.identityHashCode(bitmap);
        if (!bitmap.isRecycled()) {
            setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            this.f16816w = launcher != null && launcher.isDarkMode;
            this.f16815v = Launcher.isUseLiquidGlass || w3.M.K();
            if (launcher != null) {
                w3.M.l(launcher);
            }
            h();
            return;
        }
        throw new IllegalArgumentException("bitmap is recycled");
    }

    public static void c(int i6, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if ((i6 == 1 && z5) || i6 == 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i6 == 0 && z5) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (i6 == 3) {
            z8 = true;
        }
        synchronized (f16783O) {
            if (!z6) {
                try {
                    f16787S.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z7) {
                f16788T.clear();
            }
            if (!z8) {
                f16789U.clear();
            }
        }
    }

    public static int d(EnumC1655u0 enumC1655u0, EnumC1655u0 enumC1655u02) {
        int ordinal = enumC1655u02.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return 225;
                }
                if (ordinal != 3) {
                    return 0;
                }
                Objects.requireNonNull(enumC1655u0);
                if (enumC1655u0 == EnumC1655u0.NORMAL) {
                    return 225;
                }
                return 150;
            }
            return 368;
        }
        int ordinal2 = enumC1655u0.ordinal();
        if (ordinal2 == 1) {
            return 0;
        }
        if (ordinal2 != 2 && ordinal2 != 3) {
            return 368;
        }
        return 275;
    }

    public static Bitmap e(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            int i6 = 1;
            if (w3.M.u() == 1) {
                i6 = 0;
            }
            return g(bitmap, i6);
        }
        return null;
    }

    public static C1651t0 f(int i6, int i7, int i8) {
        int[] iArr;
        long j6 = (i6 << 34) | ((i7 & 4294967295L) << 2) | (i8 & 3);
        synchronized (f16783O) {
            try {
                LruCache lruCache = f16786R;
                C1651t0 c1651t0 = (C1651t0) lruCache.get(Long.valueOf(j6));
                if (c1651t0 != null) {
                    return c1651t0;
                }
                float f6 = i6;
                float f7 = i7;
                Path e = com.luutinhit.launcher6.ioslauncher.j.e(f6, f7);
                if (e == null) {
                    return null;
                }
                float f8 = w3.M.f24624U;
                if (f8 <= 0.5f) {
                    f8 = Resources.getSystem().getDisplayMetrics().density * 0.8f;
                }
                float max = Math.max(1.5f, f8);
                if (i8 == 2) {
                    iArr = f16781M;
                } else if (i8 == 1) {
                    iArr = f16780L;
                } else {
                    iArr = f16779K;
                }
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStrokeJoin(Paint.Join.ROUND);
                paint.setStrokeWidth(max);
                float f9 = f6 * 0.5f;
                float f10 = 0.5f * f7;
                paint.setShader(new SweepGradient(f9, f10, iArr, f16782N));
                if (i8 == 0) {
                    paint.setXfermode(f16777I);
                }
                Matrix matrix = new Matrix();
                matrix.setScale(Math.max(0.01f, (f6 - max) / f6), Math.max(0.01f, (f7 - max) / f7), f9, f10);
                Path path = new Path();
                e.transform(matrix, path);
                C1651t0 c1651t02 = new C1651t0(paint, path);
                lruCache.put(Long.valueOf(j6), c1651t02);
                return c1651t02;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bitmap g(Bitmap bitmap, int i6) {
        WeakHashMap weakHashMap;
        Paint paint;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                if (i6 == 0) {
                    weakHashMap = f16787S;
                    paint = f16784P;
                } else if (i6 == 2) {
                    weakHashMap = f16789U;
                    paint = f16785Q;
                } else {
                    weakHashMap = f16788T;
                    paint = f16785Q;
                }
                synchronized (f16783O) {
                    try {
                        Bitmap bitmap2 = (Bitmap) weakHashMap.get(bitmap);
                        if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2.getWidth() == width && bitmap2.getHeight() == height) {
                            return bitmap2;
                        }
                        C1651t0 f6 = f(width, height, i6);
                        if (f6 == null) {
                            return null;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.drawPath(f6.f19129b, f6.f19128a);
                        canvas.setBitmap(null);
                        weakHashMap.put(bitmap, createBitmap);
                        return createBitmap;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return null;
    }

    public static void j() {
        synchronized (f16783O) {
            f16787S.clear();
            f16788T.clear();
            f16789U.clear();
            f16786R.evictAll();
        }
        SparseArray sparseArray = f16776H;
        synchronized (sparseArray) {
            sparseArray.clear();
        }
        w3.G.u();
        w3.M.U();
    }

    public final boolean a(EnumC1655u0 enumC1655u0) {
        EnumC1655u0 enumC1655u02 = this.f16799d;
        int i6 = 0;
        if (enumC1655u02 == enumC1655u0) {
            return false;
        }
        this.f16799d = enumC1655u0;
        AnimatorSet animatorSet = this.f16802i;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
        this.f16802i = null;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f16802i = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, "desaturation", enumC1655u0.f19164k), ObjectAnimator.ofFloat(this, "brightness", enumC1655u0.f19165l));
        this.f16802i.setInterpolator(enumC1655u0.f19166m);
        this.f16802i.setDuration(d(enumC1655u02, enumC1655u0));
        AnimatorSet animatorSet3 = this.f16802i;
        if (enumC1655u0 == EnumC1655u0.FAST_SCROLL_UNHIGHLIGHTED) {
            Objects.requireNonNull(enumC1655u02);
            if (enumC1655u02 == EnumC1655u0.NORMAL) {
                i6 = 37;
            }
        }
        animatorSet3.setStartDelay(i6);
        this.f16802i.start();
        return true;
    }

    public final void b() {
        ColorFilter colorFilter = this.f16818y;
        if (colorFilter == null && (colorFilter = this.f16819z) == null) {
            colorFilter = this.f16817x;
        }
        this.f16796a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        C1651t0 f6;
        Bitmap bitmap3;
        Rect bounds = getBounds();
        boolean z5 = this.f16791B;
        Paint paint = this.f16796a;
        int i6 = this.f16798c;
        if (z5 && (bitmap3 = this.f16795F) != null && !bitmap3.isRecycled()) {
            if (this.f16792C) {
                w3.M.k(canvas, bounds, this.f16793D);
            }
            canvas.drawBitmap(this.f16795F, (Rect) null, bounds, paint);
            w3.G.k(canvas, bounds, this.g, i6);
            return;
        }
        Bitmap bitmap4 = this.f16814u;
        if (bitmap4 != null && !bitmap4.isRecycled()) {
            bitmap = this.f16814u;
        } else {
            bitmap = this.f16797b;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.f16806m) {
                RectF rectF = this.f16804k;
                rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                Paint paint2 = this.f16807n;
                if (paint2 != null) {
                    float f7 = this.f16803j;
                    canvas.drawRoundRect(rectF, f7, f7, paint2);
                }
                float width = bounds.width() * 0.1f;
                float height = bounds.height() * 0.1f;
                RectF rectF2 = this.f16805l;
                rectF2.set(bounds.left + width, bounds.top + height, bounds.right - width, bounds.bottom - height);
                canvas.drawBitmap(bitmap, (Rect) null, rectF2, paint);
                w3.G.k(canvas, bounds, this.g, i6);
                return;
            }
            if (this.f16811r) {
                canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
                w3.G.k(canvas, bounds, this.g, i6);
                int width2 = bounds.width();
                int height2 = bounds.height();
                if (width2 > 0 && height2 > 0 && this.g > 0 && (f6 = f(width2, height2, this.f16812s)) != null) {
                    int i7 = this.g;
                    Paint paint3 = f6.f19128a;
                    if (i7 < 255) {
                        if (this.f16813t == null) {
                            this.f16813t = new Paint(1);
                        }
                        this.f16813t.set(paint3);
                        this.f16813t.setAlpha(this.g);
                        paint3 = this.f16813t;
                    }
                    int i8 = bounds.left;
                    Path path = f6.f19129b;
                    if (i8 == 0 && bounds.top == 0) {
                        canvas.drawPath(path, paint3);
                        return;
                    }
                    canvas.save();
                    canvas.translate(bounds.left, bounds.top);
                    canvas.drawPath(path, paint3);
                    canvas.restore();
                    return;
                }
                return;
            }
            if (this.f16815v && (bitmap2 = this.f16808o) != null && !bitmap2.isRecycled()) {
                canvas.drawBitmap(this.f16808o, (Rect) null, bounds, paint);
                w3.G.k(canvas, bounds, this.g, i6);
            } else {
                canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
                w3.G.k(canvas, bounds, this.g, i6);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g;
    }

    @Keep
    public float getBrightness() {
        return this.f16800f / 48.0f;
    }

    @Keep
    public float getDesaturation() {
        return this.e / 48.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f16797b.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f16797b.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0172, code lost:
    
        if (w3.M.f(r15.f16797b) == 0) goto L140;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        ColorMatrixColorFilter colorMatrixColorFilter;
        Bitmap bitmap;
        boolean z13;
        boolean z14;
        Bitmap bitmap2;
        boolean z15;
        boolean z16;
        Bitmap bitmap3;
        boolean z17;
        int u4 = w3.M.u();
        int i6 = w3.P.f24692b.f24690q;
        boolean z18 = false;
        boolean z19 = true;
        if (this.f16794E != i6) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (u4 == 3 && AbstractC2180b.q() && !this.f16790A) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i7 = 2;
        if (u4 == 2 && !this.f16790A) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 && AbstractC2180b.q()) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!z6 && !z8) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (w3.P.f24692b.f24683j == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f16806m && !this.f16790A && z10 && (Launcher.isUseLiquidGlass || z6 || z7)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f16795F == null && !this.f16792C && this.f16793D == 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        this.f16815v = z11;
        Launcher activeInstance = Launcher.getActiveInstance();
        if (activeInstance != null) {
            this.f16816w = activeInstance.isDarkMode;
        }
        if (z9 && this.f16791B && !this.f16806m) {
            if (z8) {
                Bitmap A5 = w3.M.A(this.f16797b);
                if (A5 != null && !A5.isRecycled()) {
                    int G4 = w3.M.G(w3.M.f24667u);
                    ColorMatrixColorFilter D5 = w3.M.D(this.f16797b);
                    if (z12 && !z5 && A5 == this.f16795F && this.f16792C && this.f16793D == G4 && Objects.equals(this.f16817x, D5) && this.f16814u == null && this.f16808o == null && !this.f16811r) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    this.f16794E = i6;
                    this.f16795F = A5;
                    this.f16792C = true;
                    this.f16793D = G4;
                    this.f16814u = null;
                    this.f16808o = null;
                    this.f16809p = null;
                    this.f16810q = -1;
                    this.f16811r = false;
                    this.f16817x = D5;
                    if (z17) {
                        b();
                        invalidateSelf();
                        return;
                    }
                    return;
                }
            } else {
                Bitmap v5 = w3.M.v(this.f16797b, this.f16816w);
                if (v5 != null && !v5.isRecycled()) {
                    if (z12 && !z5 && v5 == this.f16795F && !this.f16792C && this.f16817x == null && this.f16814u == null && this.f16808o == null && !this.f16811r) {
                        z19 = false;
                    }
                    this.f16794E = i6;
                    this.f16795F = v5;
                    this.f16792C = false;
                    this.f16793D = 0;
                    this.f16814u = null;
                    this.f16808o = null;
                    this.f16809p = null;
                    this.f16810q = -1;
                    this.f16811r = false;
                    this.f16817x = null;
                    if (z19) {
                        b();
                        invalidateSelf();
                        return;
                    }
                    return;
                }
            }
            this.f16791B = false;
            this.f16792C = false;
            this.f16793D = 0;
            this.f16795F = null;
        } else {
            this.f16792C = false;
            this.f16793D = 0;
            this.f16795F = null;
        }
        if (u4 == 0 && !this.f16790A) {
            Bitmap r5 = w3.M.r(this.f16797b);
            if (r5 == this.f16797b) {
                r5 = null;
            }
            bitmap = r5;
            colorMatrixColorFilter = null;
        } else if (z7) {
            colorMatrixColorFilter = w3.M.p(this.f16797b);
            bitmap = null;
        } else {
            colorMatrixColorFilter = null;
            bitmap = null;
        }
        if (z11 && colorMatrixColorFilter != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z7) {
            if (!z6) {
                if (u4 != 1) {
                    i7 = 1;
                }
                i7 = 0;
            }
        }
        if (z11 && !z13) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (bitmap != null) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = this.f16797b;
        }
        if (z14 && (this.f16809p != bitmap2 || this.f16810q != i7 || (bitmap3 = this.f16808o) == null || bitmap3.isRecycled())) {
            z15 = true;
        } else {
            z15 = false;
        }
        if ((!z14 && this.f16808o != null) || z12) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (this.f16811r != z13 || (z13 && this.f16812s != i7)) {
            z18 = true;
        }
        if (!z5 && bitmap == this.f16814u && Objects.equals(colorMatrixColorFilter, this.f16817x) && !z15 && !z16 && !z18) {
            return;
        }
        this.f16794E = i6;
        this.f16814u = bitmap;
        this.f16817x = colorMatrixColorFilter;
        this.f16811r = z13;
        this.f16812s = i7;
        if (z15) {
            this.f16809p = bitmap2;
            this.f16810q = i7;
            this.f16808o = g(bitmap2, i7);
        } else if (!z14 && this.f16808o != null) {
            this.f16808o = null;
            this.f16809p = null;
            this.f16810q = -1;
        }
        b();
        invalidateSelf();
    }

    public final boolean i(EnumC1655u0 enumC1655u0) {
        if (this.f16799d != enumC1655u0) {
            this.f16799d = enumC1655u0;
            AnimatorSet animatorSet = this.f16802i;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                animatorSet.cancel();
            }
            this.f16802i = null;
            setDesaturation(enumC1655u0.f19164k);
            setBrightness(enumC1655u0.f19165l);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: RuntimeException -> 0x0011, TryCatch #0 {RuntimeException -> 0x0011, blocks: (B:3:0x0007, B:5:0x000b, B:10:0x0018, B:11:0x001b, B:12:0x0025, B:17:0x002b, B:19:0x002f, B:21:0x0039, B:22:0x003b, B:36:0x00cd, B:42:0x00d7, B:43:0x001d, B:24:0x003c, B:26:0x0044, B:28:0x004f, B:30:0x00c9, B:31:0x005e, B:33:0x0070, B:34:0x00c3, B:35:0x00cc), top: B:2:0x0007, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        ColorFilter colorFilter;
        ColorFilter colorMatrixColorFilter;
        try {
            int i9 = this.e;
            if (i9 == 0 && this.f16800f > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i9 > 0) {
                i6 = i9 << 8;
                i8 = this.f16800f;
            } else {
                i6 = this.f16800f;
                if (i6 > 0) {
                    i8 = 16777216;
                } else {
                    i7 = -1;
                    if (i7 == this.f16801h) {
                        this.f16801h = i7;
                        if (i7 == -1) {
                            this.f16819z = null;
                            b();
                            invalidateSelf();
                            return;
                        }
                        SparseArray sparseArray = f16776H;
                        synchronized (sparseArray) {
                            try {
                                colorFilter = (ColorFilter) sparseArray.get(i7);
                                if (colorFilter == null) {
                                    float brightness = getBrightness();
                                    int i10 = (int) (255.0f * brightness);
                                    if (z5) {
                                        colorMatrixColorFilter = new PorterDuffColorFilter(Color.argb(i10, 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
                                    } else {
                                        ColorMatrix colorMatrix = new ColorMatrix();
                                        colorMatrix.setSaturation(1.0f - getDesaturation());
                                        if (this.f16800f > 0) {
                                            float f6 = 1.0f - brightness;
                                            float f7 = i10;
                                            colorMatrix.preConcat(new ColorMatrix(new float[]{f6, 0.0f, 0.0f, 0.0f, f7, 0.0f, f6, 0.0f, 0.0f, f7, 0.0f, 0.0f, f6, 0.0f, f7, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
                                        }
                                        colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
                                    }
                                    colorFilter = colorMatrixColorFilter;
                                    sparseArray.append(i7, colorFilter);
                                }
                            } finally {
                            }
                        }
                        this.f16819z = colorFilter;
                        b();
                        invalidateSelf();
                        return;
                    }
                    return;
                }
            }
            i7 = i6 | i8;
            if (i7 == this.f16801h) {
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        int max = Math.max(0, Math.min(255, i6));
        this.g = max;
        this.f16796a.setAlpha(max);
        Paint paint = this.f16807n;
        if (paint != null) {
            paint.setAlpha(this.g);
        }
        invalidateSelf();
    }

    @Keep
    public void setBrightness(float f6) {
        int floor = (int) Math.floor(Math.max(0.0f, Math.min(1.0f, f6)) * 48.0f);
        if (this.f16800f != floor) {
            this.f16800f = floor;
            k();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f16818y == colorFilter) {
            return;
        }
        this.f16818y = colorFilter;
        Paint paint = this.f16807n;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
        b();
        invalidateSelf();
    }

    @Keep
    public void setDesaturation(float f6) {
        int floor = (int) Math.floor(Math.max(0.0f, Math.min(1.0f, f6)) * 48.0f);
        if (this.e != floor) {
            this.e = floor;
            k();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z5) {
        this.f16796a.setFilterBitmap(z5);
    }

    public FastBitmapDrawable(Launcher launcher, Bitmap bitmap, int i6, boolean z5) {
        this.f16796a = new Paint(3);
        this.f16799d = EnumC1655u0.NORMAL;
        this.e = 0;
        this.f16800f = 0;
        this.g = 255;
        this.f16801h = Integer.MAX_VALUE;
        RectF rectF = new RectF();
        this.f16804k = rectF;
        this.f16805l = new RectF();
        this.f16806m = false;
        this.f16810q = -1;
        this.f16811r = false;
        this.f16812s = 2;
        this.f16815v = false;
        this.f16816w = false;
        this.f16790A = false;
        this.f16791B = false;
        this.f16792C = false;
        this.f16793D = 0;
        this.f16794E = -1;
        Objects.requireNonNull(bitmap, "bitmap");
        this.f16797b = bitmap;
        this.f16798c = System.identityHashCode(bitmap);
        if (!bitmap.isRecycled()) {
            this.f16806m = z5;
            setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            if (z5) {
                int max = Math.max(1, i6);
                this.f16803j = launcher.getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
                float f6 = max;
                rectF.set(0.0f, 0.0f, f6, f6);
                Paint paint = new Paint(1);
                this.f16807n = paint;
                paint.setColor(-1);
                paint.setStyle(Paint.Style.FILL);
            }
            w3.M.l(launcher);
            h();
            return;
        }
        throw new IllegalArgumentException("bitmap is recycled");
    }
}
