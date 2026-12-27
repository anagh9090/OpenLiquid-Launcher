package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.android.gms.internal.ads.uG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC1302uG extends Handler implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final GF f14776k;

    /* renamed from: l, reason: collision with root package name */
    public JF f14777l;

    /* renamed from: m, reason: collision with root package name */
    public IOException f14778m;

    /* renamed from: n, reason: collision with root package name */
    public int f14779n;

    /* renamed from: o, reason: collision with root package name */
    public Thread f14780o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14781p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f14782q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Qq f14783r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1302uG(Qq qq, Looper looper, GF gf, JF jf, long j6) {
        super(looper);
        this.f14783r = qq;
        this.f14776k = gf;
        this.f14777l = jf;
    }

    public final void a(boolean z5) {
        this.f14782q = z5;
        this.f14778m = null;
        if (hasMessages(0)) {
            this.f14781p = true;
            removeMessages(0);
            if (!z5) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.f14781p = true;
                    this.f14776k.g = true;
                    Thread thread = this.f14780o;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z5) {
            this.f14783r.f9901m = null;
            SystemClock.elapsedRealtime();
            JF jf = this.f14777l;
            jf.getClass();
            jf.g(this.f14776k, true);
            this.f14777l = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.gms.internal.ads.nF, java.lang.Object] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        long j6;
        long j7;
        int i6;
        C1114q3 c1114q3;
        V v5;
        int i7;
        boolean z5;
        int i8;
        boolean z6 = true;
        if (!this.f14782q) {
            int i9 = message.what;
            if (i9 == 0) {
                this.f14778m = null;
                Qq qq = this.f14783r;
                ExecutorService executorService = (ExecutorService) qq.f9900l;
                HandlerC1302uG handlerC1302uG = (HandlerC1302uG) qq.f9901m;
                handlerC1302uG.getClass();
                executorService.execute(handlerC1302uG);
                return;
            }
            if (i9 != 3) {
                this.f14783r.f9901m = null;
                SystemClock.elapsedRealtime();
                JF jf = this.f14777l;
                jf.getClass();
                if (this.f14781p) {
                    jf.g(this.f14776k, false);
                    return;
                }
                int i10 = message.what;
                if (i10 != 1) {
                    if (i10 == 2) {
                        IOException iOException = (IOException) message.obj;
                        this.f14778m = iOException;
                        int i11 = this.f14779n;
                        this.f14779n = i11 + 1;
                        GF gf = this.f14776k;
                        Uri uri = gf.f8318b.f7572l;
                        ?? obj = new Object();
                        int i12 = AbstractC1230sp.f14158a;
                        if (!(iOException instanceof C1303ua) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof C1238sx) && !(iOException instanceof C1346vG)) {
                            for (Throwable th = iOException; th != null; th = th.getCause()) {
                                if (th instanceof C1059ot) {
                                    j6 = -9223372036854775807L;
                                    if (((C1059ot) th).f13475k == 2008) {
                                    }
                                }
                            }
                            j6 = -9223372036854775807L;
                            j7 = Math.min(i11 * 1000, 5000);
                            if (j7 != j6) {
                                c1114q3 = Qq.f9898q;
                            } else {
                                int o5 = jf.o();
                                if (o5 > jf.f8882R) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                if (!jf.f8878N && ((v5 = jf.f8871G) == null || v5.b() == j6)) {
                                    boolean z7 = jf.f8867C;
                                    if (z7 && !jf.B()) {
                                        jf.f8881Q = true;
                                        c1114q3 = Qq.f9897p;
                                    } else {
                                        jf.f8876L = z7;
                                        jf.f8879O = 0L;
                                        jf.f8882R = 0;
                                        for (OF of : jf.f8901z) {
                                            of.o(false);
                                        }
                                        gf.f8321f.f8804k = 0L;
                                        gf.f8323i = 0L;
                                        gf.f8322h = true;
                                        gf.f8326l = false;
                                    }
                                } else {
                                    jf.f8882R = o5;
                                }
                                c1114q3 = new C1114q3(i6, j7);
                            }
                            i7 = c1114q3.f13750a;
                            if (i7 == 0 && i7 != 1) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            jf.f8889n.p(obj, new C1257tF(-1, null, AbstractC1230sp.x(gf.f8323i), AbstractC1230sp.x(jf.f8872H)), iOException, !z5);
                            i8 = c1114q3.f13750a;
                            if (i8 != 3) {
                                this.f14783r.f9902n = this.f14778m;
                                return;
                            }
                            if (i8 != 2) {
                                if (i8 == 1) {
                                    this.f14779n = 1;
                                }
                                long j8 = c1114q3.f13751b;
                                if (j8 == j6) {
                                    j8 = Math.min((this.f14779n - 1) * 1000, 5000);
                                }
                                Qq qq2 = this.f14783r;
                                if (((HandlerC1302uG) qq2.f9901m) != null) {
                                    z6 = false;
                                }
                                K.W(z6);
                                qq2.f9901m = this;
                                if (j8 > 0) {
                                    sendEmptyMessageDelayed(0, j8);
                                    return;
                                } else {
                                    this.f14778m = null;
                                    ((ExecutorService) qq2.f9900l).execute(this);
                                    return;
                                }
                            }
                            return;
                        }
                        j6 = -9223372036854775807L;
                        j7 = j6;
                        if (j7 != j6) {
                        }
                        i7 = c1114q3.f13750a;
                        if (i7 == 0) {
                        }
                        z5 = true;
                        jf.f8889n.p(obj, new C1257tF(-1, null, AbstractC1230sp.x(gf.f8323i), AbstractC1230sp.x(jf.f8872H)), iOException, !z5);
                        i8 = c1114q3.f13750a;
                        if (i8 != 3) {
                        }
                    }
                } else {
                    try {
                        jf.i(this.f14776k);
                    } catch (RuntimeException e) {
                        AbstractC0821jb.s("Unexpected exception handling load completed", e);
                        this.f14783r.f9902n = new C1346vG(e);
                    }
                }
            } else {
                throw ((Error) message.obj);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        try {
            synchronized (this) {
                z5 = this.f14781p;
                this.f14780o = Thread.currentThread();
            }
            if (!z5) {
                Trace.beginSection("load:".concat(this.f14776k.getClass().getSimpleName()));
                try {
                    this.f14776k.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f14780o = null;
                Thread.interrupted();
            }
            if (!this.f14782q) {
                sendEmptyMessage(1);
            }
        } catch (IOException e) {
            if (!this.f14782q) {
                obtainMessage(2, e).sendToTarget();
            }
        } catch (Exception e4) {
            if (!this.f14782q) {
                AbstractC0821jb.s("Unexpected exception loading stream", e4);
                obtainMessage(2, new C1346vG(e4)).sendToTarget();
            }
        } catch (OutOfMemoryError e6) {
            if (!this.f14782q) {
                AbstractC0821jb.s("OutOfMemory error loading stream", e6);
                obtainMessage(2, new C1346vG(e6)).sendToTarget();
            }
        } catch (Error e7) {
            if (!this.f14782q) {
                AbstractC0821jb.s("Unexpected error loading stream", e7);
                obtainMessage(3, e7).sendToTarget();
            }
            throw e7;
        }
    }
}
