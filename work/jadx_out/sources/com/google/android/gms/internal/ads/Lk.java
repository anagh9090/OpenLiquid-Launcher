package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Handler;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Lk implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f9218q = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: k, reason: collision with root package name */
    public final Handler f9219k;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f9220l = new int[1];

    /* renamed from: m, reason: collision with root package name */
    public EGLDisplay f9221m;

    /* renamed from: n, reason: collision with root package name */
    public EGLContext f9222n;

    /* renamed from: o, reason: collision with root package name */
    public EGLSurface f9223o;

    /* renamed from: p, reason: collision with root package name */
    public SurfaceTexture f9224p;

    public Lk(Handler handler) {
        this.f9219k = handler;
    }

    public final void a(int i6) {
        boolean z5;
        boolean z6;
        int[] iArr;
        boolean z7;
        int[] iArr2;
        EGLSurface eglCreatePbufferSurface;
        boolean z8;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        if (eglGetDisplay != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.o("eglGetDisplay failed", z5);
        int[] iArr3 = new int[2];
        K.o("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr3, 0, iArr3, 1));
        this.f9221m = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr4 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, f9218q, 0, eGLConfigArr, 0, 1, iArr4, 0);
        if (eglChooseConfig && iArr4[0] > 0 && eGLConfigArr[0] != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.o(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr4[0]), eGLConfigArr[0]), z6);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLDisplay eGLDisplay = this.f9221m;
        if (i6 == 0) {
            iArr = new int[]{12440, 2, 12344};
        } else {
            iArr = new int[]{12440, 2, 12992, 1, 12344};
        }
        EGLContext eglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
        if (eglCreateContext != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        K.o("eglCreateContext failed", z7);
        this.f9222n = eglCreateContext;
        EGLDisplay eGLDisplay2 = this.f9221m;
        if (i6 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            if (i6 == 2) {
                iArr2 = new int[]{12375, 1, 12374, 1, 12992, 1, 12344};
            } else {
                iArr2 = new int[]{12375, 1, 12374, 1, 12344};
            }
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfig, iArr2, 0);
            if (eglCreatePbufferSurface != null) {
                z8 = true;
            } else {
                z8 = false;
            }
            K.o("eglCreatePbufferSurface failed", z8);
        }
        K.o("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay2, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        this.f9223o = eglCreatePbufferSurface;
        int[] iArr5 = this.f9220l;
        GLES20.glGenTextures(1, iArr5, 0);
        StringBuilder sb = new StringBuilder();
        boolean z9 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z9) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x".concat(String.valueOf(Integer.toHexString(glGetError)));
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z9 = true;
        }
        if (!z9) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(iArr5[0]);
            this.f9224p = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(this);
            return;
        }
        throw new Exception(sb.toString());
    }

    public final void b() {
        this.f9219k.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f9224p;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f9220l, 0);
            }
            EGLDisplay eGLDisplay = this.f9221m;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f9221m;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f9223o;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f9221m, this.f9223o);
            }
            EGLContext eGLContext = this.f9222n;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f9221m, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f9221m;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f9221m);
            }
            this.f9221m = null;
            this.f9222n = null;
            this.f9223o = null;
            this.f9224p = null;
        } catch (Throwable th) {
            EGLDisplay eGLDisplay4 = this.f9221m;
            if (eGLDisplay4 != null && !eGLDisplay4.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay5 = this.f9221m;
                EGLSurface eGLSurface3 = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay5, eGLSurface3, eGLSurface3, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface4 = this.f9223o;
            if (eGLSurface4 != null && !eGLSurface4.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f9221m, this.f9223o);
            }
            EGLContext eGLContext2 = this.f9222n;
            if (eGLContext2 != null) {
                EGL14.eglDestroyContext(this.f9221m, eGLContext2);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay6 = this.f9221m;
            if (eGLDisplay6 != null && !eGLDisplay6.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f9221m);
            }
            this.f9221m = null;
            this.f9222n = null;
            this.f9223o = null;
            this.f9224p = null;
            throw th;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f9219k.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f9224p;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
