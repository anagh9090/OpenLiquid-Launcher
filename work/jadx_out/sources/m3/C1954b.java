package m3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.view.View;
import com.google.android.gms.internal.ads.C0850k3;
import com.luutinhit.launcher6.AbstractC1588j1;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;

/* renamed from: m3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1954b implements m {

    /* renamed from: o1, reason: collision with root package name */
    public static C0850k3 f22713o1;

    /* renamed from: q1, reason: collision with root package name */
    public static int f22715q1;

    /* renamed from: A, reason: collision with root package name */
    public float f22717A;

    /* renamed from: A0, reason: collision with root package name */
    public int f22718A0;

    /* renamed from: B, reason: collision with root package name */
    public float f22719B;

    /* renamed from: B0, reason: collision with root package name */
    public float f22720B0;

    /* renamed from: C, reason: collision with root package name */
    public float f22721C;

    /* renamed from: C0, reason: collision with root package name */
    public float f22722C0;

    /* renamed from: D, reason: collision with root package name */
    public float f22723D;

    /* renamed from: D0, reason: collision with root package name */
    public boolean f22724D0;

    /* renamed from: E, reason: collision with root package name */
    public float f22725E;

    /* renamed from: E0, reason: collision with root package name */
    public float f22726E0;

    /* renamed from: F, reason: collision with root package name */
    public float f22727F;

    /* renamed from: F0, reason: collision with root package name */
    public float f22728F0;

    /* renamed from: G, reason: collision with root package name */
    public int f22729G;

    /* renamed from: G0, reason: collision with root package name */
    public float f22730G0;

    /* renamed from: H, reason: collision with root package name */
    public int f22731H;

    /* renamed from: H0, reason: collision with root package name */
    public float f22732H0;

    /* renamed from: I, reason: collision with root package name */
    public float f22733I;

    /* renamed from: I0, reason: collision with root package name */
    public float f22734I0;

    /* renamed from: J, reason: collision with root package name */
    public float f22735J;

    /* renamed from: J0, reason: collision with root package name */
    public float f22736J0;

    /* renamed from: K, reason: collision with root package name */
    public float f22737K;

    /* renamed from: K0, reason: collision with root package name */
    public int f22738K0;

    /* renamed from: L, reason: collision with root package name */
    public float f22739L;

    /* renamed from: L0, reason: collision with root package name */
    public int f22740L0;

    /* renamed from: M, reason: collision with root package name */
    public float f22741M;

    /* renamed from: M0, reason: collision with root package name */
    public int f22742M0;

    /* renamed from: N, reason: collision with root package name */
    public float f22743N;

    /* renamed from: N0, reason: collision with root package name */
    public int f22744N0;

    /* renamed from: O, reason: collision with root package name */
    public float f22745O;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f22746O0;

    /* renamed from: P, reason: collision with root package name */
    public p f22747P;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f22748P0;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f22749Q;

    /* renamed from: Q0, reason: collision with root package name */
    public RenderNode f22750Q0;

    /* renamed from: R, reason: collision with root package name */
    public boolean f22751R;

    /* renamed from: R0, reason: collision with root package name */
    public float f22752R0;

    /* renamed from: S, reason: collision with root package name */
    public boolean f22753S;

    /* renamed from: S0, reason: collision with root package name */
    public int f22754S0;

    /* renamed from: T, reason: collision with root package name */
    public boolean f22755T;

    /* renamed from: T0, reason: collision with root package name */
    public Bitmap f22756T0;

    /* renamed from: U, reason: collision with root package name */
    public int f22757U;
    public Bitmap U0;

    /* renamed from: V, reason: collision with root package name */
    public float f22758V;

    /* renamed from: V0, reason: collision with root package name */
    public BitmapShader f22759V0;

    /* renamed from: W, reason: collision with root package name */
    public float f22760W;

    /* renamed from: W0, reason: collision with root package name */
    public final Paint f22761W0;

    /* renamed from: X, reason: collision with root package name */
    public float f22762X;

    /* renamed from: X0, reason: collision with root package name */
    public final Matrix f22763X0;

    /* renamed from: Y, reason: collision with root package name */
    public float f22764Y;

    /* renamed from: Y0, reason: collision with root package name */
    public int f22765Y0;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f22766Z;

    /* renamed from: Z0, reason: collision with root package name */
    public int f22767Z0;

    /* renamed from: a, reason: collision with root package name */
    public RuntimeShader f22768a;

    /* renamed from: a0, reason: collision with root package name */
    public int f22769a0;

    /* renamed from: a1, reason: collision with root package name */
    public int f22770a1;

    /* renamed from: b, reason: collision with root package name */
    public RuntimeShader f22771b;

    /* renamed from: b0, reason: collision with root package name */
    public float f22772b0;

    /* renamed from: b1, reason: collision with root package name */
    public float f22773b1;

    /* renamed from: c, reason: collision with root package name */
    public RuntimeShader f22774c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f22775c0;

    /* renamed from: c1, reason: collision with root package name */
    public float f22776c1;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f22777d = new Paint(1);

    /* renamed from: d0, reason: collision with root package name */
    public int f22778d0;

    /* renamed from: d1, reason: collision with root package name */
    public float f22779d1;
    public final Paint e;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f22780e0;

    /* renamed from: e1, reason: collision with root package name */
    public float f22781e1;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f22782f;
    public q f0;

    /* renamed from: f1, reason: collision with root package name */
    public float f22783f1;
    public final Paint g;

    /* renamed from: g0, reason: collision with root package name */
    public RenderNode f22784g0;

    /* renamed from: g1, reason: collision with root package name */
    public float f22785g1;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f22786h;

    /* renamed from: h0, reason: collision with root package name */
    public RenderNode f22787h0;
    public float h1;

    /* renamed from: i, reason: collision with root package name */
    public BitmapShader f22788i;

    /* renamed from: i0, reason: collision with root package name */
    public RuntimeShader f22789i0;

    /* renamed from: i1, reason: collision with root package name */
    public float f22790i1;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f22791j;

    /* renamed from: j0, reason: collision with root package name */
    public BitmapShader f22792j0;
    public int j1;

    /* renamed from: k, reason: collision with root package name */
    public int f22793k;

    /* renamed from: k0, reason: collision with root package name */
    public Bitmap f22794k0;

    /* renamed from: k1, reason: collision with root package name */
    public Bitmap f22795k1;

    /* renamed from: l, reason: collision with root package name */
    public int f22796l;

    /* renamed from: l0, reason: collision with root package name */
    public final Paint f22797l0;

    /* renamed from: l1, reason: collision with root package name */
    public int f22798l1;

    /* renamed from: m, reason: collision with root package name */
    public int f22799m;

    /* renamed from: m0, reason: collision with root package name */
    public final Matrix f22800m0;
    public int m1;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f22801n;

    /* renamed from: n0, reason: collision with root package name */
    public final int[] f22802n0;

    /* renamed from: o, reason: collision with root package name */
    public final RectF f22803o;

    /* renamed from: o0, reason: collision with root package name */
    public float f22804o0;

    /* renamed from: p, reason: collision with root package name */
    public float f22805p;

    /* renamed from: p0, reason: collision with root package name */
    public float f22806p0;

    /* renamed from: q, reason: collision with root package name */
    public float f22807q;

    /* renamed from: q0, reason: collision with root package name */
    public int f22808q0;

    /* renamed from: r, reason: collision with root package name */
    public float f22809r;

    /* renamed from: r0, reason: collision with root package name */
    public int f22810r0;

    /* renamed from: s, reason: collision with root package name */
    public float f22811s;

    /* renamed from: s0, reason: collision with root package name */
    public int f22812s0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f22813t;

    /* renamed from: t0, reason: collision with root package name */
    public int f22814t0;

    /* renamed from: u, reason: collision with root package name */
    public BitmapShader f22815u;

    /* renamed from: u0, reason: collision with root package name */
    public float f22816u0;

    /* renamed from: v, reason: collision with root package name */
    public BitmapShader f22817v;

    /* renamed from: v0, reason: collision with root package name */
    public float f22818v0;

    /* renamed from: w, reason: collision with root package name */
    public BitmapShader f22819w;

    /* renamed from: w0, reason: collision with root package name */
    public long f22820w0;

    /* renamed from: x, reason: collision with root package name */
    public RuntimeShader f22821x;

    /* renamed from: x0, reason: collision with root package name */
    public int f22822x0;

    /* renamed from: y, reason: collision with root package name */
    public float f22823y;

    /* renamed from: y0, reason: collision with root package name */
    public int f22824y0;

    /* renamed from: z, reason: collision with root package name */
    public float f22825z;

    /* renamed from: z0, reason: collision with root package name */
    public int f22826z0;

    /* renamed from: n1, reason: collision with root package name */
    public static final Object f22712n1 = new Object();

    /* renamed from: p1, reason: collision with root package name */
    public static final C0850k3[] f22714p1 = new C0850k3[4];

    /* renamed from: r1, reason: collision with root package name */
    public static final C1953a[] f22716r1 = {new C1953a(), new C1953a()};

    public C1954b() {
        Paint paint = new Paint();
        this.e = paint;
        this.f22782f = new Paint(3);
        Paint paint2 = new Paint(1);
        this.g = paint2;
        Paint paint3 = new Paint(1);
        this.f22786h = paint3;
        this.f22791j = null;
        this.f22793k = 0;
        this.f22796l = 0;
        this.f22799m = 0;
        this.f22801n = new Rect();
        this.f22803o = new RectF();
        this.f22805p = Float.NaN;
        this.f22807q = Float.NaN;
        this.f22809r = 1.0f;
        this.f22811s = 0.0f;
        this.f22813t = false;
        this.f22815u = null;
        this.f22817v = null;
        this.f22819w = null;
        this.f22821x = null;
        this.f22823y = Float.NaN;
        this.f22825z = Float.NaN;
        this.f22717A = Float.NaN;
        this.f22719B = Float.NaN;
        this.f22721C = Float.NaN;
        this.f22723D = Float.NaN;
        this.f22725E = Float.NaN;
        this.f22727F = Float.NaN;
        this.f22733I = -1.0f;
        this.f22735J = 0.2f;
        this.f22737K = 0.2f;
        this.f22739L = 1.0f;
        this.f22741M = 0.39f;
        this.f22743N = 45.0f;
        this.f22745O = 2.4f;
        int i6 = LiquidGlassView.f17886O0;
        this.f22747P = p.f22916k;
        this.f22749Q = true;
        this.f22751R = false;
        this.f22753S = false;
        this.f22755T = false;
        this.f22757U = 0;
        this.f22758V = 0.0f;
        this.f22760W = 0.0f;
        this.f22762X = 0.0f;
        this.f22764Y = 0.0f;
        this.f22766Z = true;
        this.f22769a0 = 0;
        this.f22772b0 = 0.0f;
        this.f22775c0 = false;
        this.f22778d0 = 0;
        this.f22780e0 = false;
        this.f22797l0 = new Paint(2);
        this.f22800m0 = new Matrix();
        this.f22802n0 = new int[2];
        this.f22804o0 = Float.NaN;
        this.f22806p0 = Float.NaN;
        this.f22808q0 = 0;
        this.f22810r0 = 0;
        this.f22812s0 = 0;
        this.f22814t0 = 0;
        this.f22816u0 = 1.0f;
        this.f22818v0 = 1.0f;
        this.f22820w0 = -1L;
        this.f22822x0 = -1;
        this.f22824y0 = -1;
        this.f22826z0 = -1;
        this.f22718A0 = -1;
        this.f22720B0 = -1.0f;
        this.f22722C0 = -1.0f;
        this.f22724D0 = false;
        this.f22726E0 = Float.NaN;
        this.f22728F0 = Float.NaN;
        this.f22730G0 = Float.NaN;
        this.f22732H0 = Float.NaN;
        this.f22734I0 = Float.NaN;
        this.f22736J0 = Float.NaN;
        this.f22738K0 = Integer.MIN_VALUE;
        this.f22740L0 = Integer.MIN_VALUE;
        this.f22742M0 = -1;
        this.f22744N0 = -1;
        this.f22746O0 = true;
        this.f22748P0 = false;
        this.f22752R0 = -1.0f;
        this.f22754S0 = 0;
        this.f22761W0 = new Paint(2);
        this.f22763X0 = new Matrix();
        this.f22765Y0 = 0;
        this.f22767Z0 = 0;
        this.f22770a1 = 0;
        this.f22773b1 = 0.0f;
        this.f22776c1 = 0.0f;
        this.f22779d1 = 0.0f;
        this.f22781e1 = Float.NaN;
        this.f22783f1 = Float.NaN;
        this.f22785g1 = Float.NaN;
        this.h1 = Float.NaN;
        this.f22790i1 = Float.NaN;
        this.j1 = -1;
        this.f22798l1 = -1;
        this.m1 = -1;
        paint.setAntiAlias(false);
        paint2.setColor(Color.argb(15, 255, 255, 255));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(Color.argb(80, 255, 255, 255));
    }

    public static float p(float f6, float f7) {
        if (f6 > 0.5f && f6 < 0.99f * f7) {
            return Math.min(f7, Math.min(0.5f * f6, Math.max(0.0f, (f7 - f6) * 0.75f)) + f6);
        }
        return f6;
    }

    @Override // m3.m
    public final void b(float f6, float f7, float f8, float f9, float f10, float f11) {
        float max = Math.max(0.0f, f6);
        float max2 = Math.max(0.0f, Math.min(1.0f, f7));
        float max3 = Math.max(0.0f, Math.min(1.0f, f8));
        float max4 = Math.max(0.0f, Math.min(1.0f, f9));
        float max5 = Math.max(0.0f, Math.min(1.0f, f10));
        if (this.f22733I == max && this.f22735J == max2 && this.f22737K == max3 && this.f22739L == max4 && this.f22741M == max5 && this.f22743N == f11) {
            return;
        }
        this.f22733I = max;
        this.f22735J = max2;
        this.f22737K = max3;
        this.f22739L = max4;
        this.f22741M = max5;
        this.f22743N = f11;
        this.f22749Q = true;
        this.f22746O0 = true;
    }

    @Override // m3.m
    public final void c() {
        l();
        this.f22784g0 = null;
        this.f22787h0 = null;
        this.f22789i0 = null;
        this.f22768a = null;
        this.f22771b = null;
        this.f22774c = null;
        this.f0 = null;
        this.f22756T0 = null;
        this.f22765Y0 = 0;
        this.f22767Z0 = 0;
        this.f22779d1 = 0.0f;
    }

    @Override // m3.m
    public final void d(boolean z5) {
        if (this.f22755T != z5) {
            this.f22755T = z5;
            this.f22780e0 = true;
            if (this.f22741M > 0.0f) {
                this.f22746O0 = true;
            }
        }
    }

    @Override // m3.m
    public final boolean e() {
        return true;
    }

    @Override // m3.m
    public final void g(p pVar) {
        if (this.f22747P == pVar) {
            return;
        }
        this.f22747P = pVar;
        this.f22749Q = true;
        this.f22746O0 = true;
    }

    @Override // m3.m
    public final void h(int i6, int i7) {
        if (this.f22729G == i6 && this.f22731H == i7) {
            return;
        }
        this.f22729G = i6;
        this.f22731H = i7;
        this.f22749Q = true;
        this.f22746O0 = true;
    }

    @Override // m3.m
    public final void i(float f6, float f7, int i6, int i7, int i8, int i9, float f8, float f9) {
        this.f22804o0 = f6;
        this.f22806p0 = f7;
        this.f22808q0 = i6;
        this.f22810r0 = i7;
        this.f22812s0 = i8;
        this.f22814t0 = i9;
        this.f22816u0 = Math.max(0.05f, f8);
        this.f22818v0 = Math.max(0.05f, f9);
    }

    @Override // m3.m
    public final void j(Bitmap bitmap, int i6, float f6, float f7, int i7, int i8, int i9, int i10, float f8, float f9) {
        int i11;
        int i12;
        BitmapShader bitmapShader;
        BitmapShader a6;
        boolean z5;
        if (bitmap != null && !bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (i9 > 0) {
                i11 = i9;
            } else {
                i11 = width;
            }
            if (i10 > 0) {
                i12 = i10;
            } else {
                i12 = height;
            }
            if (this.f22788i == null || this.f22791j != bitmap || this.f22793k != i6 || this.f22796l != i11 || this.f22799m != i12) {
                synchronized (f22712n1) {
                    try {
                        C0850k3 c0850k3 = f22713o1;
                        if (c0850k3 == null || (bitmapShader = c0850k3.a(bitmap, i6, i11, i12)) == null) {
                            int i13 = 0;
                            while (true) {
                                if (i13 < 4) {
                                    C0850k3 c0850k32 = f22714p1[i13];
                                    if (c0850k32 != null && (a6 = c0850k32.a(bitmap, i6, i11, i12)) != null) {
                                        bitmapShader = a6;
                                        break;
                                    }
                                    i13++;
                                } else {
                                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                    BitmapShader bitmapShader2 = new BitmapShader(bitmap, tileMode, tileMode);
                                    bitmapShader2.setFilterMode(2);
                                    int width2 = bitmap.getWidth();
                                    int height2 = bitmap.getHeight();
                                    if (width2 > 0 && height2 > 0 && (i11 != width2 || i12 != height2)) {
                                        Matrix matrix = new Matrix();
                                        matrix.setScale(i11 / width2, i12 / height2);
                                        bitmapShader2.setLocalMatrix(matrix);
                                    }
                                    C0850k3 c0850k33 = new C0850k3(bitmap, i6, i11, i12, bitmapShader2);
                                    C0850k3 c0850k34 = f22713o1;
                                    if (c0850k34 != null && ((WeakReference) c0850k34.f12753d).get() != null && !((Bitmap) ((WeakReference) f22713o1.f12753d).get()).isRecycled() && bitmap.getConfig() != Bitmap.Config.RGB_565) {
                                        int i14 = f22715q1;
                                        f22715q1 = (i14 + 1) % 4;
                                        f22714p1[i14] = c0850k33;
                                        bitmapShader = bitmapShader2;
                                    }
                                    f22713o1 = c0850k33;
                                    bitmapShader = bitmapShader2;
                                }
                            }
                        }
                    } finally {
                    }
                }
                this.f22788i = bitmapShader;
                this.f22791j = bitmap;
                this.f22793k = i6;
                this.f22796l = i11;
                this.f22799m = i12;
            }
            float f10 = f6 - i7;
            float f11 = f7 - i8;
            if (Math.abs(f8 - 1.0f) <= 1.0E-4f && Math.abs(f9) <= 1.0E-4f) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5 != this.f22813t) {
                this.f22813t = z5;
                if (z5) {
                    this.f22753S = false;
                } else {
                    this.f22751R = false;
                }
                this.f22749Q = true;
            }
            this.f22805p = f10;
            this.f22807q = f11;
            this.f22809r = f8;
            this.f22811s = f9;
        }
    }

    @Override // m3.m
    public final void k(float f6) {
        float max = Math.max(0.0f, f6);
        if (this.f22745O == max) {
            return;
        }
        this.f22745O = max;
        this.f22749Q = true;
        this.f22746O0 = true;
    }

    @Override // m3.m
    public final void l() {
        this.f22791j = null;
        this.f22788i = null;
        this.f22815u = null;
        this.f22817v = null;
        this.f22819w = null;
        this.f22821x = null;
        this.f22796l = 0;
        this.f22799m = 0;
        this.f22805p = Float.NaN;
        this.f22807q = Float.NaN;
        this.f22823y = Float.NaN;
        this.f22825z = Float.NaN;
        this.f22717A = Float.NaN;
        this.f22719B = Float.NaN;
        this.f22721C = Float.NaN;
        this.f22723D = Float.NaN;
        this.f22725E = Float.NaN;
        this.f22727F = Float.NaN;
        this.f22813t = false;
        this.f22777d.setShader(null);
        this.f22749Q = true;
        this.f22780e0 = false;
        this.f22751R = false;
        this.f22753S = false;
        RenderNode renderNode = this.f22784g0;
        if (renderNode != null) {
            renderNode.setRenderEffect(null);
            this.f22784g0.discardDisplayList();
        }
        RenderNode renderNode2 = this.f22787h0;
        if (renderNode2 != null) {
            renderNode2.setRenderEffect(null);
            this.f22787h0.discardDisplayList();
        }
        this.f22794k0 = null;
        this.f22792j0 = null;
        this.f22797l0.setShader(null);
        this.f22820w0 = -1L;
        this.f22752R0 = -1.0f;
        this.f22726E0 = Float.NaN;
        this.f22728F0 = Float.NaN;
        this.f22730G0 = Float.NaN;
        this.f22732H0 = Float.NaN;
        this.f22734I0 = Float.NaN;
        this.f22736J0 = Float.NaN;
        this.f22738K0 = Integer.MIN_VALUE;
        this.f22740L0 = Integer.MIN_VALUE;
        this.f22742M0 = -1;
        this.f22744N0 = -1;
        this.f22724D0 = false;
        this.f22748P0 = false;
        this.f22750Q0 = null;
        this.f22746O0 = true;
        this.f22754S0 = 0;
        this.U0 = null;
        this.f22759V0 = null;
        this.f22761W0.setShader(null);
        this.f22781e1 = Float.NaN;
        this.f22783f1 = Float.NaN;
        this.f22785g1 = Float.NaN;
        this.h1 = Float.NaN;
        this.f22790i1 = Float.NaN;
        this.j1 = -1;
        this.f22795k1 = null;
        this.f22798l1 = -1;
        this.m1 = -1;
    }

    @Override // m3.m
    public final void m(q qVar) {
        if (this.f0 == qVar) {
            return;
        }
        this.f0 = qVar;
        this.f22820w0 = -1L;
        this.f22750Q0 = null;
        this.f22748P0 = false;
        this.f22746O0 = true;
        this.f22749Q = true;
        if (qVar == null) {
            RenderNode renderNode = this.f22787h0;
            if (renderNode != null) {
                renderNode.setRenderEffect(null);
                this.f22787h0.discardDisplayList();
            }
            this.f22752R0 = -1.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:294:0x06b2, code lost:
    
        if (r0 == false) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0821, code lost:
    
        if (r2 == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01f1, code lost:
    
        if (r46.U0 == r46.f22756T0) goto L102;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04fd  */
    @Override // m3.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Canvas canvas, Path path) {
        Context context;
        C1954b c1954b;
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        float f6;
        float f7;
        float f8;
        float f9;
        C1953a c1953a;
        boolean z7;
        boolean z8;
        float f10;
        int i8;
        int i9;
        float f11;
        int i10;
        int i11;
        int max;
        int i12;
        int i13;
        int max2;
        float f12;
        float f13;
        boolean z9;
        float f14;
        int i14;
        int i15;
        float f15;
        Bitmap bitmap;
        boolean z10;
        int i16;
        float f16;
        float f17;
        float f18;
        RecordingCanvas beginRecording;
        float f19;
        float f20;
        C1954b c1954b2;
        long j6;
        RenderNode renderNode;
        RecordingCanvas beginRecording2;
        C1954b c1954b3;
        float f21;
        RecordingCanvas beginRecording3;
        RecordingCanvas beginRecording4;
        RecordingCanvas beginRecording5;
        boolean hasDisplayList;
        boolean hasDisplayList2;
        RenderNode renderNode2;
        RenderEffect createBlurEffect;
        long j7;
        int i17;
        boolean z11;
        Bitmap bitmap2;
        int i18;
        boolean z12;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        long j8;
        boolean z13;
        int i19;
        C1953a c1953a2;
        boolean z14;
        float f28;
        float f29;
        float f30;
        RecordingCanvas beginRecording6;
        boolean hasDisplayList3;
        RecordingCanvas beginRecording7;
        float f31;
        long j9;
        int i20;
        int i21;
        WeakReference weakReference;
        RenderEffect createBlurEffect2;
        boolean hasDisplayList4;
        WeakReference weakReference2;
        WeakReference weakReference3;
        RenderNode renderNode3;
        Bitmap bitmap3;
        boolean z15;
        RecordingCanvas beginRecording8;
        boolean hasDisplayList5;
        int i22;
        if (canvas != null) {
            if (!canvas.isHardwareAccelerated()) {
                if (path != null) {
                    canvas.save();
                    canvas.clipPath(path);
                    Bitmap bitmap4 = this.f22791j;
                    if (bitmap4 != null && !bitmap4.isRecycled() && !Float.isNaN(this.f22805p)) {
                        int width = this.f22791j.getWidth();
                        int height = this.f22791j.getHeight();
                        int i23 = this.f22796l;
                        Paint paint = this.f22782f;
                        if (i23 > 0 && (i22 = this.f22799m) > 0 && this.f22729G > 0 && this.f22731H > 0) {
                            float f32 = width / i23;
                            float f33 = height / i22;
                            int max3 = Math.max(0, Math.min(width - 1, (int) Math.floor(this.f22805p * f32)));
                            int max4 = Math.max(0, Math.min(height - 1, (int) Math.floor(this.f22807q * f33)));
                            int max5 = Math.max(max3 + 1, Math.min(width, (int) Math.ceil((this.f22805p + this.f22729G) * f32)));
                            int max6 = Math.max(max4 + 1, Math.min(height, (int) Math.ceil((this.f22807q + this.f22731H) * f33)));
                            Rect rect = this.f22801n;
                            rect.set(max3, max4, max5, max6);
                            RectF rectF = this.f22803o;
                            rectF.set(0.0f, 0.0f, this.f22729G, this.f22731H);
                            canvas.drawBitmap(this.f22791j, rect, rectF, paint);
                        } else {
                            canvas.drawBitmap(this.f22791j, -this.f22805p, -this.f22807q, paint);
                        }
                    }
                    Paint paint2 = this.g;
                    int i24 = this.f22757U;
                    if (i24 == 0) {
                        i24 = Color.argb(15, 255, 255, 255);
                    }
                    paint2.setColor(i24);
                    canvas.drawPath(path, paint2);
                    Paint paint3 = this.f22786h;
                    paint3.setStrokeWidth(Math.max(0.5f, this.f22745O * 2.0f));
                    canvas.drawPath(path, paint3);
                    canvas.restore();
                }
            } else {
                Bitmap bitmap5 = this.f22756T0;
                if (bitmap5 == null || bitmap5.isRecycled() || this.f22765Y0 <= 0 || this.f22767Z0 <= 0 || this.f22779d1 <= 0.001f || this.f22729G <= 0 || this.f22731H <= 0 || (bitmap3 = this.f22791j) == null || bitmap3.isRecycled() || Float.isNaN(this.f22805p) || Float.isNaN(this.f22807q)) {
                    context = null;
                } else {
                    float f34 = this.f22729G * 0.5f;
                    float f35 = this.f22731H * 0.5f;
                    context = null;
                    float min = Math.min(f34, f35);
                    float min2 = Math.min(this.f22729G, this.f22731H);
                    float f36 = this.f22733I;
                    if (f36 < 0.0f) {
                        f36 = C1555b0.h(null);
                    }
                    float min3 = Math.min(Math.max(0.0f, f36), min);
                    r();
                    if (this.f22784g0 != null) {
                        if (this.f22754S0 != 2) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15 || this.f22720B0 != min3 || this.f22746O0) {
                            this.f22720B0 = min3;
                            t(f34, f35, min, min2, min3);
                            this.f22746O0 = false;
                        }
                        int i25 = this.f22796l;
                        if (i25 <= 0) {
                            i25 = this.f22791j.getWidth();
                        }
                        int i26 = i25;
                        int i27 = this.f22799m;
                        if (i27 <= 0) {
                            i27 = this.f22791j.getHeight();
                        }
                        int i28 = i27;
                        if (!z15) {
                            hasDisplayList5 = this.f22784g0.hasDisplayList();
                            if (hasDisplayList5) {
                                if (this.f22781e1 == this.f22805p) {
                                    if (this.f22783f1 == this.f22807q) {
                                        if (this.f22785g1 == this.f22773b1) {
                                            if (this.h1 == this.f22776c1) {
                                                if (this.f22790i1 == this.f22779d1) {
                                                    if (this.j1 == this.f22770a1) {
                                                        if (this.f22795k1 == this.f22791j) {
                                                            if (this.f22798l1 == i26) {
                                                                if (this.m1 == i28) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Bitmap bitmap6 = this.U0;
                        Bitmap bitmap7 = this.f22756T0;
                        Paint paint4 = this.f22761W0;
                        if (bitmap6 != bitmap7 || this.f22759V0 == null) {
                            this.U0 = bitmap7;
                            Bitmap bitmap8 = this.f22756T0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            BitmapShader bitmapShader = new BitmapShader(bitmap8, tileMode, tileMode);
                            this.f22759V0 = bitmapShader;
                            bitmapShader.setFilterMode(2);
                            paint4.setShader(this.f22759V0);
                        }
                        beginRecording8 = this.f22784g0.beginRecording(this.f22729G, this.f22731H);
                        try {
                            q(beginRecording8, this.f22791j, i26, i28, -this.f22805p, -this.f22807q, 0.0f, 0.0f, this.f22729G, this.f22731H);
                            int width2 = this.f22756T0.getWidth();
                            int height2 = this.f22756T0.getHeight();
                            if (width2 > 0 && height2 > 0) {
                                float f37 = this.f22773b1 - this.f22805p;
                                float f38 = this.f22776c1 - this.f22807q;
                                float max7 = Math.max(0.0f, f37);
                                float max8 = Math.max(0.0f, f38);
                                float min4 = Math.min(this.f22729G, this.f22765Y0 + f37);
                                float min5 = Math.min(this.f22731H, this.f22767Z0 + f38);
                                if (min4 > max7 && min5 > max8) {
                                    Matrix matrix = this.f22763X0;
                                    matrix.reset();
                                    matrix.setScale(this.f22765Y0 / width2, this.f22767Z0 / height2);
                                    matrix.postTranslate(f37, f38);
                                    this.f22759V0.setLocalMatrix(matrix);
                                    paint4.setAlpha(Math.round(this.f22779d1 * 255.0f));
                                    beginRecording8.drawRect(max7, max8, min4, min5, paint4);
                                }
                            }
                            this.f22784g0.endRecording();
                            this.f22781e1 = this.f22805p;
                            this.f22783f1 = this.f22807q;
                            this.f22785g1 = this.f22773b1;
                            this.h1 = this.f22776c1;
                            this.f22790i1 = this.f22779d1;
                            this.j1 = this.f22770a1;
                            this.f22795k1 = this.f22791j;
                            this.f22798l1 = i26;
                            this.m1 = i28;
                            this.f22754S0 = 2;
                            canvas.drawRenderNode(this.f22784g0);
                            return;
                        } finally {
                        }
                    }
                }
                q qVar = this.f0;
                if (qVar == null || !qVar.G()) {
                    c1954b = this;
                    if (c1954b.f22820w0 != -1) {
                        c1954b.f22820w0 = -1L;
                    }
                } else {
                    RenderNode y5 = this.f0.y();
                    View i29 = this.f0.i();
                    if (y5 != null && i29 != null && (i6 = this.f22729G) > 0 && (i7 = this.f22731H) > 0) {
                        float f39 = i6 * 0.5f;
                        float f40 = i7 * 0.5f;
                        float min6 = Math.min(f39, f40);
                        float min7 = Math.min(this.f22729G, this.f22731H);
                        float f41 = this.f22733I;
                        if (f41 < 0.0f) {
                            f41 = C1555b0.h(context);
                        }
                        float min8 = Math.min(Math.max(0.0f, f41), min6);
                        float max9 = Math.max(0.0f, this.f0.t());
                        if (max9 > 0.5f) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        r();
                        if (this.f22784g0 != null) {
                            if (this.f22754S0 != 1) {
                                this.f22746O0 = true;
                            }
                            if (this.f22720B0 != min8 || this.f22722C0 != max9) {
                                this.f22720B0 = min8;
                                this.f22722C0 = max9;
                                this.f22746O0 = true;
                            }
                            if (z5 && this.f0.A()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            float f42 = max9 * 0.5f;
                            int[] iArr = this.f22802n0;
                            i29.getLocationOnScreen(iArr);
                            float scrollX = iArr[0] - i29.getScrollX();
                            this.f0.getClass();
                            float f43 = 0.0f + scrollX;
                            float scrollY = iArr[1] - i29.getScrollY();
                            this.f0.getClass();
                            float f44 = 0.0f + scrollY;
                            if (!Float.isNaN(this.f22804o0)) {
                                f7 = this.f22804o0;
                                f6 = 0.5f;
                            } else if (!Float.isNaN(this.f22805p)) {
                                f6 = 0.5f;
                                f7 = this.f22805p + this.f22808q0;
                            } else {
                                f6 = 0.5f;
                                f7 = 0.0f;
                            }
                            if (!Float.isNaN(this.f22806p0)) {
                                f8 = this.f22806p0;
                            } else if (!Float.isNaN(this.f22807q)) {
                                f8 = this.f22810r0 + this.f22807q;
                            } else {
                                f8 = 0.0f;
                            }
                            float f45 = this.f22816u0;
                            boolean z16 = z6;
                            this.f0.getClass();
                            float max10 = Math.max(0.05f, f45 * 1.0f);
                            float f46 = this.f22818v0;
                            this.f0.getClass();
                            float max11 = Math.max(0.05f, 1.0f * f46);
                            Bitmap r5 = this.f0.r();
                            if (r5 == null || r5.isRecycled()) {
                                r5 = this.f22791j;
                            }
                            int i30 = this.f22812s0;
                            if (i30 <= 0 && (i30 = this.f22796l) <= 0) {
                                i30 = i29.getWidth();
                            }
                            int i31 = this.f22814t0;
                            if (i31 <= 0 && (i31 = this.f22799m) <= 0) {
                                i31 = i29.getHeight();
                            }
                            long E5 = this.f0.E();
                            if (z16 && i30 > 0 && i31 > 0) {
                                C1953a[] c1953aArr = f22716r1;
                                f9 = f40;
                                int i32 = 0;
                                C1953a c1953a3 = null;
                                while (true) {
                                    if (i32 >= 2) {
                                        break;
                                    }
                                    C1953a c1953a4 = c1953aArr[i32];
                                    int i33 = i32;
                                    WeakReference weakReference4 = c1953a4.f22701b;
                                    if (weakReference4 != null) {
                                        renderNode3 = AbstractC1588j1.c(weakReference4.get());
                                    } else {
                                        renderNode3 = null;
                                    }
                                    if (renderNode3 == y5) {
                                        c1953a3 = c1953a4;
                                        break;
                                    }
                                    if (renderNode3 == null && c1953a3 == null) {
                                        if (c1953a4.f22700a != null || c1953a4.f22701b != null) {
                                            c1953a4.a();
                                        }
                                        c1953a3 = c1953a4;
                                    }
                                    i32 = i33 + 1;
                                }
                                c1953a = c1953a3;
                            } else {
                                f9 = f40;
                                c1953a = null;
                            }
                            if (c1953a != null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z5 && !z7) {
                                z8 = z7;
                                f10 = f8;
                                i8 = Math.min(24, Math.max(2, (int) Math.ceil(f42 * 1.5f)));
                            } else {
                                z8 = z7;
                                f10 = f8;
                                i8 = 0;
                            }
                            if (z8) {
                                f11 = f43;
                                i9 = i8;
                                i10 = 2;
                                max = Math.max(2, (int) Math.ceil(Math.max(2, i30) * f6));
                            } else {
                                i9 = i8;
                                f11 = f43;
                                i10 = 2;
                                if (z5) {
                                    i10 = 2;
                                    max = Math.max(2, (int) Math.ceil(this.f22729G * 1.05f * f6)) + (i9 * 2);
                                } else {
                                    i11 = 0;
                                    if (!z8) {
                                        i12 = i11;
                                        max2 = Math.max(2, (int) Math.ceil(Math.max(i10, i31) * f6));
                                    } else {
                                        i12 = i11;
                                        if (z5) {
                                            max2 = Math.max(2, (int) Math.ceil(this.f22731H * 1.05f * f6)) + (i9 * 2);
                                        } else {
                                            i13 = 0;
                                            if (c1953a != null) {
                                                int i34 = this.f22808q0;
                                                int i35 = this.f22810r0;
                                                RenderNode renderNode4 = c1953a.f22700a;
                                                if (renderNode4 != null) {
                                                    hasDisplayList4 = renderNode4.hasDisplayList();
                                                    if (hasDisplayList4) {
                                                        j7 = E5;
                                                        if (c1953a.f22703d == j7) {
                                                            i17 = i12;
                                                            if (c1953a.e == i17 && c1953a.f22704f == i13 && c1953a.g == i30 && c1953a.f22705h == i31 && c1953a.f22706i == f11 && c1953a.f22707j == f44 && c1953a.f22708k == i34 && c1953a.f22709l == i35 && c1953a.f22710m == f42 && (weakReference2 = c1953a.f22701b) != null && weakReference2.get() == y5 && ((r5 == null && c1953a.f22702c == null) || (r5 != null && (weakReference3 = c1953a.f22702c) != null && weakReference3.get() == r5))) {
                                                                z11 = true;
                                                                if (z11) {
                                                                    if (c1953a.f22700a == null) {
                                                                        c1953a.f22700a = AbstractC1588j1.v();
                                                                        c1953a.e = -1;
                                                                        c1953a.f22710m = -1.0f;
                                                                    }
                                                                    if (c1953a.e != i17 || c1953a.f22704f != i13) {
                                                                        c1953a.e = i17;
                                                                        c1953a.f22704f = i13;
                                                                        c1953a.f22700a.setPosition(0, 0, i17, i13);
                                                                        c1953a.f22700a.setClipToBounds(true);
                                                                    }
                                                                    if (!c1953a.f22711n) {
                                                                        c1953a.f22700a.setUseCompositingLayer(true, null);
                                                                        c1953a.f22711n = true;
                                                                    }
                                                                    if (c1953a.f22710m != f42) {
                                                                        RenderNode renderNode5 = c1953a.f22700a;
                                                                        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                                                        createBlurEffect2 = RenderEffect.createBlurEffect(f42, f42, Shader.TileMode.CLAMP);
                                                                        renderNode5.setRenderEffect(createBlurEffect2);
                                                                        c1953a.f22710m = f42;
                                                                    }
                                                                    beginRecording7 = c1953a.f22700a.beginRecording(i17, i13);
                                                                    try {
                                                                        beginRecording7.scale(0.5f, 0.5f);
                                                                        boolean z17 = z5;
                                                                        f31 = i31;
                                                                        f22 = f7;
                                                                        z12 = z17;
                                                                        f23 = max11;
                                                                        f24 = max10;
                                                                        f26 = f10;
                                                                        f27 = f11;
                                                                        j9 = j7;
                                                                        z13 = false;
                                                                        c1953a2 = c1953a;
                                                                        i20 = i31;
                                                                        i21 = i30;
                                                                        f25 = f44;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        c1953a2 = c1953a;
                                                                    }
                                                                    try {
                                                                        v(beginRecording7, r5, i21, i20, this.f22808q0, this.f22810r0, f27, f25, y5, 0.0f, 0.0f, i30, f31);
                                                                        bitmap2 = r5;
                                                                        i19 = i21;
                                                                        i18 = i20;
                                                                        c1953a2.f22700a.endRecording();
                                                                        c1953a2.f22701b = new WeakReference(y5);
                                                                        if (bitmap2 != null) {
                                                                            weakReference = new WeakReference(bitmap2);
                                                                        } else {
                                                                            weakReference = null;
                                                                        }
                                                                        c1953a2.f22702c = weakReference;
                                                                        j8 = j9;
                                                                        c1953a2.f22703d = j8;
                                                                        c1953a2.g = i19;
                                                                        c1953a2.f22705h = i18;
                                                                        c1953a2.f22706i = f27;
                                                                        c1953a2.f22707j = f25;
                                                                        c1953a2.f22708k = this.f22808q0;
                                                                        c1953a2.f22709l = this.f22810r0;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        c1953a2.f22700a.endRecording();
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    bitmap2 = r5;
                                                                    i18 = i31;
                                                                    z12 = z5;
                                                                    f22 = f7;
                                                                    f23 = max11;
                                                                    f24 = max10;
                                                                    f25 = f44;
                                                                    f26 = f10;
                                                                    f27 = f11;
                                                                    j8 = j7;
                                                                    z13 = false;
                                                                    i19 = i30;
                                                                    c1953a2 = c1953a;
                                                                }
                                                                if (this.f22746O0 && this.f22789i0 != null) {
                                                                    t(f39, f9, min6, min7, min8);
                                                                    this.f22746O0 = z13;
                                                                }
                                                                if (!z11 && this.f22750Q0 == c1953a2.f22700a) {
                                                                    if (this.f22754S0 == 1 && this.f22820w0 == j8 && this.f22730G0 == f22) {
                                                                        f28 = f26;
                                                                        if (this.f22732H0 == f28) {
                                                                            f29 = f24;
                                                                            if (this.f22734I0 == f29) {
                                                                                f30 = f23;
                                                                                if (this.f22736J0 == f30 && this.f22738K0 == this.f22808q0 && this.f22740L0 == this.f22810r0) {
                                                                                    z14 = z12;
                                                                                    if (this.f22724D0 == z14 && this.f22748P0) {
                                                                                        hasDisplayList3 = this.f22784g0.hasDisplayList();
                                                                                    }
                                                                                } else {
                                                                                    z14 = z12;
                                                                                }
                                                                            } else {
                                                                                z14 = z12;
                                                                                f30 = f23;
                                                                            }
                                                                        } else {
                                                                            z14 = z12;
                                                                        }
                                                                    } else {
                                                                        z14 = z12;
                                                                        f28 = f26;
                                                                    }
                                                                    f29 = f24;
                                                                    f30 = f23;
                                                                } else {
                                                                    z14 = z12;
                                                                    f28 = f26;
                                                                    f29 = f24;
                                                                    f30 = f23;
                                                                }
                                                                if (c1953a2.f22700a != null) {
                                                                    beginRecording6 = this.f22784g0.beginRecording(this.f22729G, this.f22731H);
                                                                    try {
                                                                        beginRecording6.scale(1.0f / (f29 * f6), 1.0f / (f30 * f6));
                                                                        beginRecording6.translate((-(f22 - this.f22808q0)) * f6, (-(f28 - this.f22810r0)) * f6);
                                                                        beginRecording6.drawRenderNode(c1953a2.f22700a);
                                                                        this.f22784g0.endRecording();
                                                                        this.f22750Q0 = c1953a2.f22700a;
                                                                        this.f22820w0 = j8;
                                                                        this.f22794k0 = bitmap2;
                                                                        this.f22726E0 = f27;
                                                                        this.f22728F0 = f25;
                                                                        this.f22730G0 = f22;
                                                                        this.f22732H0 = f28;
                                                                        this.f22734I0 = f29;
                                                                        this.f22736J0 = f30;
                                                                        this.f22738K0 = this.f22808q0;
                                                                        this.f22740L0 = this.f22810r0;
                                                                        this.f22742M0 = i19;
                                                                        this.f22744N0 = i18;
                                                                        this.f22724D0 = z14;
                                                                        this.f22748P0 = true;
                                                                    } finally {
                                                                    }
                                                                }
                                                            }
                                                            z11 = false;
                                                            if (z11) {
                                                            }
                                                            if (this.f22746O0) {
                                                                t(f39, f9, min6, min7, min8);
                                                                this.f22746O0 = z13;
                                                            }
                                                            if (!z11) {
                                                            }
                                                            z14 = z12;
                                                            f28 = f26;
                                                            f29 = f24;
                                                            f30 = f23;
                                                            if (c1953a2.f22700a != null) {
                                                            }
                                                        }
                                                        i17 = i12;
                                                        z11 = false;
                                                        if (z11) {
                                                        }
                                                        if (this.f22746O0) {
                                                        }
                                                        if (!z11) {
                                                        }
                                                        z14 = z12;
                                                        f28 = f26;
                                                        f29 = f24;
                                                        f30 = f23;
                                                        if (c1953a2.f22700a != null) {
                                                        }
                                                    }
                                                }
                                                j7 = E5;
                                                i17 = i12;
                                                z11 = false;
                                                if (z11) {
                                                }
                                                if (this.f22746O0) {
                                                }
                                                if (!z11) {
                                                }
                                                z14 = z12;
                                                f28 = f26;
                                                f29 = f24;
                                                f30 = f23;
                                                if (c1953a2.f22700a != null) {
                                                }
                                            } else {
                                                int i36 = i31;
                                                boolean z18 = z5;
                                                int i37 = i12;
                                                int i38 = i30;
                                                Bitmap bitmap9 = r5;
                                                float f47 = f10;
                                                this.f22750Q0 = null;
                                                if (z18) {
                                                    if (this.f22787h0 == null) {
                                                        this.f22787h0 = AbstractC1588j1.A();
                                                        this.f22746O0 = true;
                                                        this.f22826z0 = -1;
                                                        this.f22752R0 = -1.0f;
                                                    }
                                                    if (this.f22826z0 != i37 || this.f22718A0 != i13) {
                                                        this.f22826z0 = i37;
                                                        this.f22718A0 = i13;
                                                        this.f22787h0.setPosition(0, 0, i37, i13);
                                                        this.f22787h0.setClipToBounds(true);
                                                        this.f22746O0 = true;
                                                    }
                                                }
                                                if (this.f22746O0 && this.f22789i0 != null) {
                                                    if (z18 && (renderNode2 = this.f22787h0) != null && this.f22752R0 != f42) {
                                                        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
                                                        createBlurEffect = RenderEffect.createBlurEffect(f42, f42, Shader.TileMode.CLAMP);
                                                        renderNode2.setRenderEffect(createBlurEffect);
                                                        this.f22752R0 = f42;
                                                    }
                                                    f12 = f47;
                                                    f13 = max10;
                                                    z9 = z18;
                                                    f14 = max11;
                                                    i14 = 1;
                                                    t(f39, f9, min6, min7, min8);
                                                    this.f22746O0 = false;
                                                } else {
                                                    f12 = f47;
                                                    f13 = max10;
                                                    z9 = z18;
                                                    f14 = max11;
                                                    i14 = 1;
                                                }
                                                if (this.f22754S0 == i14 && this.f22820w0 == E5 && this.f22794k0 == bitmap9 && this.f22726E0 == f11 && this.f22728F0 == f44 && this.f22730G0 == f7 && this.f22732H0 == f12 && this.f22734I0 == f13) {
                                                    f15 = f14;
                                                    if (this.f22736J0 == f15 && this.f22738K0 == this.f22808q0 && this.f22740L0 == this.f22810r0 && this.f22742M0 == i38) {
                                                        i15 = i36;
                                                        if (this.f22744N0 == i15 && this.f22724D0 == z9 && !this.f22748P0) {
                                                            hasDisplayList = this.f22784g0.hasDisplayList();
                                                            if (hasDisplayList) {
                                                                if (z9) {
                                                                    RenderNode renderNode6 = this.f22787h0;
                                                                    if (renderNode6 != null) {
                                                                        hasDisplayList2 = renderNode6.hasDisplayList();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        i15 = i36;
                                                    }
                                                } else {
                                                    i15 = i36;
                                                    f15 = f14;
                                                }
                                                if (z9 && (renderNode = this.f22787h0) != null) {
                                                    if (f13 <= 1.05f && f15 <= 1.05f) {
                                                        int i39 = i9 * 2;
                                                        int min9 = Math.min(i37, Math.max(2, (int) Math.ceil(this.f22729G * f13 * f6)) + i39);
                                                        int min10 = Math.min(i13, Math.max(2, (int) Math.ceil(this.f22731H * f15 * f6)) + i39);
                                                        int i40 = i9;
                                                        float f48 = -i40;
                                                        float f49 = f48 / f6;
                                                        float f50 = (min9 - i40) / f6;
                                                        float f51 = (min10 - i40) / f6;
                                                        c1954b3 = this;
                                                        beginRecording4 = c1954b3.f22787h0.beginRecording(i37, i13);
                                                        if (min9 < i37 || min10 < i13) {
                                                            try {
                                                                beginRecording4.clipRect(0, 0, min9, min10);
                                                            } finally {
                                                                c1954b3.f22787h0.endRecording();
                                                            }
                                                        }
                                                        float f52 = i40;
                                                        beginRecording4.translate(f52, f52);
                                                        beginRecording4.scale(0.5f, 0.5f);
                                                        z10 = z9;
                                                        float f53 = f7;
                                                        f17 = f44;
                                                        float f54 = f11;
                                                        f18 = f13;
                                                        i16 = i38;
                                                        c1954b3.v(beginRecording4, bitmap9, i16, i15, f53, f12, f54, f17, y5, f49, f49, f50, f51);
                                                        c1954b3.f22787h0.endRecording();
                                                        beginRecording5 = c1954b3.f22784g0.beginRecording(c1954b3.f22729G, c1954b3.f22731H);
                                                        try {
                                                            beginRecording5.scale(1.0f / (f18 * f6), 1.0f / (f15 * f6));
                                                            beginRecording5.translate(f48, f48);
                                                            beginRecording5.drawRenderNode(c1954b3.f22787h0);
                                                            c1954b3.f22784g0.endRecording();
                                                            f16 = f53;
                                                            bitmap = bitmap9;
                                                            f19 = f12;
                                                            j6 = E5;
                                                            f20 = f54;
                                                        } catch (Throwable th3) {
                                                            c1954b3.f22784g0.endRecording();
                                                            throw th3;
                                                        }
                                                    } else {
                                                        z10 = z9;
                                                        i16 = i38;
                                                        float f55 = f7;
                                                        f17 = f44;
                                                        float f56 = f11;
                                                        int i41 = i9;
                                                        f18 = f13;
                                                        float f57 = f6 / f18;
                                                        float f58 = f6 / f15;
                                                        float f59 = -i41;
                                                        float f60 = f59 / f57;
                                                        bitmap = bitmap9;
                                                        float f61 = f59 / f58;
                                                        float f62 = (i37 - i41) / f57;
                                                        float f63 = (i13 - i41) / f58;
                                                        beginRecording2 = renderNode.beginRecording(i37, i13);
                                                        float f64 = i41;
                                                        try {
                                                            beginRecording2.translate(f64, f64);
                                                            beginRecording2.scale(f57, f58);
                                                            f16 = f55;
                                                            f21 = f12;
                                                            c1954b3 = this;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            c1954b3 = this;
                                                        }
                                                        try {
                                                            c1954b3.v(beginRecording2, bitmap, i16, i15, f16, f21, f56, f17, y5, f60, f61, f62, f63);
                                                            c1954b3.f22787h0.endRecording();
                                                            beginRecording3 = c1954b3.f22784g0.beginRecording(c1954b3.f22729G, c1954b3.f22731H);
                                                            try {
                                                                beginRecording3.scale(2.0f, 2.0f);
                                                                beginRecording3.translate(f59, f59);
                                                                beginRecording3.drawRenderNode(c1954b3.f22787h0);
                                                                c1954b3.f22784g0.endRecording();
                                                                f20 = f56;
                                                                f19 = f21;
                                                                j6 = E5;
                                                            } catch (Throwable th5) {
                                                                c1954b3.f22784g0.endRecording();
                                                                throw th5;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            throw th;
                                                        }
                                                    }
                                                    c1954b2 = c1954b3;
                                                } else {
                                                    bitmap = bitmap9;
                                                    z10 = z9;
                                                    i16 = i38;
                                                    f16 = f7;
                                                    f17 = f44;
                                                    float f65 = f11;
                                                    f18 = f13;
                                                    beginRecording = this.f22784g0.beginRecording(this.f22729G, this.f22731H);
                                                    if (f18 != 1.0f || f15 != 1.0f) {
                                                        try {
                                                            beginRecording.scale(1.0f / f18, 1.0f / f15);
                                                        } finally {
                                                        }
                                                    }
                                                    f19 = f12;
                                                    v(beginRecording, bitmap, i16, i15, f16, f19, f65, f17, y5, 0.0f, 0.0f, this.f22729G * f18, this.f22731H * f15);
                                                    f20 = f65;
                                                    c1954b2 = this;
                                                    c1954b2.f22784g0.endRecording();
                                                    j6 = E5;
                                                }
                                                c1954b2.f22820w0 = j6;
                                                c1954b2.f22794k0 = bitmap;
                                                c1954b2.f22726E0 = f20;
                                                c1954b2.f22728F0 = f17;
                                                c1954b2.f22730G0 = f16;
                                                c1954b2.f22732H0 = f19;
                                                c1954b2.f22734I0 = f18;
                                                c1954b2.f22736J0 = f15;
                                                c1954b2.f22738K0 = c1954b2.f22808q0;
                                                c1954b2.f22740L0 = c1954b2.f22810r0;
                                                c1954b2.f22742M0 = i16;
                                                c1954b2.f22744N0 = i15;
                                                c1954b2.f22724D0 = z10;
                                                c1954b2.f22748P0 = false;
                                                c1954b2.f22754S0 = 1;
                                                canvas.drawRenderNode(c1954b2.f22784g0);
                                                return;
                                            }
                                            c1954b2 = this;
                                            c1954b2.f22754S0 = 1;
                                            canvas.drawRenderNode(c1954b2.f22784g0);
                                            return;
                                        }
                                    }
                                    i13 = max2;
                                    if (c1953a != null) {
                                    }
                                    c1954b2 = this;
                                    c1954b2.f22754S0 = 1;
                                    canvas.drawRenderNode(c1954b2.f22784g0);
                                    return;
                                }
                            }
                            i11 = max;
                            if (!z8) {
                            }
                            i13 = max2;
                            if (c1953a != null) {
                            }
                            c1954b2 = this;
                            c1954b2.f22754S0 = 1;
                            canvas.drawRenderNode(c1954b2.f22784g0);
                            return;
                        }
                    }
                    c1954b = this;
                }
                if (c1954b.f22788i != null && c1954b.f22729G > 0 && c1954b.f22731H > 0 && !Float.isNaN(c1954b.f22805p)) {
                    c1954b.s();
                    if (c1954b.f22821x != null) {
                        c1954b.u();
                        boolean z19 = c1954b.f22775c0;
                        Paint paint5 = c1954b.f22777d;
                        if (z19) {
                            BitmapShader bitmapShader2 = c1954b.f22788i;
                            Paint paint6 = c1954b.e;
                            if (bitmapShader2 != null) {
                                RuntimeShader runtimeShader = c1954b.f22774c;
                                if (runtimeShader == null) {
                                    P.d.u();
                                    RuntimeShader c6 = P.d.c(n.i());
                                    c1954b.f22774c = c6;
                                    c6.setFloatUniform("uOverlay", c1954b.f22758V, c1954b.f22760W, c1954b.f22762X, c1954b.f22764Y);
                                    c1954b.f22766Z = false;
                                    c1954b.f22819w = null;
                                    c1954b.f22725E = Float.NaN;
                                    c1954b.f22727F = Float.NaN;
                                    paint6.setShader(c1954b.f22774c);
                                } else if (c1954b.f22766Z) {
                                    runtimeShader.setFloatUniform("uOverlay", c1954b.f22758V, c1954b.f22760W, c1954b.f22762X, c1954b.f22764Y);
                                    c1954b.f22766Z = false;
                                }
                                BitmapShader bitmapShader3 = c1954b.f22819w;
                                BitmapShader bitmapShader4 = c1954b.f22788i;
                                if (bitmapShader3 != bitmapShader4) {
                                    c1954b.f22774c.setInputBuffer("content", bitmapShader4);
                                    c1954b.f22819w = c1954b.f22788i;
                                }
                                float f66 = c1954b.f22725E;
                                float f67 = c1954b.f22805p;
                                if (f66 != f67 || c1954b.f22727F != c1954b.f22807q) {
                                    c1954b.f22725E = f67;
                                    float f68 = c1954b.f22807q;
                                    c1954b.f22727F = f68;
                                    c1954b.f22774c.setFloatUniform("uBackdropOffset", f67, f68);
                                }
                            }
                            float f69 = c1954b.f22778d0;
                            canvas.drawRect(f69, f69, c1954b.f22729G - r6, c1954b.f22731H - r6, paint6);
                            canvas.drawRect(0.0f, 0.0f, c1954b.f22729G, f69, paint5);
                            canvas.drawRect(0.0f, r0 - r6, c1954b.f22729G, c1954b.f22731H, paint5);
                            canvas.drawRect(0.0f, f69, f69, c1954b.f22731H - r6, paint5);
                            canvas.drawRect(r0 - r6, f69, c1954b.f22729G, c1954b.f22731H - r6, paint5);
                            return;
                        }
                        int i42 = c1954b.f22769a0;
                        if (i42 == 1) {
                            canvas.drawRect(0.0f, 0.0f, c1954b.f22729G, c1954b.f22731H, paint5);
                            return;
                        }
                        if (i42 == 2) {
                            float f70 = c1954b.f22729G;
                            float f71 = c1954b.f22731H;
                            float f72 = c1954b.f22772b0;
                            canvas.drawRoundRect(0.0f, 0.0f, f70, f71, f72, f72, paint5);
                            return;
                        }
                        if (path != null) {
                            canvas.drawPath(path, paint5);
                        }
                    }
                }
            }
        }
    }

    @Override // m3.m
    public final void o(int i6) {
        if (this.f22757U == i6) {
            return;
        }
        this.f22757U = i6;
        int i7 = (i6 >>> 24) & 255;
        if (i7 == 0) {
            this.f22758V = 0.0f;
            this.f22760W = 0.0f;
            this.f22762X = 0.0f;
            this.f22764Y = 0.0f;
        } else {
            this.f22758V = ((i6 >>> 16) & 255) / 255.0f;
            this.f22760W = ((i6 >>> 8) & 255) / 255.0f;
            this.f22762X = (i6 & 255) / 255.0f;
            this.f22764Y = i7 / 255.0f;
        }
        this.f22749Q = true;
        this.f22751R = false;
        this.f22753S = false;
        this.f22746O0 = true;
        this.f22766Z = true;
    }

    public final void q(RecordingCanvas recordingCanvas, Bitmap bitmap, int i6, int i7, float f6, float f7, float f8, float f9, float f10, float f11) {
        if (bitmap != null && !bitmap.isRecycled()) {
            Bitmap bitmap2 = this.f22794k0;
            Paint paint = this.f22797l0;
            if (bitmap2 != bitmap || this.f22792j0 == null) {
                this.f22794k0 = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.f22792j0 = bitmapShader;
                bitmapShader.setFilterMode(2);
                paint.setShader(this.f22792j0);
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0 && i6 > 0 && i7 > 0) {
                Matrix matrix = this.f22800m0;
                matrix.reset();
                matrix.setScale(i6 / width, i7 / height);
                matrix.postTranslate(f6, f7);
                this.f22792j0.setLocalMatrix(matrix);
                recordingCanvas.drawRect(f8, f9, f10, f11, paint);
            }
        }
    }

    public final void r() {
        if (this.f22784g0 == null) {
            this.f22784g0 = AbstractC1588j1.b();
            this.f22789i0 = l.b();
            this.f22746O0 = true;
        }
        int i6 = this.f22822x0;
        int i7 = this.f22729G;
        if (i6 == i7 && this.f22824y0 == this.f22731H) {
            return;
        }
        this.f22822x0 = i7;
        int i8 = this.f22731H;
        this.f22824y0 = i8;
        this.f22784g0.setPosition(0, 0, i7, i8);
        this.f22784g0.setClipToBounds(true);
        this.f22746O0 = true;
    }

    public final void s() {
        if (this.f22788i != null && !Float.isNaN(this.f22805p) && !Float.isNaN(this.f22807q)) {
            if (this.f22813t) {
                if (this.f22771b == null) {
                    P.d.u();
                    if (n.f22905b == null) {
                        synchronized (n.class) {
                            try {
                                if (n.f22905b == null) {
                                    n.f22905b = n.f("LOu1BRQj0kdlj58I9/ux17v1dq99vl8pa5WRUI81oDBbjuB1C5GV3nK4xK0hoTwLsnzi6UVWLNALQYD3tMrw+UURgY0p17XDcyPbP6HsmTvog+MmsOQ43ssxB6nOEPryrOmPRGu449bH3LqqiPOqOZhciFMjwaqi1N8X7JwwCbdLRibU5cisTC1oNxeUjNM3Y9Dz1r5o3/ZnmkHH7Wu5vvmBst1YOv36YYy1sI/SeFtr37i6xnBqYExPs+8RPCmbNgpLtei5PQrqpUsIp3sMQkze76ngp9djwpWjRMFJod/OceoVlqdNyzWouqfDs1xBKT8B3q+M/XWSvkR0rG+mSEs1mj1TKhIDq7UfmFgIJq1jHvC2tmRaeRgavkieaW+tdG3YOwXZPT9XU9l91/oB/6Yvgq24v1etPW0BZmKvHeCB93tSclm1ZOVxVcgoDuwpUHulmi1Ls4R/tB/bI001rS9Pnv/mHVRkzCgLiwW3frUPFF0jncE02IDGJ1kkIS/viXqoKKQxa/BLujZJJetdBcmp14etXgiqK3Cga9gGtxUzHUcj2sSTAfg+Ynqg/idBuqM7mCVYaZy2xCIgPhZ41z/6sNrtu6oM3V6ssXmZ9D9CvIlUMjauNyMYSGtbcfJqCqExZNZf6q5OZz6IX+J9QyHcvCbLgawWl2UYAeOyv7tHmPkmFURofPUb+54ea99qgsTCP50ZjQEWC+y4oQixA5zj3FXtOqpfR326MtH1eL+qVdP2Ak8E9UFD6+R5wSnKnPEcaDQ1kCuQh7C999vsmPghgz2TtaIZk83rDmV5r/Fop7bkFOXH2kssfTxPnsmrJ3QTVdcdqaJ52efXy07LDG1PhJ0v2P533Bo4VzM39OFG0kGf3teYK6A41FMOeCspJOlQ5nKDz2qBz0WzYYpn6He3h1UTpJeGd2ERW5UXx6jy1xKp9ZOGf+Uca9leB3PdDPJMmObhdfuSB6PvE3FWIyVL33adVCuDE8UdLRfcfzMFsFkSyGA6pGZbWBxUqTTEsgJoIInnzIeMIa2/YI0jvheljOI23sB5ltwJae0FlgSt7opoZa4Q/zA/NW6PlPDbgOiH2RISPvzZO8kDfivEFT1jgUSV/5DL3hLRyr8ewWtMRpC4hbcme42iu33XrEzxhOWjnGZaahiXopCQcraAUw8a/FejvvhSGmcoLfCLl307ZHu4NMTDNARmUdGKz7pNbZk7AGGimDsj8qR6jkkn7pE/q6aus2egi/ivmHfBcnSqzkiU69ZNR3H9IMVrZCz8E3NpcEWJitcuzWFaCP00hE5HaaEJaAXPkdM/XMR+4rRXCv5Etv+W8XKyXSc7GIINm4OFHPchQpWlXW1v6e5GXbXiqlQCOrcv56bG5Khgsu5jzsIiqeBOfptqLdGMiESw2uTCmdGGq0GJaadkBwWSVyAHMo6plTr2ymRMMXqVXoo/eZyfL/7mbphnMGpszWNBj2YD2amtUv77ogu0E1FI2N+kYxQz89tRqHJNJ28F08IjiaVjPgSQ3mHYcUw+vbJ52G6d1tZ9KOVB+ZVu6f821J1zUZxdQj3TcZwV1+cD8fhZKC2TmD4IW1D8ekvfLY+BBOWfsl4LwK9EPD5/d5658F/npTna/ePPzeIj3MznCgw8ahjA4rFFb3w9uArYRJq3mZSGCRmun0OhtuNCqFjU1oYhVE9acxWTN6Mi75U=");
                                }
                            } finally {
                            }
                        }
                    }
                    RuntimeShader c6 = P.d.c(n.f22905b);
                    this.f22771b = c6;
                    c6.setFloatUniform("uOverlay", this.f22758V, this.f22760W, this.f22762X, this.f22764Y);
                    this.f22817v = null;
                    this.f22753S = false;
                    this.f22749Q = true;
                }
                BitmapShader bitmapShader = this.f22817v;
                BitmapShader bitmapShader2 = this.f22788i;
                if (bitmapShader != bitmapShader2) {
                    this.f22771b.setInputBuffer("content", bitmapShader2);
                    this.f22817v = this.f22788i;
                }
                float f6 = this.f22717A;
                float f7 = this.f22805p;
                if (f6 != f7 || this.f22719B != this.f22807q || this.f22721C != this.f22809r || this.f22723D != this.f22811s) {
                    this.f22717A = f7;
                    float f8 = this.f22807q;
                    this.f22719B = f8;
                    float f9 = this.f22809r;
                    this.f22721C = f9;
                    float f10 = this.f22811s;
                    this.f22723D = f10;
                    this.f22771b.setFloatUniform("uBackdropXform", f7, f8, f9, f10);
                }
                RuntimeShader runtimeShader = this.f22821x;
                RuntimeShader runtimeShader2 = this.f22771b;
                if (runtimeShader != runtimeShader2) {
                    this.f22777d.setShader(runtimeShader2);
                    this.f22821x = this.f22771b;
                    return;
                }
                return;
            }
            if (this.f22768a == null) {
                P.d.u();
                RuntimeShader c7 = P.d.c(n.k());
                this.f22768a = c7;
                c7.setFloatUniform("uOverlay", this.f22758V, this.f22760W, this.f22762X, this.f22764Y);
                this.f22815u = null;
                this.f22751R = false;
                this.f22749Q = true;
            }
            BitmapShader bitmapShader3 = this.f22815u;
            BitmapShader bitmapShader4 = this.f22788i;
            if (bitmapShader3 != bitmapShader4) {
                this.f22768a.setInputBuffer("content", bitmapShader4);
                this.f22815u = this.f22788i;
            }
            float f11 = this.f22823y;
            float f12 = this.f22805p;
            if (f11 != f12 || this.f22825z != this.f22807q) {
                this.f22823y = f12;
                float f13 = this.f22807q;
                this.f22825z = f13;
                this.f22768a.setFloatUniform("uBackdropOffset", f12, f13);
            }
            RuntimeShader runtimeShader3 = this.f22821x;
            RuntimeShader runtimeShader4 = this.f22768a;
            if (runtimeShader3 != runtimeShader4) {
                this.f22777d.setShader(runtimeShader4);
                this.f22821x = this.f22768a;
            }
        }
    }

    public final void t(float f6, float f7, float f8, float f9, float f10) {
        float f11;
        RenderEffect createRuntimeShaderEffect;
        if (this.f22789i0 != null && this.f22784g0 != null) {
            float p5 = p(f10, f8);
            float max = Math.max(0.001f, this.f22735J * f8);
            float f12 = (0.7f * max) + (this.f22737K * f9);
            double d6 = this.f22743N * 0.017453292519943295d;
            p pVar = this.f22747P;
            float f13 = 0.0f;
            if (pVar == p.f22917l) {
                f11 = 1.0f;
            } else if (pVar == p.f22918m) {
                f11 = 2.0f;
            } else {
                f11 = 0.0f;
            }
            if (!this.f22755T) {
                f13 = 14.0f * this.f22741M;
            }
            this.f22789i0.setFloatUniform("uGeom", f6, f7, f6 - f10, f7 - f10);
            this.f22789i0.setFloatUniform("uGrad", f6 - p5, f7 - p5, f10, 0.25f / Math.max(1.0f, this.f22731H));
            this.f22789i0.setFloatUniform("uOptics", 1.0f / max, -f12, this.f22739L, f13);
            this.f22789i0.setFloatUniform("uHighlight", (float) Math.cos(d6), (float) Math.sin(d6), this.f22745O * 0.5f, f11);
            this.f22789i0.setFloatUniform("uOverlay", this.f22758V, this.f22760W, this.f22762X, this.f22764Y);
            RenderNode renderNode = this.f22784g0;
            createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(this.f22789i0, "content");
            renderNode.setRenderEffect(createRuntimeShaderEffect);
        }
    }

    public final void u() {
        boolean z5;
        int i6;
        boolean z6;
        float f6;
        float f7;
        float f8;
        int i7;
        float f9;
        float f10;
        RuntimeShader runtimeShader;
        int i8;
        q qVar;
        int i9;
        RuntimeShader runtimeShader2;
        if (this.f22813t) {
            z5 = this.f22753S;
        } else {
            z5 = this.f22751R;
        }
        float f11 = 0.0f;
        if (!this.f22749Q && z5) {
            if (this.f22780e0) {
                int i10 = this.f22729G;
                if (i10 > 0 && (i9 = this.f22731H) > 0) {
                    float f12 = i10;
                    float f13 = i9;
                    float min = Math.min(f12 * 0.5f, 0.5f * f13);
                    float min2 = Math.min(f12, f13);
                    float max = Math.max(0.001f, this.f22735J * min);
                    float f14 = (0.7f * max) + (this.f22737K * min2);
                    if (!this.f22755T || min2 > 280.0f) {
                        f11 = this.f22741M * 14.0f;
                    }
                    if (this.f22813t) {
                        runtimeShader2 = this.f22771b;
                    } else {
                        runtimeShader2 = this.f22768a;
                    }
                    if (runtimeShader2 != null) {
                        runtimeShader2.setFloatUniform("uOptics", 1.0f / max, -f14, this.f22739L, f11);
                    }
                }
                this.f22780e0 = false;
                return;
            }
            return;
        }
        int i11 = this.f22729G;
        if (i11 > 0 && (i6 = this.f22731H) > 0) {
            float f15 = i11;
            float f16 = i6;
            float f17 = f15 * 0.5f;
            float f18 = f16 * 0.5f;
            float min3 = Math.min(f17, f18);
            float min4 = Math.min(f15, f16);
            float f19 = this.f22733I;
            if (f19 < 0.0f) {
                f19 = C1555b0.h(null);
            }
            float min5 = Math.min(Math.max(0.0f, f19), min3);
            float p5 = p(min5, min3);
            float max2 = Math.max(0.001f, this.f22735J * min3);
            float f20 = (0.7f * max2) + (this.f22737K * min4);
            if (min5 <= 0.5f) {
                this.f22769a0 = 1;
            } else if (min5 >= min3 * 0.99f) {
                this.f22769a0 = 2;
            } else {
                this.f22769a0 = 0;
            }
            this.f22772b0 = min5;
            if (!this.f22813t && this.f22769a0 == 1 && ((qVar = this.f0) == null || !qVar.G())) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                f8 = 0.5f;
                int ceil = ((int) Math.ceil(Math.max(max2, this.f22745O + 1.5f))) + 2;
                int i12 = this.f22729G;
                int i13 = ceil * 2;
                int i14 = i12 - i13;
                int i15 = this.f22731H;
                int i16 = i15 - i13;
                if (ceil >= 2 && i14 >= 64 && i16 >= 64) {
                    i8 = ceil;
                    long j6 = i14 * i16 * 100;
                    f7 = f17;
                    long j7 = i12;
                    f6 = max2;
                    if (j6 >= j7 * i15 * 40) {
                        z6 = true;
                        i7 = i8;
                    }
                } else {
                    f6 = max2;
                    i8 = ceil;
                    f7 = f17;
                }
                z6 = false;
                i7 = i8;
            } else {
                f6 = max2;
                f7 = f17;
                f8 = 0.5f;
                i7 = 0;
            }
            this.f22775c0 = z6;
            this.f22778d0 = i7;
            if (this.f22755T && min4 <= 280.0f) {
                f9 = 0.0f;
            } else {
                f9 = this.f22741M * 14.0f;
            }
            double d6 = this.f22743N * 0.017453292519943295d;
            p pVar = this.f22747P;
            if (pVar == p.f22917l) {
                f10 = 1.0f;
            } else if (pVar == p.f22918m) {
                f10 = 2.0f;
            } else {
                f10 = 0.0f;
            }
            if (this.f22813t) {
                runtimeShader = this.f22771b;
            } else {
                runtimeShader = this.f22768a;
            }
            if (runtimeShader != null) {
                runtimeShader.setFloatUniform("uGeom", f7, f18, f7 - min5, f18 - min5);
                runtimeShader.setFloatUniform("uGrad", f7 - p5, f18 - p5, min5, 0.25f / Math.max(1.0f, f16));
                runtimeShader.setFloatUniform("uOptics", 1.0f / f6, -f20, this.f22739L, f9);
                runtimeShader.setFloatUniform("uHighlight", (float) Math.cos(d6), (float) Math.sin(d6), this.f22745O * f8, f10);
                runtimeShader.setFloatUniform("uOverlay", this.f22758V, this.f22760W, this.f22762X, this.f22764Y);
                if (this.f22813t) {
                    this.f22753S = true;
                } else {
                    this.f22751R = true;
                }
            }
            this.f22749Q = false;
            this.f22780e0 = false;
        }
    }

    public final void v(RecordingCanvas recordingCanvas, Bitmap bitmap, int i6, int i7, float f6, float f7, float f8, float f9, RenderNode renderNode, float f10, float f11, float f12, float f13) {
        q(recordingCanvas, bitmap, i6, i7, this.f22808q0 - f6, this.f22810r0 - f7, f10, f11, f12, f13);
        float f14 = f8 - f6;
        float f15 = f9 - f7;
        if (f14 != 0.0f || f15 != 0.0f) {
            recordingCanvas.translate(f14, f15);
        }
        recordingCanvas.drawRenderNode(renderNode);
    }

    @Override // m3.m
    public final void a() {
    }

    @Override // m3.m
    public final void f() {
    }
}
