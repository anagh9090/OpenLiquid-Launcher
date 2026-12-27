package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.be, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0476be implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11475k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0563de f11476l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f11477m;

    public /* synthetic */ RunnableC0476be(TextureViewSurfaceTextureListenerC0563de textureViewSurfaceTextureListenerC0563de, String str, int i6) {
        this.f11475k = i6;
        this.f11476l = textureViewSurfaceTextureListenerC0563de;
        this.f11477m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11475k) {
            case 0:
                C0347Pd c0347Pd = this.f11476l.f11852p;
                if (c0347Pd != null) {
                    c0347Pd.c("exception", "what", "ExoPlayerAdapter exception", "extra", this.f11477m);
                    return;
                }
                return;
            default:
                C0347Pd c0347Pd2 = this.f11476l.f11852p;
                if (c0347Pd2 != null) {
                    c0347Pd2.c("error", "what", "ExoPlayerAdapter error", "extra", this.f11477m);
                    return;
                }
                return;
        }
    }
}
