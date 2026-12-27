package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.l6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0897l6 extends C0264Cd {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f12887l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Object f12888m;

    public C0897l6(com.bumptech.glide.manager.w wVar) {
        this.f12888m = wVar;
    }

    @Override // com.google.android.gms.internal.ads.C0264Cd, java.util.concurrent.Future
    public boolean cancel(boolean z5) {
        switch (this.f12887l) {
            case 0:
                com.bumptech.glide.manager.w.r((com.bumptech.glide.manager.w) this.f12888m);
                return this.f7474k.cancel(z5);
            default:
                return super.cancel(z5);
        }
    }

    public void d() {
        b(this.f12888m);
    }

    public C0897l6(Object obj) {
        this.f12888m = obj;
    }
}
