package k;

import D.w;
import O.AbstractC0070c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import k0.AbstractC1854a;
import l.m;
import l.r;

/* renamed from: k.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1851g {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f21912A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f21913B;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ C1852h f21916E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f21917a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21922h;

    /* renamed from: i, reason: collision with root package name */
    public int f21923i;

    /* renamed from: j, reason: collision with root package name */
    public int f21924j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f21925k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f21926l;

    /* renamed from: m, reason: collision with root package name */
    public int f21927m;

    /* renamed from: n, reason: collision with root package name */
    public char f21928n;

    /* renamed from: o, reason: collision with root package name */
    public int f21929o;

    /* renamed from: p, reason: collision with root package name */
    public char f21930p;

    /* renamed from: q, reason: collision with root package name */
    public int f21931q;

    /* renamed from: r, reason: collision with root package name */
    public int f21932r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f21933s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f21934t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f21935u;

    /* renamed from: v, reason: collision with root package name */
    public int f21936v;

    /* renamed from: w, reason: collision with root package name */
    public int f21937w;

    /* renamed from: x, reason: collision with root package name */
    public String f21938x;

    /* renamed from: y, reason: collision with root package name */
    public String f21939y;

    /* renamed from: z, reason: collision with root package name */
    public AbstractC0070c f21940z;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f21914C = null;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f21915D = null;

    /* renamed from: b, reason: collision with root package name */
    public int f21918b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f21919c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f21920d = 0;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21921f = true;
    public boolean g = true;

    public C1851g(C1852h c1852h, Menu menu) {
        this.f21916E = c1852h;
        this.f21917a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f21916E.f21944c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [k.f, android.view.MenuItem$OnMenuItemClickListener, java.lang.Object] */
    public final void b(MenuItem menuItem) {
        boolean z5;
        MenuItem enabled = menuItem.setChecked(this.f21933s).setVisible(this.f21934t).setEnabled(this.f21935u);
        boolean z6 = false;
        if (this.f21932r >= 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        enabled.setCheckable(z5).setTitleCondensed(this.f21926l).setIcon(this.f21927m);
        int i6 = this.f21936v;
        if (i6 >= 0) {
            menuItem.setShowAsAction(i6);
        }
        String str = this.f21939y;
        C1852h c1852h = this.f21916E;
        if (str != null) {
            if (!c1852h.f21944c.isRestricted()) {
                if (c1852h.f21945d == null) {
                    c1852h.f21945d = C1852h.a(c1852h.f21944c);
                }
                Object obj = c1852h.f21945d;
                String str2 = this.f21939y;
                ?? obj2 = new Object();
                obj2.f21910a = obj;
                Class<?> cls = obj.getClass();
                try {
                    obj2.f21911b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC1850f.f21909c);
                    menuItem.setOnMenuItemClickListener(obj2);
                } catch (Exception e) {
                    StringBuilder p5 = AbstractC1854a.p("Couldn't resolve menu item onClick handler ", str2, " in class ");
                    p5.append(cls.getName());
                    InflateException inflateException = new InflateException(p5.toString());
                    inflateException.initCause(e);
                    throw inflateException;
                }
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.f21932r >= 2) {
            if (menuItem instanceof m) {
                ((m) menuItem).f(true);
            } else if (menuItem instanceof r) {
                r rVar = (r) menuItem;
                try {
                    Method method = rVar.f22245n;
                    J.a aVar = rVar.f22244m;
                    if (method == null) {
                        rVar.f22245n = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    rVar.f22245n.invoke(aVar, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str3 = this.f21938x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C1852h.e, c1852h.f21942a));
            z6 = true;
        }
        int i7 = this.f21937w;
        if (i7 > 0 && !z6) {
            menuItem.setActionView(i7);
        }
        AbstractC0070c abstractC0070c = this.f21940z;
        if (abstractC0070c != null && (menuItem instanceof J.a)) {
            ((J.a) menuItem).b(abstractC0070c);
        }
        CharSequence charSequence = this.f21912A;
        boolean z7 = menuItem instanceof J.a;
        if (z7) {
            ((J.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            w.i(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f21913B;
        if (z7) {
            ((J.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            w.q(menuItem, charSequence2);
        }
        char c6 = this.f21928n;
        int i8 = this.f21929o;
        if (z7) {
            ((J.a) menuItem).setAlphabeticShortcut(c6, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            w.g(menuItem, c6, i8);
        }
        char c7 = this.f21930p;
        int i9 = this.f21931q;
        if (z7) {
            ((J.a) menuItem).setNumericShortcut(c7, i9);
        } else if (Build.VERSION.SDK_INT >= 26) {
            w.m(menuItem, c7, i9);
        }
        PorterDuff.Mode mode = this.f21915D;
        if (mode != null) {
            if (z7) {
                ((J.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                w.l(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f21914C;
        if (colorStateList != null) {
            if (z7) {
                ((J.a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                w.k(menuItem, colorStateList);
            }
        }
    }
}
