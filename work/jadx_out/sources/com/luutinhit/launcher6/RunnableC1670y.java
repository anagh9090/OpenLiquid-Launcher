package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.view.KeyEvent;
import android.view.animation.DecelerateInterpolator;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import java.util.List;

/* renamed from: com.luutinhit.launcher6.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1670y implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19625k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f19626l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f19627m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f19628n;

    public /* synthetic */ RunnableC1670y(KeyEvent.Callback callback, int i6, boolean z5, int i7) {
        this.f19625k = i7;
        this.f19628n = callback;
        this.f19626l = i6;
        this.f19627m = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Launcher launcher;
        Launcher launcher2;
        int i6 = 1;
        boolean z5 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        boolean z6 = false;
        switch (this.f19625k) {
            case 0:
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) this.f19628n;
                int i7 = this.f19626l;
                boolean z7 = this.f19627m;
                Launcher launcher3 = blurScreenLayout.f16552s;
                if (launcher3 == null || !launcher3.isOpeningSearchView() || blurScreenLayout.t()) {
                    blurScreenLayout.f16535K = -1.0f;
                    blurScreenLayout.s();
                    if (blurScreenLayout.f16536L) {
                        blurScreenLayout.l();
                        blurScreenLayout.animate().cancel();
                        int max = Math.max(0, i7);
                        float f6 = blurScreenLayout.f16537M;
                        if (max > 0 && f6 > 0.015f) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            blurScreenLayout.f16542R = ofFloat;
                            ofFloat.setDuration(max);
                            ofFloat.setInterpolator(new DecelerateInterpolator());
                            ofFloat.addUpdateListener(new r(blurScreenLayout, f6, objArr == true ? 1 : 0));
                            ofFloat.addListener(new A(blurScreenLayout, z7));
                            ofFloat.start();
                            return;
                        }
                        blurScreenLayout.A(false);
                        if (z7 && (launcher2 = blurScreenLayout.f16552s) != null && launcher2.getDragLayer() != null && blurScreenLayout.getParent() == blurScreenLayout.f16552s.getDragLayer()) {
                            blurScreenLayout.f16552s.getDragLayer().removeView(blurScreenLayout);
                            return;
                        }
                        return;
                    }
                    blurScreenLayout.animate().cancel();
                    int max2 = Math.max(0, i7);
                    if (max2 <= 0) {
                        blurScreenLayout.A(false);
                        if (z7 && (launcher = blurScreenLayout.f16552s) != null && launcher.getDragLayer() != null && blurScreenLayout.getParent() == blurScreenLayout.f16552s.getDragLayer()) {
                            blurScreenLayout.f16552s.getDragLayer().removeView(blurScreenLayout);
                            return;
                        }
                        return;
                    }
                    blurScreenLayout.animate().alpha(0.0f).setDuration(max2).setInterpolator(new DecelerateInterpolator()).withEndAction(new RunnableC1629n1(blurScreenLayout, z7, i6)).start();
                    return;
                }
                return;
            default:
                WallpaperActivity wallpaperActivity = (WallpaperActivity) this.f19628n;
                int i8 = this.f19626l;
                boolean z8 = this.f19627m;
                int i9 = WallpaperActivity.f19971E0;
                wallpaperActivity.getClass();
                try {
                    if (!wallpaperActivity.f20014x0 && i8 == wallpaperActivity.f20008r0.get()) {
                        if (z8) {
                            wallpaperActivity.f19979N.x(wallpaperActivity);
                            wallpaperActivity.f20004n0.post(new com.luutinhit.launcherios.activity.K(wallpaperActivity, i8, wallpaperActivity.f19979N.p(), objArr3 == true ? 1 : 0));
                        }
                        List C2 = wallpaperActivity.f19979N.C(z8);
                        if (!C2.isEmpty() && !wallpaperActivity.f20014x0 && i8 == wallpaperActivity.f20008r0.get()) {
                            wallpaperActivity.f20013w0 = true;
                            wallpaperActivity.f20004n0.post(new com.luutinhit.launcherios.activity.L(wallpaperActivity, i8, C2, objArr2 == true ? 1 : 0));
                        }
                        List l2 = wallpaperActivity.f19979N.l();
                        if (!wallpaperActivity.f20014x0 && i8 == wallpaperActivity.f20008r0.get()) {
                            if (!l2.isEmpty()) {
                                wallpaperActivity.f20013w0 = true;
                            }
                            wallpaperActivity.f20004n0.post(new com.luutinhit.launcherios.activity.L(wallpaperActivity, i8, l2, i6));
                        }
                    }
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
