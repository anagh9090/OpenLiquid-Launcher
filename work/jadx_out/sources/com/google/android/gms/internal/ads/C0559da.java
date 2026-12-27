package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.da, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0559da implements InterfaceC0278Ed {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11837k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0646fa f11838l;

    public /* synthetic */ C0559da(C0646fa c0646fa, int i6) {
        this.f11837k = i6;
        this.f11838l = c0646fa;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public final void k(Object obj) {
        switch (this.f11837k) {
            case 0:
                com.google.android.gms.ads.internal.util.E.k("Releasing engine reference.");
                this.f11838l.f12119n.o();
                return;
            default:
                V9 v9 = (V9) obj;
                com.google.android.gms.ads.internal.util.E.k("Getting a new session for JS Engine.");
                v9.getClass();
                ((C0264Cd) this.f11838l.f6135k).b(new C0820ja(v9));
                return;
        }
    }
}
