package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;

/* renamed from: com.google.android.gms.internal.ads.sF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1213sF extends AbstractC0776iF {

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0557dF f14082k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f14083l;

    /* renamed from: m, reason: collision with root package name */
    public final C0353Qd f14084m;

    /* renamed from: n, reason: collision with root package name */
    public final C0292Gd f14085n;

    /* renamed from: o, reason: collision with root package name */
    public C1126qF f14086o;

    /* renamed from: p, reason: collision with root package name */
    public C1082pF f14087p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14088q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14089r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14090s;

    public C1213sF(AbstractC0557dF abstractC0557dF, boolean z5) {
        boolean z6;
        this.f14082k = abstractC0557dF;
        if (z5) {
            abstractC0557dF.q();
            z6 = true;
        } else {
            z6 = false;
        }
        this.f14083l = z6;
        this.f14084m = new C0353Qd();
        this.f14085n = new C0292Gd();
        abstractC0557dF.d();
        this.f14086o = new C1126qF(new C1169rF(abstractC0557dF.c()), C0353Qd.f9838m, C1126qF.e);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void a(InterfaceC1345vF interfaceC1345vF) {
        C1082pF c1082pF = (C1082pF) interfaceC1345vF;
        InterfaceC1345vF interfaceC1345vF2 = c1082pF.f13539n;
        if (interfaceC1345vF2 != null) {
            AbstractC0557dF abstractC0557dF = c1082pF.f13538m;
            abstractC0557dF.getClass();
            abstractC0557dF.a(interfaceC1345vF2);
        }
        if (interfaceC1345vF == this.f14087p) {
            this.f14087p = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final C1337v7 c() {
        return this.f14082k.c();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void d() {
        this.f14082k.d();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void j(C1258tG c1258tG) {
        this.f12501j = c1258tG;
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        K.w(myLooper);
        this.f12500i = new Handler(myLooper, null);
        if (!this.f14083l) {
            this.f14088q = true;
            t(null, this.f14082k);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0776iF, com.google.android.gms.internal.ads.AbstractC0557dF
    public final void m() {
        this.f14089r = false;
        this.f14088q = false;
        super.m();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void p(C1337v7 c1337v7) {
        if (this.f14090s) {
            C1126qF c1126qF = this.f14086o;
            this.f14086o = new C1126qF(new C1431xD(this.f14086o.f12924b, c1337v7), c1126qF.f13804c, c1126qF.f13805d);
        } else {
            this.f14086o = new C1126qF(new C1169rF(c1337v7), C0353Qd.f9838m, C1126qF.e);
        }
        this.f14082k.p(c1337v7);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void q() {
        this.f14082k.q();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void r() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e  */
    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(Integer num, AbstractC0557dF abstractC0557dF, AbstractC0519ce abstractC0519ce) {
        long j6;
        C1126qF c1126qF;
        C1082pF c1082pF;
        Object obj;
        Object obj2;
        C1126qF c1126qF2;
        C1389wF c1389wF = null;
        if (this.f14089r) {
            C1126qF c1126qF3 = this.f14086o;
            this.f14086o = new C1126qF(abstractC0519ce, c1126qF3.f13804c, c1126qF3.f13805d);
            C1082pF c1082pF2 = this.f14087p;
            if (c1082pF2 != null) {
                y(c1082pF2.f13541p);
            }
        } else if (abstractC0519ce.o()) {
            if (this.f14090s) {
                C1126qF c1126qF4 = this.f14086o;
                c1126qF2 = new C1126qF(abstractC0519ce, c1126qF4.f13804c, c1126qF4.f13805d);
            } else {
                c1126qF2 = new C1126qF(abstractC0519ce, C0353Qd.f9838m, C1126qF.e);
            }
            this.f14086o = c1126qF2;
        } else {
            C0353Qd c0353Qd = this.f14084m;
            abstractC0519ce.e(0, c0353Qd, 0L);
            Object obj3 = c0353Qd.f9840a;
            C1082pF c1082pF3 = this.f14087p;
            if (c1082pF3 != null) {
                this.f14086o.n(c1082pF3.f13536k.f15144a, this.f14085n);
                this.f14086o.e(0, c0353Qd, 0L);
                long j7 = c1082pF3.f13537l;
                if (j7 != 0) {
                    j6 = j7;
                    Pair l2 = abstractC0519ce.l(this.f14084m, this.f14085n, 0, j6);
                    Object obj4 = l2.first;
                    long longValue = ((Long) l2.second).longValue();
                    if (!this.f14090s) {
                        C1126qF c1126qF5 = this.f14086o;
                        c1126qF = new C1126qF(abstractC0519ce, c1126qF5.f13804c, c1126qF5.f13805d);
                    } else {
                        c1126qF = new C1126qF(abstractC0519ce, obj3, obj4);
                    }
                    this.f14086o = c1126qF;
                    c1082pF = this.f14087p;
                    if (c1082pF != null && y(longValue)) {
                        C1389wF c1389wF2 = c1082pF.f13536k;
                        obj = this.f14086o.f13805d;
                        obj2 = c1389wF2.f15144a;
                        if (obj != null && obj2.equals(C1126qF.e)) {
                            obj2 = this.f14086o.f13805d;
                        }
                        c1389wF = c1389wF2.a(obj2);
                    }
                }
            }
            j6 = 0;
            Pair l22 = abstractC0519ce.l(this.f14084m, this.f14085n, 0, j6);
            Object obj42 = l22.first;
            long longValue2 = ((Long) l22.second).longValue();
            if (!this.f14090s) {
            }
            this.f14086o = c1126qF;
            c1082pF = this.f14087p;
            if (c1082pF != null) {
                C1389wF c1389wF22 = c1082pF.f13536k;
                obj = this.f14086o.f13805d;
                obj2 = c1389wF22.f15144a;
                if (obj != null) {
                    obj2 = this.f14086o.f13805d;
                }
                c1389wF = c1389wF22.a(obj2);
            }
        }
        this.f14090s = true;
        this.f14089r = true;
        k(this.f14086o);
        if (c1389wF != null) {
            C1082pF c1082pF4 = this.f14087p;
            c1082pF4.getClass();
            c1082pF4.o(c1389wF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    public final /* bridge */ /* synthetic */ void u(Integer num) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    public final /* synthetic */ void v(Integer num, long j6) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    public final C1389wF w(Integer num, C1389wF c1389wF) {
        Object obj = this.f14086o.f13805d;
        Object obj2 = c1389wF.f15144a;
        if (obj != null && obj.equals(obj2)) {
            obj2 = C1126qF.e;
        }
        return c1389wF.a(obj2);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public final C1082pF b(C1389wF c1389wF, Im im, long j6) {
        boolean z5;
        C1082pF c1082pF = new C1082pF(c1389wF, im, j6);
        if (c1082pF.f13538m == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        AbstractC0557dF abstractC0557dF = this.f14082k;
        c1082pF.f13538m = abstractC0557dF;
        if (this.f14089r) {
            Object obj = this.f14086o.f13805d;
            Object obj2 = c1389wF.f15144a;
            if (obj != null && obj2.equals(C1126qF.e)) {
                obj2 = this.f14086o.f13805d;
            }
            c1082pF.o(c1389wF.a(obj2));
            return c1082pF;
        }
        this.f14087p = c1082pF;
        if (!this.f14088q) {
            this.f14088q = true;
            t(null, abstractC0557dF);
        }
        return c1082pF;
    }

    public final boolean y(long j6) {
        C1082pF c1082pF = this.f14087p;
        int a6 = this.f14086o.a(c1082pF.f13536k.f15144a);
        if (a6 == -1) {
            return false;
        }
        C1126qF c1126qF = this.f14086o;
        C0292Gd c0292Gd = this.f14085n;
        c1126qF.d(a6, c0292Gd, false);
        long j7 = c0292Gd.f8334d;
        if (j7 != -9223372036854775807L && j6 >= j7) {
            j6 = Math.max(0L, j7 - 1);
        }
        c1082pF.f13541p = j6;
        return true;
    }
}
