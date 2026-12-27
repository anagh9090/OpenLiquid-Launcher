package w3;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Hotseat;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.f3;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f24563q;

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f24564a;

    /* renamed from: b, reason: collision with root package name */
    public final D3.s f24565b;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f24567d;
    public final boolean e;

    /* renamed from: h, reason: collision with root package name */
    public DragLayer f24569h;

    /* renamed from: i, reason: collision with root package name */
    public Workspace f24570i;

    /* renamed from: j, reason: collision with root package name */
    public Hotseat f24571j;

    /* renamed from: k, reason: collision with root package name */
    public View f24572k;

    /* renamed from: f, reason: collision with root package name */
    public int f24568f = -1;
    public float g = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24573l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24574m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f24575n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f24576o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f24577p = false;

    /* renamed from: c, reason: collision with root package name */
    public View f24566c = null;

    static {
        new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);
        new PathInterpolator(0.32f, 0.0f, 0.2f, 1.0f);
        f24563q = true;
    }

    public F(Launcher launcher, D3.s sVar) {
        boolean z5;
        boolean z6 = false;
        this.f24564a = launcher;
        this.f24565b = sVar;
        if (Build.VERSION.SDK_INT >= 31 && launcher != null && launcher.isRenderEffectSupport) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.e = z5;
        if (f24563q && f(launcher)) {
            z6 = true;
        }
        this.f24567d = z6;
    }

    public static boolean f(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                if (activityManager.isLowRamDevice() || Runtime.getRuntime().availableProcessors() < 4) {
                    return false;
                }
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                if (memoryInfo.totalMem < 3221225472L) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        return true;
    }

    public final void a(float f6) {
        Launcher launcher;
        Workspace workspace;
        Hotseat hotseat;
        View findViewById;
        if ((g() || f6 != 1.0f || this.g != 1.0f) && (launcher = this.f24564a) != null) {
            if (!this.f24576o || (workspace = this.f24570i) == null) {
                workspace = launcher.getWorkspace();
            }
            if (workspace != null) {
                f3.F(workspace, f6);
                f3.G(workspace, f6);
            }
            if (!this.f24576o || (hotseat = this.f24571j) == null) {
                hotseat = launcher.getHotseat();
            }
            if (hotseat != null) {
                f3.F(hotseat, f6);
                f3.G(hotseat, f6);
            }
            if (!this.f24576o || (findViewById = this.f24572k) == null) {
                findViewById = launcher.findViewById(R.id.page_indicator);
            }
            if (findViewById != null) {
                f3.F(findViewById, f6);
                f3.G(findViewById, f6);
            }
        }
    }

    public final void b(float f6) {
        boolean z5;
        boolean i6;
        boolean i7;
        int i8;
        boolean z6;
        DragLayer dragLayer;
        DragLayer dragLayer2;
        Workspace workspace;
        Hotseat hotseat;
        View findViewById;
        Launcher launcher = this.f24564a;
        if (launcher != null) {
            float f7 = 0.0f;
            float max = Math.max(0.0f, Math.min(1.0f, f6));
            boolean z7 = false;
            if (this.f24576o) {
                z5 = this.f24574m;
            } else if (g() && h()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                float f8 = 1.0f - (0.04000002f * max);
                this.g = f8;
                a(f8);
            }
            boolean z8 = this.e;
            if (z8) {
                if (z8) {
                    if (this.f24576o) {
                        i7 = this.f24573l;
                    } else {
                        i7 = i();
                    }
                    if (max <= 0.015f) {
                        d();
                        return;
                    }
                    if (i7) {
                        launcher.showBlurWallpaperBackground(1.0f);
                    } else {
                        launcher.showBlurWallpaperBackground(max);
                    }
                    float f9 = max * 24.0f;
                    if (f9 <= 8.0f) {
                        i8 = 2;
                    } else {
                        i8 = 4;
                    }
                    int min = Math.min(Math.round(f9 / i8) * i8, 24);
                    if (min != this.f24568f) {
                        this.f24568f = min;
                        if (this.f24576o) {
                            z6 = this.f24575n;
                        } else {
                            if (launcher != null && (dragLayer = launcher.getDragLayer()) != null) {
                                ViewParent parent = this.f24565b.getParent();
                                while (true) {
                                    if (parent == null) {
                                        break;
                                    }
                                    if (parent == dragLayer) {
                                        z7 = true;
                                        break;
                                    }
                                    parent = parent.getParent();
                                }
                            }
                            z6 = z7;
                        }
                        if (z6) {
                            if (!this.f24576o || (workspace = this.f24570i) == null) {
                                workspace = launcher.getWorkspace();
                            }
                            if (!this.f24576o || (hotseat = this.f24571j) == null) {
                                hotseat = launcher.getHotseat();
                            }
                            if (!this.f24576o || (findViewById = this.f24572k) == null) {
                                findViewById = launcher.findViewById(R.id.page_indicator);
                            }
                            if (min == 0) {
                                E.c(workspace);
                                E.c(hotseat);
                                E.c(findViewById);
                                return;
                            } else {
                                E.a(min, workspace);
                                E.b(min, hotseat);
                                E.b(min, findViewById);
                                return;
                            }
                        }
                        if (!this.f24576o || (dragLayer2 = this.f24569h) == null) {
                            dragLayer2 = launcher.getDragLayer();
                        }
                        if (dragLayer2 != null) {
                            if (min == 0) {
                                SparseArray sparseArray = E.f24559a;
                                dragLayer2.setRenderEffect(null);
                                return;
                            } else {
                                E.a(min, dragLayer2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.f24577p || max > 0.001f) {
                f7 = Math.max(0.01f, max);
            }
            launcher.showFolderBlurBackground(f7);
            if (this.f24576o) {
                i6 = this.f24573l;
            } else {
                i6 = i();
            }
            if (i6) {
                launcher.showBlurWallpaperBackground(1.0f);
            }
        }
    }

    public final void c() {
        boolean i6;
        if (this.e) {
            d();
        }
        Launcher launcher = this.f24564a;
        if (launcher != null && launcher.getBlurBackground() != null) {
            launcher.getBlurBackground().r(0, false);
        }
        if (launcher != null) {
            if (this.f24576o) {
                i6 = this.f24573l;
            } else {
                i6 = i();
            }
            if (i6) {
                launcher.showBlurWallpaperBackground(1.0f);
            } else {
                launcher.showBlurWallpaperBackground(0.0f);
            }
        }
        this.f24568f = -1;
    }

    public final void d() {
        Launcher launcher;
        DragLayer dragLayer;
        Workspace workspace;
        Hotseat hotseat;
        View findViewById;
        boolean i6;
        if (this.e && (launcher = this.f24564a) != null) {
            if (!this.f24576o || (dragLayer = this.f24569h) == null) {
                dragLayer = launcher.getDragLayer();
            }
            if (dragLayer != null) {
                SparseArray sparseArray = E.f24559a;
                dragLayer.setRenderEffect(null);
            }
            if (!this.f24576o || (workspace = this.f24570i) == null) {
                workspace = launcher.getWorkspace();
            }
            if (workspace != null) {
                SparseArray sparseArray2 = E.f24559a;
                workspace.setRenderEffect(null);
            }
            if (!this.f24576o || (hotseat = this.f24571j) == null) {
                hotseat = launcher.getHotseat();
            }
            if (hotseat != null) {
                SparseArray sparseArray3 = E.f24559a;
                hotseat.setRenderEffect(null);
            }
            if (!this.f24576o || (findViewById = this.f24572k) == null) {
                findViewById = launcher.findViewById(R.id.page_indicator);
            }
            if (findViewById != null) {
                SparseArray sparseArray4 = E.f24559a;
                findViewById.setRenderEffect(null);
            }
            this.f24568f = 0;
            if (this.f24576o) {
                i6 = this.f24573l;
            } else {
                i6 = i();
            }
            if (i6) {
                launcher.showBlurWallpaperBackground(1.0f);
            } else {
                launcher.showBlurWallpaperBackground(0.0f);
            }
        }
    }

    public final void e() {
        if (this.g != 1.0f) {
            this.g = 1.0f;
            a(1.0f);
        }
        c();
        this.f24576o = false;
        this.f24577p = false;
        this.f24575n = false;
        this.f24569h = null;
        this.f24570i = null;
        this.f24571j = null;
        this.f24572k = null;
    }

    public final boolean g() {
        if (f24563q && this.f24567d) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (i()) {
            return false;
        }
        View view = this.f24566c;
        if (view == null) {
            return true;
        }
        while (view != null && !(view instanceof CellLayout) && !(view instanceof Hotseat) && !(view instanceof Workspace)) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return true;
    }

    public final boolean i() {
        Launcher launcher = this.f24564a;
        if (launcher != null && launcher.isOpeningLeftPage()) {
            return true;
        }
        View view = this.f24566c;
        if (view == null) {
            return false;
        }
        while (view != null) {
            if ((view instanceof ViewOnClickListenerC1988d) || view.getClass().getName().contains("leftpage") || view.getClass().getName().contains("LeftPage")) {
                return true;
            }
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        return false;
    }

    public final void j(boolean z5) {
        boolean z6;
        Workspace workspace;
        Hotseat hotseat;
        View findViewById;
        DragLayer dragLayer;
        this.f24577p = z5;
        Launcher launcher = this.f24564a;
        boolean z7 = false;
        if (launcher == null) {
            this.f24576o = false;
            return;
        }
        this.f24569h = launcher.getDragLayer();
        this.f24570i = launcher.getWorkspace();
        this.f24571j = launcher.getHotseat();
        this.f24572k = launcher.findViewById(R.id.page_indicator);
        this.f24573l = i();
        if (g() && !this.f24573l && h()) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f24574m = z6;
        if (launcher != null && (dragLayer = launcher.getDragLayer()) != null) {
            ViewParent parent = this.f24565b.getParent();
            while (true) {
                if (parent == null) {
                    break;
                }
                if (parent == dragLayer) {
                    z7 = true;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.f24575n = z7;
        this.f24576o = true;
        if (this.f24574m) {
            if (g()) {
                if (!this.f24576o || (workspace = this.f24570i) == null) {
                    workspace = launcher.getWorkspace();
                }
                if (workspace != null && workspace.getWidth() > 0 && workspace.getHeight() > 0) {
                    workspace.setPivotX(workspace.getWidth() * 0.5f);
                    workspace.setPivotY(workspace.getHeight() * 0.5f);
                }
                if (!this.f24576o || (hotseat = this.f24571j) == null) {
                    hotseat = launcher.getHotseat();
                }
                if (hotseat != null && hotseat.getWidth() > 0 && hotseat.getHeight() > 0) {
                    hotseat.setPivotX(hotseat.getWidth() * 0.5f);
                    hotseat.setPivotY(hotseat.getHeight() * 0.5f);
                }
                if (!this.f24576o || (findViewById = this.f24572k) == null) {
                    findViewById = launcher.findViewById(R.id.page_indicator);
                }
                if (findViewById != null && findViewById.getWidth() > 0 && findViewById.getHeight() > 0) {
                    findViewById.setPivotX(findViewById.getWidth() * 0.5f);
                    findViewById.setPivotY(findViewById.getHeight() * 0.5f);
                }
            }
        } else if (this.g != 1.0f) {
            this.g = 1.0f;
            a(1.0f);
        }
        if (z5 && !this.e) {
            launcher.showFolderBlurBackground(0.01f);
        }
    }
}
