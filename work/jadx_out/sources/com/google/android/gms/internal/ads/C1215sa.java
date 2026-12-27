package com.google.android.gms.internal.ads;

import B1.C0035p;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.util.Base64;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import m3.C1956d;
import org.json.JSONException;
import org.json.JSONObject;
import q3.C2030b;

/* renamed from: com.google.android.gms.internal.ads.sa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1215sa implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14093b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14094c;

    public /* synthetic */ C1215sa(int i6, Object obj, Object obj2) {
        this.f14092a = i6;
        this.f14093b = obj;
        this.f14094c = obj2;
    }

    private final W2.a a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        In in = (In) this.f14093b;
        in.getClass();
        Tv Q5 = At.Q((Dk) this.f14094c);
        Sq sq = in.f8769d;
        synchronized (sq) {
            sq.f10243a.addFirst(Q5);
        }
        if (jSONObject.optBoolean("success")) {
            return At.Q(jSONObject.getJSONObject("json").getJSONArray("ads"));
        }
        throw new Exception("process json failed");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        ((com.google.android.gms.internal.ads.Xq) r7.f9902n).e++;
     */
    @Override // com.google.android.gms.internal.ads.Gv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W2.a k(Object obj) {
        C0445ar c0445ar;
        int i6 = 5;
        final int i7 = 0;
        int i8 = 1;
        switch (this.f14092a) {
            case 0:
                InterfaceC0778ia interfaceC0778ia = (InterfaceC0778ia) obj;
                interfaceC0778ia.k((String) this.f14093b, (InterfaceC0944m9) this.f14094c);
                return At.Q(interfaceC0778ia);
            case 1:
                ((C1347va) this.f14093b).getClass();
                C0264Cd c0264Cd = new C0264Cd();
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                String uuid = UUID.randomUUID().toString();
                AbstractC0900l9.f12904o.b(uuid, new C1295u9(c0264Cd, 1));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", uuid);
                jSONObject.put("args", (JSONObject) this.f14094c);
                ((InterfaceC0778ia) obj).l("google.afma.activeView.handleUpdate", jSONObject);
                return c0264Cd;
            case 2:
                C0521cg c0521cg = (C0521cg) this.f14093b;
                c0521cg.getClass();
                c0521cg.e.a(new RunnableC0434ag(c0521cg, (Throwable) obj, 0));
                String str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.m9);
                Uri.Builder builder = (Uri.Builder) this.f14094c;
                builder.appendQueryParameter(str, "9");
                return At.Q(builder.toString());
            case 3:
                C0910lc c0910lc = (C0910lc) obj;
                C0653fh c0653fh = (C0653fh) this.f14093b;
                c0910lc.f12938s = (Zq) this.f14094c;
                final C0679g6 c0679g6 = c0653fh.f12138h;
                int i9 = 2;
                final int i10 = 1;
                return c0679g6.s(c0910lc, new Cl(i9, (C0832jm) c0679g6.f12239l), new InterfaceC1183rm() { // from class: com.google.android.gms.internal.ads.pm
                    @Override // com.google.android.gms.internal.ads.InterfaceC1183rm
                    public final W2.a c(C0910lc c0910lc2) {
                        switch (i10) {
                            case 0:
                                return ((Am) ((InterfaceC1342vC) c0679g6.f12240m).e()).J3(c0910lc2.f12937r);
                            default:
                                return ((Am) ((InterfaceC1342vC) c0679g6.f12240m).e()).G3(c0910lc2, Binder.getCallingUid());
                        }
                    }
                }, new Yl(c0910lc, i9));
            case 4:
                C0874kk c0874kk = (C0874kk) this.f14094c;
                c0874kk.getClass();
                C0515ca c0515ca = A1.r.f67A.f71d;
                C0354Qe f6 = C0515ca.f(c0874kk.f12821d, new I2.F(0, 0, 0), c0874kk.f12818a, c0874kk.f12820c, c0874kk.f12822f, null, null, c0874kk.f12831p, null, null, c0874kk.f12832q, "native-omid", c0874kk.e, false, false);
                C0897l6 c0897l6 = new C0897l6(f6);
                ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = f6.f9850k;
                viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.f10826q = new C0330Me(c0897l6, 1);
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14438E4)).booleanValue();
                String str2 = (String) this.f14093b;
                if (booleanValue) {
                    viewTreeObserverOnGlobalLayoutListenerC0366Se.loadData(Base64.encodeToString(str2.getBytes(), 1), "text/html", "base64");
                } else {
                    viewTreeObserverOnGlobalLayoutListenerC0366Se.loadData(str2, "text/html", "UTF-8");
                }
                return c0897l6;
            case 5:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                C1138qk c1138qk = (C1138qk) this.f14093b;
                c1138qk.getClass();
                C0897l6 c0897l62 = new C0897l6(interfaceC0306Ie);
                if (c1138qk.f13870a.f8775b != null) {
                    interfaceC0306Ie.P0(new I2.F(5, 0, 0));
                } else {
                    interfaceC0306Ie.P0(new I2.F(4, 0, 0));
                }
                interfaceC0306Ie.J().f10826q = new Qq(c1138qk, interfaceC0306Ie, c0897l62, 15, false);
                interfaceC0306Ie.l("google.afma.nativeAds.renderVideo", (JSONObject) this.f14094c);
                return c0897l62;
            case 6:
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str3 = (String) this.f14093b;
                String str4 = (String) this.f14094c;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put("body", str3);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str4));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return At.Q(jSONObject2);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            case 7:
                return ((InterfaceC0964mm) ((CC) this.f14093b).e()).a((C0910lc) this.f14094c);
            case 8:
                return ((Bm) ((InterfaceC1342vC) ((C1956d) this.f14093b).f22835o).e()).G3((C0405Zb) this.f14094c);
            case 9:
                return At.Q(new Eq(new Yi(23, (Iq) ((Q0.j) this.f14093b).f2695d), C2030b.q(new InputStreamReader((InputStream) obj), (C0910lc) this.f14094c)));
            case 10:
                Bundle bundle = (Bundle) obj;
                C2030b c2030b = (C2030b) this.f14093b;
                C1308uf c1308uf = (C1308uf) c2030b.f23488l;
                Context context = c1308uf.f14825a.f12126b;
                Ct.C(context);
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                E1.h hVar = (E1.h) c2030b.f23487k;
                C0910lc c0910lc2 = (C0910lc) hVar.f1071l;
                Ct.C(c0910lc2.f12933n);
                C1274tp c1274tp = new C1274tp(i8);
                C1430xC c1430xC = c1308uf.f14831d;
                C1318up c1318up = new C1318up(c1274tp, 0L, (ScheduledExecutorService) c1430xC.e());
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1430xC.e();
                Context context2 = c1308uf.f14825a.f12126b;
                Ct.C(context2);
                C1318up c1318up2 = new C1318up(new Io(6, scheduledExecutorService), ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14470K3)).longValue(), (ScheduledExecutorService) c1430xC.e());
                C0515ca c0515ca2 = new C0515ca(13);
                Ct.C(context2);
                C1318up c1318up3 = new C1318up(new Op(c0515ca2, context2, (ScheduledExecutorService) c1430xC.e(), c0250Ad, hVar.f1070k, c0910lc2.f12941v, c0910lc2.f12940u), 0L, (ScheduledExecutorService) c1430xC.e());
                C1318up c1318up4 = new C1318up(new C0967mp(c0250Ad, 5), 0L, (ScheduledExecutorService) c1430xC.e());
                C1274tp c1274tp2 = new C1274tp(2);
                Ct.C(context2);
                C0967mp c0967mp = new C0967mp(c0250Ad, 4);
                Ct.C(c0250Ad);
                ArrayList arrayList = ((C0910lc) hVar.f1071l).f12934o;
                Ct.C(arrayList);
                No no = new No(8, c0250Ad, arrayList);
                c2030b.getClass();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                C0910lc c0910lc3 = (C0910lc) ((E1.h) c2030b.f23487k).f1071l;
                String string = c0910lc3.f12930k.getString("ms");
                if (string == null) {
                    string = "";
                }
                PackageInfo packageInfo = c0910lc3.f12935p;
                No no2 = new No(7, c0250Ad2, string);
                Ct.C(context2);
                C1430xC c1430xC2 = c1308uf.f14811M;
                C1394wd c1394wd = (C1394wd) c1430xC2.e();
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) c1430xC.e();
                String str5 = c0910lc2.f12933n;
                Ct.C(str5);
                To to = new To(c1394wd, scheduledExecutorService2, c0250Ad, 3);
                Gp gp = (Gp) c1308uf.f14851o0.e();
                Ct.C(str5);
                return new Hp(context, c0250Ad, AbstractC1323uu.n(c1318up, c1318up2, c1318up3, c1318up4, c1274tp2, c0967mp, no, no2, to, gp, new To((C1394wd) c1430xC2.e(), (ScheduledExecutorService) c1430xC.e(), c0250Ad, 2)), (RunnableC1496yr) ((C1430xC) c2030b.f23489m).e(), (C0875kl) c1308uf.f14860x.e()).a(C0035p.f435f.f436a.g(bundle), ((C0910lc) this.f14094c).f12942w);
            case 11:
                return ((Hp) this.f14093b).a(C0035p.f435f.f436a.g((Bundle) obj), ((C0910lc) this.f14094c).f12942w);
            case 12:
                return a(obj);
            case 13:
                Dk dk = (Dk) obj;
                In in = (In) this.f14093b;
                in.getClass();
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("isNonagon", true);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.L7)).booleanValue() && a2.b.f()) {
                    jSONObject5.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("response", ((C1539zq) this.f14094c).f15976s.f7561c);
                jSONObject6.put("sdk_params", jSONObject5);
                return At.Z(dk.a("google.afma.nativeAds.preProcessJson", jSONObject6), new C1215sa(12, in, dk), in.f8767b);
            case 14:
                Eq eq = (Eq) obj;
                ((C0445ar) this.f14093b).f11363b = eq;
                Iterator it = ((List) eq.f7933b.f23487k).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Iterator it2 = ((C1539zq) it.next()).f15943a.iterator();
                        while (it2.hasNext()) {
                            if (((String) it2.next()).contains("FirstPartyRenderer")) {
                                i7 = 1;
                            }
                        }
                    } else if (i7 != 0) {
                        return ((C0653fh) this.f14094c).a(At.Q(eq));
                    }
                }
                return Tv.f10353l;
            default:
                Qq qq = (Qq) this.f14093b;
                InterfaceC1442xh interfaceC1442xh = (InterfaceC1442xh) this.f14094c;
                C0750hq c0750hq = (C0750hq) obj;
                Qq qq2 = (Qq) qq.f9900l;
                InterfaceC0489br interfaceC0489br = c0750hq.f12405b;
                C0910lc c0910lc4 = c0750hq.f12404a;
                synchronized (qq2) {
                    try {
                        Vq vq = (Vq) ((ConcurrentHashMap) qq2.f9900l).get(interfaceC0489br);
                        c0445ar = null;
                        if (vq != null) {
                            C0794ir c0794ir = vq.f10737d;
                            c0794ir.getClass();
                            A1.r.f67A.f75j.getClass();
                            c0794ir.f12554c = System.currentTimeMillis();
                            c0794ir.f12555d++;
                            vq.a();
                            LinkedList linkedList = vq.f10734a;
                            if (!linkedList.isEmpty() && (c0445ar = (C0445ar) linkedList.remove()) != null) {
                                c0794ir.e++;
                                c0794ir.f12553b.f12406k = true;
                                break;
                            }
                            C0751hr c0751hr = vq.f10737d.f12553b;
                            C0751hr clone = c0751hr.clone();
                            c0751hr.f12406k = false;
                            c0751hr.f12407l = 0;
                            if (c0445ar != null) {
                                O6 x2 = T6.x();
                                M6 z5 = N6.z();
                                z5.e();
                                N6.A((N6) z5.f8546l);
                                P6 x5 = Q6.x();
                                boolean z6 = clone.f12406k;
                                x5.e();
                                Q6.z((Q6) x5.f8546l, z6);
                                int i11 = clone.f12407l;
                                x5.e();
                                Q6.A((Q6) x5.f8546l, i11);
                                z5.e();
                                N6.x((N6) z5.f8546l, (Q6) x5.b());
                                x2.e();
                                T6.y((T6) x2.f8546l, (N6) z5.b());
                                c0445ar.f11362a.e().f12137f.r0((T6) x2.b());
                            }
                            qq2.G();
                        } else {
                            ((Xq) qq2.f9902n).f10970d++;
                            qq2.G();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c0445ar != null && c0910lc4 != null) {
                    C0653fh e4 = interfaceC1442xh.e();
                    EnumC1057or enumC1057or = EnumC1057or.f13452H;
                    final C0679g6 c0679g62 = e4.f12138h;
                    C0925lr a6 = e4.f12135c.b(c0679g62.s(c0910lc4, new Cl(i8, c0679g62), new InterfaceC1183rm() { // from class: com.google.android.gms.internal.ads.pm
                        @Override // com.google.android.gms.internal.ads.InterfaceC1183rm
                        public final W2.a c(C0910lc c0910lc22) {
                            switch (i7) {
                                case 0:
                                    return ((Am) ((InterfaceC1342vC) c0679g62.f12240m).e()).J3(c0910lc22.f12937r);
                                default:
                                    return ((Am) ((InterfaceC1342vC) c0679g62.f12240m).e()).G3(c0910lc22, Binder.getCallingUid());
                            }
                        }
                    }, new C0373Tf(i6)), enumC1057or).a();
                    a6.a(new Rv(i7, a6, new C0522ch(e4)), e4.f12140j);
                    a6.a(new Rv(i7, a6, (Si) qq.f9902n), (Wv) qq.f9901m);
                }
                return At.Q(new C0662fq(interfaceC0489br, c0910lc4, c0445ar));
        }
    }

    public /* synthetic */ C1215sa(C0874kk c0874kk, String str) {
        this.f14092a = 4;
        this.f14094c = c0874kk;
        this.f14093b = str;
    }

    public /* synthetic */ C1215sa(C1956d c1956d, C0405Zb c0405Zb, int i6) {
        this.f14092a = 8;
        this.f14093b = c1956d;
        this.f14094c = c0405Zb;
    }
}
