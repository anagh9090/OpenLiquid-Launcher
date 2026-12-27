package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.ae, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0432ae implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11336k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f11337l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f11338m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f11339n;

    public /* synthetic */ RunnableC0432ae(Object obj, boolean z5, long j6, int i6) {
        this.f11336k = i6;
        this.f11339n = obj;
        this.f11337l = z5;
        this.f11338m = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11336k) {
            case 0:
                ((TextureViewSurfaceTextureListenerC0563de) this.f11339n).f11849m.X(this.f11338m, this.f11337l);
                return;
            case 1:
                ((InterfaceC0306Ie) this.f11339n).X(this.f11338m, this.f11337l);
                return;
            default:
                ((C0390We) this.f11339n).f10820k.X(this.f11338m, this.f11337l);
                return;
        }
    }
}
