package K1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.H;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.Ah;
import com.google.android.gms.internal.ads.BinderC0486bo;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0437aj;
import com.google.android.gms.internal.ads.C0480bi;
import com.google.android.gms.internal.ads.C0484bm;
import com.google.android.gms.internal.ads.C0695gf;
import com.google.android.gms.internal.ads.C0739hf;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.C0957mf;
import com.google.android.gms.internal.ads.C1007nl;
import com.google.android.gms.internal.ads.C1092pi;
import com.google.android.gms.internal.ads.C1139ql;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1179ri;
import com.google.android.gms.internal.ads.C1188rr;
import com.google.android.gms.internal.ads.C1264tf;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1430xC;
import com.google.android.gms.internal.ads.C1443xi;
import com.google.android.gms.internal.ads.C1518zC;
import com.google.android.gms.internal.ads.CC;
import com.google.android.gms.internal.ads.Ch;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.E7;
import com.google.android.gms.internal.ads.Hp;
import com.google.android.gms.internal.ads.InterfaceC1342vC;
import com.google.android.gms.internal.ads.InterfaceC1474yC;
import com.google.android.gms.internal.ads.Iq;
import com.google.android.gms.internal.ads.Jq;
import com.google.android.gms.internal.ads.L4;
import com.google.android.gms.internal.ads.Lh;
import com.google.android.gms.internal.ads.Nh;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.Qi;
import com.google.android.gms.internal.ads.Sh;
import com.google.android.gms.internal.ads.Sq;
import com.google.android.gms.internal.ads.Uh;
import com.google.android.gms.internal.ads.Vi;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class h implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1936a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f1937b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f1938c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f1939d;
    public final C1430xC e;

    /* renamed from: f, reason: collision with root package name */
    public final C1430xC f1940f;
    public final C1430xC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f1941h;

    /* renamed from: i, reason: collision with root package name */
    public final CC f1942i;

    /* renamed from: j, reason: collision with root package name */
    public final CC f1943j;

    /* renamed from: k, reason: collision with root package name */
    public final CC f1944k;

    /* renamed from: l, reason: collision with root package name */
    public final CC f1945l;

    public h(C1430xC c1430xC, C0957mf c0957mf, C1139ql c1139ql, C0484bm c0484bm, C1430xC c1430xC2, C1430xC c1430xC3, C0695gf c0695gf, C1430xC c1430xC4, k kVar, Ah ah, C1430xC c1430xC5) {
        this.f1937b = c1430xC;
        this.f1938c = c0957mf;
        this.f1941h = c1139ql;
        this.f1942i = c0484bm;
        this.f1939d = c1430xC2;
        this.e = c1430xC3;
        this.f1943j = c0695gf;
        this.f1940f = c1430xC4;
        this.f1944k = kVar;
        this.f1945l = ah;
        this.g = c1430xC5;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, P2.j] */
    public P2.j a() {
        C1188rr c1188rr = (C1188rr) this.f1937b.e();
        E1.a a6 = ((C0957mf) this.f1938c).a();
        ApplicationInfo a7 = ((C1139ql) this.f1941h).a();
        String packageName = ((C0739hf) ((C0484bm) this.f1942i).f11503b).a().getPackageName();
        Ct.C(packageName);
        C1161r7 c1161r7 = AbstractC1293u7.f14557a;
        ArrayList o5 = B1.r.f441d.f442a.o();
        PackageInfo packageInfo = (PackageInfo) this.f1939d.e();
        InterfaceC1342vC a8 = C1430xC.a(new C1264tf(2, this.e));
        H a9 = ((C0695gf) this.f1943j).a();
        String str = (String) this.f1940f.e();
        Hp d6 = ((k) this.f1944k).d();
        Iq a10 = ((Ah) this.f1945l).a();
        C1443xi c1443xi = (C1443xi) this.g.e();
        ?? obj = new Object();
        obj.f2443a = c1188rr;
        obj.f2444b = a6;
        obj.f2445c = a7;
        obj.f2446d = packageName;
        obj.e = o5;
        obj.f2447f = packageInfo;
        obj.g = a8;
        obj.f2448h = str;
        obj.f2449i = d6;
        obj.f2450j = a9;
        obj.f2451k = a10;
        obj.f2452l = c1443xi;
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f1936a) {
            case 0:
                C1308uf c1308uf = (C1308uf) ((C1518zC) this.f1941h).f15760a;
                Context a6 = ((C0739hf) this.f1942i).a();
                L4 l42 = (L4) this.f1937b.e();
                Sq sq = (Sq) this.f1939d.e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.e.e();
                C1007nl c1007nl = (C1007nl) this.f1940f.e();
                Nr nr = (Nr) this.g.e();
                E1.a a7 = ((C0957mf) this.f1938c).a();
                E7 e7 = (E7) this.f1945l;
                return new g(c1308uf, a6, l42, sq, c0250Ad, scheduledExecutorService, c1007nl, nr, a7, new C0846k((ScheduledExecutorService) e7.f7878b.e(), (s) e7.f7879c.e()), (Jq) ((C1430xC) this.f1943j).e(), (s) ((C1430xC) this.f1944k).e());
            case 1:
                return a();
            default:
                return new BinderC0486bo((Ch) this.f1937b.e(), (Qi) this.f1939d.e(), (Nh) this.e.e(), (Sh) this.f1940f.e(), (Uh) this.g.e(), (Lh) ((C1430xC) this.f1943j).e(), (C1179ri) ((C1430xC) this.f1944k).e(), (C0437aj) ((C1430xC) this.f1941h).e(), (C0480bi) ((C1430xC) this.f1942i).e(), (Vi) ((C1430xC) this.f1938c).e(), (C1092pi) ((C1430xC) this.f1945l).e());
        }
    }

    public h(C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7, C1430xC c1430xC8, C1430xC c1430xC9, C1430xC c1430xC10, C1430xC c1430xC11) {
        this.f1937b = c1430xC;
        this.f1939d = c1430xC2;
        this.e = c1430xC3;
        this.f1940f = c1430xC4;
        this.g = c1430xC5;
        this.f1943j = c1430xC6;
        this.f1944k = c1430xC7;
        this.f1941h = c1430xC8;
        this.f1942i = c1430xC9;
        this.f1938c = c1430xC10;
        this.f1945l = c1430xC11;
    }

    public h(C1518zC c1518zC, C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C0957mf c0957mf, E7 e7, C1430xC c1430xC6, C1430xC c1430xC7) {
        this.f1941h = c1518zC;
        this.f1942i = c0739hf;
        this.f1937b = c1430xC;
        this.f1939d = c1430xC2;
        this.e = c1430xC3;
        this.f1940f = c1430xC4;
        this.g = c1430xC5;
        this.f1938c = c0957mf;
        this.f1945l = e7;
        this.f1943j = c1430xC6;
        this.f1944k = c1430xC7;
    }
}
