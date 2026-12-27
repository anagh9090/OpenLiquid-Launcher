package A1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.H;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.An;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0266Cf;
import com.google.android.gms.internal.ads.C0273Df;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C0445ar;
import com.google.android.gms.internal.ads.C0480bi;
import com.google.android.gms.internal.ads.C0521cg;
import com.google.android.gms.internal.ads.C0572dn;
import com.google.android.gms.internal.ads.C0574dq;
import com.google.android.gms.internal.ads.C0646fa;
import com.google.android.gms.internal.ads.C0679g6;
import com.google.android.gms.internal.ads.C0707gr;
import com.google.android.gms.internal.ads.C0875kl;
import com.google.android.gms.internal.ads.C0910lc;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1171ra;
import com.google.android.gms.internal.ads.C1218sd;
import com.google.android.gms.internal.ads.C1495yq;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.D9;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Gv;
import com.google.android.gms.internal.ads.InterfaceC0615en;
import com.google.android.gms.internal.ads.InterfaceC0908la;
import com.google.android.gms.internal.ads.InterfaceC0952ma;
import com.google.android.gms.internal.ads.InterfaceC1183rm;
import com.google.android.gms.internal.ads.InterfaceC1320ur;
import com.google.android.gms.internal.ads.InterfaceC1442xh;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.L;
import com.google.android.gms.internal.ads.Ov;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.RunnableC1540zr;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Tv;
import com.google.android.gms.internal.ads.Vr;
import com.google.android.gms.internal.ads.Xn;
import com.google.android.gms.internal.ads.Yi;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f9d;
    public final Object e;

    public c(W4.h hVar, String str, InterfaceC0952ma interfaceC0952ma, InterfaceC0908la interfaceC0908la) {
        this.f6a = 1;
        this.f9d = hVar;
        this.e = str;
        this.f8c = interfaceC0952ma;
        this.f7b = interfaceC0908la;
    }

    private final W2.a a(Object obj) {
        Long l2 = (Long) this.f7b;
        C0875kl c0875kl = (C0875kl) this.f8c;
        RunnableC1540zr runnableC1540zr = (RunnableC1540zr) this.f9d;
        InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) this.e;
        JSONObject jSONObject = (JSONObject) obj;
        int i6 = 0;
        boolean optBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (optBoolean) {
            String string = jSONObject.getString("appSettingsJson");
            r rVar = r.f67A;
            H d6 = rVar.g.d();
            d6.s();
            synchronized (d6.f6970a) {
                try {
                    rVar.f75j.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (string != null && !string.equals(d6.f6981n.e)) {
                        d6.f6981n = new C1218sd(string, currentTimeMillis);
                        SharedPreferences.Editor editor = d6.g;
                        if (editor != null) {
                            editor.putString("app_settings_json", string);
                            d6.g.putLong("app_settings_last_update_ms", currentTimeMillis);
                            d6.g.apply();
                        }
                        d6.t();
                        ArrayList arrayList = d6.f6972c;
                        int size = arrayList.size();
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            ((Runnable) obj2).run();
                        }
                    }
                    d6.f6981n.f14100f = currentTimeMillis;
                } finally {
                }
            }
            if (l2 != null) {
                r.f67A.f75j.getClass();
                e.w(c0875kl, "cld_s", SystemClock.elapsedRealtime() - l2.longValue());
            }
        }
        interfaceC1320ur.g(optBoolean);
        runnableC1540zr.b(interfaceC1320ur.o());
        return Tv.f10353l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.work.impl.constraints.trackers.h, com.google.android.gms.internal.ads.Ed, java.lang.Object] */
    public W2.a b(Object obj) {
        C0264Cd c0264Cd = new C0264Cd();
        C0646fa b2 = ((W4.h) this.f9d).b();
        E.k("callJs > getEngine: Promise created");
        ?? obj2 = new Object();
        obj2.f6658k = b2;
        obj2.f6659l = obj;
        obj2.f6660m = c0264Cd;
        obj2.f6661n = this;
        b2.k(obj2, new C0339Ob(7, c0264Cd, b2));
        return c0264Cd;
    }

    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        W2.a N5;
        Tv Q5;
        switch (this.f6a) {
            case 0:
                return a(obj);
            case 1:
                return b(obj);
            case 2:
                MotionEvent motionEvent = (MotionEvent) this.e;
                C0521cg c0521cg = (C0521cg) this.f7b;
                c0521cg.getClass();
                int intValue = ((Integer) obj).intValue();
                Uri.Builder builder = (Uri.Builder) this.f8c;
                if (intValue == 1) {
                    Uri.Builder buildUpon = builder.build().buildUpon();
                    C1161r7 c1161r7 = AbstractC1293u7.n9;
                    B1.r rVar = B1.r.f441d;
                    buildUpon.appendQueryParameter((String) rVar.f444c.a(c1161r7), "1");
                    C1161r7 c1161r72 = AbstractC1293u7.m9;
                    SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                    buildUpon.appendQueryParameter((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72), "12");
                    if (((String) this.f9d).contains((CharSequence) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.o9))) {
                        buildUpon.authority((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.p9));
                    }
                    Uri build = buildUpon.build();
                    C0572dn c0572dn = c0521cg.f11625c;
                    c0572dn.getClass();
                    try {
                        l0.d dVar = c0572dn.f11898a;
                        Objects.requireNonNull(dVar);
                        N5 = dVar.c(build, motionEvent);
                    } catch (Exception e) {
                        N5 = At.N(e);
                    }
                    return At.Z(Ov.r(N5), new D9(2, builder), c0521cg.f11627f);
                }
                builder.appendQueryParameter((String) B1.r.f441d.f444c.a(AbstractC1293u7.m9), "10");
                return At.Q(builder.toString());
            case 3:
                return At.Z(((InterfaceC1183rm) this.f8c).c((C0910lc) this.f9d), (Gv) this.e, (C0250Ad) ((C0679g6) this.f7b).f12238k);
            case 4:
                Uri uri = (Uri) this.f8c;
                Eq eq = (Eq) this.f9d;
                C1539zq c1539zq = (C1539zq) this.e;
                An an = (An) this.f7b;
                an.getClass();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    Object obj2 = null;
                    if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                        Bundle bundle = new Bundle();
                        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                        intent.putExtras(bundle);
                    }
                    intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                    intent.putExtras(new Bundle());
                    intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                    intent.setData(uri);
                    D1.c cVar = new D1.c(intent, null);
                    C0264Cd c0264Cd = new C0264Cd();
                    C0266Cf a6 = ((C0273Df) an.f7222c).a(new Qq(eq, c1539zq, (String) null), new C0339Ob(15, new C1171ra(c0264Cd), obj2));
                    c0264Cd.b(new AdOverlayInfoParcel(cVar, null, (C0480bi) a6.f7480F.e(), null, new E1.a(0, 0, false, false), null, null));
                    ((C1495yq) an.e).c(2, 3);
                    return At.Q(a6.f0());
                } catch (Throwable th) {
                    E1.k.f();
                    throw th;
                }
            case 5:
                Xn xn = (Xn) this.f7b;
                InterfaceC1320ur j6 = K.j(xn.f10959j, 12);
                C1539zq c1539zq2 = (C1539zq) this.f8c;
                j6.H(c1539zq2.f15921E);
                j6.d();
                InterfaceC0615en interfaceC0615en = (InterfaceC0615en) this.e;
                Eq eq2 = (Eq) this.f9d;
                W2.a a02 = At.a0(interfaceC0615en.a(eq2, c1539zq2), c1539zq2.f15934R, TimeUnit.MILLISECONDS, xn.f10956f);
                xn.f10957h.b(eq2, c1539zq2, a02, xn.f10954c);
                L.h0(a02, xn.f10960k, j6, false);
                return a02;
            default:
                Vr vr = (Vr) this.f7b;
                Yi yi = (Yi) this.f8c;
                Qq qq = (Qq) this.f9d;
                C0574dq c0574dq = (C0574dq) this.e;
                C0445ar c0445ar = (C0445ar) obj;
                synchronized (vr) {
                    try {
                        vr.f10739b = true;
                        c0445ar.f11362a = (InterfaceC1442xh) ((Cl) yi.f11062l).f7545l;
                        if (!vr.f10738a) {
                            qq.C(c0574dq.g, c0445ar);
                            Q5 = Tv.f10353l;
                        } else {
                            Q5 = At.Q(new C0707gr(c0445ar, c0574dq));
                        }
                    } finally {
                    }
                }
                return Q5;
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f6a = i6;
        this.f7b = obj;
        this.f8c = obj2;
        this.f9d = obj3;
        this.e = obj4;
    }
}
