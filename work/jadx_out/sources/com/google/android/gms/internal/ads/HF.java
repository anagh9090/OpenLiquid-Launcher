package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public final class HF implements PF {

    /* renamed from: a, reason: collision with root package name */
    public final int f8564a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JF f8565b;

    public HF(JF jf, int i6) {
        this.f8565b = jf;
        this.f8564a = i6;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final boolean a() {
        JF jf = this.f8565b;
        if (!jf.B() && jf.f8901z[this.f8564a].q(jf.f8883S)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0047, code lost:
    
        if (r8 == (-1)) goto L28;
     */
    @Override // com.google.android.gms.internal.ads.PF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(long j6) {
        boolean z5;
        int i6;
        JF jf = this.f8565b;
        int i7 = this.f8564a;
        if (jf.B()) {
            return 0;
        }
        jf.x(i7);
        OF of = jf.f8901z[i7];
        boolean z6 = jf.f8883S;
        synchronized (of) {
            int i8 = of.f9598q;
            int h6 = of.h(i8);
            int i9 = of.f9598q;
            int i10 = of.f9595n;
            if (i9 != i10) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && j6 >= of.f9593l[h6]) {
                if (j6 > of.f9601t && z6) {
                    i6 = i10 - i8;
                } else {
                    i6 = of.g(h6, i10 - i8, j6, true);
                }
            }
            i6 = 0;
        }
        of.p(i6);
        if (i6 == 0) {
            jf.y(i7);
            return 0;
        }
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f2, code lost:
    
        if (r0 != 0) goto L74;
     */
    @Override // com.google.android.gms.internal.ads.PF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(C0620es c0620es, YB yb, int i6) {
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        int i8;
        JF jf = this.f8565b;
        int i9 = this.f8564a;
        if (jf.B()) {
            return -3;
        }
        jf.x(i9);
        OF of = jf.f8901z[i9];
        boolean z8 = jf.f8883S;
        of.getClass();
        if ((i6 & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        C0413a2 c0413a2 = of.f9585b;
        synchronized (of) {
            try {
                yb.f11032f = false;
                int i10 = of.f9598q;
                if (i10 != of.f9595n) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i7 = -4;
                if (!z6) {
                    if (!z8 && !of.f9602u) {
                        A0 a02 = of.f9605x;
                        if (a02 == null || (!z5 && a02 == of.f9588f)) {
                            i8 = -3;
                        }
                        of.j(a02, c0620es);
                        i8 = -5;
                    }
                    yb.f13330b = 4;
                    yb.g = Long.MIN_VALUE;
                    i8 = -4;
                } else {
                    A0 a03 = ((NF) of.f9586c.b(of.f9596o + i10)).f9452a;
                    if (!z5 && a03 == of.f9588f) {
                        int h6 = of.h(of.f9598q);
                        if (of.f9583A != null) {
                            int i11 = of.f9592k[h6];
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (!z7) {
                            yb.f11032f = true;
                            i8 = -3;
                        } else {
                            int i12 = of.f9592k[h6];
                            yb.f13330b = i12;
                            if (of.f9598q == of.f9595n - 1 && (z8 || of.f9602u)) {
                                yb.f13330b = 536870912 | i12;
                            }
                            yb.g = of.f9593l[h6];
                            c0413a2.f11289l = of.f9591j[h6];
                            c0413a2.f11290m = of.f9590i[h6];
                            c0413a2.f11291n = of.f9594m[h6];
                            i8 = -4;
                        }
                    }
                    of.j(a03, c0620es);
                    i8 = -5;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i8 == -4) {
            if (!yb.g(4)) {
                int i13 = i6 & 1;
                if ((i6 & 4) == 0) {
                    if (i13 != 0) {
                        MF mf = of.f9584a;
                        MF.e(mf.f9328c, yb, of.f9585b, mf.f9326a);
                    } else {
                        MF mf2 = of.f9584a;
                        mf2.f9328c = MF.e(mf2.f9328c, yb, of.f9585b, mf2.f9326a);
                        of.f9598q++;
                    }
                }
            }
        } else {
            i7 = i8;
        }
        if (i7 == -3) {
            jf.y(i9);
        }
        return i7;
    }

    @Override // com.google.android.gms.internal.ads.PF
    public final void j() {
        int i6;
        IOException iOException;
        JF jf = this.f8565b;
        Cl cl = jf.f8901z[this.f8564a].f9583A;
        if (cl == null) {
            if (jf.f8874J == 7) {
                i6 = 6;
            } else {
                i6 = 3;
            }
            Qq qq = jf.f8893r;
            IOException iOException2 = (IOException) qq.f9902n;
            if (iOException2 == null) {
                HandlerC1302uG handlerC1302uG = (HandlerC1302uG) qq.f9901m;
                if (handlerC1302uG != null && (iOException = handlerC1302uG.f14778m) != null && handlerC1302uG.f14779n > i6) {
                    throw iOException;
                }
                return;
            }
            throw iOException2;
        }
        throw ((AE) cl.f7545l);
    }
}
