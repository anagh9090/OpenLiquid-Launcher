package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* renamed from: com.google.android.gms.internal.ads.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerThreadC0497c extends HandlerThread implements Handler.Callback {

    /* renamed from: k, reason: collision with root package name */
    public Lk f11533k;

    /* renamed from: l, reason: collision with root package name */
    public Handler f11534l;

    /* renamed from: m, reason: collision with root package name */
    public Error f11535m;

    /* renamed from: n, reason: collision with root package name */
    public RuntimeException f11536n;

    /* renamed from: o, reason: collision with root package name */
    public C0541d f11537o;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        boolean z5;
        Lk lk;
        int i6 = message.what;
        try {
            if (i6 != 1) {
                if (i6 == 2) {
                    try {
                        lk = this.f11533k;
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    if (lk != null) {
                        lk.b();
                        return true;
                    }
                    throw null;
                }
            } else {
                try {
                    try {
                        int i7 = message.arg1;
                        Lk lk2 = this.f11533k;
                        if (lk2 != null) {
                            lk2.a(i7);
                            SurfaceTexture surfaceTexture = this.f11533k.f9224p;
                            surfaceTexture.getClass();
                            if (i7 != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            this.f11537o = new C0541d(this, surfaceTexture, z5);
                            synchronized (this) {
                                notify();
                            }
                            return true;
                        }
                        throw null;
                    } catch (RuntimeException e) {
                        AbstractC0821jb.s("Failed to initialize placeholder surface", e);
                        this.f11536n = e;
                        synchronized (this) {
                            notify();
                        }
                    }
                } catch (Xk e4) {
                    AbstractC0821jb.s("Failed to initialize placeholder surface", e4);
                    this.f11536n = new IllegalStateException(e4);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e6) {
                    AbstractC0821jb.s("Failed to initialize placeholder surface", e6);
                    this.f11535m = e6;
                    synchronized (this) {
                        notify();
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }
}
