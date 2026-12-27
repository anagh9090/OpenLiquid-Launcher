package androidx.appcompat.app;

import O.D;
import O.I;
import O.InterfaceC0079l;
import O.S;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.EnumC0210m;
import f.AbstractC1735a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import k.AbstractC1845a;
import k.C1847c;
import k.C1852h;
import l.C1879f;
import l.C1880g;
import l.InterfaceC1882i;
import l.MenuC1884k;
import m.C1898D;
import m.C1912f;
import m.C1922k;
import m.C1943w;
import m.C1944x;
import m.C1946z;
import m.I0;
import m.M;
import m.N0;
import m.R0;
import m.T0;
import m.V;
import m.X;
import m.Y;
import r.C2044j;

/* loaded from: classes.dex */
public final class u extends l implements InterfaceC1882i, LayoutInflater.Factory2 {

    /* renamed from: i0, reason: collision with root package name */
    public static final C2044j f4948i0 = new C2044j(0);

    /* renamed from: j0, reason: collision with root package name */
    public static final int[] f4949j0 = {R.attr.windowBackground};

    /* renamed from: k0, reason: collision with root package name */
    public static final boolean f4950k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: l0, reason: collision with root package name */
    public static final boolean f4951l0 = true;

    /* renamed from: A, reason: collision with root package name */
    public m f4952A;

    /* renamed from: C, reason: collision with root package name */
    public boolean f4954C;

    /* renamed from: D, reason: collision with root package name */
    public ViewGroup f4955D;

    /* renamed from: E, reason: collision with root package name */
    public TextView f4956E;

    /* renamed from: F, reason: collision with root package name */
    public View f4957F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f4958G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f4959H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f4960I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4961J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f4962K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4963L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f4964M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f4965N;

    /* renamed from: O, reason: collision with root package name */
    public t[] f4966O;

    /* renamed from: P, reason: collision with root package name */
    public t f4967P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f4968Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f4969R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f4970S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f4971T;

    /* renamed from: U, reason: collision with root package name */
    public Configuration f4972U;

    /* renamed from: V, reason: collision with root package name */
    public final int f4973V;

    /* renamed from: W, reason: collision with root package name */
    public int f4974W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4975X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4976Y;

    /* renamed from: Z, reason: collision with root package name */
    public r f4977Z;

    /* renamed from: a0, reason: collision with root package name */
    public r f4978a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4979b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f4980c0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f4982e0;
    public Rect f0;

    /* renamed from: g0, reason: collision with root package name */
    public Rect f4983g0;

    /* renamed from: h0, reason: collision with root package name */
    public x f4984h0;

    /* renamed from: m, reason: collision with root package name */
    public final Object f4985m;

    /* renamed from: n, reason: collision with root package name */
    public final Context f4986n;

    /* renamed from: o, reason: collision with root package name */
    public Window f4987o;

    /* renamed from: p, reason: collision with root package name */
    public q f4988p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f4989q;

    /* renamed from: r, reason: collision with root package name */
    public C f4990r;

    /* renamed from: s, reason: collision with root package name */
    public C1852h f4991s;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f4992t;

    /* renamed from: u, reason: collision with root package name */
    public X f4993u;

    /* renamed from: v, reason: collision with root package name */
    public R0.f f4994v;

    /* renamed from: w, reason: collision with root package name */
    public n f4995w;

    /* renamed from: x, reason: collision with root package name */
    public AbstractC1845a f4996x;

    /* renamed from: y, reason: collision with root package name */
    public ActionBarContextView f4997y;

    /* renamed from: z, reason: collision with root package name */
    public PopupWindow f4998z;

    /* renamed from: B, reason: collision with root package name */
    public O.X f4953B = null;

    /* renamed from: d0, reason: collision with root package name */
    public final m f4981d0 = new m(this, 0);

