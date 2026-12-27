package l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.fragment.app.AbstractC0189f;
import r.C2044j;

/* loaded from: classes.dex */
public class z extends AbstractC0189f implements Menu {

    /* renamed from: m, reason: collision with root package name */
    public final MenuC1884k f22257m;

    public z(Context context, MenuC1884k menuC1884k) {
        super(context);
        if (menuC1884k != null) {
            this.f22257m = menuC1884k;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return d(this.f22257m.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2;
        if (menuItemArr != null) {
            menuItemArr2 = new MenuItem[menuItemArr.length];
        } else {
            menuItemArr2 = null;
        }
        MenuItem[] menuItemArr3 = menuItemArr2;
        int addIntentOptions = this.f22257m.addIntentOptions(i6, i7, i8, componentName, intentArr, intent, i9, menuItemArr3);
        if (menuItemArr3 != null) {
            int length = menuItemArr3.length;
            for (int i10 = 0; i10 < length; i10++) {
                menuItemArr[i10] = d(menuItemArr3[i10]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f22257m.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C2044j c2044j = (C2044j) this.f6136l;
        if (c2044j != null) {
            c2044j.clear();
        }
        this.f22257m.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f22257m.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i6) {
        return d(this.f22257m.findItem(i6));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i6) {
        return d(this.f22257m.getItem(i6));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f22257m.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return this.f22257m.isShortcutKey(i6, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i6, int i7) {
        return this.f22257m.performIdentifierAction(i6, i7);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        return this.f22257m.performShortcut(i6, keyEvent, i7);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i6) {
        if (((C2044j) this.f6136l) != null) {
            int i7 = 0;
            while (true) {
                C2044j c2044j = (C2044j) this.f6136l;
                if (i7 >= c2044j.f23575m) {
                    break;
                }
                if (((J.a) c2044j.f(i7)).getGroupId() == i6) {
                    ((C2044j) this.f6136l).h(i7);
                    i7--;
                }
                i7++;
            }
        }
        this.f22257m.removeGroup(i6);
    }

    @Override // android.view.Menu
    public final void removeItem(int i6) {
        if (((C2044j) this.f6136l) != null) {
            int i7 = 0;
            while (true) {
                C2044j c2044j = (C2044j) this.f6136l;
                if (i7 >= c2044j.f23575m) {
                    break;
                }
                if (((J.a) c2044j.f(i7)).getItemId() == i6) {
                    ((C2044j) this.f6136l).h(i7);
                    break;
                }
                i7++;
            }
        }
        this.f22257m.removeItem(i6);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i6, boolean z5, boolean z6) {
        this.f22257m.setGroupCheckable(i6, z5, z6);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i6, boolean z5) {
        this.f22257m.setGroupEnabled(i6, z5);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i6, boolean z5) {
        this.f22257m.setGroupVisible(i6, z5);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z5) {
        this.f22257m.setQwertyMode(z5);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f22257m.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6) {
        return this.f22257m.addSubMenu(i6);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6) {
        return d(this.f22257m.add(i6));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        return this.f22257m.addSubMenu(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return d(this.f22257m.a(i6, i7, i8, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return this.f22257m.addSubMenu(i6, i7, i8, i9);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, int i9) {
        return d(this.f22257m.add(i6, i7, i8, i9));
    }
}
