package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;

/* loaded from: classes.dex */
public final class HD implements AF, CE {

    /* renamed from: k, reason: collision with root package name */
    public final C1537zo f8547k;

    /* renamed from: l, reason: collision with root package name */
    public final C0292Gd f8548l;

    /* renamed from: m, reason: collision with root package name */
    public final C0353Qd f8549m;

    /* renamed from: n, reason: collision with root package name */
    public final C0679g6 f8550n;

    /* renamed from: o, reason: collision with root package name */
    public final SparseArray f8551o;

    /* renamed from: p, reason: collision with root package name */
    public C1140qm f8552p;

    /* renamed from: q, reason: collision with root package name */
    public BD f8553q;

    /* renamed from: r, reason: collision with root package name */
    public C0530cp f8554r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f8555s;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.g6, java.lang.Object] */
    public HD(C1537zo c1537zo) {
        c1537zo.getClass();
        this.f8547k = c1537zo;
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        this.f8552p = new C1140qm(myLooper == null ? Looper.getMainLooper() : myLooper, c1537zo, new FD(15));
        C0292Gd c0292Gd = new C0292Gd();
        this.f8548l = c0292Gd;
        this.f8549m = new C0353Qd();
        ?? obj = new Object();
        obj.f12238k = c0292Gd;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        obj.f12239l = Iu.f8795o;
        obj.f12240m = Nu.f9516q;
        this.f8550n = obj;
        this.f8551o = new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.AF
    public final void a(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        i(k(i6, c1389wF), 1002, new FD(17));
    }

    public final void b(BD bd, Looper looper) {
        boolean z5 = true;
        if (this.f8553q != null && !((AbstractC1191ru) this.f8550n.f12239l).isEmpty()) {
            z5 = false;
        }
        K.W(z5);
        bd.getClass();
        this.f8553q = bd;
        this.f8554r = this.f8547k.a(looper, null);
        C1140qm c1140qm = this.f8552p;
        this.f8552p = new C1140qm(c1140qm.f13881d, looper, c1140qm.f13878a, new C1064oy(this, bd, false), c1140qm.f13884i);
    }

    @Override // com.google.android.gms.internal.ads.AF
    public final void c(int i6, C1389wF c1389wF, C1257tF c1257tF) {
        DD k5 = k(i6, c1389wF);
        i(k5, 1004, new C0620es(k5, c1257tF));
    }

    @Override // com.google.android.gms.internal.ads.AF
    public final void d(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        i(k(i6, c1389wF), 1001, new FD(19));
    }

    public final DD e() {
        return j((C1389wF) this.f8550n.f12241n);
    }

    @Override // com.google.android.gms.internal.ads.AF
    public final void f(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF, IOException iOException, boolean z5) {
        DD k5 = k(i6, c1389wF);
        i(k5, 1003, new Cl(k5, c0994nF, c1257tF, iOException, z5));
    }

    @Override // com.google.android.gms.internal.ads.AF
    public final void g(int i6, C1389wF c1389wF, C0994nF c0994nF, C1257tF c1257tF) {
        i(k(i6, c1389wF), 1000, new Gy(28));
    }

    public final DD h(AbstractC0519ce abstractC0519ce, int i6, C1389wF c1389wF) {
        C1389wF c1389wF2;
        if (true == abstractC0519ce.o()) {
            c1389wF2 = null;
        } else {
            c1389wF2 = c1389wF;
        }
        this.f8547k.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = false;
        if (abstractC0519ce.equals(this.f8553q.e1()) && i6 == this.f8553q.W0()) {
            z5 = true;
        }
        long j6 = 0;
        if (c1389wF2 != null && c1389wF2.b()) {
            if (z5 && this.f8553q.i1() == c1389wF2.f15145b && this.f8553q.j1() == c1389wF2.f15146c) {
                j6 = this.f8553q.l1();
            }
        } else if (z5) {
            BD bd = this.f8553q;
            bd.f7297n.a();
            ZC zc = bd.f7296m;
            zc.v1();
            j6 = zc.k1(zc.f11168b0);
        } else if (!abstractC0519ce.o()) {
            abstractC0519ce.e(i6, this.f8549m, 0L).getClass();
            j6 = AbstractC1230sp.x(0L);
        }
        long j7 = j6;
        C1389wF c1389wF3 = (C1389wF) this.f8550n.f12241n;
        AbstractC0519ce e12 = this.f8553q.e1();
        int W02 = this.f8553q.W0();
        long l12 = this.f8553q.l1();
        BD bd2 = this.f8553q;
        bd2.f7297n.a();
        ZC zc2 = bd2.f7296m;
        zc2.v1();
        return new DD(elapsedRealtime, abstractC0519ce, i6, c1389wF2, j7, e12, W02, c1389wF3, l12, AbstractC1230sp.x(zc2.f11168b0.f14253p));
    }

    public final void i(DD dd, int i6, Ul ul) {
        this.f8551o.put(i6, dd);
        C1140qm c1140qm = this.f8552p;
        c1140qm.c(i6, ul);
        c1140qm.b();
    }

    public final DD j(C1389wF c1389wF) {
        AbstractC0519ce abstractC0519ce;
        this.f8553q.getClass();
        if (c1389wF == null) {
            abstractC0519ce = null;
        } else {
            abstractC0519ce = (AbstractC0519ce) ((Nu) this.f8550n.f12240m).get(c1389wF);
        }
        if (c1389wF != null && abstractC0519ce != null) {
            return h(abstractC0519ce, abstractC0519ce.n(c1389wF.f15144a, this.f8548l).f8333c, c1389wF);
        }
        int W02 = this.f8553q.W0();
        AbstractC0519ce e12 = this.f8553q.e1();
        if (W02 >= e12.c()) {
            e12 = AbstractC0519ce.f11622a;
        }
        return h(e12, W02, null);
    }

    public final DD k(int i6, C1389wF c1389wF) {
        BD bd = this.f8553q;
        bd.getClass();
        if (c1389wF != null) {
            if (((AbstractC0519ce) ((Nu) this.f8550n.f12240m).get(c1389wF)) != null) {
                return j(c1389wF);
            }
            return h(AbstractC0519ce.f11622a, i6, c1389wF);
        }
        AbstractC0519ce e12 = bd.e1();
        if (i6 >= e12.c()) {
            e12 = AbstractC0519ce.f11622a;
        }
        return h(e12, i6, null);
    }

    public final DD l() {
        return j((C1389wF) this.f8550n.f12243p);
    }

    public final void m(AbstractC0320La abstractC0320La) {
        DD e;
        C1389wF c1389wF;
        if ((abstractC0320La instanceof PC) && (c1389wF = ((PC) abstractC0320La).f9701r) != null) {
            e = j(c1389wF);
        } else {
            e = e();
        }
        i(e, 10, new C1103pt(e, abstractC0320La, 12));
    }
}
