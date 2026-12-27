package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import l.C1881h;
import l.MenuC1884k;

/* renamed from: m.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1927m0 extends C1909d0 {

    /* renamed from: A, reason: collision with root package name */
    public l.m f22586A;

    /* renamed from: x, reason: collision with root package name */
    public final int f22587x;

    /* renamed from: y, reason: collision with root package name */
    public final int f22588y;

    /* renamed from: z, reason: collision with root package name */
    public InterfaceC1925l0 f22589z;

    public C1927m0(Context context, boolean z5) {
        super(context, z5);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f22587x = 21;
            this.f22588y = 22;
        } else {
            this.f22587x = 22;
            this.f22588y = 21;
        }
    }

    @Override // m.C1909d0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C1881h c1881h;
        int i6;
        l.m mVar;
        int pointToPosition;
        int i7;
        if (this.f22589z != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i6 = headerViewListAdapter.getHeadersCount();
                c1881h = (C1881h) headerViewListAdapter.getWrappedAdapter();
            } else {
                c1881h = (C1881h) adapter;
                i6 = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i7 = pointToPosition - i6) >= 0 && i7 < c1881h.getCount()) {
                mVar = c1881h.getItem(i7);
            } else {
                mVar = null;
            }
            l.m mVar2 = this.f22586A;
            if (mVar2 != mVar) {
                MenuC1884k menuC1884k = c1881h.f22174k;
                if (mVar2 != null) {
                    this.f22589z.j(menuC1884k, mVar2);
                }
                this.f22586A = mVar;
                if (mVar != null) {
                    this.f22589z.q(menuC1884k, mVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        C1881h c1881h;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i6 == this.f22587x) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView != null && i6 == this.f22588y) {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                c1881h = (C1881h) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else {
                c1881h = (C1881h) adapter;
            }
            c1881h.f22174k.c(false);
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    public void setHoverListener(InterfaceC1925l0 interfaceC1925l0) {
        this.f22589z = interfaceC1925l0;
    }

    @Override // m.C1909d0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