    public u(Context context, Window window, k kVar, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.f4973V = -100;
        this.f4986n = context;
        this.f4989q = kVar;
        this.f4985m = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    } else if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.f4973V = ((u) appCompatActivity.D()).f4973V;
            }
        }
        if (this.f4973V == -100) {
            C2044j c2044j = f4948i0;
            Integer num = (Integer) c2044j.get(this.f4985m.getClass().getName());
            if (num != null) {
                this.f4973V = num.intValue();
                c2044j.remove(this.f4985m.getClass().getName());
            }
        }
        if (window != null) {
            j(window);
        }
        C1944x.d();
    }

    public static Configuration n(Context context, int i6, Configuration configuration) {
        int i7;
        if (i6 != 1) {
            if (i6 != 2) {
                i7 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
            } else {
                i7 = 32;
            }
        } else {
            i7 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cd, code lost:
    
        if (r13.f4939h == null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(t tVar, KeyEvent keyEvent) {
        boolean z5;
        X x2;
        X x5;
        Resources.Theme theme;
        int i6;
        boolean z6;
        X x6;
        X x7;
        if (!this.f4971T) {
            if (tVar.f4942k) {
                return true;
            }
            t tVar2 = this.f4967P;
            if (tVar2 != null && tVar2 != tVar) {
                m(tVar2, false);
            }
            Window.Callback callback = this.f4987o.getCallback();
            int i7 = tVar.f4934a;
            if (callback != null) {
                tVar.g = callback.onCreatePanelView(i7);
            }
            if (i7 != 0 && i7 != 108) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5 && (x7 = this.f4993u) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) x7;
                actionBarOverlayLayout.e();
                ((N0) actionBarOverlayLayout.f5091o).f22425l = true;
            }
            if (tVar.g == null) {
                MenuC1884k menuC1884k = tVar.f4939h;
                if (menuC1884k == null || tVar.f4946o) {
                    if (menuC1884k == null) {
                        Context context = this.f4986n;
                        if ((i7 == 0 || i7 == 108) && this.f4993u != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme2 = context.getTheme();
                            theme2.resolveAttribute(com.google.android.renderscript.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                                theme.applyStyle(typedValue.resourceId, true);
                                theme.resolveAttribute(com.google.android.renderscript.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme2.resolveAttribute(com.google.android.renderscript.R.attr.actionBarWidgetTheme, typedValue, true);
                                theme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (theme == null) {
                                    theme = context.getResources().newTheme();
                                    theme.setTo(theme2);
                                }
                                theme.applyStyle(typedValue.resourceId, true);
                            }
                            if (theme != null) {
                                C1847c c1847c = new C1847c(context, 0);
                                c1847c.getTheme().setTo(theme);
                                context = c1847c;
                            }
                        }
                        MenuC1884k menuC1884k2 = new MenuC1884k(context);
                        menuC1884k2.f22193o = this;
                        MenuC1884k menuC1884k3 = tVar.f4939h;
                        if (menuC1884k2 != menuC1884k3) {
                            if (menuC1884k3 != null) {
                                menuC1884k3.r(tVar.f4940i);
                            }
                            tVar.f4939h = menuC1884k2;
                            C1880g c1880g = tVar.f4940i;
                            if (c1880g != null) {
                                menuC1884k2.b(c1880g, menuC1884k2.f22189k);
                            }
                        }
                    }
                    if (z5 && (x5 = this.f4993u) != null) {
                        if (this.f4994v == null) {
                            this.f4994v = new R0.f(25, this);
                        }
                        ((ActionBarOverlayLayout) x5).f(tVar.f4939h, this.f4994v);
                    }
                    tVar.f4939h.w();
                    if (!callback.onCreatePanelMenu(i7, tVar.f4939h)) {
                        MenuC1884k menuC1884k4 = tVar.f4939h;
                        if (menuC1884k4 != null) {
                            if (menuC1884k4 != null) {
                                menuC1884k4.r(tVar.f4940i);
                            }
                            tVar.f4939h = null;
                        }
                        if (z5 && (x2 = this.f4993u) != null) {
                            ((ActionBarOverlayLayout) x2).f(null, this.f4994v);
                        }
                    } else {
                        tVar.f4946o = false;
                    }
                }
                tVar.f4939h.w();
                Bundle bundle = tVar.f4947p;
                if (bundle != null) {
                    tVar.f4939h.s(bundle);
                    tVar.f4947p = null;
                }
                if (!callback.onPreparePanel(0, tVar.g, tVar.f4939h)) {
                    if (z5 && (x6 = this.f4993u) != null) {
                        ((ActionBarOverlayLayout) x6).f(null, this.f4994v);
                    }
                    tVar.f4939h.v();
                    return false;
                }
                if (keyEvent != null) {
                    i6 = keyEvent.getDeviceId();
                } else {
                    i6 = -1;
                }
                if (KeyCharacterMap.load(i6).getKeyboardType() != 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                tVar.f4939h.setQwertyMode(z6);
                tVar.f4939h.v();
            }
            tVar.f4942k = true;
            tVar.f4943l = false;
            this.f4967P = tVar;
            return true;
        }
        return false;
    }

    public final void B() {
        if (!this.f4954C) {
        } else {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // androidx.appcompat.app.l
    public final void a() {
        if (this.f4990r != null) {
            v();
            this.f4990r.getClass();
            w(0);
        }
    }

    @Override // l.InterfaceC1882i
    public final boolean b(MenuC1884k menuC1884k, MenuItem menuItem) {
        int i6;
        t tVar;
        Window.Callback callback = this.f4987o.getCallback();
        if (callback != null && !this.f4971T) {
            MenuC1884k k5 = menuC1884k.k();
            t[] tVarArr = this.f4966O;
            if (tVarArr != null) {
                i6 = tVarArr.length;
            } else {
                i6 = 0;
            }
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    tVar = tVarArr[i7];
                    if (tVar != null && tVar.f4939h == k5) {
                        break;
                    }
                    i7++;
                } else {
                    tVar = null;
                    break;
                }
            }
            if (tVar != null) {
                return callback.onMenuItemSelected(tVar.f4934a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.l
    public final void c() {
        String str;
        this.f4969R = true;
        i(false);
        r();
        Object obj = this.f4985m;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = c2.a.v(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                C c6 = this.f4990r;
                if (c6 == null) {
                    this.f4982e0 = true;
                } else {
                    c6.s0(true);
                }
            }
            synchronized (l.f4921l) {
                l.e(this);
                l.f4920k.add(new WeakReference(this));
            }
        }
        this.f4972U = new Configuration(this.f4986n.getResources().getConfiguration());
        this.f4970S = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.app.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        r rVar;
        r rVar2;
        if (this.f4985m instanceof Activity) {
            synchronized (l.f4921l) {
                l.e(this);
            }
        }
        if (this.f4979b0) {
            this.f4987o.getDecorView().removeCallbacks(this.f4981d0);
        }
        this.f4971T = true;
        if (this.f4973V != -100) {
            Object obj = this.f4985m;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f4948i0.put(this.f4985m.getClass().getName(), Integer.valueOf(this.f4973V));
                rVar = this.f4977Z;
                if (rVar != null) {
                    rVar.a();
                }
                rVar2 = this.f4978a0;
                if (rVar2 == null) {
                    rVar2.a();
                    return;
                }
                return;
            }
        }
        f4948i0.remove(this.f4985m.getClass().getName());
        rVar = this.f4977Z;
        if (rVar != null) {
        }
        rVar2 = this.f4978a0;
        if (rVar2 == null) {
        }
    }

    @Override // androidx.appcompat.app.l
    public final boolean f(int i6) {
        if (i6 == 8) {
            i6 = 108;
        } else if (i6 == 9) {
            i6 = 109;
        }
        if (this.f4964M && i6 == 108) {
            return false;
        }
        if (this.f4960I && i6 == 1) {
            this.f4960I = false;
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 5) {
                    if (i6 != 10) {
                        if (i6 != 108) {
                            if (i6 != 109) {
                                return this.f4987o.requestFeature(i6);
                            }
                            B();
                            this.f4961J = true;
                            return true;
                        }
                        B();
                        this.f4960I = true;
                        return true;
                    }
                    B();
                    this.f4962K = true;
                    return true;
                }
                B();
                this.f4959H = true;
                return true;
            }
            B();
            this.f4958G = true;
            return true;
        }
        B();
        this.f4964M = true;
        return true;
    }

    @Override // androidx.appcompat.app.l
    public final void g(int i6) {
        q();
        ViewGroup viewGroup = (ViewGroup) this.f4955D.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f4986n).inflate(i6, viewGroup);
        this.f4988p.f4927k.onContentChanged();
    }

    @Override // androidx.appcompat.app.l
    public final void h(CharSequence charSequence) {
        this.f4992t = charSequence;
        X x2 = this.f4993u;
        if (x2 != null) {
            x2.setWindowTitle(charSequence);
            return;
        }
        C c6 = this.f4990r;
        if (c6 != null) {
            N0 n02 = (N0) c6.f4858m;
            if (!n02.g) {
                n02.f22421h = charSequence;
                if ((n02.f22417b & 8) != 0) {
                    Toolbar toolbar = n02.f22416a;
                    toolbar.setTitle(charSequence);
                    if (n02.g) {
                        S.q(toolbar.getRootView(), charSequence);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = this.f4956E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(boolean z5) {
        boolean z6;
        Configuration configuration;
        int i6;
        int i7;
        Object obj;
        Activity activity;
        int i8;
        boolean z7;
        boolean z8 = false;
        if (this.f4971T) {
            return false;
        }
        int i9 = this.f4973V;
        if (i9 == -100) {
            i9 = -100;
        }
        Context context = this.f4986n;
        Map map = null;
        r4 = null;
        r4 = null;
        Object obj2 = null;
        Object obj3 = null;
        Configuration n2 = n(context, x(context, i9), null);
        boolean z9 = this.f4976Y;
        Object obj4 = this.f4985m;
        boolean z10 = true;
        if (!z9 && (obj4 instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z6 = false;
                configuration = this.f4972U;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                i6 = configuration.uiMode & 48;
                i7 = n2.uiMode & 48;
                if (i6 != i7 && z5 && !z6 && this.f4969R && ((f4950k0 || this.f4970S) && (obj4 instanceof Activity))) {
                    activity = (Activity) obj4;
                    if (!activity.isChild()) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            activity.recreate();
                        } else {
                            new Handler(activity.getMainLooper()).post(new D.a(activity, 0));
                        }
                        z8 = true;
                    }
                }
                if (z8 && i6 != i7) {
                    Resources resources = context.getResources();
                    Configuration configuration2 = new Configuration(resources.getConfiguration());
                    configuration2.uiMode = i7 | (resources.getConfiguration().uiMode & (-49));
                    resources.updateConfiguration(configuration2, null);
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 < 26 && i10 < 28) {
                        if (i10 >= 24) {
                            if (!c2.a.f6728n) {
                                try {
                                    Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                                    c2.a.f6727m = declaredField;
                                    declaredField.setAccessible(true);
                                } catch (NoSuchFieldException unused) {
                                }
                                c2.a.f6728n = true;
                            }
                            Field field = c2.a.f6727m;
                            if (field != null) {
                                try {
                                    obj = field.get(resources);
                                } catch (IllegalAccessException unused2) {
                                    obj = null;
                                }
                                if (obj != null) {
                                    if (!c2.a.f6722h) {
                                        try {
                                            Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                            c2.a.g = declaredField2;
                                            declaredField2.setAccessible(true);
                                        } catch (NoSuchFieldException unused3) {
                                        }
                                        c2.a.f6722h = true;
                                    }
                                    Field field2 = c2.a.g;
                                    if (field2 != null) {
                                        try {
                                            obj2 = field2.get(obj);
                                        } catch (IllegalAccessException unused4) {
                                        }
                                    }
                                    if (obj2 != null) {
                                        c2.a.n(obj2);
                                    }
                                }
                            }
                        } else if (i10 >= 23) {
                            if (!c2.a.f6722h) {
                                try {
                                    Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                                    c2.a.g = declaredField3;
                                    declaredField3.setAccessible(true);
                                } catch (NoSuchFieldException unused5) {
                                }
                                c2.a.f6722h = true;
                            }
                            Field field3 = c2.a.g;
                            if (field3 != null) {
                                try {
                                    obj3 = field3.get(resources);
                                } catch (IllegalAccessException unused6) {
                                }
                            }
                            if (obj3 != null) {
                                c2.a.n(obj3);
                            }
                        } else {
                            if (!c2.a.f6722h) {
                                try {
                                    Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                                    c2.a.g = declaredField4;
                                    declaredField4.setAccessible(true);
                                } catch (NoSuchFieldException unused7) {
                                }
                                c2.a.f6722h = true;
                            }
                            Field field4 = c2.a.g;
                            if (field4 != null) {
                                try {
                                    map = (Map) field4.get(resources);
                                } catch (IllegalAccessException unused8) {
                                }
                                if (map != null) {
                                    map.clear();
                                }
                            }
                        }
                    }
                    int i11 = this.f4974W;
                    if (i11 != 0) {
                        context.setTheme(i11);
                        if (Build.VERSION.SDK_INT >= 23) {
                            context.getTheme().applyStyle(this.f4974W, true);
                        }
                    }
                    if (z6 && (obj4 instanceof Activity)) {
                        Activity activity2 = (Activity) obj4;
                        if (activity2 instanceof androidx.lifecycle.r) {
                            if (((androidx.lifecycle.r) activity2).u().f6293c.compareTo(EnumC0210m.f6284m) >= 0) {
                                activity2.onConfigurationChanged(configuration2);
                            }
                        } else if (this.f4970S && !this.f4971T) {
                            activity2.onConfigurationChanged(configuration2);
                        }
                    }
                } else {
                    z10 = z8;
                }
                if (z10 && (obj4 instanceof AppCompatActivity)) {
                }
                if (i9 != 0) {
                    s(context).c();
                } else {
                    r rVar = this.f4977Z;
                    if (rVar != null) {
                        rVar.a();
                    }
                }
                if (i9 != 3) {
                    if (this.f4978a0 == null) {
                        this.f4978a0 = new r(this, context);
                    }
                    this.f4978a0.c();
                } else {
                    r rVar2 = this.f4978a0;
                    if (rVar2 != null) {
                        rVar2.a();
                    }
                }
                return z10;
            }
            try {
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 29) {
                    i8 = 269221888;
                } else if (i12 >= 24) {
                    i8 = 786432;
                } else {
                    i8 = 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i8);
                if (activityInfo != null && (activityInfo.configChanges & 512) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f4975X = z7;
            } catch (PackageManager.NameNotFoundException unused9) {
                this.f4975X = false;
            }
        }
        this.f4976Y = true;
        z6 = this.f4975X;
        configuration = this.f4972U;
        if (configuration == null) {
        }
        i6 = configuration.uiMode & 48;
        i7 = n2.uiMode & 48;
        if (i6 != i7) {
            activity = (Activity) obj4;
            if (!activity.isChild()) {
            }
        }
        if (z8) {
        }
        z10 = z8;
        if (z10) {
        }
        if (i9 != 0) {
        }
        if (i9 != 3) {
        }
        return z10;
    }

    public final void j(Window window) {
        if (this.f4987o == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof q)) {
                q qVar = new q(this, callback);
                this.f4988p = qVar;
                window.setCallback(qVar);
                g2.e C2 = g2.e.C(this.f4986n, null, f4949j0);
                Drawable u4 = C2.u(0);
                if (u4 != null) {
                    window.setBackgroundDrawable(u4);
                }
                C2.G();
                this.f4987o = window;
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void k(int i6, t tVar, MenuC1884k menuC1884k) {
        if (menuC1884k == null) {
            if (tVar == null && i6 >= 0) {
                t[] tVarArr = this.f4966O;
                if (i6 < tVarArr.length) {
                    tVar = tVarArr[i6];
                }
            }
            if (tVar != null) {
                menuC1884k = tVar.f4939h;
            }
        }
        if ((tVar == null || tVar.f4944m) && !this.f4971T) {
            this.f4988p.f4927k.onPanelClosed(i6, menuC1884k);
        }
    }

    public final void l(MenuC1884k menuC1884k) {
        C1922k c1922k;
        if (this.f4965N) {
            return;
        }
        this.f4965N = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f4993u;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((N0) actionBarOverlayLayout.f5091o).f22416a.f5272k;
        if (actionMenuView != null && (c1922k = actionMenuView.f5106D) != null) {
            c1922k.c();
            C1912f c1912f = c1922k.f22532E;
            if (c1912f != null && c1912f.b()) {
                c1912f.f22254i.dismiss();
            }
        }
        Window.Callback callback = this.f4987o.getCallback();
        if (callback != null && !this.f4971T) {
            callback.onPanelClosed(108, menuC1884k);
        }
        this.f4965N = false;
    }

    public final void m(t tVar, boolean z5) {
        s sVar;
        X x2;
        C1922k c1922k;
        if (z5 && tVar.f4934a == 0 && (x2 = this.f4993u) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) x2;
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((N0) actionBarOverlayLayout.f5091o).f22416a.f5272k;
            if (actionMenuView != null && (c1922k = actionMenuView.f5106D) != null && c1922k.f()) {
                l(tVar.f4939h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f4986n.getSystemService("window");
        if (windowManager != null && tVar.f4944m && (sVar = tVar.e) != null) {
            windowManager.removeView(sVar);
            if (z5) {
                k(tVar.f4934a, tVar, null);
            }
        }
        tVar.f4942k = false;
        tVar.f4943l = false;
        tVar.f4944m = false;
        tVar.f4938f = null;
        tVar.f4945n = true;
        if (this.f4967P == tVar) {
            this.f4967P = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
    
        if (r7.c() != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f3, code lost:
    
        if (r7.n() != false) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(KeyEvent keyEvent) {
        View decorView;
        boolean z5;
        Y y5;
        I0 i02;
        l.m mVar;
        boolean z6;
        boolean z7;
        AudioManager audioManager;
        ActionMenuView actionMenuView;
        C1922k c1922k;
        Object obj = this.f4985m;
        boolean z8 = true;
        if (((!(obj instanceof InterfaceC0079l) && !(obj instanceof h)) || (decorView = this.f4987o.getDecorView()) == null || !e2.e.m(decorView, keyEvent)) && (keyEvent.getKeyCode() != 82 || !this.f4988p.f4927k.dispatchKeyEvent(keyEvent))) {
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            t t5 = t(0);
                            if (!t5.f4944m) {
                                A(t5, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if ((keyEvent.getFlags() & 128) == 0) {
                    z8 = false;
                }
                this.f4968Q = z8;
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f4996x == null) {
                        t t6 = t(0);
                        X x2 = this.f4993u;
                        Context context = this.f4986n;
                        if (x2 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) x2;
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((N0) actionBarOverlayLayout.f5091o).f22416a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f5272k) != null && actionMenuView.f5105C && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f4993u;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((N0) actionBarOverlayLayout2.f5091o).f22416a.f5272k;
                                if (actionMenuView2 != null && (c1922k = actionMenuView2.f5106D) != null && c1922k.f()) {
                                    ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f4993u;
                                    actionBarOverlayLayout3.e();
                                    ActionMenuView actionMenuView3 = ((N0) actionBarOverlayLayout3.f5091o).f22416a.f5272k;
                                    if (actionMenuView3 != null) {
                                        C1922k c1922k2 = actionMenuView3.f5106D;
                                        if (c1922k2 != null) {
                                        }
                                    }
                                    z6 = false;
                                } else {
                                    if (!this.f4971T && A(t6, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f4993u;
                                        actionBarOverlayLayout4.e();
                                        ActionMenuView actionMenuView4 = ((N0) actionBarOverlayLayout4.f5091o).f22416a.f5272k;
                                        if (actionMenuView4 != null) {
                                            C1922k c1922k3 = actionMenuView4.f5106D;
                                            if (c1922k3 != null) {
                                            }
                                        }
                                    }
                                    z6 = false;
                                }
                                if (z6 && (audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio")) != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                            }
                        }
                        boolean z9 = t6.f4944m;
                        if (!z9 && !t6.f4943l) {
                            if (t6.f4942k) {
                                if (t6.f4946o) {
                                    t6.f4942k = false;
                                    z7 = A(t6, keyEvent);
                                } else {
                                    z7 = true;
                                }
                                if (z7) {
                                    y(t6, keyEvent);
                                    z6 = true;
                                    if (z6) {
                                    }
                                }
                            }
                            z6 = false;
                            if (z6) {
                            }
                        } else {
                            m(t6, true);
                            z6 = z9;
                            if (z6) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
            boolean z10 = this.f4968Q;
            this.f4968Q = false;
            t t7 = t(0);
            if (t7.f4944m) {
                if (!z10) {
                    m(t7, true);
                    return true;
                }
            } else {
                AbstractC1845a abstractC1845a = this.f4996x;
                if (abstractC1845a != null) {
                    abstractC1845a.a();
                } else {
                    v();
                    C c6 = this.f4990r;
                    if (c6 != null && (y5 = c6.f4858m) != null && (i02 = ((N0) y5).f22416a.f5269V) != null && (mVar = i02.f22389l) != null) {
                        if (i02 == null) {
                            mVar = null;
                        }
                        if (mVar != null) {
                            mVar.collapseActionView();
                        }
                    } else {
                        z5 = false;
                        if (z5) {
                            return false;
                        }
                    }
                }
                z5 = true;
                if (z5) {
                }
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x00ef, code lost:
    
        if (r0.equals("ImageButton") == false) goto L20;
     */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c1898d;
        String str2 = str;
        char c6 = 4;
        View view2 = null;
        if (this.f4984h0 == null) {
            int[] iArr = AbstractC1735a.f21336k;
            Context context2 = this.f4986n;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.f4984h0 = new x();
            } else {
                try {
                    this.f4984h0 = (x) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.f4984h0 = new x();
                }
            }
        }
        x xVar = this.f4984h0;
        int i6 = R0.f22464a;
        xVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21325A, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.recycle();
        Context c1847c = (resourceId == 0 || ((context instanceof C1847c) && ((C1847c) context).f21897a == resourceId)) ? context : new C1847c(context, resourceId);
        str2.getClass();
        switch (str2.hashCode()) {
            case -1946472170:
                if (str2.equals("RatingBar")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1455429095:
                if (str2.equals("CheckedTextView")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1346021293:
                if (str2.equals("MultiAutoCompleteTextView")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -938935918:
                if (str2.equals("TextView")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str2.equals("SeekBar")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case -339785223:
                if (str2.equals("Spinner")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 776382189:
                if (str2.equals("RadioButton")) {
                    c6 = 7;
                    break;
                }
                c6 = 65535;
                break;
            case 799298502:
                if (str2.equals("ToggleButton")) {
                    c6 = '\b';
                    break;
                }
                c6 = 65535;
                break;
            case 1125864064:
                if (str2.equals("ImageView")) {
                    c6 = '\t';
                    break;
                }
                c6 = 65535;
                break;
            case 1413872058:
                if (str2.equals("AutoCompleteTextView")) {
                    c6 = '\n';
                    break;
                }
                c6 = 65535;
                break;
            case 1601505219:
                if (str2.equals("CheckBox")) {
                    c6 = 11;
                    break;
                }
                c6 = 65535;
                break;
            case 1666676343:
                if (str2.equals("EditText")) {
                    c6 = '\f';
                    break;
                }
                c6 = 65535;
                break;
            case 2001146706:
                if (str2.equals("Button")) {
                    c6 = '\r';
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                c1898d = new C1898D(c1847c, attributeSet);
                break;
            case 1:
                c1898d = new C1943w(c1847c, attributeSet);
                break;
            case 2:
                c1898d = new C1946z(c1847c, attributeSet);
                break;
            case 3:
                c1898d = xVar.e(c1847c, attributeSet);
                break;
            case 4:
                c1898d = new AppCompatImageButton(c1847c, attributeSet);
                break;
            case 5:
                c1898d = new AppCompatSeekBar(c1847c, attributeSet);
                break;
            case 6:
                c1898d = new M(c1847c, attributeSet);
                break;
            case 7:
                c1898d = xVar.d(c1847c, attributeSet);
                break;
            case '\b':
                c1898d = new V(c1847c, attributeSet);
                break;
            case '\t':
                c1898d = new AppCompatImageView(c1847c, attributeSet);
                break;
            case '\n':
                c1898d = xVar.a(c1847c, attributeSet);
                break;
            case 11:
                c1898d = xVar.c(c1847c, attributeSet);
                break;
            case '\f':
                c1898d = new AppCompatEditText(c1847c, attributeSet);
                break;
            case '\r':
                c1898d = xVar.b(c1847c, attributeSet);
                break;
            default:
                c1898d = null;
                break;
        }
        if (c1898d == null && context != c1847c) {
            Object[] objArr = xVar.f5009a;
            if (str2.equals("view")) {
                str2 = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c1847c;
                objArr[1] = attributeSet;
                if (-1 == str2.indexOf(46)) {
                    int i7 = 0;
                    while (true) {
                        String[] strArr = x.g;
                        if (i7 < 3) {
                            View f6 = xVar.f(c1847c, str2, strArr[i7]);
                            if (f6 != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = f6;
                            } else {
                                i7++;
                            }
                        }
                    }
                } else {
                    View f7 = xVar.f(c1847c, str2, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = f7;
                }
            } catch (Exception unused2) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c1898d = view2;
        }
        if (c1898d != null) {
            Context context3 = c1898d.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = S.f2213a;
                if (c1898d.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, x.f5005c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        c1898d.setOnClickListener(new w(c1898d, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = c1847c.obtainStyledAttributes(attributeSet, x.f5006d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z5 = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = S.f2213a;
                    new D(com.google.android.renderscript.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).f(c1898d, Boolean.valueOf(z5));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = c1847c.obtainStyledAttributes(attributeSet, x.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    S.q(c1898d, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = c1847c.obtainStyledAttributes(attributeSet, x.f5007f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z6 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = S.f2213a;
                    new D(com.google.android.renderscript.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).f(c1898d, Boolean.valueOf(z6));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return c1898d;
    }

    public final void p(int i6) {
        t t5 = t(i6);
        if (t5.f4939h != null) {
            Bundle bundle = new Bundle();
            t5.f4939h.t(bundle);
            if (bundle.size() > 0) {
                t5.f4947p = bundle;
            }
            t5.f4939h.w();
            t5.f4939h.clear();
        }
        t5.f4946o = true;
        t5.f4945n = true;
        if ((i6 == 108 || i6 == 0) && this.f4993u != null) {
            t t6 = t(0);
            t6.f4942k = false;
            A(t6, null);
        }
    }

    public final void q() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.f4954C) {
            int[] iArr = AbstractC1735a.f21336k;
            Context context2 = this.f4986n;
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    f(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    f(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    f(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    f(10);
                }
                this.f4963L = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                r();
                this.f4987o.getDecorView();
                LayoutInflater from = LayoutInflater.from(context2);
                if (!this.f4964M) {
                    if (this.f4963L) {
                        viewGroup = (ViewGroup) from.inflate(com.google.android.renderscript.R.layout.abc_dialog_title_material, (ViewGroup) null);
                        this.f4961J = false;
                        this.f4960I = false;
                    } else if (this.f4960I) {
                        TypedValue typedValue = new TypedValue();
                        context2.getTheme().resolveAttribute(com.google.android.renderscript.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new C1847c(context2, typedValue.resourceId);
                        } else {
                            context = context2;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(com.google.android.renderscript.R.layout.abc_screen_toolbar, (ViewGroup) null);
                        X x2 = (X) viewGroup.findViewById(com.google.android.renderscript.R.id.decor_content_parent);
                        this.f4993u = x2;
                        x2.setWindowCallback(this.f4987o.getCallback());
                        if (this.f4961J) {
                            ((ActionBarOverlayLayout) this.f4993u).d(109);
                        }
                        if (this.f4958G) {
                            ((ActionBarOverlayLayout) this.f4993u).d(2);
                        }
                        if (this.f4959H) {
                            ((ActionBarOverlayLayout) this.f4993u).d(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.f4962K ? (ViewGroup) from.inflate(com.google.android.renderscript.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.google.android.renderscript.R.layout.abc_screen_simple, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    n nVar = new n(this);
                    WeakHashMap weakHashMap = S.f2213a;
                    I.m(viewGroup, nVar);
                    if (this.f4993u == null) {
                        this.f4956E = (TextView) viewGroup.findViewById(com.google.android.renderscript.R.id.title);
                    }
                    Method method = T0.f22465a;
                    try {
                        Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                        if (!method2.isAccessible()) {
                            method2.setAccessible(true);
                        }
                        method2.invoke(viewGroup, null);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.google.android.renderscript.R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.f4987o.findViewById(R.id.content);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(R.id.content);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground(null);
                        }
                    }
                    this.f4987o.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new I0.j(19, this));
                    this.f4955D = viewGroup;
                    Object obj = this.f4985m;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.f4992t;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        X x5 = this.f4993u;
                        if (x5 != null) {
                            x5.setWindowTitle(charSequence);
                        } else {
                            C c6 = this.f4990r;
                            if (c6 != null) {
                                N0 n02 = (N0) c6.f4858m;
                                if (!n02.g) {
                                    n02.f22421h = charSequence;
                                    if ((n02.f22417b & 8) != 0) {
                                        Toolbar toolbar = n02.f22416a;
                                        toolbar.setTitle(charSequence);
                                        if (n02.g) {
                                            S.q(toolbar.getRootView(), charSequence);
                                        }
                                    }
                                }
                            } else {
                                TextView textView = this.f4956E;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f4955D.findViewById(R.id.content);
                    View decorView = this.f4987o.getDecorView();
                    contentFrameLayout2.f5142q.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    WeakHashMap weakHashMap2 = S.f2213a;
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(122)) {
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.f4954C = true;
                    t t5 = t(0);
                    if (!this.f4971T && t5.f4939h == null) {
                        w(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f4960I + ", windowActionBarOverlay: " + this.f4961J + ", android:windowIsFloating: " + this.f4963L + ", windowActionModeOverlay: " + this.f4962K + ", windowNoTitle: " + this.f4964M + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void r() {
        if (this.f4987o == null) {
            Object obj = this.f4985m;
            if (obj instanceof Activity) {
                j(((Activity) obj).getWindow());
            }
        }
        if (this.f4987o != null) {
        } else {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final r s(Context context) {
        if (this.f4977Z == null) {
            if (g2.e.f21495p == null) {
                Context applicationContext = context.getApplicationContext();
                g2.e.f21495p = new g2.e(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f4977Z = new r(this, g2.e.f21495p);
        }
        return this.f4977Z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
    
        if (r2 <= r5) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.appcompat.app.t, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t t(int i6) {
        Object[] objArr;
        t[] tVarArr = this.f4966O;
        if (tVarArr != null) {
            int length = tVarArr.length;
            objArr = tVarArr;
        }
        t[] tVarArr2 = new t[i6 + 1];
        if (tVarArr != null) {
            System.arraycopy(tVarArr, 0, tVarArr2, 0, tVarArr.length);
        }
        this.f4966O = tVarArr2;
        objArr = tVarArr2;
        t tVar = objArr[i6];
        if (tVar == 0) {
            ?? obj = new Object();
            obj.f4934a = i6;
            obj.f4945n = false;
            objArr[i6] = obj;
            return obj;
        }
        return tVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // l.InterfaceC1882i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(MenuC1884k menuC1884k) {
        ActionMenuView actionMenuView;
        boolean z5;
        C1922k c1922k;
        C1922k c1922k2;
        C1922k c1922k3;
        X x2 = this.f4993u;
        if (x2 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) x2;
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((N0) actionBarOverlayLayout.f5091o).f22416a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f5272k) != null && actionMenuView.f5105C) {
                if (ViewConfiguration.get(this.f4986n).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f4993u;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((N0) actionBarOverlayLayout2.f5091o).f22416a.f5272k;
                    if (actionMenuView2 != null) {
                        C1922k c1922k4 = actionMenuView2.f5106D;
                        if (c1922k4 != null) {
                            if (c1922k4.f22533F == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f4987o.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f4993u;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((N0) actionBarOverlayLayout3.f5091o).f22416a.f5272k;
                if (actionMenuView3 != null && (c1922k3 = actionMenuView3.f5106D) != null && c1922k3.f()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f4993u;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((N0) actionBarOverlayLayout4.f5091o).f22416a.f5272k;
                    if (actionMenuView4 != null && (c1922k2 = actionMenuView4.f5106D) != null) {
                        c1922k2.c();
                    }
                    if (!this.f4971T) {
                        callback.onPanelClosed(108, t(0).f4939h);
                        return;
                    }
                    return;
                }
                if (callback != null && !this.f4971T) {
                    if (this.f4979b0 && (1 & this.f4980c0) != 0) {
                        View decorView = this.f4987o.getDecorView();
                        m mVar = this.f4981d0;
                        decorView.removeCallbacks(mVar);
                        mVar.run();
                    }
                    t t5 = t(0);
                    MenuC1884k menuC1884k2 = t5.f4939h;
                    if (menuC1884k2 != null && !t5.f4946o && callback.onPreparePanel(0, t5.g, menuC1884k2)) {
                        callback.onMenuOpened(108, t5.f4939h);
                        ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f4993u;
                        actionBarOverlayLayout5.e();
                        ActionMenuView actionMenuView5 = ((N0) actionBarOverlayLayout5.f5091o).f22416a.f5272k;
                        if (actionMenuView5 != null && (c1922k = actionMenuView5.f5106D) != null) {
                            c1922k.n();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        t t6 = t(0);
        t6.f4945n = true;
        m(t6, false);
        y(t6, null);
    }

    public final void v() {
        q();
        if (this.f4960I && this.f4990r == null) {
            Object obj = this.f4985m;
            if (obj instanceof Activity) {
                this.f4990r = new C((Activity) obj, this.f4961J);
            } else if (obj instanceof Dialog) {
                this.f4990r = new C((Dialog) obj);
            }
            C c6 = this.f4990r;
            if (c6 != null) {
                c6.s0(this.f4982e0);
            }
        }
    }

    public final void w(int i6) {
        this.f4980c0 = (1 << i6) | this.f4980c0;
        if (!this.f4979b0) {
            View decorView = this.f4987o.getDecorView();
            m mVar = this.f4981d0;
            WeakHashMap weakHashMap = S.f2213a;
            decorView.postOnAnimation(mVar);
            this.f4979b0 = true;
        }
    }

    public final int x(Context context, int i6) {
        if (i6 != -100) {
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 != 1 && i6 != 2) {
                        if (i6 == 3) {
                            if (this.f4978a0 == null) {
                                this.f4978a0 = new r(this, context);
                            }
                            return this.f4978a0.b();
                        }
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                } else if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return s(context).b();
                }
            }
            return i6;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0170, code lost:
    
        if (r15.f22173p.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0151, code lost:
    
        if (r15 != null) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(t tVar, KeyEvent keyEvent) {
        Context context;
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (!tVar.f4944m && !this.f4971T) {
            int i7 = tVar.f4934a;
            Context context2 = this.f4986n;
            if (i7 != 0 || (context2.getResources().getConfiguration().screenLayout & 15) != 4) {
                Window.Callback callback = this.f4987o.getCallback();
                if (callback != null && !callback.onMenuOpened(i7, tVar.f4939h)) {
                    m(tVar, true);
                    return;
                }
                WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                if (windowManager != null && A(tVar, keyEvent)) {
                    s sVar = tVar.e;
                    if (sVar != null && !tVar.f4945n) {
                        View view = tVar.g;
                        if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                            i6 = -1;
                            tVar.f4943l = false;
                            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, 0, 0, 1002, 8519680, -3);
                            layoutParams2.gravity = tVar.f4936c;
                            layoutParams2.windowAnimations = tVar.f4937d;
                            windowManager.addView(tVar.e, layoutParams2);
                            tVar.f4944m = true;
                        }
                    } else {
                        if (sVar == null) {
                            v();
                            C c6 = this.f4990r;
                            if (c6 != null) {
                                context = c6.q0();
                            } else {
                                context = null;
                            }
                            if (context != null) {
                                context2 = context;
                            }
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme newTheme = context2.getResources().newTheme();
                            newTheme.setTo(context2.getTheme());
                            newTheme.resolveAttribute(com.google.android.renderscript.R.attr.actionBarPopupTheme, typedValue, true);
                            int i8 = typedValue.resourceId;
                            if (i8 != 0) {
                                newTheme.applyStyle(i8, true);
                            }
                            newTheme.resolveAttribute(com.google.android.renderscript.R.attr.panelMenuListTheme, typedValue, true);
                            int i9 = typedValue.resourceId;
                            if (i9 != 0) {
                                newTheme.applyStyle(i9, true);
                            } else {
                                newTheme.applyStyle(com.google.android.renderscript.R.style.Theme_AppCompat_CompactMenu, true);
                            }
                            C1847c c1847c = new C1847c(context2, 0);
                            c1847c.getTheme().setTo(newTheme);
                            tVar.f4941j = c1847c;
                            TypedArray obtainStyledAttributes = c1847c.obtainStyledAttributes(AbstractC1735a.f21336k);
                            tVar.f4935b = obtainStyledAttributes.getResourceId(86, 0);
                            tVar.f4937d = obtainStyledAttributes.getResourceId(1, 0);
                            obtainStyledAttributes.recycle();
                            tVar.e = new s(this, tVar.f4941j);
                            tVar.f4936c = 81;
                        } else if (tVar.f4945n && sVar.getChildCount() > 0) {
                            tVar.e.removeAllViews();
                        }
                        View view2 = tVar.g;
                        if (view2 != null) {
                            tVar.f4938f = view2;
                        } else {
                            if (tVar.f4939h != null) {
                                if (this.f4995w == null) {
                                    this.f4995w = new n(this);
                                }
                                n nVar = this.f4995w;
                                if (tVar.f4940i == null) {
                                    C1880g c1880g = new C1880g(tVar.f4941j);
                                    tVar.f4940i = c1880g;
                                    c1880g.f22172o = nVar;
                                    MenuC1884k menuC1884k = tVar.f4939h;
                                    menuC1884k.b(c1880g, menuC1884k.f22189k);
                                }
                                C1880g c1880g2 = tVar.f4940i;
                                s sVar2 = tVar.e;
                                if (c1880g2.f22171n == null) {
                                    c1880g2.f22171n = (ExpandedMenuView) c1880g2.f22169l.inflate(com.google.android.renderscript.R.layout.abc_expanded_menu_layout, (ViewGroup) sVar2, false);
                                    if (c1880g2.f22173p == null) {
                                        c1880g2.f22173p = new C1879f(c1880g2);
                                    }
                                    c1880g2.f22171n.setAdapter((ListAdapter) c1880g2.f22173p);
                                    c1880g2.f22171n.setOnItemClickListener(c1880g2);
                                }
                                ExpandedMenuView expandedMenuView = c1880g2.f22171n;
                                tVar.f4938f = expandedMenuView;
                            }
                            tVar.f4945n = true;
                            return;
                        }
                        if (tVar.f4938f != null) {
                            if (tVar.g == null) {
                                C1880g c1880g3 = tVar.f4940i;
                                if (c1880g3.f22173p == null) {
                                    c1880g3.f22173p = new C1879f(c1880g3);
                                }
                            }
                            ViewGroup.LayoutParams layoutParams3 = tVar.f4938f.getLayoutParams();
                            if (layoutParams3 == null) {
                                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            tVar.e.setBackgroundResource(tVar.f4935b);
                            ViewParent parent = tVar.f4938f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(tVar.f4938f);
                            }
                            tVar.e.addView(tVar.f4938f, layoutParams3);
                            if (!tVar.f4938f.hasFocus()) {
                                tVar.f4938f.requestFocus();
                            }
                        }
                        tVar.f4945n = true;
                        return;
                    }
                    i6 = -2;
                    tVar.f4943l = false;
                    WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i6, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams22.gravity = tVar.f4936c;
                    layoutParams22.windowAnimations = tVar.f4937d;
                    windowManager.addView(tVar.e, layoutParams22);
                    tVar.f4944m = true;
                }
            }
        }
    }

    public final boolean z(t tVar, int i6, KeyEvent keyEvent) {
        MenuC1884k menuC1884k;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!tVar.f4942k && !A(tVar, keyEvent)) || (menuC1884k = tVar.f4939h) == null) {
            return false;
        }
        return menuC1884k.performShortcut(i6, keyEvent, 1);
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
