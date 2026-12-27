package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import r.C2041g;

/* loaded from: classes.dex */
public final class FE implements LE {

    /* renamed from: k, reason: collision with root package name */
    public int f8160k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8161l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f8162m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f8163n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8164o;

    public /* synthetic */ FE(MediaCodec mediaCodec, HandlerThread handlerThread, ME me) {
        this.f8162m = mediaCodec;
        this.f8163n = new IE(handlerThread);
        this.f8164o = me;
        this.f8160k = 0;
    }

    public static void e(FE fe, MediaFormat mediaFormat, Surface surface, int i6) {
        boolean z5;
        IE ie = (IE) fe.f8163n;
        if (ie.f8722c == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        HandlerThread handlerThread = ie.f8721b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) fe.f8162m;
        mediaCodec.setCallback(ie, handler);
        ie.f8722c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i6);
        Trace.endSection();
        ((ME) fe.f8164o).g();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        fe.f8160k = 1;
    }

    public static String k(int i6, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i6 == 1) {
            sb.append("Audio");
        } else if (i6 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i6);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.LE
    public ByteBuffer a(int i6) {
        return ((MediaCodec) this.f8162m).getInputBuffer(i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0034, B:26:0x004c, B:29:0x0042, B:30:0x004e, B:31:0x0053, B:33:0x0054, B:34:0x0056, B:35:0x0057, B:36:0x0059, B:37:0x005a, B:38:0x005c), top: B:3:0x000e }] */
    @Override // com.google.android.gms.internal.ads.LE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        boolean z5;
        ((ME) this.f8164o).f();
        IE ie = (IE) this.f8163n;
        synchronized (ie.f8720a) {
            try {
                IllegalStateException illegalStateException = ie.f8731n;
                if (illegalStateException == null) {
                    MediaCodec.CodecException codecException = ie.f8727j;
                    if (codecException == null) {
                        MediaCodec.CryptoException cryptoException = ie.f8728k;
                        if (cryptoException == null) {
                            boolean z6 = false;
                            if (ie.f8729l <= 0 && !ie.f8730m) {
                                z5 = false;
                                int i6 = -1;
                                if (!z5) {
                                    return -1;
                                }
                                C2041g c2041g = ie.f8723d;
                                int i7 = c2041g.f23563a;
                                int i8 = c2041g.f23564b;
                                if (i7 == i8) {
                                    z6 = true;
                                }
                                if (!z6) {
                                    if (i7 != i8) {
                                        i6 = c2041g.f23565c[i7];
                                        c2041g.f23563a = (i7 + 1) & c2041g.f23566d;
                                    } else {
                                        throw new ArrayIndexOutOfBoundsException();
                                    }
                                }
                                return i6;
                            }
                            z5 = true;
                            int i62 = -1;
                            if (!z5) {
                            }
                        } else {
                            ie.f8728k = null;
                            throw cryptoException;
                        }
                    } else {
                        ie.f8727j = null;
                        throw codecException;
                    }
                } else {
                    ie.f8731n = null;
                    throw illegalStateException;
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void c(int i6) {
        ((MediaCodec) this.f8162m).releaseOutputBuffer(i6, false);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void d() {
        ((ME) this.f8164o).e();
        ((MediaCodec) this.f8162m).flush();
        IE ie = (IE) this.f8163n;
        synchronized (ie.f8720a) {
            ie.f8729l++;
            Handler handler = ie.f8722c;
            int i6 = AbstractC1230sp.f14158a;
            handler.post(new RunnableC0746hm(20, ie));
        }
        ((MediaCodec) this.f8162m).start();
    }

    @Override // com.google.android.gms.internal.ads.LE
    public MediaFormat f() {
        MediaFormat mediaFormat;
        IE ie = (IE) this.f8163n;
        synchronized (ie.f8720a) {
            try {
                mediaFormat = ie.f8725h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void g(int i6) {
        ((MediaCodec) this.f8162m).setVideoScalingMode(i6);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void h(int i6, int i7, long j6, int i8) {
        ((ME) this.f8164o).b(i6, i7, j6, i8);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void i(Bundle bundle) {
        ((ME) this.f8164o).a(bundle);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public boolean j(TE te) {
        IE ie = (IE) this.f8163n;
        synchronized (ie.f8720a) {
            ie.f8732o = te;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void l() {
        try {
            if (this.f8160k == 1) {
                ((ME) this.f8164o).h();
                IE ie = (IE) this.f8163n;
                synchronized (ie.f8720a) {
                    ie.f8730m = true;
                    ie.f8721b.quit();
                    ie.a();
                }
            }
            this.f8160k = 2;
            if (!this.f8161l) {
                ((MediaCodec) this.f8162m).release();
                this.f8161l = true;
            }
        } catch (Throwable th) {
            if (!this.f8161l) {
                ((MediaCodec) this.f8162m).release();
                this.f8161l = true;
            }
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void n(int i6, C0990nB c0990nB, long j6) {
        ((ME) this.f8164o).c(i6, c0990nB, j6);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void o(Surface surface) {
        ((MediaCodec) this.f8162m).setOutputSurface(surface);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030 A[Catch: all -> 0x0032, DONT_GENERATE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0078, B:35:0x006d, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x000e, B:6:0x0013, B:8:0x0017, B:10:0x001b, B:12:0x0025, B:18:0x0030, B:21:0x0035, B:25:0x0040, B:28:0x0044, B:30:0x0050, B:31:0x0078, B:35:0x006d, B:36:0x007a, B:37:0x007f, B:39:0x0080, B:40:0x0082, B:41:0x0083, B:42:0x0085, B:43:0x0086, B:44:0x0088), top: B:3:0x000e }] */
    @Override // com.google.android.gms.internal.ads.LE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int p(MediaCodec.BufferInfo bufferInfo) {
        boolean z5;
        ((ME) this.f8164o).f();
        IE ie = (IE) this.f8163n;
        synchronized (ie.f8720a) {
            try {
                IllegalStateException illegalStateException = ie.f8731n;
                if (illegalStateException == null) {
                    MediaCodec.CodecException codecException = ie.f8727j;
                    if (codecException == null) {
                        MediaCodec.CryptoException cryptoException = ie.f8728k;
                        if (cryptoException == null) {
                            boolean z6 = false;
                            if (ie.f8729l <= 0 && !ie.f8730m) {
                                z5 = false;
                                if (!z5) {
                                    return -1;
                                }
                                C2041g c2041g = ie.e;
                                int i6 = c2041g.f23563a;
                                int i7 = c2041g.f23564b;
                                if (i6 == i7) {
                                    z6 = true;
                                }
                                if (z6) {
                                    return -1;
                                }
                                if (i6 != i7) {
                                    int i8 = c2041g.f23565c[i6];
                                    c2041g.f23563a = (i6 + 1) & c2041g.f23566d;
                                    if (i8 >= 0) {
                                        K.w(ie.f8725h);
                                        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) ie.f8724f.remove();
                                        bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                                    } else if (i8 == -2) {
                                        ie.f8725h = (MediaFormat) ie.g.remove();
                                        i8 = -2;
                                    }
                                    return i8;
                                }
                                throw new ArrayIndexOutOfBoundsException();
                            }
                            z5 = true;
                            if (!z5) {
                            }
                        } else {
                            ie.f8728k = null;
                            throw cryptoException;
                        }
                    } else {
                        ie.f8727j = null;
                        throw codecException;
                    }
                } else {
                    ie.f8731n = null;
                    throw illegalStateException;
                }
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void q(int i6, long j6) {
        ((MediaCodec) this.f8162m).releaseOutputBuffer(i6, j6);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public ByteBuffer y(int i6) {
        return ((MediaCodec) this.f8162m).getOutputBuffer(i6);
    }

    public FE(Bitmap bitmap, ColorMatrixColorFilter colorMatrixColorFilter, int i6, ColorMatrixColorFilter colorMatrixColorFilter2, boolean z5) {
        this.f8162m = bitmap;
        this.f8163n = colorMatrixColorFilter;
        this.f8160k = i6;
        this.f8164o = colorMatrixColorFilter2;
        this.f8161l = z5;
    }
}
