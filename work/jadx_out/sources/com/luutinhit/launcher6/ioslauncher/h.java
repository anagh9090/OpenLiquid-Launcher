package com.luutinhit.launcher6.ioslauncher;

import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.k;
import w3.d0;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18394k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f18395l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f18396m;

    public /* synthetic */ h(Object obj, boolean z5, int i6) {
        this.f18394k = i6;
        this.f18396m = obj;
        this.f18395l = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        d0 d0Var4;
        d0 d0Var5;
        long j6;
        switch (this.f18394k) {
            case 0:
                IOSLauncher iOSLauncher = ((i) this.f18396m).f18397k;
                if (!iOSLauncher.isFinishing() && !iOSLauncher.isDestroyed()) {
                    d0Var = iOSLauncher.mRequestSetDefaultLauncher;
                    if (d0Var != null) {
                        if (this.f18395l) {
                            d0Var4 = iOSLauncher.mRequestSetDefaultLauncher;
                            if (d0Var4.b()) {
                                d0Var5 = iOSLauncher.mRequestSetDefaultLauncher;
                                d0Var5.a();
                                return;
                            }
                            return;
                        }
                        d0Var2 = iOSLauncher.mRequestSetDefaultLauncher;
                        if (!d0Var2.b()) {
                            d0Var3 = iOSLauncher.mRequestSetDefaultLauncher;
                            d0Var3.c();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f18396m;
                boolean z5 = this.f18395l;
                if (!themeStudioActivity.f20420N) {
                    if (z5) {
                        j6 = 450;
                    } else {
                        j6 = 3000;
                    }
                    k kVar = new k(themeStudioActivity, 6);
                    themeStudioActivity.f20426T = kVar;
                    themeStudioActivity.f20410H.postDelayed(kVar, j6);
                    return;
                }
                return;
        }
    }
}
