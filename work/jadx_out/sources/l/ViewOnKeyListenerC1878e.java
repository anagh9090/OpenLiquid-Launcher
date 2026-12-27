package l;

import O.S;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m.C1895A;
import m.C1909d0;
import m.C1923k0;
import m.C1929n0;

/* renamed from: l.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1878e extends s implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A, reason: collision with root package name */
    public boolean f22141A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22142B;

    /* renamed from: C, reason: collision with root package name */
    public int f22143C;

    /* renamed from: D, reason: collision with root package name */
    public int f22144D;

    /* renamed from: F, reason: collision with root package name */
    public boolean f22146F;

    /* renamed from: G, reason: collision with root package name */
    public v f22147G;

    /* renamed from: H, reason: collision with root package name */
    public ViewTreeObserver f22148H;

    /* renamed from: I, reason: collision with root package name */
    public t f22149I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f22150J;

    /* renamed from: l, reason: collision with root package name */
    public final Context f22151l;

    /* renamed from: m, reason: collision with root package name */
    public final int f22152m;

    /* renamed from: n, reason: collision with root package name */
    public final int f22153n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f22154o;

    /* renamed from: p, reason: collision with root package name */
    public final Handler f22155p;

    /* renamed from: x, reason: collision with root package name */
    public View f22163x;

    /* renamed from: y, reason: collision with root package name */
    public View f22164y;

    /* renamed from: z, reason: collision with root package name */
    public int f22165z;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f22156q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f22157r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final K2.a f22158s = new K2.a(1, this);

    /* renamed from: t, reason: collision with root package name */
    public final T2.m f22159t = new T2.m(2, this);

    /* renamed from: u, reason: collision with root package name */
    public final com.luutinhit.launcherios.activity.u f22160u = new com.luutinhit.launcherios.activity.u(10, this);

    /* renamed from: v, reason: collision with root package name */
    public int f22161v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f22162w = 0;

    /* renamed from: E, reason: collision with root package name */
    public boolean f22145E = false;

    public ViewOnKeyListenerC1878e(Context context, View view, int i6, boolean z5) {
        this.f22151l = context;
        this.f22163x = view;
        this.f22153n = i6;
        this.f22154o = z5;
        WeakHashMap weakHashMap = S.f2213a;
        this.f22165z = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.f22152m = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f22155p = new Handler();
    }

    @Override // l.InterfaceC1871A
    public final boolean a() {
        ArrayList arrayList = this.f22157r;
        if (arrayList.size() <= 0 || !((C1877d) arrayList.get(0)).f22138a.f22564I.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // l.InterfaceC1871A
    public final void c() {
        if (!a()) {
            ArrayList arrayList = this.f22156q;
            int size = arrayList.size();
            boolean z5 = false;
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                x((MenuC1884k) obj);
            }
            arrayList.clear();
            View view = this.f22163x;
            this.f22164y = view;
            if (view != null) {
                if (this.f22148H == null) {
                    z5 = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f22148H = viewTreeObserver;
                if (z5) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f22158s);
                }
                this.f22164y.addOnAttachStateChangeListener(this.f22159t);
            }
        }
    }

    @Override // l.w
    public final void d() {
        ArrayList arrayList = this.f22157r;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ListAdapter adapter = ((C1877d) obj).f22138a.f22567m.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1881h) adapter).notifyDataSetChanged();
        }
    }

    @Override // l.InterfaceC1871A
    public final void dismiss() {
        ArrayList arrayList = this.f22157r;
        int size = arrayList.size();
        if (size > 0) {
            C1877d[] c1877dArr = (C1877d[]) arrayList.toArray(new C1877d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                C1877d c1877d = c1877dArr[i6];
                if (c1877d.f22138a.f22564I.isShowing()) {
                    c1877d.f22138a.dismiss();
                }
            }
        }
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
        int i6;
        ArrayList arrayList = this.f22157r;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 < size) {
                if (menuC1884k == ((C1877d) arrayList.get(i7)).f22139b) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0) {
            int i8 = i7 + 1;
            if (i8 < arrayList.size()) {
                ((C1877d) arrayList.get(i8)).f22139b.c(false);
            }
            C1877d c1877d = (C1877d) arrayList.remove(i7);
            c1877d.f22139b.r(this);
            boolean z6 = this.f22150J;
            C1929n0 c1929n0 = c1877d.f22138a;
            if (z6) {
                if (Build.VERSION.SDK_INT >= 23) {
                    c1929n0.f22564I.setExitTransition(null);
                }
                c1929n0.f22564I.setAnimationStyle(0);
            }
            c1929n0.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f22165z = ((C1877d) arrayList.get(size2 - 1)).f22140c;
            } else {
                View view = this.f22163x;
                WeakHashMap weakHashMap = S.f2213a;
                if (view.getLayoutDirection() == 1) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                this.f22165z = i6;
            }
            if (size2 == 0) {
                dismiss();
                v vVar = this.f22147G;
                if (vVar != null) {
                    vVar.e(menuC1884k, true);
                }
                ViewTreeObserver viewTreeObserver = this.f22148H;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f22148H.removeGlobalOnLayoutListener(this.f22158s);
                    }
                    this.f22148H = null;
                }
                this.f22164y.removeOnAttachStateChangeListener(this.f22159t);
                this.f22149I.onDismiss();
                return;
            }
            if (z5) {
                ((C1877d) arrayList.get(0)).f22139b.c(false);
            }
        }
    }

    @Override // l.InterfaceC1871A
    public final C1909d0 f() {
        ArrayList arrayList = this.f22157r;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C1877d) arrayList.get(arrayList.size() - 1)).f22138a.f22567m;
    }

    @Override // l.w
    public final void g(v vVar) {
        this.f22147G = vVar;
    }

    @Override // l.w
    public final boolean j() {
        return false;
    }

    @Override // l.w
    public final Parcelable k() {
        return null;
    }

    @Override // l.w
    public final boolean l(SubMenuC1873C subMenuC1873C) {
        ArrayList arrayList = this.f22157r;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C1877d c1877d = (C1877d) obj;
            if (subMenuC1873C == c1877d.f22139b) {
                c1877d.f22138a.f22567m.requestFocus();
                return true;
            }
        }
        if (!subMenuC1873C.hasVisibleItems()) {
            return false;
        }
        n(subMenuC1873C);
        v vVar = this.f22147G;
        if (vVar != null) {
            vVar.q(subMenuC1873C);
        }
        return true;
    }

    @Override // l.s
    public final void n(MenuC1884k menuC1884k) {
        menuC1884k.b(this, this.f22151l);
        if (a()) {
            x(menuC1884k);
        } else {
            this.f22156q.add(menuC1884k);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1877d c1877d;
        ArrayList arrayList = this.f22157r;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                c1877d = (C1877d) arrayList.get(i6);
                if (!c1877d.f22138a.f22564I.isShowing()) {
                    break;
                } else {
                    i6++;
                }
            } else {
                c1877d = null;
                break;
            }
        }
        if (c1877d != null) {
            c1877d.f22139b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i6 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // l.s
    public final void p(View view) {
        if (this.f22163x != view) {
            this.f22163x = view;
            int i6 = this.f22161v;
            WeakHashMap weakHashMap = S.f2213a;
            this.f22162w = Gravity.getAbsoluteGravity(i6, view.getLayoutDirection());
        }
    }

    @Override // l.s
    public final void q(boolean z5) {
        this.f22145E = z5;
    }

    @Override // l.s
    public final void r(int i6) {
        if (this.f22161v != i6) {
            this.f22161v = i6;
            View view = this.f22163x;
            WeakHashMap weakHashMap = S.f2213a;
            this.f22162w = Gravity.getAbsoluteGravity(i6, view.getLayoutDirection());
        }
    }

    @Override // l.s
    public final void s(int i6) {
        this.f22141A = true;
        this.f22143C = i6;
    }

    @Override // l.s
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f22149I = (t) onDismissListener;
    }

    @Override // l.s
    public final void u(boolean z5) {
        this.f22146F = z5;
    }

    @Override // l.s
    public final void v(int i6) {
        this.f22142B = true;
        this.f22144D = i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0145, code lost:
    
        if (((r3.getWidth() + r10[r17]) + r6) > r9.right) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0147, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014a, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014f, code lost:
    
        if ((r10[r17] - r6) < 0) goto L63;
     */
    /* JADX WARN: Type inference failed for: r8v0, types: [m.n0, m.k0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(MenuC1884k menuC1884k) {
        char c6;
        View view;
        C1877d c1877d;
        Rect rect;
        int i6;
        boolean z5;
        int i7;
        int i8;
        int i9;
        MenuItem menuItem;
        C1881h c1881h;
        int i10;
        int firstVisiblePosition;
        Context context = this.f22151l;
        LayoutInflater from = LayoutInflater.from(context);
        C1881h c1881h2 = new C1881h(menuC1884k, from, this.f22154o, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.f22145E) {
            c1881h2.f22176m = true;
        } else if (a()) {
            c1881h2.f22176m = s.w(menuC1884k);
        }
        int o5 = s.o(c1881h2, context, this.f22152m);
        ?? c1923k0 = new C1923k0(context, null, this.f22153n);
        C1895A c1895a = c1923k0.f22564I;
        c1923k0.f22591M = this.f22160u;
        c1923k0.f22580z = this;
        c1895a.setOnDismissListener(this);
        c1923k0.f22579y = this.f22163x;
        c1923k0.f22576v = this.f22162w;
        c1923k0.f22563H = true;
        c1895a.setFocusable(true);
        c1895a.setInputMethodMode(2);
        c1923k0.o(c1881h2);
        c1923k0.r(o5);
        c1923k0.f22576v = this.f22162w;
        ArrayList arrayList = this.f22157r;
        if (arrayList.size() > 0) {
            c1877d = (C1877d) arrayList.get(arrayList.size() - 1);
            MenuC1884k menuC1884k2 = c1877d.f22139b;
            int size = menuC1884k2.f22194p.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    menuItem = menuC1884k2.getItem(i11);
                    if (menuItem.hasSubMenu() && menuC1884k == menuItem.getSubMenu()) {
                        break;
                    } else {
                        i11++;
                    }
                } else {
                    menuItem = null;
                    break;
                }
            }
            if (menuItem == null) {
                view = null;
                c6 = 0;
            } else {
                C1909d0 c1909d0 = c1877d.f22138a.f22567m;
                ListAdapter adapter = c1909d0.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i10 = headerViewListAdapter.getHeadersCount();
                    c1881h = (C1881h) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c1881h = (C1881h) adapter;
                    i10 = 0;
                }
                int count = c1881h.getCount();
                int i12 = 0;
                c6 = 0;
                while (true) {
                    if (i12 < count) {
                        if (menuItem == c1881h.getItem(i12)) {
                            break;
                        } else {
                            i12++;
                        }
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                if (i12 == -1 || (firstVisiblePosition = (i12 + i10) - c1909d0.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= c1909d0.getChildCount()) {
                    view = null;
                } else {
                    view = c1909d0.getChildAt(firstVisiblePosition);
                }
            }
        } else {
            c6 = 0;
            view = null;
            c1877d = null;
        }
        if (view != null) {
            if (Build.VERSION.SDK_INT > 28) {
                c1895a.setTouchModal(false);
            } else {
                Method method = C1929n0.f22590N;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c6] = Boolean.FALSE;
                        method.invoke(c1895a, objArr);
                    } catch (Exception unused) {
                    }
                }
            }
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 23) {
                c1895a.setEnterTransition(null);
            }
            C1909d0 c1909d02 = ((C1877d) arrayList.get(arrayList.size() - 1)).f22138a.f22567m;
            int[] iArr = new int[2];
            c1909d02.getLocationOnScreen(iArr);
            Rect rect2 = new Rect();
            this.f22164y.getWindowVisibleDisplayFrame(rect2);
            if (this.f22165z == 1) {
            }
            if (i6 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f22165z = i6;
            if (i13 >= 26) {
                c1923k0.f22579y = view;
                i8 = 0;
                i7 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f22163x.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                view.getLocationOnScreen(iArr3);
                if ((this.f22162w & 7) == 5) {
                    iArr2[c6] = this.f22163x.getWidth() + iArr2[c6];
                    iArr3[c6] = view.getWidth() + iArr3[c6];
                }
                i7 = iArr3[c6] - iArr2[c6];
                i8 = iArr3[1] - iArr2[1];
            }
            if ((this.f22162w & 5) == 5) {
                if (z5) {
                    i9 = i7 + o5;
                } else {
                    i9 = i7 - view.getWidth();
                }
            } else if (z5) {
                i9 = i7 + view.getWidth();
            } else {
                i9 = i7 - o5;
            }
            c1923k0.f22570p = i9;
            c1923k0.f22575u = true;
            c1923k0.f22574t = true;
            c1923k0.h(i8);
        } else {
            if (this.f22141A) {
                c1923k0.f22570p = this.f22143C;
            }
            if (this.f22142B) {
                c1923k0.h(this.f22144D);
            }
            Rect rect3 = this.f22246k;
            if (rect3 != null) {
                rect = new Rect(rect3);
            } else {
                rect = null;
            }
            c1923k0.f22562G = rect;
        }
        arrayList.add(new C1877d(c1923k0, menuC1884k, this.f22165z));
        c1923k0.c();
        C1909d0 c1909d03 = c1923k0.f22567m;
        c1909d03.setOnKeyListener(this);
        if (c1877d == null && this.f22146F && menuC1884k.f22201w != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1909d03, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(menuC1884k.f22201w);
            c1909d03.addHeaderView(frameLayout, null, false);
            c1923k0.c();
        }
    }

    @Override // l.w
    public final void b(Parcelable parcelable) {
    }
}
