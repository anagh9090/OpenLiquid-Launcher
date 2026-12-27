package com.google.android.gms.internal.ads;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.ads.Zd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0407Zd implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11205k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TextureViewSurfaceTextureListenerC0563de f11206l;

    public /* synthetic */ RunnableC0407Zd(TextureViewSurfaceTextureListenerC0563de textureViewSurfaceTextureListenerC0563de, int i6) {
        this.f11205k = i6;
        this.f11206l = textureViewSurfaceTextureListenerC0563de;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f6;
        switch (this.f11205k) {
            case 0:
                C0347Pd c0347Pd = this.f11206l.f11852p;
                if (c0347Pd != null) {
                    c0347Pd.f9720m.setVisibility(4);
                    com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0335Nd(c0347Pd, 0));
                    return;
                }
                return;
            case 1:
                C0347Pd c0347Pd2 = this.f11206l.f11852p;
                if (c0347Pd2 != null) {
                    c0347Pd2.e();
                    return;
                }
                return;
            case 2:
                TextureViewSurfaceTextureListenerC0563de textureViewSurfaceTextureListenerC0563de = this.f11206l;
                C0401Yd c0401Yd = textureViewSurfaceTextureListenerC0563de.f9336l;
                float f7 = 0.0f;
                if (c0401Yd.e) {
                    f6 = 0.0f;
                } else {
                    f6 = c0401Yd.f11053f;
                }
                if (c0401Yd.f11051c) {
                    f7 = f6;
                }
                C0258Be c0258Be = textureViewSurfaceTextureListenerC0563de.f11854r;
                if (c0258Be != null) {
                    try {
                        BD bd = c0258Be.f7326q;
                        if (bd != null) {
                            bd.f7297n.a();
                            ZC zc = bd.f7296m;
                            zc.v1();
                            float max = Math.max(0.0f, Math.min(f7, 1.0f));
                            if (zc.f11162V != max) {
                                zc.f11162V = max;
                                zc.q1(1, 2, Float.valueOf(zc.f11147G.e * max));
                                Gy gy = new Gy(max);
                                C1140qm c1140qm = zc.f11181v;
                                c1140qm.c(22, gy);
                                c1140qm.b();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (IOException unused) {
                        E1.k.j(5);
                        return;
                    }
                }
                E1.k.h("Trying to set volume before player is initialized.");
                return;
            case 3:
                C0347Pd c0347Pd3 = this.f11206l.f11852p;
                if (c0347Pd3 != null) {
                    c0347Pd3.g();
                    return;
                }
                return;
            case 4:
                C0347Pd c0347Pd4 = this.f11206l.f11852p;
                if (c0347Pd4 != null) {
                    c0347Pd4.c("pause", new String[0]);
                    c0347Pd4.b();
                    c0347Pd4.f9725r = false;
                    return;
                }
                return;
            case 5:
                C0347Pd c0347Pd5 = this.f11206l.f11852p;
                if (c0347Pd5 != null) {
                    RunnableC0341Od runnableC0341Od = c0347Pd5.f9722o;
                    runnableC0341Od.f9618l = false;
                    com.google.android.gms.ads.internal.util.F f8 = com.google.android.gms.ads.internal.util.J.f6997l;
                    f8.removeCallbacks(runnableC0341Od);
                    f8.postDelayed(runnableC0341Od, 250L);
                    f8.post(new RunnableC0335Nd(c0347Pd5, 1));
                    return;
                }
                return;
            case 6:
                C0347Pd c0347Pd6 = this.f11206l.f11852p;
                if (c0347Pd6 != null) {
                    c0347Pd6.d();
                    return;
                }
                return;
            default:
                C0347Pd c0347Pd7 = this.f11206l.f11852p;
                if (c0347Pd7 != null) {
                    c0347Pd7.f();
                    return;
                }
                return;
        }
    }
}
