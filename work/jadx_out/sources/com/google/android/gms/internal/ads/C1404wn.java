package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.wn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404wn implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15202a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f15203b;

    /* renamed from: c, reason: collision with root package name */
    public final C1518zC f15204c;

    /* renamed from: d, reason: collision with root package name */
    public final C1430xC f15205d;

    public /* synthetic */ C1404wn(C1430xC c1430xC, C1430xC c1430xC2, C1518zC c1518zC, int i6) {
        this.f15202a = i6;
        this.f15203b = c1430xC;
        this.f15205d = c1430xC2;
        this.f15204c = c1518zC;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.android.gms.internal.ads.kq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.google.android.gms.internal.ads.no, java.lang.Object] */
    private final InterfaceC0880kq b() {
        C1218sd c1218sd;
        Context context = (Context) this.f15204c.f15760a;
        Uq uq = (Uq) this.f15203b.e();
        C0663fr c0663fr = (C0663fr) this.f15205d.e();
        C1161r7 c1161r7 = AbstractC1293u7.G5;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            c1218sd = A1.r.f67A.g.d().y();
        } else {
            com.google.android.gms.ads.internal.util.H d6 = A1.r.f67A.g.d();
            synchronized (d6.f6970a) {
                c1218sd = d6.f6981n;
            }
        }
        boolean z5 = false;
        if (c1218sd != null && c1218sd.f14103j) {
            z5 = true;
        }
        if (((Integer) rVar.f444c.a(AbstractC1293u7.W5)).intValue() > 0) {
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.F5)).booleanValue() || z5) {
                C0619er a6 = c0663fr.a(Yq.f11084m, context, uq, new Yi(20, new Cl(12)));
                C1049oj c1049oj = new C1049oj((C1010no) new Object());
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Qq qq = a6.f12058a;
                return new C0679g6(c1049oj, new Qq(qq, c0250Ad), a6.f12059b, ((Zq) qq.f9901m).f11252q, c0250Ad);
            }
        }
        return new Object();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.kq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [com.google.android.gms.internal.ads.no, java.lang.Object] */
    public InterfaceC0880kq a() {
        C1218sd c1218sd;
        switch (this.f15202a) {
            case 4:
                return b();
            default:
                Context context = (Context) this.f15204c.f15760a;
                Uq uq = (Uq) this.f15203b.e();
                C0663fr c0663fr = (C0663fr) this.f15205d.e();
                C1161r7 c1161r7 = AbstractC1293u7.G5;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    c1218sd = A1.r.f67A.g.d().y();
                } else {
                    com.google.android.gms.ads.internal.util.H d6 = A1.r.f67A.g.d();
                    synchronized (d6.f6970a) {
                        c1218sd = d6.f6981n;
                    }
                }
                boolean z5 = false;
                if (c1218sd != null && c1218sd.f14103j) {
                    z5 = true;
                }
                if (((Integer) rVar.f444c.a(AbstractC1293u7.I5)).intValue() > 0) {
                    if (!((Boolean) rVar.f444c.a(AbstractC1293u7.F5)).booleanValue() || z5) {
                        C0619er a6 = c0663fr.a(Yq.f11082k, context, uq, new Yi(20, new Cl(12)));
                        C1049oj c1049oj = new C1049oj((C1010no) new Object());
                        C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                        Qq qq = a6.f12058a;
                        return new C0679g6(c1049oj, new Qq(qq, c0250Ad), a6.f12059b, ((Zq) qq.f9901m).f11252q, c0250Ad);
                    }
                }
                return new Object();
        }
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f15202a) {
            case 0:
                return new C1228sn((Context) this.f15203b.e(), (C1528zf) this.f15204c.f15760a, (Executor) this.f15205d.e(), 1);
            case 1:
                return new C1228sn((Context) this.f15203b.e(), (C1089pf) this.f15204c.f15760a, (Executor) this.f15205d.e(), 2);
            case 2:
                return new Zn((Context) this.f15203b.e(), (Executor) this.f15205d.e(), (C0294Gf) this.f15204c.f15760a, 0);
            case 3:
                return new Zn((Context) this.f15203b.e(), (Executor) this.f15205d.e(), (C0294Gf) this.f15204c.f15760a, 1);
            case 4:
                return a();
            default:
                return a();
        }
    }

    public /* synthetic */ C1404wn(C1430xC c1430xC, C1518zC c1518zC, C1430xC c1430xC2, int i6) {
        this.f15202a = i6;
        this.f15203b = c1430xC;
        this.f15204c = c1518zC;
        this.f15205d = c1430xC2;
    }

    public /* synthetic */ C1404wn(C1518zC c1518zC, C1430xC c1430xC, C1430xC c1430xC2, int i6) {
        this.f15202a = i6;
        this.f15204c = c1518zC;
        this.f15203b = c1430xC;
        this.f15205d = c1430xC2;
    }
}
