package K1;

import B1.C0035p;
import android.net.Uri;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0910lc;
import com.google.android.gms.internal.ads.C1052om;
import com.google.android.gms.internal.ads.Gv;
import com.google.android.gms.internal.ads.InterfaceC1542zt;
import java.io.InputStreamReader;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1895a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1896b;

    public /* synthetic */ e(int i6, Object obj) {
        this.f1895a = i6;
        this.f1896b = obj;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        switch (this.f1895a) {
            case 0:
                final ArrayList arrayList = (ArrayList) obj;
                final g gVar = (g) this.f1896b;
                return At.X(gVar.H3("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new InterfaceC1542zt() { // from class: K1.B
                    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                    public final Object a(Object obj2) {
                        String str = (String) obj2;
                        g gVar2 = g.this;
                        gVar2.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = arrayList;
                        int size = arrayList3.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj3 = arrayList3.get(i6);
                            i6++;
                            Uri uri = (Uri) obj3;
                            if (g.M3(uri, gVar2.f1914J, gVar2.f1915K) && !TextUtils.isEmpty(str)) {
                                arrayList2.add(g.N3(uri, "nas", str));
                            } else {
                                arrayList2.add(uri);
                            }
                        }
                        return arrayList2;
                    }
                }, gVar.f1926q);
            case 1:
                final Uri uri = (Uri) obj;
                g gVar2 = (g) this.f1896b;
                return At.X(gVar2.H3("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new InterfaceC1542zt() { // from class: K1.D
                    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                    public final Object a(Object obj2) {
                        String str = (String) obj2;
                        boolean isEmpty = TextUtils.isEmpty(str);
                        Uri uri2 = uri;
                        if (!isEmpty) {
                            return g.N3(uri2, "nas", str);
                        }
                        return uri2;
                    }
                }, gVar2.f1926q);
            default:
                C1052om c1052om = (C1052om) obj;
                n nVar = new n(new JsonReader(new InputStreamReader(c1052om.f13428a)), c1052om.f13429b);
                try {
                    nVar.f1959b = C0035p.f435f.f436a.g(((C0910lc) this.f1896b).f12930k).toString();
                } catch (JSONException unused) {
                    nVar.f1959b = "{}";
                }
                return At.Q(nVar);
        }
    }
}
