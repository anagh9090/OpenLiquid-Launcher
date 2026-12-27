package com.google.android.gms.internal.ads;

import B1.C0023j;
import B1.C0031n;
import B1.C0035p;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C2147c;
import u1.C2149e;
import u1.C2150f;

/* renamed from: com.google.android.gms.internal.ads.e9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0594e9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f11992k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f11993l;

    public /* synthetic */ C0594e9(int i6, Object obj) {
        this.f11992k = i6;
        this.f11993l = obj;
    }

    /* JADX WARN: Type inference failed for: r11v15, types: [B1.E, B1.K0] */
    private final void a(Object obj, Map map) {
        char c6;
        C2147c c2147c;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
            String str = (String) map.get("action");
            String str2 = (String) map.get("adUnitId");
            String str3 = (String) map.get("redirectUrl");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                String str4 = (String) map.get("format");
                if (str.equals("load") && !TextUtils.isEmpty(str4)) {
                    Vl vl = (Vl) this.f11993l;
                    synchronized (vl) {
                        try {
                            switch (str4.hashCode()) {
                                case -1999289321:
                                    if (str4.equals("NATIVE")) {
                                        c6 = 3;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -1372958932:
                                    if (str4.equals("INTERSTITIAL")) {
                                        c6 = 2;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case -428325382:
                                    if (str4.equals("APP_OPEN_AD")) {
                                        c6 = 0;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 543046670:
                                    if (str4.equals("REWARDED")) {
                                        c6 = 4;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1854800829:
                                    if (str4.equals("REWARDED_INTERSTITIAL")) {
                                        c6 = 5;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                case 1951953708:
                                    if (str4.equals("BANNER")) {
                                        c6 = 1;
                                        break;
                                    }
                                    c6 = 65535;
                                    break;
                                default:
                                    c6 = 65535;
                                    break;
                            }
                            if (c6 != 0) {
                                if (c6 != 1) {
                                    if (c6 != 2) {
                                        if (c6 != 3) {
                                            if (c6 != 4) {
                                                if (c6 != 5) {
                                                    return;
                                                }
                                                C0358Rc.a(vl.I3(), str2, Vl.J3(), new Rl(vl, str2, str3, 2));
                                                return;
                                            }
                                            C0328Mc.a(vl.I3(), str2, Vl.J3(), new Rl(vl, str2, str3, 1));
                                            return;
                                        }
                                        Context I32 = vl.I3();
                                        W1.w.f(I32, "context cannot be null");
                                        C0031n c0031n = C0035p.f435f.f437b;
                                        BinderC1479ya binderC1479ya = new BinderC1479ya();
                                        c0031n.getClass();
                                        B1.F f6 = (B1.F) new C0023j(c0031n, I32, str2, binderC1479ya).d(I32, false);
                                        try {
                                            f6.H2(new BinderC0551d9(1, new Qq(vl, str2, str3, 17, false)));
                                        } catch (RemoteException unused) {
                                            E1.k.j(5);
                                        }
                                        try {
                                            f6.S2(new B1.T0(new com.google.ads.mediation.d(vl, str3)));
                                        } catch (RemoteException unused2) {
                                            E1.k.j(5);
                                        }
                                        try {
                                            c2147c = new C2147c(I32, f6.a());
                                        } catch (RemoteException unused3) {
                                            E1.k.f();
                                            c2147c = new C2147c(I32, new B1.J0(new B1.E()));
                                        }
                                        c2147c.a(Vl.J3());
                                        return;
                                    }
                                    F1.a.a(vl.I3(), str2, Vl.J3(), new Tl(vl, str2, str3));
                                    return;
                                }
                                C2150f c2150f = new C2150f(vl.I3());
                                c2150f.setAdSize(C2149e.f24265h);
                                c2150f.setAdUnitId(str2);
                                c2150f.setAdListener(new Sl(vl, str2, c2150f, str3));
                                c2150f.a(Vl.J3());
                                return;
                            }
                            V5.a(vl.I3(), str2, Vl.J3(), new Rl(vl, str2, str3, 0));
                            return;
                        } finally {
                        }
                    }
                }
                if (str.equals("show")) {
                    ((Vl) this.f11993l).H3(str2, str3);
                }
            }
        }
    }

    private final void b(Object obj, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (!TextUtils.isEmpty(str)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    synchronized (((ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.f11993l)) {
                        try {
                            ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = (ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.f11993l;
                            if (viewTreeObserverOnGlobalLayoutListenerC0366Se.f10169R != parseInt) {
                                viewTreeObserverOnGlobalLayoutListenerC0366Se.f10169R = parseInt;
                                viewTreeObserverOnGlobalLayoutListenerC0366Se.requestLayout();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception unused) {
                    E1.k.j(5);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f11992k) {
            case 0:
                InterfaceC0638f9 interfaceC0638f9 = (InterfaceC0638f9) this.f11993l;
                if (interfaceC0638f9 != null) {
                    String str = (String) map.get("name");
                    if (str == null) {
                        E1.k.g("Ad metadata with no name parameter.");
                        str = "";
                    }
                    Bundle bundle = null;
                    if (map.containsKey("info")) {
                        try {
                            bundle = android.support.v4.media.session.i.c0(new JSONObject((String) map.get("info")));
                        } catch (JSONException unused) {
                            E1.k.f();
                        }
                    }
                    if (bundle == null) {
                        E1.k.e("Failed to convert ad metadata to Bundle.");
                        return;
                    } else {
                        interfaceC0638f9.K(str, bundle);
                        return;
                    }
                }
                return;
            case 1:
                String str2 = (String) map.get("name");
                if (str2 == null) {
                    E1.k.h("App event with no name parameter.");
                    return;
                } else {
                    ((InterfaceC0682g9) this.f11993l).j(str2, (String) map.get("info"));
                    return;
                }
            case 2:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                boolean equals = "1".equals(map.get("transparentBackground"));
                boolean equals2 = "1".equals(map.get("blur"));
                float f6 = 0.0f;
                try {
                    if (map.get("blurRadius") != null) {
                        f6 = Float.parseFloat((String) map.get("blurRadius"));
                    }
                } catch (NumberFormatException unused2) {
                    E1.k.f();
                }
                C1076p9 c1076p9 = (C1076p9) this.f11993l;
                synchronized (c1076p9) {
                    c1076p9.f13516a = equals;
                    c1076p9.f13519d.set(true);
                }
                ((C1076p9) this.f11993l).b(f6, equals2);
                interfaceC0306Ie.z(equals);
                return;
            case 3:
                a(obj, map);
                return;
            case 4:
                String str3 = (String) map.get("action");
                boolean equals3 = "grant".equals(str3);
                Vi vi = (Vi) this.f11993l;
                if (equals3) {
                    C1481yc c1481yc = null;
                    try {
                        int parseInt = Integer.parseInt((String) map.get("amount"));
                        String str4 = (String) map.get("type");
                        if (!TextUtils.isEmpty(str4)) {
                            c1481yc = new C1481yc(str4, parseInt);
                        }
                    } catch (NumberFormatException unused3) {
                        E1.k.j(5);
                    }
                    vi.G0(c1481yc);
                    return;
                }
                if ("video_start".equals(str3)) {
                    vi.r();
                    return;
                } else {
                    if ("video_complete".equals(str3)) {
                        vi.b();
                        return;
                    }
                    return;
                }
            case 5:
                if (map.containsKey("text") && !TextUtils.isEmpty((CharSequence) map.get("text"))) {
                    com.google.android.gms.ads.internal.util.E.k("Opening Share Sheet with text: ".concat(String.valueOf((String) map.get("text"))));
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.TEXT", (String) map.get("text"));
                    if (map.containsKey("title")) {
                        intent.putExtra("android.intent.extra.TITLE", (String) map.get("title"));
                    }
                    try {
                        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                        com.google.android.gms.ads.internal.util.J.p((Context) this.f11993l, intent);
                        return;
                    } catch (RuntimeException e) {
                        E1.k.j(5);
                        A1.r.f67A.g.i("ShareSheetGmsgHandler.onGmsg", e);
                        return;
                    }
                }
                return;
            case 6:
                b(obj, map);
                return;
            default:
                ((Xj) this.f11993l).f10947b.b(map);
                return;
        }
    }
}
