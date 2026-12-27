package K1;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1087pd;
import com.google.android.gms.internal.ads.J4;
import com.google.android.gms.internal.ads.Jq;
import com.google.android.gms.internal.ads.M4;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import u1.C2148d;

/* renamed from: K1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0065b implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1890k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1891l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1892m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1893n;

    public /* synthetic */ CallableC0065b(Object obj, Object obj2, Object obj3, int i6) {
        this.f1890k = i6;
        this.f1891l = obj;
        this.f1892m = obj2;
        this.f1893n = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        Jq jq;
        switch (this.f1890k) {
            case 0:
                g gVar = (g) this.f1891l;
                Context context = gVar.f1922m;
                C1087pd c1087pd = (C1087pd) this.f1892m;
                return gVar.G3(context, c1087pd.f13550k, c1087pd.f13551l, c1087pd.f13552m, c1087pd.f13553n, (Bundle) this.f1893n);
            case 1:
                g gVar2 = (g) this.f1891l;
                J4 j42 = gVar2.f1923n.f9146b;
                if (j42 != null) {
                    str = j42.d(gVar2.f1922m, (View) d2.b.U2((InterfaceC1722a) this.f1893n), null);
                } else {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = (ArrayList) this.f1892m;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        Uri uri = (Uri) obj;
                        if (!g.M3(uri, gVar2.f1914J, gVar2.f1915K)) {
                            E1.k.h("Not a Google URL: ".concat(String.valueOf(uri)));
                            arrayList.add(uri);
                        } else {
                            arrayList.add(g.N3(uri, "ms", str));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return arrayList;
                    }
                    throw new Exception("Empty impression URLs result.");
                }
                throw new Exception("Failed to get view signals.");
            case 2:
                I0.j.h(((s) this.f1891l).f1977c, (C2148d) this.f1892m, (t) this.f1893n);
                return Boolean.TRUE;
            default:
                Uri uri2 = (Uri) this.f1892m;
                g gVar3 = (g) this.f1891l;
                gVar3.getClass();
                try {
                    boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Xa)).booleanValue();
                    InterfaceC1722a interfaceC1722a = (InterfaceC1722a) this.f1893n;
                    if (booleanValue && (jq = gVar3.f1924o) != null) {
                        uri2 = jq.a(uri2, gVar3.f1922m, (View) d2.b.U2(interfaceC1722a), null);
                    } else {
                        uri2 = gVar3.f1923n.a(uri2, gVar3.f1922m, (View) d2.b.U2(interfaceC1722a), null);
                    }
                } catch (M4 unused) {
                    E1.k.j(5);
                }
                if (uri2.getQueryParameter("ms") != null) {
                    return uri2;
                }
                throw new Exception("Failed to append spam signals to click url.");
        }
    }
}
