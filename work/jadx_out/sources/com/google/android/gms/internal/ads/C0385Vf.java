package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0189f;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import m3.C1956d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Vf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0385Vf implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10691a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10692b;

    public /* synthetic */ C0385Vf(int i6, Object obj) {
        this.f10691a = i6;
        this.f10692b = obj;
    }

    public Gj a() {
        Gj gj = (Gj) ((C0922lo) this.f10692b).f13024l;
        Ct.C(gj);
        return gj;
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [com.google.android.gms.internal.ads.Ej, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.google.android.gms.internal.ads.Lm, androidx.fragment.app.f] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        Object obj;
        Set set;
        Set set2;
        int i6 = 0;
        int i7 = 1;
        Object obj2 = this.f10692b;
        switch (this.f10691a) {
            case 0:
                return new C0379Uf(i6, new C0533cs(((C0825jf) obj2).f12678b.a(), 6));
            case 1:
                C0431ad f6 = C0431ad.f(((C0825jf) obj2).f12678b.a());
                return new C0391Wf(1, new C1049oj(8, (C0162a) f6.f11332l, (C0394Xc) ((C1430xC) f6.f11334n).e()));
            case 2:
                return (FrameLayout) ((C0922lo) obj2).f13024l;
            case 3:
                return ((C1485yg) obj2).a();
            case 4:
                C0388Wc c0388Wc = (C0388Wc) obj2;
                C1956d c1956d = ((C0260Bg) c0388Wc.f10786b).f7341b;
                Hg hg = new Hg((C0354Qe) c1956d.f22835o, (Executor) ((C1430xC) c0388Wc.f10787c).e());
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Cb)).booleanValue()) {
                    Oi oi = new Oi(hg, AbstractC0257Bd.f7309a);
                    int i8 = AbstractC1323uu.f14908m;
                    obj = new Uu(oi);
                } else {
                    int i9 = AbstractC1323uu.f14908m;
                    obj = Ou.f9669t;
                }
                Ct.C(obj);
                return obj;
            case 5:
                return new Oi(new C0253Ag(i6, (C0742hi) ((Pg) obj2).f9736b.f13419l), AbstractC0257Bd.f7313f);
            case 6:
                C0281Eg c0281Eg = (C0281Eg) obj2;
                return new Qg(new C0475bd(c0281Eg.f7902b.a(), c0281Eg.f7903c.a().f8778f));
            case 7:
                return new Tg(((AC) obj2).e());
            case 8:
                return ((E7) obj2).a();
            case 9:
                Kj kj = (Kj) ((C1093pj) obj2).f13687b.f13419l;
                Ct.C(kj);
                if (kj.f9089d != null) {
                    set = Collections.singleton("banner");
                } else {
                    set = Collections.EMPTY_SET;
                }
                Ct.C(set);
                return set;
            case 10:
                Hj hj = (Hj) ((C0655fj) obj2).f12146b.e();
                Ct.C(hj);
                JSONObject jSONObject = hj.f8620b;
                if (jSONObject == null) {
                    try {
                        return new JSONObject(hj.f8742a.f15988z);
                    } catch (JSONException unused) {
                        return null;
                    }
                }
                return jSONObject;
            case 11:
                BinderC1400wj binderC1400wj = new BinderC1400wj(((C1444xj) obj2).f15439b.a());
                ?? obj3 = new Object();
                obj3.f7906a = binderC1400wj;
                return obj3;
            case 12:
                Gj gj = (Gj) ((C0922lo) obj2).f13024l;
                Ct.C(gj);
                return gj;
            case 13:
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0339Ob(18, c0250Ad, ((C0918lk) obj2).e());
            case 14:
                return new C0409Zf(1, (InterfaceC0306Ie) ((InterfaceC1474yC) obj2).e());
            case 15:
                return new Oi(new C0409Zf(1, (InterfaceC0306Ie) ((InterfaceC1474yC) ((C0385Vf) obj2).f10692b).e()), AbstractC0257Bd.e);
            case 16:
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                C0388Wc c0388Wc2 = (C0388Wc) obj2;
                C0570dl c0570dl = new C0570dl((C1073p6) ((C1430xC) c0388Wc2.f10786b).e(), ((AC) c0388Wc2.f10787c).e());
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14674t4)).booleanValue()) {
                    set2 = Collections.singleton(new Oi(c0570dl, c0250Ad2));
                } else {
                    set2 = Collections.EMPTY_SET;
                }
                Ct.C(set2);
                return set2;
            case 17:
                C1045of c1045of = (C1045of) obj2;
                C0876km c0876km = new C0876km(c1045of.f13398b.a(), (C0562dd) c1045of.f13399c.e());
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new Oi(c0876km, c0250Ad3);
            case 18:
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7310b;
                Ct.C(c0250Ad4);
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad5);
                return new Qq(c0250Ad4, c0250Ad5, ((C1045of) obj2).c(), 18, false);
            case 19:
                return new Cl(4, ((C1045of) obj2).a());
            case 20:
                Mm mm = (Mm) obj2;
                Km km = (Km) ((C1430xC) mm.f9358b).e();
                Mm mm2 = (Mm) mm.f9359c;
                C0570dl c0570dl2 = new C0570dl(km, (Lm) new AbstractC0189f(((C0388Wc) mm2.f9358b).b(), ((C0695gf) mm2.f9359c).a()));
                C0250Ad c0250Ad6 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad6);
                return new Oi(c0570dl2, c0250Ad6);
            case C0898l7.zzm /* 21 */:
                return new Io(5, ((Ah) obj2).f7188b.f15892c);
            case 22:
                String str = ((C0393Xb) ((E1.h) obj2).f1071l).f10937p;
                Ct.C(str);
                return str;
            case 23:
                Ct.C(AbstractC0257Bd.f7309a);
                Ct.C(((C0910lc) ((Rp) obj2).f10022b.f1071l).f12933n);
                return new C1274tp(i7);
            default:
                String str2 = ((C0405Zb) ((Cl) obj2).f7545l).f11201q;
                Ct.C(str2);
                return str2;
        }
    }
}
