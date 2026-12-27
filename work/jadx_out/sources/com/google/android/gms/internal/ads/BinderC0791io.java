package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.io, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class BinderC0791io extends AbstractBinderC0275Ea {

    /* renamed from: k, reason: collision with root package name */
    public final Ch f12540k;

    /* renamed from: l, reason: collision with root package name */
    public final Qi f12541l;

    /* renamed from: m, reason: collision with root package name */
    public final Nh f12542m;

    /* renamed from: n, reason: collision with root package name */
    public final Sh f12543n;

    /* renamed from: o, reason: collision with root package name */
    public final Uh f12544o;

    /* renamed from: p, reason: collision with root package name */
    public final C1179ri f12545p;

    /* renamed from: q, reason: collision with root package name */
    public final C0480bi f12546q;

    /* renamed from: r, reason: collision with root package name */
    public final C0437aj f12547r;

    /* renamed from: s, reason: collision with root package name */
    public final C1092pi f12548s;

    /* renamed from: t, reason: collision with root package name */
    public final Lh f12549t;

    public BinderC0791io(Ch ch, Qi qi, Nh nh, Sh sh, Uh uh, C1179ri c1179ri, C0480bi c0480bi, C0437aj c0437aj, C1092pi c1092pi, Lh lh) {
        this.f12540k = ch;
        this.f12541l = qi;
        this.f12542m = nh;
        this.f12543n = sh;
        this.f12544o = uh;
        this.f12545p = c1179ri;
        this.f12546q = c0480bi;
        this.f12547r = c0437aj;
        this.f12548s = c1092pi;
        this.f12549t = lh;
    }

    public void A() {
        this.f12547r.g1(new Si(4, (byte) 0));
    }

    public void K1(InterfaceC0249Ac interfaceC0249Ac) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void L1(String str, String str2) {
        this.f12545p.j(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void M(String str) {
        b1(new B1.A0(0, str, "undefined", null, null));
    }

    public void M0() {
        C0437aj c0437aj = this.f12547r;
        synchronized (c0437aj) {
            c0437aj.g1(new Si(5, (byte) 0));
            c0437aj.f11345m = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void O1(J8 j8, String str) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void X0(int i6, String str) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void a() {
        this.f12540k.y();
        this.f12541l.j0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void b1(B1.A0 a02) {
        this.f12549t.p(K.z(8, a02));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void c() {
        this.f12546q.U2(4);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void c0() {
        this.f12547r.g1(new Si(3, (byte) 0));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void m() {
        this.f12543n.b();
    }

    public void m2(C1481yc c1481yc) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void n() {
        this.f12544o.a0();
    }

    public void o() {
        this.f12542m.f();
        this.f12548s.g1(new Rh(17));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void p() {
        this.f12546q.f0();
        this.f12548s.g1(new Rh(16));
    }

    public void t() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void w1(int i6) {
        b1(new B1.A0(i6, "", "undefined", null, null));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void y(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void z() {
        C0437aj c0437aj = this.f12547r;
        synchronized (c0437aj) {
            try {
                if (!c0437aj.f11345m) {
                    c0437aj.g1(new Si(5, (byte) 0));
                    c0437aj.f11345m = true;
                }
                c0437aj.g1(new Si(6, (byte) 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0282Fa
    public final void n2(B1.A0 a02) {
    }
}
