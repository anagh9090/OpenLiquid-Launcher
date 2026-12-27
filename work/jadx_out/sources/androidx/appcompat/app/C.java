package androidx.appcompat.app;

import O.G;
import O.I;
import O.S;
import O.X;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import f.AbstractC1735a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.C1853i;
import m.InterfaceC1908d;
import m.N0;
import m.Y;

/* loaded from: classes.dex */
public final class C extends android.support.v4.media.session.i implements InterfaceC1908d {

    /* renamed from: G, reason: collision with root package name */
    public static final AccelerateInterpolator f4846G = new AccelerateInterpolator();

    /* renamed from: H, reason: collision with root package name */
    public static final DecelerateInterpolator f4847H = new DecelerateInterpolator();

    /* renamed from: A, reason: collision with root package name */
    public k.j f4848A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4849B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4850C;

    /* renamed from: D, reason: collision with root package name */
    public final A f4851D;

    /* renamed from: E, reason: collision with root package name */
    public final A f4852E;

    /* renamed from: F, reason: collision with root package name */
    public final I0.j f4853F;

    /* renamed from: i, reason: collision with root package name */
    public Context f4854i;

    /* renamed from: j, reason: collision with root package name */
    public Context f4855j;

    /* renamed from: k, reason: collision with root package name */
    public ActionBarOverlayLayout f4856k;

    /* renamed from: l, reason: collision with root package name */
    public ActionBarContainer f4857l;

    /* renamed from: m, reason: collision with root package name */
    public Y f4858m;

    /* renamed from: n, reason: collision with root package name */
    public ActionBarContextView f4859n;

    /* renamed from: o, reason: collision with root package name */
    public final View f4860o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4861p;

    /* renamed from: q, reason: collision with root package name */
    public B f4862q;

    /* renamed from: r, reason: collision with root package name */
    public B f4863r;

    /* renamed from: s, reason: collision with root package name */
    public g2.g f4864s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4865t;

    /* renamed from: u, reason: collision with root package name */
    public final ArrayList f4866u;

    /* renamed from: v, reason: collision with root package name */
    public int f4867v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4868w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f4869x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f4870y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f4871z;

    public C(Activity activity, boolean z5) {
        new ArrayList();
        this.f4866u = new ArrayList();
        this.f4867v = 0;
        this.f4868w = true;
        this.f4871z = true;
        this.f4851D = new A(this, 0);
        this.f4852E = new A(this, 1);
        this.f4853F = new I0.j(20, this);
        View decorView = activity.getWindow().getDecorView();
        r0(decorView);
        if (z5) {
            return;
        }
        this.f4860o = decorView.findViewById(R.id.content);
    }

