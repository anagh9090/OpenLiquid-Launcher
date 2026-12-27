package m;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.renderscript.R;

/* renamed from: m.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1937s extends BaseAdapter {

    /* renamed from: k, reason: collision with root package name */
    public C1932p f22614k;

    /* renamed from: l, reason: collision with root package name */
    public int f22615l = 4;

    /* renamed from: m, reason: collision with root package name */
    public boolean f22616m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f22617n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f22618o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1941u f22619p;

    public C1937s(C1941u c1941u) {
        this.f22619p = c1941u;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int e = this.f22614k.e();
        if (!this.f22616m) {
            this.f22614k.f();
        }
        int min = Math.min(e, this.f22615l);
        if (this.f22618o) {
            return min + 1;
        }
        return min;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i6) {
        int itemViewType = getItemViewType(i6);
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                return null;
            }
            throw new IllegalArgumentException();
        }
        if (!this.f22616m) {
            this.f22614k.f();
        }
        this.f22614k.d(i6);
        throw null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i6) {
        if (this.f22618o && i6 == getCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i6);
        C1941u c1941u = this.f22619p;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(c1941u.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(R.id.title)).setText(c1941u.getContext().getString(R.string.abc_activity_chooser_view_see_all));
                return inflate;
            }
            throw new IllegalArgumentException();
        }
        if (view == null || view.getId() != R.id.list_item) {
            view = LayoutInflater.from(c1941u.getContext()).inflate(R.layout.abc_activity_chooser_view_list_item, viewGroup, false);
        }
        c1941u.getContext().getPackageManager();
        getItem(i6);
        throw null;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 3;
    }
}
