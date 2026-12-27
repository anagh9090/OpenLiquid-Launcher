package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0048w;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.ul, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1314ul extends AbstractBinderC0048w {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Yi f14880k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1358vl f14881l;

    public BinderC1314ul(C1358vl c1358vl, Yi yi) {
        this.f14880k = yi;
        this.f14881l = c1358vl;
    }

    @Override // B1.InterfaceC0050x
    public final void D(int i6) {
        long j6 = this.f14881l.f15027a;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdFailedToLoad";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }

    @Override // B1.InterfaceC0050x
    public final void d() {
        long j6 = this.f14881l.f15027a;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdLoaded";
        yi.t0(c0679g6);
    }

    @Override // B1.InterfaceC0050x
    public final void g() {
    }

    @Override // B1.InterfaceC0050x
    public final void h() {
    }

    @Override // B1.InterfaceC0050x
    public final void i() {
        long j6 = this.f14881l.f15027a;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdOpened";
        yi.t0(c0679g6);
    }

    @Override // B1.InterfaceC0050x
    public final void j() {
        long j6 = this.f14881l.f15027a;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdClosed";
        yi.t0(c0679g6);
    }

    @Override // B1.InterfaceC0050x
    public final void k() {
    }

    @Override // B1.InterfaceC0050x
    public final void q(B1.A0 a02) {
        long j6 = this.f14881l.f15027a;
        int i6 = a02.f289k;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdFailedToLoad";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }

    @Override // B1.InterfaceC0050x
    public final void r() {
        long j6 = this.f14881l.f15027a;
        Yi yi = this.f14880k;
        C0679g6 c0679g6 = new C0679g6("interstitial");
        c0679g6.f12238k = Long.valueOf(j6);
        c0679g6.f12240m = "onAdClicked";
        String b2 = C0679g6.b(c0679g6);
        C1427x9 c1427x9 = (C1427x9) yi.f11062l;
        Parcel Q5 = c1427x9.Q();
        Q5.writeString(b2);
        c1427x9.s2(Q5, 1);
    }
}
