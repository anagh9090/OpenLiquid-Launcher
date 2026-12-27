package M3;

import android.database.Cursor;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.RecyclerView;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import i3.C1835i;
import j3.C1842a;
import java.util.ArrayList;
import java.util.Locale;
import m.D0;
import r0.AbstractC2049D;

/* loaded from: classes.dex */
public final class d extends Filter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2135a;

    /* renamed from: b, reason: collision with root package name */
    public Filterable f2136b;

    public /* synthetic */ d() {
        this.f2135a = 2;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        switch (this.f2135a) {
            case 2:
                return ((D0) ((S.a) this.f2136b)).e((Cursor) obj);
            default:
                return super.convertResultToString(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String charSequence2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String charSequence3;
        Cursor cursor;
        switch (this.f2135a) {
            case 0:
                ArrayList arrayList3 = new ArrayList(8);
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    try {
                        charSequence2 = charSequence.toString();
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
                if (!charSequence2.isEmpty()) {
                    ArrayList arrayList4 = ((h) this.f2136b).f2148q;
                    int size = arrayList4.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        N3.a aVar = (N3.a) arrayList4.get(i6);
                        if (aVar.f2188f.contains(charSequence2)) {
                            arrayList3.add(aVar);
                            if (arrayList3.size() == 8) {
                            }
                        }
                    }
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.values = arrayList3;
                filterResults.count = arrayList3.size();
                return filterResults;
            case 1:
                ArrayList arrayList5 = new ArrayList(8);
                int i7 = 0;
                if (charSequence != null) {
                    try {
                    } catch (Exception e4) {
                        e4.getMessage();
                    }
                    if (charSequence.length() != 0) {
                        String lowerCase = charSequence.toString().trim().toLowerCase(Locale.getDefault());
                        if (lowerCase.length() == 0) {
                            synchronized (((k) this.f2136b).f2157o) {
                                ArrayList arrayList6 = ((k) this.f2136b).f2158p;
                                int min = Math.min(8, arrayList6.size());
                                while (i7 < min) {
                                    arrayList5.add((C1558c) arrayList6.get(i7));
                                    i7++;
                                }
                            }
                            Filter.FilterResults filterResults2 = new Filter.FilterResults();
                            filterResults2.values = arrayList5;
                            filterResults2.count = arrayList5.size();
                            return filterResults2;
                        }
                        synchronized (((k) this.f2136b).f2157o) {
                            arrayList = new ArrayList(((k) this.f2136b).f2158p);
                            arrayList2 = new ArrayList(((k) this.f2136b).f2159q);
                        }
                        int size2 = arrayList.size();
                        while (i7 < size2) {
                            if (((String) arrayList2.get(i7)).contains(lowerCase)) {
                                arrayList5.add((C1558c) arrayList.get(i7));
                                if (arrayList5.size() == 8) {
                                    Filter.FilterResults filterResults22 = new Filter.FilterResults();
                                    filterResults22.values = arrayList5;
                                    filterResults22.count = arrayList5.size();
                                    return filterResults22;
                                }
                            }
                            i7++;
                        }
                        Filter.FilterResults filterResults222 = new Filter.FilterResults();
                        filterResults222.values = arrayList5;
                        filterResults222.count = arrayList5.size();
                        return filterResults222;
                        e4.getMessage();
                        Filter.FilterResults filterResults2222 = new Filter.FilterResults();
                        filterResults2222.values = arrayList5;
                        filterResults2222.count = arrayList5.size();
                        return filterResults2222;
                    }
                }
                synchronized (((k) this.f2136b).f2157o) {
                    ArrayList arrayList7 = ((k) this.f2136b).f2158p;
                    int min2 = Math.min(8, arrayList7.size());
                    while (i7 < min2) {
                        arrayList5.add((C1558c) arrayList7.get(i7));
                        i7++;
                    }
                }
                Filter.FilterResults filterResults22222 = new Filter.FilterResults();
                filterResults22222.values = arrayList5;
                filterResults22222.count = arrayList5.size();
                return filterResults22222;
            case 2:
                D0 d02 = (D0) ((S.a) this.f2136b);
                if (charSequence == null) {
                    charSequence3 = "";
                } else {
                    d02.getClass();
                    charSequence3 = charSequence.toString();
                }
                SearchView searchView = d02.f22365u;
                if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
                    try {
                        cursor = d02.q(d02.f22366v, charSequence3);
                    } catch (RuntimeException unused) {
                    }
                    if (cursor != null) {
                        cursor.getCount();
                        Filter.FilterResults filterResults3 = new Filter.FilterResults();
                        if (cursor == null) {
                            filterResults3.count = cursor.getCount();
                            filterResults3.values = cursor;
                        } else {
                            filterResults3.count = 0;
                            filterResults3.values = null;
                        }
                        return filterResults3;
                    }
                }
                cursor = null;
                Filter.FilterResults filterResults32 = new Filter.FilterResults();
                if (cursor == null) {
                }
                return filterResults32;
            default:
                ArrayList arrayList8 = new ArrayList();
                C1835i c1835i = (C1835i) this.f2136b;
                if (charSequence != null) {
                    try {
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                    if (charSequence.length() != 0) {
                        String trim = charSequence.toString().toLowerCase().trim();
                        c1835i.f21855n.size();
                        ArrayList arrayList9 = c1835i.f21855n;
                        int size3 = arrayList9.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj = arrayList9.get(i8);
                            i8++;
                            C1842a c1842a = (C1842a) obj;
                            if (c1842a != null && c1842a.b() == 1 && c1842a.a() != null && c1842a.a().toLowerCase().contains(trim)) {
                                arrayList8.add(c1842a);
                            }
                        }
                        Filter.FilterResults filterResults4 = new Filter.FilterResults();
                        filterResults4.values = arrayList8;
                        return filterResults4;
                    }
                }
                arrayList8.addAll(c1835i.f21855n);
                Filter.FilterResults filterResults42 = new Filter.FilterResults();
                filterResults42.values = arrayList8;
                return filterResults42;
        }
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        int i6;
        Object obj;
        int i7 = 0;
        switch (this.f2135a) {
            case 0:
                h hVar = (h) this.f2136b;
                hVar.f2146o.clear();
                Object obj2 = filterResults.values;
                ArrayList arrayList = hVar.f2146o;
                if (obj2 != null) {
                    arrayList.addAll((ArrayList) obj2);
                }
                hVar.f();
                L3.a aVar = hVar.f2152u;
                if (aVar != null) {
                    int size = arrayList.size();
                    SearchViewLayout searchViewLayout = aVar.f2058k;
                    TextViewCustomFont textViewCustomFont = searchViewLayout.f20364t;
                    if (size > 0) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                    textViewCustomFont.setVisibility(i6);
                    RecyclerView recyclerView = searchViewLayout.f20365u;
                    if (size <= 0) {
                        i7 = 8;
                    }
                    recyclerView.setVisibility(i7);
                    return;
                }
                return;
            case 1:
                k kVar = (k) this.f2136b;
                kVar.f2160r.clear();
                ArrayList arrayList2 = kVar.f2160r;
                if (filterResults != null && (obj = filterResults.values) != null) {
                    ArrayList arrayList3 = (ArrayList) obj;
                    if (!arrayList3.isEmpty()) {
                        arrayList2.addAll(arrayList3);
                    }
                }
                kVar.f();
                L3.a aVar2 = kVar.f2162t;
                if (aVar2 != null) {
                    int size2 = arrayList2.size();
                    SearchViewLayout searchViewLayout2 = aVar2.f2058k;
                    if (size2 == 0) {
                        searchViewLayout2.f20336B.setVisibility(8);
                        searchViewLayout2.f20337C.setVisibility(8);
                        return;
                    } else {
                        int i8 = SearchViewLayout.f20334U;
                        searchViewLayout2.f20336B.setVisibility(0);
                        searchViewLayout2.f20337C.setVisibility(0);
                        return;
                    }
                }
                return;
            case 2:
                S.a aVar3 = (S.a) this.f2136b;
                Cursor cursor = aVar3.f3012m;
                Object obj3 = filterResults.values;
                if (obj3 != null && obj3 != cursor) {
                    ((D0) aVar3).b((Cursor) obj3);
                    return;
                }
                return;
            default:
                if (filterResults.values != null) {
                    C1835i c1835i = (C1835i) this.f2136b;
                    c1835i.f21856o.clear();
                    c1835i.f21856o.addAll((ArrayList) filterResults.values);
                    c1835i.f();
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d(AbstractC2049D abstractC2049D, int i6) {
        this.f2135a = i6;
        this.f2136b = (Filterable) abstractC2049D;
    }
}
