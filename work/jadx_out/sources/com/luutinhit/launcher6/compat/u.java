package com.luutinhit.launcher6.compat;

import P4.C0104l;
import android.app.Notification;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.view.View;
import h5.C1803g;
import h5.M;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import m.C1895A;

/* loaded from: classes.dex */
public abstract /* synthetic */ class u {
    public static /* bridge */ /* synthetic */ int a(WallpaperManager wallpaperManager) {
        return wallpaperManager.getWallpaperId(1);
    }

    public static /* bridge */ /* synthetic */ int b(C1895A c1895a, View view, int i6, boolean z5) {
        return c1895a.getMaxAvailableHeight(view, i6, z5);
    }

    public static /* bridge */ /* synthetic */ Notification.Builder c(Context context, Notification notification) {
        return Notification.Builder.recoverBuilder(context, notification);
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return CompletableFuture.class;
    }

    public static /* bridge */ /* synthetic */ Optional j(Object obj) {
        return Optional.ofNullable(obj);
    }

    public static /* bridge */ /* synthetic */ void k(WallpaperManager wallpaperManager, Bitmap bitmap, Rect rect) {
        wallpaperManager.setBitmap(bitmap, rect, true, 3);
    }

    public static /* bridge */ /* synthetic */ void m(ConnectivityManager connectivityManager, androidx.work.impl.constraints.trackers.e eVar) {
        connectivityManager.registerDefaultNetworkCallback(eVar);
    }

    public static /* bridge */ /* synthetic */ void p(C1803g c1803g, C0104l c0104l) {
        c1803g.completeExceptionally(c0104l);
    }

    public static /* bridge */ /* synthetic */ void q(C1803g c1803g, M m5) {
        c1803g.complete(m5);
    }

    public static /* bridge */ /* synthetic */ void r(C1803g c1803g, Object obj) {
        c1803g.complete(obj);
    }

    public static /* bridge */ /* synthetic */ void s(C1803g c1803g, Throwable th) {
        c1803g.completeExceptionally(th);
    }

    public static /* bridge */ /* synthetic */ boolean t(UserManager userManager, UserHandle userHandle) {
        return userManager.isQuietModeEnabled(userHandle);
    }

    public static /* bridge */ /* synthetic */ Class v() {
        return Optional.class;
    }
}
