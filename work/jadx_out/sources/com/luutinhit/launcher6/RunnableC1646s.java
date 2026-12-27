package com.luutinhit.launcher6;

import android.graphics.Bitmap;

/* renamed from: com.luutinhit.launcher6.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1646s implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19104k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ BlurScreenLayout f19105l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19106m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bitmap f19107n;

    public /* synthetic */ RunnableC1646s(BlurScreenLayout blurScreenLayout, int i6, Bitmap bitmap, int i7) {
        this.f19104k = i7;
        this.f19105l = blurScreenLayout;
        this.f19106m = i6;
        this.f19107n = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f19107n;
        int i6 = this.f19106m;
        BlurScreenLayout blurScreenLayout = this.f19105l;
        switch (this.f19104k) {
            case 0:
                Boolean bool = BlurScreenLayout.f16524T;
                blurScreenLayout.d(bitmap, i6);
                return;
            case 1:
                Boolean bool2 = BlurScreenLayout.f16524T;
                blurScreenLayout.d(bitmap, i6);
                return;
            default:
                Boolean bool3 = BlurScreenLayout.f16524T;
                blurScreenLayout.d(bitmap, i6);
                return;
        }
    }
}
