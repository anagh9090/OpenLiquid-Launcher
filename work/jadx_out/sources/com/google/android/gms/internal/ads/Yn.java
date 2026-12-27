package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class Yn implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final C0739hf f11070a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f11071b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f11072c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f11073d;
    public final C1430xC e;

    /* renamed from: f, reason: collision with root package name */
    public final C1430xC f11074f;
    public final C1430xC g;

    /* renamed from: h, reason: collision with root package name */
    public final C1430xC f11075h;

    /* renamed from: i, reason: collision with root package name */
    public final C1430xC f11076i;

    /* renamed from: j, reason: collision with root package name */
    public final C1430xC f11077j;

    /* renamed from: k, reason: collision with root package name */
    public final C1356vj f11078k;

    /* renamed from: l, reason: collision with root package name */
    public final C1430xC f11079l;

    public Yn(C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7, C1430xC c1430xC8, C1430xC c1430xC9, C1356vj c1356vj, C1430xC c1430xC10) {
        this.f11070a = c0739hf;
        this.f11071b = c1430xC;
        this.f11072c = c1430xC2;
        this.f11073d = c1430xC3;
        this.e = c1430xC4;
        this.f11074f = c1430xC5;
        this.g = c1430xC6;
        this.f11075h = c1430xC7;
        this.f11076i = c1430xC8;
        this.f11077j = c1430xC9;
        this.f11078k = c1356vj;
        this.f11079l = c1430xC10;
    }

    @Override // com.google.android.gms.internal.ads.CC
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Xn e() {
        Context a6 = this.f11070a.a();
        C1188rr c1188rr = (C1188rr) this.f11071b.e();
        Tn tn = (Tn) this.f11072c.e();
        Gh gh = (Gh) this.f11073d.e();
        Mr mr = (Mr) this.e.e();
        Nr nr = (Nr) this.f11074f.e();
        Ug ug = (Ug) this.g.e();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        return new Xn(a6, c1188rr, tn, gh, mr, nr, ug, c0250Ad, (ScheduledExecutorService) this.f11075h.e(), (C0833jn) this.f11076i.e(), (RunnableC1496yr) this.f11077j.e(), this.f11078k.a(), (C0788il) this.f11079l.e());
    }
}
