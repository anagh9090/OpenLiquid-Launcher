package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class HE implements ME {

    /* renamed from: q, reason: collision with root package name */
    public static final ArrayDeque f8556q = new ArrayDeque();

    /* renamed from: r, reason: collision with root package name */
    public static final Object f8557r = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final MediaCodec f8558k;

    /* renamed from: l, reason: collision with root package name */
    public final HandlerThread f8559l;

    /* renamed from: m, reason: collision with root package name */
    public androidx.appcompat.app.e f8560m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReference f8561n;

    /* renamed from: o, reason: collision with root package name */
    public final C0585e0 f8562o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8563p;

    public HE(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C0585e0 c0585e0 = new C0585e0(3);
        this.f8558k = mediaCodec;
        this.f8559l = handlerThread;
        this.f8562o = c0585e0;
        this.f8561n = new AtomicReference();
    }

    public static GE d() {
        ArrayDeque arrayDeque = f8556q;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new GE();
                }
                return (GE) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void a(Bundle bundle) {
        f();
        androidx.appcompat.app.e eVar = this.f8560m;
        int i6 = AbstractC1230sp.f14158a;
        eVar.obtainMessage(3, bundle).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void b(int i6, int i7, long j6, int i8) {
        f();
        GE d6 = d();
        d6.f8313a = i6;
        d6.f8314b = i7;
        d6.f8316d = j6;
        d6.e = i8;
        androidx.appcompat.app.e eVar = this.f8560m;
        int i9 = AbstractC1230sp.f14158a;
        eVar.obtainMessage(0, d6).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void c(int i6, C0990nB c0990nB, long j6) {
        int length;
        int length2;
        int length3;
        int length4;
        f();
        GE d6 = d();
        d6.f8313a = i6;
        d6.f8314b = 0;
        d6.f8316d = j6;
        d6.e = 0;
        int i7 = c0990nB.f13238f;
        MediaCodec.CryptoInfo cryptoInfo = d6.f8315c;
        cryptoInfo.numSubSamples = i7;
        int[] iArr = c0990nB.f13237d;
        int[] iArr2 = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArr2 != null && iArr2.length >= (length4 = iArr.length)) {
                System.arraycopy(iArr, 0, iArr2, 0, length4);
            } else {
                iArr2 = Arrays.copyOf(iArr, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArr2;
        int[] iArr3 = c0990nB.e;
        int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr3 != null) {
            if (iArr4 != null && iArr4.length >= (length3 = iArr3.length)) {
                System.arraycopy(iArr3, 0, iArr4, 0, length3);
            } else {
                iArr4 = Arrays.copyOf(iArr3, iArr3.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArr4;
        byte[] bArr = c0990nB.f13235b;
        byte[] bArr2 = cryptoInfo.key;
        if (bArr != null) {
            if (bArr2 != null && bArr2.length >= (length2 = bArr.length)) {
                System.arraycopy(bArr, 0, bArr2, 0, length2);
            } else {
                bArr2 = Arrays.copyOf(bArr, bArr.length);
            }
        }
        bArr2.getClass();
        cryptoInfo.key = bArr2;
        byte[] bArr3 = c0990nB.f13234a;
        byte[] bArr4 = cryptoInfo.iv;
        if (bArr3 != null) {
            if (bArr4 != null && bArr4.length >= (length = bArr3.length)) {
                System.arraycopy(bArr3, 0, bArr4, 0, length);
            } else {
                bArr4 = Arrays.copyOf(bArr3, bArr3.length);
            }
        }
        bArr4.getClass();
        cryptoInfo.iv = bArr4;
        cryptoInfo.mode = c0990nB.f13236c;
        if (AbstractC1230sp.f14158a >= 24) {
            Kp.m();
            cryptoInfo.setPattern(Kp.g(c0990nB.g, c0990nB.f13239h));
        }
        this.f8560m.obtainMessage(1, d6).sendToTarget();
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void e() {
        C0585e0 c0585e0 = this.f8562o;
        if (this.f8563p) {
            try {
                androidx.appcompat.app.e eVar = this.f8560m;
                if (eVar != null) {
                    eVar.removeCallbacksAndMessages(null);
                    c0585e0.b();
                    androidx.appcompat.app.e eVar2 = this.f8560m;
                    if (eVar2 != null) {
                        eVar2.obtainMessage(2).sendToTarget();
                        synchronized (c0585e0) {
                            while (!c0585e0.f11932l) {
                                c0585e0.wait();
                            }
                        }
                        return;
                    }
                    throw null;
                }
                throw null;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void f() {
        RuntimeException runtimeException = (RuntimeException) this.f8561n.getAndSet(null);
        if (runtimeException == null) {
        } else {
            throw runtimeException;
        }
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void g() {
        if (!this.f8563p) {
            HandlerThread handlerThread = this.f8559l;
            handlerThread.start();
            this.f8560m = new androidx.appcompat.app.e(this, handlerThread.getLooper());
            this.f8563p = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.ME
    public final void h() {
        if (this.f8563p) {
            e();
            this.f8559l.quit();
        }
        this.f8563p = false;
    }
}
