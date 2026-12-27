package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* renamed from: com.google.android.gms.internal.ads.ra, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1171ra implements InterfaceC0271Dd, InterfaceC0786ij {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0264Cd f13955k;

    public /* synthetic */ C1171ra(C0264Cd c0264Cd) {
        this.f13955k = c0264Cd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        C0264Cd c0264Cd = this.f13955k;
        try {
            P2.e eVar = A1.r.f67A.f69b;
            P2.e.l(context, (AdOverlayInfoParcel) c0264Cd.f7474k.get(), true);
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
        this.f13955k.c(new Exception("Cannot get Javascript Engine"));
    }
}
