package com.luutinhit.launcher6.ioslauncher;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.app.WallpaperManager;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.S1;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.appslibrary.n;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import l3.C1893f;
import o3.ViewOnClickListenerC1988d;
import w3.d0;
import w3.j0;
import w3.k0;

@Keep
/* loaded from: classes.dex */
public class IOSLauncher extends Launcher {
    private static final int MIN_FLING_VELOCITY = 250;
    private static final int MIN_SNAP_VELOCITY = 1500;
    private static final long RATING_DIALOG_SHOW_DELAY_MS = 350;
    private static final long SCREEN_OFF_PAUSE_WINDOW_MS = 1500;
    private static final String TAG = "IOSLauncher";
    private androidx.appcompat.app.h mDialogWarningWallpaper;
    private InputMethodManager mInputMethodManager;
    private KeyguardManager mKeyguardManager;
    private PowerManager mPowerManager;
    private androidx.appcompat.app.h mRatingDialog;
    private d0 mRequestSetDefaultLauncher;
    private k0 mTinyDB;
    WallpaperManager mWallpaperManager;
    private int mCountOpenControlView = 0;
    private int mNumberShowRateDialog = 8;
    private boolean mHasPrepareOpenAnimation = false;
    private boolean mIsResumed = false;
    private long mLastPauseUptimeMs = 0;
    private boolean mBeginDragLeftPage = false;
    private boolean mBeginDragLibraryPage = false;
    private int mMinFlingVelocity = MIN_FLING_VELOCITY;
    private int mMinSnapVelocity = MIN_SNAP_VELOCITY;
    private boolean mPendingShowRatingDialog = false;
    private final ExecutorService mWallpaperExecutor = Executors.newSingleThreadExecutor();
    private final AtomicBoolean mIsRestoringWallpaper = new AtomicBoolean(false);
    private int mLastNightMode = 0;
    private final Runnable mShowRatingDialogRunnable = new c(this, 0);
    private final Runnable mPlayOpenAnimationRunnable = new c(this, 1);
    private final Runnable mRestorePosition = new f(this);

