package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.gf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0695gf implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12264a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f12265b;

    public /* synthetic */ C0695gf(C1430xC c1430xC, int i6) {
        this.f12264a = i6;
        this.f12265b = c1430xC;
    }

    public com.google.android.gms.ads.internal.util.H a() {
        return ((C1394wd) this.f12265b.e()).d();
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Set set;
        Object obj;
        Object obj2;
        int i6 = 1;
        C1430xC c1430xC = this.f12265b;
        switch (this.f12264a) {
            case 0:
                return a();
            case 1:
                return new L4((A1.h) c1430xC.e());
            case 2:
                Fl fl = (Fl) c1430xC.e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14671t1)).booleanValue()) {
                    set = Collections.singleton(new Oi(fl, c0250Ad));
                } else {
                    set = Collections.EMPTY_SET;
                }
                Ct.C(set);
                return set;
            case 3:
                return new Gn((Yk) c1430xC.e());
            case 4:
                return new C0529co((Yk) c1430xC.e());
            case 5:
                Bk bk = (Bk) c1430xC.e();
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new Sq(bk, c0250Ad2);
            case 6:
                return new E1.m((String) c1430xC.e());
            case 7:
                return new C0367Sf((Pl) c1430xC.e(), 0);
            case 8:
                return new C0391Wf(0, (Pl) c1430xC.e());
            case 9:
                return new C0379Uf(i6, (C1495yq) c1430xC.e());
            case 10:
                return new C0379Uf();
            case 11:
                return new C0367Sf((Pl) c1430xC.e(), 1);
            case 12:
                return new C1259ta(((C1040oa) c1430xC.e()).f13372a);
            case 13:
                Set singleton = Collections.singleton(new Oi((Ng) c1430xC.e(), AbstractC0257Bd.f7313f));
                Ct.C(singleton);
                return singleton;
            case 14:
                return new Oi((Mg) c1430xC.e(), AbstractC0257Bd.e);
            case 15:
                return new Oi((Mg) c1430xC.e(), AbstractC0257Bd.e);
            case 16:
                Set singleton2 = Collections.singleton(new Oi((Ng) c1430xC.e(), AbstractC0257Bd.f7313f));
                Ct.C(singleton2);
                return singleton2;
            case 17:
                Qg qg = (Qg) c1430xC.e();
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new Oi(qg, c0250Ad3);
            case 18:
                return new C0479bh((Sh) c1430xC.e());
            case 19:
                C0523ci c0523ci = (C0523ci) c1430xC.e();
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                return new Oi(c0523ci, c0250Ad4);
            case 20:
                C0523ci c0523ci2 = (C0523ci) c1430xC.e();
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new Oi(c0523ci2, c0250Ad5);
            case C0898l7.zzm /* 21 */:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 22:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 23:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 24:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 25:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 26:
                return new Oi((C0697gh) c1430xC.e(), AbstractC0257Bd.f7313f);
            case 27:
                C0871kh c0871kh = (C0871kh) c1430xC.e();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14556Z4)).booleanValue()) {
                    Oi oi = new Oi(c0871kh, AbstractC0257Bd.f7313f);
                    int i7 = AbstractC1323uu.f14908m;
                    obj = new Uu(oi);
                } else {
                    int i8 = AbstractC1323uu.f14908m;
                    obj = Ou.f9669t;
                }
                Ct.C(obj);
                return obj;
            case 28:
                C0871kh c0871kh2 = (C0871kh) c1430xC.e();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14556Z4)).booleanValue()) {
                    Oi oi2 = new Oi(c0871kh2, AbstractC0257Bd.f7313f);
                    int i9 = AbstractC1323uu.f14908m;
                    obj2 = new Uu(oi2);
                } else {
                    int i10 = AbstractC1323uu.f14908m;
                    obj2 = Ou.f9669t;
                }
                Ct.C(obj2);
                return obj2;
            default:
                Ui ui = (Ui) c1430xC.e();
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new Oi(ui, c0250Ad6);
        }
    }
}
