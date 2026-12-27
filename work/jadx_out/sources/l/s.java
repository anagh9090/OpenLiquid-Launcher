package l;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class s implements InterfaceC1871A, w, AdapterView.OnItemClickListener {

    /* renamed from: k, reason: collision with root package name */
    public Rect f22246k;

    public static int o(ListAdapter listAdapter, Context context, int i6) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < count; i9++) {
            int itemViewType = listAdapter.getItemViewType(i9);
            if (itemViewType != i8) {
                view = null;
                i8 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i9, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i6) {
                return i6;
            }
            if (measuredWidth > i7) {
                i7 = measuredWidth;
            }
        }
        return i7;
    }

    public static boolean w(MenuC1884k menuC1884k) {
        int size = menuC1884k.f22194p.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = menuC1884k.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // l.w
    public final int getId() {
        return 0;
    }

    @Override // l.w
    public final boolean h(m mVar) {
        return false;
    }

    @Override // l.w
    public final boolean m(m mVar) {
        return false;
    }

    public abstract void n(MenuC1884k menuC1884k);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        C1881h c1881h;
        int i7;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            c1881h = (C1881h) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            c1881h = (C1881h) listAdapter;
        }
        MenuC1884k menuC1884k = c1881h.f22174k;
        MenuItem menuItem = (MenuItem) listAdapter.getItem(i6);
        if (!(this instanceof ViewOnKeyListenerC1878e)) {
            i7 = 0;
        } else {
            i7 = 4;
        }
        menuC1884k.q(menuItem, this, i7);
    }

    public abstract void p(View view);

    public abstract void q(boolean z5);

    public abstract void r(int i6);

    public abstract void s(int i6);

    public abstract void t(PopupWindow.OnDismissListener onDismissListener);

    public abstract void u(boolean z5);

    public abstract void v(int i6);

    @Override // l.w
    public final void i(Context context, MenuC1884k menuC1884k) {
    }
}
