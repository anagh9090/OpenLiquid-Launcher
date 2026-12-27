package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.ue, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1307ue extends AbstractC1088pe implements InterfaceC0359Rd {

    /* renamed from: n, reason: collision with root package name */
    public C0258Be f14791n;

    /* renamed from: o, reason: collision with root package name */
    public String f14792o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14793p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14794q;

    /* renamed from: r, reason: collision with root package name */
    public C0782ie f14795r;

    /* renamed from: s, reason: collision with root package name */
    public long f14796s;

    /* renamed from: t, reason: collision with root package name */
    public long f14797t;

    public static final String t(String str) {
        return "cache:".concat(String.valueOf(E1.f.a(str, "MD5")));
    }

    public static String u(String str, Exception exc) {
        return str + "/" + exc.getClass().getCanonicalName() + ":" + exc.getMessage();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void A() {
        E1.k.h("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void b(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void c(int i6, int i7) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void d(long j6, boolean z5) {
        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f13556m.get();
        if (interfaceC0306Ie != null) {
            AbstractC0257Bd.e.execute(new RunnableC0432ae(interfaceC0306Ie, z5, j6, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void e(IOException iOException) {
        E1.k.j(5);
        A1.r.f67A.g.h("VideoStreamExoPlayerCache.onException", iOException);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0359Rd
    public final void f(String str, Exception exc) {
        E1.k.j(5);
        A1.r.f67A.g.h("VideoStreamExoPlayerCache.onError", exc);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void g() {
        C0258Be c0258Be = this.f14791n;
        if (c0258Be != null) {
            c0258Be.f7329t = null;
            BD bd = c0258Be.f7326q;
            if (bd != null) {
                bd.f7297n.a();
                bd.f7296m.i1(c0258Be);
                BD bd2 = c0258Be.f7326q;
                bd2.f7297n.a();
                bd2.f7296m.C1();
                c0258Be.f7326q = null;
                C0258Be.f7315F.decrementAndGet();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void j() {
        synchronized (this) {
            this.f14793p = true;
            notify();
            g();
        }
        String str = this.f14792o;
        if (str != null) {
            l(this.f14792o, t(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void m(int i6) {
        C1439xe c1439xe = this.f14791n.f7321l;
        synchronized (c1439xe) {
            c1439xe.f15316d = i6 * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void n(int i6) {
        C1439xe c1439xe = this.f14791n.f7321l;
        synchronized (c1439xe) {
            c1439xe.e = i6 * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void o(int i6) {
        C1439xe c1439xe = this.f14791n.f7321l;
        synchronized (c1439xe) {
            c1439xe.f15315c = i6 * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final void p(int i6) {
        C1439xe c1439xe = this.f14791n.f7321l;
        synchronized (c1439xe) {
            c1439xe.f15314b = i6 * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final boolean q(String str) {
        return r(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.os.Handler] */
    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final boolean r(String str, String[] strArr) {
        boolean z5;
        boolean z6;
        long j6;
        long j7;
        long j8;
        C1307ue c1307ue;
        long j9;
        long j10;
        long j11;
        long j12;
        boolean z7;
        long j13;
        long j14;
        long j15;
        int i6;
        int i7;
        Xs xs;
        long j16;
        C1307ue c1307ue2 = this;
        String str2 = str;
        c1307ue2.f14792o = str2;
        String t5 = t(str2);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i8 = 0; i8 < strArr.length; i8++) {
                uriArr[i8] = Uri.parse(strArr[i8]);
            }
            C0258Be c0258Be = c1307ue2.f14791n;
            c0258Be.getClass();
            c0258Be.p(uriArr, ByteBuffer.allocate(0), false);
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) c1307ue2.f13556m.get();
            if (interfaceC0306Ie != null) {
                interfaceC0306Ie.y0(t5, c1307ue2);
            }
            A1.r.f67A.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            C1161r7 c1161r7 = AbstractC1293u7.f14664s;
            B1.r rVar = B1.r.f441d;
            long longValue = ((Long) rVar.f444c.a(c1161r7)).longValue();
            long longValue2 = ((Long) rVar.f444c.a(AbstractC1293u7.f14658r)).longValue() * 1000;
            long intValue = ((Integer) rVar.f444c.a(AbstractC1293u7.f14652q)).intValue();
            boolean booleanValue = ((Boolean) rVar.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
            long j17 = -1;
            c1307ue2 = c1307ue2;
            while (true) {
                synchronized (this) {
                    try {
                        if (System.currentTimeMillis() - currentTimeMillis <= longValue2) {
                            if (!c1307ue2.f14793p) {
                                if (c1307ue2.f14794q) {
                                    return true;
                                }
                                BD bd = c1307ue2.f14791n.f7326q;
                                if (bd != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    long m1 = bd.m1();
                                    if (m1 > 0) {
                                        long k12 = c1307ue2.f14791n.f7326q.k1();
                                        if (k12 != j17) {
                                            if (k12 > 0) {
                                                j12 = longValue;
                                                j10 = m1;
                                                z7 = true;
                                            } else {
                                                j12 = longValue;
                                                j10 = m1;
                                                z7 = false;
                                            }
                                            if (booleanValue) {
                                                C0258Be c0258Be2 = c1307ue2.f14791n;
                                                if (c0258Be2.f7318C != null && c0258Be2.f7318C.f15560y) {
                                                    j13 = 0;
                                                } else {
                                                    j13 = c0258Be2.f7330u;
                                                }
                                            } else {
                                                j13 = -1;
                                            }
                                            if (booleanValue) {
                                                j14 = c1307ue2.f14791n.s();
                                            } else {
                                                j14 = -1;
                                            }
                                            if (booleanValue) {
                                                j15 = c1307ue2.f14791n.o();
                                            } else {
                                                j15 = -1;
                                            }
                                            try {
                                                i6 = C0258Be.f7314E.get();
                                                i7 = C0258Be.f7315F.get();
                                                xs = E1.f.f1061b;
                                                j6 = longValue2;
                                                j9 = j12;
                                                j16 = j13;
                                                j11 = k12;
                                                z5 = false;
                                                j7 = intValue;
                                            } catch (Throwable th) {
                                                th = th;
                                                z5 = false;
                                                c1307ue2 = this;
                                                str2 = str;
                                                throw th;
                                            }
                                            try {
                                                RunnableC0912le runnableC0912le = new RunnableC0912le(c1307ue2, str2, t5, j11, j10, j16, j14, j15, z7, i6, i7);
                                                ?? r12 = xs;
                                                r12.post(runnableC0912le);
                                                j17 = j11;
                                                c1307ue = r12;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                c1307ue2 = this;
                                                str2 = str;
                                                throw th;
                                            }
                                        } else {
                                            j9 = longValue;
                                            j6 = longValue2;
                                            j10 = m1;
                                            j11 = k12;
                                            z5 = false;
                                            j7 = intValue;
                                            c1307ue = c1307ue2;
                                        }
                                        if (j11 >= j10) {
                                            E1.f.f1061b.post(new RunnableC1044oe(this, str, t5, j10));
                                            return true;
                                        }
                                        try {
                                            C1307ue c1307ue3 = this;
                                            str2 = str;
                                            if (c1307ue3.f14791n.f7330u >= j7 && j11 > 0) {
                                                return true;
                                            }
                                            j8 = j9;
                                            c1307ue = c1307ue3;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            c1307ue2 = c1307ue;
                                        }
                                    } else {
                                        j6 = longValue2;
                                        j7 = intValue;
                                        z5 = false;
                                        j8 = longValue;
                                        c1307ue = c1307ue2;
                                    }
                                    try {
                                        c1307ue.wait(j8);
                                    } catch (InterruptedException unused) {
                                        throw new IOException("Wait interrupted.");
                                    }
                                } else {
                                    throw new IOException("ExoPlayer was released during preloading.");
                                }
                            } else {
                                throw new IOException("Abort requested before buffering finished. ");
                            }
                        } else {
                            throw new IOException("Timeout reached. Limit: " + longValue2 + " ms");
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z5 = false;
                        c1307ue2 = c1307ue2;
                    }
                }
                try {
                    throw th;
                } catch (Exception e) {
                    e = e;
                    E1.k.h("Failed to preload url " + str2 + " Exception: " + e.getMessage());
                    A1.r.f67A.g.h("VideoStreamExoPlayerCache.preload", e);
                    c1307ue2.g();
                    c1307ue2.l(str2, t5, "error", u("error", e));
                    return z5;
                }
                longValue = j8;
                intValue = j7;
                longValue2 = j6;
                c1307ue2 = c1307ue;
            }
        } catch (Exception e4) {
            e = e4;
            z5 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1088pe
    public final boolean s(String str, String[] strArr, C0782ie c0782ie) {
        this.f14792o = str;
        this.f14795r = c0782ie;
        String t5 = t(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i6 = 0; i6 < strArr.length; i6++) {
                uriArr[i6] = Uri.parse(strArr[i6]);
            }
            C0258Be c0258Be = this.f14791n;
            c0258Be.getClass();
            c0258Be.p(uriArr, ByteBuffer.allocate(0), false);
            InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f13556m.get();
            if (interfaceC0306Ie != null) {
                interfaceC0306Ie.y0(t5, this);
            }
            A1.r.f67A.f75j.getClass();
            this.f14796s = System.currentTimeMillis();
            this.f14797t = -1L;
            com.google.android.gms.ads.internal.util.J.f6997l.postDelayed(new G4(13, this), 0L);
            return true;
        } catch (Exception e) {
            E1.k.h("Failed to preload url " + str + " Exception: " + e.getMessage());
            A1.r.f67A.g.h("VideoStreamExoPlayerCache.preload", e);
            g();
            l(str, t5, "error", u("error", e));
            return false;
        }
    }
}
