package I2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import l.MenuC1884k;
import l.SubMenuC1873C;

/* loaded from: classes.dex */
public final class t implements l.w {

    /* renamed from: A, reason: collision with root package name */
    public int f1635A;

    /* renamed from: B, reason: collision with root package name */
    public int f1636B;

    /* renamed from: C, reason: collision with root package name */
    public int f1637C;

    /* renamed from: D, reason: collision with root package name */
    public int f1638D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f1639E;

    /* renamed from: G, reason: collision with root package name */
    public int f1641G;

    /* renamed from: H, reason: collision with root package name */
    public int f1642H;

    /* renamed from: I, reason: collision with root package name */
    public int f1643I;

    /* renamed from: k, reason: collision with root package name */
    public NavigationMenuView f1646k;

    /* renamed from: l, reason: collision with root package name */
    public LinearLayout f1647l;

    /* renamed from: m, reason: collision with root package name */
    public MenuC1884k f1648m;

    /* renamed from: n, reason: collision with root package name */
    public int f1649n;

    /* renamed from: o, reason: collision with root package name */
    public l f1650o;

    /* renamed from: p, reason: collision with root package name */
    public LayoutInflater f1651p;

    /* renamed from: r, reason: collision with root package name */
    public ColorStateList f1653r;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f1655t;

    /* renamed from: u, reason: collision with root package name */
    public ColorStateList f1656u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f1657v;

    /* renamed from: w, reason: collision with root package name */
    public RippleDrawable f1658w;

    /* renamed from: x, reason: collision with root package name */
    public int f1659x;

    /* renamed from: y, reason: collision with root package name */
    public int f1660y;

    /* renamed from: z, reason: collision with root package name */
    public int f1661z;

    /* renamed from: q, reason: collision with root package name */
    public int f1652q = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f1654s = 0;

    /* renamed from: F, reason: collision with root package name */
    public boolean f1640F = true;

    /* renamed from: J, reason: collision with root package name */
    public int f1644J = -1;

    /* renamed from: K, reason: collision with root package name */
    public final j f1645K = new j(this);

    @Override // l.w
    public final void b(Parcelable parcelable) {
        l.m mVar;
        View actionView;
        v vVar;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f1646k.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                l lVar = this.f1650o;
                lVar.getClass();
                int i6 = bundle2.getInt("android:menu:checked", 0);
                ArrayList arrayList = lVar.f1626n;
                if (i6 != 0) {
                    lVar.f1628p = true;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size) {
                            break;
                        }
                        n nVar = (n) arrayList.get(i7);
                        if (nVar instanceof p) {
                            l.m mVar2 = ((p) nVar).f1632a;
                            if (mVar2.f22221k == i6) {
                                lVar.t(mVar2);
                                break;
                            }
                        }
                        i7++;
                    }
                    lVar.f1628p = false;
                    lVar.s();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        n nVar2 = (n) arrayList.get(i8);
                        if ((nVar2 instanceof p) && (actionView = (mVar = ((p) nVar2).f1632a).getActionView()) != null && (vVar = (v) sparseParcelableArray2.get(mVar.f22221k)) != null) {
                            actionView.restoreHierarchyState(vVar);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f1647l.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // l.w
    public final void d() {
        l lVar = this.f1650o;
        if (lVar != null) {
            lVar.s();
            lVar.f();
        }
    }

    @Override // l.w
    public final int getId() {
        return this.f1649n;
    }

    @Override // l.w
    public final boolean h(l.m mVar) {
        return false;
    }

    @Override // l.w
    public final void i(Context context, MenuC1884k menuC1884k) {
        this.f1651p = LayoutInflater.from(context);
        this.f1648m = menuC1884k;
        this.f1643I = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // l.w
    public final boolean j() {
        return false;
    }

    @Override // l.w
    public final Parcelable k() {
        View view;
        Bundle bundle = new Bundle();
        if (this.f1646k != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f1646k.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        l lVar = this.f1650o;
        if (lVar != null) {
            lVar.getClass();
            Bundle bundle2 = new Bundle();
            l.m mVar = lVar.f1627o;
            if (mVar != null) {
                bundle2.putInt("android:menu:checked", mVar.f22221k);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList arrayList = lVar.f1626n;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                n nVar = (n) arrayList.get(i6);
                if (nVar instanceof p) {
                    l.m mVar2 = ((p) nVar).f1632a;
                    if (mVar2 != null) {
                        view = mVar2.getActionView();
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
                        view.saveHierarchyState(sparseArray3);
                        sparseArray2.put(mVar2.f22221k, sparseArray3);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f1647l != null) {
            SparseArray<Parcelable> sparseArray4 = new SparseArray<>();
            this.f1647l.saveHierarchyState(sparseArray4);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray4);
        }
        return bundle;
    }

    @Override // l.w
    public final boolean l(SubMenuC1873C subMenuC1873C) {
        return false;
    }

    @Override // l.w
    public final boolean m(l.m mVar) {
        return false;
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
    }
}
