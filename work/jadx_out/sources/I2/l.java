package I2;

import O.S;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.SubMenuC1873C;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class l extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f1626n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public l.m f1627o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1628p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ t f1629q;

    public l(t tVar) {
        this.f1629q = tVar;
        s();
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f1626n.size();
    }

    @Override // r0.AbstractC2049D
    public final long d(int i6) {
        return i6;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        n nVar = (n) this.f1626n.get(i6);
        if (nVar instanceof o) {
            return 2;
        }
        if (nVar instanceof m) {
            return 3;
        }
        if (nVar instanceof p) {
            if (((p) nVar).f1632a.hasSubMenu()) {
                return 1;
            }
            return 0;
        }
        throw new RuntimeException("Unknown item type.");
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        Drawable drawable;
        int e = e(i6);
        ArrayList arrayList = this.f1626n;
        t tVar = this.f1629q;
        View view = ((s) e0Var).f23681k;
        if (e != 0) {
            if (e != 1) {
                if (e == 2) {
                    o oVar = (o) arrayList.get(i6);
                    view.setPadding(tVar.f1636B, oVar.f1630a, tVar.f1637C, oVar.f1631b);
                    return;
                }
                return;
            }
            TextView textView = (TextView) view;
            textView.setText(((p) arrayList.get(i6)).f1632a.f22225o);
            int i7 = tVar.f1652q;
            if (i7 != 0) {
                com.bumptech.glide.d.S(textView, i7);
            }
            textView.setPadding(tVar.f1638D, textView.getPaddingTop(), 0, textView.getPaddingBottom());
            ColorStateList colorStateList = tVar.f1653r;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
                return;
            }
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
        navigationMenuItemView.setIconTintList(tVar.f1656u);
        int i8 = tVar.f1654s;
        if (i8 != 0) {
            navigationMenuItemView.setTextAppearance(i8);
        }
        ColorStateList colorStateList2 = tVar.f1655t;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable2 = tVar.f1657v;
        if (drawable2 != null) {
            drawable = drawable2.getConstantState().newDrawable();
        } else {
            drawable = null;
        }
        WeakHashMap weakHashMap = S.f2213a;
        navigationMenuItemView.setBackground(drawable);
        RippleDrawable rippleDrawable = tVar.f1658w;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        p pVar = (p) arrayList.get(i6);
        navigationMenuItemView.setNeedsEmptyIcon(pVar.f1633b);
        int i9 = tVar.f1659x;
        int i10 = tVar.f1660y;
        navigationMenuItemView.setPadding(i9, i10, i9, i10);
        navigationMenuItemView.setIconPadding(tVar.f1661z);
        if (tVar.f1639E) {
            navigationMenuItemView.setIconSize(tVar.f1635A);
        }
        navigationMenuItemView.setMaxLines(tVar.f1641G);
        navigationMenuItemView.e(pVar.f1632a);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        t tVar = this.f1629q;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        return null;
                    }
                    return new e0(tVar.f1647l);
                }
                return new e0(tVar.f1651p.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
            }
            return new e0(tVar.f1651p.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        LayoutInflater layoutInflater = tVar.f1651p;
        j jVar = tVar.f1645K;
        View inflate = layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false);
        e0 e0Var = new e0(inflate);
        inflate.setOnClickListener(jVar);
        return e0Var;
    }

    @Override // r0.AbstractC2049D
    public final void q(e0 e0Var) {
        s sVar = (s) e0Var;
        if (sVar instanceof r) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) sVar.f23681k;
            FrameLayout frameLayout = navigationMenuItemView.f16272J;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.f16271I.setCompoundDrawables(null, null, null, null);
        }
    }

    public final void s() {
        if (this.f1628p) {
            return;
        }
        this.f1628p = true;
        ArrayList arrayList = this.f1626n;
        arrayList.clear();
        arrayList.add(new Object());
        t tVar = this.f1629q;
        int size = tVar.f1648m.l().size();
        boolean z5 = false;
        int i6 = -1;
        int i7 = 0;
        boolean z6 = false;
        int i8 = 0;
        while (i7 < size) {
            l.m mVar = (l.m) tVar.f1648m.l().get(i7);
            if (mVar.isChecked()) {
                t(mVar);
            }
            if (mVar.isCheckable()) {
                mVar.f(z5);
            }
            if (mVar.hasSubMenu()) {
                SubMenuC1873C subMenuC1873C = mVar.f22235y;
                if (subMenuC1873C.hasVisibleItems()) {
                    if (i7 != 0) {
                        arrayList.add(new o(tVar.f1643I, z5 ? 1 : 0));
                    }
                    arrayList.add(new p(mVar));
                    int size2 = subMenuC1873C.f22194p.size();
                    int i9 = 0;
                    boolean z7 = false;
                    while (i9 < size2) {
                        l.m mVar2 = (l.m) subMenuC1873C.getItem(i9);
                        if (mVar2.isVisible()) {
                            if (!z7 && mVar2.getIcon() != null) {
                                z7 = true;
                            }
                            if (mVar2.isCheckable()) {
                                mVar2.f(z5);
                            }
                            if (mVar.isChecked()) {
                                t(mVar);
                            }
                            arrayList.add(new p(mVar2));
                        }
                        i9++;
                        z5 = false;
                    }
                    if (z7) {
                        int size3 = arrayList.size();
                        for (int size4 = arrayList.size(); size4 < size3; size4++) {
                            ((p) arrayList.get(size4)).f1633b = true;
                        }
                    }
                }
            } else {
                int i10 = mVar.f22222l;
                if (i10 != i6) {
                    i8 = arrayList.size();
                    if (mVar.getIcon() != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i7 != 0) {
                        i8++;
                        int i11 = tVar.f1643I;
                        arrayList.add(new o(i11, i11));
                    }
                } else if (!z6 && mVar.getIcon() != null) {
                    int size5 = arrayList.size();
                    for (int i12 = i8; i12 < size5; i12++) {
                        ((p) arrayList.get(i12)).f1633b = true;
                    }
                    z6 = true;
                    p pVar = new p(mVar);
                    pVar.f1633b = z6;
                    arrayList.add(pVar);
                    i6 = i10;
                }
                p pVar2 = new p(mVar);
                pVar2.f1633b = z6;
                arrayList.add(pVar2);
                i6 = i10;
            }
            i7++;
            z5 = false;
        }
        this.f1628p = false;
    }

    public final void t(l.m mVar) {
        if (this.f1627o != mVar && mVar.isCheckable()) {
            l.m mVar2 = this.f1627o;
            if (mVar2 != null) {
                mVar2.setChecked(false);
            }
            this.f1627o = mVar;
            mVar.setChecked(true);
        }
    }
}
