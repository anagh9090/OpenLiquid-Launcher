package K1;

import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0315Kb;
import com.google.android.gms.internal.ads.InterfaceC0327Mb;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.Qv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class f implements Qv {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1897k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0327Mb f1898l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f1899m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f1900n;

    public /* synthetic */ f(g gVar, InterfaceC0327Mb interfaceC0327Mb, boolean z5, int i6) {
        this.f1897k = i6;
        this.f1898l = interfaceC0327Mb;
        this.f1899m = z5;
        this.f1900n = gVar;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public final void mo6l(Object obj) {
        g gVar;
        switch (this.f1897k) {
            case 0:
                g gVar2 = this.f1900n;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    C0315Kb c0315Kb = (C0315Kb) this.f1898l;
                    Parcel Q5 = c0315Kb.Q();
                    Q5.writeTypedList(arrayList);
                    c0315Kb.s2(Q5, 1);
                    if (gVar2.f1933x || this.f1899m) {
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            Uri uri = (Uri) obj2;
                            boolean M32 = g.M3(uri, gVar2.f1914J, gVar2.f1915K);
                            Nr nr = gVar2.f1932w;
                            if (M32) {
                                nr.a(g.N3(uri, gVar2.f1911G, "1").toString(), null);
                            } else {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.J6)).booleanValue()) {
                                    nr.a(uri.toString(), null);
                                }
                            }
                        }
                        return;
                    }
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            default:
                List<Uri> list = (List) obj;
                try {
                    Iterator it = list.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        gVar = this.f1900n;
                        if (hasNext) {
                            if (g.M3((Uri) it.next(), gVar.f1912H, gVar.f1913I)) {
                                gVar.f1908D.getAndIncrement();
                            }
                        }
                    }
                    C0315Kb c0315Kb2 = (C0315Kb) this.f1898l;
                    Parcel Q6 = c0315Kb2.Q();
                    Q6.writeTypedList(list);
                    c0315Kb2.s2(Q6, 1);
                    if (gVar.f1934y || this.f1899m) {
                        for (Uri uri2 : list) {
                            boolean M33 = g.M3(uri2, gVar.f1912H, gVar.f1913I);
                            Nr nr2 = gVar.f1932w;
                            if (M33) {
                                nr2.a(g.N3(uri2, gVar.f1911G, "1").toString(), null);
                            } else {
                                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.J6)).booleanValue()) {
                                    nr2.a(uri2.toString(), null);
                                }
                            }
                        }
                        return;
                    }
                    return;
                } catch (RemoteException unused2) {
                    E1.k.f();
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public final void w(Throwable th) {
        switch (this.f1897k) {
            case 0:
                try {
                    InterfaceC0327Mb interfaceC0327Mb = this.f1898l;
                    String str = "Internal error: " + th.getMessage();
                    C0315Kb c0315Kb = (C0315Kb) interfaceC0327Mb;
                    Parcel Q5 = c0315Kb.Q();
                    Q5.writeString(str);
                    c0315Kb.s2(Q5, 2);
                    return;
                } catch (RemoteException unused) {
                    E1.k.f();
                    return;
                }
            default:
                try {
                    InterfaceC0327Mb interfaceC0327Mb2 = this.f1898l;
                    String str2 = "Internal error: " + th.getMessage();
                    C0315Kb c0315Kb2 = (C0315Kb) interfaceC0327Mb2;
                    Parcel Q6 = c0315Kb2.Q();
                    Q6.writeString(str2);
                    c0315Kb2.s2(Q6, 2);
                    return;
                } catch (RemoteException unused2) {
                    E1.k.f();
                    return;
                }
        }
    }
}
