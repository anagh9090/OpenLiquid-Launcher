package com.google.android.gms.internal.ads;

import B1.C0031n;
import B1.C0035p;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import m3.C1956d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q3.C2030b;

/* loaded from: classes.dex */
public final class D9 implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7607a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7608b;

    public /* synthetic */ D9(int i6, Object obj) {
        this.f7607a = i6;
        this.f7608b = obj;
    }

    private final W2.a a(Object obj) {
        Vr vr = (Vr) this.f7608b;
        Exception exc = (Exception) obj;
        synchronized (vr) {
            vr.f10739b = true;
            throw exc;
        }
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        C0641fC c0641fC;
        boolean z5;
        C1544zv X5;
        W2.a L5;
        W2.a L6;
        C0573dp c0573dp;
        C0445ar c0445ar;
        C0574dq c0574dq;
        int i6 = 23;
        int i7 = 11;
        int i8 = 10;
        int i9 = 5;
        int i10 = 4;
        int i11 = 3;
        int i12 = 2;
        int i13 = 0;
        int i14 = 1;
        switch (this.f7607a) {
            case 0:
                B9 b9 = (B9) obj;
                C0264Cd c0264Cd = new C0264Cd();
                C9 c9 = new C9(c0264Cd);
                Parcel Q5 = b9.Q();
                AbstractC1467y5.c(Q5, (C1515z9) this.f7608b);
                AbstractC1467y5.e(Q5, c9);
                b9.v2(Q5, 2);
                return c0264Cd;
            case 1:
                C0364Sc c0364Sc = (C0364Sc) this.f7608b;
                Map map = (Map) obj;
                c0364Sc.getClass();
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            JSONArray optJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                            if (optJSONArray != null) {
                                synchronized (c0364Sc.f10144h) {
                                    try {
                                        int length = optJSONArray.length();
                                        synchronized (c0364Sc.f10144h) {
                                            c0641fC = (C0641fC) c0364Sc.f10140b.get(str);
                                        }
                                        if (c0641fC == null) {
                                            L.u("Cannot find the corresponding resource object for " + str);
                                        } else {
                                            for (int i15 = 0; i15 < length; i15++) {
                                                String string = optJSONArray.getJSONObject(i15).getString("threat_type");
                                                c0641fC.e();
                                                C0685gC.D((C0685gC) c0641fC.f8546l, string);
                                            }
                                            boolean z6 = c0364Sc.f10143f;
                                            if (length > 0) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            c0364Sc.f10143f = z6 | z5;
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    } catch (JSONException unused) {
                        if (((Boolean) AbstractC0550d8.f11756a.t()).booleanValue()) {
                            E1.k.j(3);
                        }
                        return At.N(new Exception("Safebrowsing report transmission failed."));
                    }
                }
                if (c0364Sc.f10143f) {
                    synchronized (c0364Sc.f10144h) {
                        IB ib = c0364Sc.f10139a;
                        ib.e();
                        C0903lC.L((C0903lC) ib.f8546l, 10);
                    }
                }
                boolean z7 = c0364Sc.f10143f;
                if ((z7 && c0364Sc.g.f10308q) || ((c0364Sc.f10147k && c0364Sc.g.f10307p) || (!z7 && c0364Sc.g.f10305n))) {
                    synchronized (c0364Sc.f10144h) {
                        try {
                            for (C0641fC c0641fC2 : c0364Sc.f10140b.values()) {
                                IB ib2 = c0364Sc.f10139a;
                                C0685gC c0685gC = (C0685gC) c0641fC2.b();
                                ib2.e();
                                C0903lC.E((C0903lC) ib2.f8546l, c0685gC);
                            }
                            IB ib3 = c0364Sc.f10139a;
                            ArrayList arrayList = c0364Sc.f10141c;
                            ib3.e();
                            C0903lC.J((C0903lC) ib3.f8546l, arrayList);
                            IB ib4 = c0364Sc.f10139a;
                            ArrayList arrayList2 = c0364Sc.f10142d;
                            ib4.e();
                            C0903lC.K((C0903lC) ib4.f8546l, arrayList2);
                            if (((Boolean) AbstractC0550d8.f11756a.t()).booleanValue()) {
                                StringBuilder sb = new StringBuilder("Sending SB report\n  url: " + ((C0903lC) c0364Sc.f10139a.f8546l).z() + "\n  clickUrl: " + ((C0903lC) c0364Sc.f10139a.f8546l).y() + "\n  resources: \n");
                                for (C0685gC c0685gC2 : Collections.unmodifiableList(((C0903lC) c0364Sc.f10139a.f8546l).A())) {
                                    sb.append("    [");
                                    sb.append(c0685gC2.x());
                                    sb.append("] ");
                                    sb.append(c0685gC2.z());
                                }
                                L.u(sb.toString());
                            }
                            byte[] d6 = ((C0903lC) c0364Sc.f10139a.b()).d();
                            String str2 = c0364Sc.g.f10303l;
                            new com.google.android.gms.ads.internal.util.t(c0364Sc.e);
                            com.google.android.gms.ads.internal.util.r a6 = com.google.android.gms.ads.internal.util.t.a(1, str2, null, d6);
                            if (((Boolean) AbstractC0550d8.f11756a.t()).booleanValue()) {
                                a6.f7474k.a(new A4(1), AbstractC0257Bd.f7309a);
                            }
                            X5 = At.X(a6, new C1375w1(3), AbstractC0257Bd.f7313f);
                        } finally {
                        }
                    }
                    return X5;
                }
                return Tv.f10353l;
            case 2:
                String str3 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.m9);
                Uri.Builder builder = (Uri.Builder) this.f7608b;
                builder.appendQueryParameter(str3, "12");
                return At.Q(builder.toString());
            case 3:
                ((C0031n) this.f7608b).w((Throwable) obj);
                return Tv.f10353l;
            case 4:
                final C0910lc c0910lc = (C0910lc) obj;
                Qq qq = (Qq) this.f7608b;
                Tv tv = Tv.f10353l;
                final int i16 = 0;
                InterfaceC1542zt interfaceC1542zt = new InterfaceC1542zt() { // from class: com.google.android.gms.internal.ads.sm
                    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                    public final Object a(Object obj2) {
                        switch (i16) {
                            case 0:
                                C0910lc c0910lc2 = c0910lc;
                                String string2 = c0910lc2.f12930k.getString("ms");
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String str4 = c0910lc2.f12937r;
                                ArrayList arrayList3 = c0910lc2.f12934o;
                                return new C0393Xb(c0910lc2.f12932m, c0910lc2.f12933n, c0910lc2.f12935p, string2, -1, str4, arrayList3, c0910lc2.f12940u, c0910lc2.f12941v);
                            default:
                                JSONObject jSONObject = (JSONObject) obj2;
                                Bundle bundle = c0910lc.f12930k;
                                if (bundle != null) {
                                    try {
                                        C0035p c0035p = C0035p.f435f;
                                        JSONObject g = c0035p.f436a.g(bundle);
                                        try {
                                            c0035p.f436a.getClass();
                                            E1.f.i(jSONObject, g);
                                            return jSONObject;
                                        } catch (JSONException unused2) {
                                            return g;
                                        }
                                    } catch (JSONException unused3) {
                                        return jSONObject;
                                    }
                                }
                                return jSONObject;
                        }
                    }
                };
                C0250Ad c0250Ad = (C0250Ad) qq.f9900l;
                final int i17 = 1;
                return At.X(((C1188rr) qq.f9902n).b(At.X(tv, interfaceC1542zt, c0250Ad), EnumC1057or.f13460p).o(new D9(12, (Qq) qq.f9901m)).a(), new InterfaceC1542zt() { // from class: com.google.android.gms.internal.ads.sm
                    @Override // com.google.android.gms.internal.ads.InterfaceC1542zt
                    public final Object a(Object obj2) {
                        switch (i17) {
                            case 0:
                                C0910lc c0910lc2 = c0910lc;
                                String string2 = c0910lc2.f12930k.getString("ms");
                                if (string2 == null) {
                                    string2 = "";
                                }
                                String str4 = c0910lc2.f12937r;
                                ArrayList arrayList3 = c0910lc2.f12934o;
                                return new C0393Xb(c0910lc2.f12932m, c0910lc2.f12933n, c0910lc2.f12935p, string2, -1, str4, arrayList3, c0910lc2.f12940u, c0910lc2.f12941v);
                            default:
                                JSONObject jSONObject = (JSONObject) obj2;
                                Bundle bundle = c0910lc.f12930k;
                                if (bundle != null) {
                                    try {
                                        C0035p c0035p = C0035p.f435f;
                                        JSONObject g = c0035p.f436a.g(bundle);
                                        try {
                                            c0035p.f436a.getClass();
                                            E1.f.i(jSONObject, g);
                                            return jSONObject;
                                        } catch (JSONException unused2) {
                                            return g;
                                        }
                                    } catch (JSONException unused3) {
                                        return jSONObject;
                                    }
                                }
                                return jSONObject;
                        }
                    }
                }, c0250Ad);
            case 5:
                C0679g6 c0679g6 = (C0679g6) this.f7608b;
                return At.Z(Ov.r(At.Q((JSONObject) obj)), A1.r.f67A.f81p.p((Context) c0679g6.f12242o, (E1.a) c0679g6.f12243p, (RunnableC1540zr) c0679g6.f12241n).a("AFMA_getAdDictionary", AbstractC0996na.f13248b, new Si(i7, (byte) 0)), (C0250Ad) c0679g6.f12238k);
            case 6:
                return ((C0920lm) this.f7608b).a((C0910lc) obj);
            case 7:
                if (obj != null) {
                    return (C1544zv) this.f7608b;
                }
                return At.N(new Xl(1, "Retrieve required value in native ad response failed."));
            case 8:
                B1.Y0 c6 = B1.Y0.c();
                C1138qk c1138qk = (C1138qk) this.f7608b;
                C0354Qe a7 = c1138qk.f13872c.a(c6, null, null);
                C0897l6 c0897l6 = new C0897l6(a7);
                c1138qk.a(a7);
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = a7.f9850k;
                viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.f10827r = new C0830jk(c0897l6);
                viewTreeObserverOnGlobalLayoutListenerC0366Se.loadUrl((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14668s3));
                return c0897l6;
            case 9:
                C1052om c1052om = (C1052om) obj;
                return At.Q(new Eq(new Yi(i6, ((C0527cm) this.f7608b).f11650c), C2030b.q(new InputStreamReader(c1052om.f13428a), c1052om.f13429b)));
            case 10:
                return ((A1.c) this.f7608b).b((JSONObject) obj);
            case 11:
                return At.Q(new Eq(new Yi(i6, (Iq) ((Q0.j) this.f7608b).f2695d), C2030b.q(new StringReader(((JSONObject) obj).toString()), null)));
            case 12:
                C0393Xb c0393Xb = (C0393Xb) obj;
                Qq qq2 = (Qq) this.f7608b;
                qq2.getClass();
                String str4 = c0393Xb.f10933l;
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                boolean c7 = com.google.android.gms.ads.internal.util.J.c(str4);
                C0250Ad c0250Ad2 = (C0250Ad) qq2.f9901m;
                if (c7) {
                    L5 = At.N(new Xl(1, "Ads signal service force local"));
                } else {
                    L5 = At.L(At.V(new C1049oj(20, qq2, c0393Xb), (C0250Ad) qq2.f9900l), ExecutionException.class, new C0373Tf(9), c0250Ad2);
                }
                return At.Z(At.L(Ov.r(L5), C1008nm.class, new C0373Tf(i8), c0250Ad2), new C0373Tf(i7), c0250Ad2);
            case 13:
                C0405Zb c0405Zb = (C0405Zb) obj;
                C1956d c1956d = (C1956d) this.f7608b;
                c1956d.getClass();
                String str5 = c0405Zb.f11200p;
                com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
                boolean c8 = com.google.android.gms.ads.internal.util.J.c(str5);
                C0250Ad c0250Ad3 = (C0250Ad) c1956d.f22833m;
                if (c8) {
                    L6 = At.N(new Xl(1, "Ads service proxy force local"));
                } else {
                    L6 = At.L(At.V(new C0339Ob(21, c1956d, c0405Zb), (C0250Ad) c1956d.f22832l), ExecutionException.class, new C0373Tf(8), c0250Ad3);
                }
                return At.L(L6, C1008nm.class, new C1215sa(c1956d, c0405Zb, Binder.getCallingUid()), c0250Ad3);
            case 14:
                androidx.work.impl.constraints.trackers.h hVar = (androidx.work.impl.constraints.trackers.h) this.f7608b;
                C1308uf c1308uf = (C1308uf) hVar.f6659l;
                Context context = c1308uf.f14825a.f12126b;
                Ct.C(context);
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                E1.h hVar2 = (E1.h) hVar.f6658k;
                Ct.C(((C0393Xb) hVar2.f1071l).f10933l);
                C1274tp c1274tp = new C1274tp(i13);
                C1430xC c1430xC = c1308uf.f14831d;
                C1318up c1318up = new C1318up(c1274tp, 0L, (ScheduledExecutorService) c1430xC.e());
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1430xC.e();
                Context context2 = c1308uf.f14825a.f12126b;
                Ct.C(context2);
                C1318up c1318up2 = new C1318up(new Io(6, scheduledExecutorService), ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14470K3)).longValue(), (ScheduledExecutorService) c1430xC.e());
                C0515ca c0515ca = new C0515ca(13);
                Ct.C(context2);
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) c1430xC.e();
                C0393Xb c0393Xb2 = (C0393Xb) hVar2.f1071l;
                C1318up c1318up3 = new C1318up(new Op(c0515ca, context2, scheduledExecutorService2, c0250Ad4, hVar2.f1070k, c0393Xb2.f10940s, c0393Xb2.f10939r), 0L, (ScheduledExecutorService) c1430xC.e());
                C1318up c1318up4 = new C1318up(new C0967mp(c0250Ad4, 5), 0L, (ScheduledExecutorService) c1430xC.e());
                C1274tp c1274tp2 = new C1274tp(2);
                Ct.C(context2);
                C0967mp c0967mp = new C0967mp(c0250Ad4, 4);
                ArrayList arrayList3 = c0393Xb2.f10938q;
                Ct.C(arrayList3);
                No no = new No(8, c0250Ad4, arrayList3);
                String str6 = c0393Xb2.f10935n;
                Ct.C(str6);
                No no2 = new No(7, c0250Ad4, str6);
                Ct.C(context2);
                C1430xC c1430xC2 = c1308uf.f14811M;
                C1394wd c1394wd = (C1394wd) c1430xC2.e();
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) c1430xC.e();
                Ct.C(c0393Xb2.f10933l);
                To to = new To(c1394wd, scheduledExecutorService3, c0250Ad4, 3);
                Gp gp = (Gp) c1308uf.f14851o0.e();
                Ct.C(c0393Xb2.f10933l);
                return new Hp(context, c0250Ad4, AbstractC1323uu.n(c1318up, c1318up2, c1318up3, c1318up4, c1274tp2, c0967mp, no, no2, to, gp, new To((C1394wd) c1430xC2.e(), (ScheduledExecutorService) c1430xC.e(), c0250Ad4, 2)), (RunnableC1496yr) ((C1430xC) hVar.f6660m).e(), (C0875kl) c1308uf.f14860x.e()).a(new JSONObject(), new Bundle());
            case 15:
                Throwable th = (Throwable) obj;
                C1318up c1318up5 = (C1318up) this.f7608b;
                c1318up5.getClass();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14536W1)).booleanValue()) {
                    A1.r.f67A.g.i("OptionalSignalTimeout:" + c1318up5.f14890a.b(), th);
                }
                return Tv.f10353l;
            case 16:
                Throwable th2 = (Throwable) obj;
                Mp mp = (Mp) this.f7608b;
                mp.getClass();
                mp.f9371c.a(new RunnableC0746hm(i9, th2));
                String str7 = "";
                if (th2 instanceof SecurityException) {
                    c0573dp = new C0573dp(str7, i12, i14);
                } else if (th2 instanceof IllegalStateException) {
                    c0573dp = new C0573dp(str7, i11, i14);
                } else if (th2 instanceof IllegalArgumentException) {
                    c0573dp = new C0573dp(str7, i10, i14);
                } else if (th2 instanceof TimeoutException) {
                    c0573dp = new C0573dp(str7, i9, i14);
                } else {
                    c0573dp = new C0573dp(str7, i13, i14);
                }
                return At.Q(c0573dp);
            case 17:
                return At.Q(new Qo((String) ((No) this.f7608b).f9499c, i10));
            case 18:
                C0707gr c0707gr = (C0707gr) obj;
                C0679g6 c0679g62 = (C0679g6) this.f7608b;
                c0679g62.getClass();
                if (c0707gr != null && (c0445ar = c0707gr.f12291a) != null && (c0574dq = c0707gr.f12292b) != null) {
                    O6 x2 = T6.x();
                    M6 z8 = N6.z();
                    z8.e();
                    N6.A((N6) z8.f8546l);
                    Q6 y5 = Q6.y();
                    z8.e();
                    N6.x((N6) z8.f8546l, y5);
                    x2.e();
                    T6.y((T6) x2.f8546l, (N6) z8.b());
                    c0445ar.f11362a.e().f12137f.s0((T6) x2.b());
                    return c0679g62.q(c0445ar, c0574dq.f11904b);
                }
                throw new Xl(1, "Empty prefetch");
            case 19:
                return a(obj);
            default:
                return At.Q(((InterfaceC0837jr) this.f7608b).k(obj));
        }
    }

    public /* synthetic */ D9(Vr vr, Yi yi) {
        this.f7607a = 19;
        this.f7608b = vr;
    }
}
