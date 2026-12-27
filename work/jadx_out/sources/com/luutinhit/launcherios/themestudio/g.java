package com.luutinhit.launcherios.themestudio;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20475k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ThemeStudioActivity f20476l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f20477m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20478n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f20479o;

    public /* synthetic */ g(ThemeStudioActivity themeStudioActivity, int i6, Bitmap bitmap, int i7, int i8) {
        this.f20475k = i8;
        this.f20476l = themeStudioActivity;
        this.f20477m = i6;
        this.f20478n = bitmap;
        this.f20479o = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Bitmap c6;
        switch (this.f20475k) {
            case 0:
                final ThemeStudioActivity themeStudioActivity = this.f20476l;
                final int i6 = this.f20477m;
                Bitmap bitmap = this.f20478n;
                int i7 = this.f20479o;
                if (!themeStudioActivity.f20420N && i6 == themeStudioActivity.f20429W) {
                    final Bitmap c7 = c2.a.c(bitmap, Math.max(0, Math.min(25, Math.round(i7 * 0.24f))));
                    if (c7 != bitmap) {
                        ThemeStudioActivity.L(bitmap);
                    }
                    final int i8 = 1;
                    themeStudioActivity.f20410H.post(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i8) {
                                case 0:
                                    ThemeStudioActivity themeStudioActivity2 = themeStudioActivity;
                                    int i9 = i6;
                                    Bitmap bitmap2 = c7;
                                    if (!themeStudioActivity2.f20420N && i9 == themeStudioActivity2.f20415J0) {
                                        Bitmap bitmap3 = themeStudioActivity2.f20417K0;
                                        themeStudioActivity2.f20417K0 = bitmap2;
                                        themeStudioActivity2.f20444m0.setDemoGlassBackdrop(bitmap2);
                                        Bitmap bitmap4 = themeStudioActivity2.f20432Z;
                                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                                            themeStudioActivity2.f20445n0.l(themeStudioActivity2.f20432Z, bitmap2, false);
                                        }
                                        if (bitmap3 != null && bitmap3 != bitmap2 && bitmap3 != themeStudioActivity2.f20434b0 && bitmap3 != themeStudioActivity2.f20435c0) {
                                            ThemeStudioActivity.L(bitmap3);
                                            return;
                                        }
                                        return;
                                    }
                                    ThemeStudioActivity.L(bitmap2);
                                    return;
                                default:
                                    ThemeStudioActivity themeStudioActivity3 = themeStudioActivity;
                                    int i10 = i6;
                                    Bitmap bitmap5 = c7;
                                    if (!themeStudioActivity3.f20420N && i10 == themeStudioActivity3.f20429W) {
                                        themeStudioActivity3.N(bitmap5, false);
                                        return;
                                    } else {
                                        ThemeStudioActivity.L(bitmap5);
                                        return;
                                    }
                            }
                        }
                    });
                    return;
                }
                ThemeStudioActivity.L(bitmap);
                return;
            default:
                final ThemeStudioActivity themeStudioActivity2 = this.f20476l;
                final int i9 = this.f20477m;
                Bitmap bitmap2 = this.f20478n;
                int i10 = this.f20479o;
                if (!themeStudioActivity2.f20420N && i9 == themeStudioActivity2.f20415J0) {
                    int max = Math.max(0, Math.min(20, Math.round(i10 * 0.16f)));
                    if (max <= 0) {
                        c6 = bitmap2;
                    } else {
                        c6 = c2.a.c(bitmap2, max);
                    }
                    if (c6 != bitmap2) {
                        ThemeStudioActivity.L(bitmap2);
                    }
                    final int i11 = 0;
                    themeStudioActivity2.f20410H.post(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    ThemeStudioActivity themeStudioActivity22 = themeStudioActivity2;
                                    int i92 = i9;
                                    Bitmap bitmap22 = c6;
                                    if (!themeStudioActivity22.f20420N && i92 == themeStudioActivity22.f20415J0) {
                                        Bitmap bitmap3 = themeStudioActivity22.f20417K0;
                                        themeStudioActivity22.f20417K0 = bitmap22;
                                        themeStudioActivity22.f20444m0.setDemoGlassBackdrop(bitmap22);
                                        Bitmap bitmap4 = themeStudioActivity22.f20432Z;
                                        if (bitmap4 != null && !bitmap4.isRecycled()) {
                                            themeStudioActivity22.f20445n0.l(themeStudioActivity22.f20432Z, bitmap22, false);
                                        }
                                        if (bitmap3 != null && bitmap3 != bitmap22 && bitmap3 != themeStudioActivity22.f20434b0 && bitmap3 != themeStudioActivity22.f20435c0) {
                                            ThemeStudioActivity.L(bitmap3);
                                            return;
                                        }
                                        return;
                                    }
                                    ThemeStudioActivity.L(bitmap22);
                                    return;
                                default:
                                    ThemeStudioActivity themeStudioActivity3 = themeStudioActivity2;
                                    int i102 = i9;
                                    Bitmap bitmap5 = c6;
                                    if (!themeStudioActivity3.f20420N && i102 == themeStudioActivity3.f20429W) {
                                        themeStudioActivity3.N(bitmap5, false);
                                        return;
                                    } else {
                                        ThemeStudioActivity.L(bitmap5);
                                        return;
                                    }
                            }
                        }
                    });
                    return;
                }
                ThemeStudioActivity.L(bitmap2);
                return;
        }
    }
}
