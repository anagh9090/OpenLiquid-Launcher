package S;

import E0.g;
import M3.d;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import com.google.android.gms.internal.ads.Up;
import m.D0;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable {

    /* renamed from: k, reason: collision with root package name */
    public boolean f3010k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3011l;

    /* renamed from: m, reason: collision with root package name */
    public Cursor f3012m;

    /* renamed from: n, reason: collision with root package name */
    public int f3013n;

    /* renamed from: o, reason: collision with root package name */
    public M3.a f3014o;

    /* renamed from: p, reason: collision with root package name */
    public g f3015p;

    /* renamed from: q, reason: collision with root package name */
    public d f3016q;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f3012m;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                M3.a aVar = this.f3014o;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                g gVar = this.f3015p;
                if (gVar != null) {
                    cursor2.unregisterDataSetObserver(gVar);
                }
            }
            this.f3012m = cursor;
            if (cursor != null) {
                M3.a aVar2 = this.f3014o;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                g gVar2 = this.f3015p;
                if (gVar2 != null) {
                    cursor.registerDataSetObserver(gVar2);
                }
                this.f3013n = cursor.getColumnIndexOrThrow("_id");
                this.f3010k = true;
                notifyDataSetChanged();
            } else {
                this.f3013n = -1;
                this.f3010k = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String e(Cursor cursor);

    public abstract View f(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (this.f3010k && (cursor = this.f3012m) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (this.f3010k) {
            this.f3012m.moveToPosition(i6);
            if (view == null) {
                D0 d02 = (D0) this;
                view = d02.f22364t.inflate(d02.f22363s, viewGroup, false);
            }
            a(view, this.f3012m);
            return view;
        }
        return null;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f3016q == null) {
            d dVar = new d();
            dVar.f2136b = this;
            this.f3016q = dVar;
        }
        return this.f3016q;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i6) {
        Cursor cursor;
        if (this.f3010k && (cursor = this.f3012m) != null) {
            cursor.moveToPosition(i6);
            return this.f3012m;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        Cursor cursor;
        if (!this.f3010k || (cursor = this.f3012m) == null || !cursor.moveToPosition(i6)) {
            return 0L;
        }
        return this.f3012m.getLong(this.f3013n);
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (this.f3010k) {
            if (this.f3012m.moveToPosition(i6)) {
                if (view == null) {
                    view = f(viewGroup);
                }
                a(view, this.f3012m);
                return view;
            }
            throw new IllegalStateException(Up.j(i6, "couldn't move cursor to position "));
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }
}
