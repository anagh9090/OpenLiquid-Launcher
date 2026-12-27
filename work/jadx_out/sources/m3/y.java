package m3;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class y implements m {

    /* renamed from: G0, reason: collision with root package name */
    public static final AtomicInteger f22996G0 = new AtomicInteger(1);

    /* renamed from: H0, reason: collision with root package name */
    public static EGLContext f22997H0 = null;

    /* renamed from: I0, reason: collision with root package name */
    public static int f22998I0 = 0;

    /* renamed from: J0, reason: collision with root package name */
    public static int f22999J0 = -1;

    /* renamed from: K0, reason: collision with root package name */
    public static int f23000K0 = -1;

    /* renamed from: L0, reason: collision with root package name */
    public static int f23001L0 = -1;

    /* renamed from: M0, reason: collision with root package name */
    public static int f23002M0 = -1;

    /* renamed from: N0, reason: collision with root package name */
    public static int f23003N0 = -1;

    /* renamed from: O0, reason: collision with root package name */
    public static int f23004O0 = -1;

    /* renamed from: P0, reason: collision with root package name */
    public static int f23005P0 = -1;

    /* renamed from: Q0, reason: collision with root package name */
    public static int f23006Q0 = -1;

    /* renamed from: R0, reason: collision with root package name */
    public static int f23007R0 = -1;

    /* renamed from: S0, reason: collision with root package name */
    public static int f23008S0 = -1;

    /* renamed from: T0, reason: collision with root package name */
    public static int f23009T0 = -1;
    public static int U0 = -1;

    /* renamed from: V0, reason: collision with root package name */
    public static int f23010V0 = -1;

    /* renamed from: W0, reason: collision with root package name */
    public static int f23011W0 = -1;

    /* renamed from: X0, reason: collision with root package name */
    public static int f23012X0 = -1;

    /* renamed from: Y0, reason: collision with root package name */
    public static int f23013Y0 = -1;

    /* renamed from: Z0, reason: collision with root package name */
    public static int f23014Z0 = -1;

    /* renamed from: a1, reason: collision with root package name */
    public static int f23015a1 = -1;

    /* renamed from: b1, reason: collision with root package name */
    public static int f23016b1 = 0;

    /* renamed from: c1, reason: collision with root package name */
    public static int f23017c1 = -1;

    /* renamed from: d1, reason: collision with root package name */
    public static int f23018d1 = -1;

    /* renamed from: e1, reason: collision with root package name */
    public static int f23019e1 = -1;

    /* renamed from: f1, reason: collision with root package name */
    public static int f23020f1 = -1;

    /* renamed from: g1, reason: collision with root package name */
    public static int f23021g1 = -1;
    public static int h1 = 0;

    /* renamed from: i1, reason: collision with root package name */
    public static int f23022i1 = 0;
    public static EGLContext j1 = null;

    /* renamed from: k1, reason: collision with root package name */
    public static volatile ByteBuffer f23023k1 = null;

    /* renamed from: A, reason: collision with root package name */
    public final FloatBuffer f23024A;

    /* renamed from: A0, reason: collision with root package name */
    public float f23025A0;

    /* renamed from: B, reason: collision with root package name */
    public final FloatBuffer f23026B;

    /* renamed from: B0, reason: collision with root package name */
    public float f23027B0;

    /* renamed from: C0, reason: collision with root package name */
    public float f23029C0;

    /* renamed from: D0, reason: collision with root package name */
    public float f23031D0;

    /* renamed from: E0, reason: collision with root package name */
    public Bitmap f23033E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f23035F0;

    /* renamed from: L, reason: collision with root package name */
    public final Paint f23041L;

    /* renamed from: M, reason: collision with root package name */
    public int f23042M;

    /* renamed from: N, reason: collision with root package name */
    public int f23043N;

    /* renamed from: O, reason: collision with root package name */
    public float f23044O;

    /* renamed from: P, reason: collision with root package name */
    public float f23045P;

    /* renamed from: Q, reason: collision with root package name */
    public float f23046Q;

    /* renamed from: R, reason: collision with root package name */
    public float f23047R;

    /* renamed from: S, reason: collision with root package name */
    public float f23048S;

    /* renamed from: T, reason: collision with root package name */
    public float f23049T;

    /* renamed from: U, reason: collision with root package name */
    public float f23050U;

    /* renamed from: V, reason: collision with root package name */
    public float f23051V;

    /* renamed from: W, reason: collision with root package name */
    public float f23052W;

    /* renamed from: X, reason: collision with root package name */
    public float f23053X;

    /* renamed from: Y, reason: collision with root package name */
    public float f23054Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f23055Z;

    /* renamed from: a0, reason: collision with root package name */
    public float f23057a0;

    /* renamed from: b, reason: collision with root package name */
    public x f23058b;

    /* renamed from: b0, reason: collision with root package name */
    public float f23059b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f23061c0;

    /* renamed from: d0, reason: collision with root package name */
    public float f23063d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f23064e0;
    public float f0;

    /* renamed from: g0, reason: collision with root package name */
    public float f23066g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f23068h0;

    /* renamed from: i0, reason: collision with root package name */
    public float f23070i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f23072j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f23074k0;

    /* renamed from: l0, reason: collision with root package name */
    public float f23076l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f23078m0;

    /* renamed from: n0, reason: collision with root package name */
    public float f23080n0;

    /* renamed from: o0, reason: collision with root package name */
    public float f23082o0;

    /* renamed from: p0, reason: collision with root package name */
    public float f23084p0;

    /* renamed from: q0, reason: collision with root package name */
    public float f23086q0;

    /* renamed from: r0, reason: collision with root package name */
    public float f23088r0;

    /* renamed from: s0, reason: collision with root package name */
    public float f23090s0;

    /* renamed from: t0, reason: collision with root package name */
    public float f23092t0;

    /* renamed from: u0, reason: collision with root package name */
    public float f23094u0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f23096v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f23098w0;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f23100x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f23102y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f23104z0;

    /* renamed from: a, reason: collision with root package name */
    public final int f23056a = f22996G0.getAndIncrement();

    /* renamed from: c, reason: collision with root package name */
    public x f23060c = null;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23062d = false;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f23065f = 0;
    public int g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f23067h = 0;

    /* renamed from: i, reason: collision with root package name */
    public x f23069i = null;

    /* renamed from: j, reason: collision with root package name */
    public int f23071j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f23073k = 0;

    /* renamed from: l, reason: collision with root package name */
    public float f23075l = 0.0f;

    /* renamed from: m, reason: collision with root package name */
    public float f23077m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    public float f23079n = 0.0f;

    /* renamed from: o, reason: collision with root package name */
    public float f23081o = 0.0f;

    /* renamed from: p, reason: collision with root package name */
    public int f23083p = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f23085q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f23087r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f23089s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f23091t = 0;

    /* renamed from: u, reason: collision with root package name */
    public FloatBuffer f23093u = null;

    /* renamed from: v, reason: collision with root package name */
    public boolean f23095v = false;

    /* renamed from: w, reason: collision with root package name */
    public float f23097w = Float.NaN;

    /* renamed from: x, reason: collision with root package name */
    public float f23099x = Float.NaN;

    /* renamed from: y, reason: collision with root package name */
    public float f23101y = Float.NaN;

    /* renamed from: z, reason: collision with root package name */
    public int f23103z = -1;

    /* renamed from: C, reason: collision with root package name */
    public Bitmap f23028C = null;

    /* renamed from: D, reason: collision with root package name */
    public Bitmap f23030D = null;

    /* renamed from: E, reason: collision with root package name */
    public BitmapShader f23032E = null;

    /* renamed from: F, reason: collision with root package name */
    public final Matrix f23034F = new Matrix();

    /* renamed from: G, reason: collision with root package name */
    public final Paint f23036G = new Paint(3);

    /* renamed from: H, reason: collision with root package name */
    public final Paint f23037H = new Paint(3);

    /* renamed from: I, reason: collision with root package name */
    public final Path f23038I = new Path();

    /* renamed from: J, reason: collision with root package name */
    public final Rect f23039J = new Rect();

    /* renamed from: K, reason: collision with root package name */
    public final Rect f23040K = new Rect();

    public y() {
        Paint paint = new Paint(1);
        this.f23041L = paint;
        this.f23042M = 0;
        this.f23043N = 0;
        this.f23044O = 1080.0f;
        this.f23045P = 2400.0f;
        this.f23046Q = 9.259259E-4f;
        this.f23047R = 4.1666668E-4f;
        this.f23048S = 0.0f;
        this.f23049T = 0.0f;
        this.f23050U = 1.0f;
        this.f23051V = 0.0f;
        this.f23052W = -1.0f;
        this.f23053X = 0.2f;
        this.f23054Y = 0.2f;
        this.f23055Z = 1.0f;
        this.f23057a0 = 0.39f;
        this.f23059b0 = 45.0f;
        this.f23061c0 = 2.4f;
        int i6 = LiquidGlassView.f17886O0;
        this.f23063d0 = 0.0f;
        this.f23064e0 = 0.0f;
        this.f0 = 0.0f;
        this.f23066g0 = 0.0f;
        this.f23068h0 = 1.0f;
        this.f23070i0 = 0.0f;
        this.f23072j0 = 0.0f;
        this.f23074k0 = 1.0f;
        this.f23076l0 = 0.0f;
        this.f23078m0 = 1.0f;
        this.f23080n0 = Float.NaN;
        this.f23082o0 = Float.NaN;
        this.f23084p0 = Float.NaN;
        this.f23086q0 = Float.NaN;
        this.f23088r0 = 1.0f;
        this.f23090s0 = 1.0f;
        this.f23092t0 = Float.NaN;
        this.f23094u0 = Float.NaN;
        this.f23096v0 = false;
        this.f23098w0 = false;
        this.f23100x0 = false;
        this.f23102y0 = true;
        this.f23104z0 = 0;
        this.f23025A0 = 0.0f;
        this.f23027B0 = 0.0f;
        this.f23029C0 = 0.0f;
        this.f23031D0 = 0.0f;
        this.f23033E0 = null;
        this.f23035F0 = 0;
        this.f23058b = null;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f23024A = asFloatBuffer;
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f}).position(0);
        this.f23026B = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.argb(40, 255, 255, 255));
    }

    public static float p(int i6, int i7) {
        float max = Math.max(i6, i7);
        float min = Math.min(i6, i7);
        if (max > 600.0f && min <= 240.0f) {
            return Math.min(0.56f, Math.min(640.0f / max, (float) Math.sqrt(48000.0d / Math.max(1.0d, i6 * i7))));
        }
        if (max > 600.0f) {
            return Math.min(0.34f, 300.0f / max);
        }
        if (max > 360.0f) {
            return Math.min(0.4f, 360.0f / max);
        }
        return 0.42f;
    }

    public static int q(String str, String str2) {
        int v5 = v(35633, str);
        int i6 = 0;
        if (v5 == 0) {
            return 0;
        }
        int v6 = v(35632, str2);
        if (v6 == 0) {
            GLES20.glDeleteShader(v5);
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, v5);
            GLES20.glAttachShader(glCreateProgram, v6);
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                GLES20.glGetProgramInfoLog(glCreateProgram);
                GLES20.glDeleteProgram(glCreateProgram);
                GLES20.glDeleteShader(v5);
                GLES20.glDeleteShader(v6);
                return i6;
            }
        }
        i6 = glCreateProgram;
        GLES20.glDeleteShader(v5);
        GLES20.glDeleteShader(v6);
        return i6;
    }

    public static void u(EGLContext eGLContext) {
        int q5;
        if ((f22998I0 != 0 && eGLContext != null && eGLContext.equals(f22997H0)) || (q5 = q(n.m(), n.l())) == 0) {
            return;
        }
        f22997H0 = eGLContext;
        f22998I0 = q5;
        f23016b1 = 0;
        h1 = 0;
        f23022i1 = 0;
        j1 = null;
        f22999J0 = GLES20.glGetAttribLocation(q5, "aPosition");
        f23000K0 = GLES20.glGetAttribLocation(q5, "aCoord");
        f23001L0 = GLES20.glGetUniformLocation(q5, "uTexture");
        f23002M0 = GLES20.glGetUniformLocation(q5, "uHalfSize");
        f23003N0 = GLES20.glGetUniformLocation(q5, "uInvScreenSize");
        f23004O0 = GLES20.glGetUniformLocation(q5, "uUvOrigin");
        f23005P0 = GLES20.glGetUniformLocation(q5, "uUvSpan");
        f23006Q0 = GLES20.glGetUniformLocation(q5, "uUvSkewX");
        f23007R0 = GLES20.glGetUniformLocation(q5, "uUvSkewY");
        f23008S0 = GLES20.glGetUniformLocation(q5, "uCornerRadius");
        f23009T0 = GLES20.glGetUniformLocation(q5, "uGradRadius");
        U0 = GLES20.glGetUniformLocation(q5, "uInvRefractionHeight");
        f23010V0 = GLES20.glGetUniformLocation(q5, "uRefractionAmount");
        f23011W0 = GLES20.glGetUniformLocation(q5, "uDepthEffect");
        f23012X0 = GLES20.glGetUniformLocation(q5, "uDispScale");
        f23013Y0 = GLES20.glGetUniformLocation(q5, "uHighlightNormal");
        f23014Z0 = GLES20.glGetUniformLocation(q5, "uHalfStroke");
        f23015a1 = GLES20.glGetUniformLocation(q5, "uOverlayColor");
    }

    public static int v(int i6, String str) {
        int glCreateShader = GLES20.glCreateShader(i6);
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            if (iArr[0] == 0) {
                GLES20.glGetShaderInfoLog(glCreateShader);
                GLES20.glDeleteShader(glCreateShader);
                return 0;
            }
        }
        return glCreateShader;
    }

    public static ByteBuffer w(int i6) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2 = f23023k1;
        if (byteBuffer2 != null && byteBuffer2.capacity() >= i6) {
            return byteBuffer2;
        }
        synchronized (y.class) {
            try {
                if (f23023k1 != null) {
                    if (f23023k1.capacity() < i6) {
                    }
                    byteBuffer = f23023k1;
                }
                f23023k1 = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
                byteBuffer = f23023k1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteBuffer;
    }

    public final void A(x xVar) {
        boolean z5;
        if (this.f23058b == xVar) {
            return;
        }
        this.f23058b = xVar;
        if (xVar == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f23062d = z5;
        this.f23102y0 = true;
        this.f23080n0 = Float.NaN;
    }

    public final void B(float f6, float f7) {
        float f8 = -f6;
        FloatBuffer floatBuffer = this.f23026B;
        floatBuffer.put(0, f8);
        float f9 = -f7;
        floatBuffer.put(1, f9);
        floatBuffer.put(2, f8);
        floatBuffer.put(3, f7);
        floatBuffer.put(4, f6);
        floatBuffer.put(5, f9);
        floatBuffer.put(6, f6);
        floatBuffer.put(7, f7);
        floatBuffer.position(0);
    }

    public final void C(boolean z5) {
        float f6;
        int i6 = h1;
        int i7 = this.f23056a;
        if (i6 == i7 && !this.f23102y0 && z5 == this.f23098w0) {
            return;
        }
        if (z5) {
            f6 = 0.0f;
        } else {
            f6 = this.f23072j0;
        }
        GLES20.glUniform1i(f23001L0, 0);
        GLES20.glUniform2f(f23002M0, this.f23063d0, this.f23064e0);
        GLES20.glUniform2f(f23003N0, this.f23046Q, this.f23047R);
        GLES20.glUniform1f(f23008S0, this.f0);
        GLES20.glUniform1f(f23009T0, this.f23066g0);
        GLES20.glUniform1f(U0, this.f23068h0);
        GLES20.glUniform1f(f23010V0, this.f23070i0);
        GLES20.glUniform1f(f23011W0, this.f23055Z);
        GLES20.glUniform1f(f23012X0, f6);
        GLES20.glUniform2f(f23013Y0, this.f23074k0, this.f23076l0);
        GLES20.glUniform1f(f23014Z0, this.f23078m0);
        int i8 = f23015a1;
        if (i8 >= 0) {
            GLES20.glUniform4f(i8, this.f23025A0, this.f23027B0, this.f23029C0, this.f23031D0);
        }
        h1 = i7;
        this.f23098w0 = z5;
        this.f23102y0 = false;
    }

    @Override // m3.m
    public final void a() {
        try {
            C1956d b2 = C1956d.b();
            if (b2.c()) {
                b2.d();
                u((EGLContext) b2.f22833m);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // m3.m
    public final void b(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f23052W = Math.max(0.0f, f6);
        this.f23053X = Math.max(0.0f, Math.min(1.0f, f7));
        this.f23054Y = Math.max(0.0f, Math.min(1.0f, f8));
        this.f23055Z = Math.max(0.0f, Math.min(1.0f, f9));
        this.f23057a0 = Math.max(0.0f, Math.min(1.0f, f10));
        this.f23059b0 = f11;
        this.f23102y0 = true;
    }

    @Override // m3.m
    public final void c() {
        s();
        this.f23069i = null;
        this.f23093u = null;
        x xVar = this.f23060c;
        if (xVar != null) {
            xVar.d();
            this.f23060c = null;
        }
        Bitmap bitmap = this.f23028C;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f23028C.recycle();
            this.f23028C = null;
        }
        this.f23030D = null;
        this.f23032E = null;
        this.f23037H.setShader(null);
        if (h1 == this.f23056a) {
            h1 = 0;
        }
    }

    @Override // m3.m
    public final void d(boolean z5) {
        this.f23100x0 = z5;
    }

    @Override // m3.m
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // m3.m
    public final void f() {
        this.f23102y0 = true;
    }

    @Override // m3.m
    public final void g(p pVar) {
        this.f23102y0 = true;
    }

    @Override // m3.m
    public final void h(int i6, int i7) {
        Bitmap bitmap;
        if (i6 > 0 && i7 > 0) {
            if (this.f23042M != i6 || this.f23043N != i7 || this.e == 0 || (bitmap = this.f23028C) == null || bitmap.isRecycled()) {
                this.f23042M = i6;
                this.f23043N = i7;
                float p5 = p(i6, i7);
                float f6 = i6;
                this.g = Up.d(16, f6, p5);
                float f7 = i7;
                this.f23067h = Up.d(16, f7, p5);
                this.f23040K.set(0, 0, i6, i7);
                this.f23039J.set(0, 0, this.g, this.f23067h);
                B(f6 * 0.5f, f7 * 0.5f);
                C1956d b2 = C1956d.b();
                if (b2.c()) {
                    b2.d();
                    u((EGLContext) b2.f22833m);
                    z(this.g, this.f23067h);
                    w(this.g * this.f23067h * 4);
                    Bitmap bitmap2 = this.f23028C;
                    if (bitmap2 == null || bitmap2.isRecycled() || this.f23028C.getWidth() != this.g || this.f23028C.getHeight() != this.f23067h) {
                        Bitmap bitmap3 = this.f23028C;
                        if (bitmap3 != null && !bitmap3.isRecycled()) {
                            this.f23028C.recycle();
                        }
                        this.f23028C = Bitmap.createBitmap(this.g, this.f23067h, Bitmap.Config.ARGB_8888);
                    }
                }
                this.f23102y0 = true;
            }
        }
    }

    @Override // m3.m
    public final void i(float f6, float f7, int i6, int i7, int i8, int i9, float f8, float f9) {
        this.f23088r0 = Math.max(0.05f, f8);
        this.f23090s0 = Math.max(0.05f, f9);
    }

    @Override // m3.m
    public final void j(Bitmap bitmap, int i6, float f6, float f7, int i7, int i8, int i9, int i10, float f8, float f9) {
        float width;
        float height;
        float f10 = f6 - i7;
        float f11 = f7 - i8;
        if (this.f23048S != f10 || this.f23049T != f11 || this.f23050U != f8 || this.f23051V != f9) {
            this.f23048S = f10;
            this.f23049T = f11;
            this.f23050U = f8;
            this.f23051V = f9;
        }
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.f23033E0 != bitmap || this.f23035F0 != i6) {
                this.f23033E0 = bitmap;
                this.f23035F0 = i6;
                this.f23102y0 = true;
                this.f23062d = true;
            }
            if (i9 > 0) {
                width = i9;
            } else {
                width = bitmap.getWidth();
            }
            if (i10 > 0) {
                height = i10;
            } else {
                height = bitmap.getHeight();
            }
            if (this.f23044O != width || this.f23045P != height) {
                this.f23044O = width;
                this.f23045P = height;
                this.f23102y0 = true;
            }
        }
    }

    @Override // m3.m
    public final void k(float f6) {
        this.f23061c0 = Math.max(0.0f, f6);
        this.f23102y0 = true;
    }

    @Override // m3.m
    public final void l() {
        r();
        x xVar = this.f23060c;
        if (xVar != null) {
            xVar.d();
            this.f23060c = null;
        }
        this.f23062d = true;
        this.f23102y0 = true;
        if (h1 == this.f23056a) {
            h1 = 0;
        }
        this.f23088r0 = 1.0f;
        this.f23090s0 = 1.0f;
        this.f23080n0 = Float.NaN;
        this.f23082o0 = Float.NaN;
        this.f23084p0 = Float.NaN;
        this.f23086q0 = Float.NaN;
        this.f23092t0 = Float.NaN;
        this.f23094u0 = Float.NaN;
        this.f23095v = false;
        this.f23097w = Float.NaN;
        this.f23099x = Float.NaN;
        this.f23101y = Float.NaN;
        this.f23103z = -1;
    }

    @Override // m3.m
    public final /* synthetic */ void m(q qVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0483  */
    @Override // m3.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Canvas canvas, Path path) {
        boolean z5;
        boolean z6;
        boolean z7;
        float f6;
        boolean z8;
        boolean z9;
        float f7;
        float f8;
        float f9;
        int i6;
        Bitmap bitmap;
        boolean z10;
        if (canvas != null && this.f23042M > 0 && this.f23043N > 0) {
            x xVar = this.f23069i;
            boolean z11 = false;
            if (xVar != null && xVar.c() && this.f23071j > 0 && this.f23073k > 0 && this.f23081o > 0.001f) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (this.f23100x0 && Math.min(this.f23042M, this.f23043N) <= 280) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5 == this.f23095v && (!z5 || (this.f23077m == this.f23097w && this.f23079n == this.f23099x && this.f23081o == this.f23101y && this.f23083p == this.f23103z))) {
                z7 = true;
            } else {
                z7 = false;
            }
            Bitmap bitmap2 = this.f23028C;
            if (bitmap2 != null && !bitmap2.isRecycled() && !this.f23102y0 && !this.f23062d && z7 && (!z6 ? !(this.f23048S != this.f23080n0 || this.f23049T != this.f23082o0) : !(Math.abs(this.f23048S - this.f23080n0) >= 0.5f || Math.abs(this.f23049T - this.f23082o0) >= 0.5f)) && this.f23050U == this.f23084p0 && this.f23051V == this.f23086q0 && this.f23088r0 == this.f23092t0 && this.f23090s0 == this.f23094u0 && z6 == this.f23096v0) {
                t(canvas);
                return;
            }
            C1956d b2 = C1956d.b();
            x xVar2 = this.f23058b;
            if (xVar2 == null) {
                if (this.f23060c == null) {
                    this.f23060c = new x();
                }
                xVar2 = this.f23060c;
            }
            if (b2.c()) {
                b2.d();
                if (xVar2 == this.f23060c) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z8 ? !xVar2.c() : !(!this.f23062d && xVar2.c())) {
                    Bitmap bitmap3 = this.f23033E0;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        xVar2.e(this.f23033E0);
                        this.f23062d = false;
                    }
                } else if (!z8 && xVar2.c()) {
                    this.f23062d = false;
                }
                if (f22998I0 == 0 || !((EGLContext) b2.f22833m).equals(f22997H0)) {
                    u((EGLContext) b2.f22833m);
                }
                if (this.e == 0) {
                    float p5 = p(this.f23042M, this.f23043N);
                    int d6 = Up.d(16, this.f23042M, p5);
                    int d7 = Up.d(16, this.f23043N, p5);
                    this.g = d6;
                    this.f23067h = d7;
                    this.f23040K.set(0, 0, this.f23042M, this.f23043N);
                    this.f23039J.set(0, 0, d6, d7);
                    B(this.f23042M * 0.5f, this.f23043N * 0.5f);
                    z(d6, d7);
                }
                ByteBuffer w5 = w(this.g * this.f23067h * 4);
                Bitmap bitmap4 = this.f23028C;
                if (bitmap4 == null || bitmap4.isRecycled() || this.f23028C.getWidth() != this.g || this.f23028C.getHeight() != this.f23067h) {
                    Bitmap bitmap5 = this.f23028C;
                    if (bitmap5 != null && !bitmap5.isRecycled()) {
                        this.f23028C.recycle();
                    }
                    this.f23028C = Bitmap.createBitmap(this.g, this.f23067h, Bitmap.Config.ARGB_8888);
                }
                if (f22998I0 != 0 && this.e != 0 && xVar2 != null && xVar2.c()) {
                    if (this.f23102y0) {
                        y();
                    }
                    EGLContext eGLContext = (EGLContext) b2.f22833m;
                    if (eGLContext == null || !eGLContext.equals(j1)) {
                        GLES20.glDisable(2929);
                        GLES20.glDisable(2884);
                        GLES20.glDisable(3042);
                        GLES20.glDisable(3024);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        j1 = eGLContext;
                    }
                    if (z5 && this.f23093u != null) {
                        if (f23016b1 == 0) {
                            int q5 = q("attribute vec2 aPos;\nattribute vec2 aUv;\nvarying vec2 vUv;\nvoid main() {\n  vUv = aUv;\n  gl_Position = vec4(aPos, 0.0, 1.0);\n}\n", "precision mediump float;\nuniform sampler2D uTex;\nuniform float uAlpha;\nuniform float uClipOutside;\nvarying vec2 vUv;\nvoid main() {\n  if (uClipOutside > 0.5 && (vUv.x < 0.0 || vUv.x > 1.0 || vUv.y < 0.0 || vUv.y > 1.0)) {\n    gl_FragColor = vec4(0.0);\n    return;\n  }\n  gl_FragColor = texture2D(uTex, vUv) * uAlpha;\n}\n");
                            if (q5 != 0) {
                                f23016b1 = q5;
                                f23017c1 = GLES20.glGetAttribLocation(q5, "aPos");
                                f23018d1 = GLES20.glGetAttribLocation(q5, "aUv");
                                f23019e1 = GLES20.glGetUniformLocation(q5, "uTex");
                                f23020f1 = GLES20.glGetUniformLocation(q5, "uAlpha");
                                f23021g1 = GLES20.glGetUniformLocation(q5, "uClipOutside");
                            }
                        }
                        f7 = Math.max(this.f23075l, Math.abs(this.f23070i0) + this.f23072j0 + 12.0f);
                        float f10 = this.f23042M;
                        float f11 = 2.0f * f7;
                        f8 = f10 + f11;
                        f9 = this.f23043N + f11;
                        float min = Math.min(0.6f, Math.max(this.g / Math.max(1.0f, f10), 0.5f));
                        int d8 = Up.d(16, f8, min);
                        int d9 = Up.d(16, f9, min);
                        f6 = 0.5f;
                        if (d8 > 768 || d9 > 384) {
                            float f12 = d8;
                            float f13 = d9;
                            float min2 = Math.min(768.0f / f12, 384.0f / f13);
                            int d10 = Up.d(16, f12, min2);
                            d9 = Up.d(16, f13, min2);
                            d8 = d10;
                        }
                        if (this.f23085q == 0 || this.f23087r == 0 || this.f23089s != d8 || this.f23091t != d9) {
                            r();
                            int[] iArr = new int[1];
                            GLES20.glGenFramebuffers(1, iArr, 0);
                            this.f23085q = iArr[0];
                            int[] iArr2 = new int[1];
                            GLES20.glGenTextures(1, iArr2, 0);
                            int i7 = iArr2[0];
                            this.f23087r = i7;
                            GLES20.glBindTexture(3553, i7);
                            GLES20.glTexImage2D(3553, 0, 6408, d8, d9, 0, 6408, 5121, null);
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10242, 33071);
                            GLES20.glTexParameteri(3553, 10243, 33071);
                            GLES20.glBindTexture(3553, 0);
                            GLES20.glBindFramebuffer(36160, this.f23085q);
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f23087r, 0);
                            int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                            GLES20.glBindFramebuffer(36160, 0);
                            if (glCheckFramebufferStatus != 36053) {
                                Integer.toHexString(glCheckFramebufferStatus);
                                r();
                            } else {
                                this.f23089s = d8;
                                this.f23091t = d9;
                            }
                        }
                        int i8 = this.f23085q;
                        if (i8 != 0 && this.f23087r != 0) {
                            GLES20.glBindFramebuffer(36160, i8);
                            GLES20.glViewport(0, 0, this.f23089s, this.f23091t);
                            int i9 = f23016b1;
                            if (f23022i1 != i9) {
                                GLES20.glUseProgram(i9);
                                f23022i1 = i9;
                            }
                            GLES20.glUniform1i(f23019e1, 0);
                            xVar2.a();
                            GLES20.glUniform1f(f23020f1, 1.0f);
                            GLES20.glUniform1f(f23021g1, 0.0f);
                            float f14 = this.f23048S;
                            float f15 = this.f23046Q;
                            float f16 = this.f23049T;
                            float f17 = this.f23047R;
                            x((f14 - f7) * f15, (f16 - f7) * f17, (f14 + this.f23042M + f7) * f15, (f16 + this.f23043N + f7) * f17);
                            GLES20.glEnableVertexAttribArray(f23017c1);
                            GLES20.glVertexAttribPointer(f23017c1, 2, 5126, false, 0, (Buffer) this.f23024A);
                            GLES20.glEnableVertexAttribArray(f23018d1);
                            GLES20.glVertexAttribPointer(f23018d1, 2, 5126, false, 0, (Buffer) this.f23093u);
                            GLES20.glDrawArrays(5, 0, 4);
                            float f18 = 1.0f / this.f23071j;
                            float f19 = 1.0f / this.f23073k;
                            float f20 = this.f23048S - this.f23077m;
                            float f21 = this.f23049T - this.f23079n;
                            this.f23069i.a();
                            GLES20.glEnable(3042);
                            GLES20.glBlendFunc(1, 771);
                            GLES20.glUniform1f(f23020f1, this.f23081o);
                            GLES20.glUniform1f(f23021g1, 1.0f);
                            x((f20 - f7) * f18, (f21 - f7) * f19, (f20 + this.f23042M + f7) * f18, (f21 + this.f23043N + f7) * f19);
                            GLES20.glVertexAttribPointer(f23018d1, 2, 5126, false, 0, (Buffer) this.f23093u);
                            GLES20.glDrawArrays(5, 0, 4);
                            GLES20.glDisable(3042);
                            GLES20.glDisableVertexAttribArray(f23017c1);
                            GLES20.glDisableVertexAttribArray(f23018d1);
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        GLES20.glBindFramebuffer(36160, this.e);
                        GLES20.glViewport(0, 0, this.g, this.f23067h);
                        GLES20.glClear(16384);
                        i6 = f22998I0;
                        if (f23022i1 != i6) {
                            GLES20.glUseProgram(i6);
                            f23022i1 = i6;
                        }
                        if (!z9) {
                            GLES20.glActiveTexture(33984);
                            GLES20.glBindTexture(3553, this.f23087r);
                            h1 = 0;
                            C(z6);
                            float max = 1.0f / Math.max(1.0f, f8);
                            float max2 = 1.0f / Math.max(1.0f, f9);
                            GLES20.glUniform2f(f23003N0, max, max2);
                            GLES20.glUniform2f(f23005P0, this.f23042M * max, this.f23043N * max2);
                            GLES20.glUniform2f(f23004O0, max * f7, f7 * max2);
                            int i10 = f23006Q0;
                            if (i10 >= 0) {
                                GLES20.glUniform2f(i10, 0.0f, 0.0f);
                            }
                            int i11 = f23007R0;
                            if (i11 >= 0) {
                                GLES20.glUniform2f(i11, 0.0f, 0.0f);
                            }
                            h1 = 0;
                        } else {
                            xVar2.a();
                            C(z6);
                            GLES20.glUniform2f(f23005P0, this.f23042M * this.f23088r0 * this.f23046Q, this.f23043N * this.f23090s0 * this.f23047R);
                            GLES20.glUniform2f(f23004O0, this.f23048S * this.f23046Q, this.f23049T * this.f23047R);
                            int i12 = f23006Q0;
                            if (i12 >= 0) {
                                float f22 = this.f23042M * this.f23088r0;
                                GLES20.glUniform2f(i12, (this.f23050U - 1.0f) * f22 * this.f23046Q, f22 * this.f23051V * this.f23047R);
                            }
                            int i13 = f23007R0;
                            if (i13 >= 0) {
                                float f23 = this.f23043N * this.f23090s0;
                                GLES20.glUniform2f(i13, (-f23) * this.f23051V * this.f23046Q, (this.f23050U - 1.0f) * f23 * this.f23047R);
                            }
                        }
                        GLES20.glEnableVertexAttribArray(f22999J0);
                        GLES20.glVertexAttribPointer(f22999J0, 2, 5126, false, 0, (Buffer) this.f23024A);
                        GLES20.glEnableVertexAttribArray(f23000K0);
                        GLES20.glVertexAttribPointer(f23000K0, 2, 5126, false, 0, (Buffer) this.f23026B);
                        GLES20.glDrawArrays(5, 0, 4);
                        GLES20.glDisableVertexAttribArray(f22999J0);
                        GLES20.glDisableVertexAttribArray(f23000K0);
                        bitmap = this.f23028C;
                        if (bitmap == null && !bitmap.isRecycled()) {
                            w5.position(0);
                            GLES20.glReadPixels(0, 0, this.g, this.f23067h, 6408, 5121, w5);
                            w5.position(0);
                            this.f23028C.copyPixelsFromBuffer(w5);
                            t(canvas);
                            this.f23080n0 = this.f23048S;
                            this.f23082o0 = this.f23049T;
                            this.f23084p0 = this.f23050U;
                            this.f23086q0 = this.f23051V;
                            this.f23092t0 = this.f23088r0;
                            this.f23094u0 = this.f23090s0;
                            this.f23096v0 = z6;
                            this.f23095v = z5;
                            this.f23097w = this.f23077m;
                            this.f23099x = this.f23079n;
                            this.f23101y = this.f23081o;
                            this.f23103z = this.f23083p;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                        z11 = z10;
                        if (!z11) {
                            if (this.f23102y0) {
                                y();
                            }
                            float f24 = this.f0;
                            Paint paint = this.f23041L;
                            if (f24 <= f6) {
                                canvas.drawRect(0.0f, 0.0f, this.f23042M, this.f23043N, paint);
                                return;
                            } else {
                                canvas.drawRoundRect(0.0f, 0.0f, this.f23042M, this.f23043N, f24, f24, paint);
                                return;
                            }
                        }
                        return;
                    }
                    f6 = 0.5f;
                    z9 = false;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                    GLES20.glBindFramebuffer(36160, this.e);
                    GLES20.glViewport(0, 0, this.g, this.f23067h);
                    GLES20.glClear(16384);
                    i6 = f22998I0;
                    if (f23022i1 != i6) {
                    }
                    if (!z9) {
                    }
                    GLES20.glEnableVertexAttribArray(f22999J0);
                    GLES20.glVertexAttribPointer(f22999J0, 2, 5126, false, 0, (Buffer) this.f23024A);
                    GLES20.glEnableVertexAttribArray(f23000K0);
                    GLES20.glVertexAttribPointer(f23000K0, 2, 5126, false, 0, (Buffer) this.f23026B);
                    GLES20.glDrawArrays(5, 0, 4);
                    GLES20.glDisableVertexAttribArray(f22999J0);
                    GLES20.glDisableVertexAttribArray(f23000K0);
                    bitmap = this.f23028C;
                    if (bitmap == null) {
                    }
                    z10 = false;
                    GLES20.glBindFramebuffer(36160, 0);
                    z11 = z10;
                    if (!z11) {
                    }
                }
            }
            f6 = 0.5f;
            if (!z11) {
            }
        }
    }

    @Override // m3.m
    public final void o(int i6) {
        if (this.f23104z0 == i6) {
            return;
        }
        this.f23104z0 = i6;
        int i7 = (i6 >>> 24) & 255;
        if (i7 == 0) {
            this.f23025A0 = 0.0f;
            this.f23027B0 = 0.0f;
            this.f23029C0 = 0.0f;
            this.f23031D0 = 0.0f;
        } else {
            this.f23025A0 = ((i6 >>> 16) & 255) / 255.0f;
            this.f23027B0 = ((i6 >>> 8) & 255) / 255.0f;
            this.f23029C0 = (i6 & 255) / 255.0f;
            this.f23031D0 = i7 / 255.0f;
        }
        this.f23102y0 = true;
        this.f23080n0 = Float.NaN;
    }

    public final void r() {
        int i6 = this.f23087r;
        if (i6 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i6}, 0);
            this.f23087r = 0;
        }
        int i7 = this.f23085q;
        if (i7 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
            this.f23085q = 0;
        }
        this.f23089s = 0;
        this.f23091t = 0;
    }

    public final void s() {
        r();
        int i6 = this.f23065f;
        if (i6 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i6}, 0);
            this.f23065f = 0;
        }
        int i7 = this.e;
        if (i7 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i7}, 0);
            this.e = 0;
        }
    }

    public final void t(Canvas canvas) {
        Bitmap bitmap = this.f23028C;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.f0 <= 0.5f) {
                canvas.drawBitmap(this.f23028C, this.f23039J, this.f23040K, this.f23036G);
                return;
            }
            BitmapShader bitmapShader = this.f23032E;
            Paint paint = this.f23037H;
            if (bitmapShader == null || this.f23030D != this.f23028C) {
                this.f23030D = this.f23028C;
                Bitmap bitmap2 = this.f23028C;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader2 = new BitmapShader(bitmap2, tileMode, tileMode);
                this.f23032E = bitmapShader2;
                paint.setShader(bitmapShader2);
            }
            Matrix matrix = this.f23034F;
            matrix.setScale(this.f23042M / Math.max(1.0f, this.g), this.f23043N / Math.max(1.0f, this.f23067h));
            this.f23032E.setLocalMatrix(matrix);
            if (this.f0 >= Math.min(this.f23063d0, this.f23064e0) * 0.98f) {
                float f6 = this.f23042M;
                float f7 = this.f23043N;
                float f8 = this.f0;
                canvas.drawRoundRect(0.0f, 0.0f, f6, f7, f8, f8, paint);
                return;
            }
            canvas.drawPath(this.f23038I, paint);
        }
    }

    public final void x(float f6, float f7, float f8, float f9) {
        FloatBuffer floatBuffer = this.f23093u;
        if (floatBuffer == null) {
            return;
        }
        floatBuffer.put(0, f6);
        this.f23093u.put(1, f7);
        this.f23093u.put(2, f6);
        this.f23093u.put(3, f9);
        this.f23093u.put(4, f8);
        this.f23093u.put(5, f7);
        this.f23093u.put(6, f8);
        this.f23093u.put(7, f9);
        this.f23093u.position(0);
    }

    public final void y() {
        float f6 = this.f23042M;
        float f7 = this.f23043N;
        float f8 = f6 * 0.5f;
        float f9 = f7 * 0.5f;
        float min = Math.min(f6, f7);
        float min2 = Math.min(f8, f9);
        float f10 = this.f23052W;
        if (f10 < 0.0f) {
            f10 = C1555b0.h(null);
        }
        float min3 = Math.min(Math.max(0.0f, f10), min2);
        float min4 = Math.min(min3 * 1.5f, min2);
        float max = Math.max(0.001f, this.f23053X * min2);
        float f11 = -((0.7f * max) + (this.f23054Y * min));
        double d6 = (this.f23059b0 * 3.141592653589793d) / 180.0d;
        float max2 = Math.max(1.5f, this.f23061c0);
        this.f23063d0 = f8;
        this.f23064e0 = f9;
        this.f0 = min3;
        this.f23066g0 = min4;
        this.f23068h0 = 1.0f / max;
        this.f23070i0 = f11;
        this.f23072j0 = this.f23057a0 * 14.0f;
        this.f23074k0 = (float) Math.cos(d6);
        this.f23076l0 = (float) Math.sin(d6);
        this.f23078m0 = max2 * 0.5f;
        this.f23046Q = 1.0f / Math.max(1.0f, this.f23044O);
        this.f23047R = 1.0f / Math.max(1.0f, this.f23045P);
        Path path = this.f23038I;
        path.reset();
        if (min3 > 0.5f && min3 < min2 * 0.98f) {
            w.b(path, 0.0f, 0.0f, f6, f7, min3, min3);
        }
    }

    public final void z(int i6, int i7) {
        s();
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.e = iArr[0];
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i8 = iArr2[0];
        this.f23065f = i8;
        GLES20.glBindTexture(3553, i8);
        GLES20.glTexImage2D(3553, 0, 6408, i6, i7, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, this.e);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f23065f, 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        GLES20.glBindFramebuffer(36160, 0);
        if (glCheckFramebufferStatus != 36053) {
            Integer.toHexString(glCheckFramebufferStatus);
            s();
        }
    }
}
