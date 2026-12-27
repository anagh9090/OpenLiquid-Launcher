package com.luutinhit.launcherios.activity;

import h3.C1791f;
import h3.C1793h;
import r0.AbstractC2079n;

/* loaded from: classes.dex */
public final class P extends AbstractC2079n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19894d = 0;
    public final /* synthetic */ Object e;

    public P(C1791f c1791f) {
        this.e = c1791f;
        this.f23785a = true;
    }

    @Override // r0.AbstractC2079n
    public final int e(int i6) {
        switch (this.f19894d) {
            case 0:
                E3.t tVar = ((WallpaperActivity) this.e).f19984S;
                if (!tVar.f1188u || i6 != tVar.f1183p.size() + 1) {
                    return 1;
                }
                return 3;
            default:
                C1791f c1791f = (C1791f) this.e;
                int i7 = ((C1793h) c1791f.f21647p.e.get(i6)).f21659b;
                if (i7 == 1 || i7 == 2) {
                    return 1;
                }
                return c1791f.f21642C;
        }
    }

    public P(WallpaperActivity wallpaperActivity) {
        this.e = wallpaperActivity;
    }
}
