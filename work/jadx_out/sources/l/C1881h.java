package l;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* renamed from: l.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1881h extends BaseAdapter {

    /* renamed from: k, reason: collision with root package name */
    public final MenuC1884k f22174k;

    /* renamed from: l, reason: collision with root package name */
    public int f22175l = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22176m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f22177n;

    /* renamed from: o, reason: collision with root package name */
    public final LayoutInflater f22178o;

    /* renamed from: p, reason: collision with root package name */
    public final int f22179p;

    public C1881h(MenuC1884k menuC1884k, LayoutInflater layoutInflater, boolean z5, int i6) {
        this.f22177n = z5;
        this.f22178o = layoutInflater;
        this.f22174k = menuC1884k;
        this.f22179p = i6;
        a();
    }

    public final void a() {
        MenuC1884k menuC1884k = this.f22174k;
        m mVar = menuC1884k.f22186F;
        if (mVar != null) {
            menuC1884k.i();
            ArrayList arrayList = menuC1884k.f22198t;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((m) arrayList.get(i6)) == mVar) {
                    this.f22175l = i6;
                    return;
                }
            }
        }
        this.f22175l = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i6) {
        ArrayList l2;
        MenuC1884k menuC1884k = this.f22174k;
        if (this.f22177n) {
            menuC1884k.i();
            l2 = menuC1884k.f22198t;
        } else {
            l2 = menuC1884k.l();
        }
        int i7 = this.f22175l;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return (m) l2.get(i6);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l2;
        MenuC1884k menuC1884k = this.f22174k;
        if (this.f22177n) {
            menuC1884k.i();
            l2 = menuC1884k.f22198t;
        } else {
            l2 = menuC1884k.l();
        }
        if (this.f22175l < 0) {
            return l2.size();
        }
        return l2.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        int i7;
        boolean z5 = false;
        if (view == null) {
            view = this.f22178o.inflate(this.f22179p, viewGroup, false);
        }
        int i8 = getItem(i6).f22222l;
        int i9 = i6 - 1;
        if (i9 >= 0) {
            i7 = getItem(i9).f22222l;
        } else {
            i7 = i8;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f22174k.m() && i8 != i7) {
            z5 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z5);
        x xVar = (x) view;
        if (this.f22176m) {
            listMenuItemView.setForceShowIcon(true);
        }
        xVar.e(getItem(i6));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
