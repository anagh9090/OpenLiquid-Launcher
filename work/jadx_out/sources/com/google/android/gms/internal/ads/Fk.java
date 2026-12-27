package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: classes.dex */
public final class Fk {

    /* renamed from: a, reason: collision with root package name */
    public final Ch f8211a;

    /* renamed from: b, reason: collision with root package name */
    public final Sh f8212b;

    /* renamed from: c, reason: collision with root package name */
    public final Yh f8213c;

    /* renamed from: d, reason: collision with root package name */
    public final C0480bi f8214d;
    public final C1179ri e;

    /* renamed from: f, reason: collision with root package name */
    public final Qi f8215f;
    public final C0875kl g;

    /* renamed from: h, reason: collision with root package name */
    public final Nr f8216h;

    /* renamed from: i, reason: collision with root package name */
    public final Qm f8217i;

    /* renamed from: j, reason: collision with root package name */
    public final C0521cg f8218j;

    public Fk(Ch ch, Sh sh, Yh yh, C0480bi c0480bi, C1179ri c1179ri, Qi qi, C0875kl c0875kl, Nr nr, Qm qm, C0521cg c0521cg) {
        this.f8211a = ch;
        this.f8212b = sh;
        this.f8213c = yh;
        this.f8214d = c0480bi;
        this.e = c1179ri;
        this.f8215f = qi;
        this.g = c0875kl;
        this.f8216h = nr;
        this.f8217i = qm;
        this.f8218j = c0521cg;
    }

    public final void a(Gk gk, InterfaceC0306Ie interfaceC0306Ie) {
        Ek ek = gk.f8461a;
        Sh sh = this.f8212b;
        Objects.requireNonNull(sh);
        C1533zk c1533zk = new C1533zk(1, sh);
        Ch ch = this.f8211a;
        Yh yh = this.f8213c;
        C0480bi c0480bi = this.f8214d;
        C1179ri c1179ri = this.e;
        Qi qi = this.f8215f;
        synchronized (ek) {
            ek.a(ch, yh, c0480bi, c1179ri, c1533zk);
            ek.f7907p = qi;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.j9)).booleanValue() && interfaceC0306Ie != null && interfaceC0306Ie.J() != null) {
            C0390We J2 = interfaceC0306Ie.J();
            J2.e(this.f8218j, this.f8217i, this.f8216h);
            J2.f(this.f8218j, this.f8217i, this.g);
        }
    }
}
