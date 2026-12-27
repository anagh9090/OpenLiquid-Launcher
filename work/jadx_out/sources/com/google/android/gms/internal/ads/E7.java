package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.webkit.CookieManager;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class E7 implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7877a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f7878b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f7879c;

    public /* synthetic */ E7(C1430xC c1430xC, C1430xC c1430xC2, int i6) {
        this.f7877a = i6;
        this.f7878b = c1430xC;
        this.f7879c = c1430xC2;
    }

    public C0742hi a() {
        return new C0742hi((ScheduledExecutorService) this.f7878b.e(), (C0162a) this.f7879c.e());
    }

    public C0529co b() {
        return new C0529co((C1098po) this.f7878b.e(), (Yk) this.f7879c.e());
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        C0250Ad c0250Ad;
        Set singleton;
        Set singleton2;
        Set singleton3;
        Set singleton4;
        switch (this.f7877a) {
            case 0:
                return new C0846k((ScheduledExecutorService) this.f7878b.e(), (K1.s) this.f7879c.e());
            case 1:
                C5 c52 = (C5) this.f7878b.e();
                C1259ta c1259ta = (C1259ta) this.f7879c.e();
                C1161r7 c1161r7 = AbstractC1293u7.f14588e5;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    c0250Ad = AbstractC0257Bd.f7311c;
                } else {
                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14583d5)).booleanValue()) {
                        c0250Ad = AbstractC0257Bd.f7309a;
                    } else {
                        c0250Ad = AbstractC0257Bd.e;
                    }
                }
                Ct.C(c0250Ad);
                return new C0914lg(c52.f7440c, c1259ta, c0250Ad);
            case 2:
                C1046og c1046og = (C1046og) this.f7878b.e();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                if (((JSONObject) this.f7879c.e()) == null) {
                    singleton = Collections.EMPTY_SET;
                } else {
                    singleton = Collections.singleton(new Oi(c1046og, c0250Ad2));
                }
                Ct.C(singleton);
                return singleton;
            case 3:
                C1046og c1046og2 = (C1046og) this.f7878b.e();
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                if (((JSONObject) this.f7879c.e()) == null) {
                    singleton2 = Collections.EMPTY_SET;
                } else {
                    singleton2 = Collections.singleton(new Oi(c1046og2, c0250Ad3));
                }
                Ct.C(singleton2);
                return singleton2;
            case 4:
                C1046og c1046og3 = (C1046og) this.f7878b.e();
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                if (((JSONObject) this.f7879c.e()) == null) {
                    singleton3 = Collections.EMPTY_SET;
                } else {
                    singleton3 = Collections.singleton(new Oi(c1046og3, c0250Ad4));
                }
                Ct.C(singleton3);
                return singleton3;
            case 5:
                C1046og c1046og4 = (C1046og) this.f7878b.e();
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                if (((JSONObject) this.f7879c.e()) == null) {
                    singleton4 = Collections.EMPTY_SET;
                } else {
                    singleton4 = Collections.singleton(new Oi(c1046og4, c0250Ad5));
                }
                Ct.C(singleton4);
                return singleton4;
            case 6:
                return a();
            case 7:
                return new C0697gh((C0162a) this.f7878b.e(), (C1174rd) this.f7879c.e());
            case 8:
                return new A1.a((Context) this.f7878b.e(), (InterfaceC0376Uc) this.f7879c.e());
            case 9:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 10:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 11:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 12:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 13:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 14:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 15:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 16:
                return new Oi((C0960mi) this.f7878b.e(), (Executor) this.f7879c.e());
            case 17:
                return new C0699gj((C0480bi) this.f7878b.e(), (Li) this.f7879c.e());
            case 18:
                return new C0701gl((C0788il) this.f7878b.e(), (C1007nl) this.f7879c.e());
            case 19:
                return new C1051ol((String) this.f7878b.e(), (C1007nl) this.f7879c.e());
            case 20:
                return new Ll((El) this.f7878b.e(), (Wk) this.f7879c.e());
            case C0898l7.zzm /* 21 */:
                C1188rr c1188rr = (C1188rr) this.f7878b.e();
                A1.r.f67A.e.getClass();
                CookieManager m5 = com.bumptech.glide.manager.e.m();
                EnumC1057or enumC1057or = EnumC1057or.f13449E;
                CallableC1262td callableC1262td = new CallableC1262td(3, m5);
                C0250Ad c0250Ad6 = c1188rr.f14023a;
                Tv tv = C1188rr.f14022d;
                List list = Collections.EMPTY_LIST;
                W2.a c6 = c0250Ad6.c(callableC1262td);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                C0679g6 c0679g6 = new C0679g6(c1188rr, enumC1057or, null, tv, list, At.a0(c6, 1L, TimeUnit.SECONDS, c1188rr.f14024b));
                return new C0679g6((C1188rr) c0679g6.f12243p, c0679g6.f12240m, (String) c0679g6.f12238k, (W2.a) c0679g6.f12239l, (List) c0679g6.f12241n, At.L((W2.a) c0679g6.f12242o, Exception.class, new C0373Tf(22), ((C1188rr) c0679g6.f12243p).f14023a)).a();
            case 22:
                return b();
            case 23:
                W2.a aVar = (W2.a) this.f7878b.e();
                C0250Ad c0250Ad7 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad7);
                return new To(aVar, c0250Ad7, (ScheduledExecutorService) this.f7879c.e(), 0);
            case 24:
                return new C1318up((C0923lp) this.f7878b.e(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.nb)).intValue(), (ScheduledExecutorService) this.f7879c.e());
            case 25:
                return new C1318up((C0923lp) this.f7878b.e(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ab)).intValue(), (ScheduledExecutorService) this.f7879c.e());
            default:
                return new No(6, (String) this.f7878b.e(), (String) this.f7879c.e());
        }
    }
}
