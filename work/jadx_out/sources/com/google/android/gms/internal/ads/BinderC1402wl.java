package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.wl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1402wl extends AbstractBinderC0310Jc {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1534zl f15199k;

    public BinderC1402wl(C1534zl c1534zl) {
        this.f15199k = c1534zl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void D(int i6) {
        C1534zl c1534zl = this.f15199k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdFailedToLoad";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void h() {
        C1534zl c1534zl = this.f15199k;
        Yi yi = c1534zl.f15900b;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdLoaded";
        yi.t0(c0679g6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0316Kc
    public final void q(B1.A0 a02) {
        C1534zl c1534zl = this.f15199k;
        Yi yi = c1534zl.f15900b;
        int i6 = a02.f289k;
        C0679g6 c0679g6 = new C0679g6("rewarded");
        c0679g6.f12238k = Long.valueOf(c1534zl.f15899a);
        c0679g6.f12240m = "onRewardedAdFailedToLoad";
        c0679g6.f12241n = Integer.valueOf(i6);
        yi.t0(c0679g6);
    }
}
