package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Kd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0317Kd implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9061k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f9062l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f9063m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AbstractC0329Md f9064n;

    public /* synthetic */ RunnableC0317Kd(AbstractC0329Md abstractC0329Md, int i6, int i7, int i8) {
        this.f9061k = i8;
        this.f9062l = i6;
        this.f9063m = i7;
        this.f9064n = abstractC0329Md;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9061k) {
            case 0:
                C0347Pd c0347Pd = ((TextureViewSurfaceTextureListenerC0323Ld) this.f9064n).f9184z;
                if (c0347Pd != null) {
                    c0347Pd.h(this.f9062l, this.f9063m);
                    return;
                }
                return;
            default:
                C0347Pd c0347Pd2 = ((TextureViewSurfaceTextureListenerC0563de) this.f9064n).f11852p;
                if (c0347Pd2 != null) {
                    c0347Pd2.h(this.f9062l, this.f9063m);
                    return;
                }
                return;
        }
    }
}
