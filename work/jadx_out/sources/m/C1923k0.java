package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l.InterfaceC1871A;

/* renamed from: m.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1923k0 implements InterfaceC1871A {

    /* renamed from: J, reason: collision with root package name */
    public static final Method f22553J;

    /* renamed from: K, reason: collision with root package name */
    public static final Method f22554K;

    /* renamed from: L, reason: collision with root package name */
    public static final Method f22555L;

    /* renamed from: A, reason: collision with root package name */
    public final RunnableC1919i0 f22556A;

    /* renamed from: B, reason: collision with root package name */
    public final A1.m f22557B;

    /* renamed from: C, reason: collision with root package name */
    public final C1921j0 f22558C;

    /* renamed from: D, reason: collision with root package name */
    public final RunnableC1919i0 f22559D;

    /* renamed from: E, reason: collision with root package name */
    public final Handler f22560E;

    /* renamed from: F, reason: collision with root package name */
    public final Rect f22561F;

    /* renamed from: G, reason: collision with root package name */
    public Rect f22562G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f22563H;

    /* renamed from: I, reason: collision with root package name */
    public final C1895A f22564I;

    /* renamed from: k, reason: collision with root package name */
    public final Context f22565k;

    /* renamed from: l, reason: collision with root package name */
    public ListAdapter f22566l;

    /* renamed from: m, reason: collision with root package name */
    public C1909d0 f22567m;

    /* renamed from: n, reason: collision with root package name */
    public final int f22568n;

    /* renamed from: o, reason: collision with root package name */
    public int f22569o;

    /* renamed from: p, reason: collision with root package name */
    public int f22570p;

    /* renamed from: q, reason: collision with root package name */
    public int f22571q;

    /* renamed from: r, reason: collision with root package name */
    public final int f22572r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f22573s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f22574t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f22575u;

    /* renamed from: v, reason: collision with root package name */
    public int f22576v;

    /* renamed from: w, reason: collision with root package name */
    public final int f22577w;

    /* renamed from: x, reason: collision with root package name */
    public E0.g f22578x;

    /* renamed from: y, reason: collision with root package name */
    public View f22579y;

    /* renamed from: z, reason: collision with root package name */
    public AdapterView.OnItemClickListener f22580z;

    static {
        int i6 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i6 <= 28) {
            try {
                f22553J = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
            }
            try {
                f22555L = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f22554K = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    public C1923k0(Context context) {
        this(context, null, R.attr.listPopupWindowStyle);
    }

    @Override // l.InterfaceC1871A
    public final boolean a() {
        return this.f22564I.isShowing();
    }

    public final int b() {
        return this.f22570p;
    }

    @Override // l.InterfaceC1871A
    public final void c() {
        int i6;
        boolean z5;
        int b2;
        int makeMeasureSpec;
        int i7;
        int i8;
        boolean z6;
        C1909d0 c1909d0;
        int i9;
        int i10;
        int i11 = 0;
        int i12 = 1;
        C1909d0 c1909d02 = this.f22567m;
        C1895A c1895a = this.f22564I;
        Context context = this.f22565k;
        if (c1909d02 == null) {
            C1909d0 p5 = p(context, !this.f22563H);
            this.f22567m = p5;
            p5.setAdapter(this.f22566l);
            this.f22567m.setOnItemClickListener(this.f22580z);
            this.f22567m.setFocusable(true);
            this.f22567m.setFocusableInTouchMode(true);
            this.f22567m.setOnItemSelectedListener(new D3.m(i12, this));
            this.f22567m.setOnScrollListener(this.f22558C);
            c1895a.setContentView(this.f22567m);
        }
        Drawable background = c1895a.getBackground();
        Rect rect = this.f22561F;
        if (background != null) {
            background.getPadding(rect);
            int i13 = rect.top;
            i6 = rect.bottom + i13;
            if (!this.f22573s) {
                this.f22571q = -i13;
            }
        } else {
            rect.setEmpty();
            i6 = 0;
        }
        if (c1895a.getInputMethodMode() == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        View view = this.f22579y;
        int i14 = this.f22571q;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f22554K;
            if (method != null) {
                try {
                    b2 = ((Integer) method.invoke(c1895a, view, Integer.valueOf(i14), Boolean.valueOf(z5))).intValue();
                } catch (Exception unused) {
                }
            }
            b2 = c1895a.getMaxAvailableHeight(view, i14);
        } else {
            b2 = com.luutinhit.launcher6.compat.u.b(c1895a, view, i14, z5);
        }
        int i15 = this.f22568n;
        if (i15 == -1) {
            i8 = b2 + i6;
        } else {
            int i16 = this.f22569o;
            if (i16 != -2) {
                if (i16 != -1) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int a6 = this.f22567m.a(makeMeasureSpec, b2);
            if (a6 > 0) {
                i7 = this.f22567m.getPaddingBottom() + this.f22567m.getPaddingTop() + i6;
            } else {
                i7 = 0;
            }
            i8 = a6 + i7;
        }
        if (this.f22564I.getInputMethodMode() == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        c2.a.c0(c1895a, this.f22572r);
        if (c1895a.isShowing()) {
            View view2 = this.f22579y;
            WeakHashMap weakHashMap = O.S.f2213a;
            if (view2.isAttachedToWindow()) {
                int i17 = this.f22569o;
                if (i17 == -1) {
                    i17 = -1;
                } else if (i17 == -2) {
                    i17 = this.f22579y.getWidth();
                }
                if (i15 == -1) {
                    if (z6) {
                        i15 = i8;
                    } else {
                        i15 = -1;
                    }
                    if (z6) {
                        if (this.f22569o == -1) {
                            i10 = -1;
                        } else {
                            i10 = 0;
                        }
                        c1895a.setWidth(i10);
                        c1895a.setHeight(0);
                    } else {
                        if (this.f22569o == -1) {
                            i11 = -1;
                        }
                        c1895a.setWidth(i11);
                        c1895a.setHeight(-1);
                    }
                } else if (i15 == -2) {
                    i15 = i8;
                }
                c1895a.setOutsideTouchable(true);
                int i18 = i17;
                View view3 = this.f22579y;
                int i19 = this.f22570p;
                int i20 = this.f22571q;
                if (i18 < 0) {
                    i18 = -1;
                }
                if (i15 < 0) {
                    i9 = -1;
                } else {
                    i9 = i15;
                }
                c1895a.update(view3, i19, i20, i18, i9);
                return;
            }
            return;
        }
        int i21 = this.f22569o;
        if (i21 == -1) {
            i21 = -1;
        } else if (i21 == -2) {
            i21 = this.f22579y.getWidth();
        }
        if (i15 == -1) {
            i15 = -1;
        } else if (i15 == -2) {
            i15 = i8;
        }
        c1895a.setWidth(i21);
        c1895a.setHeight(i15);
        if (Build.VERSION.SDK_INT > 28) {
            c1895a.setIsClippedToScreen(true);
        } else {
            Method method2 = f22553J;
            if (method2 != null) {
                try {
                    method2.invoke(c1895a, Boolean.TRUE);
                } catch (Exception unused2) {
                }
            }
        }
        c1895a.setOutsideTouchable(true);
        c1895a.setTouchInterceptor(this.f22557B);
        if (this.f22575u) {
            c2.a.a0(c1895a, this.f22574t);
        }
        if (Build.VERSION.SDK_INT > 28) {
            c1895a.setEpicenterBounds(this.f22562G);
        } else {
            Method method3 = f22555L;
            if (method3 != null) {
                try {
                    method3.invoke(c1895a, this.f22562G);
                } catch (Exception unused3) {
                }
            }
        }
        c1895a.showAsDropDown(this.f22579y, this.f22570p, this.f22571q, this.f22576v);
        this.f22567m.setSelection(-1);
        if ((!this.f22563H || this.f22567m.isInTouchMode()) && (c1909d0 = this.f22567m) != null) {
            c1909d0.setListSelectionHidden(true);
            c1909d0.requestLayout();
        }
        if (!this.f22563H) {
            this.f22560E.post(this.f22559D);
        }
    }

    public final Drawable d() {
        return this.f22564I.getBackground();
    }

    @Override // l.InterfaceC1871A
    public final void dismiss() {
        C1895A c1895a = this.f22564I;
        c1895a.dismiss();
        c1895a.setContentView(null);
        this.f22567m = null;
        this.f22560E.removeCallbacks(this.f22556A);
    }

    @Override // l.InterfaceC1871A
    public final C1909d0 f() {
        return this.f22567m;
    }

    public final void g(Drawable drawable) {
        this.f22564I.setBackgroundDrawable(drawable);
    }

    public final void h(int i6) {
        this.f22571q = i6;
        this.f22573s = true;
    }

    public final void k(int i6) {
        this.f22570p = i6;
    }

    public final int m() {
        if (!this.f22573s) {
            return 0;
        }
        return this.f22571q;
    }

    public void o(ListAdapter listAdapter) {
        E0.g gVar = this.f22578x;
        if (gVar == null) {
            this.f22578x = new E0.g(3, this);
        } else {
            ListAdapter listAdapter2 = this.f22566l;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(gVar);
            }
        }
        this.f22566l = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f22578x);
        }
        C1909d0 c1909d0 = this.f22567m;
        if (c1909d0 != null) {
            c1909d0.setAdapter(this.f22566l);
        }
    }

    public C1909d0 p(Context context, boolean z5) {
        return new C1909d0(context, z5);
    }

    public final void r(int i6) {
        Drawable background = this.f22564I.getBackground();
        if (background != null) {
            Rect rect = this.f22561F;
            background.getPadding(rect);
            this.f22569o = rect.left + rect.right + i6;
            return;
        }
        this.f22569o = i6;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [m.A, android.widget.PopupWindow] */
    public C1923k0(Context context, AttributeSet attributeSet, int i6) {
        Drawable drawable;
        int resourceId;
        this.f22568n = -2;
        this.f22569o = -2;
        this.f22572r = 1002;
        this.f22576v = 0;
        this.f22577w = Integer.MAX_VALUE;
        this.f22556A = new RunnableC1919i0(this, 1);
        this.f22557B = new A1.m(1, this);
        this.f22558C = new C1921j0(this);
        this.f22559D = new RunnableC1919i0(this, 0);
        this.f22561F = new Rect();
        this.f22565k = context;
        this.f22560E = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21341p, i6, 0);
        this.f22570p = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f22571q = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f22573s = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, attributeSet, i6, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1735a.f21345t, i6, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            c2.a.a0(popupWindow, obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = c2.a.q(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f22564I = popupWindow;
        popupWindow.setInputMethodMode(1);
    }
}
