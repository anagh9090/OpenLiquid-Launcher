package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.Jd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0311Jd implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8903k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0323Ld f8904l;

    public /* synthetic */ RunnableC0311Jd(TextureViewSurfaceTextureListenerC0323Ld textureViewSurfaceTextureListenerC0323Ld, int i6) {
        this.f8903k = i6;
        this.f8904l = textureViewSurfaceTextureListenerC0323Ld;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8903k) {
            case 0:
                C0347Pd c0347Pd = this.f8904l.f9184z;
                if (c0347Pd != null) {
                    c0347Pd.d();
                    return;
                }
                return;
            case 1:
                C0347Pd c0347Pd2 = this.f8904l.f9184z;
                if (c0347Pd2 != null) {
                    RunnableC0341Od runnableC0341Od = c0347Pd2.f9722o;
                    runnableC0341Od.f9618l = false;
                    com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
                    f6.removeCallbacks(runnableC0341Od);
                    f6.postDelayed(runnableC0341Od, 250L);
                    f6.post(new RunnableC0335Nd(c0347Pd2, 1));
                    return;
                }
                return;
            case 2:
                TextureViewSurfaceTextureListenerC0323Ld textureViewSurfaceTextureListenerC0323Ld = this.f8904l;
                C0347Pd c0347Pd3 = textureViewSurfaceTextureListenerC0323Ld.f9184z;
                if (c0347Pd3 != null) {
                    c0347Pd3.c("pause", new String[0]);
                    c0347Pd3.b();
                    c0347Pd3.f9725r = false;
                    textureViewSurfaceTextureListenerC0323Ld.f9184z.g();
                    return;
                }
                return;
            case 3:
                TextureViewSurfaceTextureListenerC0323Ld textureViewSurfaceTextureListenerC0323Ld2 = this.f8904l;
                C0347Pd c0347Pd4 = textureViewSurfaceTextureListenerC0323Ld2.f9184z;
                if (c0347Pd4 != null) {
                    if (!textureViewSurfaceTextureListenerC0323Ld2.f9169A) {
                        c0347Pd4.f9720m.setVisibility(4);
                        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0335Nd(c0347Pd4, 0));
                        textureViewSurfaceTextureListenerC0323Ld2.f9169A = true;
                    }
                    textureViewSurfaceTextureListenerC0323Ld2.f9184z.e();
                    return;
                }
                return;
            default:
                C0347Pd c0347Pd5 = this.f8904l.f9184z;
                if (c0347Pd5 != null) {
                    c0347Pd5.c("pause", new String[0]);
                    c0347Pd5.b();
                    c0347Pd5.f9725r = false;
                    return;
                }
                return;
        }
    }
}
