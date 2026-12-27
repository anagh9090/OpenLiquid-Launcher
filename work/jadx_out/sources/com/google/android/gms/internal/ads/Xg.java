package com.google.android.gms.internal.ads;

import B1.C0031n;

/* loaded from: classes.dex */
public final /* synthetic */ class Xg implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10944k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0031n f10945l;

    public /* synthetic */ Xg(C0031n c0031n, int i6) {
        this.f10944k = i6;
        this.f10945l = c0031n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10944k) {
            case 0:
                this.f10945l.w(new Xl(3));
                return;
            default:
                ((Ao) ((Qq) ((C0679g6) this.f10945l.f433p).f12240m).f9901m).a0();
                return;
        }
    }
}
