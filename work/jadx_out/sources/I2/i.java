package I2;

import android.view.SubMenu;
import l.MenuC1884k;
import l.SubMenuC1873C;

/* loaded from: classes.dex */
public final class i extends MenuC1884k {
    @Override // l.MenuC1884k, android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        l.m a6 = a(i6, i7, i8, charSequence);
        SubMenuC1873C subMenuC1873C = new SubMenuC1873C(this.f22189k, this, a6);
        a6.f22235y = subMenuC1873C;
        subMenuC1873C.setHeaderTitle(a6.f22225o);
        return subMenuC1873C;
    }
}
