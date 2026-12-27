package com.luutinhit.launcher6.ioslauncher;

import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import com.luutinhit.launcher6.D2;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.InterfaceC1569e2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1668x1;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.appslibrary.n;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.MainActivity;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperService;
import com.luutinhit.weather.network.OpenWeather;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import l3.C1893f;
import o3.ViewOnClickListenerC1988d;
import w3.P;
import w3.d0;
import w3.k0;

/* loaded from: classes.dex */
public final class i implements InterfaceC1569e2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ IOSLauncher f18397k;

    public i(IOSLauncher iOSLauncher) {
        this.f18397k = iOSLauncher;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void a() {
        boolean isScreenOffOrLocked;
        Runnable runnable;
        d0 d0Var;
        androidx.appcompat.app.h hVar;
        androidx.appcompat.app.h hVar2;
        d0 d0Var2;
        d0 d0Var3;
        boolean z5;
        Runnable runnable2;
        Runnable runnable3;
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.mIsResumed = false;
        iOSLauncher.getDragLayer().setScaleX(1.0f);
        iOSLauncher.getDragLayer().setScaleY(1.0f);
        if (iOSLauncher.getDragLayer() != null) {
            DragLayer dragLayer = iOSLauncher.getDragLayer();
            runnable2 = iOSLauncher.mPlayOpenAnimationRunnable;
            dragLayer.removeCallbacks(runnable2);
            DragLayer dragLayer2 = iOSLauncher.getDragLayer();
            runnable3 = iOSLauncher.mShowRatingDialogRunnable;
            dragLayer2.removeCallbacks(runnable3);
        }
        isScreenOffOrLocked = iOSLauncher.isScreenOffOrLocked();
        if (!isScreenOffOrLocked) {
            runnable = iOSLauncher.mRestorePosition;
            runnable.run();
        } else {
            D2 stateTransitionAnimation = iOSLauncher.getStateTransitionAnimation();
            stateTransitionAnimation.c();
            stateTransitionAnimation.d();
            if (iOSLauncher.isUnlockAnim) {
                z5 = iOSLauncher.mHasPrepareOpenAnimation;
                if (!z5) {
                    iOSLauncher.prepareOpenAnimation();
                }
            }
        }
        d0Var = iOSLauncher.mRequestSetDefaultLauncher;
        if (d0Var != null) {
            d0Var2 = iOSLauncher.mRequestSetDefaultLauncher;
            if (d0Var2.b()) {
                d0Var3 = iOSLauncher.mRequestSetDefaultLauncher;
                d0Var3.a();
            }
        }
        hVar = iOSLauncher.mDialogWarningWallpaper;
        com.bumptech.glide.d.N(hVar);
        iOSLauncher.mDialogWarningWallpaper = null;
        hVar2 = iOSLauncher.mRatingDialog;
        com.bumptech.glide.d.N(hVar2);
        iOSLauncher.mRatingDialog = null;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void b() {
        ExecutorService executorService;
        ExecutorService executorService2;
        IOSLauncher iOSLauncher = this.f18397k;
        if (!iOSLauncher.isFinishing()) {
            executorService = iOSLauncher.mWallpaperExecutor;
            if (!executorService.isShutdown()) {
                try {
                    executorService2 = iOSLauncher.mWallpaperExecutor;
                    executorService2.execute(new g(this, 1));
                } catch (RejectedExecutionException e) {
                    e.getMessage();
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void bindAllApplications(ArrayList arrayList) {
        IOSLauncher iOSLauncher = this.f18397k;
        n nVar = iOSLauncher.appsLibraryLayout;
        if (nVar != null) {
            nVar.setApps(arrayList);
        }
        iOSLauncher.onAllAppsChanged(arrayList);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void c() {
        this.f18397k.zoomInLauncherView();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final boolean f() {
        return true;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void g() {
        n nVar = this.f18397k.appsLibraryLayout;
        if (nVar != null) {
            nVar.J();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void i() {
        IOSLauncher iOSLauncher = this.f18397k;
        if (iOSLauncher.autoRearrange) {
            iOSLauncher.rearrangeApps(true);
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void l() {
        boolean z5;
        IOSLauncher iOSLauncher = this.f18397k;
        if (iOSLauncher.isUnlockAnim) {
            z5 = iOSLauncher.mHasPrepareOpenAnimation;
            if (!z5) {
                iOSLauncher.prepareOpenAnimation();
            }
            iOSLauncher.trySchedulePlayOpenAnimation();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void n() {
        P.e(this.f18397k);
        Workspace workspace = this.f18397k.getWorkspace();
        if (P.f24692b.g && workspace != null && workspace.Z0()) {
            try {
                n nVar = new n(this.f18397k);
                IOSLauncher iOSLauncher = this.f18397k;
                iOSLauncher.appsLibraryLayout = nVar;
                iOSLauncher.addToCustomContentPage(nVar, nVar.getCallBack(), "apps_library", 1);
                this.f18397k.populateAppsLibraryFromModelAsync(nVar);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void o() {
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.startActivity(new Intent(iOSLauncher, (Class<?>) MainActivity.class));
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void onCreate() {
        k0 k0Var;
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.mTinyDB = iOSLauncher.getTinyDB();
        iOSLauncher.mWallpaperManager = WallpaperManager.getInstance(iOSLauncher);
        iOSLauncher.mRequestSetDefaultLauncher = new d0(iOSLauncher);
        k0Var = iOSLauncher.mTinyDB;
        if (k0Var.b("parallax_zoom_animations")) {
            WallpaperManager wallpaperManager = iOSLauncher.mWallpaperManager;
            if (wallpaperManager == null || wallpaperManager.getWallpaperInfo() == null || !iOSLauncher.getPackageName().equalsIgnoreCase(iOSLauncher.mWallpaperManager.getWallpaperInfo().getPackageName())) {
                Intent intent = new Intent("android.service.wallpaper.CHANGE_LIVE_WALLPAPER");
                intent.putExtra("android.service.wallpaper.extra.LIVE_WALLPAPER_COMPONENT", new ComponentName(iOSLauncher, (Class<?>) LiveWallpaperService.class));
                iOSLauncher.startActivity(intent);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void onDestroy() {
        d0 d0Var;
        androidx.appcompat.app.h hVar;
        androidx.appcompat.app.h hVar2;
        d0 d0Var2;
        d0 d0Var3;
        View view;
        Runnable runnable;
        Runnable runnable2;
        Runnable runnable3;
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.mPendingShowRatingDialog = false;
        if (iOSLauncher.getDragLayer() != null) {
            DragLayer dragLayer = iOSLauncher.getDragLayer();
            runnable = iOSLauncher.mPlayOpenAnimationRunnable;
            dragLayer.removeCallbacks(runnable);
            DragLayer dragLayer2 = iOSLauncher.getDragLayer();
            runnable2 = iOSLauncher.mRestorePosition;
            dragLayer2.removeCallbacks(runnable2);
            DragLayer dragLayer3 = iOSLauncher.getDragLayer();
            runnable3 = iOSLauncher.mShowRatingDialogRunnable;
            dragLayer3.removeCallbacks(runnable3);
        }
        try {
            if (iOSLauncher.getWindow() != null) {
                view = iOSLauncher.getWindow().getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    view.setOnApplyWindowInsetsListener(null);
                } else {
                    view.setOnSystemUiVisibilityChangeListener(null);
                }
            }
        } catch (Throwable unused) {
        }
        d0Var = iOSLauncher.mRequestSetDefaultLauncher;
        if (d0Var != null) {
            d0Var2 = iOSLauncher.mRequestSetDefaultLauncher;
            if (d0Var2.b()) {
                d0Var3 = iOSLauncher.mRequestSetDefaultLauncher;
                d0Var3.a();
            }
        }
        hVar = iOSLauncher.mDialogWarningWallpaper;
        com.bumptech.glide.d.N(hVar);
        iOSLauncher.mDialogWarningWallpaper = null;
        hVar2 = iOSLauncher.mRatingDialog;
        com.bumptech.glide.d.N(hVar2);
        iOSLauncher.mRatingDialog = null;
        iOSLauncher.release();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void onPause() {
        Runnable runnable;
        Runnable runnable2;
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.mIsResumed = false;
        iOSLauncher.mLastPauseUptimeMs = SystemClock.uptimeMillis();
        if (iOSLauncher.getDragLayer() != null) {
            DragLayer dragLayer = iOSLauncher.getDragLayer();
            runnable = iOSLauncher.mPlayOpenAnimationRunnable;
            dragLayer.removeCallbacks(runnable);
            DragLayer dragLayer2 = iOSLauncher.getDragLayer();
            runnable2 = iOSLauncher.mShowRatingDialogRunnable;
            dragLayer2.removeCallbacks(runnable2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        if (android.provider.Settings.Global.getFloat(r1.getContentResolver(), "animator_duration_scale", 1.0f) > 0.0f) goto L44;
     */
    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        k0 k0Var;
        boolean z5;
        boolean isScreenOffOrLocked;
        D2 stateTransitionAnimation;
        Launcher launcher;
        ExecutorService executorService;
        ExecutorService executorService2;
        k0 k0Var2;
        int i6;
        int i7;
        int i8;
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.mIsResumed = true;
        k0Var = iOSLauncher.mTinyDB;
        if (k0Var != null) {
            k0Var2 = iOSLauncher.mTinyDB;
            if (!k0Var2.b("not_show_exit_dialog")) {
                i6 = iOSLauncher.mCountOpenControlView;
                i7 = iOSLauncher.mNumberShowRateDialog;
                if (i6 >= i7) {
                    iOSLauncher.scheduleShowRatingDialog();
                } else {
                    i8 = iOSLauncher.mCountOpenControlView;
                    iOSLauncher.mCountOpenControlView = i8 + 1;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 27 && C1893f.v(iOSLauncher)) {
            executorService = iOSLauncher.mWallpaperExecutor;
            if (!executorService.isShutdown()) {
                try {
                    executorService2 = iOSLauncher.mWallpaperExecutor;
                    executorService2.execute(new g(this, 0));
                } catch (RejectedExecutionException e) {
                    e.getMessage();
                }
            }
        }
        iOSLauncher.trySchedulePlayOpenAnimation();
        if (iOSLauncher.isOpenCloseAnim && f3.f18254f) {
            z5 = iOSLauncher.mHasPrepareOpenAnimation;
            if (!z5) {
                isScreenOffOrLocked = iOSLauncher.isScreenOffOrLocked();
                if (!isScreenOffOrLocked && !iOSLauncher.getStateTransitionAnimation().l()) {
                    stateTransitionAnimation = iOSLauncher.getStateTransitionAnimation();
                    if (stateTransitionAnimation.f16689m || stateTransitionAnimation.f16690n) {
                        launcher = stateTransitionAnimation.f16679a;
                        if (launcher != null && launcher.isOpenCloseAnim) {
                        }
                        stateTransitionAnimation.d();
                    }
                    return;
                }
            }
        }
        if (!iOSLauncher.isOpenCloseAnim) {
            D2 stateTransitionAnimation2 = iOSLauncher.getStateTransitionAnimation();
            stateTransitionAnimation2.c();
            stateTransitionAnimation2.d();
            return;
        }
        return;
        if (!stateTransitionAnimation.l()) {
            DragLayer dragLayer = launcher.getDragLayer();
            if (dragLayer == null) {
                stateTransitionAnimation.d();
                return;
            }
            RunnableC1668x1 runnableC1668x1 = stateTransitionAnimation.f16678C;
            dragLayer.removeCallbacks(runnableC1668x1);
            if (!stateTransitionAnimation.f16689m || dragLayer.getWidth() <= 0 || dragLayer.getHeight() <= 0 || stateTransitionAnimation.n(dragLayer)) {
                dragLayer.postOnAnimation(runnableC1668x1);
                return;
            }
            return;
        }
        stateTransitionAnimation.d();
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void onWindowFocusChanged(boolean z5) {
        if (z5) {
            this.f18397k.trySchedulePlayOpenAnimation();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void q() {
        boolean z5;
        boolean z6;
        long j6;
        long j7;
        Runnable runnable;
        IOSLauncher iOSLauncher = this.f18397k;
        if (iOSLauncher.getDragLayer() != null) {
            DragLayer dragLayer = iOSLauncher.getDragLayer();
            runnable = iOSLauncher.mPlayOpenAnimationRunnable;
            dragLayer.removeCallbacks(runnable);
        }
        if (iOSLauncher.isUnlockAnim) {
            z5 = iOSLauncher.mHasPrepareOpenAnimation;
            if (!z5) {
                z6 = iOSLauncher.mIsResumed;
                if (!z6) {
                    j6 = iOSLauncher.mLastPauseUptimeMs;
                    if (j6 > 0) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        j7 = iOSLauncher.mLastPauseUptimeMs;
                        if (uptimeMillis - j7 >= 1500) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                iOSLauncher.prepareOpenAnimation();
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final boolean r() {
        P.e(this.f18397k);
        return P.f24692b.f24681h;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void s() {
        IOSLauncher iOSLauncher = this.f18397k;
        iOSLauncher.trySchedulePlayOpenAnimation();
        OpenWeather.getInstance().checkLocationChangeOnUnlock(iOSLauncher);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final boolean t() {
        P.e(this.f18397k);
        return P.f24692b.g;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void u() {
        IOSLauncher iOSLauncher = this.f18397k;
        if (iOSLauncher.leftPage == null) {
            w();
        }
        if (iOSLauncher.appsLibraryLayout == null) {
            n();
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void v() {
        IOSLauncher iOSLauncher = this.f18397k;
        if (iOSLauncher.getDragLayer() != null) {
            if (iOSLauncher.getDragLayer().getScaleX() != 1.0f || iOSLauncher.getDragLayer().getScaleY() != 1.0f) {
                iOSLauncher.getDragLayer().setScaleX(1.0f);
                iOSLauncher.getDragLayer().setScaleY(1.0f);
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void w() {
        P.e(this.f18397k);
        Workspace workspace = this.f18397k.getWorkspace();
        if (P.f24692b.f24681h && workspace != null && workspace.Y0()) {
            try {
                this.f18397k.leftPage = new ViewOnClickListenerC1988d(this.f18397k);
                IOSLauncher iOSLauncher = this.f18397k;
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = iOSLauncher.leftPage;
                iOSLauncher.addToCustomContentPage(viewOnClickListenerC1988d, viewOnClickListenerC1988d.getCallBack(), "custom_content", 0);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // com.luutinhit.launcher6.InterfaceC1569e2
    public final void x() {
        n nVar = this.f18397k.appsLibraryLayout;
        if (nVar != null) {
            nVar.J();
        }
    }
}
