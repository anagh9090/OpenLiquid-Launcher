package l;

import O.AbstractC0070c;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m implements J.a {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f22208A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f22209B;

    /* renamed from: I, reason: collision with root package name */
    public int f22216I;

    /* renamed from: J, reason: collision with root package name */
    public View f22217J;

    /* renamed from: K, reason: collision with root package name */
    public AbstractC0070c f22218K;

    /* renamed from: L, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f22219L;

    /* renamed from: k, reason: collision with root package name */
    public final int f22221k;

    /* renamed from: l, reason: collision with root package name */
    public final int f22222l;

    /* renamed from: m, reason: collision with root package name */
    public final int f22223m;

    /* renamed from: n, reason: collision with root package name */
    public final int f22224n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f22225o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f22226p;

    /* renamed from: q, reason: collision with root package name */
    public Intent f22227q;

    /* renamed from: r, reason: collision with root package name */
    public char f22228r;

    /* renamed from: t, reason: collision with root package name */
    public char f22230t;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f22232v;

    /* renamed from: x, reason: collision with root package name */
    public final MenuC1884k f22234x;

    /* renamed from: y, reason: collision with root package name */
    public SubMenuC1873C f22235y;

    /* renamed from: z, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f22236z;

    /* renamed from: s, reason: collision with root package name */
    public int f22229s = 4096;

    /* renamed from: u, reason: collision with root package name */
    public int f22231u = 4096;

    /* renamed from: w, reason: collision with root package name */
    public int f22233w = 0;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f22210C = null;

    /* renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f22211D = null;

    /* renamed from: E, reason: collision with root package name */
    public boolean f22212E = false;

    /* renamed from: F, reason: collision with root package name */
    public boolean f22213F = false;

    /* renamed from: G, reason: collision with root package name */
    public boolean f22214G = false;

    /* renamed from: H, reason: collision with root package name */
    public int f22215H = 16;

    /* renamed from: M, reason: collision with root package name */
    public boolean f22220M = false;

    public m(MenuC1884k menuC1884k, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f22234x = menuC1884k;
        this.f22221k = i7;
        this.f22222l = i6;
        this.f22223m = i8;
        this.f22224n = i9;
        this.f22225o = charSequence;
        this.f22216I = i10;
    }

    public static void c(int i6, int i7, String str, StringBuilder sb) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    @Override // J.a
    public final AbstractC0070c a() {
        return this.f22218K;
    }

    @Override // J.a
    public final J.a b(AbstractC0070c abstractC0070c) {
        AbstractC0070c abstractC0070c2 = this.f22218K;
        if (abstractC0070c2 != null) {
            abstractC0070c2.f2242a = null;
        }
        this.f22217J = null;
        this.f22218K = abstractC0070c;
        this.f22234x.p(true);
        AbstractC0070c abstractC0070c3 = this.f22218K;
        if (abstractC0070c3 != null) {
            abstractC0070c3.h(new androidx.media.j(12, this));
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f22216I & 8) == 0) {
            return false;
        }
        if (this.f22217J == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f22219L;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f22234x.d(this);
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f22214G && (this.f22212E || this.f22213F)) {
            drawable = android.support.v4.media.session.i.R(drawable).mutate();
            if (this.f22212E) {
                drawable.setTintList(this.f22210C);
            }
            if (this.f22213F) {
                drawable.setTintMode(this.f22211D);
            }
            this.f22214G = false;
        }
        return drawable;
    }

    public final boolean e() {
        AbstractC0070c abstractC0070c;
        if ((this.f22216I & 8) != 0) {
            if (this.f22217J == null && (abstractC0070c = this.f22218K) != null) {
                this.f22217J = abstractC0070c.d(this);
            }
            if (this.f22217J != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (e()) {
            MenuItem.OnActionExpandListener onActionExpandListener = this.f22219L;
            if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
                return false;
            }
            return this.f22234x.f(this);
        }
        return false;
    }

    public final void f(boolean z5) {
        int i6;
        int i7 = this.f22215H & (-5);
        if (z5) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        this.f22215H = i6 | i7;
    }

    public final void g(boolean z5) {
        if (z5) {
            this.f22215H |= 32;
        } else {
            this.f22215H &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f22217J;
        if (view != null) {
            return view;
        }
        AbstractC0070c abstractC0070c = this.f22218K;
        if (abstractC0070c != null) {
            View d6 = abstractC0070c.d(this);
            this.f22217J = d6;
            return d6;
        }
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f22231u;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f22230t;
    }

    @Override // J.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f22208A;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f22222l;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f22232v;
        if (drawable != null) {
            return d(drawable);
        }
        int i6 = this.f22233w;
        if (i6 != 0) {
            Drawable q5 = c2.a.q(this.f22234x.f22189k, i6);
            this.f22233w = 0;
            this.f22232v = q5;
            return d(q5);
        }
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f22210C;
    }

    @Override // J.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f22211D;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f22227q;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f22221k;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f22229s;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f22228r;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f22223m;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f22235y;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f22225o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f22226p;
        if (charSequence == null) {
            return this.f22225o;
        }
        return charSequence;
    }

    @Override // J.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f22209B;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.f22235y != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f22220M;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f22215H & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f22215H & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f22215H & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        AbstractC0070c abstractC0070c = this.f22218K;
        if (abstractC0070c != null && abstractC0070c.g()) {
            if ((this.f22215H & 8) == 0 && this.f22218K.b()) {
                return true;
            }
            return false;
        }
        if ((this.f22215H & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i6;
        this.f22217J = view;
        this.f22218K = null;
        if (view != null && view.getId() == -1 && (i6 = this.f22221k) > 0) {
            view.setId(i6);
        }
        MenuC1884k menuC1884k = this.f22234x;
        menuC1884k.f22199u = true;
        menuC1884k.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.f22230t == c6) {
            return this;
        }
        this.f22230t = Character.toLowerCase(c6);
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        int i6 = this.f22215H;
        int i7 = (z5 ? 1 : 0) | (i6 & (-2));
        this.f22215H = i7;
        if (i6 != i7) {
            this.f22234x.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        boolean z6;
        int i6;
        int i7 = this.f22215H;
        int i8 = 2;
        if ((i7 & 4) != 0) {
            MenuC1884k menuC1884k = this.f22234x;
            menuC1884k.getClass();
            ArrayList arrayList = menuC1884k.f22194p;
            int size = arrayList.size();
            menuC1884k.w();
            for (int i9 = 0; i9 < size; i9++) {
                m mVar = (m) arrayList.get(i9);
                if (mVar.f22222l == this.f22222l && (mVar.f22215H & 4) != 0 && mVar.isCheckable()) {
                    if (mVar == this) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    int i10 = mVar.f22215H;
                    int i11 = i10 & (-3);
                    if (z6) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i12 = i6 | i11;
                    mVar.f22215H = i12;
                    if (i10 != i12) {
                        mVar.f22234x.p(false);
                    }
                }
            }
            menuC1884k.v();
            return this;
        }
        int i13 = i7 & (-3);
        if (!z5) {
            i8 = 0;
        }
        int i14 = i13 | i8;
        this.f22215H = i14;
        if (i7 != i14) {
            this.f22234x.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        if (z5) {
            this.f22215H |= 16;
        } else {
            this.f22215H &= -17;
        }
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f22233w = 0;
        this.f22232v = drawable;
        this.f22214G = true;
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f22210C = colorStateList;
        this.f22212E = true;
        this.f22214G = true;
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f22211D = mode;
        this.f22213F = true;
        this.f22214G = true;
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f22227q = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f22228r == c6) {
            return this;
        }
        this.f22228r = c6;
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f22219L = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f22236z = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f22228r = c6;
        this.f22230t = Character.toLowerCase(c7);
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f22216I = i6;
        MenuC1884k menuC1884k = this.f22234x;
        menuC1884k.f22199u = true;
        menuC1884k.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f22225o = charSequence;
        this.f22234x.p(false);
        SubMenuC1873C subMenuC1873C = this.f22235y;
        if (subMenuC1873C != null) {
            subMenuC1873C.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f22226p = charSequence;
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i6;
        int i7 = this.f22215H;
        int i8 = i7 & (-9);
        if (z5) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        int i9 = i6 | i8;
        this.f22215H = i9;
        if (i7 != i9) {
            MenuC1884k menuC1884k = this.f22234x;
            menuC1884k.f22196r = true;
            menuC1884k.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f22225o;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // J.a, android.view.MenuItem
    public final J.a setContentDescription(CharSequence charSequence) {
        this.f22208A = charSequence;
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final J.a setTooltipText(CharSequence charSequence) {
        this.f22209B = charSequence;
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i6) {
        if (this.f22230t == c6 && this.f22231u == i6) {
            return this;
        }
        this.f22230t = Character.toLowerCase(c6);
        this.f22231u = KeyEvent.normalizeMetaState(i6);
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i6) {
        if (this.f22228r == c6 && this.f22229s == i6) {
            return this;
        }
        this.f22228r = c6;
        this.f22229s = KeyEvent.normalizeMetaState(i6);
        this.f22234x.p(false);
        return this;
    }

    @Override // J.a, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f22228r = c6;
        this.f22229s = KeyEvent.normalizeMetaState(i6);
        this.f22230t = Character.toLowerCase(c7);
        this.f22231u = KeyEvent.normalizeMetaState(i7);
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i6) {
        this.f22232v = null;
        this.f22233w = i6;
        this.f22214G = true;
        this.f22234x.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i6) {
        setTitle(this.f22234x.f22189k.getString(i6));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i6) {
        int i7;
        Context context = this.f22234x.f22189k;
        View inflate = LayoutInflater.from(context).inflate(i6, (ViewGroup) new LinearLayout(context), false);
        this.f22217J = inflate;
        this.f22218K = null;
        if (inflate != null && inflate.getId() == -1 && (i7 = this.f22221k) > 0) {
            inflate.setId(i7);
        }
        MenuC1884k menuC1884k = this.f22234x;
        menuC1884k.f22199u = true;
        menuC1884k.p(true);
        return this;
    }
}
