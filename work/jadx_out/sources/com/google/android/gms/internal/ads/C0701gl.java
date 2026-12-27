package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import k0.AbstractC1854a;
import org.json.JSONException;
import org.json.JSONObject;
import q3.C2030b;

/* renamed from: com.google.android.gms.internal.ads.gl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0701gl implements InterfaceC0828ji, Vh, Hh, Xi {

    /* renamed from: k, reason: collision with root package name */
    public final C0788il f12278k;

    /* renamed from: l, reason: collision with root package name */
    public final C1007nl f12279l;

    public C0701gl(C0788il c0788il, C1007nl c1007nl) {
        this.f12278k = c0788il;
        this.f12279l = c1007nl;
    }

    @Override // com.google.android.gms.internal.ads.Xi
    public final void a(String str) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o6)).booleanValue()) {
            return;
        }
        C0788il c0788il = this.f12278k;
        c0788il.f12534a.put("action", "sgf");
        c0788il.a("sgf_reason", str);
        this.f12279l.a(c0788il.f12534a, false);
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        String str;
        C0788il c0788il = this.f12278k;
        c0788il.f12534a.put("action", "loaded");
        d(c0788il.f12536c, C0745hl.e);
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Db)).booleanValue();
        ConcurrentHashMap concurrentHashMap = c0788il.f12534a;
        if (booleanValue) {
            if (true != e5.b.A("MUTE_AUDIO")) {
                str = "0";
            } else {
                str = "1";
            }
            concurrentHashMap.put("mafe", str);
        }
        this.f12279l.a(concurrentHashMap, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    @Override // com.google.android.gms.internal.ads.Xi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(K1.n nVar) {
        String str;
        C1161r7 c1161r7 = AbstractC1293u7.o6;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            C1007nl c1007nl = this.f12279l;
            C0788il c0788il = this.f12278k;
            if (nVar == null) {
                c0788il.f12534a.put("action", "sgs");
                ConcurrentHashMap concurrentHashMap = c0788il.f12534a;
                concurrentHashMap.put("request_id", "-1");
                c1007nl.a(concurrentHashMap, false);
                return;
            }
            C0910lc c0910lc = nVar.f1960c;
            if (c0910lc != null) {
                d(c0910lc.f12942w, C0745hl.f12386d);
            }
            try {
                JSONObject jSONObject = new JSONObject(nVar.f1959b);
                c0788il.f12534a.put("action", "sgs");
                ConcurrentHashMap concurrentHashMap2 = c0788il.f12534a;
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.K8)).booleanValue()) {
                    try {
                        if (jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie")) {
                            str = "1";
                        } else {
                            str = "0";
                        }
                    } catch (JSONException unused) {
                        E1.k.f();
                    }
                    concurrentHashMap2.put("tpc", str);
                    if (c0910lc != null) {
                        c0788il.b(c0910lc.f12930k);
                    }
                    c1007nl.a(concurrentHashMap2, false);
                }
                str = "na";
                concurrentHashMap2.put("tpc", str);
                if (c0910lc != null) {
                }
                c1007nl.a(concurrentHashMap2, false);
            } catch (JSONException unused2) {
                c0788il.f12534a.put("action", "sgf");
                ConcurrentHashMap concurrentHashMap3 = c0788il.f12534a;
                concurrentHashMap3.put("sgf_reason", "request_invalid");
                c1007nl.a(concurrentHashMap3, false);
            }
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                long j6 = bundle.getLong(str);
                if (j6 >= 0) {
                    this.f12278k.a(str, String.valueOf(j6));
                }
            }
        }
    }

    public final void d(Bundle bundle, Iu iu) {
        String str;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && bundle != null) {
            A1.r.f67A.f75j.getClass();
            bundle.putLong("public-api-callback", System.currentTimeMillis());
            if (true != bundle.getBoolean("ls")) {
                str = "0";
            } else {
                str = "1";
            }
            C0788il c0788il = this.f12278k;
            c0788il.a("ls", str);
            int i6 = iu.f8797n;
            for (int i7 = 0; i7 < i6; i7++) {
                C0745hl c0745hl = (C0745hl) iu.get(i7);
                long j6 = bundle.getLong(AbstractC1854a.i(c0745hl.f12388b), -1L);
                long j7 = bundle.getLong(AbstractC1854a.i(c0745hl.f12389c), -1L);
                if (j6 > 0 && j7 > 0) {
                    c0788il.a(c0745hl.f12387a, String.valueOf(j7 - j6));
                }
            }
            c(bundle.getBundle("client_sig_latency_key"));
            c(bundle.getBundle("gms_sig_latency_key"));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        String str;
        C0788il c0788il = this.f12278k;
        c0788il.getClass();
        boolean isEmpty = ((List) eq.f7933b.f23487k).isEmpty();
        C2030b c2030b = eq.f7933b;
        if (!isEmpty) {
            C1539zq c1539zq = (C1539zq) ((List) c2030b.f23487k).get(0);
            c0788il.a("ad_format", C1539zq.a(c1539zq.f15945b));
            if (c1539zq.f15945b == 6) {
                ConcurrentHashMap concurrentHashMap = c0788il.f12534a;
                if (true != c0788il.f12535b.g) {
                    str = "0";
                } else {
                    str = "1";
                }
                concurrentHashMap.put("as", str);
            }
        }
        c0788il.a("gqi", ((Bq) c2030b.f23488l).f7398b);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
        this.f12278k.b(c0910lc.f12930k);
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        C0788il c0788il = this.f12278k;
        c0788il.f12534a.put("action", "ftl");
        c0788il.a("ftl", String.valueOf(a02.f289k));
        c0788il.a("ed", a02.f291m);
        this.f12279l.a(c0788il.f12534a, false);
    }
}
