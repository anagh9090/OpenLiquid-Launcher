package com.luutinhit.launcher6;

import android.app.WallpaperManager;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcher6.widget.WidgetsContainerView;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.luutinhit.launcher6.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1668x1 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19595k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f19596l;

    public /* synthetic */ RunnableC1668x1(int i6, Object obj) {
        this.f19595k = i6;
        this.f19596l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextViewCustomFont textViewCustomFont;
        WindowMetrics maximumWindowMetrics;
        Rect bounds;
        DragLayer dragLayer = null;
        int i6 = 1;
        switch (this.f19595k) {
            case 0:
                Launcher launcher = Launcher.this;
                launcher.syncAllSurfacesLiquidGlassState();
                Launcher.L(launcher);
                return;
            case 1:
                int i7 = CellLayout.f16624e0;
                CellLayout cellLayout = (CellLayout) this.f19596l;
                if (cellLayout.isAttachedToWindow()) {
                    S1.d(cellLayout.f16637M);
                    return;
                }
                return;
            case 2:
                H0 h02 = (H0) this.f19596l;
                h02.f16955J = null;
                Folder folder = h02.f16966O0;
                if (folder.isAttachedToWindow() && (folder.getParent() instanceof DragLayer) && folder.f16844M == 1 && !h02.f16963N) {
                    h02.r(0.0f, 1.0f, 380L, h02.f16978a);
                    return;
                }
                return;
            case 3:
                String str = Launcher.USER_HAS_MIGRATED;
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) this.f19596l;
                if (onClickListener != null) {
                    onClickListener.onClick(null, -1);
                    return;
                }
                return;
            case 4:
                ((WidgetsContainerView) this.f19596l).requestFocus();
                return;
            case 5:
                Looper.myQueue().addIdleHandler(new C1596l1(1, (CountDownLatch) this.f19596l));
                return;
            case 6:
                D2 d22 = (D2) this.f19596l;
                d22.getClass();
                try {
                    Launcher launcher2 = d22.f16679a;
                    if (launcher2 != null) {
                        dragLayer = launcher2.getDragLayer();
                    }
                    if (d22.f16690n || d22.n(dragLayer)) {
                        d22.f16690n = false;
                        d22.f16693q = true;
                        d22.i();
                        d22.f16692p.setDuration(180L);
                        d22.f16692p.start();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    d22.f16690n = false;
                    d22.f16693q = false;
                    d22.k();
                    th.getMessage();
                    return;
                }
            case 7:
                PageIndicatorSpotlight pageIndicatorSpotlight = (PageIndicatorSpotlight) this.f19596l;
                TextViewCustomFont textViewCustomFont2 = pageIndicatorSpotlight.f17280Q0;
                if (textViewCustomFont2 != null) {
                    int i8 = pageIndicatorSpotlight.f17284V0 + 1;
                    pageIndicatorSpotlight.f17284V0 = i8;
                    DotsView dotsView = pageIndicatorSpotlight.f17279P0;
                    if (dotsView != null) {
                        dotsView.animate().cancel();
                    }
                    if (textViewCustomFont2.getVisibility() == 0) {
                        if (dotsView != null) {
                            dotsView.setAlpha(0.0f);
                        }
                        textViewCustomFont2.setAlpha(1.0f);
                        return;
                    }
                    textViewCustomFont2.setAlpha(0.0f);
                    textViewCustomFont2.setVisibility(8);
                    if (dotsView == null) {
                        if (i8 == pageIndicatorSpotlight.f17284V0 && (textViewCustomFont = pageIndicatorSpotlight.f17280Q0) != null) {
                            textViewCustomFont.setAlpha(1.0f);
                            pageIndicatorSpotlight.f17280Q0.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    dotsView.animate().alpha(0.0f).setDuration(180L).withEndAction(new G.l(i8, i6, pageIndicatorSpotlight)).start();
                    return;
                }
                return;
            case 8:
                l3 l3Var = (l3) this.f19596l;
                synchronized (l3Var.f18439b) {
                    l3Var.f18439b.clear();
                }
                return;
            default:
                Workspace workspace = (Workspace) this.f19596l;
                Launcher launcher3 = workspace.f17487b1;
                SharedPreferences sharedPreferences = launcher3.getSharedPreferences("com.luutinhit.launcher6.WallpaperCropActivity", 0);
                launcher3.getResources();
                WindowManager windowManager = launcher3.getWindowManager();
                boolean overrideWallpaperDimensions = launcher3.overrideWallpaperDimensions();
                if (w3.j0.e == null) {
                    Point point = new Point();
                    Point point2 = new Point();
                    windowManager.getDefaultDisplay().getCurrentSizeRange(point, point2);
                    int max = Math.max(point2.x, point2.y);
                    int max2 = Math.max(point.x, point.y);
                    if (Build.VERSION.SDK_INT >= 30) {
                        maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                        bounds = maximumWindowMetrics.getBounds();
                        max = Math.max(bounds.width(), bounds.height());
                        max2 = Math.min(bounds.width(), bounds.height());
                    } else if (f3.f18260m) {
                        Point point3 = new Point();
                        windowManager.getDefaultDisplay().getRealSize(point3);
                        max = Math.max(point3.x, point3.y);
                        max2 = Math.min(point3.x, point3.y);
                    }
                    w3.j0.e = new Point(max2, max);
                }
                Point point4 = w3.j0.e;
                int i9 = sharedPreferences.getInt("wallpaper.width", -1);
                int i10 = sharedPreferences.getInt("wallpaper.height", -1);
                if (i9 == -1 || i10 == -1) {
                    if (overrideWallpaperDimensions) {
                        i9 = point4.x;
                        i10 = point4.y;
                    } else {
                        return;
                    }
                }
                WallpaperManager wallpaperManager = workspace.f17508z0;
                if (i9 != wallpaperManager.getDesiredMinimumWidth() || i10 != wallpaperManager.getDesiredMinimumHeight()) {
                    wallpaperManager.suggestDesiredDimensions(i9, i10);
                    return;
                }
                return;
        }
    }
}
