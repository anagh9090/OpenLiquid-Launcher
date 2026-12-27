package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.ads.ql, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1139ql implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13876a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f13877b;

    public /* synthetic */ C1139ql(C1430xC c1430xC, int i6) {
        this.f13876a = i6;
        this.f13877b = c1430xC;
    }

    public ApplicationInfo a() {
        ApplicationInfo applicationInfo = ((Context) this.f13877b.e()).getApplicationInfo();
        Ct.C(applicationInfo);
        return applicationInfo;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Object obj;
        int i6 = 4;
        int i7 = 1;
        C1430xC c1430xC = this.f13877b;
        switch (this.f13876a) {
            case 0:
                C1182rl c1182rl = (C1182rl) c1430xC.e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                Set d02 = K.d0(c1182rl, c0250Ad);
                Ct.C(d02);
                return d02;
            case 1:
                Il il = (Il) c1430xC.e();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new Oi(il, c0250Ad2);
            case 2:
                Il il2 = (Il) c1430xC.e();
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new Oi(il2, c0250Ad3);
            case 3:
                Il il3 = (Il) c1430xC.e();
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                return new Oi(il3, c0250Ad4);
            case 4:
                return a();
            case 5:
                Context context = (Context) c1430xC.e();
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new C0571dm(context, c0250Ad5, 0);
            case 6:
                Jm jm = (Jm) c1430xC.e();
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new Oi(jm, c0250Ad6);
            case 7:
                Jm jm2 = (Jm) c1430xC.e();
                C0250Ad c0250Ad7 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad7);
                return new Oi(jm2, c0250Ad7);
            case 8:
                return new C1098po((Yk) c1430xC.e());
            case 9:
                return new Ao((C0875kl) c1430xC.e());
            case 10:
                C0250Ad c0250Ad8 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad8);
                return new No(i7, c0250Ad8, (C1394wd) c1430xC.e());
            case 11:
                return new C1495yq((C0162a) c1430xC.e());
            case 12:
                C0250Ad c0250Ad9 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad9);
                C0967mp c0967mp = new C0967mp(c0250Ad9, 0);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c1430xC.e();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14448G3)).booleanValue()) {
                    C1318up c1318up = new C1318up(c0967mp, ((Integer) r3.f444c.a(AbstractC1293u7.f14453H3)).intValue(), scheduledExecutorService);
                    int i8 = AbstractC1323uu.f14908m;
                    obj = new Uu(c1318up);
                } else {
                    int i9 = AbstractC1323uu.f14908m;
                    obj = Ou.f9669t;
                }
                Ct.C(obj);
                return obj;
            case 13:
                C0250Ad c0250Ad10 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad10);
                return new C1318up(new C0967mp(c0250Ad10, 2), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.jb)).intValue(), (ScheduledExecutorService) c1430xC.e());
            case 14:
                C0250Ad c0250Ad11 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad11);
                return new C1318up(new C0967mp(c0250Ad11, 3), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.hb)).intValue(), (ScheduledExecutorService) c1430xC.e());
            case 15:
                C0250Ad c0250Ad12 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad12);
                return new C0967mp(c0250Ad12, 1);
            case 16:
                C0250Ad c0250Ad13 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad13);
                return new No(i6, c0250Ad13, (Pl) c1430xC.e());
            case 17:
                return new Io(i6, (C1495yq) c1430xC.e());
            case 18:
                return new Vp((Uq) c1430xC.e());
            case 19:
                return new C1187rq((Uq) c1430xC.e());
            case 20:
                return new Jq((L4) c1430xC.e());
            case C0898l7.zzm /* 21 */:
                return new Oi((Tq) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 22:
                ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, (ThreadFactory) c1430xC.e()));
                Ct.C(unconfigurableScheduledExecutorService);
                return unconfigurableScheduledExecutorService;
            default:
                return new RunnableC1496yr((RunnableC1540zr) c1430xC.e());
        }
    }
}
