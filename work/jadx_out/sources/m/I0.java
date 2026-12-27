package m;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import k.InterfaceC1846b;
import l.MenuC1884k;
import l.SubMenuC1873C;

/* loaded from: classes.dex */
public final class I0 implements l.w {

    /* renamed from: k, reason: collision with root package name */
    public MenuC1884k f22388k;

    /* renamed from: l, reason: collision with root package name */
    public l.m f22389l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Toolbar f22390m;

    public I0(Toolbar toolbar) {
        this.f22390m = toolbar;
    }

    @Override // l.w
    public final void d() {
        if (this.f22389l != null) {
            MenuC1884k menuC1884k = this.f22388k;
            if (menuC1884k != null) {
                int size = menuC1884k.f22194p.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (this.f22388k.getItem(i6) == this.f22389l) {
                        return;
                    }
                }
            }
            m(this.f22389l);
        }
    }

    @Override // l.w
    public final int getId() {
        return 0;
    }

    @Override // l.w
    public final boolean h(l.m mVar) {
        Toolbar toolbar = this.f22390m;
        toolbar.c();
        ViewParent parent = toolbar.f5279r.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f5279r);
            }
            toolbar.addView(toolbar.f5279r);
        }
        View actionView = mVar.getActionView();
        toolbar.f5280s = actionView;
        this.f22389l = mVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f5280s);
            }
            J0 h6 = Toolbar.h();
            h6.f22396a = (toolbar.f5285x & 112) | 8388611;
            h6.f22397b = 2;
            toolbar.f5280s.setLayoutParams(h6);
            toolbar.addView(toolbar.f5280s);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((J0) childAt.getLayoutParams()).f22397b != 2 && childAt != toolbar.f5272k) {
                toolbar.removeViewAt(childCount);
                toolbar.f5262O.add(childAt);
            }
        }
        toolbar.requestLayout();
        mVar.f22220M = true;
        mVar.f22234x.p(false);
        KeyEvent.Callback callback = toolbar.f5280s;
        if (callback instanceof InterfaceC1846b) {
            ((InterfaceC1846b) callback).a();
        }
        return true;
    }

    @Override // l.w
    public final void i(Context context, MenuC1884k menuC1884k) {
        l.m mVar;
        MenuC1884k menuC1884k2 = this.f22388k;
        if (menuC1884k2 != null && (mVar = this.f22389l) != null) {
            menuC1884k2.d(mVar);
        }
        this.f22388k = menuC1884k;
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
        return false;
    }

    @Override // l.w
    public final boolean m(l.m mVar) {
        Toolbar toolbar = this.f22390m;
        KeyEvent.Callback callback = toolbar.f5280s;
        if (callback instanceof InterfaceC1846b) {
            ((InterfaceC1846b) callback).d();
        }
        toolbar.removeView(toolbar.f5280s);
        toolbar.removeView(toolbar.f5279r);
        toolbar.f5280s = null;
        ArrayList arrayList = toolbar.f5262O;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f22389l = null;
        toolbar.requestLayout();
        mVar.f22220M = false;
        mVar.f22234x.p(false);
        return true;
    }

    @Override // l.w
    public final void b(Parcelable parcelable) {
    }

    @Override // l.w
    public final void e(MenuC1884k menuC1884k, boolean z5) {
    }
}
