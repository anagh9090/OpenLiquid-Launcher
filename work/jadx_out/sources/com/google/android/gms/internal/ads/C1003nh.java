package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.nh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1003nh implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13275a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f13276b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f13277c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f13278d;
    public final InterfaceC1474yC e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1474yC f13279f;
    public final CC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f13280h;

    /* renamed from: i, reason: collision with root package name */
    public final CC f13281i;

    /* renamed from: j, reason: collision with root package name */
    public final CC f13282j;

    public C1003nh(C0739hf c0739hf, C0741hh c0741hh, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, Ah ah, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6) {
        this.f13275a = 4;
        this.e = c0739hf;
        this.f13279f = c0741hh;
        this.f13276b = c1430xC;
        this.f13277c = c1430xC2;
        this.f13278d = c1430xC3;
        this.g = ah;
        this.f13280h = c1430xC4;
        this.f13281i = c1430xC5;
        this.f13282j = c1430xC6;
    }

    public Q0.j a() {
        Eq eq = (Eq) ((C0435ah) this.e).f11344b.f9900l;
        Ct.C(eq);
        return new Q0.j(eq, ((C0435ah) this.f13279f).a(), (Qh) this.f13276b.e(), (Uh) this.g.e(), ((Ci) this.f13280h).f7515b.f7363o, ((C1090pg) this.f13281i).b(), (C0960mi) this.f13277c.e(), new AbstractC1429xB(((Dh) this.f13282j).f7776b.e()), (Mi) this.f13278d.e());
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.google.android.gms.internal.ads.Fi, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f13275a) {
            case 0:
                return a();
            case 1:
                return new Bk(((C0739hf) this.e).a(), (Executor) this.f13276b.e(), (L4) this.f13277c.e(), ((C0957mf) this.f13279f).a(), m2.h.g0(), (Qm) this.f13278d.e(), (Nr) ((C1430xC) this.g).e(), (C0875kl) ((C1430xC) this.f13280h).e(), (Vm) ((C1430xC) this.f13281i).e(), (Jq) ((C1430xC) this.f13282j).e());
            case 2:
                Executor executor = (Executor) this.f13276b.e();
                Context a6 = ((C0739hf) this.e).a();
                WeakReference weakReference = ((Cif) this.f13279f).f12511b.f12128d;
                Ct.C(weakReference);
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new El(executor, a6, weakReference, c0250Ad, (Yk) this.f13277c.e(), (ScheduledExecutorService) this.f13278d.e(), (C1051ol) ((C1430xC) this.g).e(), ((C0957mf) this.f13280h).a(), new AbstractC1429xB(((Dh) this.f13281i).f7776b.e()), (RunnableC1540zr) ((C1430xC) this.f13282j).e());
            case 3:
                return new Do((Context) ((C1518zC) this.e).f15760a, (B1.Y0) ((C1518zC) this.f13279f).f15760a, (String) ((C1518zC) this.g).f15760a, (C1100pq) this.f13276b.e(), (Ao) this.f13277c.e(), (C1187rq) this.f13278d.e(), ((C0957mf) this.f13280h).a(), (L4) ((C1430xC) this.f13281i).e(), (C0875kl) ((C1430xC) this.f13282j).e());
            case 4:
                Context a7 = ((C0739hf) this.e).a();
                String str = ((C0697gh) ((C0741hh) this.f13279f).f12374b.e()).f12269l.e;
                Ct.C(str);
                return new C0661fp(a7, str, (String) this.f13276b.e(), (C0697gh) this.f13277c.e(), (Tq) this.f13278d.e(), ((Ah) this.g).a(), (C0788il) ((C1430xC) this.f13280h).e(), (C0959mh) ((C1430xC) this.f13281i).e(), ((Long) ((C1430xC) this.f13282j).e()).longValue());
            default:
                Tn tn = (Tn) this.f13276b.e();
                E1.a a8 = ((C0957mf) this.e).a();
                String str2 = ((C0697gh) ((C0741hh) this.f13279f).f12374b.e()).f12269l.e;
                Ct.C(str2);
                return new Mr(tn, a8, str2, (String) this.f13277c.e(), (Context) this.f13278d.e(), ((Ah) this.g).f7188b.f15893d, (Gq) ((C1430xC) this.f13280h).e(), (C0162a) ((C1430xC) this.f13281i).e(), (L4) ((C1430xC) this.f13282j).e());
        }
    }

    public C1003nh(C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, C0957mf c0957mf, C1430xC c1430xC3, C1430xC c1430xC4, C1430xC c1430xC5, C1430xC c1430xC6, C1430xC c1430xC7) {
        this.f13275a = 1;
        this.e = c0739hf;
        this.f13276b = c1430xC;
        this.f13277c = c1430xC2;
        this.f13279f = c0957mf;
        this.f13278d = c1430xC3;
        this.g = c1430xC4;
        this.f13280h = c1430xC5;
        this.f13281i = c1430xC6;
        this.f13282j = c1430xC7;
    }

    public C1003nh(C0435ah c0435ah, C0435ah c0435ah2, C1430xC c1430xC, CC cc, Ci ci, C1090pg c1090pg, C1430xC c1430xC2, Dh dh, C1430xC c1430xC3) {
        this.f13275a = 0;
        this.e = c0435ah;
        this.f13279f = c0435ah2;
        this.f13276b = c1430xC;
        this.g = cc;
        this.f13280h = ci;
        this.f13281i = c1090pg;
        this.f13277c = c1430xC2;
        this.f13282j = dh;
        this.f13278d = c1430xC3;
    }

    public /* synthetic */ C1003nh(C1430xC c1430xC, InterfaceC1474yC interfaceC1474yC, InterfaceC1474yC interfaceC1474yC2, C1430xC c1430xC2, C1430xC c1430xC3, CC cc, CC cc2, CC cc3, C1430xC c1430xC4, int i6) {
        this.f13275a = i6;
        this.f13276b = c1430xC;
        this.e = interfaceC1474yC;
        this.f13279f = interfaceC1474yC2;
        this.f13277c = c1430xC2;
        this.f13278d = c1430xC3;
        this.g = cc;
        this.f13280h = cc2;
        this.f13281i = cc3;
        this.f13282j = c1430xC4;
    }

    public C1003nh(C1518zC c1518zC, C1518zC c1518zC2, C1518zC c1518zC3, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, C0957mf c0957mf, C1430xC c1430xC4, C1430xC c1430xC5) {
        this.f13275a = 3;
        this.e = c1518zC;
        this.f13279f = c1518zC2;
        this.g = c1518zC3;
        this.f13276b = c1430xC;
        this.f13277c = c1430xC2;
        this.f13278d = c1430xC3;
        this.f13280h = c0957mf;
        this.f13281i = c1430xC4;
        this.f13282j = c1430xC5;
    }
}
