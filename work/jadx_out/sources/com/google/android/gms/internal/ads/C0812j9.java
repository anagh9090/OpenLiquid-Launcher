package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.j9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0812j9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12605k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f12606l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f12607m;

    public /* synthetic */ C0812j9(int i6, Object obj, Object obj2) {
        this.f12605k = i6;
        this.f12606l = obj;
        this.f12607m = obj2;
    }

    private final void a(Object obj, Map map) {
        Qk qk = (Qk) this.f12606l;
        C0354Qe c0354Qe = (C0354Qe) this.f12607m;
        C1046og c1046og = qk.f9864i;
        synchronized (c1046og) {
            c1046og.f13402m.add(c0354Qe);
            C0914lg c0914lg = c1046og.f13400k;
            c0354Qe.K0("/updateActiveView", c0914lg.e);
            c0354Qe.K0("/untrackActiveViewUnit", c0914lg.f12966f);
        }
    }

    public void b(String str, InterfaceC1339v9 interfaceC1339v9) {
        synchronized (this.f12606l) {
            ((HashMap) this.f12607m).put(str, interfaceC1339v9);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        char c6;
        String concat;
        InterfaceC1339v9 interfaceC1339v9;
        switch (this.f12605k) {
            case 0:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                AbstractC0900l9.b(map, (Ri) this.f12606l);
                String str = (String) map.get("u");
                if (str == null) {
                    E1.k.h("URL missing from click GMSG.");
                    return;
                }
                Ov r5 = Ov.r(AbstractC0900l9.a(interfaceC0306Ie, str));
                C0856k9 c0856k9 = new C0856k9((C0521cg) this.f12607m, str, 0);
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                C1500yv Z5 = At.Z(r5, c0856k9, c0250Ad);
                Z5.a(new Rv(0, Z5, new O4(12, interfaceC0306Ie)), c0250Ad);
                return;
            case 1:
                A1.r rVar = A1.r.f67A;
                C0562dd c0562dd = rVar.f88w;
                Context context = (Context) this.f12606l;
                if (c0562dd.g(context)) {
                    String str2 = (String) map.get("eventName");
                    String str3 = (String) map.get("eventId");
                    int hashCode = str2.hashCode();
                    if (hashCode != 94399) {
                        if (hashCode != 94401) {
                            if (hashCode == 94407 && str2.equals("_ai")) {
                                c6 = 1;
                            }
                            c6 = 65535;
                        } else {
                            if (str2.equals("_ac")) {
                                c6 = 0;
                            }
                            c6 = 65535;
                        }
                    } else {
                        if (str2.equals("_aa")) {
                            c6 = 2;
                        }
                        c6 = 65535;
                    }
                    C0562dd c0562dd2 = rVar.f88w;
                    HashMap hashMap = (HashMap) this.f12607m;
                    if (c6 != 0) {
                        if (c6 != 1) {
                            if (c6 != 2) {
                                E1.k.e("logScionEvent gmsg contained unsupported eventName");
                                return;
                            } else {
                                c0562dd2.l(context, "_aa", str3, null);
                                return;
                            }
                        }
                        c0562dd2.e(context, str3, (Map) hashMap.get("_ai"));
                        return;
                    }
                    c0562dd2.d(context, str3, (Map) hashMap.get("_ac"));
                    return;
                }
                return;
            case 2:
                String str4 = (String) map.get("id");
                String str5 = (String) map.get("fail");
                String str6 = (String) map.get("fail_reason");
                String str7 = (String) map.get("fail_stack");
                String str8 = (String) map.get("result");
                if (true == TextUtils.isEmpty(str7)) {
                    str6 = "Unknown Fail Reason.";
                }
                if (TextUtils.isEmpty(str7)) {
                    concat = "";
                } else {
                    concat = "\n".concat(String.valueOf(str7));
                }
                synchronized (this.f12606l) {
                    try {
                        interfaceC1339v9 = (InterfaceC1339v9) ((HashMap) this.f12607m).remove(str4);
                    } catch (JSONException e) {
                        interfaceC1339v9.e(e.getMessage());
                    } finally {
                    }
                    if (interfaceC1339v9 == null) {
                        E1.k.h("Received result for unexpected method invocation: " + str4);
                        return;
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        interfaceC1339v9.e(str6 + concat);
                        return;
                    }
                    if (str8 == null) {
                        interfaceC1339v9.a(null);
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str8);
                    if (com.google.android.gms.ads.internal.util.E.l()) {
                        com.google.android.gms.ads.internal.util.E.k("Result GMSG: " + jSONObject.toString(2));
                    }
                    interfaceC1339v9.a(jSONObject);
                    return;
                }
            case 3:
                Rj rj = (Rj) this.f12606l;
                try {
                    rj.f9997p = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    E1.k.e("Failed to call parse unconfirmedClickTimestamp.");
                }
                rj.f9996o = (String) map.get("id");
                String str9 = (String) map.get("asset_id");
                X8 x8 = (X8) this.f12607m;
                if (x8 == null) {
                    E1.k.d("Received unconfirmed click but UnconfirmedClickListener is null.");
                    return;
                }
                try {
                    Parcel Q5 = x8.Q();
                    Q5.writeString(str9);
                    x8.s2(Q5, 1);
                    return;
                } catch (RemoteException e4) {
                    E1.k.i("#007 Could not call remote method.", e4);
                    return;
                }
            case 4:
                a(obj, map);
                return;
            default:
                InterfaceC0306Ie interfaceC0306Ie2 = (InterfaceC0306Ie) obj;
                String str10 = (String) map.get("u");
                if (str10 == null) {
                    E1.k.h("URL missing from httpTrack GMSG.");
                    return;
                }
                if (!interfaceC0306Ie2.q().f15957i0) {
                    ((Nr) this.f12606l).a(str10, null);
                    return;
                }
                A1.r.f67A.f75j.getClass();
                P3.h hVar = new P3.h(System.currentTimeMillis(), interfaceC0306Ie2.i0().f7398b, str10, 2);
                Qm qm = (Qm) this.f12607m;
                qm.getClass();
                qm.c(new C0339Ob(24, qm, hVar));
                return;
        }
    }

    public C0812j9() {
        this.f12605k = 2;
        this.f12606l = new Object();
        this.f12607m = new HashMap();
    }
}
