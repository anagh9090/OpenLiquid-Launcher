package M3;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import java.util.ArrayList;
import java.util.Locale;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class k extends AbstractC2049D implements Filterable {

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f2156n;

    /* renamed from: s, reason: collision with root package name */
    public L3.a f2161s;

    /* renamed from: t, reason: collision with root package name */
    public L3.a f2162t;

    /* renamed from: o, reason: collision with root package name */
    public final Object f2157o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f2158p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f2159q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f2160r = new ArrayList(8);

    /* renamed from: u, reason: collision with root package name */
    public final d f2163u = new d(this, 1);

    public k(Context context, ArrayList arrayList) {
        this.f2156n = LayoutInflater.from(context);
        u(arrayList);
        s();
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f2160r.size();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.f2163u;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        j jVar = (j) e0Var;
        C1558c c1558c = (C1558c) this.f2160r.get(i6);
        jVar.f23681k.setTag(c1558c);
        jVar.f2154E.k0(c1558c);
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        return new j(this, this.f2156n.inflate(R.layout.search_item, viewGroup, false));
    }

    public final void s() {
        ArrayList arrayList = this.f2160r;
        arrayList.clear();
        ArrayList arrayList2 = this.f2158p;
        int min = Math.min(8, arrayList2.size());
        for (int i6 = 0; i6 < min; i6++) {
            arrayList.add((C1558c) arrayList2.get(i6));
        }
    }

    public final void t(ArrayList arrayList, Editable editable) {
        u(arrayList);
        if (editable != null && editable.length() > 0) {
            this.f2163u.filter(editable);
            return;
        }
        synchronized (this.f2157o) {
            s();
        }
        f();
        L3.a aVar = this.f2162t;
        if (aVar != null) {
            int size = this.f2160r.size();
            SearchViewLayout searchViewLayout = aVar.f2058k;
            if (size == 0) {
                searchViewLayout.f20336B.setVisibility(8);
                searchViewLayout.f20337C.setVisibility(8);
            } else {
                int i6 = SearchViewLayout.f20334U;
                searchViewLayout.f20336B.setVisibility(0);
                searchViewLayout.f20337C.setVisibility(0);
            }
        }
    }

    public final void u(ArrayList arrayList) {
        String str;
        CharSequence charSequence;
        synchronized (this.f2157o) {
            try {
                this.f2158p.clear();
                this.f2159q.clear();
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f2158p.addAll(arrayList);
                    Locale locale = Locale.getDefault();
                    ArrayList arrayList2 = this.f2158p;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        C1558c c1558c = (C1558c) obj;
                        ArrayList arrayList3 = this.f2159q;
                        if (c1558c != null && (charSequence = c1558c.f18371y) != null) {
                            str = charSequence.toString().toLowerCase(locale);
                        } else {
                            str = "";
                        }
                        arrayList3.add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
