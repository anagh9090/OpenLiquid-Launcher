package l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.google.android.gms.internal.ads.Up;

/* renamed from: l.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class SubMenuC1873C extends MenuC1884k implements SubMenu {

    /* renamed from: J, reason: collision with root package name */
    public final MenuC1884k f22118J;

    /* renamed from: K, reason: collision with root package name */
    public final m f22119K;

    public SubMenuC1873C(Context context, MenuC1884k menuC1884k, m mVar) {
        super(context);
        this.f22118J = menuC1884k;
        this.f22119K = mVar;
    }

    @Override // l.MenuC1884k
    public final boolean d(m mVar) {
        return this.f22118J.d(mVar);
    }

    @Override // l.MenuC1884k
    public final boolean e(MenuC1884k menuC1884k, MenuItem menuItem) {
        if (!super.e(menuC1884k, menuItem) && !this.f22118J.e(menuC1884k, menuItem)) {
            return false;
        }
        return true;
    }

    @Override // l.MenuC1884k
    public final boolean f(m mVar) {
        return this.f22118J.f(mVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f22119K;
    }

    @Override // l.MenuC1884k
    public final String j() {
        int i6;
        m mVar = this.f22119K;
        if (mVar != null) {
            i6 = mVar.f22221k;
        } else {
            i6 = 0;
        }
        if (i6 == 0) {
            return null;
        }
        return Up.j(i6, "android:menu:actionviewstates:");
    }

    @Override // l.MenuC1884k
    public final MenuC1884k k() {
        return this.f22118J.k();
    }

    @Override // l.MenuC1884k
    public final boolean m() {
        return this.f22118J.m();
    }

    @Override // l.MenuC1884k
    public final boolean n() {
        return this.f22118J.n();
    }

    @Override // l.MenuC1884k
    public final boolean o() {
        return this.f22118J.o();
    }

    @Override // l.MenuC1884k, android.view.Menu
    public final void setGroupDividerEnabled(boolean z5) {
        this.f22118J.setGroupDividerEnabled(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f22119K.setIcon(drawable);
        return this;
    }

    @Override // l.MenuC1884k, android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f22118J.setQwertyMode(z5);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i6) {
        u(0, null, i6, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i6) {
        u(i6, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i6) {
        this.f22119K.setIcon(i6);
        return this;
    }
}
