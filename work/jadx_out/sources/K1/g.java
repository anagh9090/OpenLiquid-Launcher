package K1;

import B1.C0016f0;
import B1.C0031n;
import B1.G0;
import B1.V0;
import B1.Y0;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.AbstractBinderC0867kd;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC0419a8;
import com.google.android.gms.internal.ads.AbstractC1191ru;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0301Hf;
import com.google.android.gms.internal.ads.C0315Kb;
import com.google.android.gms.internal.ads.C0345Pb;
import com.google.android.gms.internal.ads.C0797iv;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1087pd;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1500yv;
import com.google.android.gms.internal.ads.C1530zh;
import com.google.android.gms.internal.ads.C1544zv;
import com.google.android.gms.internal.ads.Dk;
import com.google.android.gms.internal.ads.Gv;
import com.google.android.gms.internal.ads.Hq;
import com.google.android.gms.internal.ads.Hv;
import com.google.android.gms.internal.ads.InterfaceC0327Mb;
import com.google.android.gms.internal.ads.InterfaceC0781id;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.InterfaceC1542zt;
import com.google.android.gms.internal.ads.Jq;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L4;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.O7;
import com.google.android.gms.internal.ads.Ov;
import com.google.android.gms.internal.ads.RunnableC1496yr;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.Rv;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Sq;
import com.google.android.gms.internal.ads.Sv;
import com.google.android.gms.internal.ads.Tv;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import u1.C2149e;

/* loaded from: classes.dex */
public final class g extends AbstractBinderC0867kd {

