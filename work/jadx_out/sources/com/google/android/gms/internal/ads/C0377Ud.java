package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.HandlerThread;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.google.android.gms.internal.ads.Ud, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0377Ud extends Thread implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: L, reason: collision with root package name */
    public static final float[] f10412L = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};

    /* renamed from: A, reason: collision with root package name */
    public int f10413A;

    /* renamed from: B, reason: collision with root package name */
    public int f10414B;

    /* renamed from: C, reason: collision with root package name */
    public final FloatBuffer f10415C;

    /* renamed from: D, reason: collision with root package name */
    public final CountDownLatch f10416D;

    /* renamed from: E, reason: collision with root package name */
    public final Object f10417E;

    /* renamed from: F, reason: collision with root package name */
    public EGL10 f10418F;

    /* renamed from: G, reason: collision with root package name */
    public EGLDisplay f10419G;

    /* renamed from: H, reason: collision with root package name */
    public EGLContext f10420H;

    /* renamed from: I, reason: collision with root package name */
    public EGLSurface f10421I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f10422J;

    /* renamed from: K, reason: collision with root package name */
    public volatile boolean f10423K;

    /* renamed from: k, reason: collision with root package name */
    public final C0371Td f10424k;

    /* renamed from: l, reason: collision with root package name */
    public final float[] f10425l;

    /* renamed from: m, reason: collision with root package name */
    public final float[] f10426m;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f10427n;

    /* renamed from: o, reason: collision with root package name */
    public final float[] f10428o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f10429p;

    /* renamed from: q, reason: collision with root package name */
    public final float[] f10430q;

    /* renamed from: r, reason: collision with root package name */
    public final float[] f10431r;

    /* renamed from: s, reason: collision with root package name */
    public float f10432s;

    /* renamed from: t, reason: collision with root package name */
    public float f10433t;

    /* renamed from: u, reason: collision with root package name */
    public float f10434u;

    /* renamed from: v, reason: collision with root package name */
    public int f10435v;

    /* renamed from: w, reason: collision with root package name */
    public int f10436w;

    /* renamed from: x, reason: collision with root package name */
    public SurfaceTexture f10437x;

    /* renamed from: y, reason: collision with root package name */
    public SurfaceTexture f10438y;

    /* renamed from: z, reason: collision with root package name */
    public int f10439z;

    public C0377Ud(Context context) {
        super("SphericalVideoProcessor");
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f10415C = asFloatBuffer;
        asFloatBuffer.put(f10412L).position(0);
        this.f10425l = new float[9];
        this.f10426m = new float[9];
        this.f10427n = new float[9];
        this.f10428o = new float[9];
        this.f10429p = new float[9];
        this.f10430q = new float[9];
        this.f10431r = new float[9];
        this.f10432s = Float.NaN;
        C0371Td c0371Td = new C0371Td(context);
        this.f10424k = c0371Td;
        c0371Td.f10315h = this;
        this.f10416D = new CountDownLatch(1);
        this.f10417E = new Object();
    }

    public static final void f(float[] fArr, float[] fArr2, float[] fArr3) {
        float f6 = fArr2[0] * fArr3[0];
        float f7 = fArr2[1];
        float f8 = fArr3[3];
        float f9 = fArr2[2];
        float f10 = fArr3[6];
        fArr[0] = f6 + (f7 * f8) + (f9 * f10);
        float f11 = fArr2[0];
        float f12 = fArr3[1] * f11;
        float f13 = fArr3[4];
        float f14 = fArr3[7];
        fArr[1] = f12 + (f7 * f13) + (f9 * f14);
        float f15 = f11 * fArr3[2];
        float f16 = fArr2[1];
        float f17 = fArr3[5];
        float f18 = fArr3[8];
        fArr[2] = f15 + (f16 * f17) + (f9 * f18);
        float f19 = fArr2[3];
        float f20 = fArr3[0];
        float f21 = fArr2[4];
        float f22 = fArr2[5];
        fArr[3] = (f19 * f20) + (f8 * f21) + (f22 * f10);
        float f23 = fArr2[3];
        float f24 = fArr3[1];
        fArr[4] = (f23 * f24) + (f21 * f13) + (f22 * f14);
        float f25 = fArr3[2];
        fArr[5] = (f23 * f25) + (fArr2[4] * f17) + (f22 * f18);
        float f26 = fArr2[6] * f20;
        float f27 = fArr2[7];
        float f28 = fArr3[3] * f27;
        float f29 = fArr2[8];
        fArr[6] = f26 + f28 + (f10 * f29);
        float f30 = fArr2[6];
        float f31 = f14 * f29;
        fArr[7] = f31 + (f27 * fArr3[4]) + (f24 * f30);
        fArr[8] = (f30 * f25) + (fArr2[7] * fArr3[5]) + (f29 * f18);
    }

    public static final void g(float f6, float[] fArr) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d6 = f6;
        fArr[4] = (float) Math.cos(d6);
        fArr[5] = (float) (-Math.sin(d6));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d6);
        fArr[8] = (float) Math.cos(d6);
    }

    public static final void h(float f6, float[] fArr) {
        double d6 = f6;
        fArr[0] = (float) Math.cos(d6);
        fArr[1] = (float) (-Math.sin(d6));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d6);
        fArr[4] = (float) Math.cos(d6);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    public static final int i(int i6, String str) {
        int glCreateShader = GLES20.glCreateShader(i6);
        GLES20.glGetError();
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glGetError();
            GLES20.glCompileShader(glCreateShader);
            GLES20.glGetError();
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            GLES20.glGetError();
            if (iArr[0] == 0) {
                GLES20.glGetShaderInfoLog(glCreateShader);
                GLES20.glDeleteShader(glCreateShader);
                GLES20.glGetError();
                return 0;
            }
        }
        return glCreateShader;
    }

    public final void a() {
        synchronized (this.f10417E) {
            this.f10417E.notifyAll();
        }
    }

    public final void b(int i6, int i7) {
        synchronized (this.f10417E) {
            this.f10436w = i6;
            this.f10435v = i7;
            this.f10422J = true;
            this.f10417E.notifyAll();
        }
    }

    public final void c() {
        synchronized (this.f10417E) {
            this.f10423K = true;
            this.f10438y = null;
            this.f10417E.notifyAll();
        }
    }

    public final void d(float f6, float f7) {
        int i6 = this.f10436w;
        int i7 = this.f10435v;
        if (i6 <= i7) {
            i6 = i7;
        }
        float f8 = i6;
        this.f10433t -= (f6 * 1.7453293f) / f8;
        float f9 = this.f10434u - ((f7 * 1.7453293f) / f8);
        this.f10434u = f9;
        if (f9 < -1.5707964f) {
            this.f10434u = -1.5707964f;
            f9 = -1.5707964f;
        }
        if (f9 > 1.5707964f) {
            this.f10434u = 1.5707964f;
        }
    }

    public final void e() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f10421I;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            this.f10418F.eglMakeCurrent(this.f10419G, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.f10418F.eglDestroySurface(this.f10419G, this.f10421I);
            this.f10421I = null;
        }
        EGLContext eGLContext = this.f10420H;
        if (eGLContext != null) {
            this.f10418F.eglDestroyContext(this.f10419G, eGLContext);
            this.f10420H = null;
        }
        EGLDisplay eGLDisplay = this.f10419G;
        if (eGLDisplay != null) {
            this.f10418F.eglTerminate(eGLDisplay);
            this.f10419G = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f10414B++;
        synchronized (this.f10417E) {
            this.f10417E.notifyAll();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0197 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b0  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EGLConfig eGLConfig;
        boolean z5;
        C1161r7 c1161r7;
        B1.r rVar;
        String str;
        int i6;
        String str2;
        int glCreateProgram;
        char c6 = 2;
        int i7 = 3;
        if (this.f10438y != null) {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f10418F = egl10;
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f10419G = eglGetDisplay;
            if (eglGetDisplay != EGL10.EGL_NO_DISPLAY) {
                if (this.f10418F.eglInitialize(eglGetDisplay, new int[2])) {
                    int[] iArr = new int[1];
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    if (!this.f10418F.eglChooseConfig(this.f10419G, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) || iArr[0] <= 0) {
                        eGLConfig = null;
                    } else {
                        eGLConfig = eGLConfigArr[0];
                    }
                    if (eGLConfig != null) {
                        EGL10 egl102 = this.f10418F;
                        EGLDisplay eGLDisplay = this.f10419G;
                        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                        EGLContext eglCreateContext = egl102.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                        this.f10420H = eglCreateContext;
                        if (eglCreateContext != null && eglCreateContext != eGLContext) {
                            EGLSurface eglCreateWindowSurface = this.f10418F.eglCreateWindowSurface(this.f10419G, eGLConfig, this.f10438y, null);
                            this.f10421I = eglCreateWindowSurface;
                            if (eglCreateWindowSurface != null && eglCreateWindowSurface != EGL10.EGL_NO_SURFACE && this.f10418F.eglMakeCurrent(this.f10419G, eglCreateWindowSurface, eglCreateWindowSurface, this.f10420H)) {
                                z5 = true;
                                c1161r7 = AbstractC1293u7.f14559a1;
                                rVar = B1.r.f441d;
                                if (((String) rVar.f444c.a(c1161r7)).equals(c1161r7.h())) {
                                    str = (String) rVar.f444c.a(c1161r7);
                                } else {
                                    str = "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}";
                                }
                                i6 = i(35633, str);
                                if (i6 != 0) {
                                    C1161r7 c1161r72 = AbstractC1293u7.f14566b1;
                                    if (!((String) rVar.f444c.a(c1161r72)).equals(c1161r72.h())) {
                                        str2 = (String) rVar.f444c.a(c1161r72);
                                    } else {
                                        str2 = "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}";
                                    }
                                    int i8 = i(35632, str2);
                                    if (i8 != 0) {
                                        glCreateProgram = GLES20.glCreateProgram();
                                        GLES20.glGetError();
                                        if (glCreateProgram != 0) {
                                            GLES20.glAttachShader(glCreateProgram, i6);
                                            GLES20.glGetError();
                                            GLES20.glAttachShader(glCreateProgram, i8);
                                            GLES20.glGetError();
                                            GLES20.glLinkProgram(glCreateProgram);
                                            GLES20.glGetError();
                                            int[] iArr2 = new int[1];
                                            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
                                            GLES20.glGetError();
                                            if (iArr2[0] != 1) {
                                                GLES20.glGetProgramInfoLog(glCreateProgram);
                                                GLES20.glDeleteProgram(glCreateProgram);
                                                GLES20.glGetError();
                                            } else {
                                                GLES20.glValidateProgram(glCreateProgram);
                                                GLES20.glGetError();
                                            }
                                        }
                                        this.f10439z = glCreateProgram;
                                        GLES20.glUseProgram(glCreateProgram);
                                        GLES20.glGetError();
                                        int glGetAttribLocation = GLES20.glGetAttribLocation(this.f10439z, "aPosition");
                                        GLES20.glVertexAttribPointer(glGetAttribLocation, 3, 5126, false, 12, (Buffer) this.f10415C);
                                        GLES20.glGetError();
                                        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
                                        GLES20.glGetError();
                                        int[] iArr3 = new int[1];
                                        GLES20.glGenTextures(1, iArr3, 0);
                                        GLES20.glGetError();
                                        int i9 = iArr3[0];
                                        GLES20.glBindTexture(36197, i9);
                                        GLES20.glGetError();
                                        GLES20.glTexParameteri(36197, 10240, 9729);
                                        GLES20.glGetError();
                                        GLES20.glTexParameteri(36197, 10241, 9729);
                                        GLES20.glGetError();
                                        GLES20.glTexParameteri(36197, 10242, 33071);
                                        GLES20.glGetError();
                                        GLES20.glTexParameteri(36197, 10243, 33071);
                                        GLES20.glGetError();
                                        int glGetUniformLocation = GLES20.glGetUniformLocation(this.f10439z, "uVMat");
                                        this.f10413A = glGetUniformLocation;
                                        GLES20.glUniformMatrix3fv(glGetUniformLocation, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
                                        int i10 = this.f10439z;
                                        if (!z5 && i10 != 0) {
                                            SurfaceTexture surfaceTexture = new SurfaceTexture(i9);
                                            this.f10437x = surfaceTexture;
                                            surfaceTexture.setOnFrameAvailableListener(this);
                                            this.f10416D.countDown();
                                            C0371Td c0371Td = this.f10424k;
                                            if (c0371Td.g == null) {
                                                SensorManager sensorManager = c0371Td.f10310a;
                                                Sensor defaultSensor = sensorManager.getDefaultSensor(11);
                                                if (defaultSensor == null) {
                                                    E1.k.e("No Sensor of TYPE_ROTATION_VECTOR");
                                                } else {
                                                    HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
                                                    handlerThread.start();
                                                    Xs xs = new Xs(handlerThread.getLooper(), 0);
                                                    c0371Td.g = xs;
                                                    if (!sensorManager.registerListener(c0371Td, defaultSensor, 0, xs)) {
                                                        E1.k.e("SensorManager.registerListener failed.");
                                                        c0371Td.b();
                                                    }
                                                }
                                            }
                                            try {
                                                try {
                                                    this.f10422J = true;
                                                    while (!this.f10423K) {
                                                        while (this.f10414B > 0) {
                                                            this.f10437x.updateTexImage();
                                                            this.f10414B--;
                                                        }
                                                        if (this.f10424k.c(this.f10425l)) {
                                                            if (Float.isNaN(this.f10432s)) {
                                                                float[] fArr = this.f10425l;
                                                                float[] fArr2 = new float[i7];
                                                                // fill-array-data instruction
                                                                fArr2[0] = 0.0f;
                                                                fArr2[1] = 1.0f;
                                                                fArr2[2] = 0.0f;
                                                                float f6 = fArr[0];
                                                                float f7 = fArr2[0];
                                                                float f8 = fArr[1];
                                                                float f9 = fArr2[1];
                                                                float f10 = (fArr[c6] * 0.0f) + (f6 * f7) + (f8 * f9);
                                                                float f11 = (fArr[5] * 0.0f) + (fArr[i7] * f7) + (fArr[4] * f9);
                                                                float f12 = (fArr[8] * 0.0f) + (fArr[6] * f7) + (fArr[7] * f9);
                                                                float[] fArr3 = new float[i7];
                                                                fArr3[0] = f10;
                                                                fArr3[1] = f11;
                                                                fArr3[c6] = f12;
                                                                this.f10432s = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                                                            }
                                                            h(this.f10432s + this.f10433t, this.f10430q);
                                                        } else {
                                                            g(-1.5707964f, this.f10425l);
                                                            h(this.f10433t, this.f10430q);
                                                        }
                                                        g(1.5707964f, this.f10426m);
                                                        f(this.f10427n, this.f10430q, this.f10426m);
                                                        f(this.f10428o, this.f10425l, this.f10427n);
                                                        g(this.f10434u, this.f10429p);
                                                        f(this.f10431r, this.f10429p, this.f10428o);
                                                        GLES20.glUniformMatrix3fv(this.f10413A, 1, false, this.f10431r, 0);
                                                        GLES20.glDrawArrays(5, 0, 4);
                                                        GLES20.glGetError();
                                                        GLES20.glFinish();
                                                        this.f10418F.eglSwapBuffers(this.f10419G, this.f10421I);
                                                        if (this.f10422J) {
                                                            GLES20.glViewport(0, 0, this.f10436w, this.f10435v);
                                                            GLES20.glGetError();
                                                            int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.f10439z, "uFOVx");
                                                            int glGetUniformLocation3 = GLES20.glGetUniformLocation(this.f10439z, "uFOVy");
                                                            int i11 = this.f10436w;
                                                            int i12 = this.f10435v;
                                                            if (i11 > i12) {
                                                                GLES20.glUniform1f(glGetUniformLocation2, 0.87266463f);
                                                                GLES20.glUniform1f(glGetUniformLocation3, (this.f10435v * 0.87266463f) / this.f10436w);
                                                            } else {
                                                                GLES20.glUniform1f(glGetUniformLocation2, (i11 * 0.87266463f) / i12);
                                                                GLES20.glUniform1f(glGetUniformLocation3, 0.87266463f);
                                                            }
                                                            this.f10422J = false;
                                                        }
                                                        try {
                                                            synchronized (this.f10417E) {
                                                                try {
                                                                    if (!this.f10423K && !this.f10422J && this.f10414B == 0) {
                                                                        this.f10417E.wait();
                                                                    }
                                                                } catch (Throwable th) {
                                                                    throw th;
                                                                    break;
                                                                }
                                                            }
                                                        } catch (InterruptedException unused) {
                                                        }
                                                        c6 = 2;
                                                        i7 = 3;
                                                    }
                                                } finally {
                                                    this.f10424k.b();
                                                    this.f10437x.setOnFrameAvailableListener(null);
                                                    this.f10437x = null;
                                                    e();
                                                }
                                            } catch (IllegalStateException unused2) {
                                                E1.k.h("SphericalVideoProcessor halted unexpectedly.");
                                                return;
                                            } catch (Throwable th2) {
                                                E1.k.f();
                                                A1.r.f67A.g.i("SphericalVideoProcessor.run.2", th2);
                                                return;
                                            }
                                            return;
                                        }
                                        String concat = "EGL initialization failed: ".concat(String.valueOf(GLUtils.getEGLErrorString(this.f10418F.eglGetError())));
                                        E1.k.e(concat);
                                        A1.r.f67A.g.i("SphericalVideoProcessor.run.1", new Throwable(concat));
                                        e();
                                        this.f10416D.countDown();
                                        return;
                                    }
                                }
                                glCreateProgram = 0;
                                this.f10439z = glCreateProgram;
                                GLES20.glUseProgram(glCreateProgram);
                                GLES20.glGetError();
                                int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.f10439z, "aPosition");
                                GLES20.glVertexAttribPointer(glGetAttribLocation2, 3, 5126, false, 12, (Buffer) this.f10415C);
                                GLES20.glGetError();
                                GLES20.glEnableVertexAttribArray(glGetAttribLocation2);
                                GLES20.glGetError();
                                int[] iArr32 = new int[1];
                                GLES20.glGenTextures(1, iArr32, 0);
                                GLES20.glGetError();
                                int i92 = iArr32[0];
                                GLES20.glBindTexture(36197, i92);
                                GLES20.glGetError();
                                GLES20.glTexParameteri(36197, 10240, 9729);
                                GLES20.glGetError();
                                GLES20.glTexParameteri(36197, 10241, 9729);
                                GLES20.glGetError();
                                GLES20.glTexParameteri(36197, 10242, 33071);
                                GLES20.glGetError();
                                GLES20.glTexParameteri(36197, 10243, 33071);
                                GLES20.glGetError();
                                int glGetUniformLocation4 = GLES20.glGetUniformLocation(this.f10439z, "uVMat");
                                this.f10413A = glGetUniformLocation4;
                                GLES20.glUniformMatrix3fv(glGetUniformLocation4, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
                                int i102 = this.f10439z;
                                if (!z5) {
                                }
                                String concat2 = "EGL initialization failed: ".concat(String.valueOf(GLUtils.getEGLErrorString(this.f10418F.eglGetError())));
                                E1.k.e(concat2);
                                A1.r.f67A.g.i("SphericalVideoProcessor.run.1", new Throwable(concat2));
                                e();
                                this.f10416D.countDown();
                                return;
                            }
                        }
                    }
                }
            }
            z5 = false;
            c1161r7 = AbstractC1293u7.f14559a1;
            rVar = B1.r.f441d;
            if (((String) rVar.f444c.a(c1161r7)).equals(c1161r7.h())) {
            }
            i6 = i(35633, str);
            if (i6 != 0) {
            }
            glCreateProgram = 0;
            this.f10439z = glCreateProgram;
            GLES20.glUseProgram(glCreateProgram);
            GLES20.glGetError();
            int glGetAttribLocation22 = GLES20.glGetAttribLocation(this.f10439z, "aPosition");
            GLES20.glVertexAttribPointer(glGetAttribLocation22, 3, 5126, false, 12, (Buffer) this.f10415C);
            GLES20.glGetError();
            GLES20.glEnableVertexAttribArray(glGetAttribLocation22);
            GLES20.glGetError();
            int[] iArr322 = new int[1];
            GLES20.glGenTextures(1, iArr322, 0);
            GLES20.glGetError();
            int i922 = iArr322[0];
            GLES20.glBindTexture(36197, i922);
            GLES20.glGetError();
            GLES20.glTexParameteri(36197, 10240, 9729);
            GLES20.glGetError();
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glGetError();
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glGetError();
            GLES20.glTexParameteri(36197, 10243, 33071);
            GLES20.glGetError();
            int glGetUniformLocation42 = GLES20.glGetUniformLocation(this.f10439z, "uVMat");
            this.f10413A = glGetUniformLocation42;
            GLES20.glUniformMatrix3fv(glGetUniformLocation42, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
            int i1022 = this.f10439z;
            if (!z5) {
            }
            String concat22 = "EGL initialization failed: ".concat(String.valueOf(GLUtils.getEGLErrorString(this.f10418F.eglGetError())));
            E1.k.e(concat22);
            A1.r.f67A.g.i("SphericalVideoProcessor.run.1", new Throwable(concat22));
            e();
            this.f10416D.countDown();
            return;
        }
        E1.k.e("SphericalVideoProcessor started with no output texture.");
        this.f10416D.countDown();
    }
}