    public final void p0(boolean z5) {
        X i6;
        X x2;
        long j6;
        if (z5) {
            if (!this.f4870y) {
                this.f4870y = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4856k;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                u0(false);
            }
        } else if (this.f4870y) {
            this.f4870y = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4856k;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            u0(false);
        }
        ActionBarContainer actionBarContainer = this.f4857l;
        WeakHashMap weakHashMap = S.f2213a;
        if (actionBarContainer.isLaidOut()) {
            if (z5) {
                N0 n02 = (N0) this.f4858m;
                i6 = S.a(n02.f22416a);
                i6.a(0.0f);
                i6.c(100L);
                i6.d(new C1853i(n02, 4));
                x2 = this.f4859n.i(0, 200L);
            } else {
                N0 n03 = (N0) this.f4858m;
                X a6 = S.a(n03.f22416a);
                a6.a(1.0f);
                a6.c(200L);
                a6.d(new C1853i(n03, 0));
                i6 = this.f4859n.i(8, 100L);
                x2 = a6;
            }
            k.j jVar = new k.j();
            ArrayList arrayList = jVar.f21950a;
            arrayList.add(i6);
            View view = (View) i6.f2227a.get();
            if (view != null) {
                j6 = view.animate().getDuration();
            } else {
                j6 = 0;
            }
            View view2 = (View) x2.f2227a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j6);
            }
            arrayList.add(x2);
            jVar.b();
            return;
        }
        if (z5) {
            ((N0) this.f4858m).f22416a.setVisibility(4);
            this.f4859n.setVisibility(0);
        } else {
            ((N0) this.f4858m).f22416a.setVisibility(0);
            this.f4859n.setVisibility(8);
        }
    }

    public final Context q0() {
        if (this.f4855j == null) {
            TypedValue typedValue = new TypedValue();
            this.f4854i.getTheme().resolveAttribute(com.google.android.renderscript.R.attr.actionBarWidgetTheme, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                this.f4855j = new ContextThemeWrapper(this.f4854i, i6);
            } else {
                this.f4855j = this.f4854i;
            }
        }
        return this.f4855j;
    }

    public final void r0(View view) {
        String str;
        Y wrapper;
        boolean z5;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.google.android.renderscript.R.id.decor_content_parent);
        this.f4856k = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.google.android.renderscript.R.id.action_bar);
        if (findViewById instanceof Y) {
            wrapper = (Y) findViewById;
        } else if (findViewById instanceof Toolbar) {
            wrapper = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.f4858m = wrapper;
        this.f4859n = (ActionBarContextView) view.findViewById(com.google.android.renderscript.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.google.android.renderscript.R.id.action_bar_container);
        this.f4857l = actionBarContainer;
        Y y5 = this.f4858m;
        if (y5 != null && this.f4859n != null && actionBarContainer != null) {
            Context context = ((N0) y5).f22416a.getContext();
            this.f4854i = context;
            if ((((N0) this.f4858m).f22417b & 4) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                this.f4861p = true;
            }
            int i6 = context.getApplicationInfo().targetSdkVersion;
            this.f4858m.getClass();
            t0(context.getResources().getBoolean(com.google.android.renderscript.R.bool.abc_action_bar_embed_tabs));
            TypedArray obtainStyledAttributes = this.f4854i.obtainStyledAttributes(null, AbstractC1735a.f21328a, com.google.android.renderscript.R.attr.actionBarStyle, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f4856k;
                if (actionBarOverlayLayout2.f5094r) {
                    this.f4850C = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.f4857l;
                WeakHashMap weakHashMap = S.f2213a;
                I.l(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(C.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void s0(boolean z5) {
        int i6;
        if (!this.f4861p) {
            if (z5) {
                i6 = 4;
            } else {
                i6 = 0;
            }
            N0 n02 = (N0) this.f4858m;
            int i7 = n02.f22417b;
            this.f4861p = true;
            n02.a((i6 & 4) | (i7 & (-5)));
        }
    }

    public final void t0(boolean z5) {
        if (!z5) {
            ((N0) this.f4858m).getClass();
            this.f4857l.setTabContainer(null);
        } else {
            this.f4857l.setTabContainer(null);
            ((N0) this.f4858m).getClass();
        }
        this.f4858m.getClass();
        ((N0) this.f4858m).f22416a.setCollapsible(false);
        this.f4856k.setHasNonEmbeddedTabs(false);
    }

    public final void u0(boolean z5) {
        boolean z6;
        int i6 = 2;
        boolean z7 = this.f4869x;
        if (!this.f4870y && z7) {
            z6 = false;
        } else {
            z6 = true;
        }
        View view = this.f4860o;
        w3.S s4 = null;
        I0.j jVar = this.f4853F;
        if (z6) {
            if (!this.f4871z) {
                this.f4871z = true;
                k.j jVar2 = this.f4848A;
                if (jVar2 != null) {
                    jVar2.a();
                }
                this.f4857l.setVisibility(0);
                int i7 = this.f4867v;
                A a6 = this.f4852E;
                if (i7 == 0 && (this.f4849B || z5)) {
                    this.f4857l.setTranslationY(0.0f);
                    float f6 = -this.f4857l.getHeight();
                    if (z5) {
                        this.f4857l.getLocationInWindow(new int[]{0, 0});
                        f6 -= r13[1];
                    }
                    this.f4857l.setTranslationY(f6);
                    k.j jVar3 = new k.j();
                    X a7 = S.a(this.f4857l);
                    a7.e(0.0f);
                    View view2 = (View) a7.f2227a.get();
                    if (view2 != null) {
                        if (jVar != null) {
                            s4 = new w3.S(jVar, view2, i6);
                        }
                        view2.animate().setUpdateListener(s4);
                    }
                    boolean z8 = jVar3.e;
                    ArrayList arrayList = jVar3.f21950a;
                    if (!z8) {
                        arrayList.add(a7);
                    }
                    if (this.f4868w && view != null) {
                        view.setTranslationY(f6);
                        X a8 = S.a(view);
                        a8.e(0.0f);
                        if (!jVar3.e) {
                            arrayList.add(a8);
                        }
                    }
                    DecelerateInterpolator decelerateInterpolator = f4847H;
                    boolean z9 = jVar3.e;
                    if (!z9) {
                        jVar3.f21952c = decelerateInterpolator;
                    }
                    if (!z9) {
                        jVar3.f21951b = 250L;
                    }
                    if (!z9) {
                        jVar3.f21953d = a6;
                    }
                    this.f4848A = jVar3;
                    jVar3.b();
                } else {
                    this.f4857l.setAlpha(1.0f);
                    this.f4857l.setTranslationY(0.0f);
                    if (this.f4868w && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    a6.a();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.f4856k;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = S.f2213a;
                    G.c(actionBarOverlayLayout);
                    return;
                }
                return;
            }
            return;
        }
        if (this.f4871z) {
            this.f4871z = false;
            k.j jVar4 = this.f4848A;
            if (jVar4 != null) {
                jVar4.a();
            }
            int i8 = this.f4867v;
            A a9 = this.f4851D;
            if (i8 == 0 && (this.f4849B || z5)) {
                this.f4857l.setAlpha(1.0f);
                this.f4857l.setTransitioning(true);
                k.j jVar5 = new k.j();
                float f7 = -this.f4857l.getHeight();
                if (z5) {
                    this.f4857l.getLocationInWindow(new int[]{0, 0});
                    f7 -= r13[1];
                }
                X a10 = S.a(this.f4857l);
                a10.e(f7);
                View view3 = (View) a10.f2227a.get();
                if (view3 != null) {
                    if (jVar != null) {
                        s4 = new w3.S(jVar, view3, i6);
                    }
                    view3.animate().setUpdateListener(s4);
                }
                boolean z10 = jVar5.e;
                ArrayList arrayList2 = jVar5.f21950a;
                if (!z10) {
                    arrayList2.add(a10);
                }
                if (this.f4868w && view != null) {
                    X a11 = S.a(view);
                    a11.e(f7);
                    if (!jVar5.e) {
                        arrayList2.add(a11);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f4846G;
                boolean z11 = jVar5.e;
                if (!z11) {
                    jVar5.f21952c = accelerateInterpolator;
                }
                if (!z11) {
                    jVar5.f21951b = 250L;
                }
                if (!z11) {
                    jVar5.f21953d = a9;
                }
                this.f4848A = jVar5;
                jVar5.b();
                return;
            }
            a9.a();
        }
    }

    public C(Dialog dialog) {
        new ArrayList();
        this.f4866u = new ArrayList();
        this.f4867v = 0;
        this.f4868w = true;
        this.f4871z = true;
        this.f4851D = new A(this, 0);
        this.f4852E = new A(this, 1);
        this.f4853F = new I0.j(20, this);
        r0(dialog.getWindow().getDecorView());
    }
}
