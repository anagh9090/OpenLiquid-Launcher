package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class CG {

    /* renamed from: m, reason: collision with root package name */
    public static final ExecutorC1478yG f7462m = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final BG f7463a;

    /* renamed from: b, reason: collision with root package name */
    public final C0628f f7464b;

    /* renamed from: c, reason: collision with root package name */
    public final C0846k f7465c;

    /* renamed from: d, reason: collision with root package name */
    public final AG f7466d;
    public final CopyOnWriteArraySet e;

    /* renamed from: f, reason: collision with root package name */
    public C1537zo f7467f;
    public A0 g;

    /* renamed from: h, reason: collision with root package name */
    public XC f7468h;

    /* renamed from: i, reason: collision with root package name */
    public C0530cp f7469i;

    /* renamed from: j, reason: collision with root package name */
    public Pair f7470j;

    /* renamed from: k, reason: collision with root package name */
    public int f7471k;

    /* renamed from: l, reason: collision with root package name */
    public int f7472l;

    public /* synthetic */ CG(Ns ns) {
        BG bg = new BG(this, (Context) ns.f9509l);
        this.f7463a = bg;
        C0628f c0628f = (C0628f) ns.f9510m;
        this.f7464b = c0628f;
        this.f7465c = new C0846k(new C0513cF(this), c0628f);
        AG ag = (AG) ns.f9512o;
        K.w(ag);
        this.f7466d = ag;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.e = copyOnWriteArraySet;
        this.f7472l = 0;
        copyOnWriteArraySet.add(bg);
    }

    public static void a(CG cg, A0 a02, C1537zo c1537zo) {
        boolean z5;
        if (cg.f7472l == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.W(z5);
        cg.f7467f = c1537zo;
        Looper myLooper = Looper.myLooper();
        K.w(myLooper);
        cg.f7469i = c1537zo.a(myLooper, null);
        PD pd = a02.f7142y;
        if (pd == null || !pd.c()) {
            pd = PD.f9703h;
        }
        if (pd.f9706c != 7 || AbstractC1230sp.f14158a < 34) {
        }
        try {
            AG ag = cg.f7466d;
            Objects.requireNonNull(cg.f7469i);
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            Iu iu = Iu.f8795o;
            ag.a();
            Pair pair = cg.f7470j;
            if (pair != null) {
                ((C1054oo) pair.second).getClass();
                throw null;
            }
            throw null;
        } catch (C0331Mf e) {
            throw new C1197s(e, a02);
        }
    }

    public final void b(long j6, long j7) {
        if (this.f7471k == 0) {
            C0846k c0846k = this.f7465c;
            Im im = (Im) c0846k.g;
            int i6 = im.f8763b;
            if (i6 != 0) {
                if (i6 != 0) {
                    long j8 = ((long[]) im.f8765d)[im.f8762a];
                    Long l2 = (Long) ((C1199s1) c0846k.f12731f).c(j8);
                    C0628f c0628f = (C0628f) c0846k.f12729c;
                    if (l2 != null && l2.longValue() != c0846k.f12727a) {
                        c0846k.f12727a = l2.longValue();
                        c0628f.e(2);
                    }
                    int a6 = ((C0628f) c0846k.f12729c).a(j8, j6, j7, c0846k.f12727a, false, (C0584e) c0846k.f12730d);
                    CG cg = (CG) ((C0513cF) c0846k.f12734j).f11616k;
                    if (a6 != 0 && a6 != 1) {
                        if (a6 == 2 || a6 == 3 || a6 == 4) {
                            c0846k.f12728b = j8;
                            im.v();
                            Iterator it = cg.e.iterator();
                            while (it.hasNext()) {
                                BG bg = (BG) it.next();
                                C1110q c1110q = bg.g;
                                bg.f7306h.getClass();
                            }
                            K.w(null);
                            throw null;
                        }
                        return;
                    }
                    c0846k.f12728b = j8;
                    C1265tg c1265tg = (C1265tg) ((C1199s1) c0846k.e).c(im.v());
                    if (c1265tg != null && !c1265tg.equals(C1265tg.f14311d) && !c1265tg.equals((C1265tg) c0846k.f12733i)) {
                        c0846k.f12733i = c1265tg;
                        S s4 = new S();
                        s4.f10057q = c1265tg.f14312a;
                        s4.f10058r = c1265tg.f14313b;
                        s4.b("video/raw");
                        cg.g = new A0(s4);
                        Iterator it2 = cg.e.iterator();
                        while (it2.hasNext()) {
                            BG bg2 = (BG) it2.next();
                            C1110q c1110q2 = bg2.g;
                            bg2.f7306h.getClass();
                        }
                    }
                    int i7 = c0628f.f12080d;
                    c0628f.f12080d = 3;
                    c0628f.f12081f = AbstractC1230sp.u(SystemClock.elapsedRealtime());
                    if (i7 != 3 && cg.f7470j != null) {
                        Iterator it3 = cg.e.iterator();
                        while (it3.hasNext()) {
                            BG bg3 = (BG) it3.next();
                            C1110q c1110q3 = bg3.g;
                            bg3.f7306h.getClass();
                        }
                    }
                    if (cg.f7468h != null) {
                        if (cg.g == null) {
                            new A0(new S());
                        }
                        XC xc = cg.f7468h;
                        K.w(cg.f7467f);
                        System.nanoTime();
                        xc.getClass();
                    }
                    K.w(null);
                    throw null;
                }
                throw new NoSuchElementException();
            }
        }
    }
}
