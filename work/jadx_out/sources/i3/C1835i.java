package i3;

import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.appslibrary.z;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import j3.C1842a;
import java.util.ArrayList;
import r0.AbstractC2049D;
import r0.e0;

/* renamed from: i3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1835i extends AbstractC2049D implements Filterable {

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f21855n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f21856o;

    /* renamed from: p, reason: collision with root package name */
    public M3.i f21857p;

    /* renamed from: q, reason: collision with root package name */
    public final M3.d f21858q;

    public C1835i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f21855n = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f21856o = arrayList3;
        this.f21858q = new M3.d(this, 3);
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        return this.f21856o.size();
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        return ((C1842a) this.f21856o.get(i6)).b();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        return this.f21858q;
    }

    @Override // r0.AbstractC2049D
    public final void i(RecyclerView recyclerView) {
        recyclerView.l(new z(this));
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        C1558c c1558c;
        if (e0Var instanceof C1834h) {
            C1834h c1834h = (C1834h) e0Var;
            C1835i c1835i = c1834h.f21854G;
            c1834h.f21852E.setText(((C1842a) c1835i.f21856o.get(i6)).a());
            C1842a c1842a = (C1842a) c1835i.f21856o.get(i6);
            switch (c1842a.f21890a) {
                case 0:
                    c1558c = (C1558c) c1842a.f21891b;
                    break;
                default:
                    c1558c = null;
                    break;
            }
            c1834h.f21853F.k0(c1558c);
            c1834h.f23681k.setOnClickListener(new ViewOnClickListenerC1833g(c1834h));
            return;
        }
        if (e0Var instanceof C1832f) {
            C1832f c1832f = (C1832f) e0Var;
            ((TextViewCustomFont) c1832f.f23681k).setText(((C1842a) c1832f.f21850E.f21856o.get(i6)).a());
        }
    }

    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            return new C1832f(this, Up.g(viewGroup, R.layout.item_header_apps_library_search_view, viewGroup, false));
        }
        return new C1834h(this, Up.g(viewGroup, R.layout.item_apps_library_search_view, viewGroup, false));
    }
}
