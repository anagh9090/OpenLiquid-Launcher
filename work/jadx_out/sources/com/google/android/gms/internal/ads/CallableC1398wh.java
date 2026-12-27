package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.wh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1398wh implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15189k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f15190l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f15191m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f15192n;

    public /* synthetic */ CallableC1398wh(C0925lr c0925lr, C0910lc c0910lc, C0925lr c0925lr2) {
        this.f15189k = 2;
        this.f15191m = c0925lr;
        this.f15190l = c0910lc;
        this.f15192n = c0925lr2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z5;
        String str;
        String str2;
        C0910lc c0910lc;
        Bundle bundle;
        int i6 = 6;
        int i7 = 0;
        int i8 = 3;
        int i9 = 1;
        switch (this.f15189k) {
            case 0:
                P2.j jVar = (P2.j) this.f15190l;
                jVar.getClass();
                Bundle bundle2 = (Bundle) ((C0925lr) this.f15191m).f13031m.get();
                String str3 = (String) ((W2.a) ((InterfaceC1342vC) jVar.g).e()).get();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.u6)).booleanValue() && ((com.google.android.gms.ads.internal.util.H) jVar.f2450j).r()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new C0910lc(bundle2, (E1.a) jVar.f2444b, (ApplicationInfo) jVar.f2445c, (String) jVar.f2446d, (ArrayList) jVar.e, (PackageInfo) jVar.f2447f, str3, (String) jVar.f2448h, null, null, z5, ((Iq) jVar.f2451k).b(), (Bundle) this.f15192n);
            case 1:
                Gj gj = new Gj();
                JSONObject jSONObject = (JSONObject) this.f15192n;
                int optInt = jSONObject.optInt("template_id", -1);
                synchronized (gj) {
                    gj.f8438a = optInt;
                }
                gj.i(jSONObject.optString("custom_template_id"));
                JSONObject optJSONObject = jSONObject.optJSONObject("omid_settings");
                if (optJSONObject != null) {
                    str = optJSONObject.optString("omid_partner_name");
                } else {
                    str = null;
                }
                Eq eq = (Eq) this.f15190l;
                gj.r(str);
                Iq iq = (Iq) eq.f7932a.f11062l;
                if (iq.g.contains(Integer.toString(gj.D()))) {
                    if (gj.D() == 3) {
                        if (gj.a() != null) {
                            if (!iq.f8779h.contains(gj.a())) {
                                throw new Xl(1, "Unexpected custom template id in the response.");
                            }
                        } else {
                            throw new Xl(1, "No custom template id for custom template ad response.");
                        }
                    }
                    C1539zq c1539zq = (C1539zq) this.f15191m;
                    gj.t(jSONObject.optDouble("rating", -1.0d));
                    String optString = jSONObject.optString("headline", null);
                    if (c1539zq.f15929M) {
                        A1.r rVar = A1.r.f67A;
                        com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
                        Resources b2 = rVar.g.b();
                        if (b2 != null) {
                            str2 = b2.getString(R.string.s7);
                        } else {
                            str2 = "Test Ad";
                        }
                        optString = Up.o(str2, " : ", optString);
                    }
                    gj.u("headline", optString);
                    gj.u("body", jSONObject.optString("body", null));
                    gj.u("call_to_action", jSONObject.optString("call_to_action", null));
                    gj.u("store", jSONObject.optString("store", null));
                    gj.u("price", jSONObject.optString("price", null));
                    gj.u("advertiser", jSONObject.optString("advertiser", null));
                    return gj;
                }
                throw new Xl(1, Up.j(gj.D(), "Invalid template ID: "));
            case 2:
                C0954mc c0954mc = (C0954mc) ((C0925lr) this.f15191m).f13031m.get();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (bundle = (c0910lc = (C0910lc) this.f15190l).f12942w) != null) {
                    bundle.putLong("get-ad-dictionary-sdkcore-start", c0954mc.f13124j);
                    c0910lc.f12942w.putLong("get-ad-dictionary-sdkcore-end", c0954mc.f13125k);
                }
                return new Em((JSONObject) ((C0925lr) this.f15192n).f13031m.get(), c0954mc);
            default:
                C1360vn c1360vn = (C1360vn) this.f15190l;
                c1360vn.getClass();
                C1539zq c1539zq2 = (C1539zq) this.f15192n;
                Eq eq2 = (Eq) this.f15191m;
                Qq qq = new Qq(eq2, c1539zq2, (String) null);
                C0339Ob c0339Ob = new C0339Ob(13, ((Iq) eq2.f7932a.f11062l).a(), new RunnableC1022o(c1360vn, eq2, c1539zq2, i6));
                C1528zf c1528zf = c1360vn.f15035b;
                C1528zf c1528zf2 = c1528zf.e;
                C0435ah c0435ah = new C0435ah(qq, 3);
                C0435ah c0435ah2 = new C0435ah(qq, 0);
                int i10 = DC.f7610c;
                List list = Collections.EMPTY_LIST;
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(c1528zf2.f15874u0);
                arrayList.add(c1528zf2.f15876v0);
                C1430xC b6 = C1430xC.b(new Dh(new DC(list, arrayList), i8));
                ArrayList arrayList2 = new ArrayList(4);
                ArrayList arrayList3 = new ArrayList(4);
                arrayList2.add(c1528zf2.f15802M0);
                arrayList3.add(c1528zf2.f15804N0);
                arrayList2.add(c1528zf2.f15806O0);
                arrayList2.add(c1528zf2.f15808P0);
                arrayList3.add(c1528zf2.f15827Z0);
                arrayList3.add(c1528zf2.f15830a1);
                arrayList3.add(c1528zf2.f15833b1);
                arrayList2.add(c1528zf2.f15810Q0);
                C1430xC b7 = C1430xC.b(new Dh(new DC(arrayList2, arrayList3), 5));
                C1090pg c1090pg = new C1090pg(c0435ah2, new C0435ah(qq, 1), c1528zf2.f15862o0, new C0435ah(qq, 2), c1528zf2.f15861o);
                C1430xC b8 = C1430xC.b(AbstractC0821jb.f12663p);
                ArrayList arrayList4 = new ArrayList(1);
                ArrayList arrayList5 = new ArrayList(1);
                arrayList5.add(c1528zf2.f15839d1);
                arrayList4.add(c1528zf2.f15841e1);
                Dh dh = new Dh(new DC(arrayList4, arrayList5), i6);
                List list2 = Collections.EMPTY_LIST;
                ArrayList arrayList6 = new ArrayList(1);
                arrayList6.add(c1528zf2.f15796J0);
                Jg jg = (Jg) C1430xC.b(new K1.k((InterfaceC1474yC) new C1003nh(c0435ah, c0435ah2, b6, b7, c1528zf2.f15836c1, c1090pg, b8, dh, C1430xC.b(new Dh(new DC(list2, arrayList6), 18))), (InterfaceC1474yC) new Kg(c0339Ob, i9), (InterfaceC1474yC) new Kg(c0339Ob, i7), c1528zf.f15837d.f14829c, 3)).e();
                Ct.C(jg);
                return jg;
        }
    }

    public /* synthetic */ CallableC1398wh(Object obj, Object obj2, Object obj3, int i6) {
        this.f15189k = i6;
        this.f15190l = obj;
        this.f15191m = obj2;
        this.f15192n = obj3;
    }
}
