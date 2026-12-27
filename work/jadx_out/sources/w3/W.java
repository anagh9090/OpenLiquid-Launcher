package w3;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.luutinhit.launcher6.BlurScreenLayout;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.c3;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: p, reason: collision with root package name */
    public static final DecelerateInterpolator f24702p = new DecelerateInterpolator();

    /* renamed from: q, reason: collision with root package name */
    public static final AccelerateInterpolator f24703q = new AccelerateInterpolator(0.25f);

    /* renamed from: r, reason: collision with root package name */
    public static final AccelerateInterpolator f24704r = new AccelerateInterpolator(0.18f);

    /* renamed from: a, reason: collision with root package name */
    public final GestureDetector f24705a;

    /* renamed from: b, reason: collision with root package name */
    public final int f24706b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24707c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24708d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public float f24709f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public final int f24710h;

    /* renamed from: i, reason: collision with root package name */
    public float f24711i;

    /* renamed from: k, reason: collision with root package name */
    public X.e f24713k;

    /* renamed from: l, reason: collision with root package name */
    public final Launcher f24714l;

    /* renamed from: m, reason: collision with root package name */
    public SearchViewLayout f24715m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f24716n;

    /* renamed from: j, reason: collision with root package name */
    public boolean f24712j = true;

    /* renamed from: o, reason: collision with root package name */
    public int f24717o = -1;

    public W(Launcher launcher, int i6) {
        this.f24714l = launcher;
        this.f24710h = i6 / 10;
        this.f24716n = Build.VERSION.SDK_INT >= 31 && launcher.isRenderEffectSupport;
        this.f24705a = new GestureDetector(launcher, new S3.a(1, this));
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launcher);
        this.f24706b = viewConfiguration.getScaledTouchSlop();
        this.f24707c = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    public final void a() {
        SearchViewLayout searchViewLayout = this.f24715m;
        if (searchViewLayout != null) {
            searchViewLayout.animate().setListener(null).setUpdateListener(null).cancel();
        }
        BlurScreenLayout blurBackground = this.f24714l.getBlurBackground();
        if (blurBackground != null) {
            blurBackground.animate().setListener(null).setUpdateListener(null).cancel();
        }
        X.e eVar = this.f24713k;
        if (eVar != null && eVar.e) {
            eVar.b();
        }
    }

    public final void b() {
        if (!this.f24716n) {
            return;
        }
        Launcher launcher = this.f24714l;
        DragLayer dragLayer = launcher.getDragLayer();
        if (dragLayer != null) {
            SparseArray sparseArray = V.f24701a;
            dragLayer.setRenderEffect(null);
        }
        if (!launcher.isOpeningLeftPage() && !launcher.isOpeningAppsLibrary()) {
            launcher.showBlurWallpaperBackground(0.0f);
        }
        this.f24717o = 0;
    }

    public final SearchViewLayout c() {
        if (this.f24715m == null) {
            SearchViewLayout ensureSearchView = this.f24714l.ensureSearchView();
            this.f24715m = ensureSearchView;
            if (ensureSearchView != null && this.f24713k == null) {
                this.f24713k = new X.e(ensureSearchView, X.e.f4009m);
                X.f fVar = new X.f();
                fVar.a(1.0f);
                fVar.b(200.0f);
                X.e eVar = this.f24713k;
                eVar.f4023j = fVar;
                U u4 = new U(0, this);
                ArrayList arrayList = eVar.f4021h;
                if (!arrayList.contains(u4)) {
                    arrayList.add(u4);
                }
            }
        }
        return this.f24715m;
    }

    public final boolean d() {
        Launcher launcher = this.f24714l;
        if (!launcher.isWidgetConfigOverlayShowing() && !launcher.isShaking() && !launcher.isWidgetsViewVisible() && !launcher.isOpeningFolder() && !launcher.isOpeningFloatingMenu() && !launcher.isOpeningAppsLibrary() && !launcher.isOpeningLeftPage()) {
            if (launcher.getDragController() == null || !launcher.getDragController().f17973f) {
                Workspace workspace = launcher.getWorkspace();
                if (workspace != null) {
                    if (!workspace.S() && !workspace.A1()) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final void e(MotionEvent motionEvent) {
        SearchViewLayout searchViewLayout;
        boolean z5;
        if (!this.f24714l.isWidgetConfigOverlayShowing()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f24708d = false;
                this.f24711i = 0.0f;
                this.f24712j = true;
                this.f24709f = motionEvent.getX();
                this.g = motionEvent.getY();
                SearchViewLayout searchViewLayout2 = this.f24715m;
                if ((searchViewLayout2 != null && searchViewLayout2.f20355k != L3.f.f2066n) || d()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.e = z5;
                if (z5) {
                    return;
                }
            } else if (actionMasked == 2) {
                if (!this.e) {
                    if (!this.f24708d) {
                        if (d()) {
                            this.e = true;
                            return;
                        }
                        float x2 = motionEvent.getX() - this.f24709f;
                        float y5 = motionEvent.getY() - this.g;
                        float abs = Math.abs(x2);
                        float abs2 = Math.abs(y5);
                        if (abs > this.f24706b && abs >= abs2) {
                            this.e = true;
                            return;
                        } else if (y5 < (-r7) && abs2 > abs) {
                            this.e = true;
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if (actionMasked == 5 && !this.f24708d) {
                this.e = true;
                return;
            }
            if (this.e) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.f24712j = true;
                    this.f24708d = false;
                    this.e = false;
                    this.f24711i = 0.0f;
                    this.f24717o = -1;
                    return;
                }
                return;
            }
            this.f24705a.onTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return;
            }
            if (this.f24712j && (searchViewLayout = this.f24715m) != null && searchViewLayout.f20355k == L3.f.f2063k) {
                if (actionMasked == 1 && Math.abs(this.f24711i) > this.f24710h) {
                    f(this.f24707c);
                } else if (this.f24715m != null) {
                    a();
                    this.f24715m.animate().alpha(0.0f).setDuration(Math.max(200, (int) (this.f24715m.getAlpha() * 368.0f))).setInterpolator(f24702p).setUpdateListener(new D3.k(11, this)).setListener(new B0.l(18, this)).start();
                    X.e eVar = this.f24713k;
                    if (eVar != null) {
                        eVar.a(0.0f);
                        this.f24713k.e();
                    }
                    this.f24712j = false;
                }
            }
            this.f24712j = true;
            this.f24708d = false;
            this.e = false;
            this.f24711i = 0.0f;
            this.f24717o = -1;
        }
    }

    public final void f(float f6) {
        SearchViewLayout c6 = c();
        if (c6 == null) {
            return;
        }
        a();
        c6.animate().alpha(1.0f).setDuration(Math.max(200, (int) ((1.0f - c6.getAlpha()) * 368.0f))).setInterpolator(f24702p).setUpdateListener(new S(this, c6, 1)).withEndAction(new T(this, 1)).start();
        X.e eVar = this.f24713k;
        eVar.f4016a = f6;
        eVar.a(0.0f);
        this.f24713k.e();
        this.f24712j = false;
    }

    public final void g(float f6) {
        int min;
        RenderEffect createBlurEffect;
        if (f6 <= 0.1f) {
            b();
            return;
        }
        if (this.f24716n && (min = Math.min(Math.round((f6 * 72.0f) / 6.0f) * 6, 72)) != this.f24717o) {
            Launcher launcher = this.f24714l;
            launcher.showBlurWallpaperBackground(f6);
            this.f24717o = min;
            DragLayer dragLayer = launcher.getDragLayer();
            if (dragLayer != null) {
                if (min == 0) {
                    SparseArray sparseArray = V.f24701a;
                    dragLayer.setRenderEffect(null);
                    return;
                }
                SparseArray sparseArray2 = V.f24701a;
                if (min > 0) {
                    SparseArray sparseArray3 = V.f24701a;
                    RenderEffect g = c3.g(sparseArray3.get(min));
                    if (g == null) {
                        float f7 = min;
                        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(Color.argb(Math.round((f7 / 72.0f) * 0.33f * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_ATOP);
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        createBlurEffect = RenderEffect.createBlurEffect(f7, f7, Shader.TileMode.CLAMP);
                        g = RenderEffect.createColorFilterEffect(porterDuffColorFilter, createBlurEffect);
                        sparseArray3.put(min, g);
                    }
                    dragLayer.setRenderEffect(g);
                }
            }
        }
    }
}
