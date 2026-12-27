package w3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.LruCache;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import java.util.Calendar;

/* renamed from: w3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2194p extends Drawable implements X {

    /* renamed from: X, reason: collision with root package name */
    public static final String[] f24855X = {"3", "6", "9", "12"};

    /* renamed from: Y, reason: collision with root package name */
    public static final int[] f24856Y = {1291845632, 0, -1, 0, 1291845632, 0, -1, 0, 1291845632};

    /* renamed from: Z, reason: collision with root package name */
    public static final int[] f24857Z = {419430399, 654311423, 1560281087, 654311423, 419430399, 654311423, 1560281087, 654311423, 419430399};

    /* renamed from: a0, reason: collision with root package name */
    public static final float[] f24858a0 = {0.0f, 0.08f, 0.25f, 0.42f, 0.5f, 0.58f, 0.75f, 0.92f, 1.0f};

    /* renamed from: b0, reason: collision with root package name */
    public static final LruCache f24859b0 = new LruCache(4);

    /* renamed from: A, reason: collision with root package name */
    public boolean f24860A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f24861B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f24862C;

    /* renamed from: D, reason: collision with root package name */
    public final Typeface f24863D;

    /* renamed from: E, reason: collision with root package name */
    public int f24864E;

    /* renamed from: F, reason: collision with root package name */
    public int f24865F;

    /* renamed from: G, reason: collision with root package name */
    public int f24866G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f24867H;

    /* renamed from: I, reason: collision with root package name */
    public int f24868I;

    /* renamed from: J, reason: collision with root package name */
    public int f24869J;

    /* renamed from: K, reason: collision with root package name */
    public int f24870K;

    /* renamed from: L, reason: collision with root package name */
    public int f24871L;

    /* renamed from: M, reason: collision with root package name */
    public int f24872M;

    /* renamed from: N, reason: collision with root package name */
    public int f24873N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f24874O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f24875P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f24876Q;

    /* renamed from: R, reason: collision with root package name */
    public final Calendar f24877R;

    /* renamed from: S, reason: collision with root package name */
    public float f24878S;

    /* renamed from: T, reason: collision with root package name */
    public float f24879T;

    /* renamed from: U, reason: collision with root package name */
    public float f24880U;

    /* renamed from: V, reason: collision with root package name */
    public int f24881V;

    /* renamed from: W, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f24882W;

    /* renamed from: k, reason: collision with root package name */
    public final float f24883k;

    /* renamed from: l, reason: collision with root package name */
    public final float f24884l;

    /* renamed from: m, reason: collision with root package name */
    public final float f24885m;

    /* renamed from: n, reason: collision with root package name */
    public final float f24886n;

    /* renamed from: o, reason: collision with root package name */
    public final int f24887o;

    /* renamed from: p, reason: collision with root package name */
    public final float f24888p;

    /* renamed from: q, reason: collision with root package name */
    public final float f24889q;

    /* renamed from: r, reason: collision with root package name */
    public final float f24890r;

    /* renamed from: s, reason: collision with root package name */
    public Bitmap f24891s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f24892t = true;

    /* renamed from: u, reason: collision with root package name */
    public final Paint f24893u = new Paint(2);

    /* renamed from: v, reason: collision with root package name */
    public final Paint f24894v;

    /* renamed from: w, reason: collision with root package name */
    public final Paint f24895w;

    /* renamed from: x, reason: collision with root package name */
    public final Paint f24896x;

    /* renamed from: y, reason: collision with root package name */
    public final Paint f24897y;

    /* renamed from: z, reason: collision with root package name */
    public final Paint f24898z;

    public C2194p(Context context, float f6, float f7) {
        Paint paint = new Paint(1);
        this.f24894v = paint;
        Paint paint2 = new Paint(1);
        this.f24895w = paint2;
        Paint paint3 = new Paint(1);
        this.f24896x = paint3;
        Paint paint4 = new Paint(1);
        this.f24897y = paint4;
        Paint paint5 = new Paint(1);
        this.f24898z = paint5;
        this.f24861B = false;
        this.f24862C = false;
        this.f24864E = -16777216;
        this.f24865F = -7829368;
        this.f24866G = -16777216;
        this.f24867H = false;
        this.f24876Q = false;
        this.f24877R = Calendar.getInstance();
        this.f24878S = 0.0f;
        this.f24879T = 0.0f;
        this.f24880U = 0.0f;
        this.f24881V = -1;
        this.f24882W = new com.google.android.gms.ads.internal.util.G(17, this);
        this.f24883k = f6;
        this.f24884l = f7;
        this.f24885m = f6 / 2.0f;
        this.f24886n = f7 / 2.0f;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.clock_hand_size);
        this.f24887o = dimensionPixelSize;
        float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.clock_padding);
        float min = Math.min(f7, f6);
        float f8 = (min / 2.0f) - dimensionPixelSize2;
        this.f24888p = f8;
        float f9 = f8 - (min / 15.0f);
        this.f24890r = f9;
        this.f24889q = f9 - (min / 9.0f);
        paint3.setStyle(Paint.Style.FILL);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        float f10 = dimensionPixelSize;
        paint.setStrokeWidth(0.9f * f10);
        paint2.setColor(-37632);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(f10 * 0.36f);
        Typeface a6 = m0.a(context, "fonts/TextMedium.otf");
        this.f24863D = a6;
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint5.setTextAlign(Paint.Align.CENTER);
        paint5.setTypeface(a6);
        M.l(context);
        if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            this.f24860A = launcher.isDarkMode;
            this.f24861B = Launcher.isUseLiquidGlass;
            launcher.setOnTinyDBChangeListener(this);
        }
        a();
    }

    public static void c() {
        LruCache lruCache = f24859b0;
        synchronized (lruCache) {
            lruCache.evictAll();
        }
    }

    public final boolean a() {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z6;
        int s4;
        Launcher activeInstance = Launcher.getActiveInstance();
        if (activeInstance != null) {
            this.f24860A = activeInstance.isDarkMode;
        }
        int u4 = M.u();
        if (!Launcher.isUseLiquidGlass && !M.K()) {
            z5 = false;
        } else {
            z5 = true;
        }
        this.f24861B = z5;
        if (u4 == 2) {
            i13 = M.f24667u;
            if (this.f24862C && AbstractC2180b.q()) {
                s4 = M.G(M.f24667u);
            } else {
                s4 = M.s(M.f24667u);
            }
            i8 = i13;
            i14 = s4;
            i15 = Color.argb(140, Color.red(i13), Color.green(i13), Color.blue(i13));
            i6 = i8;
            i7 = i6;
        } else {
            i6 = -1710614;
            i7 = -24822;
            i8 = -855305;
            if (u4 == 3 && AbstractC2180b.q()) {
                if (this.f24862C) {
                    i16 = 0;
                } else if (this.f24860A) {
                    i16 = M.f24631a0;
                } else {
                    i16 = M.f24633b0;
                }
                boolean z7 = this.f24860A;
                if (z7) {
                    i17 = -855305;
                } else {
                    i17 = -1;
                }
                if (!z7) {
                    i6 = -1;
                }
                if (!z7) {
                    i8 = -1;
                }
                i14 = i16;
                i13 = i17;
                i15 = -1275068417;
            } else if (u4 == 0) {
                i14 = M.f24622S;
                i13 = -855305;
                i15 = -9539981;
            } else {
                boolean z8 = this.f24860A;
                if (z8) {
                    i9 = -15198184;
                } else {
                    i9 = -2500135;
                }
                if (z8) {
                    i10 = -1;
                } else {
                    i10 = -16777216;
                }
                if (z8) {
                    i11 = -1;
                } else {
                    i11 = -16777216;
                }
                if (z8) {
                    i12 = -1;
                } else {
                    i12 = -16777216;
                }
                i7 = -37632;
                int i18 = i10;
                i8 = i12;
                i13 = i18;
                i14 = i9;
                i6 = i11;
                i15 = -7829368;
            }
        }
        if (u4 != 0 && u4 != 2 && (u4 != 1 || !this.f24860A)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (this.f24867H && this.f24868I == i14 && this.f24869J == i13 && this.f24870K == i7 && this.f24871L == i6 && this.f24872M == i15 && this.f24873N == i8 && this.f24874O == z5 && this.f24875P == z6) {
            return false;
        }
        this.f24867H = true;
        this.f24868I = i14;
        this.f24869J = i13;
        this.f24870K = i7;
        this.f24871L = i6;
        this.f24872M = i15;
        this.f24873N = i8;
        this.f24874O = z5;
        this.f24875P = z6;
        this.f24896x.setColor(i14);
        this.f24894v.setColor(i13);
        this.f24895w.setColor(i7);
        this.f24864E = i6;
        this.f24865F = i15;
        this.f24866G = i8;
        this.f24892t = true;
        return true;
    }

    @Override // w3.X
    public final void b(boolean z5) {
        this.f24860A = z5;
        if (a()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        C2193o c2193o;
        Paint paint;
        int i6;
        Path path;
        if (this.f24892t) {
            float f6 = this.f24883k;
            if (f6 > 0.0f) {
                float f7 = this.f24884l;
                if (f7 > 0.0f) {
                    if (this.f24891s == null) {
                        this.f24891s = Bitmap.createBitmap((int) f6, (int) f7, Bitmap.Config.ARGB_8888);
                    }
                    this.f24891s.eraseColor(0);
                    Canvas canvas2 = new Canvas(this.f24891s);
                    long round = ((Math.round(this.f24883k) & 1048575) << 40) | ((Math.round(this.f24884l) & 1048575) << 20) | (1048575 & this.f24887o);
                    LruCache lruCache = f24859b0;
                    synchronized (lruCache) {
                        try {
                            c2193o = (C2193o) lruCache.get(Long.valueOf(round));
                            if (c2193o == null) {
                                C2193o c2193o2 = new C2193o(this.f24883k, this.f24884l, this.f24885m, this.f24886n, this.f24887o, this.f24888p, this.f24863D);
                                lruCache.put(Long.valueOf(round), c2193o2);
                                c2193o = c2193o2;
                            }
                        } finally {
                        }
                    }
                    if (this.f24862C) {
                        if (Color.alpha(this.f24896x.getColor()) > 0) {
                            K z5 = M.z(Math.round(this.f24883k), Math.round(this.f24884l));
                            if (z5 != null) {
                                path = z5.f24597a;
                            } else {
                                path = null;
                            }
                            if (path == null) {
                                path = c2193o.f24847a;
                            }
                            canvas2.drawPath(path, this.f24896x);
                        }
                    } else {
                        canvas2.drawPath(c2193o.f24847a, this.f24896x);
                        if (this.f24861B) {
                            Path path2 = c2193o.f24848b;
                            if (this.f24875P) {
                                paint = c2193o.f24850d;
                            } else {
                                paint = c2193o.f24849c;
                            }
                            canvas2.drawPath(path2, paint);
                        }
                    }
                    float[] fArr = c2193o.e;
                    boolean[] zArr = c2193o.f24851f;
                    float[] fArr2 = c2193o.g;
                    for (int i7 = 0; i7 < 60; i7++) {
                        if (zArr[i7]) {
                            int i8 = i7 * 4;
                            this.f24897y.setStrokeWidth(fArr2[i7]);
                            Paint paint2 = this.f24897y;
                            if (i7 % 5 == 0) {
                                i6 = this.f24864E;
                            } else {
                                i6 = this.f24865F;
                            }
                            paint2.setColor(i6);
                            canvas2.drawLine(fArr[i8], fArr[i8 + 1], fArr[i8 + 2], fArr[i8 + 3], this.f24897y);
                        }
                    }
                    this.f24898z.setColor(this.f24866G);
                    this.f24898z.setTextSize(c2193o.f24854j);
                    for (int i9 = 0; i9 < 4; i9++) {
                        canvas2.drawText(f24855X[i9], c2193o.f24852h[i9], c2193o.f24853i[i9], this.f24898z);
                    }
                    this.f24892t = false;
                }
            }
        }
        Bitmap bitmap = this.f24891s;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f24893u);
        }
        if (!this.f24876Q && getCallback() != null) {
            this.f24876Q = true;
            this.f24882W.run();
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = this.f24877R;
        calendar.setTimeInMillis(currentTimeMillis);
        int i10 = calendar.get(13);
        if (i10 != this.f24881V) {
            float f8 = calendar.get(11);
            float f9 = calendar.get(12);
            this.f24878S = ((f9 / 60.0f) + f8) * 30.0f;
            this.f24879T = f9 * 6.0f;
            this.f24880U = i10 * 6.0f;
            this.f24881V = i10;
        }
        canvas.save();
        canvas.rotate(this.f24878S, this.f24885m, this.f24886n);
        float f10 = this.f24885m;
        float f11 = this.f24886n;
        canvas.drawLine(f10, f11, f10, f11 - this.f24889q, this.f24894v);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.f24879T, this.f24885m, this.f24886n);
        float f12 = this.f24885m;
        float f13 = this.f24886n;
        canvas.drawLine(f12, f13, f12, f13 - this.f24890r, this.f24894v);
        canvas.restore();
        canvas.save();
        canvas.rotate(this.f24880U, this.f24885m, this.f24886n);
        this.f24895w.setStyle(Paint.Style.FILL);
        canvas.drawCircle(this.f24885m, this.f24886n, this.f24887o, this.f24895w);
        this.f24895w.setStyle(Paint.Style.STROKE);
        float f14 = this.f24885m;
        float f15 = this.f24886n;
        float f16 = this.f24888p;
        canvas.drawLine(f14, (0.2f * f16) + f15, f14, f15 - (f16 * 0.9f), this.f24895w);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i6) {
        this.f24893u.setAlpha(i6);
        this.f24894v.setAlpha(i6);
        this.f24895w.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24893u.setColorFilter(colorFilter);
        this.f24894v.setColorFilter(colorFilter);
        this.f24895w.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        com.google.android.gms.ads.internal.util.G g = this.f24882W;
        if (z5) {
            if (!this.f24876Q) {
                this.f24876Q = true;
                g.run();
            }
            return visible;
        }
        this.f24876Q = false;
        unscheduleSelf(g);
        return visible;
    }
}