    private void applyWallpaperBitmapOnWorker(Bitmap bitmap, int i6, int i7, boolean z5) {
        int wallpaperId;
        try {
            if (this.mWallpaperManager != null && !bitmap.isRecycled()) {
                if (z5) {
                    C1893f.w(getApplicationContext(), "wallpaper", bitmap, 100);
                }
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                    C1893f.q(getApplicationContext(), this.mWallpaperManager, bitmap.getWidth(), bitmap.getHeight());
                } else if (i6 > 0 && i7 > 0) {
                    C1893f.q(getApplicationContext(), this.mWallpaperManager, i6, i7);
                }
                boolean z6 = f3.f18254f;
                if (z6) {
                    this.mWallpaperManager.setBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), true, 3);
                } else {
                    this.mWallpaperManager.setBitmap(bitmap);
                }
                if (z6) {
                    wallpaperId = this.mWallpaperManager.getWallpaperId(1);
                    k0 k0Var = this.mTinyDB;
                    if (k0Var != null) {
                        k0Var.h(wallpaperId, "wallpaper_id");
                    }
                    Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
                    intent.setPackage(getPackageName());
                    intent.putExtra("extra_sync_prefs_only", true);
                    intent.putExtra("extra_wallpaper_id", wallpaperId);
                    sendBroadcast(intent);
                }
                C1893f blurWallpaperProvider = getBlurWallpaperProvider();
                if (blurWallpaperProvider != null) {
                    blurWallpaperProvider.y();
                }
            }
        } catch (IllegalArgumentException e) {
            e.getMessage();
        } catch (OutOfMemoryError e4) {
            e4.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public boolean isMyLauncherDefault() {
        return j0.v(this);
    }

    public boolean isScreenOffOrLocked() {
        PowerManager powerManager;
        boolean z5;
        boolean z6;
        PowerManager powerManager2;
        if (!f3.f18258k ? !((powerManager = this.mPowerManager) == null || powerManager.isScreenOn()) : !((powerManager2 = this.mPowerManager) == null || powerManager2.isInteractive())) {
            z5 = true;
        } else {
            z5 = false;
        }
        KeyguardManager keyguardManager = this.mKeyguardManager;
        if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z5 && !z6) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void lambda$new$0() {
        this.mRatingDialog = null;
    }

    public /* synthetic */ void lambda$new$1() {
        if (this.mPendingShowRatingDialog && this.mIsResumed && !isFinishing() && !isDestroyed() && !isScreenOffOrLocked() && getDragLayer() != null && getDragLayer().isAttachedToWindow()) {
            k0 k0Var = this.mTinyDB;
            if (k0Var != null && !k0Var.b("not_show_exit_dialog")) {
                d0 d0Var = this.mRequestSetDefaultLauncher;
                if (d0Var == null || !d0Var.b()) {
                    androidx.appcompat.app.h hVar = this.mDialogWarningWallpaper;
                    if (hVar == null || !hVar.isShowing()) {
                        androidx.appcompat.app.h hVar2 = this.mRatingDialog;
                        if (hVar2 == null || !hVar2.isShowing()) {
                            this.mPendingShowRatingDialog = false;
                            this.mCountOpenControlView = 0;
                            this.mNumberShowRateDialog += 8;
                            this.mRatingDialog = com.bumptech.glide.d.U(this, new c(this, 3));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            this.mPendingShowRatingDialog = false;
        }
    }

    public /* synthetic */ void lambda$new$2() {
        if (this.mHasPrepareOpenAnimation && this.mIsResumed && !isScreenOffOrLocked()) {
            this.mHasPrepareOpenAnimation = false;
            playOpenAnimation();
        }
    }

    public void lambda$refreshUiForNightModeChange$3(Workspace workspace, int i6, boolean z5) {
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        if (!isFinishing() && !isDestroyed()) {
            try {
                int pageCount = workspace.getPageCount();
                for (int i7 = 0; i7 < pageCount; i7++) {
                    if (i7 != i6) {
                        View childAt = workspace.getChildAt(i7);
                        if (childAt instanceof CellLayout) {
                            refreshContainerWidgetsForNightMode(((CellLayout) childAt).getShortcutsAndWidgets());
                        }
                    }
                }
                if (!z5 && (viewOnClickListenerC1988d = this.leftPage) != null) {
                    refreshWidgetTreeForNightMode(viewOnClickListenerC1988d);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public /* synthetic */ WindowInsets lambda$setupNavigationBarObserver$4(View view, WindowInsets windowInsets) {
        int ime;
        boolean isVisible;
        int navigationBars;
        boolean isVisible2;
        if (this.isHideNavigation && hasWindowFocus()) {
            ime = WindowInsets.Type.ime();
            isVisible = windowInsets.isVisible(ime);
            if (!isVisible) {
                navigationBars = WindowInsets.Type.navigationBars();
                isVisible2 = windowInsets.isVisible(navigationBars);
                if (isVisible2) {
                    applyNavigationBarVisibility(false);
                }
            }
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public /* synthetic */ void lambda$setupNavigationBarObserver$5() {
        if (this.isHideNavigation && hasWindowFocus()) {
            applyNavigationBarVisibility(true);
        }
    }

    public /* synthetic */ void lambda$setupNavigationBarObserver$6(View view, int i6) {
        if (this.isHideNavigation && hasWindowFocus() && (i6 & 2) == 0) {
            view.post(new c(this, 2));
        }
    }

    public /* synthetic */ void lambda$showSuggestWallpaperChangeDialog$7(View view) {
        this.mTinyDB.g("not_show_suggest_blur_effect_dialog", true);
        Intent intent = new Intent("com.luutinhit.launcherios.MY_ACTION_WALLPAPER_CHANGED");
        intent.setPackage(getPackageName());
        intent.putExtra("extra_sync_prefs_only", true);
        intent.putExtra("extra_not_show_blur_dialog", true);
        sendBroadcast(intent);
        com.bumptech.glide.d.N(this.mDialogWarningWallpaper);
        this.mDialogWarningWallpaper = null;
    }

    public /* synthetic */ void lambda$showSuggestWallpaperChangeDialog$8(View view) {
        com.bumptech.glide.d.N(this.mDialogWarningWallpaper);
        this.mDialogWarningWallpaper = null;
    }

    public /* synthetic */ void lambda$showSuggestWallpaperChangeDialog$9(View view) {
        com.bumptech.glide.d.N(this.mDialogWarningWallpaper);
        this.mDialogWarningWallpaper = null;
        startActivity(new Intent(this, (Class<?>) WallpaperActivity.class));
    }

    private void refreshContainerWidgetsForNightMode(V2 v22) {
        if (v22 != null) {
            int childCount = v22.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = v22.getChildAt(i6);
                if (childAt instanceof C1553a2) {
                    refreshWidgetTreeForNightMode(childAt);
                }
            }
        }
    }

    private void refreshUiForNightModeChange() {
        boolean z5;
        View view;
        try {
            com.bumptech.glide.d.N(this.mDialogWarningWallpaper);
            this.mDialogWarningWallpaper = null;
            com.bumptech.glide.d.N(this.mRatingDialog);
            this.mRatingDialog = null;
            Workspace workspace = getWorkspace();
            if (workspace == null) {
                ViewOnClickListenerC1988d viewOnClickListenerC1988d = this.leftPage;
                if (viewOnClickListenerC1988d != null) {
                    refreshWidgetTreeForNightMode(viewOnClickListenerC1988d);
                    return;
                }
                return;
            }
            int currentPage = workspace.getCurrentPage();
            if (workspace.Y0() && currentPage == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                ViewOnClickListenerC1988d viewOnClickListenerC1988d2 = this.leftPage;
                if (viewOnClickListenerC1988d2 != null) {
                    refreshWidgetTreeForNightMode(viewOnClickListenerC1988d2);
                }
            } else {
                View childAt = workspace.getChildAt(currentPage);
                if (childAt instanceof CellLayout) {
                    refreshContainerWidgetsForNightMode(((CellLayout) childAt).getShortcutsAndWidgets());
                }
            }
            if (getWindow() != null) {
                view = getWindow().getDecorView();
            } else {
                view = workspace;
            }
            view.postOnAnimation(new b(this, workspace, currentPage, z5));
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void refreshWidgetTreeForNightMode(View view) {
        if (view != null) {
            if (view instanceof D3.d) {
                D3.d dVar = (D3.d) view;
                dVar.j0(false);
                dVar.invalidate();
            } else if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    refreshWidgetTreeForNightMode(viewGroup.getChildAt(i6));
                }
            }
        }
    }

    private int[] resolveTargetWallpaperSize() {
        return C1893f.n(getApplicationContext());
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r0.isRecycled() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r0.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        if (r0.isRecycled() != false) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void restoreWallpaperOnWorker(File file) {
        Bitmap bitmap = null;
        try {
            int[] resolveTargetWallpaperSize = resolveTargetWallpaperSize();
            int i6 = resolveTargetWallpaperSize[0];
            boolean z5 = true;
            int i7 = resolveTargetWallpaperSize[1];
            if (file != null && file.exists() && file.length() > 0 && (bitmap = C1893f.g(file, i6, i7)) != null) {
                bitmap.getWidth();
                bitmap.getHeight();
            }
            if (bitmap == null) {
                bitmap = C1893f.h(getApplicationContext(), i6, i7);
            } else {
                z5 = false;
            }
            if (bitmap != null && !bitmap.isRecycled()) {
                applyWallpaperBitmapOnWorker(bitmap, i6, i7, z5);
            }
            this.mIsRestoringWallpaper.set(false);
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                this.mIsRestoringWallpaper.set(false);
            }
        }
    }

    public void scheduleShowRatingDialog() {
        this.mPendingShowRatingDialog = true;
        if (getDragLayer() != null) {
            getDragLayer().removeCallbacks(this.mShowRatingDialogRunnable);
            getDragLayer().postDelayed(this.mShowRatingDialogRunnable, RATING_DIALOG_SHOW_DELAY_MS);
        }
    }

    private void setupNavigationBarObserver() {
        try {
            final View decorView = getWindow().getDecorView();
            if (Build.VERSION.SDK_INT >= 30) {
                decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.luutinhit.launcher6.ioslauncher.d
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        WindowInsets lambda$setupNavigationBarObserver$4;
                        lambda$setupNavigationBarObserver$4 = IOSLauncher.this.lambda$setupNavigationBarObserver$4(view, windowInsets);
                        return lambda$setupNavigationBarObserver$4;
                    }
                });
            } else {
                decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.luutinhit.launcher6.ioslauncher.e
                    @Override // android.view.View.OnSystemUiVisibilityChangeListener
                    public final void onSystemUiVisibilityChange(int i6) {
                        IOSLauncher.this.lambda$setupNavigationBarObserver$6(decorView, i6);
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void showSuggestWallpaperChangeDialog() {
        int i6;
        k0 k0Var = this.mTinyDB;
        if (k0Var != null && !k0Var.f24797a.getBoolean("not_show_suggest_blur_effect_dialog", false)) {
            androidx.appcompat.app.h hVar = this.mDialogWarningWallpaper;
            if (hVar == null || !hVar.isShowing()) {
                try {
                    View inflate = getLayoutInflater().inflate(R.layout.dialog_suggest_blur_effect, (ViewGroup) null);
                    LinearLayoutRound linearLayoutRound = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) inflate.findViewById(R.id.dialog_rating_icon);
                    TextView textView = (TextView) inflate.findViewById(R.id.dialog_rating_app_name);
                    TextView textView2 = (TextView) inflate.findViewById(R.id.dialog_rating_title);
                    SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_negative);
                    SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_never);
                    SmoothButton smoothButton3 = (SmoothButton) inflate.findViewById(R.id.dialog_blur_effect_button_positive);
                    boolean F4 = com.bumptech.glide.d.F(this);
                    com.bumptech.glide.d.a0(linearLayoutRound, F4);
                    com.bumptech.glide.d.f0(textView, F4);
                    com.bumptech.glide.d.c0(textView2, F4);
                    com.bumptech.glide.d.X(smoothButton, F4);
                    com.bumptech.glide.d.X(smoothButton2, F4);
                    com.bumptech.glide.d.d0(smoothButton3, F4);
                    if (appCompatImageView != null) {
                        if (F4) {
                            i6 = R.color.smooth_dialog_destructive_dark;
                        } else {
                            i6 = R.color.smooth_dialog_destructive_light;
                        }
                        android.support.v4.media.session.i.H(appCompatImageView, ColorStateList.valueOf(android.support.v4.media.session.i.l(this, i6)));
                    }
                    E1.h hVar2 = new E1.h(this);
                    androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) hVar2.f1071l;
                    dVar.f4885k = inflate;
                    dVar.f4881f = false;
                    androidx.appcompat.app.h f6 = hVar2.f();
                    this.mDialogWarningWallpaper = f6;
                    com.bumptech.glide.d.M(f6);
                    if (smoothButton2 != null) {
                        final int i7 = 2;
                        smoothButton2.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.ioslauncher.a

                            /* renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ IOSLauncher f18380l;

                            {
                                this.f18380l = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i7) {
                                    case 0:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$8(view);
                                        return;
                                    case 1:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$9(view);
                                        return;
                                    default:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$7(view);
                                        return;
                                }
                            }
                        });
                    }
                    if (smoothButton != null) {
                        final int i8 = 0;
                        smoothButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.ioslauncher.a

                            /* renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ IOSLauncher f18380l;

                            {
                                this.f18380l = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$8(view);
                                        return;
                                    case 1:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$9(view);
                                        return;
                                    default:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$7(view);
                                        return;
                                }
                            }
                        });
                    }
                    if (smoothButton3 != null) {
                        final int i9 = 1;
                        smoothButton3.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcher6.ioslauncher.a

                            /* renamed from: l, reason: collision with root package name */
                            public final /* synthetic */ IOSLauncher f18380l;

                            {
                                this.f18380l = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i9) {
                                    case 0:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$8(view);
                                        return;
                                    case 1:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$9(view);
                                        return;
                                    default:
                                        this.f18380l.lambda$showSuggestWallpaperChangeDialog$7(view);
                                        return;
                                }
                            }
                        });
                    }
                    this.mDialogWarningWallpaper.show();
                    com.bumptech.glide.d.b(this.mDialogWarningWallpaper, this, false);
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }

    public void zoomInLauncherView() {
        f5.d.b().e("OPEN_ANIM");
        if (getDragLayer() != null) {
            if (getDragLayer().getScaleX() != 1.0f || getDragLayer().getScaleY() != 1.0f) {
                getDragLayer().setScaleX(1.0f);
                getDragLayer().setScaleY(1.0f);
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i6 = configuration.uiMode;
        configuration.getLayoutDirection();
        this.isRTL = f3.z(getResources());
        float f6 = getResources().getDisplayMetrics().density;
        this.mMinFlingVelocity = (int) (250.0f * f6);
        this.mMinSnapVelocity = (int) (f6 * 1500.0f);
        int i7 = configuration.uiMode & 48;
        if (i7 != this.mLastNightMode) {
            this.mLastNightMode = i7;
            refreshUiForNightModeChange();
        }
        syncGeometryForConfigOrResume(configuration);
    }

    @Override // com.luutinhit.launcher6.Launcher, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (f3.f18258k) {
            getWindow().setExitTransition(null);
            getWindow().setEnterTransition(null);
            getWindow().setAllowReturnTransitionOverlap(false);
            getWindow().setAllowEnterTransitionOverlap(false);
            getWindow().setTransitionBackgroundFadeDuration(0L);
        }
        setLauncherCallbacks(new i(this));
        super.onCreate(bundle);
        if (isDuplicateInstance()) {
            return;
        }
        this.mPowerManager = (PowerManager) getSystemService("power");
        this.mKeyguardManager = (KeyguardManager) getSystemService("keyguard");
        this.mInputMethodManager = (InputMethodManager) getSystemService("input_method");
        setupNavigationBarObserver();
        applyNavigationBarVisibility(true);
        float f6 = getResources().getDisplayMetrics().density;
        this.mMinFlingVelocity = (int) (250.0f * f6);
        this.mMinSnapVelocity = (int) (f6 * 1500.0f);
        this.mLastNightMode = getResources().getConfiguration().uiMode & 48;
    }

    @Override // com.luutinhit.launcher6.Launcher, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
    }

    @Override // com.luutinhit.launcher6.Launcher
    public void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
    }

    public void playOpenAnimation() {
        try {
            if (getHotseat() != null && getHotseat().f17039X0) {
                getHotseat().m0();
            }
            if (getWorkspace() != null) {
                ArrayList<V2> allShortcutAndWidgetContainers = getWorkspace().getAllShortcutAndWidgetContainers();
                int size = allShortcutAndWidgetContainers.size();
                int i6 = 0;
                while (i6 < size) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    i6++;
                    V2 v23 = v22;
                    if (v23 != null) {
                        try {
                            if (v23.f17413w) {
                                v23.i();
                            }
                        } catch (Throwable unused) {
                            ValueAnimator valueAnimator = v23.f17389A;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                                v23.f17389A = null;
                            }
                            v23.d();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
            runOnUiThread(this.mRestorePosition);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:2:0x0000, B:7:0x0006, B:11:0x000e, B:13:0x0014, B:15:0x001a, B:17:0x0024, B:19:0x002a, B:21:0x0032, B:23:0x003a, B:27:0x0053, B:29:0x005c, B:31:0x0064, B:32:0x006a, B:33:0x007a, B:35:0x007e, B:37:0x0084, B:41:0x008e, B:45:0x0044, B:47:0x004c), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prepareOpenAnimation() {
        Workspace workspace;
        V2 shortcutsAndWidgets;
        boolean z5;
        try {
            if (this.isUnlockAnim && (workspace = getWorkspace()) != null) {
                int currentWorkspaceScreen = getCurrentWorkspaceScreen();
                if (currentWorkspaceScreen == 0 && workspace.Y0()) {
                    currentWorkspaceScreen = workspace.getDefaultPage();
                }
                if (currentWorkspaceScreen >= 0 && currentWorkspaceScreen < workspace.getPageCount()) {
                    View childAt = workspace.getChildAt(currentWorkspaceScreen);
                    if ((childAt instanceof CellLayout) && (shortcutsAndWidgets = ((CellLayout) childAt).getShortcutsAndWidgets()) != null) {
                        boolean z6 = true;
                        if (shortcutsAndWidgets.getChildCount() != 0) {
                            View childAt2 = shortcutsAndWidgets.getChildAt(0);
                            if ((childAt2 instanceof ViewOnClickListenerC1988d) || (childAt2 instanceof n)) {
                                z5 = true;
                                if (z5) {
                                    shortcutsAndWidgets.j();
                                    if (getHotseat() != null) {
                                        Hotseat hotseat = getHotseat();
                                        ValueAnimator valueAnimator = hotseat.f17048g1;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                            hotseat.f17048g1 = null;
                                        }
                                        hotseat.f17039X0 = true;
                                        hotseat.n0();
                                        hotseat.setTranslationY(hotseat.j0());
                                        hotseat.setAlpha(0.0f);
                                    }
                                    if (!shortcutsAndWidgets.f17413w && (getHotseat() == null || !getHotseat().f17039X0)) {
                                        z6 = false;
                                    }
                                    this.mHasPrepareOpenAnimation = z6;
                                    return;
                                }
                                return;
                            }
                        }
                        z5 = false;
                        if (z5) {
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void release() {
        this.mWallpaperExecutor.shutdown();
    }

    public void trySchedulePlayOpenAnimation() {
        boolean z5;
        if (this.mHasPrepareOpenAnimation && this.mIsResumed && !isScreenOffOrLocked() && getDragLayer() != null) {
            getDragLayer().removeCallbacks(this.mPlayOpenAnimationRunnable);
            getDragLayer().removeCallbacks(this.mRestorePosition);
            if (getHotseat() != null && getHotseat().f17039X0) {
                Hotseat hotseat = getHotseat();
                if (hotseat.f17039X0) {
                    hotseat.n0();
                    if (!Launcher.isUseLiquidGlass && !hotseat.h1 && hotseat.getLayerType() == 0 && hotseat.isAttachedToWindow() && hotseat.getWidth() > 0 && hotseat.getHeight() > 0) {
                        S1.e(2, hotseat);
                        S1.d(hotseat);
                        hotseat.h1 = true;
                    }
                }
            }
            if (getWorkspace() != null) {
                ArrayList<V2> allShortcutAndWidgetContainers = getWorkspace().getAllShortcutAndWidgetContainers();
                int size = allShortcutAndWidgetContainers.size();
                int i6 = 0;
                while (i6 < size) {
                    V2 v22 = allShortcutAndWidgetContainers.get(i6);
                    i6++;
                    V2 v23 = v22;
                    if (v23 != null && (z5 = v23.f17413w) && z5 && v23.f17396H > 0) {
                        v23.r(0.0f);
                        for (int i7 = 0; i7 < v23.f17396H; i7++) {
                            View view = v23.f17390B[i7];
                            if (!v23.f17395G[i7] && view != null && view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0 && view.getLayerType() == 0 && (!(view instanceof LiquidGlassView) || !((LiquidGlassView) view).B())) {
                                S1.e(2, view);
                                S1.d(view);
                                v23.f17395G[i7] = true;
                            }
                        }
                    }
                }
            }
            getDragLayer().postOnAnimation(this.mPlayOpenAnimationRunnable);
            getDragLayer().postOnAnimationDelayed(this.mRestorePosition, 1200L);
        }
    }
}
