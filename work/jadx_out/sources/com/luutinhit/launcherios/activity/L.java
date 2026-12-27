package com.luutinhit.launcherios.activity;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19796k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19797l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19798m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f19799n;

    public /* synthetic */ L(WallpaperActivity wallpaperActivity, int i6, List list, int i7) {
        this.f19796k = i7;
        this.f19797l = wallpaperActivity;
        this.f19798m = i6;
        this.f19799n = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19796k) {
            case 0:
                WallpaperActivity wallpaperActivity = this.f19797l;
                int i6 = this.f19798m;
                List list = this.f19799n;
                if (!wallpaperActivity.f20014x0 && i6 == wallpaperActivity.f20008r0.get()) {
                    wallpaperActivity.f19984S.s(list);
                    wallpaperActivity.F();
                    return;
                }
                return;
            case 1:
                WallpaperActivity wallpaperActivity2 = this.f19797l;
                int i7 = this.f19798m;
                List list2 = this.f19799n;
                if (!wallpaperActivity2.f20014x0 && i7 == wallpaperActivity2.f20008r0.get()) {
                    wallpaperActivity2.f19984S.u(false);
                    if (!list2.isEmpty()) {
                        wallpaperActivity2.f19984S.s(list2);
                        wallpaperActivity2.F();
                    }
                    wallpaperActivity2.e0(true);
                    return;
                }
                return;
            default:
                WallpaperActivity wallpaperActivity3 = this.f19797l;
                int i8 = this.f19798m;
                List list3 = this.f19799n;
                if (!wallpaperActivity3.f20014x0 && i8 == wallpaperActivity3.f20008r0.get()) {
                    wallpaperActivity3.f19984S.s(list3);
                    wallpaperActivity3.F();
                    return;
                }
                return;
        }
    }
}
