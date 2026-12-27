package com.luutinhit.launcherios.activity;

import android.content.Intent;
import android.net.Uri;
import g1.C1765n;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements S3.b, androidx.activity.result.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19776k;

    public /* synthetic */ I(WallpaperActivity wallpaperActivity) {
        this.f19776k = wallpaperActivity;
    }

    @Override // androidx.activity.result.b
    public void m(Object obj) {
        Uri uri;
        WallpaperActivity wallpaperActivity = this.f19776k;
        androidx.activity.result.a aVar = (androidx.activity.result.a) obj;
        if (!wallpaperActivity.f20014x0 && aVar.f4815k == -1) {
            Intent intent = aVar.f4816l;
            if (intent != null) {
                uri = intent.getData();
            } else {
                uri = null;
            }
            if (uri != null) {
                int incrementAndGet = wallpaperActivity.f20007q0.incrementAndGet();
                wallpaperActivity.P();
                wallpaperActivity.O();
                wallpaperActivity.f19998h0.setImageBitmap(null);
                wallpaperActivity.b0();
                wallpaperActivity.a0();
                int min = Math.min(3840, Math.max(2560, Math.round(Math.max(wallpaperActivity.f19980O, wallpaperActivity.f19981P) * 1.6f)));
                S s4 = new S(wallpaperActivity, incrementAndGet);
                wallpaperActivity.f20011u0 = s4;
                com.bumptech.glide.l lVar = (com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.c.g(wallpaperActivity.f19976K).l().W(uri).i(Z0.k.f4259c)).o(X0.a.f4033k)).m(C1765n.f21455b)).x(min, min);
                lVar.T(s4, lVar);
            }
        }
    }
}
