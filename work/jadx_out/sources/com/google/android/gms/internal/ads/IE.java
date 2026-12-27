package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import r.C2041g;

/* loaded from: classes.dex */
public final class IE extends MediaCodec.Callback {

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f8721b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f8722c;

    /* renamed from: h, reason: collision with root package name */
    public MediaFormat f8725h;

    /* renamed from: i, reason: collision with root package name */
    public MediaFormat f8726i;

    /* renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f8727j;

    /* renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f8728k;

    /* renamed from: l, reason: collision with root package name */
    public long f8729l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8730m;

    /* renamed from: n, reason: collision with root package name */
    public IllegalStateException f8731n;

    /* renamed from: o, reason: collision with root package name */
    public TE f8732o;

    /* renamed from: a, reason: collision with root package name */
    public final Object f8720a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final C2041g f8723d = new C2041g();
    public final C2041g e = new C2041g();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque f8724f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public IE(HandlerThread handlerThread) {
        this.f8721b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            this.f8726i = (MediaFormat) arrayDeque.getLast();
        }
        C2041g c2041g = this.f8723d;
        c2041g.f23564b = c2041g.f23563a;
        C2041g c2041g2 = this.e;
        c2041g2.f23564b = c2041g2.f23563a;
        this.f8724f.clear();
        arrayDeque.clear();
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f8720a) {
            this.f8728k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f8720a) {
            this.f8727j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i6) {
        C0424aD c0424aD;
        synchronized (this.f8720a) {
            try {
                this.f8723d.a(i6);
                TE te = this.f8732o;
                if (te != null && (c0424aD = te.f10298a.f10557N) != null) {
                    c0424aD.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i6, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f8720a) {
            try {
                MediaFormat mediaFormat = this.f8726i;
                if (mediaFormat != null) {
                    this.e.a(-2);
                    this.g.add(mediaFormat);
                    this.f8726i = null;
                }
                this.e.a(i6);
                this.f8724f.add(bufferInfo);
                TE te = this.f8732o;
                if (te != null) {
                    C0424aD c0424aD = te.f10298a.f10557N;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f8720a) {
            this.e.a(-2);
            this.g.add(mediaFormat);
            this.f8726i = null;
        }
    }
}
