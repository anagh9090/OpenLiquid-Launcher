package com.luutinhit.launcherios.activity;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2062Q;

/* loaded from: classes.dex */
public final class Q extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GridLayoutManager f19916a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WallpaperActivity f19917b;

    public Q(WallpaperActivity wallpaperActivity, GridLayoutManager gridLayoutManager) {
        this.f19917b = wallpaperActivity;
        this.f19916a = gridLayoutManager;
    }

    @Override // r0.AbstractC2062Q
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        if (i7 > 0 && !this.f19917b.f20014x0 && !this.f19917b.f20005o0.get() && this.f19917b.f19979N.s()) {
            int O02 = this.f19916a.O0();
            int c6 = this.f19917b.f19984S.c();
            if (c6 > 0 && O02 >= c6 - 9) {
                this.f19917b.T(false);
            }
        }
    }
}
