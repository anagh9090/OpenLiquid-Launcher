package t3;

import B.g;
import B0.l;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1639q;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Launcher;
import m3.n;
import w3.a0;

/* renamed from: t3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2133c {

    /* renamed from: D, reason: collision with root package name */
    public ViewOutlineProvider f24125D;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ SharedPreferencesOnSharedPreferenceChangeListenerC2135e f24127F;

    /* renamed from: c, reason: collision with root package name */
    public final float f24130c;

    /* renamed from: d, reason: collision with root package name */
    public final float f24131d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final float f24132f;
    public ValueAnimator g;

    /* renamed from: h, reason: collision with root package name */
    public g f24133h;

    /* renamed from: i, reason: collision with root package name */
    public RunnableC2132b f24134i;

    /* renamed from: a, reason: collision with root package name */
    public final PathInterpolator f24128a = new PathInterpolator(0.24f, 0.0f, 0.18f, 1.0f);

    /* renamed from: b, reason: collision with root package name */
    public final PathInterpolator f24129b = new PathInterpolator(0.3f, 0.0f, 0.22f, 1.0f);

    /* renamed from: j, reason: collision with root package name */
    public boolean f24135j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f24136k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24137l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24138m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f24139n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f24140o = false;

    /* renamed from: p, reason: collision with root package name */
    public float f24141p = 0.0f;

    /* renamed from: q, reason: collision with root package name */
    public float f24142q = 1.0f;

    /* renamed from: r, reason: collision with root package name */
    public float f24143r = 1.0f;

    /* renamed from: s, reason: collision with root package name */
    public float f24144s = 0.5f;

    /* renamed from: t, reason: collision with root package name */
    public float f24145t = 0.0f;

    /* renamed from: u, reason: collision with root package name */
    public float f24146u = 0.0f;

    /* renamed from: v, reason: collision with root package name */
    public float f24147v = 0.24f;

    /* renamed from: w, reason: collision with root package name */
    public float f24148w = 0.22f;

    /* renamed from: x, reason: collision with root package name */
    public float f24149x = 2.4f;

    /* renamed from: y, reason: collision with root package name */
    public float f24150y = -1.0f;

    /* renamed from: z, reason: collision with root package name */
    public float f24151z = -1.0f;

    /* renamed from: A, reason: collision with root package name */
    public float f24122A = -1.0f;

    /* renamed from: B, reason: collision with root package name */
    public float f24123B = -1.0f;

    /* renamed from: C, reason: collision with root package name */
    public boolean f24124C = false;

    /* renamed from: E, reason: collision with root package name */
    public final B2.c f24126E = new B2.c(10, this);

    public C2133c(SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e, float f6) {
        this.f24127F = sharedPreferencesOnSharedPreferenceChangeListenerC2135e;
        this.f24130c = 16.0f * f6;
        this.f24131d = 60.0f * f6;
        this.e = 12.0f * f6;
        this.f24132f = f6 * 10.0f;
    }

    public final void a() {
        ValueAnimator valueAnimator;
        g gVar = this.f24133h;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        if (gVar == null && this.f24134i == null) {
            if (this.f24137l && (valueAnimator = this.g) != null && valueAnimator.isRunning()) {
                return;
            }
            float f6 = this.f24141p;
            if (f6 <= 0.01f) {
                f6 = 1.0f;
            }
            float a6 = n.a(f6, 0.01f, 1.0f);
            f();
            g();
            this.f24137l = true;
            this.f24136k = false;
            long max = Math.max(168L, Math.round(n.b(a6) * ((float) Math.max(260L, sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getResources().getInteger(R.integer.config_folderCollapseDuration)))));
            c(a6);
            k(a6, 0.0f, max, this.f24129b);
            return;
        }
        h();
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.l0();
    }

    public final void b(boolean z5) {
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getParent() != null) {
            h();
            f();
            this.f24138m = z5;
            this.f24137l = false;
            this.f24136k = false;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setAlpha(0.0f);
            ViewTreeObserver viewTreeObserver = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                g gVar = new g(2, this);
                this.f24133h = gVar;
                viewTreeObserver.addOnPreDrawListener(gVar);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.requestLayout();
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidate();
                return;
            }
            d();
        }
    }

    public final void c(float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        float o5;
        boolean z8;
        float f13;
        int i7;
        float f14;
        float o6;
        Launcher launcher;
        float b2 = n.b(f6);
        this.f24141p = b2;
        float min = Math.min(this.f24131d, Math.min(this.f24142q, this.f24143r));
        float f15 = min * 0.5f;
        float min2 = Math.min(this.f24130c, f15);
        if (b2 < 0.26f) {
            float f16 = b2 / 0.26f;
            f8 = n.n(min2, min, f16);
            f9 = f8 * 0.5f;
            f10 = 0.0f;
            f11 = n.o(0.0f, 0.55f, f16);
            f7 = f8;
        } else {
            float f17 = (b2 - 0.26f) / 0.74f;
            float n2 = n.n(min, this.f24142q, f17);
            float n5 = n.n(min, this.f24143r, f17);
            float min3 = Math.min(Math.min(n2, n5) * 0.5f, n.n(f15, this.f24146u, n.o(0.0f, 0.85f, f17)));
            f7 = n5;
            f8 = n2;
            f9 = min3;
            f10 = f17;
            f11 = 1.0f;
        }
        this.f24150y = f9;
        if (this.f24138m) {
            f12 = -1.0f;
        } else {
            f12 = 1.0f;
        }
        float f18 = (1.0f - b2) * f12 * this.e;
        float max = Math.max(0.05f, f8 / this.f24142q);
        float max2 = Math.max(0.05f, f7 / this.f24143r);
        float f19 = this.f24144s * this.f24142q;
        float f20 = this.f24145t * this.f24143r;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setPivotX(f19);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setPivotY(f20);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleX(max);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleY(max2);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setTranslationX(0.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setTranslationY(f18);
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getAlpha() != f11) {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setAlpha(f11);
        }
        float c6 = n.c(f9, max, max2, this.f24142q, this.f24143r);
        float d6 = n.d(this.f24149x, max, max2, 2.5f);
        float n6 = n.n(0.45f, this.f24147v, f10);
        float n7 = n.n(0.45f, this.f24148w, f10);
        if (Math.abs(c6 - this.f24151z) > 0.5f) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (Math.abs(d6 - this.f24122A) > 0.25f) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (Math.abs(n6 - this.f24123B) > 0.005f) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z5) {
            this.f24150y = c6;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidateOutline();
        }
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.B()) {
            boolean z9 = z7;
            int[] iArr = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24174o1;
            boolean z10 = z5;
            float a6 = a0.a(1.0f, max, f19, iArr[0] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24171k1);
            float a7 = a0.a(1.0f, max2, f20, iArr[1] + sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24172l1 + f18);
            if (!z10 && !z6 && !z9) {
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.c0(a6, a7, max, max2);
            } else {
                this.f24151z = c6;
                this.f24122A = d6;
                this.f24123B = n6;
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.T(c6, n6, n7, d6);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.Y(a6, a7, max, max2);
            }
            i6 = 0;
        } else {
            boolean z11 = z5;
            if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getBackground() == null) {
                if (z11) {
                    this.f24151z = c6;
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setCornerRadius(c6);
                }
            } else {
                GradientDrawable gradientDrawable = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24176q1;
                if (gradientDrawable != null && z11) {
                    this.f24151z = c6;
                    gradientDrawable.setCornerRadius(c6);
                    i6 = 0;
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24176q1.setBounds(0, 0, Math.round(this.f24142q), Math.round(this.f24143r));
                    sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidate();
                }
            }
            i6 = 0;
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidate();
        }
        if (this.f24137l && (launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0) != null) {
            launcher.updateFloatingBlurCloseProgress(b2);
        }
        if (f10 <= 0.0f) {
            o5 = 0.0f;
        } else if (this.f24137l) {
            o5 = n.o(0.22f, 0.88f, f10);
        } else {
            o5 = n.o(0.08f, 0.92f, f10);
        }
        if (o5 > 0.002f) {
            z8 = true;
        } else {
            z8 = false;
        }
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24173n1 = z8;
        if (z8 != this.f24140o) {
            j(z8);
        }
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24173n1) {
            int childCount = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildCount();
            if (this.f24138m) {
                f13 = -1.0f;
            } else {
                f13 = 1.0f;
            }
            while (i6 < childCount) {
                View childAt = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildAt(i6);
                if (childAt != null && childAt.getVisibility() != 8) {
                    boolean z12 = this.f24138m;
                    if (childCount <= 1) {
                        o6 = n.b(o5);
                        f14 = 1.0f;
                    } else {
                        if (!z12) {
                            i7 = (childCount - 1) - i6;
                        } else {
                            i7 = i6;
                        }
                        float f21 = (i7 / (childCount - 1)) * 0.26f;
                        f14 = 1.0f;
                        o6 = n.o(f21, Math.min(1.0f, 0.74f + f21), o5);
                    }
                    if (childAt.getAlpha() != o6) {
                        childAt.setAlpha(o6);
                    }
                    childAt.setTranslationY((f14 - o6) * this.f24132f * f13);
                }
                i6++;
            }
        }
    }

    public final void d() {
        g();
        c(0.0f);
        if (!this.f24135j) {
            this.f24135j = true;
            RunnableC2132b runnableC2132b = new RunnableC2132b(0, this);
            this.f24134i = runnableC2132b;
            this.f24127F.postOnAnimation(runnableC2132b);
            return;
        }
        k(0.0f, 1.0f, 368L, this.f24128a);
    }

    public final void e() {
        h();
        f();
        j(false);
        i();
        j(false);
        this.f24141p = 0.0f;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24173n1 = true;
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleX(1.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleY(1.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setTranslationX(0.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setTranslationY(0.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setAlpha(1.0f);
        int childCount = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildAt(i6);
            if (childAt != null) {
                childAt.setAlpha(1.0f);
                childAt.setTranslationY(0.0f);
            }
        }
        this.f24137l = false;
        this.f24136k = false;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f24136k = true;
            this.g.cancel();
        }
        this.g = null;
    }

    public final void g() {
        int i6;
        int i7;
        DragLayer dragLayer;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getWidth() > 0) {
            i6 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getWidth();
        } else {
            i6 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24160X0;
        }
        float f6 = 1.0f;
        this.f24142q = Math.max(1.0f, i6);
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getHeight() > 0) {
            i7 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getHeight();
        } else if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getLayoutParams() != null && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getLayoutParams().height > 0) {
            i7 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getLayoutParams().height;
        } else {
            i7 = 1;
        }
        this.f24143r = Math.max(1.0f, i7);
        this.f24144s = n.b(sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getPivotX() / this.f24142q);
        if (this.f24138m) {
            f6 = 0.0f;
        }
        this.f24145t = f6;
        if (this.f24139n) {
            return;
        }
        this.f24139n = true;
        float f7 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24161Y0;
        if (f7 <= 0.0f) {
            f7 = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getCornerRadius();
        }
        this.f24146u = f7;
        this.f24147v = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getRefractionHeightFraction();
        this.f24148w = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getRefractionAmountFraction();
        this.f24149x = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getStrokeWidthPx();
        this.f24150y = -1.0f;
        this.f24151z = -1.0f;
        this.f24122A = -1.0f;
        this.f24123B = -1.0f;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.B()) {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setMotionLodEnabled(true);
            Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
            if (launcher != null) {
                dragLayer = launcher.getDragLayer();
            } else {
                dragLayer = null;
            }
            if (dragLayer != null && dragLayer.isBackdropTarget(sharedPreferencesOnSharedPreferenceChangeListenerC2135e)) {
                dragLayer.setFolderBackdropFrozen(true);
            }
        }
        this.f24125D = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getOutlineProvider();
        this.f24124C = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getClipToOutline();
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setOutlineProvider(this.f24126E);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setClipToOutline(true);
    }

    public final void h() {
        g gVar = this.f24133h;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        if (gVar != null) {
            ViewTreeObserver viewTreeObserver = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f24133h);
            }
            this.f24133h = null;
        }
        RunnableC2132b runnableC2132b = this.f24134i;
        if (runnableC2132b != null) {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.removeCallbacks(runnableC2132b);
            this.f24134i = null;
        }
    }

    public final void i() {
        DragLayer dragLayer;
        j(false);
        if (!this.f24139n) {
            return;
        }
        this.f24139n = false;
        this.f24150y = -1.0f;
        this.f24151z = -1.0f;
        this.f24122A = -1.0f;
        this.f24123B = -1.0f;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleX(1.0f);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setScaleY(1.0f);
        ViewOutlineProvider viewOutlineProvider = this.f24125D;
        if (viewOutlineProvider == null) {
            viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
        }
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setOutlineProvider(viewOutlineProvider);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setClipToOutline(this.f24124C);
        sharedPreferencesOnSharedPreferenceChangeListenerC2135e.invalidateOutline();
        Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null && dragLayer.isBackdropTarget(sharedPreferencesOnSharedPreferenceChangeListenerC2135e)) {
            dragLayer.setFolderBackdropFrozen(false);
        }
        if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.B()) {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.setMotionLodEnabled(false);
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.T(this.f24146u, this.f24147v, this.f24148w, this.f24149x);
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.G();
        } else {
            GradientDrawable gradientDrawable = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24176q1;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(this.f24146u);
                sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24176q1.setBounds(0, 0, sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getWidth(), sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getHeight());
            }
        }
        this.f24125D = null;
    }

    public final void j(boolean z5) {
        int i6;
        if (z5 != this.f24140o || !z5) {
            this.f24140o = z5;
            if (z5) {
                i6 = 2;
            } else {
                i6 = 0;
            }
            SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = this.f24127F;
            int childCount = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.getChildAt(i7);
                if (childAt != null && (!z5 || childAt.getVisibility() != 8)) {
                    childAt.setLayerType(i6, null);
                }
            }
        }
    }

    public final void k(float f6, float f7, long j6, PathInterpolator pathInterpolator) {
        f();
        this.f24136k = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = ofFloat;
        ofFloat.setDuration(j6);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new C1639q(this, f6, f7 - f6, 2));
        ofFloat.addListener(new l(16, this));
        ofFloat.start();
    }
}
