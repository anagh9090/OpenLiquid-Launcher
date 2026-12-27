package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0628f {

    /* renamed from: a, reason: collision with root package name */
    public final C0454b f12077a;

    /* renamed from: b, reason: collision with root package name */
    public final C0802j f12078b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12079c;

    /* renamed from: f, reason: collision with root package name */
    public long f12081f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12083i;

    /* renamed from: d, reason: collision with root package name */
    public int f12080d = 0;
    public long e = -9223372036854775807L;
    public long g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f12082h = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    public float f12084j = 1.0f;

    public C0628f(Context context, C0454b c0454b) {
        this.f12077a = c0454b;
        this.f12078b = new C0802j(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x010a, code lost:
    
        if (r8 > 100000) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0115, code lost:
    
        if (r29 >= r33) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x011a, code lost:
    
        if (r26.f12079c != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0076, code lost:
    
        if (r10 != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(long j6, long j7, long j8, long j9, boolean z5, C0584e c0584e) {
        long j10;
        long j11;
        long j12;
        long j13;
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        long j14;
        long j15;
        boolean z8;
        int i8;
        c0584e.f11929a = -9223372036854775807L;
        c0584e.f11930b = -9223372036854775807L;
        if (this.e == -9223372036854775807L) {
            this.e = j7;
        }
        if (this.g != j6) {
            C0802j c0802j = this.f12078b;
            j11 = 1000;
            long j16 = c0802j.f12572n;
            if (j16 != -1) {
                c0802j.f12574p = j16;
                c0802j.f12575q = c0802j.f12573o;
            }
            c0802j.f12571m++;
            long j17 = j6 * 1000;
            EG eg = c0802j.f12561a;
            j10 = -1;
            eg.f7892a.a(j17);
            if (eg.f7892a.c()) {
                eg.f7894c = false;
            } else if (eg.f7895d != -9223372036854775807L) {
                if (eg.f7894c) {
                    DG dg = eg.f7893b;
                    j12 = 0;
                    long j18 = dg.f7632d;
                    if (j18 == 0) {
                        z8 = false;
                    } else {
                        z8 = dg.g[(int) ((j18 - 1) % 15)];
                    }
                } else {
                    j12 = 0;
                }
                eg.f7893b.b();
                eg.f7893b.a(eg.f7895d);
                eg.f7894c = true;
                eg.f7893b.a(j17);
                if (eg.f7894c && eg.f7893b.c()) {
                    DG dg2 = eg.f7892a;
                    eg.f7892a = eg.f7893b;
                    eg.f7893b = dg2;
                    eg.f7894c = false;
                }
                eg.f7895d = j17;
                if (!eg.f7892a.c()) {
                    i8 = 0;
                } else {
                    i8 = eg.e + 1;
                }
                eg.e = i8;
                c0802j.c();
                this.g = j6;
            }
            j12 = 0;
            if (eg.f7894c) {
                DG dg22 = eg.f7892a;
                eg.f7892a = eg.f7893b;
                eg.f7893b = dg22;
                eg.f7894c = false;
            }
            eg.f7895d = j17;
            if (!eg.f7892a.c()) {
            }
            eg.e = i8;
            c0802j.c();
            this.g = j6;
        } else {
            j10 = -1;
            j11 = 1000;
            j12 = 0;
        }
        long j19 = (long) ((j6 - j7) / this.f12084j);
        if (this.f12079c) {
            j19 -= AbstractC1230sp.u(SystemClock.elapsedRealtime()) - j8;
        }
        c0584e.f11929a = j19;
        if (this.f12082h == -9223372036854775807L || this.f12083i) {
            int i9 = this.f12080d;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 == 3) {
                            long u4 = AbstractC1230sp.u(SystemClock.elapsedRealtime()) - this.f12081f;
                            if (this.f12079c) {
                                if (j19 < -30000) {
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    }
                }
                return 0;
            }
        }
        if (this.f12079c && j7 != this.e) {
            C0802j c0802j2 = this.f12078b;
            long nanoTime = System.nanoTime();
            long j20 = c0584e.f11929a;
            Long.signum(j20);
            long j21 = (j20 * j11) + nanoTime;
            if (c0802j2.f12574p != j10 && c0802j2.f12561a.f7892a.c()) {
                EG eg2 = c0802j2.f12561a;
                if (eg2.f7892a.c()) {
                    DG dg3 = eg2.f7892a;
                    long j22 = dg3.e;
                    if (j22 == j12) {
                        j15 = j12;
                    } else {
                        j15 = dg3.f7633f / j22;
                    }
                } else {
                    j15 = -9223372036854775807L;
                }
                j13 = -30000;
                i6 = 3;
                i7 = 2;
                long j23 = c0802j2.f12575q + (((float) ((c0802j2.f12571m - c0802j2.f12574p) * j15)) / c0802j2.f12567i);
                if (Math.abs(j21 - j23) > 20000000) {
                    c0802j2.f12571m = j12;
                    long j24 = j10;
                    c0802j2.f12574p = j24;
                    c0802j2.f12572n = j24;
                } else {
                    j21 = j23;
                }
            } else {
                j13 = -30000;
                i6 = 3;
                i7 = 2;
            }
            c0802j2.f12572n = c0802j2.f12571m;
            c0802j2.f12573o = j21;
            ChoreographerFrameCallbackC0760i choreographerFrameCallbackC0760i = c0802j2.f12563c;
            if (choreographerFrameCallbackC0760i != null && c0802j2.f12569k != -9223372036854775807L) {
                long j25 = choreographerFrameCallbackC0760i.f12419k;
                if (j25 != -9223372036854775807L) {
                    long j26 = c0802j2.f12569k;
                    long j27 = (((j21 - j25) / j26) * j26) + j25;
                    if (j21 <= j27) {
                        j14 = j27 - j26;
                    } else {
                        j14 = j27;
                        j27 = j26 + j27;
                    }
                    long j28 = c0802j2.f12570l;
                    if (j27 - j21 >= j21 - j14) {
                        j27 = j14;
                    }
                    j21 = j27 - j28;
                }
            }
            c0584e.f11930b = j21;
            long j29 = (j21 - nanoTime) / j11;
            c0584e.f11929a = j29;
            if (this.f12082h != -9223372036854775807L && !this.f12083i) {
                z6 = true;
            } else {
                z6 = false;
            }
            C0454b c0454b = this.f12077a;
            if (j29 < -500000 && !z5) {
                PF pf = c0454b.f10595s;
                pf.getClass();
                int b2 = pf.b(j7 - c0454b.f10599u);
                if (b2 == 0) {
                    z7 = false;
                } else {
                    if (z6) {
                        KC kc = c0454b.f10610z0;
                        kc.f9050d += b2;
                        kc.f9051f += c0454b.f11394Y0;
                    } else {
                        c0454b.f10610z0.f9054j++;
                        c0454b.r0(b2, c0454b.f11394Y0);
                    }
                    if (c0454b.B()) {
                        c0454b.u();
                    }
                    if (c0454b.f11383M0) {
                        c0454b.f11378H0.a();
                    }
                    z7 = true;
                }
                if (z7) {
                    return 4;
                }
            }
            long j30 = c0584e.f11929a;
            if (j30 < j13 && !z5) {
                if (z6) {
                    return i6;
                }
                return i7;
            }
            if (j30 <= 50000) {
                return 1;
            }
            return 5;
        }
        return 5;
    }

    public final void b() {
        this.f12079c = true;
        this.f12081f = AbstractC1230sp.u(SystemClock.elapsedRealtime());
        C0802j c0802j = this.f12078b;
        c0802j.f12564d = true;
        c0802j.f12571m = 0L;
        c0802j.f12574p = -1L;
        c0802j.f12572n = -1L;
        C0716h c0716h = c0802j.f12562b;
        if (c0716h != null) {
            ChoreographerFrameCallbackC0760i choreographerFrameCallbackC0760i = c0802j.f12563c;
            choreographerFrameCallbackC0760i.getClass();
            choreographerFrameCallbackC0760i.f12420l.sendEmptyMessage(1);
            Looper myLooper = Looper.myLooper();
            K.w(myLooper);
            Handler handler = new Handler(myLooper, null);
            DisplayManager displayManager = c0716h.f12314a;
            displayManager.registerDisplayListener(c0716h, handler);
            C0802j.a(c0716h.f12315b, displayManager.getDisplay(0));
        }
        c0802j.d(false);
    }

    public final void c() {
        this.f12079c = false;
        this.f12082h = -9223372036854775807L;
        C0802j c0802j = this.f12078b;
        c0802j.f12564d = false;
        C0716h c0716h = c0802j.f12562b;
        if (c0716h != null) {
            c0716h.f12314a.unregisterDisplayListener(c0716h);
            ChoreographerFrameCallbackC0760i choreographerFrameCallbackC0760i = c0802j.f12563c;
            choreographerFrameCallbackC0760i.getClass();
            choreographerFrameCallbackC0760i.f12420l.sendEmptyMessage(2);
        }
        c0802j.b();
    }

    public final void d(float f6) {
        C0802j c0802j = this.f12078b;
        c0802j.f12565f = f6;
        EG eg = c0802j.f12561a;
        eg.f7892a.b();
        eg.f7893b.b();
        eg.f7894c = false;
        eg.f7895d = -9223372036854775807L;
        eg.e = 0;
        c0802j.c();
    }

    public final void e(int i6) {
        this.f12080d = Math.min(this.f12080d, i6);
    }
}
