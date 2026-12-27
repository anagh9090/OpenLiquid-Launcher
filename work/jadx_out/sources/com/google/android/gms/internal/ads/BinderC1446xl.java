package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.xl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1446xl extends AbstractBinderC0284Fc {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1534zl f15444k;

    public BinderC1446xl(C1534zl c1534zl) {
        this.f15444k = c1534zl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void N2(B1.A0 a02) {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        int i6 = a02.f289k;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdFailedToShow";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void a() {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onAdClicked";
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void c() {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onAdImpression";
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void h() {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdClosed";
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void i() {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdOpened";
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void j0(int i6) {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdFailedToShow";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0291Gc
    public final void p1(InterfaceC0249Ac interfaceC0249Ac) {
        C1534zl c1534zl = this.f15444k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onUserEarnedReward";
        c0679g6.f12242o = interfaceC0249Ac.c();
        c0679g6.f12243p = Integer.valueOf(interfaceC0249Ac.a());
        yi.t0(c0679g6);
    }
}
