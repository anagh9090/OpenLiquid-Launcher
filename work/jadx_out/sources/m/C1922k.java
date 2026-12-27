package m;

import O.AbstractC0070c;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import l.MenuC1884k;
import l.SubMenuC1873C;

/* renamed from: m.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1922k implements l.w {

    /* renamed from: A, reason: collision with root package name */
    public int f22528A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f22529B;

    /* renamed from: D, reason: collision with root package name */
    public C1912f f22531D;

    /* renamed from: E, reason: collision with root package name */
    public C1912f f22532E;

    /* renamed from: F, reason: collision with root package name */
    public RunnableC1916h f22533F;

    /* renamed from: G, reason: collision with root package name */
    public C1914g f22534G;

    /* renamed from: I, reason: collision with root package name */
    public int f22536I;

    /* renamed from: k, reason: collision with root package name */
    public final Context f22537k;

    /* renamed from: l, reason: collision with root package name */
    public Context f22538l;

    /* renamed from: m, reason: collision with root package name */
    public MenuC1884k f22539m;

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f22540n;

    /* renamed from: o, reason: collision with root package name */
    public l.v f22541o;

    /* renamed from: r, reason: collision with root package name */
    public l.y f22544r;

    /* renamed from: s, reason: collision with root package name */
    public int f22545s;

    /* renamed from: t, reason: collision with root package name */
    public C1918i f22546t;

    /* renamed from: u, reason: collision with root package name */
    public Drawable f22547u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f22548v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f22549w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f22550x;

    /* renamed from: y, reason: collision with root package name */
    public int f22551y;

    /* renamed from: z, reason: collision with root package name */
    public int f22552z;

    /* renamed from: p, reason: collision with root package name */
    public final int f22542p = R.layout.abc_action_menu_layout;

    /* renamed from: q, reason: collision with root package name */
    public final int f22543q = R.layout.abc_action_menu_item_layout;

    /* renamed from: C, reason: collision with root package name */
    public final SparseBooleanArray f22530C = new SparseBooleanArray();

    /* renamed from: H, reason: collision with root package name */
    public final androidx.media.j f22535H = new androidx.media.j(13, this);

    public C1922k(Context context) {
        this.f22537k = context;
        this.f22540n = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [l.x] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View a(l.m mVar, View view, ViewGroup viewGroup) {
        ActionMenuItemView actionMenuItemView;
        View actionView = mVar.getActionView();
        int i6 = 0;
        if (actionView == null || mVar.e()) {
            if (view instanceof l.x) {
                actionMenuItemView = (l.x) view;
            } else {
                actionMenuItemView = (l.x) this.f22540n.inflate(this.f22543q, viewGroup, false);
            }
            actionMenuItemView.e(mVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f22544r);
            if (this.f22534G == null) {
                this.f22534G = new C1914g(this);
            }
            actionMenuItemView2.setPopupCallback(this.f22534G);
            actionView = actionMenuItemView;
        }
        if (mVar.f22220M) {
            i6 = 8;
        }
        actionView.setVisibility(i6);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1926m)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    @Override // l.w
    public final void b(Parcelable parcelable) {
        int i6;
        MenuItem findItem;
        if ((parcelable instanceof C1920j) && (i6 = ((C1920j) parcelable).f22526k) > 0 && (findItem = this.f22539m.findItem(i6)) != null) {
            l((SubMenuC1873C) findItem.getSubMenu());
        }
    }

    public final boolean c() {
        Object obj;
        RunnableC1916h runnableC1916h = this.f22533F;
        if (runnableC1916h != null && (obj = this.f22544r) != null) {
            ((View) obj).removeCallbacks(runnableC1916h);
            this.f22533F = null;
            return true;
        }
        C1912f c1912f = this.f22531D;
        if (c1912f != null) {
            if (c1912f.b()) {
                c1912f.f22254i.dismiss();
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.w
    public final void d() {
        int i6;
        l.m mVar;
        ViewGroup viewGroup = (ViewGroup) this.f22544r;
        ArrayList arrayList = null;
        boolean z5 = false;
        if (viewGroup != null) {
            MenuC1884k menuC1884k = this.f22539m;
            if (menuC1884k != null) {
                menuC1884k.i();
                ArrayList l2 = this.f22539m.l();
                int size = l2.size();
                i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    l.m mVar2 = (l.m) l2.get(i7);
                    if ((mVar2.f22215H & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i6);
                        if (childAt instanceof l.x) {
                            mVar = ((l.x) childAt).getItemData();
                        } else {
                            mVar = null;
                        }
                        View a6 = a(mVar2, childAt, viewGroup);
                        if (mVar2 != mVar) {
                            a6.setPressed(false);
                            a6.jumpDrawablesToCurrentState();
                        }
                        if (a6 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a6.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a6);
                            }
                            ((ViewGroup) this.f22544r).addView(a6, i6);
                        }
                        i6++;
                    }
                }
            } else {
                i6 = 0;
            }
            while (i6 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i6) == this.f22546t) {
                    i6++;
                } else {
                    viewGroup.removeViewAt(i6);
                }
            }
        }
        ((View) this.f22544r).requestLayout();
        MenuC1884k menuC1884k2 = this.f22539m;
        if (menuC1884k2 != null) {
            menuC1884k2.i();
            ArrayList arrayList2 = menuC1884k2.f22197s;
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                AbstractC0070c abstractC0070c = ((l.m) arrayList2.get(i8)).f22218K;
                if (abstractC0070c != null) {
                    abstractC0070c.f2242a = this;
                }
            }
        }
        MenuC1884k menuC1884k3 = this.f22539m;
        if (menuC1884k3 != null) {
            menuC1884k3.i();
            arrayList = menuC1884k3.f22198t;
        }
        if (this.f22549w && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z5 = !((l.m) arrayList.get(0)).f22220M;
            } else if (size3 > 0) {
                z5 = true;
            }
        }
        if (z5) {
            if (this.f22546t == null) {
                this.f22546t = new C1918i(this, this.f22537k);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f22546t.getParent();
            if (viewGroup3 != this.f22544r) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f22546t);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f22544r;
                C1918i c1918i = this.f22546t;
                actionMenuView.getClass();
                C1926m l5 = ActionMenuView.l();
                l5.f22581a = true;
                actionMenuView.addView(c1918i, l5);
            }
        } else {
            C1918i c1918i2 = this.f22546t;
            if (c1918i2 != null) {
                Object parent = c1918i2.getParent();
                Object obj = this.f22544r;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f22546t);
                }
            }
        }
        ((ActionMenuView) this.f22544r).setOverflowReserved(this.f22549w);
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
        c();
        C1912f c1912f = this.f22532E;
        if (c1912f != null && c1912f.b()) {
            c1912f.f22254i.dismiss();
        }
        l.v vVar = this.f22541o;
        if (vVar != null) {
            vVar.e(menuC1884k, z5);
        }
    }

    public final boolean f() {
        C1912f c1912f = this.f22531D;
        if (c1912f != null && c1912f.b()) {
            return true;
        }
        return false;
    }

    @Override // l.w
    public final void g(l.v vVar) {
        throw null;
    }

    @Override // l.w
    public final int getId() {
        return this.f22545s;
    }

    @Override // l.w
    public final boolean h(l.m mVar) {
        return false;
    }

    @Override // l.w
    public final void i(Context context, MenuC1884k menuC1884k) {
        this.f22538l = context;
        LayoutInflater.from(context);
        this.f22539m = menuC1884k;
        Resources resources = context.getResources();
        if (!this.f22550x) {
            this.f22549w = true;
        }
        int i6 = 2;
        this.f22551y = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i7 <= 600 && ((i7 <= 960 || i8 <= 720) && (i7 <= 720 || i8 <= 960))) {
            if (i7 < 500 && ((i7 <= 640 || i8 <= 480) && (i7 <= 480 || i8 <= 640))) {
                if (i7 >= 360) {
                    i6 = 3;
                }
            } else {
                i6 = 4;
            }
        } else {
            i6 = 5;
        }
        this.f22528A = i6;
        int i9 = this.f22551y;
        if (this.f22549w) {
            if (this.f22546t == null) {
                C1918i c1918i = new C1918i(this, this.f22537k);
                this.f22546t = c1918i;
                if (this.f22548v) {
                    c1918i.setImageDrawable(this.f22547u);
                    this.f22547u = null;
                    this.f22548v = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f22546t.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i9 -= this.f22546t.getMeasuredWidth();
        } else {
            this.f22546t = null;
        }
        this.f22552z = i9;
        float f6 = resources.getDisplayMetrics().density;
    }

    @Override // l.w
    public final boolean j() {
        ArrayList arrayList;
        int i6;
        int i7;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        C1922k c1922k = this;
        MenuC1884k menuC1884k = c1922k.f22539m;
        if (menuC1884k != null) {
            arrayList = menuC1884k.l();
            i6 = arrayList.size();
        } else {
            arrayList = null;
            i6 = 0;
        }
        int i8 = c1922k.f22528A;
        int i9 = c1922k.f22552z;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1922k.f22544r;
        int i10 = 0;
        boolean z9 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i7 = 2;
            z5 = true;
            if (i10 >= i6) {
                break;
            }
            l.m mVar = (l.m) arrayList.get(i10);
            int i13 = mVar.f22216I;
            if ((i13 & 2) == 2) {
                i11++;
            } else if ((i13 & 1) == 1) {
                i12++;
            } else {
                z9 = true;
            }
            if (c1922k.f22529B && mVar.f22220M) {
                i8 = 0;
            }
            i10++;
        }
        if (c1922k.f22549w && (z9 || i12 + i11 > i8)) {
            i8--;
        }
        int i14 = i8 - i11;
        SparseBooleanArray sparseBooleanArray = c1922k.f22530C;
        sparseBooleanArray.clear();
        int i15 = 0;
        int i16 = 0;
        while (i15 < i6) {
            l.m mVar2 = (l.m) arrayList.get(i15);
            int i17 = mVar2.f22216I;
            if ((i17 & 2) == i7) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i18 = mVar2.f22222l;
            if (z6) {
                View a6 = c1922k.a(mVar2, null, viewGroup);
                a6.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a6.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                if (i18 != 0) {
                    sparseBooleanArray.put(i18, z5);
                }
                mVar2.g(z5);
            } else if ((i17 & 1) == z5) {
                boolean z10 = sparseBooleanArray.get(i18);
                if ((i14 > 0 || z10) && i9 > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    View a7 = c1922k.a(mVar2, null, viewGroup);
                    a7.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a7.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    if (i9 + i16 > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z7 &= z8;
                }
                if (z7 && i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                } else if (z10) {
                    sparseBooleanArray.put(i18, false);
                    for (int i19 = 0; i19 < i15; i19++) {
                        l.m mVar3 = (l.m) arrayList.get(i19);
                        if (mVar3.f22222l == i18) {
                            if ((mVar3.f22215H & 32) == 32) {
                                i14++;
                            }
                            mVar3.g(false);
                        }
                    }
                }
                if (z7) {
                    i14--;
                }
                mVar2.g(z7);
            } else {
                mVar2.g(false);
                i15++;
                i7 = 2;
                c1922k = this;
                z5 = true;
            }
            i15++;
            i7 = 2;
            c1922k = this;
            z5 = true;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Parcelable, m.j, java.lang.Object] */
    @Override // l.w
    public final Parcelable k() {
        ?? obj = new Object();
        obj.f22526k = this.f22536I;
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.w
    public final boolean l(SubMenuC1873C subMenuC1873C) {
        boolean z5;
        if (subMenuC1873C.hasVisibleItems()) {
            SubMenuC1873C subMenuC1873C2 = subMenuC1873C;
            while (true) {
                MenuC1884k menuC1884k = subMenuC1873C2.f22118J;
                if (menuC1884k == this.f22539m) {
                    break;
                }
                subMenuC1873C2 = (SubMenuC1873C) menuC1884k;
            }
            ViewGroup viewGroup = (ViewGroup) this.f22544r;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i6);
                    if ((childAt instanceof l.x) && ((l.x) childAt).getItemData() == subMenuC1873C2.f22119K) {
                        view = childAt;
                        break;
                    }
                    i6++;
                }
            }
            if (view != null) {
                this.f22536I = subMenuC1873C.f22119K.f22221k;
                int size = subMenuC1873C.f22194p.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size) {
                        MenuItem item = subMenuC1873C.getItem(i7);
                        if (item.isVisible() && item.getIcon() != null) {
                            z5 = true;
                            break;
                        }
                        i7++;
                    } else {
                        z5 = false;
                        break;
                    }
                }
                C1912f c1912f = new C1912f(this, this.f22538l, subMenuC1873C, view);
                this.f22532E = c1912f;
                c1912f.g = z5;
                l.s sVar = c1912f.f22254i;
                if (sVar != null) {
                    sVar.q(z5);
                }
                C1912f c1912f2 = this.f22532E;
                if (!c1912f2.b()) {
                    if (c1912f2.e != null) {
                        c1912f2.d(0, 0, false, false);
                    } else {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                }
                l.v vVar = this.f22541o;
                if (vVar != null) {
                    vVar.q(subMenuC1873C);
                }
                return true;
            }
        }
        return false;
    }

    @Override // l.w
    public final boolean m(l.m mVar) {
        return false;
    }

    public final boolean n() {
        MenuC1884k menuC1884k;
        if (this.f22549w && !f() && (menuC1884k = this.f22539m) != null && this.f22544r != null && this.f22533F == null) {
            menuC1884k.i();
            if (!menuC1884k.f22198t.isEmpty()) {
                RunnableC1916h runnableC1916h = new RunnableC1916h(this, new C1912f(this, this.f22538l, this.f22539m, this.f22546t));
                this.f22533F = runnableC1916h;
                ((View) this.f22544r).post(runnableC1916h);
                return true;
            }
            return false;
        }
        return false;
    }
}
