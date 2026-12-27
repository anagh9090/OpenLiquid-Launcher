package com.google.android.gms.internal.ads;

import W1.InterfaceC0138c;

/* loaded from: classes.dex */
public final class E9 implements InterfaceC0138c, InterfaceC0278Ed, InterfaceC0402Ye {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0264Cd f7881k;

    public /* synthetic */ E9(C0264Cd c0264Cd) {
        this.f7881k = c0264Cd;
    }

    @Override // W1.InterfaceC0138c
    public void f0(T1.b bVar) {
        this.f7881k.c(new RuntimeException("Connection failed."));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public void k(Object obj) {
        this.f7881k.b((InterfaceC0778ia) obj);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        C0264Cd c0264Cd = this.f7881k;
        if (z5) {
            c0264Cd.b(null);
            return;
        }
        c0264Cd.c(new Exception("Ad Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
