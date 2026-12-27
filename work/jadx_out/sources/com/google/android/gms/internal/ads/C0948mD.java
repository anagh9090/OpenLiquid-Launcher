package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.mD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0948mD {

    /* renamed from: c, reason: collision with root package name */
    public final HD f13100c;

    /* renamed from: d, reason: collision with root package name */
    public final C0530cp f13101d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public int f13102f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public C0860kD f13103h;

    /* renamed from: i, reason: collision with root package name */
    public C0860kD f13104i;

    /* renamed from: j, reason: collision with root package name */
    public C0860kD f13105j;

    /* renamed from: k, reason: collision with root package name */
    public int f13106k;

    /* renamed from: l, reason: collision with root package name */
    public Object f13107l;

    /* renamed from: m, reason: collision with root package name */
    public long f13108m;

    /* renamed from: o, reason: collision with root package name */
    public final C1103pt f13110o;

    /* renamed from: a, reason: collision with root package name */
    public final C0292Gd f13098a = new C0292Gd();

    /* renamed from: b, reason: collision with root package name */
    public final C0353Qd f13099b = new C0353Qd();

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f13109n = new ArrayList();

    public C0948mD(HD hd, C0530cp c0530cp, C1103pt c1103pt, SC sc) {
        this.f13100c = hd;
        this.f13101d = c0530cp;
        this.f13110o = c1103pt;
    }

    public static C1389wF b(AbstractC0519ce abstractC0519ce, Object obj, long j6, C0353Qd c0353Qd, C0292Gd c0292Gd) {
        abstractC0519ce.n(obj, c0292Gd);
        abstractC0519ce.e(c0292Gd.f8333c, c0353Qd, 0L);
        abstractC0519ce.a(obj);
        c0292Gd.f8335f.getClass();
        abstractC0519ce.n(obj, c0292Gd);
        c0292Gd.f8335f.a(-1);
        int i6 = C0410a.f11277f;
        return new C1389wF(obj, j6, -1);
    }

    public final C0904lD a(AbstractC0519ce abstractC0519ce, Object obj, long j6, long j7, long j8) {
        long j9;
        C0292Gd c0292Gd = this.f13098a;
        abstractC0519ce.n(obj, c0292Gd);
        c0292Gd.getClass();
        c0292Gd.f8335f.getClass();
        C1389wF c1389wF = new C1389wF(obj, j8, -1);
        boolean z5 = !c1389wF.b();
        boolean e = e(abstractC0519ce, c1389wF);
        boolean d6 = d(abstractC0519ce, c1389wF, z5);
        long j10 = c0292Gd.f8334d;
        if (j10 != -9223372036854775807L && j6 >= j10) {
            j9 = Math.max(0L, (-1) + j10);
        } else {
            j9 = j6;
        }
        return new C0904lD(c1389wF, j9, j7, -9223372036854775807L, j10, z5, e, d6);
    }

    public final void c() {
        C1389wF c1389wF;
        AbstractC0928lu abstractC0928lu = new AbstractC0928lu(4);
        for (C0860kD c0860kD = this.f13103h; c0860kD != null; c0860kD = c0860kD.f12775l) {
            abstractC0928lu.a(c0860kD.f12770f.f12918a);
        }
        C0860kD c0860kD2 = this.f13104i;
        if (c0860kD2 == null) {
            c1389wF = null;
        } else {
            c1389wF = c0860kD2.f12770f.f12918a;
        }
        this.f13101d.b(new RunnableC1022o(this, abstractC0928lu, c1389wF, 10));
    }

    public final boolean d(AbstractC0519ce abstractC0519ce, C1389wF c1389wF, boolean z5) {
        int a6 = abstractC0519ce.a(c1389wF.f15144a);
        if (!abstractC0519ce.e(abstractC0519ce.d(a6, this.f13098a, false).f8333c, this.f13099b, 0L).g) {
            if (abstractC0519ce.i(a6, this.f13098a, this.f13099b, this.f13102f, this.g) == -1 && z5) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(AbstractC0519ce abstractC0519ce, C1389wF c1389wF) {
        boolean z5;
        if (!c1389wF.b() && c1389wF.e == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            Object obj = c1389wF.f15144a;
            int i6 = abstractC0519ce.n(obj, this.f13098a).f8333c;
            if (abstractC0519ce.e(i6, this.f13099b, 0L).f9849l == abstractC0519ce.a(obj)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(AbstractC0519ce abstractC0519ce) {
        AbstractC0519ce abstractC0519ce2;
        C0860kD c0860kD;
        C0860kD c0860kD2 = this.f13103h;
        if (c0860kD2 != null) {
            int a6 = abstractC0519ce.a(c0860kD2.f12767b);
            while (true) {
                abstractC0519ce2 = abstractC0519ce;
                a6 = abstractC0519ce2.i(a6, this.f13098a, this.f13099b, this.f13102f, this.g);
                while (true) {
                    c0860kD = c0860kD2.f12775l;
                    if (c0860kD == null || c0860kD2.f12770f.f12922f) {
                        break;
                    }
                    c0860kD2 = c0860kD;
                }
                if (a6 == -1 || c0860kD == null || abstractC0519ce2.a(c0860kD.f12767b) != a6) {
                    break;
                }
                c0860kD2 = c0860kD;
                abstractC0519ce = abstractC0519ce2;
            }
            boolean r5 = r(c0860kD2);
            c0860kD2.f12770f = m(abstractC0519ce2, c0860kD2.f12770f);
            if (!r5) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final C0860kD g() {
        C0860kD c0860kD = this.f13103h;
        if (c0860kD == null) {
            return null;
        }
        if (c0860kD == this.f13104i) {
            this.f13104i = c0860kD.f12775l;
        }
        c0860kD.g();
        int i6 = this.f13106k - 1;
        this.f13106k = i6;
        if (i6 == 0) {
            this.f13105j = null;
            C0860kD c0860kD2 = this.f13103h;
            this.f13107l = c0860kD2.f12767b;
            this.f13108m = c0860kD2.f12770f.f12918a.f15147d;
        }
        this.f13103h = this.f13103h.f12775l;
        c();
        return this.f13103h;
    }

    public final C0860kD h() {
        C0860kD c0860kD = this.f13104i;
        K.w(c0860kD);
        this.f13104i = c0860kD.f12775l;
        c();
        C0860kD c0860kD2 = this.f13104i;
        K.w(c0860kD2);
        return c0860kD2;
    }

    public final C0860kD i(C0904lD c0904lD) {
        long j6;
        C0860kD c0860kD;
        C0860kD c0860kD2 = this.f13105j;
        long j7 = c0904lD.f12919b;
        if (c0860kD2 == null) {
            j6 = 1000000000000L;
        } else {
            j6 = (c0860kD2.f12778o + c0860kD2.f12770f.e) - j7;
        }
        long j8 = j6;
        int i6 = 0;
        while (true) {
            if (i6 < this.f13109n.size()) {
                C0904lD c0904lD2 = ((C0860kD) this.f13109n.get(i6)).f12770f;
                long j9 = c0904lD2.e;
                if ((j9 == -9223372036854775807L || j9 == c0904lD.e) && c0904lD2.f12919b == j7 && c0904lD2.f12918a.equals(c0904lD.f12918a)) {
                    c0860kD = (C0860kD) this.f13109n.remove(i6);
                    break;
                }
                i6++;
            } else {
                c0860kD = null;
                break;
            }
        }
        if (c0860kD == null) {
            C0555dD c0555dD = (C0555dD) this.f13110o.f13715l;
            c0860kD = new C0860kD(c0555dD.f11808m, j8, c0555dD.f11809n, c0555dD.f11811p.i(), c0555dD.f11780B, c0904lD, c0555dD.f11810o);
        } else {
            c0860kD.f12770f = c0904lD;
            c0860kD.f12778o = j8;
        }
        C0860kD c0860kD3 = this.f13105j;
        if (c0860kD3 != null) {
            if (c0860kD != c0860kD3.f12775l) {
                c0860kD3.i();
                c0860kD3.f12775l = c0860kD;
            }
        } else {
            this.f13103h = c0860kD;
            this.f13104i = c0860kD;
        }
        this.f13107l = null;
        this.f13105j = c0860kD;
        this.f13106k++;
        c();
        return c0860kD;
    }

    public final C0860kD j() {
        return this.f13103h;
    }

    public final C0860kD k() {
        return this.f13104i;
    }

    public final C0904lD l(long j6, C1255tD c1255tD) {
        C0860kD c0860kD = this.f13105j;
        if (c0860kD == null) {
            return y(c1255tD.f14240a, c1255tD.f14241b, c1255tD.f14242c, c1255tD.f14254q);
        }
        return x(c1255tD.f14240a, c0860kD, j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0904lD m(AbstractC0519ce abstractC0519ce, C0904lD c0904lD) {
        boolean z5;
        long j6;
        long j7;
        long j8;
        C1389wF c1389wF = c0904lD.f12918a;
        boolean b2 = c1389wF.b();
        int i6 = c1389wF.e;
        if (!b2 && i6 == -1) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean e = e(abstractC0519ce, c1389wF);
        boolean d6 = d(abstractC0519ce, c1389wF, z5);
        Object obj = c1389wF.f15144a;
        C0292Gd c0292Gd = this.f13098a;
        abstractC0519ce.n(obj, c0292Gd);
        long j9 = 0;
        if (c1389wF.b() || i6 == -1) {
            j6 = -9223372036854775807L;
        } else {
            c0292Gd.f8335f.a(i6).getClass();
            j6 = 0;
        }
        boolean b6 = c1389wF.b();
        int i7 = c1389wF.f15145b;
        if (b6) {
            j7 = c0292Gd.a(i7, c1389wF.f15146c);
        } else {
            if (j6 != -9223372036854775807L) {
                j8 = 0;
                if (!c1389wF.b()) {
                    c0292Gd.c(i7);
                } else if (i6 != -1) {
                    c0292Gd.c(i6);
                }
                return new C0904lD(c1389wF, c0904lD.f12919b, c0904lD.f12920c, j9, j8, z5, e, d6);
            }
            j7 = c0292Gd.f8334d;
        }
        j8 = j7;
        j9 = j6;
        if (!c1389wF.b()) {
        }
        return new C0904lD(c1389wF, c0904lD.f12919b, c0904lD.f12920c, j9, j8, z5, e, d6);
    }

    public final C1389wF n(AbstractC0519ce abstractC0519ce, Object obj) {
        long w5;
        int a6;
        C0292Gd c0292Gd = this.f13098a;
        int i6 = abstractC0519ce.n(obj, c0292Gd).f8333c;
        Object obj2 = this.f13107l;
        if (obj2 != null && (a6 = abstractC0519ce.a(obj2)) != -1 && abstractC0519ce.d(a6, c0292Gd, false).f8333c == i6) {
            w5 = this.f13108m;
        } else {
            C0860kD c0860kD = this.f13103h;
            while (true) {
                if (c0860kD != null) {
                    if (c0860kD.f12767b.equals(obj)) {
                        w5 = c0860kD.f12770f.f12918a.f15147d;
                        break;
                    }
                    c0860kD = c0860kD.f12775l;
                } else {
                    C0860kD c0860kD2 = this.f13103h;
                    while (true) {
                        if (c0860kD2 != null) {
                            int a7 = abstractC0519ce.a(c0860kD2.f12767b);
                            if (a7 != -1 && abstractC0519ce.d(a7, c0292Gd, false).f8333c == i6) {
                                w5 = c0860kD2.f12770f.f12918a.f15147d;
                                break;
                            }
                            c0860kD2 = c0860kD2.f12775l;
                        } else {
                            w5 = w(obj);
                            if (w5 == -1) {
                                w5 = this.e;
                                this.e = 1 + w5;
                                if (this.f13103h == null) {
                                    this.f13107l = obj;
                                    this.f13108m = w5;
                                }
                            }
                        }
                    }
                }
            }
        }
        long j6 = w5;
        abstractC0519ce.n(obj, c0292Gd);
        int i7 = c0292Gd.f8333c;
        C0353Qd c0353Qd = this.f13099b;
        abstractC0519ce.e(i7, c0353Qd, 0L);
        for (int a8 = abstractC0519ce.a(obj); a8 >= c0353Qd.f9848k; a8--) {
            abstractC0519ce.d(a8, c0292Gd, true);
            c0292Gd.f8335f.getClass();
            c0292Gd.f8335f.a(-1);
            int i8 = C0410a.f11277f;
        }
        return b(abstractC0519ce, obj, j6, c0353Qd, this.f13098a);
    }

    public final void o() {
        if (this.f13106k == 0) {
            return;
        }
        C0860kD c0860kD = this.f13103h;
        K.w(c0860kD);
        this.f13107l = c0860kD.f12767b;
        this.f13108m = c0860kD.f12770f.f12918a.f15147d;
        while (c0860kD != null) {
            c0860kD.g();
            c0860kD = c0860kD.f12775l;
        }
        this.f13103h = null;
        this.f13105j = null;
        this.f13104i = null;
        this.f13106k = 0;
        c();
    }

    public final void p() {
        if (!this.f13109n.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < this.f13109n.size(); i6++) {
                ((C0860kD) this.f13109n.get(i6)).g();
            }
            this.f13109n = arrayList;
        }
    }

    public final void q(SC sc) {
        sc.getClass();
        p();
    }

    public final boolean r(C0860kD c0860kD) {
        K.w(c0860kD);
        int i6 = 0;
        if (c0860kD.equals(this.f13105j)) {
            return false;
        }
        this.f13105j = c0860kD;
        boolean z5 = false;
        while (true) {
            c0860kD = c0860kD.f12775l;
            if (c0860kD == null) {
                break;
            }
            if (c0860kD == this.f13104i) {
                this.f13104i = this.f13103h;
                z5 = true;
            }
            c0860kD.g();
            this.f13106k--;
        }
        C0860kD c0860kD2 = this.f13105j;
        c0860kD2.getClass();
        if (c0860kD2.f12775l != null) {
            c0860kD2.i();
            c0860kD2.f12775l = null;
            while (true) {
                C1039oG c1039oG = c0860kD2.f12777n;
                if (i6 >= c1039oG.f13366k) {
                    break;
                }
                c1039oG.d(i6);
                InterfaceC0951mG interfaceC0951mG = ((InterfaceC0951mG[]) c0860kD2.f12777n.f13368m)[i6];
                i6++;
            }
        }
        c();
        return z5;
    }

    public final boolean s() {
        C0860kD c0860kD = this.f13105j;
        if (c0860kD == null) {
            return true;
        }
        if (!c0860kD.f12770f.f12923h && c0860kD.h() && this.f13105j.f12770f.e != -9223372036854775807L && this.f13106k < 100) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ca, code lost:
    
        if (r(r3) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0022, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(AbstractC0519ce abstractC0519ce, long j6, long j7) {
        C0904lD c0904lD;
        C0904lD c0904lD2;
        boolean z5;
        boolean z6;
        long j8;
        boolean z7;
        C0860kD c0860kD = this.f13103h;
        C0860kD c0860kD2 = null;
        while (true) {
            if (c0860kD == null) {
                break;
            }
            C0904lD c0904lD3 = c0860kD.f12770f;
            if (c0860kD2 == null) {
                c0904lD = m(abstractC0519ce, c0904lD3);
            } else {
                C0904lD x2 = x(abstractC0519ce, c0860kD2, j6);
                if (x2 == null) {
                    if (!r(c0860kD2)) {
                        break;
                    }
                    return false;
                }
                if (c0904lD3.f12919b != x2.f12919b || !c0904lD3.f12918a.equals(x2.f12918a)) {
                    break;
                }
                c0904lD = x2;
            }
            long j9 = c0904lD.f12920c;
            long j10 = c0904lD3.f12920c;
            if (j10 == j9) {
                c0904lD2 = c0904lD;
                z5 = false;
                z6 = true;
            } else {
                z5 = false;
                z6 = true;
                c0904lD2 = new C0904lD(c0904lD.f12918a, c0904lD.f12919b, j10, c0904lD.f12921d, c0904lD.e, c0904lD.f12922f, c0904lD.g, c0904lD.f12923h);
            }
            c0860kD.f12770f = c0904lD2;
            long j11 = c0904lD3.e;
            if (j11 != -9223372036854775807L) {
                long j12 = c0904lD.e;
                if (j11 != j12) {
                    Object obj = c0860kD.f12766a;
                    if (obj instanceof C0644fF) {
                        long j13 = c0904lD2.f12921d;
                        if (j13 == -9223372036854775807L) {
                            j13 = Long.MIN_VALUE;
                        }
                        ((C0644fF) obj).f12116o = j13;
                    }
                    if (j12 == -9223372036854775807L) {
                        j8 = Long.MAX_VALUE;
                    } else {
                        j8 = c0860kD.f12778o + j12;
                    }
                    if (c0860kD == this.f13104i && (j7 == Long.MIN_VALUE || j7 >= j8)) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (r(c0860kD) || z7) {
                        return z5;
                    }
                    return z6;
                }
            }
            c0860kD2 = c0860kD;
            c0860kD = c0860kD.f12775l;
        }
    }

    public final boolean u(AbstractC0519ce abstractC0519ce, int i6) {
        this.f13102f = i6;
        return f(abstractC0519ce);
    }

    public final boolean v(AbstractC0519ce abstractC0519ce, boolean z5) {
        this.g = z5;
        return f(abstractC0519ce);
    }

    public final long w(Object obj) {
        for (int i6 = 0; i6 < this.f13109n.size(); i6++) {
            C0860kD c0860kD = (C0860kD) this.f13109n.get(i6);
            if (c0860kD.f12767b.equals(obj)) {
                return c0860kD.f12770f.f12918a.f15147d;
            }
        }
        return -1L;
    }

    public final C0904lD x(AbstractC0519ce abstractC0519ce, C0860kD c0860kD, long j6) {
        int i6;
        AbstractC0519ce abstractC0519ce2;
        long j7;
        C0292Gd c0292Gd;
        long j8;
        int i7;
        Object obj;
        long j9;
        long j10;
        long j11;
        long w5;
        C0904lD c0904lD = c0860kD.f12770f;
        long j12 = (c0860kD.f12778o + c0904lD.e) - j6;
        boolean z5 = c0904lD.f12922f;
        C0292Gd c0292Gd2 = this.f13098a;
        long j13 = c0904lD.f12920c;
        C1389wF c1389wF = c0904lD.f12918a;
        if (z5) {
            int i8 = abstractC0519ce.i(abstractC0519ce.a(c1389wF.f15144a), this.f13098a, this.f13099b, this.f13102f, this.g);
            if (i8 != -1) {
                int i9 = abstractC0519ce.d(i8, c0292Gd2, true).f8333c;
                Object obj2 = c0292Gd2.f8332b;
                obj2.getClass();
                if (abstractC0519ce.e(i9, this.f13099b, 0L).f9848k == i8) {
                    Pair m5 = abstractC0519ce.m(this.f13099b, this.f13098a, i9, -9223372036854775807L, Math.max(0L, j12));
                    if (m5 != null) {
                        Object obj3 = m5.first;
                        long longValue = ((Long) m5.second).longValue();
                        C0860kD c0860kD2 = c0860kD.f12775l;
                        if (c0860kD2 != null && c0860kD2.f12767b.equals(obj3)) {
                            w5 = c0860kD2.f12770f.f12918a.f15147d;
                        } else {
                            w5 = w(obj3);
                            if (w5 == -1) {
                                w5 = this.e;
                                this.e = 1 + w5;
                            }
                        }
                        j10 = -9223372036854775807L;
                        j11 = longValue;
                        obj = obj3;
                        j9 = w5;
                    }
                } else {
                    obj = obj2;
                    j9 = c1389wF.f15147d;
                    j10 = 0;
                    j11 = 0;
                }
                C1389wF b2 = b(abstractC0519ce, obj, j9, this.f13099b, this.f13098a);
                if (j10 != -9223372036854775807L && j13 != -9223372036854775807L) {
                    abstractC0519ce.n(c1389wF.f15144a, c0292Gd2).f8335f.getClass();
                    c0292Gd2.f8335f.getClass();
                }
                return y(abstractC0519ce, b2, j10, j11);
            }
            return null;
        }
        abstractC0519ce.n(c1389wF.f15144a, c0292Gd2);
        boolean b6 = c1389wF.b();
        Object obj4 = c1389wF.f15144a;
        if (b6) {
            C0591e6 c0591e6 = c0292Gd2.f8335f;
            int i10 = c1389wF.f15145b;
            if (c0591e6.a(i10).f11278a != -1) {
                C0410a a6 = c0292Gd2.f8335f.a(i10);
                int i11 = c1389wF.f15146c;
                do {
                    i11++;
                    int[] iArr = a6.f11281d;
                    if (i11 >= iArr.length || (i7 = iArr[i11]) == 0) {
                        break;
                    }
                } while (i7 != 1);
                if (i11 < 0) {
                    return z(abstractC0519ce, c1389wF.f15144a, i10, i11, c0904lD.f12920c, c1389wF.f15147d);
                }
                if (j13 == -9223372036854775807L) {
                    int i12 = c0292Gd2.f8333c;
                    long max = Math.max(0L, j12);
                    abstractC0519ce2 = abstractC0519ce;
                    c0292Gd = c0292Gd2;
                    j7 = 0;
                    Pair m6 = abstractC0519ce2.m(this.f13099b, c0292Gd, i12, -9223372036854775807L, max);
                    if (m6 == null) {
                        return null;
                    }
                    j8 = ((Long) m6.second).longValue();
                } else {
                    abstractC0519ce2 = abstractC0519ce;
                    j7 = 0;
                    c0292Gd = c0292Gd2;
                    j8 = j13;
                }
                abstractC0519ce2.n(obj4, c0292Gd);
                C0591e6 c0591e62 = c0292Gd.f8335f;
                int i13 = c1389wF.f15145b;
                c0591e62.a(i13).getClass();
                c0292Gd.f8335f.a(i13).getClass();
                return a(abstractC0519ce2, c1389wF.f15144a, Math.max(j7, j8), c0904lD.f12920c, c1389wF.f15147d);
            }
            return null;
        }
        int i14 = c1389wF.e;
        if (i14 != -1) {
            c0292Gd2.f8335f.getClass();
            if (i14 == -1) {
                c0292Gd2.f8335f.a(-1);
                int i15 = C0410a.f11277f;
            }
        }
        C0410a a7 = c0292Gd2.f8335f.a(i14);
        int i16 = 0;
        while (true) {
            int[] iArr2 = a7.f11281d;
            if (i16 >= iArr2.length || (i6 = iArr2[i16]) == 0 || i6 == 1) {
                break;
            }
            i16++;
        }
        c0292Gd2.c(i14);
        if (i16 != c0292Gd2.f8335f.a(i14).f11278a) {
            return z(abstractC0519ce, c1389wF.f15144a, c1389wF.e, i16, c0904lD.e, c1389wF.f15147d);
        }
        abstractC0519ce.n(obj4, c0292Gd2);
        c0292Gd2.f8335f.a(i14).getClass();
        c0292Gd2.f8335f.a(i14).getClass();
        return a(abstractC0519ce, c1389wF.f15144a, 0L, c0904lD.e, c1389wF.f15147d);
    }

    public final C0904lD y(AbstractC0519ce abstractC0519ce, C1389wF c1389wF, long j6, long j7) {
        abstractC0519ce.n(c1389wF.f15144a, this.f13098a);
        if (c1389wF.b()) {
            return z(abstractC0519ce, c1389wF.f15144a, c1389wF.f15145b, c1389wF.f15146c, j6, c1389wF.f15147d);
        }
        return a(abstractC0519ce, c1389wF.f15144a, j7, j6, c1389wF.f15147d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r4.f8335f.getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0904lD z(AbstractC0519ce abstractC0519ce, Object obj, int i6, int i7, long j6, long j7) {
        int i8;
        C1389wF c1389wF = new C1389wF(obj, i6, i7, j7, -1);
        C0292Gd c0292Gd = this.f13098a;
        long a6 = abstractC0519ce.n(obj, c0292Gd).a(i6, i7);
        C0410a a7 = c0292Gd.f8335f.a(i6);
        int i9 = 0;
        while (true) {
            int[] iArr = a7.f11281d;
            if (i9 >= iArr.length || (i8 = iArr[i9]) == 0 || i8 == 1) {
                break;
            }
            i9++;
        }
        c0292Gd.c(i6);
        long j8 = 0;
        if (a6 != -9223372036854775807L && a6 <= 0) {
            j8 = Math.max(0L, (-1) + a6);
        }
        return new C0904lD(c1389wF, j8, j6, -9223372036854775807L, a6, false, false, false);
    }
}
