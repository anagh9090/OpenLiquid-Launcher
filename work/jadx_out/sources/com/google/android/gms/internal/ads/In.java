package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import q3.C2030b;
import u1.C2149e;

/* loaded from: classes.dex */
public final class In implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final C1089pf f8766a;

    /* renamed from: b, reason: collision with root package name */
    public final C0250Ad f8767b;

    /* renamed from: c, reason: collision with root package name */
    public final Qq f8768c;

    /* renamed from: d, reason: collision with root package name */
    public final Sq f8769d;
    public final Gk e;

    public In(C1089pf c1089pf, C0250Ad c0250Ad, Qq qq, Sq sq, Gk gk) {
        this.f8766a = c1089pf;
        this.f8767b = c0250Ad;
        this.f8768c = qq;
        this.f8769d = sq;
        this.e = gk;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        W2.a a6 = this.f8769d.a();
        C1215sa c1215sa = new C1215sa(13, this, c1539zq);
        C0250Ad c0250Ad = this.f8767b;
        return At.Z(At.Z(a6, c1215sa, c0250Ad), new Yg(this, eq, c1539zq, 7), c0250Ad);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        Cq cq = c1539zq.f15976s;
        if (cq != null && cq.f7561c != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x011d  */
    /* JADX WARN: Type inference failed for: r2v29, types: [com.google.android.gms.internal.ads.Bv, com.google.android.gms.internal.ads.Kv] */
    /* JADX WARN: Type inference failed for: r2v30, types: [com.google.android.gms.internal.ads.Bv, com.google.android.gms.internal.ads.Kv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Kv c(final Eq eq, final C1539zq c1539zq, final JSONObject jSONObject) {
        W2.a aVar;
        W2.a aVar2;
        C0250Ad c0250Ad;
        C0874kk c0874kk;
        String str;
        C1119q8 c1119q8;
        W2.a aVar3;
        int i6;
        B1.Y0 y02;
        JSONObject optJSONObject;
        W2.a L5;
        JSONObject n02;
        JSONObject optJSONObject2;
        W2.a aVar4;
        W2.a c6;
        JSONArray optJSONArray;
        Wv wv;
        W2.a X5;
        JSONArray jSONArray;
        int i7;
        Future future;
        W2.a Z5;
        boolean z5;
        C1500yv Z6;
        C1539zq c1539zq2 = c1539zq;
        final W2.a a6 = this.f8769d.a();
        Qq qq = this.f8768c;
        CallableC1398wh callableC1398wh = new CallableC1398wh(eq, c1539zq2, jSONObject, 1);
        C0250Ad c0250Ad2 = (C0250Ad) qq.f9900l;
        W2.a c7 = c0250Ad2.c(callableC1398wh);
        C0874kk c0874kk2 = (C0874kk) qq.f9901m;
        JSONArray optJSONArray2 = jSONObject.optJSONArray("images");
        C1119q8 c1119q82 = c0874kk2.f12823h;
        W2.a b2 = c0874kk2.b(optJSONArray2, c1119q82.f13773l, c1119q82.f13775n);
        C2030b c2030b = eq.f7933b;
        C1161r7 c1161r7 = AbstractC1293u7.c9;
        B1.r rVar = B1.r.f441d;
        if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            aVar3 = Tv.f10353l;
        } else {
            JSONArray optJSONArray3 = jSONObject.optJSONArray("images");
            if (optJSONArray3 == null || optJSONArray3.length() <= 0) {
                aVar = b2;
                aVar2 = c7;
                c0250Ad = c0250Ad2;
                c0874kk = c0874kk2;
                str = "images";
                c1119q8 = c1119q82;
                aVar3 = Tv.f10353l;
            } else {
                JSONObject optJSONObject3 = optJSONArray3.optJSONObject(0);
                if (optJSONObject3 == null) {
                    aVar3 = Tv.f10353l;
                } else {
                    String optString = optJSONObject3.optString("base_url");
                    String optString2 = optJSONObject3.optString("html");
                    int optInt = optJSONObject3.optInt("width", 0);
                    int optInt2 = optJSONObject3.optInt("height", 0);
                    if (optInt == 0) {
                        if (optInt2 != 0) {
                            i6 = 0;
                        } else {
                            y02 = B1.Y0.c();
                            if (!TextUtils.isEmpty(optString2)) {
                                aVar3 = Tv.f10353l;
                                c1539zq2 = c1539zq;
                                aVar = b2;
                                aVar2 = c7;
                                c0874kk = c0874kk2;
                                str = "images";
                                c1119q8 = c1119q82;
                                c0250Ad = c0250Ad2;
                            } else {
                                B1.Y0 y03 = y02;
                                c1119q8 = c1119q82;
                                c0250Ad = c0250Ad2;
                                aVar = b2;
                                str = "images";
                                aVar2 = c7;
                                c0874kk = c0874kk2;
                                c1539zq2 = c1539zq;
                                C1500yv Z7 = At.Z(Tv.f10353l, new C0787ik(c0874kk, y03, c1539zq, (Bq) c2030b.f23488l, optString, optString2, 0), AbstractC0257Bd.e);
                                aVar3 = At.Z(Z7, new C0744hk(Z7, 1), AbstractC0257Bd.f7313f);
                            }
                        }
                    } else {
                        i6 = optInt;
                    }
                    y02 = new B1.Y0(c0874kk2.f12818a, new C2149e(i6, optInt2));
                    if (!TextUtils.isEmpty(optString2)) {
                    }
                }
            }
            final W2.a a7 = c0874kk.a(jSONObject.optJSONObject("secondary_image"), c1119q8.f13773l);
            final W2.a a8 = c0874kk.a(jSONObject.optJSONObject("app_icon"), c1119q8.f13773l);
            optJSONObject = jSONObject.optJSONObject("attribution");
            if (optJSONObject != null) {
                L5 = Tv.f10353l;
            } else {
                JSONArray optJSONArray4 = optJSONObject.optJSONArray(str);
                JSONObject optJSONObject4 = optJSONObject.optJSONObject("image");
                if (optJSONArray4 == null && optJSONObject4 != null) {
                    optJSONArray4 = new JSONArray();
                    optJSONArray4.put(optJSONObject4);
                }
                C1544zv X6 = At.X(c0874kk.b(optJSONArray4, false, true), new C1128qa(1, c0874kk, optJSONObject), c0874kk.g);
                if (optJSONObject.optBoolean("require")) {
                    L5 = At.Z(X6, new D9(7, X6), AbstractC0257Bd.f7313f);
                } else {
                    L5 = At.L(X6, Exception.class, new C0373Tf(2), AbstractC0257Bd.f7313f);
                }
            }
            C2030b c2030b2 = eq.f7933b;
            String[] strArr = {"html_containers", "instream"};
            n02 = android.support.v4.media.session.i.n0(jSONObject, strArr);
            if (n02 != null) {
                optJSONObject2 = null;
            } else {
                optJSONObject2 = n02.optJSONObject(strArr[1]);
            }
            Bq bq = (Bq) c2030b2.f23488l;
            if (optJSONObject2 != null) {
                JSONObject optJSONObject5 = jSONObject.optJSONObject("video");
                if (optJSONObject5 == null) {
                    c6 = Tv.f10353l;
                } else {
                    String optString3 = optJSONObject5.optString("vast_xml");
                    C1161r7 c1161r72 = AbstractC1293u7.b9;
                    if (((Boolean) rVar.f444c.a(c1161r72)).booleanValue() && optJSONObject5.has("html")) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (TextUtils.isEmpty(optString3)) {
                        if (!z5) {
                            E1.k.h("Required field 'vast_xml' or 'html' is missing");
                            c6 = Tv.f10353l;
                        }
                    } else if (!z5) {
                        C1138qk c1138qk = c0874kk.f12824i;
                        c1138qk.getClass();
                        Tv tv = Tv.f10353l;
                        D9 d9 = new D9(8, c1138qk);
                        Executor executor = c1138qk.f13871b;
                        aVar4 = L5;
                        Z6 = At.Z(At.Z(tv, d9, executor), new C1215sa(5, c1138qk, optJSONObject5), executor);
                        c6 = At.L(At.a0(Z6, ((Integer) r13.a(AbstractC1293u7.f14673t3)).intValue(), TimeUnit.SECONDS, c0874kk.f12826k), Exception.class, new C0373Tf(2), AbstractC0257Bd.f7313f);
                    }
                    aVar4 = L5;
                    Z6 = c0874kk.c(optJSONObject5, c1539zq2, bq);
                    c6 = At.L(At.a0(Z6, ((Integer) r13.a(AbstractC1293u7.f14673t3)).intValue(), TimeUnit.SECONDS, c0874kk.f12826k), Exception.class, new C0373Tf(2), AbstractC0257Bd.f7313f);
                }
                aVar4 = L5;
            } else {
                aVar4 = L5;
                c6 = c0874kk.c(optJSONObject2, c1539zq2, bq);
            }
            final W2.a aVar5 = c6;
            C0339Ob c0339Ob = (C0339Ob) qq.f9902n;
            optJSONArray = jSONObject.optJSONArray("custom_assets");
            if (optJSONArray != null) {
                X5 = At.Q(Collections.EMPTY_LIST);
            } else {
                ArrayList arrayList = new ArrayList();
                int length = optJSONArray.length();
                int i8 = 0;
                while (true) {
                    wv = (Wv) c0339Ob.f9613l;
                    if (i8 >= length) {
                        break;
                    }
                    JSONObject optJSONObject6 = optJSONArray.optJSONObject(i8);
                    if (optJSONObject6 == null) {
                        future = Tv.f10353l;
                    } else {
                        String optString4 = optJSONObject6.optString("name");
                        if (optString4 == null) {
                            future = Tv.f10353l;
                        } else {
                            jSONArray = optJSONArray;
                            String optString5 = optJSONObject6.optString("type");
                            i7 = length;
                            if ("string".equals(optString5)) {
                                future = At.Q(new C0962mk(optString4, optJSONObject6.optString("string_value")));
                                arrayList.add(future);
                                i8++;
                                optJSONArray = jSONArray;
                                length = i7;
                            } else {
                                if ("image".equals(optString5)) {
                                    C0874kk c0874kk3 = (C0874kk) c0339Ob.f9614m;
                                    future = At.X(c0874kk3.a(optJSONObject6.optJSONObject("image_value"), c0874kk3.f12823h.f13773l), new C0770i9(optString4, 2), wv);
                                } else {
                                    future = Tv.f10353l;
                                }
                                arrayList.add(future);
                                i8++;
                                optJSONArray = jSONArray;
                                length = i7;
                            }
                        }
                    }
                    jSONArray = optJSONArray;
                    i7 = length;
                    arrayList.add(future);
                    i8++;
                    optJSONArray = jSONArray;
                    length = i7;
                }
                X5 = At.X(new Hv(AbstractC1191ru.m(arrayList), true), new C1375w1(8), wv);
            }
            final W2.a aVar6 = X5;
            if (jSONObject.optBoolean("enable_omid")) {
                Z5 = Tv.f10353l;
            } else {
                JSONObject optJSONObject7 = jSONObject.optJSONObject("omid_settings");
                if (optJSONObject7 == null) {
                    Z5 = Tv.f10353l;
                } else {
                    String optString6 = optJSONObject7.optString("omid_html");
                    if (TextUtils.isEmpty(optString6)) {
                        Z5 = Tv.f10353l;
                    } else {
                        Z5 = At.Z(Tv.f10353l, new C1215sa(c0874kk, optString6), AbstractC0257Bd.e);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            final W2.a aVar7 = aVar2;
            arrayList2.add(aVar7);
            final W2.a aVar8 = aVar;
            arrayList2.add(aVar8);
            arrayList2.add(aVar3);
            arrayList2.add(a7);
            arrayList2.add(a8);
            final W2.a aVar9 = aVar4;
            arrayList2.add(aVar9);
            arrayList2.add(aVar5);
            arrayList2.add(aVar6);
            if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
                arrayList2.add(Z5);
            }
            AbstractC1191ru m5 = AbstractC1191ru.m(arrayList2);
            final W2.a aVar10 = Z5;
            final W2.a aVar11 = aVar3;
            Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.fk
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AbstractC1191ru abstractC1191ru;
                    B1.F0 f0;
                    JSONObject optJSONObject8;
                    Gj gj = (Gj) W2.a.this.get();
                    List list = (List) aVar8.get();
                    synchronized (gj) {
                        gj.e = list;
                    }
                    gj.k((InterfaceC1470y8) a8.get());
                    gj.n((InterfaceC1470y8) a7.get());
                    gj.h((InterfaceC1250t8) aVar9.get());
                    JSONObject jSONObject2 = jSONObject;
                    JSONObject optJSONObject9 = jSONObject2.optJSONObject("mute");
                    if (optJSONObject9 == null) {
                        C1104pu c1104pu = AbstractC1191ru.f14031l;
                        abstractC1191ru = Iu.f8795o;
                    } else {
                        JSONArray optJSONArray5 = optJSONObject9.optJSONArray("reasons");
                        if (optJSONArray5 != null && optJSONArray5.length() > 0) {
                            ArrayList arrayList3 = new ArrayList();
                            for (int i9 = 0; i9 < optJSONArray5.length(); i9++) {
                                B1.F0 e = C0874kk.e(optJSONArray5.optJSONObject(i9));
                                if (e != null) {
                                    arrayList3.add(e);
                                }
                            }
                            abstractC1191ru = AbstractC1191ru.m(arrayList3);
                        } else {
                            C1104pu c1104pu2 = AbstractC1191ru.f14031l;
                            abstractC1191ru = Iu.f8795o;
                        }
                    }
                    gj.o(abstractC1191ru);
                    JSONObject optJSONObject10 = jSONObject2.optJSONObject("mute");
                    if (optJSONObject10 != null && (optJSONObject8 = optJSONObject10.optJSONObject("default_reason")) != null) {
                        f0 = C0874kk.e(optJSONObject8);
                    } else {
                        f0 = null;
                    }
                    gj.j(f0);
                    InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) aVar5.get();
                    if (interfaceC0306Ie != null) {
                        gj.y(interfaceC0306Ie);
                        gj.x(interfaceC0306Ie.L());
                        gj.w(interfaceC0306Ie.u());
                    }
                    InterfaceC0306Ie interfaceC0306Ie2 = (InterfaceC0306Ie) aVar11.get();
                    if (interfaceC0306Ie2 != null) {
                        gj.m(interfaceC0306Ie2);
                        gj.z(interfaceC0306Ie2.L());
                    }
                    W2.a aVar12 = aVar10;
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
                        gj.q(aVar12);
                        gj.s(new C0264Cd());
                    } else {
                        InterfaceC0306Ie interfaceC0306Ie3 = (InterfaceC0306Ie) aVar12.get();
                        if (interfaceC0306Ie3 != null) {
                            gj.p(interfaceC0306Ie3);
                        }
                    }
                    for (C0962mk c0962mk : (List) aVar6.get()) {
                        if (c0962mk.f13155a != 1) {
                            gj.l(c0962mk.f13156b, c0962mk.f13158d);
                        } else {
                            gj.u(c0962mk.f13156b, c0962mk.f13157c);
                        }
                    }
                    return gj;
                }
            };
            final ?? bv = new Bv(m5, false, false);
            bv.f9115z = new Jv(bv, callable, c0250Ad);
            bv.v();
            Iu n2 = AbstractC1191ru.n(new W2.a[]{a6, bv});
            Callable callable2 = new Callable() { // from class: com.google.android.gms.internal.ads.Hn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final int i9;
                    In in = In.this;
                    Kv kv = bv;
                    W2.a aVar12 = a6;
                    Eq eq2 = eq;
                    C1539zq c1539zq3 = c1539zq;
                    JSONObject jSONObject2 = jSONObject;
                    in.getClass();
                    Gj gj = (Gj) kv.get();
                    Dk dk = (Dk) aVar12.get();
                    Qq qq2 = new Qq(eq2, c1539zq3, (String) null);
                    C0922lo c0922lo = new C0922lo(27, gj);
                    C1049oj c1049oj = new C1049oj(14, jSONObject2, dk);
                    C1089pf c1089pf = in.f8766a;
                    C1089pf c1089pf2 = c1089pf.f13614c;
                    C1308uf c1308uf = c1089pf.f13611b;
                    C1430xC b6 = C1430xC.b(new C0695gf(c1308uf.f14839i0, 12));
                    C0435ah c0435ah = new C0435ah(qq2, 0);
                    C1268tj c1268tj = new C1268tj(c1049oj, 0);
                    C0655fj c0655fj = new C0655fj(C1430xC.b(new C0388Wc(c0435ah, c1268tj, 13)), 3);
                    C1430xC b7 = C1430xC.b(new C0385Vf(10, c0655fj));
                    C0957mf c0957mf = c1308uf.f14840j;
                    H5 h52 = AbstractC0821jb.f12666s;
                    int i10 = 1;
                    C1430xC b8 = C1430xC.b(new C0400Yc(c0957mf, b7, h52, i10));
                    C1430xC b9 = C1430xC.b(new C1090pg(b6, C1430xC.b(new C1045of(c1308uf.g, b8, i10)), c1308uf.f14829c, C1430xC.b(new E7(b8, b6, i10)), c1308uf.f14834f));
                    C1430xC b10 = C1430xC.b(new E7(b9, b7, 3));
                    C1430xC b11 = C1430xC.b(new C1354vh(c1089pf2.f13665v, c0435ah, 0));
                    C1430xC b12 = C1430xC.b(new C0741hh(b11, 12));
                    int i11 = DC.f7610c;
                    ArrayList arrayList3 = new ArrayList(1);
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(c1089pf2.f13584N0);
                    arrayList4.add(c1089pf2.f13586O0);
                    arrayList4.add(b10);
                    arrayList3.add(b12);
                    C1430xC b13 = C1430xC.b(new Dh(new DC(arrayList3, arrayList4), 3));
                    C1430xC b14 = C1430xC.b(AbstractC0821jb.f12663p);
                    C1430xC b15 = C1430xC.b(new E7(b14, c1308uf.f14829c, 10));
                    C0435ah c0435ah2 = new C0435ah(qq2, 3);
                    C0435ah c0435ah3 = new C0435ah(qq2, 2);
                    C0739hf c0739hf = c1308uf.g;
                    C1430xC b16 = C1430xC.b(new C0825jf(c0739hf, 12));
                    C1430xC b17 = C1430xC.b(AbstractC0821jb.f12669v);
                    C0695gf c0695gf = c1308uf.f14814P;
                    C1430xC c1430xC = c1308uf.f14815Q;
                    C1430xC c1430xC2 = c1308uf.f14831d;
                    C1430xC b18 = C1430xC.b(new C0565dg(c0739hf, c0695gf, b16, b17, c1430xC, c1430xC2));
                    C1430xC b19 = C1430xC.b(new C0826jg(c0739hf, c1308uf.f14829c, c1430xC2, c0435ah2, c0435ah, c1089pf2.f13676z0, C1430xC.b(new C0565dg(c1308uf.f14802D, c1308uf.f14803E, c0435ah, c0435ah3, b18, c1089pf2.e)), new Lj(2), new Lj(0), c1308uf.f14800B, c1089pf2.f13568F0, c1089pf2.e, c1089pf2.f13594S0));
                    C0741hh c0741hh = new C0741hh(b19, 1);
                    C0741hh c0741hh2 = new C0741hh(C1430xC.b(new C0388Wc(c0435ah, c1308uf.f14812N, 3)), 18);
                    ArrayList arrayList5 = new ArrayList(4);
                    ArrayList arrayList6 = new ArrayList(2);
                    arrayList5.add(c1089pf2.f13588P0);
                    arrayList6.add(c1089pf2.f13590Q0);
                    arrayList6.add(c1089pf2.f13592R0);
                    arrayList5.add(b15);
                    arrayList5.add(c0741hh);
                    arrayList5.add(c0741hh2);
                    C1430xC b20 = C1430xC.b(new Dh(new DC(arrayList5, arrayList6), 4));
                    C1430xC b21 = C1430xC.b(new C0657fl(c1308uf.g, c1308uf.f14826a0, c1308uf.f14860x, c0435ah2, c0435ah, c1308uf.f14802D, h52));
                    C1430xC b22 = C1430xC.b(new C0741hh(b21, 10));
                    C1430xC b23 = C1430xC.b(new E7(b14, c1308uf.f14829c, 9));
                    int i12 = 0;
                    C1430xC b24 = C1430xC.b(new C0741hh(C1430xC.b(new C0827jh(c1308uf.f14821W, c1089pf2.f13617d, i12)), 8));
                    C0741hh c0741hh3 = new C0741hh(b19, i12);
                    ArrayList arrayList7 = new ArrayList(5);
                    ArrayList arrayList8 = new ArrayList(3);
                    arrayList7.add(c1089pf2.f13596T0);
                    arrayList7.add(c1089pf2.U0);
                    arrayList8.add(c1089pf2.f13599V0);
                    arrayList8.add(c1089pf2.f13601W0);
                    arrayList7.add(b22);
                    arrayList7.add(b23);
                    arrayList8.add(b24);
                    arrayList7.add(c0741hh3);
                    C1430xC b25 = C1430xC.b(new Dh(new DC(arrayList7, arrayList8), 0));
                    C1430xC b26 = C1430xC.b(new E7(b9, b7, 2));
                    C1430xC b27 = C1430xC.b(new C0741hh(b21, 11));
                    C1430xC b28 = C1430xC.b(new E7(b14, c1308uf.f14829c, 12));
                    C1430xC b29 = C1430xC.b(new E7(b14, c1308uf.f14829c, 15));
                    C1430xC b30 = C1430xC.b(GA.f8271A);
                    C0655fj c0655fj2 = new C0655fj(b30, 6);
                    ArrayList arrayList9 = new ArrayList(2);
                    ArrayList arrayList10 = new ArrayList(1);
                    arrayList10.add(c1089pf2.f13613b1);
                    arrayList9.add(b29);
                    arrayList9.add(c0655fj2);
                    C0695gf c0695gf2 = new C0695gf(C1430xC.b(new C0388Wc(new DC(arrayList9, arrayList10), c0435ah, 11)), 19);
                    C0741hh c0741hh4 = new C0741hh(b19, 3);
                    C0385Vf c0385Vf = new C0385Vf(12, c0922lo);
                    C0655fj c0655fj3 = new C0655fj(C1430xC.b(new C0400Yc(c0385Vf, c0655fj, c1308uf.f14829c, 10)), 5);
                    ArrayList arrayList11 = new ArrayList(7);
                    ArrayList arrayList12 = new ArrayList(3);
                    arrayList11.add(c1089pf2.f13603X0);
                    arrayList11.add(c1089pf2.f13605Y0);
                    arrayList12.add(c1089pf2.f13607Z0);
                    arrayList12.add(c1089pf2.f13610a1);
                    arrayList12.add(b26);
                    arrayList11.add(b27);
                    arrayList11.add(b28);
                    arrayList11.add(c0695gf2);
                    arrayList11.add(c0741hh4);
                    arrayList11.add(c0655fj3);
                    C1430xC b31 = C1430xC.b(new Dh(new DC(arrayList11, arrayList12), 2));
                    C0741hh c0741hh5 = new C0741hh(b19, 5);
                    ArrayList arrayList13 = new ArrayList(1);
                    ArrayList arrayList14 = new ArrayList(1);
                    arrayList14.add(c1089pf2.f13616c1);
                    arrayList13.add(c0741hh5);
                    C1430xC b32 = C1430xC.b(new Dh(new DC(arrayList13, arrayList14), 18));
                    C0695gf c0695gf3 = new C0695gf(C1430xC.b(new C1354vh(c0435ah, c1308uf.f14803E)), 29);
                    ArrayList arrayList15 = new ArrayList(1);
                    new ArrayList(1).add(c1089pf2.f13619d1);
                    arrayList15.add(c0695gf3);
                    C1430xC b33 = C1430xC.b(new E7(b14, c1308uf.f14829c, 16));
                    ArrayList arrayList16 = new ArrayList(1);
                    ArrayList arrayList17 = new ArrayList(1);
                    arrayList17.add(c1089pf2.f13621e1);
                    arrayList16.add(b33);
                    C1430xC b34 = C1430xC.b(new Dh(new DC(arrayList16, arrayList17), 19));
                    C1430xC b35 = C1430xC.b(new C0741hh(b11, 13));
                    C0741hh c0741hh6 = new C0741hh(b19, 4);
                    ArrayList arrayList18 = new ArrayList(6);
                    ArrayList arrayList19 = new ArrayList(4);
                    arrayList18.add(c1089pf2.f13623f1);
                    arrayList19.add(c1089pf2.f13625g1);
                    arrayList18.add(c1089pf2.h1);
                    arrayList18.add(c1089pf2.f13630i1);
                    arrayList19.add(c1089pf2.j1);
                    arrayList19.add(c1089pf2.f13635k1);
                    arrayList19.add(c1089pf2.f13638l1);
                    arrayList18.add(c1089pf2.m1);
                    arrayList18.add(b35);
                    arrayList18.add(c0741hh6);
                    C1430xC b36 = C1430xC.b(new Dh(new DC(arrayList18, arrayList19), 5));
                    C0741hh c0741hh7 = new C0741hh(C1430xC.b(new C0695gf(b20, 18)), 7);
                    C1430xC b37 = C1430xC.b(new E7(b14, c1308uf.f14829c, 14));
                    ArrayList arrayList20 = new ArrayList(2);
                    ArrayList arrayList21 = new ArrayList(1);
                    arrayList21.add(c1089pf2.f13652q1);
                    arrayList20.add(c0741hh7);
                    arrayList20.add(b37);
                    C1430xC b38 = C1430xC.b(new Dh(new DC(arrayList20, arrayList21), 9));
                    List list = Collections.EMPTY_LIST;
                    new ArrayList(1).add(c1089pf2.f13655r1);
                    C1430xC b39 = C1430xC.b(new C0741hh(b21, 9));
                    ArrayList arrayList22 = new ArrayList(1);
                    List list2 = Collections.EMPTY_LIST;
                    arrayList22.add(b39);
                    C1430xC b40 = C1430xC.b(new E7(b14, c1308uf.f14829c, 11));
                    C0741hh c0741hh8 = new C0741hh(b19, 2);
                    ArrayList arrayList23 = new ArrayList(2);
                    new ArrayList(1).add(c1089pf2.f13658s1);
                    arrayList23.add(b40);
                    arrayList23.add(c0741hh8);
                    C1430xC b41 = C1430xC.b(new C0741hh(b21, 6));
                    ArrayList arrayList24 = new ArrayList(1);
                    List list3 = Collections.EMPTY_LIST;
                    arrayList24.add(b41);
                    C0435ah c0435ah4 = new C0435ah(qq2, 1);
                    C1090pg c1090pg = new C1090pg(c0435ah, c0435ah4, c1089pf2.f13673y, c0435ah3, c1089pf2.f13622f);
                    ArrayList arrayList25 = new ArrayList(1);
                    ArrayList arrayList26 = new ArrayList(1);
                    arrayList26.add(c1089pf2.f13664u1);
                    arrayList25.add(c1089pf2.f13667v1);
                    C1003nh c1003nh = new C1003nh(c0435ah2, c0435ah, b13, b36, c1089pf2.f13661t1, c1090pg, b14, new Dh(new DC(arrayList25, arrayList26), 6), b32);
                    C1268tj c1268tj2 = new C1268tj(c1049oj, 1);
                    C1430xC b42 = C1430xC.b(new Sj(c1268tj2, c1308uf.f14834f));
                    C1430xC b43 = C1430xC.b(new E7(b9, b7, 4));
                    List list4 = Collections.EMPTY_LIST;
                    ArrayList arrayList27 = new ArrayList(2);
                    arrayList27.add(c1089pf2.w1);
                    arrayList27.add(b43);
                    C1430xC b44 = C1430xC.b(new C0400Yc(c1089pf2.f13665v, new DC(list4, arrayList27), c0435ah, 9));
                    C1430xC c1430xC3 = c1089pf2.f13665v;
                    C1093pj c1093pj = c1089pf2.f13587P;
                    C1430xC c1430xC4 = c1308uf.f14800B;
                    C0957mf c0957mf2 = c1308uf.f14840j;
                    Ah ah = c1089pf2.f13617d;
                    C1430xC c1430xC5 = c1308uf.f14834f;
                    C0655fj c0655fj4 = new C0655fj(C1430xC.b(new C1224sj(c1430xC3, c1093pj, c1268tj, c1268tj2, c0385Vf, c1430xC4, b31, b25, b34, c0435ah, c0957mf2, ah, b9, b42, c1430xC5, b44, c1308uf.f14803E, c1089pf2.e, c1308uf.f14804F, b17)), 4);
                    C1430xC b45 = C1430xC.b(new C1312uj(c0957mf2, 0));
                    C1430xC c1430xC6 = c1308uf.f14829c;
                    C1430xC b46 = C1430xC.b(new C1356vj(b45, c1430xC6, c1430xC3, c1430xC5, 0));
                    C1430xC c1430xC7 = c1089pf2.f13570G0;
                    K1.k kVar = new K1.k(c1430xC7, (InterfaceC1474yC) c1268tj2, b46, (InterfaceC1474yC) c0655fj4, 7);
                    Sj sj = new Sj(c1430xC7, c1268tj2);
                    C1430xC b47 = C1430xC.b(new C0385Vf(11, new C1444xj(c0385Vf, 0)));
                    Pj pj = new Pj(c1308uf.f14814P, c1089pf2.f13617d, c0655fj, c0385Vf, kVar, sj, c1430xC6, b47);
                    C0484bm c0484bm = new C0484bm();
                    C1430xC b48 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 1));
                    C1430xC b49 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 0));
                    C1430xC b50 = C1430xC.b(new K1.k((InterfaceC1474yC) c0435ah4, (InterfaceC1474yC) c0484bm, (InterfaceC1474yC) c0385Vf, c1308uf.f14860x, 9));
                    C1430xC b51 = C1430xC.b(new C0388Wc(c0484bm, c0385Vf, 17));
                    C0739hf c0739hf2 = c1308uf.g;
                    C1430xC b52 = C1430xC.b(new K1.k(c0739hf2, c0385Vf, pj, c0484bm, 8));
                    C0484bm.a(c0484bm, C1430xC.b(new Dj(c1003nh, c1430xC6, c0385Vf, c0655fj4, pj, c0655fj, c1093pj, b48, b49, b50, b51, b52, new C0281Eg(c0739hf2, c1089pf2.f13617d, 2), c1308uf.f14800B, c0957mf2, c0739hf2, b47, b30, c1308uf.f14849n0)));
                    C1430xC b53 = C1430xC.b(new Pj(b25, b20, c1089pf2.f13672x1, b38, c1089pf2.f13649p1, c0435ah, c0435ah3, b18, 2));
                    C1430xC b54 = C1430xC.b(new C1356vj(c1308uf.f14829c, b46, C1430xC.b(new C1354vh(c1089pf2.f13665v, c0435ah, 2)), b18, 1));
                    C1430xC b55 = C1430xC.b(new C1485yg(b25, b20, c1089pf2.f13672x1, b38, c1089pf2.f13649p1, b34, c1308uf.f14860x, c1308uf.f14803E, c1308uf.f14802D, b18));
                    Kj kj = (Kj) c1089pf2.f13608a.f13419l;
                    Ct.C(kj);
                    Ct.C(gj);
                    Ct.C(dk);
                    C0428aa c0428aa = new C0428aa(kj, gj, dk, C1430xC.a(b52));
                    if (((N8) c0428aa.f11327l) != null) {
                        ((Dk) c0428aa.f11328m).c("/nativeAdCustomClick", c0428aa);
                    }
                    Ak ak = (Ak) b53.e();
                    Sh sh = ak.f7207b;
                    C1489yk c1489yk = dk.f7798a;
                    Objects.requireNonNull(sh);
                    c1489yk.a(ak.f7206a, ak.f7208c, ak.f7209d, ak.e, new C1533zk(0, sh));
                    C1539zq c1539zq4 = ak.f7210f;
                    Bq bq2 = ak.g;
                    C0521cg c0521cg = ak.f7211h;
                    synchronized (dk) {
                        C1544zv c1544zv = dk.f7808m;
                        if (c1544zv != null) {
                            C2030b c2030b3 = new C2030b(dk, c1539zq4, bq2, c0521cg);
                            c1544zv.a(new Rv(0, c1544zv, c2030b3), dk.e);
                        }
                    }
                    final C1094pk c1094pk = (C1094pk) b54.e();
                    InterfaceC0306Ie R5 = gj.R();
                    c1094pk.getClass();
                    if (R5 != null) {
                        View L6 = R5.L();
                        Pi pi = c1094pk.f13690c;
                        pi.i1(L6);
                        C1006nk c1006nk = new C1006nk(R5, 0);
                        Executor executor2 = c1094pk.f13688a;
                        pi.f1(c1006nk, executor2);
                        pi.f1(new C1006nk(R5, 1), executor2);
                        C1134qg c1134qg = c1094pk.f13689b;
                        pi.f1(c1134qg, executor2);
                        c1134qg.f13841k = R5;
                        C0390We J2 = R5.J();
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.i9)).booleanValue() && J2 != null) {
                            J2.j("/click");
                            Ri ri = J2.f10830u;
                            C0521cg c0521cg2 = c1094pk.f13691d;
                            i9 = 0;
                            J2.a("/click", new C0812j9(0, ri, c0521cg2));
                            J2.f(c0521cg2, null, null);
                        } else {
                            i9 = 0;
                        }
                        R5.K0("/trackActiveViewUnit", new InterfaceC0944m9() { // from class: com.google.android.gms.internal.ads.ok
                            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
                            public final void f(Object obj, Map map) {
                                switch (i9) {
                                    case 0:
                                        C1134qg c1134qg2 = c1094pk.f13689b;
                                        c1134qg2.f13845o = true;
                                        c1134qg2.a();
                                        return;
                                    default:
                                        c1094pk.f13689b.f13845o = false;
                                        return;
                                }
                            }
                        });
                        final int i13 = 1;
                        R5.K0("/untrackActiveViewUnit", new InterfaceC0944m9() { // from class: com.google.android.gms.internal.ads.ok
                            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
                            public final void f(Object obj, Map map) {
                                switch (i13) {
                                    case 0:
                                        C1134qg c1134qg2 = c1094pk.f13689b;
                                        c1134qg2.f13845o = true;
                                        c1134qg2.a();
                                        return;
                                    default:
                                        c1094pk.f13689b.f13845o = false;
                                        return;
                                }
                            }
                        });
                    }
                    ((Fk) b55.e()).a(in.e, gj.P());
                    return (Cj) c0484bm.e();
                }
            };
            ?? bv2 = new Bv(n2, true, false);
            bv2.f9115z = new Jv(bv2, callable2, this.f8767b);
            bv2.v();
            return bv2;
        }
        aVar = b2;
        aVar2 = c7;
        c0250Ad = c0250Ad2;
        c0874kk = c0874kk2;
        str = "images";
        c1119q8 = c1119q82;
        final W2.a a72 = c0874kk.a(jSONObject.optJSONObject("secondary_image"), c1119q8.f13773l);
        final W2.a a82 = c0874kk.a(jSONObject.optJSONObject("app_icon"), c1119q8.f13773l);
        optJSONObject = jSONObject.optJSONObject("attribution");
        if (optJSONObject != null) {
        }
        C2030b c2030b22 = eq.f7933b;
        String[] strArr2 = {"html_containers", "instream"};
        n02 = android.support.v4.media.session.i.n0(jSONObject, strArr2);
        if (n02 != null) {
        }
        Bq bq2 = (Bq) c2030b22.f23488l;
        if (optJSONObject2 != null) {
        }
        final W2.a aVar52 = c6;
        C0339Ob c0339Ob2 = (C0339Ob) qq.f9902n;
        optJSONArray = jSONObject.optJSONArray("custom_assets");
        if (optJSONArray != null) {
        }
        final W2.a aVar62 = X5;
        if (jSONObject.optBoolean("enable_omid")) {
        }
        ArrayList arrayList22 = new ArrayList();
        final W2.a aVar72 = aVar2;
        arrayList22.add(aVar72);
        final W2.a aVar82 = aVar;
        arrayList22.add(aVar82);
        arrayList22.add(aVar3);
        arrayList22.add(a72);
        arrayList22.add(a82);
        final W2.a aVar92 = aVar4;
        arrayList22.add(aVar92);
        arrayList22.add(aVar52);
        arrayList22.add(aVar62);
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
        }
        AbstractC1191ru m52 = AbstractC1191ru.m(arrayList22);
        final W2.a aVar102 = Z5;
        final W2.a aVar112 = aVar3;
        Callable callable3 = new Callable() { // from class: com.google.android.gms.internal.ads.fk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AbstractC1191ru abstractC1191ru;
                B1.F0 f0;
                JSONObject optJSONObject8;
                Gj gj = (Gj) W2.a.this.get();
                List list = (List) aVar82.get();
                synchronized (gj) {
                    gj.e = list;
                }
                gj.k((InterfaceC1470y8) a82.get());
                gj.n((InterfaceC1470y8) a72.get());
                gj.h((InterfaceC1250t8) aVar92.get());
                JSONObject jSONObject2 = jSONObject;
                JSONObject optJSONObject9 = jSONObject2.optJSONObject("mute");
                if (optJSONObject9 == null) {
                    C1104pu c1104pu = AbstractC1191ru.f14031l;
                    abstractC1191ru = Iu.f8795o;
                } else {
                    JSONArray optJSONArray5 = optJSONObject9.optJSONArray("reasons");
                    if (optJSONArray5 != null && optJSONArray5.length() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i9 = 0; i9 < optJSONArray5.length(); i9++) {
                            B1.F0 e = C0874kk.e(optJSONArray5.optJSONObject(i9));
                            if (e != null) {
                                arrayList3.add(e);
                            }
                        }
                        abstractC1191ru = AbstractC1191ru.m(arrayList3);
                    } else {
                        C1104pu c1104pu2 = AbstractC1191ru.f14031l;
                        abstractC1191ru = Iu.f8795o;
                    }
                }
                gj.o(abstractC1191ru);
                JSONObject optJSONObject10 = jSONObject2.optJSONObject("mute");
                if (optJSONObject10 != null && (optJSONObject8 = optJSONObject10.optJSONObject("default_reason")) != null) {
                    f0 = C0874kk.e(optJSONObject8);
                } else {
                    f0 = null;
                }
                gj.j(f0);
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) aVar52.get();
                if (interfaceC0306Ie != null) {
                    gj.y(interfaceC0306Ie);
                    gj.x(interfaceC0306Ie.L());
                    gj.w(interfaceC0306Ie.u());
                }
                InterfaceC0306Ie interfaceC0306Ie2 = (InterfaceC0306Ie) aVar112.get();
                if (interfaceC0306Ie2 != null) {
                    gj.m(interfaceC0306Ie2);
                    gj.z(interfaceC0306Ie2.L());
                }
                W2.a aVar12 = aVar102;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14454H4)).booleanValue()) {
                    gj.q(aVar12);
                    gj.s(new C0264Cd());
                } else {
                    InterfaceC0306Ie interfaceC0306Ie3 = (InterfaceC0306Ie) aVar12.get();
                    if (interfaceC0306Ie3 != null) {
                        gj.p(interfaceC0306Ie3);
                    }
                }
                for (C0962mk c0962mk : (List) aVar62.get()) {
                    if (c0962mk.f13155a != 1) {
                        gj.l(c0962mk.f13156b, c0962mk.f13158d);
                    } else {
                        gj.u(c0962mk.f13156b, c0962mk.f13157c);
                    }
                }
                return gj;
            }
        };
        final Kv bv3 = new Bv(m52, false, false);
        bv3.f9115z = new Jv(bv3, callable3, c0250Ad);
        bv3.v();
        Iu n22 = AbstractC1191ru.n(new W2.a[]{a6, bv3});
        Callable callable22 = new Callable() { // from class: com.google.android.gms.internal.ads.Hn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                final int i9;
                In in = In.this;
                Kv kv = bv3;
                W2.a aVar12 = a6;
                Eq eq2 = eq;
                C1539zq c1539zq3 = c1539zq;
                JSONObject jSONObject2 = jSONObject;
                in.getClass();
                Gj gj = (Gj) kv.get();
                Dk dk = (Dk) aVar12.get();
                Qq qq2 = new Qq(eq2, c1539zq3, (String) null);
                C0922lo c0922lo = new C0922lo(27, gj);
                C1049oj c1049oj = new C1049oj(14, jSONObject2, dk);
                C1089pf c1089pf = in.f8766a;
                C1089pf c1089pf2 = c1089pf.f13614c;
                C1308uf c1308uf = c1089pf.f13611b;
                C1430xC b6 = C1430xC.b(new C0695gf(c1308uf.f14839i0, 12));
                C0435ah c0435ah = new C0435ah(qq2, 0);
                C1268tj c1268tj = new C1268tj(c1049oj, 0);
                C0655fj c0655fj = new C0655fj(C1430xC.b(new C0388Wc(c0435ah, c1268tj, 13)), 3);
                C1430xC b7 = C1430xC.b(new C0385Vf(10, c0655fj));
                C0957mf c0957mf = c1308uf.f14840j;
                H5 h52 = AbstractC0821jb.f12666s;
                int i10 = 1;
                C1430xC b8 = C1430xC.b(new C0400Yc(c0957mf, b7, h52, i10));
                C1430xC b9 = C1430xC.b(new C1090pg(b6, C1430xC.b(new C1045of(c1308uf.g, b8, i10)), c1308uf.f14829c, C1430xC.b(new E7(b8, b6, i10)), c1308uf.f14834f));
                C1430xC b10 = C1430xC.b(new E7(b9, b7, 3));
                C1430xC b11 = C1430xC.b(new C1354vh(c1089pf2.f13665v, c0435ah, 0));
                C1430xC b12 = C1430xC.b(new C0741hh(b11, 12));
                int i11 = DC.f7610c;
                ArrayList arrayList3 = new ArrayList(1);
                ArrayList arrayList4 = new ArrayList(3);
                arrayList4.add(c1089pf2.f13584N0);
                arrayList4.add(c1089pf2.f13586O0);
                arrayList4.add(b10);
                arrayList3.add(b12);
                C1430xC b13 = C1430xC.b(new Dh(new DC(arrayList3, arrayList4), 3));
                C1430xC b14 = C1430xC.b(AbstractC0821jb.f12663p);
                C1430xC b15 = C1430xC.b(new E7(b14, c1308uf.f14829c, 10));
                C0435ah c0435ah2 = new C0435ah(qq2, 3);
                C0435ah c0435ah3 = new C0435ah(qq2, 2);
                C0739hf c0739hf = c1308uf.g;
                C1430xC b16 = C1430xC.b(new C0825jf(c0739hf, 12));
                C1430xC b17 = C1430xC.b(AbstractC0821jb.f12669v);
                C0695gf c0695gf = c1308uf.f14814P;
                C1430xC c1430xC = c1308uf.f14815Q;
                C1430xC c1430xC2 = c1308uf.f14831d;
                C1430xC b18 = C1430xC.b(new C0565dg(c0739hf, c0695gf, b16, b17, c1430xC, c1430xC2));
                C1430xC b19 = C1430xC.b(new C0826jg(c0739hf, c1308uf.f14829c, c1430xC2, c0435ah2, c0435ah, c1089pf2.f13676z0, C1430xC.b(new C0565dg(c1308uf.f14802D, c1308uf.f14803E, c0435ah, c0435ah3, b18, c1089pf2.e)), new Lj(2), new Lj(0), c1308uf.f14800B, c1089pf2.f13568F0, c1089pf2.e, c1089pf2.f13594S0));
                C0741hh c0741hh = new C0741hh(b19, 1);
                C0741hh c0741hh2 = new C0741hh(C1430xC.b(new C0388Wc(c0435ah, c1308uf.f14812N, 3)), 18);
                ArrayList arrayList5 = new ArrayList(4);
                ArrayList arrayList6 = new ArrayList(2);
                arrayList5.add(c1089pf2.f13588P0);
                arrayList6.add(c1089pf2.f13590Q0);
                arrayList6.add(c1089pf2.f13592R0);
                arrayList5.add(b15);
                arrayList5.add(c0741hh);
                arrayList5.add(c0741hh2);
                C1430xC b20 = C1430xC.b(new Dh(new DC(arrayList5, arrayList6), 4));
                C1430xC b21 = C1430xC.b(new C0657fl(c1308uf.g, c1308uf.f14826a0, c1308uf.f14860x, c0435ah2, c0435ah, c1308uf.f14802D, h52));
                C1430xC b22 = C1430xC.b(new C0741hh(b21, 10));
                C1430xC b23 = C1430xC.b(new E7(b14, c1308uf.f14829c, 9));
                int i12 = 0;
                C1430xC b24 = C1430xC.b(new C0741hh(C1430xC.b(new C0827jh(c1308uf.f14821W, c1089pf2.f13617d, i12)), 8));
                C0741hh c0741hh3 = new C0741hh(b19, i12);
                ArrayList arrayList7 = new ArrayList(5);
                ArrayList arrayList8 = new ArrayList(3);
                arrayList7.add(c1089pf2.f13596T0);
                arrayList7.add(c1089pf2.U0);
                arrayList8.add(c1089pf2.f13599V0);
                arrayList8.add(c1089pf2.f13601W0);
                arrayList7.add(b22);
                arrayList7.add(b23);
                arrayList8.add(b24);
                arrayList7.add(c0741hh3);
                C1430xC b25 = C1430xC.b(new Dh(new DC(arrayList7, arrayList8), 0));
                C1430xC b26 = C1430xC.b(new E7(b9, b7, 2));
                C1430xC b27 = C1430xC.b(new C0741hh(b21, 11));
                C1430xC b28 = C1430xC.b(new E7(b14, c1308uf.f14829c, 12));
                C1430xC b29 = C1430xC.b(new E7(b14, c1308uf.f14829c, 15));
                C1430xC b30 = C1430xC.b(GA.f8271A);
                C0655fj c0655fj2 = new C0655fj(b30, 6);
                ArrayList arrayList9 = new ArrayList(2);
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(c1089pf2.f13613b1);
                arrayList9.add(b29);
                arrayList9.add(c0655fj2);
                C0695gf c0695gf2 = new C0695gf(C1430xC.b(new C0388Wc(new DC(arrayList9, arrayList10), c0435ah, 11)), 19);
                C0741hh c0741hh4 = new C0741hh(b19, 3);
                C0385Vf c0385Vf = new C0385Vf(12, c0922lo);
                C0655fj c0655fj3 = new C0655fj(C1430xC.b(new C0400Yc(c0385Vf, c0655fj, c1308uf.f14829c, 10)), 5);
                ArrayList arrayList11 = new ArrayList(7);
                ArrayList arrayList12 = new ArrayList(3);
                arrayList11.add(c1089pf2.f13603X0);
                arrayList11.add(c1089pf2.f13605Y0);
                arrayList12.add(c1089pf2.f13607Z0);
                arrayList12.add(c1089pf2.f13610a1);
                arrayList12.add(b26);
                arrayList11.add(b27);
                arrayList11.add(b28);
                arrayList11.add(c0695gf2);
                arrayList11.add(c0741hh4);
                arrayList11.add(c0655fj3);
                C1430xC b31 = C1430xC.b(new Dh(new DC(arrayList11, arrayList12), 2));
                C0741hh c0741hh5 = new C0741hh(b19, 5);
                ArrayList arrayList13 = new ArrayList(1);
                ArrayList arrayList14 = new ArrayList(1);
                arrayList14.add(c1089pf2.f13616c1);
                arrayList13.add(c0741hh5);
                C1430xC b32 = C1430xC.b(new Dh(new DC(arrayList13, arrayList14), 18));
                C0695gf c0695gf3 = new C0695gf(C1430xC.b(new C1354vh(c0435ah, c1308uf.f14803E)), 29);
                ArrayList arrayList15 = new ArrayList(1);
                new ArrayList(1).add(c1089pf2.f13619d1);
                arrayList15.add(c0695gf3);
                C1430xC b33 = C1430xC.b(new E7(b14, c1308uf.f14829c, 16));
                ArrayList arrayList16 = new ArrayList(1);
                ArrayList arrayList17 = new ArrayList(1);
                arrayList17.add(c1089pf2.f13621e1);
                arrayList16.add(b33);
                C1430xC b34 = C1430xC.b(new Dh(new DC(arrayList16, arrayList17), 19));
                C1430xC b35 = C1430xC.b(new C0741hh(b11, 13));
                C0741hh c0741hh6 = new C0741hh(b19, 4);
                ArrayList arrayList18 = new ArrayList(6);
                ArrayList arrayList19 = new ArrayList(4);
                arrayList18.add(c1089pf2.f13623f1);
                arrayList19.add(c1089pf2.f13625g1);
                arrayList18.add(c1089pf2.h1);
                arrayList18.add(c1089pf2.f13630i1);
                arrayList19.add(c1089pf2.j1);
                arrayList19.add(c1089pf2.f13635k1);
                arrayList19.add(c1089pf2.f13638l1);
                arrayList18.add(c1089pf2.m1);
                arrayList18.add(b35);
                arrayList18.add(c0741hh6);
                C1430xC b36 = C1430xC.b(new Dh(new DC(arrayList18, arrayList19), 5));
                C0741hh c0741hh7 = new C0741hh(C1430xC.b(new C0695gf(b20, 18)), 7);
                C1430xC b37 = C1430xC.b(new E7(b14, c1308uf.f14829c, 14));
                ArrayList arrayList20 = new ArrayList(2);
                ArrayList arrayList21 = new ArrayList(1);
                arrayList21.add(c1089pf2.f13652q1);
                arrayList20.add(c0741hh7);
                arrayList20.add(b37);
                C1430xC b38 = C1430xC.b(new Dh(new DC(arrayList20, arrayList21), 9));
                List list = Collections.EMPTY_LIST;
                new ArrayList(1).add(c1089pf2.f13655r1);
                C1430xC b39 = C1430xC.b(new C0741hh(b21, 9));
                ArrayList arrayList222 = new ArrayList(1);
                List list2 = Collections.EMPTY_LIST;
                arrayList222.add(b39);
                C1430xC b40 = C1430xC.b(new E7(b14, c1308uf.f14829c, 11));
                C0741hh c0741hh8 = new C0741hh(b19, 2);
                ArrayList arrayList23 = new ArrayList(2);
                new ArrayList(1).add(c1089pf2.f13658s1);
                arrayList23.add(b40);
                arrayList23.add(c0741hh8);
                C1430xC b41 = C1430xC.b(new C0741hh(b21, 6));
                ArrayList arrayList24 = new ArrayList(1);
                List list3 = Collections.EMPTY_LIST;
                arrayList24.add(b41);
                C0435ah c0435ah4 = new C0435ah(qq2, 1);
                C1090pg c1090pg = new C1090pg(c0435ah, c0435ah4, c1089pf2.f13673y, c0435ah3, c1089pf2.f13622f);
                ArrayList arrayList25 = new ArrayList(1);
                ArrayList arrayList26 = new ArrayList(1);
                arrayList26.add(c1089pf2.f13664u1);
                arrayList25.add(c1089pf2.f13667v1);
                C1003nh c1003nh = new C1003nh(c0435ah2, c0435ah, b13, b36, c1089pf2.f13661t1, c1090pg, b14, new Dh(new DC(arrayList25, arrayList26), 6), b32);
                C1268tj c1268tj2 = new C1268tj(c1049oj, 1);
                C1430xC b42 = C1430xC.b(new Sj(c1268tj2, c1308uf.f14834f));
                C1430xC b43 = C1430xC.b(new E7(b9, b7, 4));
                List list4 = Collections.EMPTY_LIST;
                ArrayList arrayList27 = new ArrayList(2);
                arrayList27.add(c1089pf2.w1);
                arrayList27.add(b43);
                C1430xC b44 = C1430xC.b(new C0400Yc(c1089pf2.f13665v, new DC(list4, arrayList27), c0435ah, 9));
                C1430xC c1430xC3 = c1089pf2.f13665v;
                C1093pj c1093pj = c1089pf2.f13587P;
                C1430xC c1430xC4 = c1308uf.f14800B;
                C0957mf c0957mf2 = c1308uf.f14840j;
                Ah ah = c1089pf2.f13617d;
                C1430xC c1430xC5 = c1308uf.f14834f;
                C0655fj c0655fj4 = new C0655fj(C1430xC.b(new C1224sj(c1430xC3, c1093pj, c1268tj, c1268tj2, c0385Vf, c1430xC4, b31, b25, b34, c0435ah, c0957mf2, ah, b9, b42, c1430xC5, b44, c1308uf.f14803E, c1089pf2.e, c1308uf.f14804F, b17)), 4);
                C1430xC b45 = C1430xC.b(new C1312uj(c0957mf2, 0));
                C1430xC c1430xC6 = c1308uf.f14829c;
                C1430xC b46 = C1430xC.b(new C1356vj(b45, c1430xC6, c1430xC3, c1430xC5, 0));
                C1430xC c1430xC7 = c1089pf2.f13570G0;
                K1.k kVar = new K1.k(c1430xC7, (InterfaceC1474yC) c1268tj2, b46, (InterfaceC1474yC) c0655fj4, 7);
                Sj sj = new Sj(c1430xC7, c1268tj2);
                C1430xC b47 = C1430xC.b(new C0385Vf(11, new C1444xj(c0385Vf, 0)));
                Pj pj = new Pj(c1308uf.f14814P, c1089pf2.f13617d, c0655fj, c0385Vf, kVar, sj, c1430xC6, b47);
                C0484bm c0484bm = new C0484bm();
                C1430xC b48 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 1));
                C1430xC b49 = C1430xC.b(new C1313uk(c0435ah4, c0484bm, c0385Vf, 0));
                C1430xC b50 = C1430xC.b(new K1.k((InterfaceC1474yC) c0435ah4, (InterfaceC1474yC) c0484bm, (InterfaceC1474yC) c0385Vf, c1308uf.f14860x, 9));
                C1430xC b51 = C1430xC.b(new C0388Wc(c0484bm, c0385Vf, 17));
                C0739hf c0739hf2 = c1308uf.g;
                C1430xC b52 = C1430xC.b(new K1.k(c0739hf2, c0385Vf, pj, c0484bm, 8));
                C0484bm.a(c0484bm, C1430xC.b(new Dj(c1003nh, c1430xC6, c0385Vf, c0655fj4, pj, c0655fj, c1093pj, b48, b49, b50, b51, b52, new C0281Eg(c0739hf2, c1089pf2.f13617d, 2), c1308uf.f14800B, c0957mf2, c0739hf2, b47, b30, c1308uf.f14849n0)));
                C1430xC b53 = C1430xC.b(new Pj(b25, b20, c1089pf2.f13672x1, b38, c1089pf2.f13649p1, c0435ah, c0435ah3, b18, 2));
                C1430xC b54 = C1430xC.b(new C1356vj(c1308uf.f14829c, b46, C1430xC.b(new C1354vh(c1089pf2.f13665v, c0435ah, 2)), b18, 1));
                C1430xC b55 = C1430xC.b(new C1485yg(b25, b20, c1089pf2.f13672x1, b38, c1089pf2.f13649p1, b34, c1308uf.f14860x, c1308uf.f14803E, c1308uf.f14802D, b18));
                Kj kj = (Kj) c1089pf2.f13608a.f13419l;
                Ct.C(kj);
                Ct.C(gj);
                Ct.C(dk);
                C0428aa c0428aa = new C0428aa(kj, gj, dk, C1430xC.a(b52));
                if (((N8) c0428aa.f11327l) != null) {
                    ((Dk) c0428aa.f11328m).c("/nativeAdCustomClick", c0428aa);
                }
                Ak ak = (Ak) b53.e();
                Sh sh = ak.f7207b;
                C1489yk c1489yk = dk.f7798a;
                Objects.requireNonNull(sh);
                c1489yk.a(ak.f7206a, ak.f7208c, ak.f7209d, ak.e, new C1533zk(0, sh));
                C1539zq c1539zq4 = ak.f7210f;
                Bq bq22 = ak.g;
                C0521cg c0521cg = ak.f7211h;
                synchronized (dk) {
                    C1544zv c1544zv = dk.f7808m;
                    if (c1544zv != null) {
                        C2030b c2030b3 = new C2030b(dk, c1539zq4, bq22, c0521cg);
                        c1544zv.a(new Rv(0, c1544zv, c2030b3), dk.e);
                    }
                }
                final C1094pk c1094pk = (C1094pk) b54.e();
                InterfaceC0306Ie R5 = gj.R();
                c1094pk.getClass();
                if (R5 != null) {
                    View L6 = R5.L();
                    Pi pi = c1094pk.f13690c;
                    pi.i1(L6);
                    C1006nk c1006nk = new C1006nk(R5, 0);
                    Executor executor2 = c1094pk.f13688a;
                    pi.f1(c1006nk, executor2);
                    pi.f1(new C1006nk(R5, 1), executor2);
                    C1134qg c1134qg = c1094pk.f13689b;
                    pi.f1(c1134qg, executor2);
                    c1134qg.f13841k = R5;
                    C0390We J2 = R5.J();
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.i9)).booleanValue() && J2 != null) {
                        J2.j("/click");
                        Ri ri = J2.f10830u;
                        C0521cg c0521cg2 = c1094pk.f13691d;
                        i9 = 0;
                        J2.a("/click", new C0812j9(0, ri, c0521cg2));
                        J2.f(c0521cg2, null, null);
                    } else {
                        i9 = 0;
                    }
                    R5.K0("/trackActiveViewUnit", new InterfaceC0944m9() { // from class: com.google.android.gms.internal.ads.ok
                        @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
                        public final void f(Object obj, Map map) {
                            switch (i9) {
                                case 0:
                                    C1134qg c1134qg2 = c1094pk.f13689b;
                                    c1134qg2.f13845o = true;
                                    c1134qg2.a();
                                    return;
                                default:
                                    c1094pk.f13689b.f13845o = false;
                                    return;
                            }
                        }
                    });
                    final int i13 = 1;
                    R5.K0("/untrackActiveViewUnit", new InterfaceC0944m9() { // from class: com.google.android.gms.internal.ads.ok
                        @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
                        public final void f(Object obj, Map map) {
                            switch (i13) {
                                case 0:
                                    C1134qg c1134qg2 = c1094pk.f13689b;
                                    c1134qg2.f13845o = true;
                                    c1134qg2.a();
                                    return;
                                default:
                                    c1094pk.f13689b.f13845o = false;
                                    return;
                            }
                        }
                    });
                }
                ((Fk) b55.e()).a(in.e, gj.P());
                return (Cj) c0484bm.e();
            }
        };
        ?? bv22 = new Bv(n22, true, false);
        bv22.f9115z = new Jv(bv22, callable22, this.f8767b);
        bv22.v();
        return bv22;
    }
}
