package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.fl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0657fl implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12157a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f12158b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f12159c;

    /* renamed from: d, reason: collision with root package name */
    public final CC f12160d;
    public final CC e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1474yC f12161f;
    public final CC g;

    /* renamed from: h, reason: collision with root package name */
    public final CC f12162h;

    public C0657fl(C0739hf c0739hf, C1430xC c1430xC, C1430xC c1430xC2, C0435ah c0435ah, C0435ah c0435ah2, C1430xC c1430xC3, InterfaceC1474yC interfaceC1474yC) {
        this.f12159c = c0739hf;
        this.f12158b = c1430xC;
        this.f12160d = c1430xC2;
        this.f12161f = c0435ah;
        this.g = c0435ah2;
        this.e = c1430xC3;
        this.f12162h = interfaceC1474yC;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, Q0.j] */
    public Q0.j a() {
        C1308uf c1308uf = (C1308uf) ((C1518zC) this.e).f15760a;
        Context a6 = ((C0739hf) this.f12159c).a();
        E1.a a7 = ((C0957mf) this.f12161f).a();
        Iq a8 = ((Ah) this.g).a();
        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad);
        String str = (String) ((InterfaceC1474yC) this.f12162h).e();
        RunnableC1496yr runnableC1496yr = (RunnableC1496yr) this.f12158b.e();
        C0788il c0788il = (C0788il) ((C1430xC) this.f12160d).e();
        ?? obj = new Object();
        obj.f2698i = new Object();
        obj.f2692a = c1308uf;
        obj.f2693b = a6;
        obj.f2694c = a7;
        obj.f2695d = a8;
        obj.e = c0250Ad;
        obj.f2696f = str;
        obj.g = runnableC1496yr;
        obj.f2697h = c0788il;
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12157a) {
            case 0:
                Context a6 = ((C0739hf) this.f12159c).a();
                Nq nq = (Nq) this.f12158b.e();
                C0875kl c0875kl = (C0875kl) ((C1430xC) this.f12160d).e();
                Eq eq = (Eq) ((C0435ah) this.f12161f).f11344b.f9900l;
                Ct.C(eq);
                return new C0613el(a6, nq, c0875kl, eq, ((C0435ah) this.g).a(), (Qm) ((C1430xC) this.e).e(), (String) ((InterfaceC1474yC) this.f12162h).e());
            case 1:
                return new C0788il(((C0739hf) this.f12159c).a(), (C1007nl) this.f12160d.e(), ((C1001nf) this.e).e(), ((Ah) this.f12161f).a(), (String) this.f12158b.e(), (String) this.g.e(), (A1.h) this.f12162h.e());
            case 2:
                return a();
            case 3:
                return new Zp((C1308uf) ((C1518zC) this.f12159c).f15760a, (Context) ((C1518zC) this.f12161f).f15760a, (String) ((C1518zC) this.g).f15760a, (Wp) this.f12158b.e(), (Vp) ((C1430xC) this.f12160d).e(), ((C0957mf) this.f12162h).a(), (C0875kl) ((C1430xC) this.e).e());
            default:
                return new C0488bq((Context) ((C1518zC) this.f12159c).f15760a, (Executor) this.f12158b.e(), (B1.Y0) ((C1518zC) this.f12161f).f15760a, (C1308uf) ((C1518zC) this.g).f15760a, (Ao) ((C1430xC) this.f12160d).e(), (Co) ((C1430xC) this.e).e(), new Hq(), (C1223si) ((C1430xC) this.f12162h).e());
        }
    }

    public C0657fl(C1518zC c1518zC, C0739hf c0739hf, C0957mf c0957mf, Ah ah, InterfaceC1474yC interfaceC1474yC, C1430xC c1430xC, C1430xC c1430xC2) {
        this.e = c1518zC;
        this.f12159c = c0739hf;
        this.f12161f = c0957mf;
        this.g = ah;
        this.f12162h = interfaceC1474yC;
        this.f12158b = c1430xC;
        this.f12160d = c1430xC2;
    }

    public C0657fl(C1518zC c1518zC, C1430xC c1430xC, C1518zC c1518zC2, C1518zC c1518zC3, C1430xC c1430xC2, C1430xC c1430xC3, C1430xC c1430xC4) {
        this.f12159c = c1518zC;
        this.f12158b = c1430xC;
        this.f12161f = c1518zC2;
        this.g = c1518zC3;
        this.f12160d = c1430xC2;
        this.e = c1430xC3;
        this.f12162h = c1430xC4;
    }

    public C0657fl(C1518zC c1518zC, C1518zC c1518zC2, C1518zC c1518zC3, C1430xC c1430xC, C1430xC c1430xC2, C0957mf c0957mf, C1430xC c1430xC3) {
        this.f12159c = c1518zC;
        this.f12161f = c1518zC2;
        this.g = c1518zC3;
        this.f12158b = c1430xC;
        this.f12160d = c1430xC2;
        this.f12162h = c0957mf;
        this.e = c1430xC3;
    }

    public C0657fl(CC cc, CC cc2, CC cc3, Ah ah, C1430xC c1430xC, CC cc4, CC cc5) {
        this.f12159c = cc;
        this.f12160d = cc2;
        this.e = cc3;
        this.f12161f = ah;
        this.f12158b = c1430xC;
        this.g = cc4;
        this.f12162h = cc5;
    }
}
