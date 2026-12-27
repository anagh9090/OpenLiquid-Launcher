package com.luutinhit.launcher6.ioslauncher;

import android.app.WallpaperManager;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import l3.C1893f;
import w3.k0;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18392k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f18393l;

    public /* synthetic */ g(i iVar, int i6) {
        this.f18392k = i6;
        this.f18393l = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean;
        int wallpaperId;
        boolean z5;
        boolean z6;
        boolean z7;
        k0 k0Var;
        AtomicBoolean atomicBoolean2;
        k0 k0Var2;
        boolean isMyLauncherDefault;
        switch (this.f18392k) {
            case 0:
                i iVar = this.f18393l;
                IOSLauncher iOSLauncher = iVar.f18397k;
                try {
                    WallpaperManager wallpaperManager = iOSLauncher.mWallpaperManager;
                    if (wallpaperManager != null) {
                        wallpaperId = wallpaperManager.getWallpaperId(1);
                        if (wallpaperManager.getWallpaperInfo() != null && iOSLauncher.getPackageName().equalsIgnoreCase(wallpaperManager.getWallpaperInfo().getPackageName())) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (wallpaperManager.getWallpaperInfo() != null && !z5) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        File o5 = C1893f.o(iOSLauncher.getApplicationContext());
                        if (o5 != null && o5.exists() && o5.length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        k0Var = iOSLauncher.mTinyDB;
                        int i6 = -1;
                        if (k0Var != null) {
                            k0Var2 = iOSLauncher.mTinyDB;
                            i6 = k0Var2.f24797a.getInt("wallpaper_id", -1);
                        }
                        if (!z5) {
                            if (!z7 || z6 || wallpaperId != i6) {
                                atomicBoolean2 = iOSLauncher.mIsRestoringWallpaper;
                                if (atomicBoolean2.compareAndSet(false, true)) {
                                    iOSLauncher.runOnUiThread(new g(iVar, 2));
                                    iOSLauncher.restoreWallpaperOnWorker(o5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    atomicBoolean = iOSLauncher.mIsRestoringWallpaper;
                    atomicBoolean.set(false);
                    return;
                }
            case 1:
                i iVar2 = this.f18393l;
                IOSLauncher iOSLauncher2 = iVar2.f18397k;
                isMyLauncherDefault = iOSLauncher2.isMyLauncherDefault();
                iOSLauncher2.runOnUiThread(new h(iVar2, isMyLauncherDefault, 0));
                return;
            default:
                IOSLauncher iOSLauncher3 = this.f18393l.f18397k;
                if (!iOSLauncher3.isFinishing() && !iOSLauncher3.isDestroyed()) {
                    iOSLauncher3.showSuggestWallpaperChangeDialog();
                    return;
                }
                return;
        }
    }
}
