package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.fh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0653fh {

    /* renamed from: a, reason: collision with root package name */
    public final Q0.j f12133a;

    /* renamed from: b, reason: collision with root package name */
    public final Iq f12134b;

    /* renamed from: c, reason: collision with root package name */
    public final C1188rr f12135c;

    /* renamed from: d, reason: collision with root package name */
    public final C0337Nf f12136d;
    public final Xn e;

    /* renamed from: f, reason: collision with root package name */
    public final C1311ui f12137f;
    public Eq g;

    /* renamed from: h, reason: collision with root package name */
    public final C0679g6 f12138h;

    /* renamed from: i, reason: collision with root package name */
    public final P2.j f12139i;

    /* renamed from: j, reason: collision with root package name */
    public final Wv f12140j;

    /* renamed from: k, reason: collision with root package name */
    public final C0920lm f12141k;

    /* renamed from: l, reason: collision with root package name */
    public final C0833jn f12142l;

    /* renamed from: m, reason: collision with root package name */
    public final Qq f12143m;

    /* renamed from: n, reason: collision with root package name */
    public final Q0.j f12144n;

    public C0653fh(Q0.j jVar, Iq iq, C1188rr c1188rr, C0337Nf c0337Nf, Xn xn, C1311ui c1311ui, Eq eq, C0679g6 c0679g6, P2.j jVar2, Wv wv, C0920lm c0920lm, C0833jn c0833jn, Qq qq, Q0.j jVar3) {
        this.f12133a = jVar;
        this.f12134b = iq;
        this.f12135c = c1188rr;
        this.f12136d = c0337Nf;
        this.e = xn;
        this.f12137f = c1311ui;
        this.g = eq;
        this.f12138h = c0679g6;
        this.f12139i = jVar2;
        this.f12140j = wv;
        this.f12141k = c0920lm;
        this.f12142l = c0833jn;
        this.f12143m = qq;
        this.f12144n = jVar3;
    }

    public final C0925lr a(W2.a aVar) {
        C0679g6 o5 = this.f12135c.b(aVar, EnumC1057or.f13459o).m(new C0522ch(this)).o(this.e);
        C1161r7 c1161r7 = AbstractC1293u7.f14522T4;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            long intValue = ((Integer) rVar.f444c.a(AbstractC1293u7.f14527U4)).intValue();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            o5 = o5.u(intValue);
        }
        return o5.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x015f, code lost:
    
        if (r8.c(r0, r4, r6) == false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0925lr b() {
        W2.a N5;
        String a6;
        String str;
        B1.V0 v02 = this.f12134b.f8777d;
        if (v02.f343H == null && v02.f338C == null) {
            return c(this.f12139i.c());
        }
        C1188rr c1188rr = this.f12135c;
        Q0.j jVar = this.f12133a;
        EnumC1057or enumC1057or = EnumC1057or.f13454J;
        String str2 = ((Iq) jVar.f2695d).f8777d.f343H;
        if (!TextUtils.isEmpty(str2)) {
            String q5 = Q0.j.q(str2);
            C1161r7 c1161r7 = AbstractC1293u7.v6;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && q5.isEmpty()) {
                int lastIndexOf = str2.lastIndexOf("&request_id=");
                q5 = lastIndexOf != -1 ? str2.substring(lastIndexOf + 12) : "";
            }
            if (TextUtils.isEmpty(q5)) {
                N5 = At.N(new Xl(15, "Invalid ad string."));
            } else {
                if (((Boolean) rVar.f444c.a(AbstractC1293u7.L6)).booleanValue()) {
                    synchronized (jVar.f2698i) {
                        K1.y yVar = (K1.y) ((C1308uf) jVar.f2692a).f14808J.e();
                        a6 = yVar.a(q5, (C0788il) jVar.f2697h);
                        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                            str2 = Q0.j.s(str2, q5, a6, (C0788il) jVar.f2697h);
                        }
                        String str3 = str2;
                        try {
                            str = new JSONObject(str3).optString("render_id", "");
                        } catch (JSONException unused) {
                            str = "";
                        }
                        String str4 = str;
                        String str5 = null;
                        int i6 = 0;
                        if (!TextUtils.isEmpty(str4)) {
                            String str6 = "";
                            try {
                                str6 = new String(Base64.decode(str4, 0), StandardCharsets.UTF_8);
                            } catch (IllegalArgumentException e) {
                                com.google.android.gms.ads.internal.util.E.k("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(str4)));
                                A1.r.f67A.g.i("PreloadedLoader.decodeRenderId", e);
                            }
                            List v5 = Cl.q(new C1454xt(':')).v(str6);
                            if (v5.size() == 2) {
                                str5 = (String) v5.get(0);
                                i6 = Integer.parseInt((String) v5.get(1));
                            } else {
                                com.google.android.gms.ads.internal.util.E.k("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(str4)));
                            }
                        }
                        Pair pair = new Pair(str5, Integer.valueOf(i6));
                        String str7 = (String) pair.first;
                        int intValue = ((Integer) pair.second).intValue();
                        if (!TextUtils.isEmpty(str7) && intValue > 0) {
                            if (yVar.d(q5, str7)) {
                                N5 = At.N(new Xl(10, "The ad has already been shown."));
                            }
                        }
                        yVar.b(q5);
                        str2 = str3;
                    }
                } else {
                    a6 = ((K1.y) ((C1308uf) jVar.f2692a).f14808J.e()).a(q5, (C0788il) jVar.f2697h);
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        str2 = Q0.j.s(str2, q5, a6, (C0788il) jVar.f2697h);
                    }
                }
                if (!TextUtils.isEmpty(a6)) {
                    N5 = jVar.o(str2, jVar.p(a6));
                }
            }
            return new C0679g6(c1188rr, enumC1057or, null, C1188rr.f14022d, Collections.EMPTY_LIST, N5).a();
        }
        B1.N n2 = ((Iq) jVar.f2695d).f8777d.f338C;
        if (n2 != null) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.k6)).booleanValue()) {
                String str8 = n2.f325k;
                String str9 = n2.f326l;
                String q6 = Q0.j.q(str8);
                String q7 = Q0.j.q(str9);
                if (!TextUtils.isEmpty(q7) && q6.equals(q7)) {
                    ((K1.y) ((C1308uf) jVar.f2692a).f14808J.e()).b(q6);
                    ((C0788il) jVar.f2697h).f12534a.put("request_id", q6);
                } else {
                    ((C0788il) jVar.f2697h).f12534a.put("ridmm", "true");
                }
            }
            N5 = jVar.o(n2.f325k, jVar.p(n2.f326l));
            return new C0679g6(c1188rr, enumC1057or, null, C1188rr.f14022d, Collections.EMPTY_LIST, N5).a();
        }
        N5 = At.N(new Xl(14, "Mismatch request IDs."));
        return new C0679g6(c1188rr, enumC1057or, null, C1188rr.f14022d, Collections.EMPTY_LIST, N5).a();
    }

    public final C0925lr c(W2.a aVar) {
        int i6 = 1;
        Eq eq = this.g;
        if (eq != null) {
            return new C0679g6(this.f12135c, EnumC1057or.f13458n, null, C1188rr.f14022d, Collections.EMPTY_LIST, At.Q(eq)).a();
        }
        C0679g6 c0679g6 = A1.r.f67A.f74i;
        c0679g6.getClass();
        C1161r7 c1161r7 = AbstractC1293u7.f14487N3;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            synchronized (c0679g6.f12240m) {
                try {
                    c0679g6.y();
                    ScheduledFuture scheduledFuture = (ScheduledFuture) c0679g6.f12238k;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    c0679g6.f12238k = AbstractC0257Bd.f7312d.schedule((G4) c0679g6.f12239l, ((Long) rVar.f444c.a(AbstractC1293u7.f14492O3)).longValue(), TimeUnit.MILLISECONDS);
                } finally {
                }
            }
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.Ca)).booleanValue() && !((Boolean) AbstractC0463b8.f11451c.t()).booleanValue()) {
            C1500yv Z5 = At.Z(aVar, new D9(4, this.f12143m), this.f12140j);
            C0925lr a6 = this.f12135c.b(Z5, EnumC1057or.f13461q).o(new D9(5, this.f12138h)).a();
            return this.f12135c.a(EnumC1057or.f13458n, aVar, Z5, a6).m(new CallableC0566dh(this, aVar, Z5, a6, 0)).o(new C0373Tf(i6)).a();
        }
        return this.f12135c.b(aVar, EnumC1057or.f13458n).o(new D9(6, this.f12141k)).a();
    }
}
