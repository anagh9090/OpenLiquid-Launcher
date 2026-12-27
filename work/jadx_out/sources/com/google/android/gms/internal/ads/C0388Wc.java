package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m3.C1956d;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Wc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0388Wc implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10785a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10786b;

    /* renamed from: c, reason: collision with root package name */
    public final CC f10787c;

    public /* synthetic */ C0388Wc(Object obj, CC cc, int i6) {
        this.f10785a = i6;
        this.f10786b = obj;
        this.f10787c = cc;
    }

    public C0431ad a() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7310b;
        Ct.C(c0250Ad);
        C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad2);
        Context context = (Context) ((C1139ql) this.f10786b).f13877b.e();
        Ct.C(c0250Ad2);
        return new C0431ad(c0250Ad, c0250Ad2, new C0571dm(context, c0250Ad2, 0), C1430xC.a(new C1264tf(2, (C1090pg) this.f10787c)), 7);
    }

    public C1049oj b() {
        return new C1049oj(22, new Gm(((C0825jf) this.f10786b).f12678b.a()), (Wv) ((C1430xC) this.f10787c).e());
    }

    public C1956d c() {
        C0250Ad c0250Ad = AbstractC0257Bd.f7310b;
        Ct.C(c0250Ad);
        C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
        Ct.C(c0250Ad2);
        return new C1956d(c0250Ad, c0250Ad2, ((C1045of) this.f10786b).b(), C1430xC.a(new C1264tf(2, (K1.k) this.f10787c)), 7, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.google.android.gms.internal.ads.Gh, com.google.android.gms.internal.ads.xB] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.google.android.gms.internal.ads.sk, com.google.android.gms.internal.ads.x5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [com.google.android.gms.internal.ads.ii, com.google.android.gms.internal.ads.xB] */
    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f10785a) {
            case 0:
                return new SharedPreferencesOnSharedPreferenceChangeListenerC0382Vc((Context) ((C1518zC) this.f10786b).f15760a, (com.google.android.gms.ads.internal.util.H) ((C1518zC) this.f10787c).f15760a);
            case 1:
                Context context = (Context) ((C1518zC) this.f10786b).f15760a;
                C0406Zc c0406Zc = (C0406Zc) this.f10787c;
                return new C0693gd(context, new C1049oj(8, (C0162a) c0406Zc.f11204c.f15760a, (C0394Xc) c0406Zc.f11203b.e()));
            case 2:
                return new C0337Nf(((AC) this.f10786b).e(), ((AC) this.f10787c).e());
            case 3:
                return new C0608eg(((C0435ah) this.f10786b).a(), ((C1001nf) this.f10787c).e());
            case 4:
                return ((C1956d) this.f10786b).i(((DC) this.f10787c).e());
            case 5:
                return new C1318up(((K1.k) this.f10786b).b(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.ub)).intValue(), (ScheduledExecutorService) ((C1430xC) this.f10787c).e());
            case 6:
                C0288Fg c0288Fg = (C0288Fg) this.f10786b;
                Ct.C(AbstractC0257Bd.f7309a);
                return new C1318up(new Io(2, c0288Fg.f8205b.a()), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.zb)).intValue(), (ScheduledExecutorService) ((C1430xC) this.f10787c).e());
            case 7:
                return new C1318up(((C0400Yc) this.f10786b).c(), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.vb)).intValue(), (ScheduledExecutorService) ((C1430xC) this.f10787c).e());
            case 8:
                return new Hg((C0354Qe) ((C0260Bg) this.f10786b).f7341b.f22835o, (Executor) ((C1430xC) this.f10787c).e());
            case 9:
                String str = (String) ((C1430xC) this.f10787c).e();
                C0833jn c0833jn = ((C1530zh) this.f10786b).f15894f;
                if (c0833jn == null) {
                    return new C0833jn(str);
                }
                return c0833jn;
            case 10:
                ((C0739hf) this.f10787c).a();
                Context context2 = ((C1530zh) this.f10786b).f15890a;
                Ct.C(context2);
                return context2;
            case 11:
                return new C0523ci(((DC) this.f10786b).e(), ((C0435ah) this.f10787c).a());
            case 12:
                Set e = ((DC) this.f10787c).e();
                Bi bi = (Bi) this.f10786b;
                if (bi.f7364p == null) {
                    bi.f7364p = new AbstractC1429xB(e);
                }
                Gh gh = bi.f7364p;
                Ct.C(gh);
                return gh;
            case 13:
                C1539zq a6 = ((C0435ah) this.f10786b).a();
                JSONObject jSONObject = (JSONObject) ((C1268tj) this.f10787c).f14326b.f13419l;
                Ct.C(jSONObject);
                return new Hj(a6, jSONObject);
            case 14:
                return new Oi(new Hk(((C1444xj) this.f10786b).f15439b.a()), (Executor) ((C1430xC) this.f10787c).e());
            case 15:
                com.google.android.gms.ads.internal.util.t tVar = (com.google.android.gms.ads.internal.util.t) ((CC) this.f10786b).e();
                C0162a c0162a = (C0162a) ((C1430xC) this.f10787c).e();
                C0250Ad c0250Ad = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad);
                return new C0612ek(tVar, c0162a, c0250Ad);
            case 16:
                C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad2);
                return new Qq(c0250Ad2, ((C0918lk) this.f10786b).e(), new C0339Ob(18, c0250Ad2, ((C0918lk) ((C0385Vf) this.f10787c).f10692b).e()), 14, false);
            case 17:
                Cj cj = (Cj) ((C0484bm) this.f10786b).e();
                Gj a7 = ((C0385Vf) this.f10787c).a();
                ?? abstractBinderC1423x5 = new AbstractBinderC1423x5("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
                abstractBinderC1423x5.f14145k = a7.G();
                abstractBinderC1423x5.f14146l = a7.J();
                abstractBinderC1423x5.f14147m = cj;
                abstractBinderC1423x5.f14148n = false;
                abstractBinderC1423x5.f14149o = false;
                if (a7.R() != null) {
                    a7.R().I0(abstractBinderC1423x5);
                }
                return abstractBinderC1423x5;
            case 18:
                return new Yk(Qq.A(((C0825jf) this.f10786b).f12678b.a()), (Wk) ((C1430xC) this.f10787c).e());
            case 19:
                return new C0570dl((C1073p6) ((C1430xC) this.f10786b).e(), ((AC) this.f10787c).e());
            case 20:
                return new C1182rl((C1095pl) ((CC) this.f10786b).e(), (C1308uf) this.f10787c.e());
            case C0898l7.zzm /* 21 */:
                return new BinderC1270tl((C0259Bf) ((C1518zC) this.f10786b).f15760a, new Yi(6, (C1427x9) ((C0869kf) this.f10787c).f12806b.f15760a));
            case 22:
                return new Ql(((C0739hf) this.f10786b).a(), ((C0957mf) this.f10787c).a());
            case 23:
                return a();
            case 24:
                try {
                    return c2.b.a((Context) ((C1430xC) this.f10786b).e()).e(0, ((C1139ql) this.f10787c).a().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            case 25:
                Map map = ((BC) this.f10786b).f15124a;
                C0250Ad c0250Ad3 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad3);
                return new C0920lm(map, c0250Ad3, new AbstractC1429xB(((Dh) this.f10787c).f7776b.e()));
            case 26:
                return c();
            case 27:
                C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                Ct.C(c0250Ad4);
                C0385Vf c0385Vf = (C0385Vf) this.f10786b;
                C0250Ad c0250Ad5 = AbstractC0257Bd.f7310b;
                Ct.C(c0250Ad5);
                return new Qq(c0250Ad4, new Qq(c0250Ad5, c0250Ad4, ((C1045of) c0385Vf.f10692b).c(), 18, false), (C1188rr) ((C1430xC) this.f10787c).e(), 19, false);
            case 28:
                return b();
            default:
                return new Jm(((C1090pg) this.f10786b).c(), ((C0695gf) this.f10787c).a());
        }
    }
}