    /* renamed from: Q, reason: collision with root package name */
    public static final ArrayList f1901Q = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));

    /* renamed from: R, reason: collision with root package name */
    public static final ArrayList f1902R = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));

    /* renamed from: S, reason: collision with root package name */
    public static final ArrayList f1903S = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));

    /* renamed from: T, reason: collision with root package name */
    public static final ArrayList f1904T = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));

    /* renamed from: A, reason: collision with root package name */
    public final boolean f1905A;

    /* renamed from: B, reason: collision with root package name */
    public final String f1906B;

    /* renamed from: C, reason: collision with root package name */
    public final String f1907C;

    /* renamed from: D, reason: collision with root package name */
    public final AtomicInteger f1908D;

    /* renamed from: E, reason: collision with root package name */
    public final E1.a f1909E;

    /* renamed from: F, reason: collision with root package name */
    public String f1910F;

    /* renamed from: G, reason: collision with root package name */
    public final String f1911G;

    /* renamed from: H, reason: collision with root package name */
    public final ArrayList f1912H;

    /* renamed from: I, reason: collision with root package name */
    public final ArrayList f1913I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f1914J;

    /* renamed from: K, reason: collision with root package name */
    public final ArrayList f1915K;

    /* renamed from: L, reason: collision with root package name */
    public final AtomicBoolean f1916L;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f1917M;

    /* renamed from: N, reason: collision with root package name */
    public final AtomicInteger f1918N;

    /* renamed from: O, reason: collision with root package name */
    public final C0846k f1919O;

    /* renamed from: P, reason: collision with root package name */
    public final s f1920P;

    /* renamed from: l, reason: collision with root package name */
    public final C1308uf f1921l;

    /* renamed from: m, reason: collision with root package name */
    public Context f1922m;

    /* renamed from: n, reason: collision with root package name */
    public final L4 f1923n;

    /* renamed from: o, reason: collision with root package name */
    public final Jq f1924o;

    /* renamed from: p, reason: collision with root package name */
    public final Sq f1925p;

    /* renamed from: q, reason: collision with root package name */
    public final C0250Ad f1926q;

    /* renamed from: r, reason: collision with root package name */
    public final ScheduledExecutorService f1927r;

    /* renamed from: s, reason: collision with root package name */
    public C0345Pb f1928s;

    /* renamed from: t, reason: collision with root package name */
    public Point f1929t;

    /* renamed from: u, reason: collision with root package name */
    public Point f1930u;

    /* renamed from: v, reason: collision with root package name */
    public final C1007nl f1931v;

    /* renamed from: w, reason: collision with root package name */
    public final Nr f1932w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f1933x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f1934y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f1935z;

    public g(C1308uf c1308uf, Context context, L4 l42, Sq sq, C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, C1007nl c1007nl, Nr nr, E1.a aVar, C0846k c0846k, Jq jq, s sVar) {
        super("com.google.android.gms.ads.internal.signals.ISignalGenerator");
        ArrayList arrayList;
        this.f1929t = new Point();
        this.f1930u = new Point();
        this.f1908D = new AtomicInteger(0);
        this.f1916L = new AtomicBoolean(false);
        this.f1917M = new AtomicBoolean(false);
        this.f1918N = new AtomicInteger(0);
        this.f1921l = c1308uf;
        this.f1922m = context;
        this.f1923n = l42;
        this.f1924o = jq;
        this.f1925p = sq;
        this.f1926q = c0250Ad;
        this.f1927r = scheduledExecutorService;
        this.f1931v = c1007nl;
        this.f1932w = nr;
        this.f1909E = aVar;
        this.f1919O = c0846k;
        C1161r7 c1161r7 = AbstractC1293u7.x6;
        B1.r rVar = B1.r.f441d;
        this.f1933x = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        C1161r7 c1161r72 = AbstractC1293u7.w6;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        this.f1934y = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue();
        this.f1935z = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.z6)).booleanValue();
        this.f1905A = ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.B6)).booleanValue();
        this.f1906B = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.A6);
        this.f1907C = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.C6);
        this.f1911G = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.D6);
        this.f1920P = sVar;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.E6)).booleanValue()) {
            this.f1912H = O3((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.F6));
            this.f1913I = O3((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.G6));
            this.f1914J = O3((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.H6));
            arrayList = O3((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.I6));
        } else {
            this.f1912H = f1901Q;
            this.f1913I = f1902R;
            this.f1914J = f1903S;
            arrayList = f1904T;
        }
        this.f1915K = arrayList;
    }

    public static boolean M3(Uri uri, ArrayList arrayList, ArrayList arrayList2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                if (path.contains((String) obj)) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        if (host.endsWith((String) obj2)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Uri N3(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl=");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl=");
        }
        if (indexOf != -1) {
            int i6 = indexOf + 1;
            return Uri.parse(uri2.substring(0, i6) + str + "=" + str2 + "&" + uri2.substring(i6));
        }
        return uri.buildUpon().appendQueryParameter(str, str2).build();
    }

    public static final ArrayList O3(String str) {
        String[] split = TextUtils.split(str, ",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            if (!At.k(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public static RunnableC1496yr P3(W2.a aVar, C1087pd c1087pd) {
        String str;
        if (RunnableC1540zr.a() && ((Boolean) O7.e.t()).booleanValue()) {
            try {
                RunnableC1496yr runnableC1496yr = (RunnableC1496yr) ((C0301Hf) At.b0(aVar)).f8591X.e();
                runnableC1496yr.d(new ArrayList(Collections.singletonList(c1087pd.f13551l)));
                V0 v02 = c1087pd.f13553n;
                if (v02 == null) {
                    str = "";
                } else {
                    str = v02.f361z;
                }
                runnableC1496yr.b(str);
                runnableC1496yr.f(v02.f358w);
                return runnableC1496yr;
            } catch (ExecutionException e) {
                A1.r.f67A.g.i("SignalGeneratorImpl.getConfiguredCriticalUserJourney", e);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public final C0301Hf G3(Context context, String str, String str2, Y0 y02, V0 v02, Bundle bundle) {
        String str3;
        V0 v03;
        Y0 y03;
        char c6;
        Hq hq = new Hq();
        boolean equals = "REWARDED".equals(str2);
        J0.n nVar = hq.f8657o;
        if (equals) {
            nVar.f1772l = 2;
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            nVar.f1772l = 3;
        }
        C1308uf c1308uf = this.f1921l.f14827b;
        ?? obj = new Object();
        obj.f15890a = context;
        if (str == null) {
            str3 = "adUnitId";
        } else {
            str3 = str;
        }
        hq.f8647c = str3;
        if (v02 == null) {
            v03 = new V0(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, 0, 0L);
        } else {
            v03 = v02;
        }
        hq.f8645a = v03;
        if (y02 == null) {
            switch (str2.hashCode()) {
                case -1999289321:
                    if (str2.equals("NATIVE")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -428325382:
                    if (str2.equals("APP_OPEN_AD")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 543046670:
                    if (str2.equals("REWARDED")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1854800829:
                    if (str2.equals("REWARDED_INTERSTITIAL")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1951953708:
                    if (str2.equals("BANNER")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            if (c6 != 0) {
                if (c6 != 1 && c6 != 2) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            y03 = new Y0();
                        } else {
                            y03 = Y0.b();
                        }
                    } else {
                        y03 = Y0.c();
                    }
                } else {
                    y03 = new Y0("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
                }
            } else {
                y03 = new Y0(context, C2149e.f24265h);
            }
        } else {
            y03 = y02;
        }
        hq.f8646b = y03;
        hq.f8661s = true;
        hq.f8662t = bundle;
        obj.f15891b = hq.a();
        C1530zh c1530zh = new C1530zh(obj);
        C0016f0 c0016f0 = new C0016f0(1);
        c0016f0.f404b = str2;
        G0 g02 = new G0(c0016f0);
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        return new C0301Hf(c1308uf, g02, c1530zh);
    }

    public final C0797iv H3(final String str) {
        final Dk[] dkArr = new Dk[1];
        W2.a a6 = this.f1925p.a();
        Gv gv = new Gv() { // from class: K1.C
            @Override // com.google.android.gms.internal.ads.Gv
            public final W2.a k(Object obj) {
                Dk dk = (Dk) obj;
                g gVar = g.this;
                gVar.getClass();
                dkArr[0] = dk;
                Context context = gVar.f1922m;
                C0345Pb c0345Pb = gVar.f1928s;
                Map map = c0345Pb.f9713l;
                JSONObject g02 = c2.a.g0(context, map, map, c0345Pb.f9712k, null);
                JSONObject j02 = c2.a.j0(gVar.f1922m, gVar.f1928s.f9712k);
                JSONObject i02 = c2.a.i0(gVar.f1928s.f9712k);
                JSONObject h02 = c2.a.h0(gVar.f1922m, gVar.f1928s.f9712k);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("asset_view_signal", g02);
                jSONObject.put("ad_view_signal", j02);
                jSONObject.put("scroll_view_signal", i02);
                jSONObject.put("lock_screen_signal", h02);
                String str2 = str;
                if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str2)) {
                    jSONObject.put("click_signal", c2.a.f0(null, gVar.f1922m, gVar.f1930u, gVar.f1929t));
                }
                return dk.a(str2, jSONObject);
            }
        };
        C0250Ad c0250Ad = this.f1926q;
        C1500yv Z5 = At.Z(a6, gv, c0250Ad);
        Z5.a(new A1.d(8, this, dkArr), c0250Ad);
        final int i6 = 0;
        C1544zv X5 = At.X((Ov) At.a0(Ov.r(Z5), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.P6)).intValue(), TimeUnit.MILLISECONDS, this.f1927r), new InterfaceC1542zt() { // from class: K1.d
            @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
            public final Object a(Object obj) {
                switch (i6) {
                    case 0:
                        ArrayList arrayList = g.f1901Q;
                        return ((JSONObject) obj).optString("nas");
                    default:
                        ArrayList arrayList2 = g.f1901Q;
                        E1.k.f();
                        return null;
                }
            }
        }, c0250Ad);
        final int i7 = 1;
        return At.I(X5, Exception.class, new InterfaceC1542zt() { // from class: K1.d
            @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
            public final Object a(Object obj) {
                switch (i7) {
                    case 0:
                        ArrayList arrayList = g.f1901Q;
                        return ((JSONObject) obj).optString("nas");
                    default:
                        ArrayList arrayList2 = g.f1901Q;
                        E1.k.f();
                        return null;
                }
            }
        }, c0250Ad);
    }

    public final void I3() {
        g gVar;
        W2.a aVar;
        if (((Boolean) AbstractC0419a8.f11300a.t()).booleanValue()) {
            s sVar = this.f1920P;
            synchronized (sVar) {
                sVar.c(true);
                sVar.c(false);
            }
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.da)).booleanValue()) {
            aVar = At.V(new f5.h(9, this), AbstractC0257Bd.f7309a);
            gVar = this;
        } else {
            gVar = this;
            aVar = (W2.a) gVar.G3(this.f1922m, null, "BANNER", null, null, new Bundle()).f8592Y.e();
        }
        R0.f fVar = new R0.f(9, this);
        aVar.a(new Rv(0, aVar, fVar), gVar.f1921l.a());
    }

    public final void J3() {
        C1161r7 c1161r7 = AbstractC1293u7.F8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            C1161r7 c1161r72 = AbstractC1293u7.I8;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
                if (!((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.M8)).booleanValue() || !this.f1916L.getAndSet(true)) {
                    I3();
                }
            }
        }
    }

    public final void K3(ArrayList arrayList, InterfaceC1722a interfaceC1722a, InterfaceC0327Mb interfaceC0327Mb, boolean z5) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        W2.a aVar;
        Map map;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O6)).booleanValue()) {
            E1.k.h("The updating URL feature is not enabled.");
            try {
                C0315Kb c0315Kb = (C0315Kb) interfaceC0327Mb;
                Parcel Q5 = c0315Kb.Q();
                Q5.writeString("The updating URL feature is not enabled.");
                c0315Kb.s2(Q5, 2);
                return;
            } catch (RemoteException unused) {
                E1.k.f();
                return;
            }
        }
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            arrayList2 = this.f1913I;
            arrayList3 = this.f1912H;
            if (i8 >= size) {
                break;
            }
            Object obj = arrayList.get(i8);
            i8++;
            if (M3((Uri) obj, arrayList3, arrayList2)) {
                i7++;
            }
        }
        if (i7 > 1) {
            E1.k.h("Multiple google urls found: ".concat(String.valueOf(arrayList)));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            Uri uri = (Uri) obj2;
            if (!M3(uri, arrayList3, arrayList2)) {
                E1.k.h("Not a Google URL: ".concat(String.valueOf(uri)));
                aVar = At.Q(uri);
            } else {
                CallableC0065b callableC0065b = new CallableC0065b(this, uri, interfaceC1722a, 3);
                C0250Ad c0250Ad = this.f1926q;
                W2.a c6 = c0250Ad.c(callableC0065b);
                C0345Pb c0345Pb = this.f1928s;
                if (c0345Pb != null && (map = c0345Pb.f9713l) != null && !map.isEmpty()) {
                    aVar = At.Z(c6, new e(1, this), c0250Ad);
                } else {
                    E1.k.g("Asset view map is empty.");
                    aVar = c6;
                }
            }
            arrayList4.add(aVar);
        }
        Hv hv = new Hv(AbstractC1191ru.m(arrayList4), true);
        hv.a(new Rv(0, hv, new f(this, interfaceC0327Mb, z5, 1)), this.f1921l.a());
    }

    public final void L3(ArrayList arrayList, InterfaceC1722a interfaceC1722a, InterfaceC0327Mb interfaceC0327Mb, boolean z5) {
        Map map;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O6)).booleanValue()) {
            try {
                C0315Kb c0315Kb = (C0315Kb) interfaceC0327Mb;
                Parcel Q5 = c0315Kb.Q();
                Q5.writeString("The updating URL feature is not enabled.");
                c0315Kb.s2(Q5, 2);
                return;
            } catch (RemoteException unused) {
                E1.k.f();
                return;
            }
        }
        CallableC0065b callableC0065b = new CallableC0065b(this, arrayList, interfaceC1722a, 1);
        C0250Ad c0250Ad = this.f1926q;
        W2.a c6 = c0250Ad.c(callableC0065b);
        C0345Pb c0345Pb = this.f1928s;
        if (c0345Pb != null && (map = c0345Pb.f9713l) != null && !map.isEmpty()) {
            c6 = At.Z(c6, new e(0, this), c0250Ad);
        } else {
            E1.k.g("Asset view map is empty.");
        }
        c6.a(new Rv(0, c6, new f(this, interfaceC0327Mb, z5, 0)), this.f1921l.a());
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [com.google.android.gms.internal.ads.Gv, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0911ld
    public final void T2(InterfaceC1722a interfaceC1722a, C1087pd c1087pd, InterfaceC0781id interfaceC0781id) {
        W2.a aVar;
        W2.a aVar2;
        Bundle bundle = new Bundle();
        C1161r7 c1161r7 = AbstractC1293u7.f14513S1;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            bundle.putLong("api-call", c1087pd.f13553n.f345J);
            A1.r.f67A.f75j.getClass();
            bundle.putLong("dynamite-enter", System.currentTimeMillis());
        }
        Context context = (Context) d2.b.U2(interfaceC1722a);
        this.f1922m = context;
        InterfaceC1320ur j6 = K.j(context, 22);
        j6.d();
        boolean equals = "UNKNOWN".equals(c1087pd.f13551l);
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (equals) {
            List arrayList = new ArrayList();
            C1161r7 c1161r72 = AbstractC1293u7.N6;
            if (!((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).isEmpty()) {
                arrayList = Arrays.asList(((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).split(","));
            }
            if (arrayList.contains(com.bumptech.glide.d.n0(c1087pd.f13553n))) {
                Sv N5 = At.N(new IllegalArgumentException("Unknown format is no longer supported."));
                aVar = At.N(new IllegalArgumentException("Unknown format is no longer supported."));
                aVar2 = N5;
                C0031n c0031n = new C0031n(this, aVar2, c1087pd, interfaceC0781id, j6, 1, false);
                aVar.a(new Rv(0, aVar, c0031n), this.f1921l.a());
            }
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.da)).booleanValue()) {
            C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
            aVar2 = c0250Ad.c(new CallableC0065b(this, c1087pd, bundle, 0));
            aVar = At.Z(aVar2, new Object(), c0250Ad);
        } else {
            C0301Hf G32 = G3(this.f1922m, c1087pd.f13550k, c1087pd.f13551l, c1087pd.f13552m, c1087pd.f13553n, bundle);
            Tv Q5 = At.Q(G32);
            aVar = (W2.a) G32.f8592Y.e();
            aVar2 = Q5;
        }
        C0031n c0031n2 = new C0031n(this, aVar2, c1087pd, interfaceC0781id, j6, 1, false);
        aVar.a(new Rv(0, aVar, c0031n2), this.f1921l.a());
    }
}
