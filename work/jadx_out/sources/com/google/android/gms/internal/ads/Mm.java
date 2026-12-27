package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.AbstractC0189f;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class Mm implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9357a;

    /* renamed from: b, reason: collision with root package name */
    public final CC f9358b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f9359c;

    public /* synthetic */ Mm(CC cc, CC cc2, int i6) {
        this.f9357a = i6;
        this.f9358b = cc;
        this.f9359c = cc2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.Lm, androidx.fragment.app.f] */
    /* JADX WARN: Type inference failed for: r3v96, types: [com.google.android.gms.internal.ads.qr, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Object obj;
        int i6 = 0;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        CC cc = this.f9359c;
        CC cc2 = this.f9358b;
        switch (this.f9357a) {
            case 0:
                return new AbstractC0189f(((C0388Wc) cc2).b(), ((C0695gf) cc).a());
            case 1:
                Mm mm = (Mm) cc;
                return new C0570dl((Km) ((C1430xC) cc2).e(), (Lm) new AbstractC0189f(((C0388Wc) mm.f9358b).b(), ((C0695gf) mm.f9359c).a()));
            case 2:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0923lp(new Zo(c0250Ad, ((C0825jf) cc2).f12678b.a(), 2), 10000L, (C0162a) ((C1430xC) cc).e());
            case 3:
                Context a6 = ((C0825jf) cc2).f12678b.a();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new C0923lp(new Zo(a6, c0250Ad2, 6), 2147483647L, (C0162a) ((C1430xC) cc).e());
            case 4:
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new C0923lp(new Zo(c0250Ad3, ((C0825jf) cc2).f12678b.a(), 7), ((Long) L7.f9147a.t()).longValue(), (C0162a) ((C1430xC) cc).e());
            case 5:
                C0827jh c0827jh = (C0827jh) cc2;
                c0827jh.getClass();
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                Iq a7 = c0827jh.f12693c.a();
                return new C1318up(new Po(c0250Ad4, a7, i6), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.rb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 6:
                return new C1318up(((K1.k) cc2).c(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.qb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 7:
                return new C1318up(((Vn) cc2).a(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.sb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 8:
                C0825jf c0825jf = (C0825jf) cc2;
                c0825jf.getClass();
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new C1318up(new Zo(c0250Ad5, c0825jf.f12678b.a(), i6), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.Ab)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 9:
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new C1318up(new No(i9, c0250Ad6, (C1394wd) ((C1139ql) cc2).f13877b.e()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.fb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 10:
                E1.a a8 = ((C1312uj) cc2).f14875b.a();
                C0250Ad c0250Ad7 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad7);
                return new C1318up(new No(a8, c0250Ad7), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.pb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 11:
                C0250Ad c0250Ad8 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad8);
                return new C1318up(new Zo(c0250Ad8, ((C0825jf) cc2).f12678b.a(), i9), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ob)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 12:
                return new C1318up(new Io(i7, (C0618eq) ((C0869kf) cc2).f12806b.f15760a), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.mb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 13:
                return new C1318up(((C0400Yc) cc2).b(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.tb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 14:
                Context a9 = ((C0825jf) cc2).f12678b.a();
                C0250Ad c0250Ad9 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad9);
                return new C1318up(new Zo(a9, c0250Ad9, i7), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.lb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 15:
                C0250Ad c0250Ad10 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad10);
                return new C1318up(new C0967mp(c0250Ad10, 1), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.kb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 16:
                C0825jf c0825jf2 = (C0825jf) cc2;
                c0825jf2.getClass();
                C0250Ad c0250Ad11 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad11);
                Zo zo = new Zo(c0250Ad11, c0825jf2.f12678b.a(), i8);
                Context a10 = ((C0739hf) cc).a();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ta)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    if (com.google.android.gms.ads.internal.util.J.b(a10)) {
                        int i10 = AbstractC1323uu.f14908m;
                        obj = new Uu(zo);
                        Ct.C(obj);
                        return obj;
                    }
                }
                int i11 = AbstractC1323uu.f14908m;
                obj = Ou.f9669t;
                Ct.C(obj);
                return obj;
            case 17:
                C0288Fg c0288Fg = (C0288Fg) cc2;
                c0288Fg.getClass();
                C0250Ad c0250Ad12 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad12);
                return new C1318up(new Po(c0250Ad12, c0288Fg.f8205b.a(), i9), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.xb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 18:
                C1045of c1045of = (C1045of) cc2;
                return new C1318up(new No(i7, c1045of.f13398b.a(), (Intent) c1045of.f13399c.e()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.Ob)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 19:
                C1139ql c1139ql = (C1139ql) cc2;
                c1139ql.getClass();
                C0250Ad c0250Ad13 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad13);
                return new C1318up(new No(i8, c0250Ad13, (Pl) c1139ql.f13877b.e()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ib)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 20:
                return new C1318up(new Io(i8, (C1495yq) ((C1139ql) cc2).f13877b.e()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.yb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case C0898l7.zzm /* 21 */:
                Mm mm2 = (Mm) cc2;
                C0250Ad c0250Ad14 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad14);
                return new C1318up(new No(c0250Ad14, ((C0739hf) mm2.f9358b).a(), (Set) mm2.f9359c.e()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.gb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 22:
                return new C1318up(((C0400Yc) cc2).d(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.eb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 23:
                C1045of c1045of2 = (C1045of) cc2;
                C0562dd c0562dd = (C0562dd) c1045of2.f13399c.e();
                C0250Ad c0250Ad15 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad15);
                return new C1318up(new To(c0562dd, c0250Ad15, c1045of2.f13398b.a(), i9), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.db)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 24:
                return new C1318up(((C0400Yc) cc2).f(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.cb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 25:
                C0250Ad c0250Ad16 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad16);
                return new C1318up(new Zo(c0250Ad16, ((C0825jf) cc2).f12678b.a(), 5), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.bb)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 26:
                C0250Ad c0250Ad17 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad17);
                return new C1318up(new Zo(c0250Ad17, ((C0825jf) cc2).f12678b.a(), 8), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.Za)).intValue(), (ScheduledExecutorService) ((C1430xC) cc).e());
            case 27:
                C0250Ad c0250Ad18 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad18);
                return new No(c0250Ad18, ((C0739hf) cc2).a(), (Set) cc.e());
            case 28:
                return new Tq(((C0739hf) cc2).a(), ((C1001nf) cc).e());
            default:
                C0250Ad c0250Ad19 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad19);
                return new C1188rr(c0250Ad19, (ScheduledExecutorService) ((C1430xC) cc2).e(), new AbstractC1429xB(((Dh) cc).f7776b.e()));
        }
    }
}
