package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Qk {

    /* renamed from: a, reason: collision with root package name */
    public final Ch f9858a;

    /* renamed from: b, reason: collision with root package name */
    public final Qi f9859b;

    /* renamed from: c, reason: collision with root package name */
    public final Sh f9860c;

    /* renamed from: d, reason: collision with root package name */
    public final Yh f9861d;
    public final C0480bi e;

    /* renamed from: f, reason: collision with root package name */
    public final C1179ri f9862f;
    public final Executor g;

    /* renamed from: h, reason: collision with root package name */
    public final Pi f9863h;

    /* renamed from: i, reason: collision with root package name */
    public final C1046og f9864i;

    /* renamed from: j, reason: collision with root package name */
    public final A1.a f9865j;

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0376Uc f9866k;

    /* renamed from: l, reason: collision with root package name */
    public final L4 f9867l;

    /* renamed from: m, reason: collision with root package name */
    public final C1004ni f9868m;

    /* renamed from: n, reason: collision with root package name */
    public final Qm f9869n;

    /* renamed from: o, reason: collision with root package name */
    public final Nr f9870o;

    /* renamed from: p, reason: collision with root package name */
    public final C0875kl f9871p;

    /* renamed from: q, reason: collision with root package name */
    public final C0521cg f9872q;

    /* renamed from: r, reason: collision with root package name */
    public final Uk f9873r;

    public Qk(Ch ch, Sh sh, Yh yh, C0480bi c0480bi, C1179ri c1179ri, Executor executor, Pi pi, C1046og c1046og, A1.a aVar, InterfaceC0376Uc interfaceC0376Uc, L4 l42, C1004ni c1004ni, Qm qm, Nr nr, C0875kl c0875kl, Qi qi, C0521cg c0521cg, Uk uk) {
        this.f9858a = ch;
        this.f9860c = sh;
        this.f9861d = yh;
        this.e = c0480bi;
        this.f9862f = c1179ri;
        this.g = executor;
        this.f9863h = pi;
        this.f9864i = c1046og;
        this.f9865j = aVar;
        this.f9866k = interfaceC0376Uc;
        this.f9867l = l42;
        this.f9868m = c1004ni;
        this.f9869n = qm;
        this.f9870o = nr;
        this.f9871p = c0875kl;
        this.f9859b = qi;
        this.f9872q = c0521cg;
        this.f9873r = uk;
    }

    public static final C0264Cd b(C0354Qe c0354Qe, String str, String str2) {
        C0264Cd c0264Cd = new C0264Cd();
        c0354Qe.f9850k.f10198x.f10826q = new E9(c0264Cd);
        c0354Qe.H(str, str2);
        return c0264Cd;
    }

    public final void a(C0354Qe c0354Qe, boolean z5, C1076p9 c1076p9) {
        J4 j42;
        c0354Qe.f9850k.f10198x.r(new InterfaceC0005a() { // from class: com.google.android.gms.internal.ads.Mk
            @Override // B1.InterfaceC0005a
            public final void y() {
                Qk.this.f9858a.y();
            }
        }, this.f9861d, this.e, new InterfaceC0682g9() { // from class: com.google.android.gms.internal.ads.Nk
            @Override // com.google.android.gms.internal.ads.InterfaceC0682g9
            public final void j(String str, String str2) {
                Qk.this.f9862f.j(str, str2);
            }
        }, new C1533zk(2, this), z5, c1076p9, this.f9865j, new Yi(5, this), this.f9866k, this.f9869n, this.f9870o, this.f9871p, null, this.f9859b, null, null, null, this.f9872q);
        c0354Qe.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.gms.internal.ads.Ok
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Qk qk = Qk.this;
                qk.getClass();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d9)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
                    qk.f9873r.f10463a = motionEvent;
                }
                qk.f9865j.f3b = true;
                if (view != null) {
                    view.performClick();
                    return false;
                }
                return false;
            }
        });
        c0354Qe.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.internal.ads.Pk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Qk.this.f9865j.f3b = true;
            }
        });
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14655q2)).booleanValue() && (j42 = this.f9867l.f9146b) != null) {
            j42.b(c0354Qe);
        }
        Pi pi = this.f9863h;
        Executor executor = this.g;
        pi.f1(c0354Qe, executor);
        pi.f1(new C1006nk(c0354Qe, 2), executor);
        pi.i1(c0354Qe);
        c0354Qe.K0("/trackActiveViewUnit", new C0812j9(4, this, c0354Qe));
        C1046og c1046og = this.f9864i;
        c1046og.getClass();
        c1046og.f13409t = new WeakReference(c0354Qe);
    }
}
