package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ba, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0472ba implements InterfaceC0278Ed, InterfaceC0271Dd {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0690ga f11468k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1320ur f11469l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ W4.h f11470m;

    public /* synthetic */ C0472ba(W4.h hVar, C0690ga c0690ga, InterfaceC1320ur interfaceC1320ur) {
        this.f11468k = c0690ga;
        this.f11469l = interfaceC1320ur;
        this.f11470m = hVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0271Dd, com.google.android.gms.internal.ads.InterfaceC0881kr
    /* renamed from: b */
    public void mo3b() {
        RunnableC1540zr runnableC1540zr;
        com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (failure): Trying to acquire lock");
        synchronized (this.f11470m.f3981b) {
            try {
                com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (failure): Lock acquired");
                this.f11470m.f3980a = 1;
                com.google.android.gms.ads.internal.util.E.k("Failed loading new engine. Marking new engine destroyable.");
                this.f11468k.m();
                if (((Boolean) O7.f9567d.t()).booleanValue() && (runnableC1540zr = (RunnableC1540zr) this.f11470m.f3984f) != null) {
                    InterfaceC1320ur interfaceC1320ur = this.f11469l;
                    interfaceC1320ur.B("Failed loading new engine");
                    interfaceC1320ur.g(false);
                    runnableC1540zr.b(interfaceC1320ur.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (failure): Lock released");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0278Ed
    public /* bridge */ /* synthetic */ void k(Object obj) {
        RunnableC1540zr runnableC1540zr;
        com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (success): Trying to acquire lock");
        synchronized (this.f11470m.f3981b) {
            try {
                com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (success): Lock acquired");
                W4.h hVar = this.f11470m;
                hVar.f3980a = 0;
                C0690ga c0690ga = (C0690ga) hVar.g;
                if (c0690ga != null && this.f11468k != c0690ga) {
                    com.google.android.gms.ads.internal.util.E.k("New JS engine is loaded, marking previous one as destroyable.");
                    ((C0690ga) this.f11470m.g).m();
                }
                this.f11470m.g = this.f11468k;
                if (((Boolean) O7.f9567d.t()).booleanValue() && (runnableC1540zr = (RunnableC1540zr) this.f11470m.f3984f) != null) {
                    InterfaceC1320ur interfaceC1320ur = this.f11469l;
                    interfaceC1320ur.g(true);
                    runnableC1540zr.b(interfaceC1320ur.o());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.E.k("loadNewJavascriptEngine (success): Lock released");
    }
}
