package com.luutinhit.launcherios.activity;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class K implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19792k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19793l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19794m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f19795n;

    public /* synthetic */ K(WallpaperActivity wallpaperActivity, int i6, ArrayList arrayList, int i7) {
        this.f19792k = i7;
        this.f19793l = wallpaperActivity;
        this.f19794m = i6;
        this.f19795n = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19792k) {
            case 0:
                WallpaperActivity wallpaperActivity = this.f19793l;
                int i6 = this.f19794m;
                ArrayList arrayList = this.f19795n;
                if (!wallpaperActivity.f20014x0 && i6 == wallpaperActivity.f20008r0.get()) {
                    wallpaperActivity.f19984S.t(arrayList);
                    wallpaperActivity.f19984S.u(true);
                    wallpaperActivity.F();
                    return;
                }
                return;
            default:
                WallpaperActivity wallpaperActivity2 = this.f19793l;
                int i7 = this.f19794m;
                ArrayList arrayList2 = this.f19795n;
                if (!wallpaperActivity2.f20014x0 && i7 == wallpaperActivity2.f20008r0.get()) {
                    wallpaperActivity2.f19984S.s(arrayList2);
                    wallpaperActivity2.F();
                    return;
                }
                return;
        }
    }
}
