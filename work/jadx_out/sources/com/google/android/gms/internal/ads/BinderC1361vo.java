package com.google.android.gms.internal.ads;

import B1.InterfaceC0030m0;
import B1.InterfaceC0039r0;
import B1.InterfaceC0044u;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import B1.InterfaceC0054z;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import d2.InterfaceC1722a;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.ads.vo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1361vo extends B1.I {

    /* renamed from: k, reason: collision with root package name */
    public final Context f15039k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0050x f15040l;

    /* renamed from: m, reason: collision with root package name */
    public final Iq f15041m;

    /* renamed from: n, reason: collision with root package name */
    public final C1441xg f15042n;

    /* renamed from: o, reason: collision with root package name */
    public final FrameLayout f15043o;

    /* renamed from: p, reason: collision with root package name */
    public final C0875kl f15044p;

    public BinderC1361vo(Context context, InterfaceC0050x interfaceC0050x, Iq iq, C1441xg c1441xg, C0875kl c0875kl) {
        this.f15039k = context;
        this.f15040l = interfaceC0050x;
        this.f15041m = iq;
        this.f15042n = c1441xg;
        this.f15044p = c0875kl;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        frameLayout.addView(c1441xg.f15429k, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(h().f365m);
        frameLayout.setMinimumWidth(h().f368p);
        this.f15043o = frameLayout;
    }

    @Override // B1.J
    public final void C() {
        W1.w.b("destroy must be called on the main UI thread.");
        Qh qh = this.f15042n.f10205c;
        qh.getClass();
        qh.g1(new C0441an(null, 2));
    }

    @Override // B1.J
    public final void C1(InterfaceC0050x interfaceC0050x) {
        E1.k.g("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void D1() {
    }

    @Override // B1.J
    public final void D2(B1.S0 s02) {
        E1.k.g("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void D3(B1.O o5) {
        Ao ao = this.f15041m.f8776c;
        if (ao != null) {
            ao.w(o5);
        }
    }

    @Override // B1.J
    public final String F() {
        return this.f15042n.f10207f.f7342k;
    }

    @Override // B1.J
    public final void F0(B1.S s4) {
        E1.k.g("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void I() {
        this.f15042n.h();
    }

    @Override // B1.J
    public final void Q1(InterfaceC0044u interfaceC0044u) {
        E1.k.g("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void T1(B7 b7) {
        E1.k.g("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final boolean W2(B1.V0 v02) {
        E1.k.g("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // B1.J
    public final void Y1(boolean z5) {
    }

    @Override // B1.J
    public final boolean b0() {
        return false;
    }

    @Override // B1.J
    public final boolean b3() {
        return false;
    }

    @Override // B1.J
    public final InterfaceC0050x d() {
        return this.f15040l;
    }

    @Override // B1.J
    public final B1.Y0 h() {
        W1.w.b("getAdSize must be called on the main UI thread.");
        return L.f(this.f15039k, Collections.singletonList(this.f15042n.f()));
    }

    @Override // B1.J
    public final void h0() {
        E1.k.g("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final B1.O i() {
        return this.f15041m.f8785n;
    }

    @Override // B1.J
    public final Bundle j() {
        E1.k.g("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // B1.J
    public final InterfaceC0039r0 k() {
        return this.f15042n.f10207f;
    }

    @Override // B1.J
    public final void k3(InterfaceC0417a6 interfaceC0417a6) {
    }

    @Override // B1.J
    public final InterfaceC0045u0 l() {
        return this.f15042n.e();
    }

    @Override // B1.J
    public final void l1() {
        W1.w.b("destroy must be called on the main UI thread.");
        Qh qh = this.f15042n.f10205c;
        qh.getClass();
        qh.g1(new C0533cs(null, 3));
    }

    @Override // B1.J
    public final InterfaceC1722a m() {
        return new d2.b(this.f15043o);
    }

    @Override // B1.J
    public final String s() {
        return this.f15041m.f8778f;
    }

    @Override // B1.J
    public final void t3(boolean z5) {
        E1.k.g("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void u0(InterfaceC0030m0 interfaceC0030m0) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Fa)).booleanValue()) {
            Ao ao = this.f15041m.f8776c;
            if (ao != null) {
                try {
                    if (!interfaceC0030m0.c()) {
                        this.f15044p.b();
                    }
                } catch (RemoteException unused) {
                    E1.k.j(3);
                }
                ao.f7226m.set(interfaceC0030m0);
                return;
            }
            return;
        }
        E1.k.g("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // B1.J
    public final void u1(B1.Y0 y02) {
        W1.w.b("setAdSize must be called on the main UI thread.");
        C1441xg c1441xg = this.f15042n;
        if (c1441xg != null) {
            c1441xg.i(this.f15043o, y02);
        }
    }

    @Override // B1.J
    public final boolean u2() {
        C1441xg c1441xg = this.f15042n;
        if (c1441xg != null && c1441xg.f10204b.f15973q0) {
            return true;
        }
        return false;
    }

    @Override // B1.J
    public final String w() {
        return this.f15042n.f10207f.f7342k;
    }

    @Override // B1.J
    public final void z() {
        W1.w.b("destroy must be called on the main UI thread.");
        Qh qh = this.f15042n.f10205c;
        qh.getClass();
        qh.g1(new C0533cs(null, 4));
    }

    @Override // B1.J
    public final void G() {
    }

    @Override // B1.J
    public final void R() {
    }

    @Override // B1.J
    public final void T() {
    }

    @Override // B1.J
    public final void e0() {
    }

    @Override // B1.J
    public final void i0() {
    }

    @Override // B1.J
    public final void M2(InterfaceC1722a interfaceC1722a) {
    }

    @Override // B1.J
    public final void U0(C1261tc c1261tc) {
    }

    @Override // B1.J
    public final void b2(B1.b1 b1Var) {
    }

    @Override // B1.J
    public final void o1(B1.U u4) {
    }

    @Override // B1.J
    public final void p2(B1.V0 v02, InterfaceC0054z interfaceC0054z) {
    }
}
