package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Il implements Hh, InterfaceC0828ji, Xh {

    /* renamed from: k, reason: collision with root package name */
    public final Pl f8747k;

    /* renamed from: l, reason: collision with root package name */
    public final String f8748l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8749m;

    /* renamed from: p, reason: collision with root package name */
    public Bh f8752p;

    /* renamed from: q, reason: collision with root package name */
    public B1.A0 f8753q;

    /* renamed from: u, reason: collision with root package name */
    public JSONObject f8757u;

    /* renamed from: v, reason: collision with root package name */
    public JSONObject f8758v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f8759w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f8760x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f8761y;

    /* renamed from: r, reason: collision with root package name */
    public String f8754r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f8755s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f8756t = "";

    /* renamed from: n, reason: collision with root package name */
    public int f8750n = 0;

    /* renamed from: o, reason: collision with root package name */
    public Hl f8751o = Hl.f8626k;

    public Il(Pl pl, Iq iq, String str) {
        this.f8747k = pl;
        this.f8749m = str;
        this.f8748l = iq.f8778f;
    }

    public static JSONObject b(B1.A0 a02) {
        JSONObject b2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", a02.f291m);
        jSONObject.put("errorCode", a02.f289k);
        jSONObject.put("errorDescription", a02.f290l);
        B1.A0 a03 = a02.f292n;
        if (a03 == null) {
            b2 = null;
        } else {
            b2 = b(a03);
        }
        jSONObject.put("underlyingError", b2);
        return jSONObject;
    }

    public final JSONObject a() {
        JSONObject jSONObject;
        IBinder iBinder;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("state", this.f8751o);
        jSONObject2.put("format", C1539zq.a(this.f8750n));
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
            jSONObject2.put("isOutOfContext", this.f8759w);
            if (this.f8759w) {
                jSONObject2.put("shown", this.f8760x);
            }
        }
        Bh bh = this.f8752p;
        if (bh != null) {
            jSONObject = c(bh);
        } else {
            B1.A0 a02 = this.f8753q;
            JSONObject jSONObject3 = null;
            if (a02 != null && (iBinder = a02.f293o) != null) {
                Bh bh2 = (Bh) iBinder;
                jSONObject3 = c(bh2);
                if (bh2.f7346o.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(b(this.f8753q));
                    jSONObject3.put("errors", jSONArray);
                }
            }
            jSONObject = jSONObject3;
        }
        jSONObject2.put("responseInfo", jSONObject);
        return jSONObject2;
    }

    public final JSONObject c(Bh bh) {
        JSONObject b2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", bh.f7342k);
        jSONObject.put("responseSecsSinceEpoch", bh.f7347p);
        jSONObject.put("responseId", bh.f7343l);
        C1161r7 c1161r7 = AbstractC1293u7.p8;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            String str = bh.f7348q;
            if (!TextUtils.isEmpty(str)) {
                E1.k.d("Bidding data: ".concat(String.valueOf(str)));
                jSONObject.put("biddingData", new JSONObject(str));
            }
        }
        if (!TextUtils.isEmpty(this.f8754r)) {
            jSONObject.put("adRequestUrl", this.f8754r);
        }
        if (!TextUtils.isEmpty(this.f8755s)) {
            jSONObject.put("postBody", this.f8755s);
        }
        if (!TextUtils.isEmpty(this.f8756t)) {
            jSONObject.put("adResponseBody", this.f8756t);
        }
        Object obj = this.f8757u;
        if (obj != null) {
            jSONObject.put("adResponseHeaders", obj);
        }
        Object obj2 = this.f8758v;
        if (obj2 != null) {
            jSONObject.put("transactionExtras", obj2);
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.s8)).booleanValue()) {
            jSONObject.put("hasExceededMemoryLimit", this.f8761y);
        }
        JSONArray jSONArray = new JSONArray();
        for (B1.a1 a1Var : bh.f7346o) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", a1Var.f382k);
            jSONObject2.put("latencyMillis", a1Var.f383l);
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.q8)).booleanValue()) {
                jSONObject2.put("credentials", C0035p.f435f.f436a.g(a1Var.f385n));
            }
            B1.A0 a02 = a1Var.f384m;
            if (a02 == null) {
                b2 = null;
            } else {
                b2 = b(a02);
            }
            jSONObject2.put("error", b2);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        if (this.f8747k.f()) {
            int i6 = 0;
            if (!((List) eq.f7933b.f23487k).isEmpty()) {
                this.f8750n = ((C1539zq) ((List) eq.f7933b.f23487k).get(0)).f15945b;
            }
            if (!TextUtils.isEmpty(((Bq) eq.f7933b.f23488l).f7406l)) {
                this.f8754r = ((Bq) eq.f7933b.f23488l).f7406l;
            }
            if (!TextUtils.isEmpty(((Bq) eq.f7933b.f23488l).f7407m)) {
                this.f8755s = ((Bq) eq.f7933b.f23488l).f7407m;
            }
            if (((Bq) eq.f7933b.f23488l).f7410p.length() > 0) {
                this.f8758v = ((Bq) eq.f7933b.f23488l).f7410p;
            }
            C1161r7 c1161r7 = AbstractC1293u7.s8;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                if (this.f8747k.f9768w < ((Long) rVar.f444c.a(AbstractC1293u7.t8)).longValue()) {
                    if (!TextUtils.isEmpty(((Bq) eq.f7933b.f23488l).f7408n)) {
                        this.f8756t = ((Bq) eq.f7933b.f23488l).f7408n;
                    }
                    if (((Bq) eq.f7933b.f23488l).f7409o.length() > 0) {
                        this.f8757u = ((Bq) eq.f7933b.f23488l).f7409o;
                    }
                    Pl pl = this.f8747k;
                    JSONObject jSONObject = this.f8757u;
                    if (jSONObject != null) {
                        i6 = jSONObject.toString().length();
                    }
                    if (!TextUtils.isEmpty(this.f8756t)) {
                        i6 += this.f8756t.length();
                    }
                    long j6 = i6;
                    synchronized (pl) {
                        pl.f9768w += j6;
                    }
                    return;
                }
                this.f8761y = true;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
            Pl pl = this.f8747k;
            if (pl.f()) {
                pl.b(this.f8748l, this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Xh
    public final void t0(Sg sg) {
        Pl pl = this.f8747k;
        if (pl.f()) {
            this.f8752p = sg.f10207f;
            this.f8751o = Hl.f8627l;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
                pl.b(this.f8748l, this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Hh
    public final void z0(B1.A0 a02) {
        Pl pl = this.f8747k;
        if (pl.f()) {
            this.f8751o = Hl.f8628m;
            this.f8753q = a02;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w8)).booleanValue()) {
                pl.b(this.f8748l, this);
            }
        }
    }
}
