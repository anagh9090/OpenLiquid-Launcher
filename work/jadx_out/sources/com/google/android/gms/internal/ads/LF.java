package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class LF extends AbstractC0557dF {

    /* renamed from: h, reason: collision with root package name */
    public final Vs f9156h;

    /* renamed from: i, reason: collision with root package name */
    public final C1110q f9157i;

    /* renamed from: j, reason: collision with root package name */
    public final int f9158j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f9159k;

    /* renamed from: l, reason: collision with root package name */
    public long f9160l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9161m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f9162n;

    /* renamed from: o, reason: collision with root package name */
    public C1258tG f9163o;

    /* renamed from: p, reason: collision with root package name */
    public C1337v7 f9164p;

    /* renamed from: q, reason: collision with root package name */
    public final C1103pt f9165q;

    public /* synthetic */ LF(C1337v7 c1337v7, Vs vs, C1103pt c1103pt, C0512cE c0512cE, int i6) {
        C1110q c1110q = C1110q.f13736w;
        this.f9164p = c1337v7;
        this.f9156h = vs;
        this.f9165q = c1103pt;
        this.f9157i = c1110q;
        this.f9158j = i6;
        this.f9159k = true;
        this.f9160l = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void a(InterfaceC1345vF interfaceC1345vF) {
        JF jf = (JF) interfaceC1345vF;
        if (jf.f8867C) {
            for (OF of : jf.f8901z) {
                of.n();
                if (of.f9583A != null) {
                    of.f9583A = null;
                    of.f9588f = null;
                }
            }
        }
        Qq qq = jf.f8893r;
        HandlerC1302uG handlerC1302uG = (HandlerC1302uG) qq.f9901m;
        if (handlerC1302uG != null) {
            handlerC1302uG.a(true);
        }
        EF ef = new EF(jf, 3);
        ExecutorService executorService = (ExecutorService) qq.f9900l;
        executorService.execute(ef);
        executorService.shutdown();
        jf.f8898w.removeCallbacksAndMessages(null);
        jf.f8899x = null;
        jf.f8884T = true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final InterfaceC1345vF b(C1389wF c1389wF, Im im, long j6) {
        InterfaceC0447at mo2b = this.f9156h.mo2b();
        C1258tG c1258tG = this.f9163o;
        if (c1258tG != null) {
            mo2b.b(c1258tG);
        }
        C1072p5 c1072p5 = c().f14941b;
        c1072p5.getClass();
        K.w(this.g);
        Bt bt = new Bt((I) this.f9165q.f13715l);
        C0620es c0620es = new C0620es((CopyOnWriteArrayList) this.f11826d.f12062l, c1389wF);
        C1064oy c1064oy = new C1064oy((CopyOnWriteArrayList) this.f11825c.f13484l, c1389wF);
        long u4 = AbstractC1230sp.u(-9223372036854775807L);
        return new JF(c1072p5.f13510a, mo2b, bt, this.f9157i, c0620es, c1064oy, this, im, this.f9158j, u4);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final synchronized C1337v7 c() {
        return this.f9164p;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void j(C1258tG c1258tG) {
        this.f9163o = c1258tG;
        Looper.myLooper().getClass();
        K.w(this.g);
        t();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void m() {
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final synchronized void p(C1337v7 c1337v7) {
        this.f9164p = c1337v7;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void r() {
    }

    public final void s(long j6, boolean z5, boolean z6) {
        if (j6 == -9223372036854775807L) {
            j6 = this.f9160l;
        }
        if (!this.f9159k && this.f9160l == j6 && this.f9161m == z5 && this.f9162n == z6) {
            return;
        }
        this.f9160l = j6;
        this.f9161m = z5;
        this.f9162n = z6;
        this.f9159k = false;
        t();
    }

    public final void t() {
        R4 r42;
        long j6 = this.f9160l;
        boolean z5 = this.f9161m;
        boolean z6 = this.f9162n;
        C1337v7 c6 = c();
        if (z6) {
            r42 = c6.f14942c;
        } else {
            r42 = null;
        }
        AbstractC0519ce sf = new SF(j6, j6, z5, c6, r42);
        if (this.f9159k) {
            sf = new AbstractC0906lF(sf);
        }
        k(sf);
    }
}
