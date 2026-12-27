package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;

/* renamed from: com.google.android.gms.internal.ads.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0541d extends Surface {

    /* renamed from: n, reason: collision with root package name */
    public static int f11674n;

    /* renamed from: o, reason: collision with root package name */
    public static boolean f11675o;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11676k;

    /* renamed from: l, reason: collision with root package name */
    public final HandlerThreadC0497c f11677l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11678m;

    public /* synthetic */ C0541d(HandlerThreadC0497c handlerThreadC0497c, SurfaceTexture surfaceTexture, boolean z5) {
        super(surfaceTexture);
        this.f11677l = handlerThreadC0497c;
        this.f11676k = z5;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [android.os.HandlerThread, java.lang.Thread, android.os.Handler$Callback, java.lang.Object, com.google.android.gms.internal.ads.c] */
    public static C0541d b(Context context, boolean z5) {
        boolean z6;
        int i6;
        boolean z7 = false;
        if (!z5 || c(context)) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.W(z6);
        ?? handlerThread = new HandlerThread("ExoPlayer:PlaceholderSurface");
        if (z5) {
            i6 = f11674n;
        } else {
            i6 = 0;
        }
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), handlerThread);
        handlerThread.f11534l = handler;
        handlerThread.f11533k = new Lk(handler);
        synchronized (handlerThread) {
            handlerThread.f11534l.obtainMessage(1, i6, 0).sendToTarget();
            while (handlerThread.f11537o == null && handlerThread.f11536n == null && handlerThread.f11535m == null) {
                try {
                    handlerThread.wait();
                } catch (InterruptedException unused) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = handlerThread.f11536n;
        if (runtimeException == null) {
            Error error = handlerThread.f11535m;
            if (error == null) {
                C0541d c0541d = handlerThread.f11537o;
                c0541d.getClass();
                return c0541d;
            }
            throw error;
        }
        throw runtimeException;
    }

    public static synchronized boolean c(Context context) {
        int i6;
        String eglQueryString;
        boolean z5;
        int i7;
        synchronized (C0541d.class) {
            try {
                if (!f11675o) {
                    int i8 = AbstractC1230sp.f14158a;
                    if (i8 >= 24 && ((i8 >= 26 || (!"samsung".equals(AbstractC1230sp.f14160c) && !"XT1650".equals(AbstractC1230sp.f14161d))) && ((i8 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains("EGL_EXT_protected_content")))) {
                        String eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                        if (eglQueryString2 != null && eglQueryString2.contains("EGL_KHR_surfaceless_context")) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            i7 = 1;
                        } else {
                            i7 = 2;
                        }
                        f11674n = i7;
                        f11675o = true;
                    }
                    i7 = 0;
                    f11674n = i7;
                    f11675o = true;
                }
                i6 = f11674n;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f11677l) {
            try {
                if (!this.f11678m) {
                    Handler handler = this.f11677l.f11534l;
                    handler.getClass();
                    handler.sendEmptyMessage(2);
                    this.f11678m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
