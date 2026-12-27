package B3;

import K1.C0064a;
import V1.D;
import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.fragment.app.C0191h;
import androidx.fragment.app.M;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.InterfaceC1597l2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.RunnableC1562d;
import com.luutinhit.launcher6.RunnableC1645r2;
import com.luutinhit.launcher6.RunnableC1672y1;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.X0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import k0.AbstractC1854a;
import s3.C2117f;
import s3.C2119h;
import u1.C2148d;
import w3.Q;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f557k;

    /* renamed from: l, reason: collision with root package name */
    public Object f558l;

    /* renamed from: m, reason: collision with root package name */
    public Object f559m;

    /* renamed from: n, reason: collision with root package name */
    public Object f560n;

    public /* synthetic */ g(int i6) {
        this.f557k = i6;
    }

    private final void a() {
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        arrayList.add(ContentProviderOperation.newDelete((Uri) this.f558l).build());
        int size = ((ArrayList) this.f559m).size();
        for (int i6 = 0; i6 < size; i6++) {
            ContentValues contentValues = new ContentValues();
            Long l2 = (Long) ((ArrayList) this.f559m).get(i6);
            l2.longValue();
            contentValues.put("_id", l2);
            contentValues.put("screenRank", Integer.valueOf(i6));
            arrayList.add(ContentProviderOperation.newInsert((Uri) this.f558l).withValues(contentValues).build());
        }
        try {
            ((ContentResolver) this.f560n).applyBatch("com.luutinhit.launcherios.settings", arrayList);
            synchronized (LauncherModel.f17123E) {
                ArrayList arrayList2 = LauncherModel.f17128J;
                arrayList2.clear();
                arrayList2.addAll((ArrayList) this.f559m);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = true;
        Bundle bundle = null;
        Object obj = null;
        boolean z6 = false;
        boolean z7 = false;
        z6 = false;
        switch (this.f557k) {
            case 0:
                i iVar = (i) this.f560n;
                try {
                    iVar.f569q = iVar.f565m.getAppWidgetHost().allocateAppWidgetId();
                    if (com.luutinhit.launcher6.compat.c.f(iVar.f565m).a(iVar.f569q, (C1561c2) this.f558l, (Bundle) this.f559m)) {
                        iVar.f566n.post(iVar.f563k);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.getMessage();
                    return;
                }
            case 1:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) ((D1.m) this.f558l).f876o;
                if (interfaceC0306Ie != null) {
                    interfaceC0306Ie.a((String) this.f559m, (HashMap) this.f560n);
                    return;
                }
                return;
            case 2:
                try {
                    z5 = ((Boolean) ((S0.k) this.f560n).get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                }
                ((K0.b) this.f558l).a((String) this.f559m, z5);
                return;
            case 3:
                S0.k kVar = (S0.k) this.f559m;
                K0.n nVar = (K0.n) this.f560n;
                try {
                    ((S0.k) this.f558l).get();
                    J0.n c6 = J0.n.c();
                    int i6 = K0.n.f1853D;
                    String str = nVar.f1861o.f2678c;
                    c6.a(new Throwable[0]);
                    W2.a startWork = nVar.f1862p.startWork();
                    nVar.f1855B = startWork;
                    kVar.l(startWork);
                    return;
                } catch (Throwable th2) {
                    kVar.k(th2);
                    return;
                }
            case 4:
                K1.s sVar = (K1.s) this.f558l;
                sVar.getClass();
                Object obj2 = this.f559m;
                if (obj2 instanceof WebView) {
                    A1.r.f67A.e.getClass();
                    CookieManager m5 = com.bumptech.glide.manager.e.m();
                    if (m5 != null) {
                        z6 = m5.acceptThirdPartyCookies((WebView) obj2);
                    }
                }
                HashMap hashMap = sVar.f1975a;
                Boolean valueOf = Boolean.valueOf(z6);
                K1.u uVar = (K1.u) hashMap.get(valueOf);
                Pair pair = (Pair) this.f560n;
                if (uVar != null) {
                    A1.r.f67A.f75j.getClass();
                    if (uVar.f1986c > System.currentTimeMillis()) {
                        sVar.d(uVar, pair, true);
                        return;
                    }
                }
                HashMap hashMap2 = sVar.f1976b;
                List list = (List) hashMap2.get(valueOf);
                if (list == null) {
                    list = new ArrayList();
                    hashMap2.put(valueOf, list);
                }
                list.add(pair);
                return;
            case 5:
                C0064a c0064a = (C0064a) this.f558l;
                A1.r.f67A.e.getClass();
                CookieManager m6 = com.bumptech.glide.manager.e.m();
                if (m6 != null) {
                    z7 = m6.acceptThirdPartyCookies(c0064a.f1883b);
                }
                Bundle bundle2 = (Bundle) this.f559m;
                bundle2.putBoolean("accept_3p_cookie", z7);
                androidx.media.j jVar = new androidx.media.j(22);
                jVar.n(bundle2);
                I0.j.h(c0064a.f1882a, new C2148d(jVar), (K1.r) this.f560n);
                return;
            case 6:
                C1007nl c1007nl = (C1007nl) this.f558l;
                c1007nl.getClass();
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(c1007nl.f13289a);
                String str2 = (String) this.f559m;
                if (!TextUtils.isEmpty("action") && !TextUtils.isEmpty(str2)) {
                    concurrentHashMap.put("action", str2);
                }
                int i7 = 0;
                while (true) {
                    Pair[] pairArr = (Pair[]) this.f560n;
                    if (i7 < pairArr.length) {
                        Pair pair2 = pairArr[i7];
                        String str3 = (String) pair2.first;
                        String str4 = (String) pair2.second;
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                            concurrentHashMap.put(str3, str4);
                        }
                        i7++;
                    } else {
                        c1007nl.a(concurrentHashMap, false);
                        return;
                    }
                }
                break;
            case 7:
                try {
                    obj = ((L.e) this.f558l).call();
                } catch (Exception unused2) {
                }
                ((Handler) this.f560n).post(new A1.d(10, (L.f) this.f559m, obj));
                return;
            case 8:
                C2148d c2148d = (C2148d) this.f559m;
                new C0339Ob(z6 ? 1 : 0, (Context) this.f558l, c2148d.f24264a).m((M1.a) this.f560n);
                return;
            case 9:
                Q0.i h6 = ((WorkDatabase) this.f558l).t().h((String) this.f559m);
                if (h6 != null && h6.b()) {
                    synchronized (((P0.a) this.f560n).f2388m) {
                        ((P0.a) this.f560n).f2391p.put((String) this.f559m, h6);
                        ((P0.a) this.f560n).f2392q.add(h6);
                        P0.a aVar = (P0.a) this.f560n;
                        aVar.f2393r.c(aVar.f2392q);
                    }
                    return;
                }
                return;
            case 10:
                ((K0.m) this.f558l).f1849p.h((String) this.f559m, (g2.e) this.f560n);
                return;
            case 11:
                D d6 = (D) this.f560n;
                int i8 = d6.f3674d0;
                LifecycleCallback lifecycleCallback = (LifecycleCallback) this.f558l;
                if (i8 > 0) {
                    Bundle bundle3 = d6.f3675e0;
                    if (bundle3 != null) {
                        bundle = bundle3.getBundle((String) this.f559m);
                    }
                    lifecycleCallback.d(bundle);
                }
                if (d6.f3674d0 >= 2) {
                    lifecycleCallback.g();
                }
                if (d6.f3674d0 >= 3) {
                    lifecycleCallback.e();
                }
                if (d6.f3674d0 >= 4) {
                    lifecycleCallback.h();
                    return;
                }
                return;
            case 12:
                androidx.appcompat.app.g.b(((androidx.appcompat.app.g) this.f560n).e, (View) this.f558l, (View) this.f559m);
                return;
            case 13:
                ArrayList arrayList = (ArrayList) this.f558l;
                M m7 = (M) this.f559m;
                if (arrayList.contains(m7)) {
                    arrayList.remove(m7);
                    ((C0191h) this.f560n).getClass();
                    AbstractC1854a.a(m7.f6088a, m7.f6090c.f6185P);
                    return;
                }
                return;
            case 14:
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) this.f558l;
                boolean z8 = abstractC1584i1 instanceof C1558c;
                X0 x02 = (X0) this.f560n;
                if (z8) {
                    x02.z((C1558c) abstractC1584i1, null);
                } else if (abstractC1584i1 instanceof W2) {
                    W2 w22 = (W2) abstractC1584i1;
                    Intent intent = w22.f17438L;
                    if (intent == null) {
                        intent = w22.f17428B;
                    }
                    x02.B(w22, intent, w22.f18356A, false);
                } else if (abstractC1584i1 instanceof C2117f) {
                    C2117f c2117f = (C2117f) abstractC1584i1;
                    x02.C(c2117f.f24058D, c2117f.f18356A, false, c2117f);
                }
                x02.f17513a.execute(new RunnableC1562d(5, this));
                return;
            case 15:
                a();
                return;
            case 16:
                InterfaceC1597l2 m8 = ((LauncherModel) this.f560n).m();
                Launcher launcher = (Launcher) this.f558l;
                if (launcher == m8 && m8 != null) {
                    launcher.bindWidgetsModel((C2119h) this.f559m);
                    return;
                }
                return;
            case 17:
                InterfaceC1597l2 m9 = ((LauncherModel) ((RunnableC1672y1) this.f560n).f19632m).m();
                if (m9 != null) {
                    m9.bindShortcutsChanged((ArrayList) this.f558l, new ArrayList(), (com.luutinhit.launcher6.compat.q) this.f559m);
                    return;
                }
                return;
            case 18:
                InterfaceC1597l2 n2 = ((RunnableC1645r2) this.f560n).n((InterfaceC1597l2) this.f558l);
                if (n2 != null) {
                    n2.bindFolders((Q) this.f559m);
                    return;
                }
                return;
            default:
                InterfaceC1597l2 n5 = ((RunnableC1645r2) this.f560n).n((InterfaceC1597l2) this.f558l);
                if (n5 != null) {
                    n5.bindAppWidget((C1557b2) this.f559m);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i6) {
        this.f557k = i6;
        this.f560n = obj;
        this.f558l = obj2;
        this.f559m = obj3;
    }

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i6, boolean z5) {
        this.f557k = i6;
        this.f558l = obj;
        this.f559m = obj2;
        this.f560n = obj3;
    }
}
