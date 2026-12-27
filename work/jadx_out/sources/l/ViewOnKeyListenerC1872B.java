package l;

import O.S;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;
import m.C1909d0;
import m.C1923k0;
import m.C1929n0;

/* renamed from: l.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1872B extends s implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: A, reason: collision with root package name */
    public boolean f22099A;

    /* renamed from: B, reason: collision with root package name */
    public int f22100B;

    /* renamed from: D, reason: collision with root package name */
    public boolean f22102D;

    /* renamed from: l, reason: collision with root package name */
    public final Context f22103l;

    /* renamed from: m, reason: collision with root package name */
    public final MenuC1884k f22104m;

    /* renamed from: n, reason: collision with root package name */
    public final C1881h f22105n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f22106o;

    /* renamed from: p, reason: collision with root package name */
    public final int f22107p;

    /* renamed from: q, reason: collision with root package name */
    public final int f22108q;

    /* renamed from: r, reason: collision with root package name */
    public final C1929n0 f22109r;

    /* renamed from: u, reason: collision with root package name */
    public t f22112u;

    /* renamed from: v, reason: collision with root package name */
    public View f22113v;

    /* renamed from: w, reason: collision with root package name */
    public View f22114w;

    /* renamed from: x, reason: collision with root package name */
    public v f22115x;

    /* renamed from: y, reason: collision with root package name */
    public ViewTreeObserver f22116y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f22117z;

    /* renamed from: s, reason: collision with root package name */
    public final K2.a f22110s = new K2.a(2, this);

    /* renamed from: t, reason: collision with root package name */
    public final T2.m f22111t = new T2.m(3, this);

    /* renamed from: C, reason: collision with root package name */
    public int f22101C = 0;

    /* JADX WARN: Type inference failed for: r6v1, types: [m.n0, m.k0] */
    public ViewOnKeyListenerC1872B(int i6, Context context, View view, MenuC1884k menuC1884k, boolean z5) {
        this.f22103l = context;
        this.f22104m = menuC1884k;
        this.f22106o = z5;
        this.f22105n = new C1881h(menuC1884k, LayoutInflater.from(context), z5, R.layout.abc_popup_menu_item_layout);
        this.f22108q = i6;
        Resources resources = context.getResources();
        this.f22107p = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f22113v = view;
        this.f22109r = new C1923k0(context, null, i6);
        menuC1884k.b(this, context);
    }

    @Override // l.InterfaceC1871A
    public final boolean a() {
        if (!this.f22117z && this.f22109r.f22564I.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // l.InterfaceC1871A
    public final void c() {
        View view;
        boolean z5;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.f22117z && (view = this.f22113v) != null) {
            this.f22114w = view;
            C1929n0 c1929n0 = this.f22109r;
            c1929n0.f22564I.setOnDismissListener(this);
            c1929n0.f22580z = this;
            c1929n0.f22563H = true;
            c1929n0.f22564I.setFocusable(true);
            View view2 = this.f22114w;
            if (this.f22116y == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f22116y = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f22110s);
            }
            view2.addOnAttachStateChangeListener(this.f22111t);
            c1929n0.f22579y = view2;
            c1929n0.f22576v = this.f22101C;
            boolean z6 = this.f22099A;
            Context context = this.f22103l;
            C1881h c1881h = this.f22105n;
            if (!z6) {
                this.f22100B = s.o(c1881h, context, this.f22107p);
                this.f22099A = true;
            }
            c1929n0.r(this.f22100B);
            c1929n0.f22564I.setInputMethodMode(2);
            Rect rect2 = this.f22246k;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            c1929n0.f22562G = rect;
            c1929n0.c();
            C1909d0 c1909d0 = c1929n0.f22567m;
            c1909d0.setOnKeyListener(this);
            if (this.f22102D) {
                MenuC1884k menuC1884k = this.f22104m;
                if (menuC1884k.f22201w != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1909d0, false);
                    TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                    if (textView != null) {
                        textView.setText(menuC1884k.f22201w);
                    }
                    frameLayout.setEnabled(false);
                    c1909d0.addHeaderView(frameLayout, null, false);
                }
            }
            c1929n0.o(c1881h);
            c1929n0.c();
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // l.w
    public final void d() {
        this.f22099A = false;
        C1881h c1881h = this.f22105n;
        if (c1881h != null) {
            c1881h.notifyDataSetChanged();
        }
    }

    @Override // l.InterfaceC1871A
    public final void dismiss() {
        if (a()) {
            this.f22109r.dismiss();
        }
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
        if (menuC1884k == this.f22104m) {
            dismiss();
            v vVar = this.f22115x;
            if (vVar != null) {
                vVar.e(menuC1884k, z5);
            }
        }
    }

    @Override // l.InterfaceC1871A
    public final C1909d0 f() {
        return this.f22109r.f22567m;
    }

    @Override // l.w
    public final void g(v vVar) {
        this.f22115x = vVar;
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
        if (subMenuC1873C.hasVisibleItems()) {
            View view = this.f22114w;
            u uVar = new u(this.f22108q, this.f22103l, view, subMenuC1873C, this.f22106o);
            v vVar = this.f22115x;
            uVar.f22253h = vVar;
            s sVar = uVar.f22254i;
            if (sVar != null) {
                sVar.g(vVar);
            }
            boolean w5 = s.w(subMenuC1873C);
            uVar.g = w5;
            s sVar2 = uVar.f22254i;
            if (sVar2 != null) {
                sVar2.q(w5);
            }
            uVar.f22255j = this.f22112u;
            this.f22112u = null;
            this.f22104m.c(false);
            C1929n0 c1929n0 = this.f22109r;
            int i6 = c1929n0.f22570p;
            int m5 = c1929n0.m();
            int i7 = this.f22101C;
            View view2 = this.f22113v;
            WeakHashMap weakHashMap = S.f2213a;
            if ((Gravity.getAbsoluteGravity(i7, view2.getLayoutDirection()) & 7) == 5) {
                i6 += this.f22113v.getWidth();
            }
            if (!uVar.b()) {
                if (uVar.e != null) {
                    uVar.d(i6, m5, true, true);
                }
            }
            v vVar2 = this.f22115x;
            if (vVar2 != null) {
                vVar2.q(subMenuC1873C);
            }
            return true;
        }
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f22117z = true;
        this.f22104m.c(true);
        ViewTreeObserver viewTreeObserver = this.f22116y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f22116y = this.f22114w.getViewTreeObserver();
            }
            this.f22116y.removeGlobalOnLayoutListener(this.f22110s);
            this.f22116y = null;
        }
        this.f22114w.removeOnAttachStateChangeListener(this.f22111t);
        t tVar = this.f22112u;
        if (tVar != null) {
            tVar.onDismiss();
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
        this.f22113v = view;
    }

    @Override // l.s
    public final void q(boolean z5) {
        this.f22105n.f22176m = z5;
    }

    @Override // l.s
    public final void r(int i6) {
        this.f22101C = i6;
    }

    @Override // l.s
    public final void s(int i6) {
        this.f22109r.f22570p = i6;
    }

    @Override // l.s
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f22112u = (t) onDismissListener;
    }

    @Override // l.s
    public final void u(boolean z5) {
        this.f22102D = z5;
    }

    @Override // l.s
    public final void v(int i6) {
        this.f22109r.h(i6);
    }

    @Override // l.w
    public final void b(Parcelable parcelable) {
    }

    @Override // l.s
    public final void n(MenuC1884k menuC1884k) {
    }
}
