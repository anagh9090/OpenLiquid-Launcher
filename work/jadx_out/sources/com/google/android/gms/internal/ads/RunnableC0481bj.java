package com.google.android.gms.internal.ads;

import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.bj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0481bj implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11487k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0306Ie f11488l;

    public /* synthetic */ RunnableC0481bj(InterfaceC0306Ie interfaceC0306Ie, int i6) {
        this.f11487k = i6;
        this.f11488l = interfaceC0306Ie;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, r.j] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11487k) {
            case 0:
                this.f11488l.destroy();
                return;
            case 1:
                this.f11488l.a("onSdkImpression", new C2044j(0));
                return;
            default:
                this.f11488l.destroy();
                return;
        }
    }
}
