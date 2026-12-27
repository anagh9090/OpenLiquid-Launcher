package com.google.android.gms.internal.ads;

import B1.C0035p;
import B1.C0047v0;
import B1.InterfaceC0045u0;
import B1.InterfaceC0050x;
import a1.C0156f;
import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.webkit.WebView;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class Si implements InterfaceC1531zi, Qv, InterfaceC0908la, InterfaceC0837jr, InterfaceC0952ma, Rg, InterfaceC0786ij, Fv {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10210k;

    public Si(int i6) {
        this.f10210k = 29;
    }

    public static C0528cn c(int i6, int i7, WebView webView, String str, String str2, String str3) {
        Object obj = null;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() || !AbstractC0821jb.f12649O.f11932l) {
            return null;
        }
        try {
            obj = new C0156f(i7, i6, webView, str, str2, str3).j();
        } catch (RuntimeException e) {
            A1.r.f67A.g.h("omid exception", e);
        }
        return (C0528cn) obj;
    }

    public static C0431ad f(E1.a aVar, WebView webView) {
        try {
            return new C0431ad(Ei.a("Google", aVar.f1051l + "." + aVar.f1052m), webView);
        } catch (RuntimeException e) {
            A1.r.f67A.g.h("omid exception", e);
            return null;
        }
    }

    public static void g(Pr pr, View view) {
        o(new Wm(pr, view, 1));
    }

    public static void h(Pr pr) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue() && AbstractC0821jb.f12649O.f11932l) {
            o(new Xm(pr, 0));
        }
    }

    public static boolean i(Context context) {
        Object obj;
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14707z4)).booleanValue()) {
            E1.k.h("Omid flag is disabled");
            return false;
        }
        try {
            obj = new C0441an(context, 0).mo5b();
        } catch (RuntimeException e) {
            A1.r.f67A.g.h("omid exception", e);
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public static Qr j(String str) {
        char c6;
        int hashCode = str.hashCode();
        if (hashCode != -382745961) {
            if (hashCode != 112202875) {
                if (hashCode == 714893483 && str.equals("nativeDisplay")) {
                    c6 = 1;
                }
                c6 = 65535;
            } else {
                if (str.equals("video")) {
                    c6 = 2;
                }
                c6 = 65535;
            }
        } else {
            if (str.equals("htmlDisplay")) {
                c6 = 0;
            }
            c6 = 65535;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    return null;
                }
                return Qr.f9906o;
            }
            return Qr.f9905n;
        }
        return Qr.f9904m;
    }

    public static Sr m(String str) {
        char c6;
        int hashCode = str.hashCode();
        if (hashCode != -1104128070) {
            if (hashCode != 1318088141) {
                if (hashCode == 1988248512 && str.equals("onePixel")) {
                    c6 = 2;
                }
                c6 = 65535;
            } else {
                if (str.equals("definedByJavascript")) {
                    c6 = 1;
                }
                c6 = 65535;
            }
        } else {
            if (str.equals("beginToRender")) {
                c6 = 0;
            }
            c6 = 65535;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    return Sr.f10247m;
                }
                return Sr.f10249o;
            }
            return Sr.f10246l;
        }
        return Sr.f10248n;
    }

    public static Tr n(String str) {
        if ("native".equals(str)) {
            return Tr.f10347l;
        }
        if ("javascript".equals(str)) {
            return Tr.f10348m;
        }
        return Tr.f10349n;
    }

    public static final void o(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            A1.r.f67A.g.h("omid exception", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.Rg
    public InterfaceC0045u0 b() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0908la
    public Object e(JSONObject jSONObject) {
        switch (this.f10210k) {
            case 11:
                return new C0954mc(jSONObject);
            default:
                return new C0954mc(jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1k(Object obj) {
        C0047v0 c0047v0;
        C0047v0 c0047v02;
        C0047v0 c0047v03;
        switch (this.f10210k) {
            case 0:
                Ui ui = (Ui) obj;
                if (ui.f10458c) {
                    return;
                }
                ui.f10457b.b(ui.f10456a);
                ui.f10458c = true;
                return;
            case 1:
                ((InterfaceC1383w9) obj).r();
                return;
            case 2:
                ((InterfaceC1383w9) obj).b();
                return;
            case 3:
                InterfaceC0045u0 J2 = ((Hk) obj).f8625a.J();
                if (J2 != null) {
                    try {
                        c0047v0 = J2.d();
                    } catch (RemoteException unused) {
                        c0047v0 = null;
                    }
                    if (c0047v0 != null) {
                        return;
                    }
                    try {
                        c0047v0.h();
                        return;
                    } catch (RemoteException unused2) {
                        E1.k.j(5);
                        return;
                    }
                }
                c0047v0 = null;
                if (c0047v0 != null) {
                }
            case 4:
                InterfaceC0045u0 J5 = ((Hk) obj).f8625a.J();
                if (J5 != null) {
                    try {
                        c0047v02 = J5.d();
                    } catch (RemoteException unused3) {
                        c0047v02 = null;
                    }
                    if (c0047v02 != null) {
                        return;
                    }
                    try {
                        c0047v02.a();
                        return;
                    } catch (RemoteException unused4) {
                        E1.k.j(5);
                        return;
                    }
                }
                c0047v02 = null;
                if (c0047v02 != null) {
                }
            case 5:
                InterfaceC0045u0 J6 = ((Hk) obj).f8625a.J();
                if (J6 != null) {
                    try {
                        c0047v03 = J6.d();
                    } catch (RemoteException unused5) {
                        c0047v03 = null;
                    }
                    if (c0047v03 != null) {
                        return;
                    }
                    try {
                        c0047v03.d();
                        return;
                    } catch (RemoteException unused6) {
                        E1.k.j(5);
                        return;
                    }
                }
                c0047v03 = null;
                if (c0047v03 != null) {
                }
            case 6:
                ((Hk) obj).getClass();
                return;
            case 19:
                ((InterfaceC0050x) obj).h();
                return;
            case 20:
                ((InterfaceC0050x) obj).j();
                return;
            case C0898l7.zzm /* 21 */:
                ((B1.U) obj).r();
                return;
            case 23:
                ((D1.j) obj).O();
                return;
            case 24:
                ((InterfaceC0436ai) obj).h();
                return;
            case 25:
                ((D1.j) obj).d3();
                return;
            case 27:
                ((N1.a) obj).e();
                return;
            default:
                ((InterfaceC0291Gc) obj).a();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0952ma
    public JSONObject l(Object obj) {
        C1535zm c1535zm = (C1535zm) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.r8)).booleanValue()) {
            jSONObject2.put("ad_request_url", c1535zm.f15905c.f13121f);
            jSONObject2.put("ad_request_post_body", c1535zm.f15905c.f13119c);
        }
        jSONObject2.put("base_url", c1535zm.f15905c.f13118b);
        jSONObject2.put("signals", c1535zm.f15904b);
        Dm dm = c1535zm.f15903a;
        jSONObject3.put("body", dm.f7817c);
        jSONObject3.put("headers", C0035p.f435f.f436a.h(dm.f7816b));
        jSONObject3.put("response_code", dm.f7815a);
        jSONObject3.put("latency", dm.f7818d);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", c1535zm.f15905c.f13122h);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        switch (this.f10210k) {
            case 7:
                return;
            default:
                com.google.android.gms.ads.internal.util.E.k("Notification of cache hit failed.");
                return;
        }
    }

    public /* synthetic */ Si(int i6, byte b2) {
        this.f10210k = i6;
    }

    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b, reason: collision with other method in class */
    public W2.a mo5b() {
        return Tv.f10353l;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l, reason: collision with other method in class */
    public /* synthetic */ void mo6l(Object obj) {
        switch (this.f10210k) {
            case 7:
                ((InterfaceC0306Ie) obj).destroy();
                return;
            default:
                com.google.android.gms.ads.internal.util.E.k("Notification of cache hit successful.");
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        switch (this.f10210k) {
            case 12:
                com.google.android.gms.ads.internal.util.E.k("Ad request signals:");
                com.google.android.gms.ads.internal.util.E.k(jSONObject.toString(2));
                return jSONObject;
            default:
                com.google.android.gms.ads.internal.util.E.k("GMS AdRequest Signals: ");
                com.google.android.gms.ads.internal.util.E.k(jSONObject.toString(2));
                return jSONObject;
        }
    }

    private final void d(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
    }
}
