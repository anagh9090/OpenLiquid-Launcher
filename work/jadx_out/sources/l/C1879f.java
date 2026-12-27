package l;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.google.android.renderscript.R;
import java.util.ArrayList;

/* renamed from: l.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1879f extends BaseAdapter {

    /* renamed from: k, reason: collision with root package name */
    public int f22166k = -1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1880g f22167l;

    public C1879f(C1880g c1880g) {
        this.f22167l = c1880g;
        a();
    }

    public final void a() {
        MenuC1884k menuC1884k = this.f22167l.f22170m;
        m mVar = menuC1884k.f22186F;
        if (mVar != null) {
            menuC1884k.i();
            ArrayList arrayList = menuC1884k.f22198t;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((m) arrayList.get(i6)) == mVar) {
                    this.f22166k = i6;
                    return;
                }
            }
        }
        this.f22166k = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i6) {
        C1880g c1880g = this.f22167l;
        MenuC1884k menuC1884k = c1880g.f22170m;
        menuC1884k.i();
        ArrayList arrayList = menuC1884k.f22198t;
        c1880g.getClass();
        int i7 = this.f22166k;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return (m) arrayList.get(i6);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C1880g c1880g = this.f22167l;
        MenuC1884k menuC1884k = c1880g.f22170m;
        menuC1884k.i();
        int size = menuC1884k.f22198t.size();
        c1880g.getClass();
        if (this.f22166k < 0) {
            return size;
        }
        return size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f22167l.f22169l.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((x) view).e(getItem(i6));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
