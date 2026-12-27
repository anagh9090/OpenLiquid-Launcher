package com.google.android.gms.internal.ads;

import Z0.C0145a;
import a2.C0162a;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.lang.ref.ReferenceQueue;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m2.C1949a;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import r.C2042h;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.ad, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0431ad implements InterfaceC0837jr {

    /* renamed from: p, reason: collision with root package name */
    public static C0431ad f11330p;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11331k;

    /* renamed from: l, reason: collision with root package name */
    public Object f11332l;

    /* renamed from: m, reason: collision with root package name */
    public Object f11333m;

    /* renamed from: n, reason: collision with root package name */
    public Object f11334n;

    /* renamed from: o, reason: collision with root package name */
    public Object f11335o;

    public C0431ad(Context context, C0162a c0162a, com.google.android.gms.ads.internal.util.H h6, C0562dd c0562dd) {
        this.f11331k = 0;
        this.f11332l = c0162a;
        C1518zC a6 = C1518zC.a(context);
        C1518zC a7 = C1518zC.a(h6);
        int i6 = 0;
        this.f11333m = C1430xC.b(new C0388Wc(a6, a7, i6));
        C1518zC a8 = C1518zC.a(c0162a);
        C1430xC b2 = C1430xC.b(new C0400Yc(a8, a7, C1518zC.a(c0562dd), i6));
        this.f11334n = b2;
        this.f11335o = C1430xC.b(new C0388Wc(a6, new C0406Zc(a8, b2), 1));
    }

    public static synchronized C0431ad f(Context context) {
        synchronized (C0431ad.class) {
            try {
                C0431ad c0431ad = f11330p;
                if (c0431ad != null) {
                    return c0431ad;
                }
                Context applicationContext = context.getApplicationContext();
                AbstractC1293u7.a(applicationContext);
                A1.r rVar = A1.r.f67A;
                com.google.android.gms.ads.internal.util.H d6 = rVar.g.d();
                d6.F(applicationContext);
                applicationContext.getClass();
                C0162a c0162a = rVar.f75j;
                c0162a.getClass();
                C0562dd c0562dd = rVar.f88w;
                Ct.J(C0562dd.class, c0562dd);
                C0431ad c0431ad2 = new C0431ad(applicationContext, c0162a, d6, c0562dd);
                f11330p = c0431ad2;
                SharedPreferencesOnSharedPreferenceChangeListenerC0382Vc sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc = (SharedPreferencesOnSharedPreferenceChangeListenerC0382Vc) ((C1430xC) c0431ad2.f11333m).e();
                SharedPreferences sharedPreferences = sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc.f10673l;
                sharedPreferences.registerOnSharedPreferenceChangeListener(sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc);
                sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc.onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
                C1161r7 c1161r7 = AbstractC1293u7.f14665s0;
                B1.r rVar2 = B1.r.f441d;
                if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue()) {
                    sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc.onSharedPreferenceChanged(sharedPreferences, "IABTCF_TCString");
                } else {
                    sharedPreferencesOnSharedPreferenceChangeListenerC0382Vc.onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
                }
                C0693gd c0693gd = (C0693gd) ((C1430xC) f11330p.f11335o).e();
                if (((Boolean) rVar2.f444c.a(AbstractC1293u7.f14626l0)).booleanValue()) {
                    HashMap H5 = com.google.android.gms.ads.internal.util.J.H((String) rVar2.f444c.a(AbstractC1293u7.f14631m0));
                    Iterator it = H5.keySet().iterator();
                    while (it.hasNext()) {
                        c0693gd.a((String) it.next());
                    }
                    c0693gd.b(new C0605ed(c0693gd, H5));
                }
                return f11330p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g(C0431ad c0431ad, String str) {
        Qr qr = Qr.f9903l;
        Sr sr = Sr.f10246l;
        Tr tr = Tr.f10348m;
        int i6 = 0;
        Ns a6 = Ns.a(qr, sr, tr, tr, false);
        Ei ei = (Ei) c0431ad.f11332l;
        Or or = Or.f9659l;
        WebView webView = (WebView) c0431ad.f11333m;
        Pr pr = new Pr(a6, new C0805j2(ei, webView, null, null, or), str);
        ((HashMap) c0431ad.f11334n).put(str, pr);
        pr.b(webView);
        ArrayList arrayList = ((C0490bs) c0431ad.f11335o).f11526a;
        int size = arrayList.size();
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C0446as c0446as = (C0446as) obj;
            View view = (View) c0446as.f11366a.get();
            if (!pr.f9790f) {
                pr.f9787b.a(view, c0446as.f11368c);
            }
        }
        pr.c();
    }

    public synchronized void a(Z0.r rVar, Z0.s sVar) {
        C0145a c0145a = (C0145a) ((HashMap) this.f11333m).put(rVar, new C0145a(rVar, sVar, (ReferenceQueue) this.f11334n));
        if (c0145a != null) {
            c0145a.f4193c = null;
            c0145a.clear();
        }
    }

    public void b(C0145a c0145a) {
        Z0.z zVar;
        synchronized (this) {
            ((HashMap) this.f11333m).remove(c0145a.f4191a);
            if (c0145a.f4192b && (zVar = c0145a.f4193c) != null) {
                ((Z0.m) this.f11335o).e(c0145a.f4191a, new Z0.s(zVar, true, false, c0145a.f4191a, (Z0.m) this.f11335o));
            }
        }
    }

    public void c() {
        switch (this.f11331k) {
            case 10:
                this.f11333m = 12;
                return;
            default:
                ((M.f) this.f11333m).f2088k = false;
                ((C1949a) this.f11332l).d((m2.h) this.f11334n);
                ((m2.o) this.f11335o).f22699k.f23886a.j(null);
                return;
        }
    }

    public void d(int i6) {
        if (i6 != 16 && i6 != 24 && i6 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i6)));
        }
        this.f11332l = Integer.valueOf(i6);
    }

    public void e() {
        this.f11334n = 16;
    }

    public Ow h() {
        Integer num = (Integer) this.f11332l;
        if (num != null) {
            if (((Integer) this.f11333m) != null) {
                if (((Integer) this.f11334n) != null) {
                    int intValue = num.intValue();
                    ((Integer) this.f11333m).getClass();
                    ((Integer) this.f11334n).getClass();
                    return new Ow(intValue, (C0974mw) this.f11335o);
                }
                throw new GeneralSecurityException("Tag size is not set");
            }
            throw new GeneralSecurityException("IV size is not set");
        }
        throw new GeneralSecurityException("Key size is not set");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        return ((InterfaceC0877kn) ((An) this.f11332l).f7222c).a((Eq) this.f11333m, (C1539zq) this.f11334n, (C0747hn) this.f11335o);
    }

    public /* synthetic */ C0431ad(C1308uf c1308uf, C0259Bf c0259Bf, Long l2, String str) {
        this.f11331k = 6;
        this.f11334n = c1308uf;
        this.f11335o = c0259Bf;
        this.f11332l = l2;
        this.f11333m = str;
    }

    public C0431ad(VF vf, boolean[] zArr) {
        this.f11331k = 11;
        this.f11332l = vf;
        this.f11333m = zArr;
        int i6 = vf.f10612a;
        this.f11334n = new boolean[i6];
        this.f11335o = new boolean[i6];
    }

    public /* synthetic */ C0431ad(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f11331k = i6;
        this.f11332l = obj;
        this.f11333m = obj2;
        this.f11334n = obj3;
        this.f11335o = obj4;
    }

    public C0431ad(Context context, C0354Qe c0354Qe, C0354Qe c0354Qe2) {
        this.f11331k = 5;
        this.f11332l = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f11334n = c0354Qe;
        this.f11333m = c0354Qe2;
        this.f11335o = null;
    }

    public C0431ad(Context context, String str) {
        String packageName;
        this.f11331k = 4;
        this.f11334n = context;
        this.f11335o = str;
        this.f11332l = (String) P7.f9695a.t();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f11333m = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        A1.r rVar = A1.r.f67A;
        com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
        linkedHashMap.put("device", com.google.android.gms.ads.internal.util.J.G());
        if (context.getApplicationContext() != null) {
            packageName = context.getApplicationContext().getPackageName();
        } else {
            packageName = context.getPackageName();
        }
        linkedHashMap.put("app", packageName);
        linkedHashMap.put("is_lite_sdk", true != com.google.android.gms.ads.internal.util.J.d(context) ? "0" : "1");
        C0922lo c0922lo = rVar.f79n;
        c0922lo.getClass();
        W2.a c6 = AbstractC0257Bd.f7309a.c(new CallableC0808j5(c0922lo, context));
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((C1042oc) c6.get()).f13387j));
            linkedHashMap.put("network_fine", Integer.toString(((C1042oc) c6.get()).f13388k));
        } catch (Exception e) {
            A1.r.f67A.g.i("CsiConfiguration.CsiConfiguration", e);
        }
        C1161r7 c1161r7 = AbstractC1293u7.ra;
        B1.r rVar2 = B1.r.f441d;
        if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue()) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f11333m;
            com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
            linkedHashMap2.put("is_bstar", true != com.google.android.gms.ads.internal.util.J.b(context) ? "0" : "1");
        }
        C1161r7 c1161r72 = AbstractC1293u7.y8;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar2.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14553Z1)).booleanValue()) {
            A1.r rVar3 = A1.r.f67A;
            if (At.k(rVar3.g.g)) {
                return;
            }
            ((LinkedHashMap) this.f11333m).put("plugin", rVar3.g.g);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0431ad(Ei ei, WebView webView) {
        this.f11331k = 9;
        int i6 = 0;
        Object[] objArr = 0;
        this.f11334n = new HashMap();
        this.f11335o = new C0490bs();
        if (AbstractC0821jb.f12649O.f11932l) {
            this.f11332l = ei;
            this.f11333m = webView;
            if (e5.b.A("WEB_MESSAGE_LISTENER")) {
                int i7 = H0.c.f1434a;
                I0.b bVar = I0.m.f1540c;
                if (bVar.b()) {
                    I0.o oVar = I0.n.f1542a;
                    oVar.createWebView(webView).removeWebMessageListener("omidJsSessionService");
                    Cl cl = new Cl(16, this);
                    HashSet hashSet = new HashSet(Arrays.asList("*"));
                    if (bVar.b()) {
                        WebViewProviderBoundaryInterface createWebView = oVar.createWebView(webView);
                        String[] strArr = (String[]) hashSet.toArray(new String[0]);
                        I0.j jVar = new I0.j(i6, (boolean) (objArr == true ? 1 : 0));
                        jVar.f1536l = cl;
                        createWebView.addWebMessageListener("omidJsSessionService", strArr, new e5.a(jVar));
                        return;
                    }
                    throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            }
            throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public C0431ad(int i6) {
        this.f11331k = i6;
        switch (i6) {
            case 2:
                return;
            case 3:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new L.k(1));
                this.f11333m = new HashMap();
                this.f11334n = new ReferenceQueue();
                this.f11332l = newSingleThreadExecutor;
                newSingleThreadExecutor.execute(new A3.h(20, this));
                return;
            case 10:
                this.f11332l = null;
                this.f11333m = null;
                this.f11334n = null;
                this.f11335o = C0974mw.f13195u;
                return;
            default:
                this.f11332l = new C2044j(0);
                this.f11333m = new SparseArray();
                this.f11334n = new C2042h();
                this.f11335o = new C2044j(0);
                return;
        }
    }
}
